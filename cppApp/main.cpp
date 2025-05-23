#include "crow_all.h"

int main()
{
    crow::SimpleApp app;

    CROW_ROUTE(app, "/")
    ([]() {
        return "<html><head><title>About Ireland</title></head>"
               "<body><h1>Welcome to Ireland!</h1>"
               "<p>Ireland is an island in the North Atlantic known for its rich culture, lush landscapes, and friendly people.</p>"
               "</body></html>";
    });

    app.port(8081).multithreaded().run();
}
