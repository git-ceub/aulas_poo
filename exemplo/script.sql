CREATE database exemplo;

use exemplo;

CREATE TABLE pessoa (
	id integer auto_increment primary key,
    nome varchar(200) not null,
    idade integer
);

INSERT INTO pessoa (nome, idade) VALUES ('João da Silva', 18);
INSERT INTO pessoa (nome, idade) VALUES ('Maria da Conceição', 22);
INSERT INTO pessoa (nome, idade) VALUES ('José da Silva', 18);
INSERT INTO pessoa (nome, idade) VALUES ('Pedro da Conceição', 22);


SELECT * FROM pessoa;