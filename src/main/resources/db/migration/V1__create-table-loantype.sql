create table loan_type (
   id bigint not null auto_increment,
   name varchar(50),
   description varchar(255),
   person_type enum ('LegalPerson','NaturalPerson'),
   primary key (id)
);
insert into loan_type (name, description, person_type) values('Emprestimo Pessoal', 'Emprestimos para pessoa física', 'NaturalPerson');
insert into loan_type (name, description, person_type) values('Emprestimo Empresarial', 'Emprestimos para pessoa jurídica', 'LegalPerson');
