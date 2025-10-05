create sequence services_sequence
    start with 1
    increment by 1
    cache 50;

create table services
(
    id              bigint          not null default nextval('services_sequence'),
    name            varchar(100)    not null,
    constraint      services_id_pk  primary key (id)
);

comment on table services is 'Таблица сервисов';
comment on column services.id is 'ID сна';





