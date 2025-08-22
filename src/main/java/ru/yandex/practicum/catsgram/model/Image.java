package ru.yandex.practicum.catsgram.model;

import lombok.ToString;
import lombok.EqualsAndHashCode;
import lombok.Setter;
import lombok.Getter;

@ToString
@Getter
@Setter
@EqualsAndHashCode(of = { "id" })
public class Image {
    private Long id;
    private long postId;
    private String originalFileName;
    private String filePath;
}
