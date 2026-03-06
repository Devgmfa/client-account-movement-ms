INSERT INTO clients (name, gender, age, identification, address, phone, client_id, password, status)
VALUES ('Jose Lema', 'Male', 30, '123', 'Otavalo sn y principal', '098254785', 'CL1', '1234', true)
ON CONFLICT DO NOTHING;

INSERT INTO clients (name, gender, age, identification, address, phone, client_id, password, status)
VALUES ('Marianela Montalvo', 'Female', 28, '456', 'Amazonas y NNUU', '097548965', 'CL2', '5678', true)
ON CONFLICT DO NOTHING;

INSERT INTO clients (name, gender, age, identification, address, phone, client_id, password, status)
VALUES ('Juan Osorio', 'Male', 35, '789', '13 junio y Equinoccial', '098874587', 'CL3', '1245', true)
ON CONFLICT DO NOTHING;