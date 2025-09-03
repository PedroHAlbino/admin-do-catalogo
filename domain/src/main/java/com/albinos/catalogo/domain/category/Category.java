package com.albinos.catalogo.domain.category;

import com.albinos.catalogo.domain.AggregateRoot;
import com.albinos.catalogo.domain.validation.ValidationHandler;

import java.time.Instant;
import java.util.UUID;

public class Category extends AggregateRoot<CategoryID> {


    private String name;
    private String description;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deleteAt;

    private Category(final CategoryID anId,final String aName,
                    final String aDescription, final boolean isActive,
                    final Instant aCreatedAt,final Instant aUpdatedAt,
                    final Instant aDeleteAt)
    {
        super(anId);
        this.name = aName;
        this.description = aDescription;
        this.active = isActive;
        this.createdAt =  aCreatedAt;
        this.updatedAt = aUpdatedAt;
        this.deleteAt = aDeleteAt;
    }

    public static Category newCategory(final String aName,
                                       final String aDescription,
                                       final boolean isActive){
        final var id = CategoryID.unique();
        final var now = Instant.now();
        final var deleteAt = isActive ? null : now;
        return new Category(id, aName, aDescription, isActive, now, now, deleteAt);
    }

    @Override
    public void validate(ValidationHandler handler) {
        new CategoryValidator(this, handler).validate();
    }


    public Category activate(){
        this.deleteAt = null;
        this.active = true;
        this.updatedAt = Instant.now();
        return this;
    }

    public Category deactivate(){
        if (getDeleteAt() == null) {
            this.deleteAt = Instant.now();
        }
        this.active = false;
        this.updatedAt = Instant.now();
        return this;
    }

    public Category update(final String aName, final String aDescription, final boolean isActive ){

        if (isActive) {
            activate();
        }else{
            deactivate();
        }
        this.name = aName;
        this.description = aDescription;
        this.updatedAt = Instant.now();
        return this;
    }

    public CategoryID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Instant getDeleteAt() {
        return deleteAt;
    }
}
