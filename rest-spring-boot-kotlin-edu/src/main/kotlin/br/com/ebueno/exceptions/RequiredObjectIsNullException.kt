package br.com.ebueno.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus
import java.lang.RuntimeException

@ResponseStatus(HttpStatus.BAD_REQUEST)
class RequiredObjectIsNullException(exception: String?): RuntimeException(exception) {
}