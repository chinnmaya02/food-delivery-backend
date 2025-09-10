
-- ===========================
-- Insert Restaurants
-- ===========================
INSERT INTO restaurant (id, name, address, latitude, longitude) VALUES
(1,'Pizza Palace','MG Road, Delhi',28.61,77.23),
(2,'Burger Hub','Connaught Place, Delhi',28.63,77.22),
(3,'Spicy Tandoor','Sector 18, Noida',28.57,77.32),
(4,'Curry House','Salt Lake, Kolkata',22.57,88.37),
(5,'Sushi World','Bandra, Mumbai',19.06,72.84),
(6,'Taco Fiesta','Andheri, Mumbai',19.12,72.85),
(7,'Veggie Delight','Jayanagar, Bangalore',12.93,77.59),
(8,'Biryani Express','HiTech City, Hyderabad',17.45,78.38),
(9,'Pasta Point','Anna Nagar, Chennai',13.09,80.21),
(10,'Dosa Corner','T Nagar, Chennai',13.04,80.23);

-- ===========================
-- Insert Menu Items
-- ===========================
INSERT INTO menu_item (name, price, restaurant_id) VALUES
('Margherita Pizza',299,1),('Farmhouse Pizza',399,1),
('Cheese Burger',199,2),('Double Patty Burger',249,2),
('Paneer Tikka',249,3),('Butter Chicken',349,3),
('Fish Curry',299,4),('Veg Curry',199,4),
('Salmon Sushi',499,5),('Veg Sushi',399,5),
('Chicken Taco',199,6),('Veg Taco',149,6),
('Veg Thali',199,7),('Dal Fry',149,7),
('Chicken Biryani',299,8),('Mutton Biryani',399,8),
('Pasta Alfredo',299,9),('Pasta Arrabiata',249,9),
('Masala Dosa',149,10),('Paneer Dosa',199,10);
