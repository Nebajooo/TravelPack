-- ============================================
-- TRAVELPACK - Packing Rules Database
-- ============================================

-- Clear existing data
DELETE FROM packing_rules;

-- ============================================
-- CITY SIGHTSEEING Rules
-- ============================================

-- Rainy weather
INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Compact Umbrella', 'GEAR', 1, 'Keep in your day bag', true, 1),
    ('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Waterproof Jacket', 'CLOTHING', 1, 'Lightweight and packable', true, 1),
    ('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Waterproof Shoes', 'FOOTWEAR', 2, 'Comfortable for walking', true, 1),
    ('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Quick-dry Socks', 'CLOTHING', 2, 'Take extra pairs', true, 3);

-- Clear weather - Hot
INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 25, 45, 'CITY_SIGHTSEEING', 'Sunscreen SPF 50+', 'TOILETRIES', 1, 'Reapply every 2 hours', true, 1),
    ('CLEAR', 25, 45, 'CITY_SIGHTSEEING', 'Wide-brim Hat', 'CLOTHING', 1, 'UV protection', true, 1),
    ('CLEAR', 25, 45, 'CITY_SIGHTSEEING', 'Sunglasses', 'GEAR', 1, 'Polarized recommended', true, 1),
    ('CLEAR', 25, 45, 'CITY_SIGHTSEEING', 'Light Cotton Shirts', 'CLOTHING', 1, 'Breathable fabric', true, 3),
    ('CLEAR', 25, 45, 'CITY_SIGHTSEEING', 'Shorts', 'CLOTHING', 2, 'Comfortable for walking', true, 2);

-- Clear weather - Mild
INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 15, 25, 'CITY_SIGHTSEEING', 'Light Jacket', 'CLOTHING', 1, 'For cooler evenings', true, 1),
    ('CLEAR', 15, 25, 'CITY_SIGHTSEEING', 'Long Sleeve Shirts', 'CLOTHING', 1, 'Versatile for layering', true, 2),
    ('CLEAR', 15, 25, 'CITY_SIGHTSEEING', 'Jeans', 'CLOTHING', 1, 'Comfortable and durable', true, 2);

-- Clear weather - Cold
INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 5, 15, 'CITY_SIGHTSEEING', 'Warm Coat', 'CLOTHING', 1, 'Insulated winter coat', true, 1),
    ('CLEAR', 5, 15, 'CITY_SIGHTSEEING', 'Scarf', 'CLOTHING', 2, 'Warm accessory', true, 1),
    ('CLEAR', 5, 15, 'CITY_SIGHTSEEING', 'Gloves', 'CLOTHING', 2, 'Thermal gloves', true, 1),
    ('CLEAR', 5, 15, 'CITY_SIGHTSEEING', 'Sweater', 'CLOTHING', 1, 'Warm layering piece', true, 2);

-- Snow weather
INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('SNOW', NULL, 5, 'CITY_SIGHTSEEING', 'Winter Boots', 'FOOTWEAR', 1, 'Insulated and waterproof', true, 1),
    ('SNOW', NULL, 5, 'CITY_SIGHTSEEING', 'Thermal Socks', 'CLOTHING', 1, 'Merino wool recommended', true, 3),
    ('SNOW', NULL, 5, 'CITY_SIGHTSEEING', 'Face Mask', 'GEAR', 2, 'For cold wind protection', true, 1),
    ('SNOW', NULL, 5, 'CITY_SIGHTSEEING', 'Thermal Underwear', 'CLOTHING', 1, 'Base layer for warmth', true, 2);

-- ============================================
-- BEACH Rules
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 25, 45, 'BEACH', 'Swimwear', 'CLOTHING', 1, 'Quick-dry material', true, 2),
    ('CLEAR', 25, 45, 'BEACH', 'Beach Towel', 'GEAR', 1, 'Large quick-dry towel', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Sunscreen SPF 50+', 'TOILETRIES', 1, 'Water-resistant formula', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Flip Flops', 'FOOTWEAR', 1, 'Comfortable and durable', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Wide-brim Sun Hat', 'CLOTHING', 1, 'With neck coverage', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Beach Bag', 'GEAR', 1, 'Waterproof/dry bag', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Cover-up', 'CLOTHING', 2, 'Lightweight beach dress', true, 1),
    ('CLEAR', 25, 45, 'BEACH', 'Waterproof Phone Case', 'GEAR', 2, 'Protect electronics', true, 1);

-- ============================================
-- HIKING Rules
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 15, 30, 'HIKING', 'Hiking Backpack', 'GEAR', 1, '20-30L day pack', false, 1),
    ('CLEAR', 15, 30, 'HIKING', 'Water Bottle', 'GEAR', 1, '1-2L capacity', true, 1),
    ('CLEAR', 15, 30, 'HIKING', 'Hiking Boots', 'FOOTWEAR', 1, 'Ankle support recommended', true, 1),
    ('CLEAR', 15, 30, 'HIKING', 'Moisture-wicking Shirt', 'CLOTHING', 1, 'Synthetic or merino wool', true, 2),
    ('CLEAR', 15, 30, 'HIKING', 'Hiking Shorts', 'CLOTHING', 1, 'Quick-dry material', true, 2),
    ('CLEAR', 15, 30, 'HIKING', 'Hat', 'CLOTHING', 2, 'Sun protection', true, 1),
    ('CLEAR', 15, 30, 'HIKING', 'Sunscreen', 'TOILETRIES', 1, 'SPF 30+', true, 1);

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('RAIN', NULL, NULL, 'HIKING', 'Waterproof Jacket', 'CLOTHING', 1, 'Breathable gore-tex', true, 1),
    ('RAIN', NULL, NULL, 'HIKING', 'Rain Pants', 'CLOTHING', 1, 'Waterproof over-pants', true, 1),
    ('RAIN', NULL, NULL, 'HIKING', 'Dry Bag', 'GEAR', 1, 'Protect electronics and clothes', true, 1);

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('SNOW', NULL, 5, 'HIKING', 'Insulated Jacket', 'CLOTHING', 1, 'For cold weather hiking', true, 1),
    ('SNOW', NULL, 5, 'HIKING', 'Trekking Poles', 'GEAR', 2, 'For stability on snow', false, 1);

-- ============================================
-- BUSINESS Rules
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 15, 30, 'BUSINESS', 'Business Suit', 'CLOTHING', 1, 'Wrinkle-resistant fabric', true, 1),
    ('CLEAR', 15, 30, 'BUSINESS', 'Dress Shirts', 'CLOTHING', 1, 'White and light colors', true, 3),
    ('CLEAR', 15, 30, 'BUSINESS', 'Dress Shoes', 'FOOTWEAR', 1, 'Comfortable for walking', true, 1),
    ('CLEAR', 15, 30, 'BUSINESS', 'Laptop', 'ELECTRONICS', 1, 'With charger', false, 1),
    ('CLEAR', 15, 30, 'BUSINESS', 'Portable Charger', 'ELECTRONICS', 2, 'For phone and devices', true, 1),
    ('CLEAR', 15, 30, 'BUSINESS', 'Notebook', 'GEAR', 2, 'For meetings', false, 1);

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('RAIN', NULL, NULL, 'BUSINESS', 'Umbrella', 'GEAR', 1, 'Compact travel umbrella', true, 1),
    ('RAIN', NULL, NULL, 'BUSINESS', 'Waterproof Briefcase', 'GEAR', 1, 'Protect documents/laptop', false, 1);

-- ============================================
-- SKIING Rules
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('SNOW', NULL, -5, 'SKIING', 'Thermal Underwear', 'CLOTHING', 1, 'Merino wool', true, 2),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Goggles', 'GEAR', 1, 'Anti-fog with UV protection', true, 1),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Helmet', 'GEAR', 1, 'Safety first', false, 1),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Gloves', 'CLOTHING', 1, 'Waterproof insulated', true, 1),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Socks', 'CLOTHING', 1, 'Tall wool socks', true, 3),
    ('SNOW', NULL, -5, 'SKIING', 'Neck Gaiter', 'CLOTHING', 2, 'Face protection', true, 1),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Jacket', 'CLOTHING', 1, 'Waterproof and insulated', true, 1),
    ('SNOW', NULL, -5, 'SKIING', 'Ski Pants', 'CLOTHING', 1, 'Waterproof insulated pants', true, 1);

-- ============================================
-- CRUISE Rules
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', 20, 35, 'CRUISE', 'Evening Dress', 'CLOTHING', 1, 'Formal wear for dinner', true, 1),
    ('CLEAR', 20, 35, 'CRUISE', 'Swimwear', 'CLOTHING', 1, 'Multiple sets', true, 2),
    ('CLEAR', 20, 35, 'CRUISE', 'Cruise Card Holder', 'GEAR', 1, 'For onboard ID', false, 1),
    ('CLEAR', 20, 35, 'CRUISE', 'Sunglasses', 'GEAR', 1, 'Polarized recommended', true, 1);

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('RAIN', NULL, NULL, 'CRUISE', 'Rain Jacket', 'CLOTHING', 1, 'Lightweight packable', true, 1),
    ('RAIN', NULL, NULL, 'CRUISE', 'Non-slip Shoes', 'FOOTWEAR', 1, 'For wet decks', true, 1);

-- ============================================
-- GENERAL ESSENTIALS (All Activities)
-- ============================================

INSERT INTO packing_rules (weather_condition, min_temperature, max_temperature, activity_type, item_name, category, priority, notes, quantity_adjustable, base_quantity)
VALUES
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Passport', 'DOCUMENTS', 1, 'Check expiration date', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Travel Insurance', 'DOCUMENTS', 1, 'Print a copy', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Visa', 'DOCUMENTS', 1, 'Check requirements', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Flight Tickets', 'DOCUMENTS', 1, 'Print or download', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Hotel Booking', 'DOCUMENTS', 1, 'Print confirmation', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'First Aid Kit', 'MEDICAL', 1, 'Basic medical supplies', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Medications', 'MEDICAL', 1, 'Prescription and OTC', false, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Phone Charger', 'ELECTRONICS', 1, 'With cable', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Power Bank', 'ELECTRONICS', 2, 'For on-the-go charging', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Reusable Water Bottle', 'GEAR', 2, 'Stay hydrated', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Travel Pillow', 'GEAR', 3, 'For flights/bus rides', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Eye Mask', 'GEAR', 3, 'For sleeping', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Earplugs', 'GEAR', 3, 'For noise reduction', true, 1),
    ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Snacks', 'OTHER', 3, 'For travel days', true, 3);