-- Create an admin user
INSERT INTO users (id, email, password, name, role, created_at) 
VALUES (nextval('user_id_seq'), 'admin@blog.com', 'admin123', 'Admin', 'ADMIN', CURRENT_TIMESTAMP);

-- Create a sample post
INSERT INTO posts (id, title, slug, content, created_by, created_at)
VALUES (nextval('post_id_seq'), 'Introduction', 'welcome', 'This is my first post!', 1, CURRENT_TIMESTAMP);

-- Create a sample comment
INSERT INTO comments (id, post_id, name, email, content, created_at)
VALUES (nextval('comment_id_seq'), 1, 'First Commenter', 'first@email.com', 'Great blog!', CURRENT_TIMESTAMP);