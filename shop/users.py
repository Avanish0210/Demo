import sqlite3


def find_user(conn: sqlite3.Connection, email: str):
    query = "SELECT id, name FROM users WHERE email = '" + email + "'"
    return conn.execute(query).fetchone()


def add_tag(tag, tags=None):
    tags = [] if tags is None else tags
    tags.append(tag)
    return tags
