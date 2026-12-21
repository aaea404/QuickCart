# QuickCart

QuickCart is a Java console store application that demonstrates object-oriented
design through inheritance, interfaces, encapsulation, composition, custom
exceptions, and immutable order snapshots.

## Features

- Login flows for customers, employees, and business representatives
- Product catalog loaded from `catalog.txt`
- Shopping cart capacity and stock validation
- Discounts, checkout, receipts, order history, and sales reports
- Polymorphic user sessions and custom exception handling

## Requirements

- JDK 17 or newer
- Maven 3.9+ (optional; a `Makefile` is provided for plain Java builds)

## Run

From the project root:

```sh
make run
```

Without Make:

```sh
javac -Xlint:all -d bin src/*.java
java -cp bin QuickCartApp
```

With Maven:

```sh
mvn exec:java
```

The application reads `catalog.txt` from the project root. Shopper checkout
creates receipt files under `receipts/`.

## Test

```sh
mvn test
```

The manual smoke test can also be run with:

```sh
make test
```

## Project structure

```text
src/       Application source files
test/      JUnit tests
docs/      UML diagrams
.github/   CI and repository templates
catalog.txt Sample product catalog
```

## UML

- [QuickCart class diagram](docs/QuickCart-Class-Diagram.pdf)
- [QuickCart exception hierarchy](docs/QuickCart-Exceptions.pdf)

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). Please follow the
[Code of Conduct](CODE_OF_CONDUCT.md).

## Security

See [SECURITY.md](SECURITY.md) before reporting a vulnerability.

## License

This project is licensed under the [MIT License](LICENSE).
