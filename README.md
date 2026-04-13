homework-project-utils-2025-examples
====================================

Examples to demonstrate how to use the [homework-project-utils-2026](https://github.com/INBPM0420L/homework-project-utils-2026/) library.

## Documentation

* [Javadoc](https://jeszy75.github.io/homework-project-utils-2026-examples/)

## Building the Code

Building the project needs access to [GitHub Packages](https://docs.github.com/en/packages).

Note that GitHub Packages requires authentication using a personal access token (classic) that can be created [here](https://github.com/settings/tokens).

> [!IMPORTANT]
> You must create a personal access token (PAT) with the `read:packages` scope.

Your PAT must be kept in a [`settings.xml`](https://maven.apache.org/settings.html) file as follows:

```xml
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 http://maven.apache.org/xsd/settings-1.0.0.xsd">
    <servers>
        <server>
            <id>github</id>
            <username><!-- Your GitHub username --></username>
            <password><!-- Your GitHub personal access token (classic) --></password>
        </server>
    </servers>
</settings>
```

The `settings.xml` file must be placed in the `.m2` directory in your home directory, i.e., in the same directory that stores your local Maven repository.

> [!TIP]
> Alternatively, you can skip setting up a `settings.xml` file by making a clone of the [homework-project-utils-2026](https://github.com/INBPM0420L/homework-project-utils-2026/) project, and installing its artifact into your local repository with `mvn install`.
