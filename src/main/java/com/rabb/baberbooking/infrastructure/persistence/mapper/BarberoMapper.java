package com.rabb.barberbooking.infrastructure.persistence.mapper;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.persistence.entity.BarberoEntity;

public final class BarberoMapper {

    private BarberoMapper() {
    }

    public static BarberoEntity toEntity(Barbero barbero) {
        if (barbero == null) {
            return null;
        }

        return new BarberoEntity(
                barbero.getId(),
                barbero.getNombre(),
                barbero.getTelefono()
        );
    }

    public static Barbero toDomain(BarberoEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Barbero(
                entity.getId(),
                entity.getNombre(),
                entity.getTelefono()
        );
    }
}
