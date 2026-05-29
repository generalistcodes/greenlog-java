help:
    @just --list

test:
    mvn test -q

drill: test
    @echo "[greenlog] drill complete"

clean:
    mvn clean -q

status:
    @echo "[greenlog] check kimmonzon/langrank for scores"
