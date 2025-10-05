create sequence instances_sequence
    start with 1
    increment by 1
    cache 50;

create table instances
(
    id              bigint          not null default nextval('instances_sequence'),
    host            varchar(100)    not null,
    port            int             not null,
    service_id      bigint          not null,
    constraint      instances_id_pk  primary key (id),
    constraint      instances_services_fk foreign key (service_id) references services(id) on delete cascade
);

comment on table instances              is 'Таблица экземпляров';
comment on column instances.id          is 'ID экземпляра';
comment on column instances.service_id  is 'ID сервиса';







