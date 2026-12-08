-- Demo data. Category ids: 1 Novel, 2 Science Fiction, 3 Poetry, 4 Fantasy, 5 History (no books yet)
INSERT INTO categories (name, description) VALUES
    ('Novel',           'Classic and modern novels'),
    ('Science Fiction', 'Space, future and technology'),
    ('Poetry',          'Poems and epic poems'),
    ('Fantasy',         'Magic and imaginary worlds'),
    ('History',         'Non-fiction about the past');

INSERT INTO books (title, author, publication_year, pages, category_id) VALUES
    ('Quo Vadis',               'Henryk Sienkiewicz',  1896, 600, 1),
    ('Pride and Prejudice',     'Jane Austen',         1813, 432, 1),
    ('Crime and Punishment',    'Fyodor Dostoevsky',   1866, 671, 1),
    ('The Doll',                'Boleslaw Prus',       1890, 680, 1),
    ('Solaris',                 'Stanislaw Lem',       1961, 204, 2),
    ('The Cyberiad',            'Stanislaw Lem',       1965, 295, 2),
    ('The Time Machine',        'H. G. Wells',         1895, 118, 2),
    ('Dune',                    'Frank Herbert',       1965, 688, 2),
    ('Pan Tadeusz',             'Adam Mickiewicz',     1834, 400, 3),
    ('Leaves of Grass',         'Walt Whitman',        1855, 145, 3),
    ('The Hobbit',              'J. R. R. Tolkien',    1937, 310, 4),
    ('The Last Wish',           'Andrzej Sapkowski',   1993, 288, 4),
    ('A Wizard of Earthsea',    'Ursula K. Le Guin',   1968, 183, 4);
