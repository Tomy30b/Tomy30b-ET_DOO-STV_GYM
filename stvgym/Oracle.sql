DROP TABLE CLIENTE cascade constraint;
DROP TABLE PLANES cascade constraint;
DROP TABLE PLAN_ESTANDAR cascade constraint;
DROP TABLE PLAN_PREMIUM cascade constraint;

CREATE TABLE CLIENTE (
    ID_CLIENTE number generated always as identity primary key,
    NOMBRE varchar2(40) not null,
    RUT varchar2(13) not null unique,
    TELEFONO varchar2(15) not null unique,
    CORREO_ELECTRONICO varchar2(100) not null unique    
);

CREATE TABLE PLANES (
    ID_PLAN number generated always as identity primary key,
    TIPO varchar2(20) not null check(TIPO in ('Premium', 'Estandar')),
    PRECIO number(8) not null check(PRECIO > 0),
    ESTADO varchar2(20) not null check(ESTADO in ('Pagado', 'Renovado', 'Por pagar')),
    ID_CLIENTE number not null references CLIENTE(ID_CLIENTE),
    CODIGO varchar2(15) not null unique
);

CREATE TABLE PLAN_ESTANDAR (
    ID_PLAN number primary key references PLANES(ID_PLAN), 
    ACCESO_ZUMBA char(1) not null check(ACCESO_ZUMBA in ('S', 'N')),
    ACCESO_TINAJA char(1) not null check(ACCESO_TINAJA in ('S', 'N'))
);

CREATE TABLE PLAN_PREMIUM (
    ID_PLAN number primary key references PLANES(ID_PLAN),
    HAY_ENTRENADOR char(1) not null check(HAY_ENTRENADOR in ('S', 'N')),
    ACCESO_CANCHA char(1) not null check(ACCESO_CANCHA in ('S', 'N'))
);

insert into cliente (NOMBRE, RUT, TELEFONO ,CORREO_ELECTRONICO) values ('Esteban', '11.111.111-1', '+56991351283', 'olaguierpro@gmail.com');
insert into cliente (NOMBRE, RUT, TELEFONO ,CORREO_ELECTRONICO) values ('Esteban', '22.222.222-2', '+56928029827', 'tomy30b@gmai.com');
insert into cliente (NOMBRE, RUT, TELEFONO ,CORREO_ELECTRONICO) values ('Vicente', '33.333.333-3', '+56935740556', 'vicente67@duocuc.cl');
insert into cliente (NOMBRE, RUT, TELEFONO ,CORREO_ELECTRONICO) values ('Benjamin', '44.444.444-4', '+56949902438', 'benjagamer309@gmail.com');
insert into cliente (NOMBRE, RUT, TELEFONO ,CORREO_ELECTRONICO) values ('Maximo', '55.555.555-5', '+56969048019', 'tilin2026@gmail.com');

insert into PLANES (TIPO, PRECIO, ESTADO, ID_CLIENTE, CODIGO) values ('Premium', 40000, 'Pagado', 1, 'USR-001');
insert into PLANES (TIPO, PRECIO, ESTADO, ID_CLIENTE, CODIGO) values ('Estandar', 20000, 'Renovado', 2, 'USR-002');
insert into PLANES (TIPO, PRECIO, ESTADO, ID_CLIENTE, CODIGO) values ('Estandar', 20000, 'Por pagar', 3, 'USR-003');
insert into PLANES (TIPO, PRECIO, ESTADO, ID_CLIENTE, CODIGO) values ('Premium', 40000, 'Pagado', 4, 'USR-004');
insert into PLANES (TIPO, PRECIO, ESTADO, ID_CLIENTE, CODIGO) values ('Estandar', 20000, 'Renovado', 5, 'USR-005');

insert into PLAN_ESTANDAR (ID_PLAN, ACCESO_ZUMBA, ACCESO_TINAJA) values (2, 'S', 'N');
insert into PLAN_ESTANDAR (ID_PLAN, ACCESO_ZUMBA, ACCESO_TINAJA) values (3, 'N', 'S');
insert into PLAN_ESTANDAR (ID_PLAN, ACCESO_ZUMBA, ACCESO_TINAJA) values (5, 'N', 'S');

insert into PLAN_PREMIUM (ID_PLAN, HAY_ENTRENADOR, ACCESO_CANCHA) values (1, 'S', 'N');
insert into PLAN_PREMIUM (ID_PLAN, HAY_ENTRENADOR, ACCESO_CANCHA) values (4, 'N', 'S');

commit;