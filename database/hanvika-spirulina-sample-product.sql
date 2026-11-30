-- Sample leaflet data for the local Hanvika QR verification product.
-- Run against the same schema configured by the application.
USE synergycodegen;

UPDATE CENTRAL_DB_PRODUCT_MASTER
SET GAZETTE_NOTIFICATION = 'S.O 2346 (E) Dated 26-05-2025',
    PRODUCT_CATEGORY = 'Botanical Extract',
    PRODUCT_NAME = 'Spirulina 10% (Liquid)',
    PRODUCT_TECHNICAL_NAME = 'Spirulina 10% (Liquid)',
    LIC_NUMBER = '1990249',
    COMPOSITION_DETAILS = 'Spirulina powder per cent. by weight, min|10~Propylene glycol per cent. by weight, min|5~Lignin sulfonate per cent. by weight, min|5~Polysaccharide per cent. by weight, min|0.1~Citric acid per cent. by weight, min|0.1~Water per cent. by weight|QS~Total (per cent.)|100',
    SPECIFICATION_DETAILS = 'Protein per cent. by weight, min|6~Specific gravity|1.00 - 1.10~pH (1% aqueous solution)|6.0 - 9.0~Solubility (as suspension) per cent., min|80',
    CROP_NAME = 'Tomato,Chilli',
    DOSAGE = 'Two foliar sprays at 750 ml/ha',
    LEAFLET_PATH = '/ProductLeafLetPdfs/hanvika-spirulina-leaflet.jpg'
WHERE QR_UID = '9d9bdf4f-eb25-11f1-b910-00090faa0001';
