BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS "adoptantes" (
	"id"	INTEGER,
	"cedula"	TEXT NOT NULL UNIQUE,
	"nombre"	TEXT NOT NULL,
	"telefono"	TEXT,
	"correo"	TEXT,
	"direccion"	TEXT,
	PRIMARY KEY("id" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "mascotas" (
	"id"	INTEGER,
	"nombre"	TEXT NOT NULL,
	"especie"	TEXT NOT NULL,
	"raza"	TEXT,
	"edad"	INTEGER,
	"estado"	TEXT DEFAULT 'Disponible',
	PRIMARY KEY("id" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "solicitudes" (
	"id"	INTEGER,
	"id_mascota"	INTEGER,
	"id_adoptante"	INTEGER,
	"fecha"	TEXT,
	"estado_solicitud"	TEXT DEFAULT 'Pendiente',
	PRIMARY KEY("id" AUTOINCREMENT),
	FOREIGN KEY("id_adoptante") REFERENCES "adoptantes"("id"),
	FOREIGN KEY("id_mascota") REFERENCES "mascotas"("id")
);
INSERT INTO "adoptantes" VALUES (1,'1095791329','Paula','3164978677','mariapau@gmail.com','Calle 28');
INSERT INTO "adoptantes" VALUES (2,'1098652890','Tatiana','3123709821','tatiana@gmail.com','Calle 27');
INSERT INTO "mascotas" VALUES (1,'Ada','Perro','Shitzu',3,'Disponible');
INSERT INTO "mascotas" VALUES (2,'Katya','gato','tuxedo',7,'Ocupado');
INSERT INTO "mascotas" VALUES (3,'Yogi','Perro','Shitzu',3,'Disponible');
INSERT INTO "mascotas" VALUES (4,'Luna','gato','mixta',1,'Ocupado');
INSERT INTO "solicitudes" VALUES (2,1,1,'27/11/26','En espera');
INSERT INTO "solicitudes" VALUES (3,4,2,'28/11/26','Aprobada');
COMMIT;
