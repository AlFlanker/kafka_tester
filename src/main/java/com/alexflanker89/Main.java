package com.alexflanker89;

import com.alexflanker89.event.DocumentEventInfo;
import com.alexflanker89.event.DocumentEventInfo.DocumentAttributes;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DocumentEventInfo info = new DocumentEventInfo(
                LocalDateTime.now(),
                "SYS",
                "GUID-1",
                "Subsystem",
                "TYPE1",
                "TypeName",
                "NEW",
                "Org",
                List.of("user1", "user2"),
                DocumentAttributes.builder()
                        .docDate(LocalDateTime.now())
                        .docNum("123")
                        .tofk("TOFK")
                        .account("ACC")
                        .tofkReceptionTime(LocalDateTime.now())
                        .build()
        );
        System.out.println(info);
    }
}
