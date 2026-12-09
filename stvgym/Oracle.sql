CREATE TABLE CLIENTE (
    ID_CLIENTE number generated always as identity primary key,
    RUT varchar2(13) not null unique,
    CORREO_ELECTRONICO varchar2(30) not null unique    
);

CREATE TABLE PLANES (
    ID_PLAN number generated always as identity primary key,
    TIPO varchar2(20) not null,
    PRECIO number(8) not null check(PRECIO > 0),
    ESTADO varchar2(20) not null,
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
