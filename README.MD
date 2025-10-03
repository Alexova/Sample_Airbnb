Simple playground project that calls MongoDB database.
The goal of this project is playing with Docker.
The project runs in Docker container on port 8080 and has 5005 port open for debug.
Tried running integration tests using a real database running in Docker.
Attempted TDD approach to writing code.
Also played a bit with Gradle to create shortcuts for starting and stopping containers for Mongo and the app itself.
Logs are written both in logs folder and to the terminal.

-----------------------------------------------------------------
Data model is a sample dataset provided by mongo.

Import dataset from https://github.com/neelabalan/mongodb-sample-dataset.
Clone the repository, run in docker as described in README.MD for MongoDb Sample project.

docker network create shared
docker network connect shared mongo

use gradle command startAll to run both containers

./gradlew spotlessApply - apply formatting in spotless 
