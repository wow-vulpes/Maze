JAVAC_FLAGS = --release 21 -encoding UTF-8 -Xlint:all

SRC_DIR = src/main/java
BUILD_DIR = build
MAIN_CLASS = org.example.MazeApp
INSTALL_DIR = install

TEST_LIB = lib/junit-platform-console-standalone-1.14.3.jar
TEST_RUNNER = org.junit.platform.console.ConsoleLauncher
TEST_SRC = src/test/MazeFindPathTest.java \
    src/test/MazeGeneratorTest.java

.PHONY: all install uninstall clean dvi dist tests run compile

all: tests

compile: $(BUILD_DIR)
	@echo "Compiling Java sources..."
	javac $(JAVAC_FLAGS) -d $(BUILD_DIR) \
		$(SRC_DIR)/org/example/MazeApp.java \
		$(SRC_DIR)/org/example/datalayer/Loader.java \
		$(SRC_DIR)/org/example/datalayer/Saver.java \
		$(SRC_DIR)/org/example/domain/MazeGenerator.java \
		$(SRC_DIR)/org/example/domain/MazeFindPath.java \
		$(SRC_DIR)/org/example/domain/MazeConfig.java \
		$(SRC_DIR)/org/example/presentation/MainFrame.java \
		$(SRC_DIR)/org/example/presentation/MazePanel.java \
		$(SRC_DIR)/org/example/presentation/MenuPanel.java \
		$(SRC_DIR)/org/example/presentation/SizeDialog.java \
		$(SRC_DIR)/org/example/presentation/PathDialog.java \
		$(SRC_DIR)/org/example/service/MazeService.java

$(BUILD_DIR):
	mkdir -p $(BUILD_DIR)

run: compile
	@echo "Starting Maze application..."
	java -cp $(BUILD_DIR) $(MAIN_CLASS)

install: compile
	@echo "Installing to $(INSTALL_DIR)..."
	mkdir -p $(INSTALL_DIR)
	cp -r $(BUILD_DIR) $(INSTALL_DIR)/
	@printf '#!/bin/sh\ncd %s\njava -cp build %s "$$@"\n' "$(INSTALL_DIR)" $(MAIN_CLASS) > maze
	chmod +x maze
	@echo "Installed locally!"
	@echo "Run './maze' to start."

uninstall:
	@echo "Uninstalling..."
	rm -f maze
	rm -rf $(INSTALL_DIR)
	@echo "Uninstalled."

clean:
	@echo "Cleaning build directory..."
	rm -rf $(BUILD_DIR)
	rm -rf maze-dist.tar.gz
	rm -rf doc
	rm -rf saves

dvi:
	@echo "Generating Javadoc..."
	javadoc -d doc -sourcepath $(SRC_DIR) -subpackages org -quiet

open-doc:
	xdg-open doc/index.html

dist: clean dvi
	@echo "Creating distribution package..."
	tar -czvf maze-dist.tar.gz lib src Makefile README.md doc 2>/dev/null || true

tests-compile: compile
	@echo "Compiling tests..."
	javac $(JAVAC_FLAGS) -cp $(BUILD_DIR):$(TEST_LIB) \
		-d $(BUILD_DIR) \
        $(TEST_SRC)

tests: tests-compile
	@echo "Running tests..."
	java -cp $(BUILD_DIR):$(TEST_LIB) $(TEST_RUNNER) \
        --scan-class-path \
        --details=summary \
        --fail-if-no-tests