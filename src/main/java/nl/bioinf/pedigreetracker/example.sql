DROP TABLE IF EXISTS Pedigree;

CREATE TABLE Nodes (
                       node_id INT NOT NULL auto_increment,
                       name VARCHAR(100) NOT NULL,
                       age CHAR(2),
                       date_of_birth Date,
                       gender BOOLEAN NOT NULL,
                       sick BOOLEAN NOT NULL,
                       deceased BOOLEAN NOT NULL,
                       reproduction VARCHAR(100),
                       relationship VARCHAR(100),
                       PRIMARY KEY(node_id)
);

DROP TABLE IF EXISTS Pedigrees;

CREATE TABLE Pedigrees (
    pedigree_id INT NOT NULL auto_increment,
    user_id INT,
    node_id INT,
    pedigree_title VARCHAR(100),
    dateConstructed DATE NOT NULL,
    PRIMARY KEY (pedigree_id),
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (node_id) REFERENCES Nodes(node_id)
);