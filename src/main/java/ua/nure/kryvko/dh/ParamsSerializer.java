package ua.nure.kryvko.dh;

import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

@JacksonComponent
public class ParamsSerializer extends ValueSerializer<DHParams> {
        @Override
        public void serialize(DHParams value, JsonGenerator jgen, SerializationContext context) {
            jgen.writeStartObject();
            jgen.writeStringProperty("p", DHParams.p().toString());
            jgen.writeStringProperty("g", DHParams.g().toString());
            jgen.writeEndObject();
    }
}
