DROP TABLE IF EXISTS Users;
CREATE TABLE Users (
    user_id INT NOT NULL auto_increment,
    user_name varchar(100),
    user_password varchar(100),
    user_email varchar(225),
    user_role varchar(100),
    PRIMARY KEY (user_id)
);

DROP TABLE IF EXISTS Pedigrees;
CREATE TABLE Pedigrees (
    pedigree_id INT NOT NULL auto_increment,
    pedigree_title varchar(100),
    created_date DATE,
    pedigree_data JSON,
    PRIMARY KEY (pedigree_id)
);

DROP TABLE IF EXISTS Userpedigree;
CREATE TABLE Userpedigree (
    user_id INT,
    pedigree_id INT,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (pedigree_id) REFERENCES Pedigrees(pedigree_id)
);