package com.riquelmemr.simpletweet.model;

import com.riquelmemr.simpletweet.builder.UserBuilder;
import com.riquelmemr.simpletweet.enums.RoleEnum;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserTest {

    @Test
    void shouldBeAdminWhenHasAdminRole() {
        // Arrange
        User user = new UserBuilder()
                .withRoles(Set.of(new Role(RoleEnum.BASIC.name()), new Role(RoleEnum.ADMIN.name())))
                .build();

        // Act
        boolean isAdmin = user.isAdmin();

        // Assert
        assertTrue(isAdmin);
    }

    @Test
    void shouldNotBeAdminWhenHasOnlyBasicRole() {
        // Arrange
        User user = new UserBuilder()
                .withRoles(Set.of(new Role(RoleEnum.BASIC.name())))
                .build();

        // Act
        boolean isAdmin = user.isAdmin();

        // Assert
        assertFalse(isAdmin);
    }

    @Test
    void shouldNotBeAdminWhenHasNoRoles() {
        // Arrange
        User user = new UserBuilder().build();

        // Act
        boolean isAdmin = user.isAdmin();

        // Assert
        assertFalse(isAdmin);
    }
}
