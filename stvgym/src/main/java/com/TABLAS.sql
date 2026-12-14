drop table CLIENTE cascade constraint;
drop table PLANES cascade constraint;

CREATE TABLE CLIENTE (
    ID_CLIENTE number generated always as identity primary key,
    RUT varchar2(13) not null unique,
    NOMBRE varchar2(50) not null,
    TELEFONO varchar2(15) not null unique,
    CORREO_ELECTRONICO varchar2(100) not null unique
);

CREATE TABLE PLANES (
    ID_PLAN number generated always as identity primary key,
    TIPO varchar2(20) not null check (TIPO IN ('ESTANDAR', 'PREMIUM')),
    PRECIO number(8) not null check (PRECIO > 0),
    MESES number(3) not null check(meses >= 1),
    ESTADO varchar2(20) not null check (ESTADO IN ('Pagado', 'Renovado', 'Por pagar')),
    ID_CLIENTE number not null references CLIENTE(ID_CLIENTE),
    CODIGO varchar2(15) not null unique,
    -- columnas exclusivas estandar
    ACCESO_ZUMBA char(1) check(ACCESO_ZUMBA IN ('S', 'N')),
    ACCESO_TINAJA char(1) check (ACCESO_TINAJA IN ('S', 'N')),
    -- columnas exclusivas premiun
    HAY_ENTRENADOR char(1) check(HAY_ENTRENADOR IN ('S', 'N')),
    ACCESO_CANCHA char(1) check(ACCESO_CANCHA IN ('S', 'N'))
    
); 

insert into CLIENTE (RUT, NOMBRE, TELEFONO, CORREO_ELECTRONICO) values ('11.111.111-1', 'Lionel Messi', '+56911111111', 'leomessi@gmail.com');
insert into CLIENTE (RUT, NOMBRE, TELEFONO, CORREO_ELECTRONICO) values ('22.222.222-2', 'Cristiano Ronaldo', '+56922222222', 'cr7siu@gmail.com');
insert into CLIENTE (RUT, NOMBRE, TELEFONO, CORREO_ELECTRONICO) values ('33.333.333-3', 'jamie Vardy', '+56933333333', 'vaardy@gmail.com');
insert into CLIENTE (RUT, NOMBRE, TELEFONO, CORREO_ELECTRONICO) values ('44.444.444-4', 'Arturo Vidal', '+56944444444', 'king23@gmail.com');
insert into CLIENTE (RUT, NOMBRE, TELEFONO, CORREO_ELECTRONICO) values ('55.555.555-5', 'Neymar Jr', '+56955555555', 'neymarsantos@gmail.com');

insert into PLANES (TIPO, PRECIO,MESES, ESTADO, ID_CLIENTE, CODIGO, ACCESO_ZUMBA,ACCESO_TINAJA, HAY_ENTRENADOR, ACCESO_CANCHA) values ('ESTANDAR', 20000,3 ,'Pagado', 1, 'PLAN-001', 'S', 'S', null, null);
insert into PLANES (TIPO, PRECIO,MESES, ESTADO, ID_CLIENTE, CODIGO, ACCESO_ZUMBA,ACCESO_TINAJA, HAY_ENTRENADOR, ACCESO_CANCHA) values ('PREMIUM', 40000,6 ,'Renovado', 2, 'PLAN-002', null, null, 'N', 'S');
insert into PLANES (TIPO, PRECIO,MESES, ESTADO, ID_CLIENTE, CODIGO, ACCESO_ZUMBA,ACCESO_TINAJA, HAY_ENTRENADOR, ACCESO_CANCHA) values ('ESTANDAR', 20000,1 ,'Pagado', 3, 'PLAN-003', 'N', 'S', null, null);
insert into PLANES (TIPO, PRECIO,MESES, ESTADO, ID_CLIENTE, CODIGO, ACCESO_ZUMBA,ACCESO_TINAJA, HAY_ENTRENADOR, ACCESO_CANCHA) values ('ESTANDAR', 20000,2 ,'Pagado', 4, 'PLAN-004', 'N','N', null, null);
insert into PLANES (TIPO, PRECIO,MESES, ESTADO, ID_CLIENTE, CODIGO, ACCESO_ZUMBA,ACCESO_TINAJA, HAY_ENTRENADOR, ACCESO_CANCHA) values ('PREMIUM', 40000,5 ,'Por pagar', 5, 'PLAN-005', null, null, 'S', 'N');

commit;




