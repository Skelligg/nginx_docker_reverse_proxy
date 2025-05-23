FROM gcc:13

WORKDIR /app

RUN apt-get update && apt-get install -y \
    cmake \
    libboost-system-dev \
    libboost-thread-dev \
    libasio-dev\
    && rm -rf /var/lib/apt/lists/*

COPY crow_all.h /app/
COPY main.cpp /app/

RUN g++ main.cpp -o app -lpthread -lboost_system -lboost_thread

EXPOSE 8081

CMD ["./app"]

