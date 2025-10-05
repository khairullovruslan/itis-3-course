# Имеем таблицу service_counters

```sql
create table service_counters
(
    id              bigint          not null default nextval('service_counters_sequence'),
    service_id      bigint          not null,
    current_index   bigint          not null default 0,

    constraint     service_counters_pk          primary key (id),
    constraint     service_counters_service_fk  foreign key (service_id) references services(id) on delete cascade
);

comment on table service_counters               is 'Таблица счетчиков для балансировки';
comment on column service_counters.service_id   is 'ID сервиса';

```
# Рассмотрим проблему Lost update, который может возникнуть при обновлении **current_index**

## Пусть у нас есть два инстанса, поэтому у нас current_idx принимает значения [0, 1]
Тразакция **A**
```sql
begin;
-- находим current_idx для нужного сервиса
select current_index from service_counters where service_id = 1;

-- после начинает свою работу транзакция B

-- продолжение работы A

-- вычислили новых current_idx на бэке (current_idx + 1) % total_instances
update service_counters set current_index = :p_current_idx where service_id = 1;
commit;

```
Тразакция **B**
```sql
begin;
-- находим current_idx для нужного сервиса
select current_index from service_counters where service_id = 1;


-- вычислили новых current_idx на бэке (current_idx + 1) % total_instances
update service_counters set current_index = :p_current_idx where service_id = 1;
commit;
-- после продолжает свою работу транзакция A

```

## Получили, что в момент update'а транзакции A не будет учитываться результат выполнения B,
## то есть мы хотели увидеть (0 -> 1 -> 0), но получили 0 -> 1


# **Решение**

## Данная проблема решается на уровене изоляции REPEATABLE_READ

вместо того, чтобы позволить обеим транзакциям успешно завершиться, postgres обнаруживает конфликт при коммите
и отклоняет одну из транзакций

вместо Lost Update одна из транзакций получит ошибку:
В таком случае мы получим ошибку 

```
ERROR: could not serialize access due to concurrent update
```

это происходит с помощью механизма MVCC, при помощи которого postgres проверяет, не была ли обновляемая строка изменена
другой транзакцией после начала текущей

