package com.dauphine.blogger.dto;

import java.util.UUID;

public record CreationPostRequest(String title, String content, UUID categoryId) {
}
