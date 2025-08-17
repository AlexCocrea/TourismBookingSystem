package Tema1;

import java.util.Optional;

/**
 * CRUD operations repository interface
 * @param <ID> - type E must have an attribute of type ID
 * @param <E> - type of entities saved in repository
 */
public interface Repository<ID, E extends BEntity<ID>> {

    /**
     * Find an entity by its ID
     * @param id - the ID of the entity to be returned (must not be null)
     * @return an {@code Optional} encapsulating the entity with the given ID
     * @throws IllegalArgumentException if the given ID is null.
     */
    Optional<E> findOne(ID id);

    /**
     * Get all entities
     * @return an iterable collection of all entities
     */
    Iterable<E> findAll();

    /**
     * Save an entity
     * @param entity - the entity to be saved (must not be null)
     * @return an {@code Optional} - null if the entity was saved,
     * the entity itself (if the ID already exists)
     * @throws ValidationException if the entity is not valid
     * @throws IllegalArgumentException if the given entity is null.
     */
    Optional<E> save(E entity);

    /**
     * Removes the entity with the specified ID
     * @param id - the ID of the entity to be removed (must not be null)
     * @return an {@code Optional} - null if no entity with the given ID was found,
     * otherwise returns the removed entity.
     * @throws IllegalArgumentException if the given ID is null.
     */
    Optional<E> delete(ID id);

    /**
     * Update an existing entity
     * @param entity - the entity to be updated (must not be null)
     * @return an {@code Optional} - null if the entity was updated successfully,
     * otherwise (e.g. the entity ID does not exist) returns the entity.
     * @throws IllegalArgumentException if the given entity is null.
     * @throws ValidationException if the entity is not valid.
     */
    Optional<E> update(E entity);
}
