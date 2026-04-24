# Spring-MCP
Crear un MCP en Spring

Se conecta a por ejemplo a Claude y se pregunta sobre Heroes de Marvel.

En el @SpringBootApplication tienes que meter lo siguiente para que el MCP use ese servicio
````
@Bean
    public ToolCallbackProvider userTool(HeroeService heroeService){
        return MethodToolCallbackProvider.builder().toolObjects(heroeService).build();
    }
````
En el servicio HeroeService, tienes que meter @Tool para la funcion sea como un endpoint del MCP
````
 @Tool(description = "Lista todos los superheroes de marvel")
    public List<Heroe> findAll() {
        return heroes;
    }
````
Al preguntar, por ejemplo a Claude sobre los heroes, lee la descripción y sabe a función tiene que ir.

He metido a Super López, para que al preguntar me lo muestre y saber que va a mi MCP Server.
La primera vez que vaya a una función Claude te va a pedir permiso.