A backend REST API that processes weather CSV data, stores it in MongoDB, and provides powerful filtering and sorting endpoints for weather analysis.
 GET /weather

Retrieves all weather records stored in the MongoDB database without applying any filter or sorting.

 GET /weather?sort=temperature,desc

Fetches all weather data sorted by temperature in descending (or ascending) order using Spring Data sorting.

 GET /weather/condition/{type}

Returns weather records based on specific weather conditions such as Rain, Smoke, Clear, Thunder, etc.

 GET /weather/humidity/{value}

Filters and retrieves days where humidity level is greater than the given threshold value.

GET /weather/hot/{temp}

Returns weather entries where temperature exceeds the provided temperature limit.

 GET /weather/range?min=&max=

Fetches weather data that falls within a specified temperature range.

 GET /weather/rainy

Retrieves only those records where rainfall is recorded.

 GET /weather/snowy

Returns weather records where snowfall occurred.

 GET /weather/windy/{speed}

Filters days where wind speed is higher than the specified speed value.

