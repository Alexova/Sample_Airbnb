Import dataset from https://github.com/neelabalan/mongodb-sample-dataset. 
Clone the repository, run in docker from README.MD.

docker network create shared
docker network connect shared mongo

use gradle command startAll to run both containers
