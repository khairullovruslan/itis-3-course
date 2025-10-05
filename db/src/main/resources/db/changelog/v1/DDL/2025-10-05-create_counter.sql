create sequence service_counters_sequence
    start with 1
    increment by 1
    cache 50;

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







