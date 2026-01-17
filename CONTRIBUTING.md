# Contributing to AI Civilization

Thank you for your interest in contributing! This document provides guidelines and information for contributors.

## Development Setup

1. Clone the repository
2. Install Java 17 or later
3. Run `./gradlew build` to build the project

## Code Style

- Use 4-space indentation
- Follow Java naming conventions
- Write meaningful class and method names
- Add JavaDoc comments to public methods

## Submitting Changes

1. Create a new branch for your feature (`git checkout -b feature/new-feature`)
2. Commit your changes (`git commit -am 'Add new feature'`)
3. Push to the branch (`git push origin feature/new-feature`)
4. Create a Pull Request with description of changes

## Architecture Guidelines

- Keep systems loosely coupled
- Use enums for state/trait types
- Implement proper cleanup/memory management
- Add tests for new systems
- Document complex algorithms

## Testing

- Create test cases for new features
- Update SystemTest.java with demonstrations
- Test integration between systems

## Reporting Issues

- Check existing issues first
- Provide detailed reproduction steps
- Include version and system information

---

Happy coding! 🚀
