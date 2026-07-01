-- Clear existing data
DELETE FROM packing_rules;

-- Insert comprehensive packing rules
INSERT INTO packing_rules (
    weather_condition, min_temperature, max_temperature,
    activity_type, item_name, category, priority, notes,
    quantity_adjustable, base_quantity
) VALUES
-- CITY SIGHTSEEING Rules
('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Compact Umbrella', 'GEAR', 1, 'Keep in day bag', true, 1),
('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Waterproof Jacket', 'CLOTHING', 1, 'Lightweight and packable', true, 1),
('RAIN', NULL, NULL, 'CITY_SIGHTSEEING', 'Waterproof Shoes', 'FOOTWEAR', 2, 'Comfortable for walking', true, 1),
('CLEAR', 20, 35, 'CITY_SIGHTSEEING', 'Sunscreen SPF 30+', 'TOILETRIES', 1, 'Reapply every 2 hours', true, 1),
('CLEAR', 20, 35, 'CITY_SIGHTSEEING', 'Wide-brim Hat', 'CLOTHING', 2, 'UV protection', true, 1),
('CLEAR', 20, 35, 'CITY_SIGHTSEEING', 'Sunglasses', 'GEAR', 1, 'Polarized recommended', true, 1),
('CLEAR', 10, 20, 'CITY_SIGHTSEEING', 'Light Jacket', 'CLOTHING', 1, 'For cooler evenings', true, 1),
('CLEAR', 10, 20, 'CITY_SIGHTSEEING', 'Scarf', 'CLOTHING', 2, 'Can also be used as accessory', true, 1),
('CLEAR', 0, 10, 'CITY_SIGHTSEEING', 'Warm Coat', 'CLOTHING', 1, 'Heavy winter coat', true, 1),
('CLEAR', 0, 10, 'CITY_SIGHTSEEING', 'Gloves', 'CLOTHING', 2, 'Thermal gloves', true, 1),
('SNOW', NULL, 0, 'CITY_SIGHTSEEING', 'Winter Boots', 'FOOTWEAR', 1, 'Insulated and waterproof', true, 1),
('SNOW', NULL, 0, 'CITY_SIGHTSEEING', 'Thermal Socks', 'CLOTHING', 1, 'Merino wool', true, 3),
('SNOW', NULL, 0, 'CITY_SIGHTSEEING', 'Face Mask', 'GEAR', 2, 'For cold wind protection', true, 1),

-- BEACH Rules
('CLEAR', 25, 45, 'BEACH', 'Swim Trunks/Swimsuit', 'CLOTHING', 1, 'Quick-dry material', true, 2),
('CLEAR', 25, 45, 'BEACH', 'Beach Towel', 'GEAR', 1, 'Large quick-dry towel', true, 1),
('CLEAR', 25, 45, 'BEACH', 'Sunscreen SPF 50+', 'TOILETRIES', 1, 'Water-resistant', true, 1),
('CLEAR', 25, 45, 'BEACH', 'Beach Bag', 'GEAR', 1, 'Waterproof/dry bag', true, 1),
('CLEAR', 25, 45, 'BEACH', 'Flip Flops', 'FOOTWEAR', 1, 'Comfortable and durable', true, 1),
('CLEAR', 25, 45, 'BEACH', 'Wide-brim Sun Hat', 'CLOTHING', 2, 'With neck coverage', true, 1),
('CLEAR', 25, 45, 'BEACH', 'Cooler Bag', 'GEAR', 2, 'For drinks and snacks', false, 1),

-- HIKING Rules
('RAIN', NULL, NULL, 'HIKING', 'Waterproof Jacket', 'CLOTHING', 1, 'Breathable gore-tex', true, 1),
('RAIN', NULL, NULL, 'HIKING', 'Hiking Boots', 'FOOTWEAR', 1, 'Waterproof with ankle support', true, 1),
('RAIN', NULL, NULL, 'HIKING', 'Quick-dry Socks', 'CLOTHING', 1, 'Take multiple pairs', true, 3),
('CLEAR', 15, 30, 'HIKING', 'Hiking Backpack', 'GEAR', 1, '20-30L day pack', false, 1),
('CLEAR', 15, 30, 'HIKING', 'Water Bottle', 'GEAR', 1, '1-2L capacity', true, 1),
('CLEAR', 15, 30, 'HIKING', 'Snacks', 'OTHER', 2, 'Energy bars, trail mix', true, 3),
('CLEAR', 5, 15, 'HIKING', 'Base Layer', 'CLOTHING', 1, 'Merino wool or synthetic', true, 2),
('CLEAR', 5, 15, 'HIKING', 'Fleece Jacket', 'CLOTHING', 1, 'Mid-layer insulation', true, 1),
('WINDY', NULL, NULL, 'HIKING', 'Windbreaker', 'CLOTHING', 1, 'Wind-resistant shell', true, 1),
('WINDY', NULL, NULL, 'HIKING', 'Beanie', 'CLOTHING', 2, 'Warm hat', true, 1),

-- BUSINESS Rules
('CLEAR', 15, 30, 'BUSINESS', 'Business Suit', 'CLOTHING', 1, 'Wrinkle-resistant', true, 1),
('CLEAR', 15, 30, 'BUSINESS', 'Dress Shoes', 'FOOTWEAR', 1, 'Comfortable for walking', true, 1),
('CLEAR', 15, 30, 'BUSINESS', 'Laptop', 'ELECTRONICS', 1, 'With charger', false, 1),
('CLEAR', 15, 30, 'BUSINESS', 'Portable Charger', 'ELECTRONICS', 2, 'For phone and devices', true, 1),
('RAIN', NULL, NULL, 'BUSINESS', 'Umbrella', 'GEAR', 1, 'Compact travel umbrella', true, 1),
('RAIN', NULL, NULL, 'BUSINESS', 'Waterproof Briefcase', 'GEAR', 1, 'Protect documents/laptop', false, 1),

-- SKIING Rules
('SNOW', NULL, -5, 'SKIING', 'Thermal Underwear', 'CLOTHING', 1, 'Merino wool', true, 2),
('SNOW', NULL, -5, 'SKIING', 'Ski Goggles', 'GEAR', 1, 'Anti-fog with UV protection', true, 1),
('SNOW', NULL, -5, 'SKIING', 'Ski Helmet', 'GEAR', 1, 'Safety first', false, 1),
('SNOW', NULL, -5, 'SKIING', 'Ski Gloves', 'CLOTHING', 1, 'Waterproof insulated', true, 1),
('SNOW', NULL, -5, 'SKIING', 'Ski Socks', 'CLOTHING', 1, 'Tall wool socks', true, 3),
('SNOW', NULL, -5, 'SKIING', 'Neck Gaiter', 'CLOTHING', 2, 'Face protection', true, 1),

-- CRUISE Rules
('CLEAR', 20, 35, 'CRUISE', 'Evening Dress', 'CLOTHING', 1, 'Formal wear for dinner', true, 1),
('CLEAR', 20, 35, 'CRUISE', 'Swimwear', 'CLOTHING', 1, 'Multiple sets', true, 2),
('CLEAR', 20, 35, 'CRUISE', 'Cruise Card Holder', 'GEAR', 1, 'For onboard ID', false, 1),
('RAIN', NULL, NULL, 'CRUISE', 'Rain Jacket', 'CLOTHING', 1, 'Lightweight packable', true, 1),
('RAIN', NULL, NULL, 'CRUISE', 'Non-slip Shoes', 'FOOTWEAR', 1, 'For wet decks', true, 1);

-- Add some general travel essentials
INSERT INTO packing_rules (
    weather_condition, min_temperature, max_temperature,
    activity_type, item_name, category, priority, notes,
    quantity_adjustable, base_quantity
) VALUES
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Passport', 'DOCUMENTS', 1, 'Check expiration date', false, 1),
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Travel Insurance', 'DOCUMENTS', 1, 'Print a copy', false, 1),
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'First Aid Kit', 'MEDICAL', 1, 'Basic medical supplies', false, 1),
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Phone Charger', 'ELECTRONICS', 1, 'With cable', true, 1),
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Power Bank', 'ELECTRONICS', 2, 'For on-the-go charging', true, 1),
      ('CLEAR', NULL, NULL, 'CITY_SIGHTSEEING', 'Reusable Water Bottle', 'GEAR', 2, 'Stay hydrated', true, 1);