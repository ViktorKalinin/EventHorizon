//package com.example.event.eventhorizon.advice;
//
//import com.example.event.eventhorizon.model.dto.TaskDto;
//import com.example.event.eventhorizon.model.dto.error.ErrorDto;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Slf4j
//@RestControllerAdvice
//@RequiredArgsConstructor
//public class EventExceptionHandler {
//
//    private void createErrorLog(Exception ex) {
//        log.error(ex.getMessage() + "\n" + Arrays.toString(ex.getStackTrace()));
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<TaskDto> handleAllExceptions(Exception ex) {
//        createErrorLog(ex);
//
//        ErrorDto errorDto = new ErrorDto(
//                HttpStatus.INTERNAL_SERVER_ERROR.toString(),
//                "Internal server error: " + ex.getMessage());
//    }
//}
