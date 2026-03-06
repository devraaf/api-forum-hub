create table topicos(
     id bigint not null auto_increment,
     titulo varchar(100) not null,
     mensagem varchar(1000) not null,
     data date not null,
     estado_topico varchar(20),

     autor_id bigint,
     curso_id bigint,

     primary key (id),

     constraint fk_topicos_autor_id foreign key(autor_id) references usuarios(id),
     constraint fk_topicos_curso_id foreign key(curso_id) references cursos(id)
);