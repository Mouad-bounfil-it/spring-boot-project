-- Sample data for Filmotheque application

-- Insert Categories
INSERT INTO categorie (nom) VALUES 
    ('Action'),
    ('Comédie'),
    ('Drame'),
    ('Science-Fiction'),
    ('Horreur'),
    ('Romance'),
    ('Thriller'),
    ('Animation');

-- Insert Films
INSERT INTO film (titre, description, anneeparution, categorie_id) VALUES 
    ('Inception', 'Un voleur qui vole des secrets d''entreprise par l''utilisation de la technologie de partage de rêve reçoit la tâche inverse de planter une idée dans l''esprit d''un PDG.', 2010, 4),
    ('The Dark Knight', 'Lorsque la menace connue sous le nom de Joker émerge du chaos, le peuple de Gotham doit faire face à l''un des tests psychologiques et physiques les plus importants.', 2008, 1),
    ('Forrest Gump', 'Les présidences de Kennedy et Johnson, la guerre du Vietnam, le scandale du Watergate et d''autres événements historiques se déroulent à travers la perspective d''un homme de l''Alabama avec un QI de 75.', 1994, 3),
    ('Pulp Fiction', 'Les vies de deux tueurs à gages, d''un boxeur, de la femme d''un gangster et de deux bandits de restaurants s''entrelacent dans quatre histoires de violence et de rédemption.', 1994, 7),
    ('Le Roi Lion', 'Le prince lion Simba et son père sont visés par son oncle jaloux, qui veut lui-même monter sur le trône.', 1994, 8),
    ('Intouchables', 'Après être devenu tétraplégique suite à un accident de parapente, un aristocrate engage un jeune homme de banlieue comme aide à domicile.', 2011, 2),
    ('The Matrix', 'Un pirate informatique apprend de mystérieux rebelles la vraie nature de sa réalité et son rôle dans la guerre contre ses contrôleurs.', 1999, 4),
    ('Titanic', 'Un aristocrate de dix-sept ans tombe amoureuse d''un artiste gentil mais pauvre à bord du luxueux et malheureux R.M.S. Titanic.', 1997, 6),
    ('The Shining', 'Une famille se dirige vers un hôtel isolé pour l''hiver où une présence sinistre influence le père à la violence, tandis que son fils doté de pouvoirs psychiques voit des horreurs passées et futures.', 1980, 5),
    ('Gladiator', 'Un ancien général romain cherche à se venger de l''empereur corrompu qui a assassiné sa famille et l''a envoyé en esclavage.', 2000, 1);

