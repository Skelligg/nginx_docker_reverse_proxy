INSERT INTO app_user (email, password, role)
VALUES
    ('admin@admin.com','$2a$10$zzY4OWYHHRTFvKHPlt6OuO9RsOJeQLCtxa3j2RQWoQslUVid8HtOa','ROLE_ADMIN'),
    ('michael@gmail.com','$2a$10$YT12pBmSmZduyY/f4Ut2HOfG5QE7emmnQwORGdqf/Dt8Bp4Bv6z6K','ROLE_USER'),
    ('matthew@gmail.com','$2a$10$YT12pBmSmZduyY/f4Ut2HOfG5QE7emmnQwORGdqf/Dt8Bp4Bv6z6K','ROLE_USER');

-- Inserting Brand data
INSERT INTO Brand (user_id,brand_name, country_of_origin, CEO)
VALUES
    (2,'Nike', 'United States', 'John Donahoe'),
    (2,'Adidas', 'Germany', 'Bjorn Gulden'),
    (3,'Undercover', 'Japan', 'Jun Takahashi'),
    (3,'Louis Vuitton', 'France', 'Michael Burke'),
    (2,'Gucci', 'Italy', 'Marco Bizzarri'),
    (3,'Chanel', 'France', 'Alain Wertheimer'),
    (3,'Prada', 'Italy', 'Andrea Guerra'),
    (2,'Ralph Lauren', 'United States', 'Ralph Lauren');

-- Inserting GarmentInfo data
INSERT INTO GARMENTINFO (Prod_Date, Prod_Cost)
VALUES
    ('2024-01-01', 15.75),
    ('2024-01-02', 20.50),
    ('2024-01-03', 30.00),
    ('2024-01-04', 25.25),
    ('2024-01-05', 40.00),
    ('2024-01-06', 18.00),
    ('2024-01-07', 35.50),
    ('2024-01-08', 50.00);

-- Inserting Garment data
INSERT INTO Garment (Style_Name, Colour, Size, Garment_info_id)
VALUES
    ('T-Shirt', 'Blue', '3', 1),
    ('Jeans', 'Black', '2', 2),
    ('Jacket', 'Red', '4', 3),
    ('Sweater', 'Green', '5', 4),
    ('Dress', 'White', '2', 5),
    ('Shorts', 'Grey', '3', 6),
    ('Hoodie', 'Purple', '2', 7),
    ('Blazer', 'Navy', '3', 8);

-- Inserting Producer data
-- Each row corresponds to a Producer created by the combination of Garment and Brand
-- Inserting Producer data with fake values for factory names, locations, and production times
INSERT INTO PRODUCER (factory_name, location, production_time, garment_id, brand_id)
VALUES
    ('Alpha Apparel Factory', 'Los Angeles, USA', '2024-01-01 08:30:00', 1, 1), -- Producer for T-Shirt and Nike
    ('Beta Manufacturing', 'Berlin, Germany', '2024-01-01 09:00:00', 1, 2), -- Producer for T-Shirt and Adidas
    ('Gamma Textile Co.', 'Shanghai, China', '2024-01-02 10:15:00', 2, 1), -- Producer for Jeans and Nike
    ('Delta Garment Works', 'Milan, Italy', '2024-01-02 11:30:00', 2, 5), -- Producer for Jeans and Gucci
    ('Epsilon Fashion Hub', 'Paris, France', '2024-01-03 14:00:00', 3, 4), -- Producer for Jacket and Louis Vuitton
    ('Zeta Clothing Factory', 'Florence, Italy', '2024-01-03 15:00:00', 3, 5), -- Producer for Jacket and Gucci
    ('Eta Apparel Ltd.', 'New York, USA', '2024-01-04 16:45:00', 4, 6), -- Producer for Sweater and Chanel
    ('Theta Textile Corp.', 'Tokyo, Japan', '2024-01-05 09:30:00', 5, 3), -- Producer for Dress and Undercover
    ('Iota Factory', 'Rome, Italy', '2024-01-05 11:00:00', 5, 5), -- Producer for Dress and Gucci
    ('Kappa Garment Works', 'London, UK', '2024-01-06 12:00:00', 6, 1), -- Producer for Shorts and Nike
    ('Lambda Fashion Factory', 'Madrid, Spain', '2024-01-06 13:00:00', 6, 7), -- Producer for Shorts and Prada
    ('Mu Clothing Co.', 'Sydney, Australia', '2024-01-07 14:30:00', 7, 2), -- Producer for Hoodie and Adidas
    ('Nu Textile Factory', 'Barcelona, Spain', '2024-01-07 15:45:00', 7, 8), -- Producer for Hoodie and Ralph Lauren
    ('Xi Fashion Corp.', 'Paris, France', '2024-01-08 10:00:00', 8, 4), -- Producer for Blazer and Louis Vuitton
    ('Omicron Garment Factory', 'Los Angeles, USA', '2024-01-08 11:15:00', 8, 8); -- Producer for Blazer and Ralph Lauren
