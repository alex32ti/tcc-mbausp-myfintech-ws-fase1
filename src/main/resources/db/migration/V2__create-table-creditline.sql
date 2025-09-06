create table credit_line (
     id bigint not null auto_increment,
     description varchar(255),
     interest_rate decimal(38,2),
     max_amount decimal(38,2),
     max_grace_period integer,
     max_months integer,
     min_amount decimal(38,2),
     min_months integer,
     name varchar(255),
     loan_type_id bigint,
     primary key (id)
);

alter table if exists credit_line add constraint FKrbfg7gx9j9yqjv42ofyhpd6q foreign key (loan_type_id) references loan_type (id);


insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Pessoal', 'Crédito Pessoal', 1, 12, 3, 3, 1000, 10000, 1);
insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Imobiliário', 'Crédito Imobiliário', 0.5, 36, 12, 12, 50000, 1000000, 1);
insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Automóvel', 'Crédito Automóvel', 2, 48, 12, 24, 10000, 50000, 1);
insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Consignado', 'Crédito Consignado', 0.5, 60, 24, 36, 1000, 5000, 1);
insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Educação', 'Crédito Educação', 1, 72, 48, 48, 3000, 10000, 1);

insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Empresarial', 'Crédito Empresarial', 2, 24, 12, 6, 40000, 100000, 2);
insert into credit_line (name, description, interest_rate, max_months, max_grace_period, min_months, min_amount, max_amount, loan_type_id)
values('Crédito Capital de Giro', 'Crédito Capital de Giro', 3, 24, 6, 6, 50000, 100000, 2);


