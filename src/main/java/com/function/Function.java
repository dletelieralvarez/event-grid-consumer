package com.function;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.EventGridTrigger;
import com.microsoft.azure.functions.annotation.FunctionName;


/**
 * Azure Functions with HTTP Trigger.
 */
public class Function {    
    @FunctionName("EventGridConsumer")
    public void run(
        @EventGridTrigger(name = "event") String event,
        final ExecutionContext context
    ){
        context.getLogger().info("Evento recibido desde Event Grid:");
        context.getLogger().info(event);
    }
}
