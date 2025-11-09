package com.example.customerassistant.pojo;

import lombok.Data;

/**
 * @author pengzhong
 * @since 2025/11/9
 */
@Data
public class ChatForm {

    private Long memoryId;//对话id
    private String message;//用户问题

}
