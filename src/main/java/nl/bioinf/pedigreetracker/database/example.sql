DROP TABLE IF EXISTS Users;
CREATE TABLE Users (
    user_id INT NOT NULL auto_increment,
    user_name varchar(100) NOT NU,
    user_password varchar(100),
    user_email varchar(225),
    user_role varchar(100),
    PRIMARY KEY (user_id)
);

DROP TABLE IF EXISTS Pedigrees;
CREATE TABLE Pedigrees (
    pedigree_id INT NOT NULL auto_increment,
    title VARCHAR(100),
    created_date DATE NOT NULL,
    last_modified DATE,
    notes VARCHAR(250),
    pedigree_data JSON NOT NULL,
    PRIMARY KEY (pedigree_id),
    user_id INT,
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
);