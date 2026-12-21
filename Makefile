.PHONY: build run test clean

build:
	javac -Xlint:all -d bin src/*.java

run: build
	java -cp bin QuickCartApp

test: build
	java -cp bin StoreTest

clean:
	rm -rf bin receipts

