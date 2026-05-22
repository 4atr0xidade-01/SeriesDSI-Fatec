create database series;

use series;

create table serie (
    id int primary key auto_increment,
    nome varchar(120) not null,
    genero varchar(120) not null
);

insert into serie (nome, genero) values
('The Boys', 'Acao'),
('Invincible', 'Animacao'),
('Fallout', 'Ficcao cientifica');

select * from serie;
