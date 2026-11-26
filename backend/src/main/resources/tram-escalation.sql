create table if not exists task_escalation (
 order_code varchar(255) not null,
 task_name varchar(255) not null,
 overdue_days bigint not null,
 primary key(order_code, task_name, overdue_days)
);
