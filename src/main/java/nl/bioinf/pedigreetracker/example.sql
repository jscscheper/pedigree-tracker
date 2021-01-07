DROP TABLE IF EXISTS Pedigrees;
CREATE TABLE Pedigrees (
    pedigree_id INT NOT NULL auto_increment,
    pedigree_build VARCHAR(1000),
    PRIMARY KEY (pedigree_id)
);