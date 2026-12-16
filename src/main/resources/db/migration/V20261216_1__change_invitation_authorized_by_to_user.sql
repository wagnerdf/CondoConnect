ALTER TABLE condominium_invitation
DROP CONSTRAINT fke8bsri1aryh4opu6bkjwdbr5e;

ALTER TABLE condominium_invitation
ADD CONSTRAINT fk_invitation_authorized_by_user
FOREIGN KEY (authorized_by)
REFERENCES users(id);