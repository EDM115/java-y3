# `java-y3`
Third-year Java work, where the exercises branch into two moods : design-pattern practice and more "real app" tooling. Some folders are plain Java pattern exercises, while `TP1` is a Docker/Maven microservice stack with Spring-ish structure, MySQL, and multiple services.  
The later TP folders are compact but concept-heavy : builders around house parts, custom list abstractions, decorators/notifications, and logging wrappers. It is less about learning syntax and more about recognizing shapes in code.  
For the microservice TP, start with its own README and compose file :
```bash
cd TP1
docker-compose up --build
```
For the plain Java TPs, compile and run from the TP folder like usual with `javac *.java`, then the local `Main`/scenario class.
