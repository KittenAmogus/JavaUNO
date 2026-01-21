JC = javac
JAR = jar
J2ME = freej2me-plus

JCFLAGS = -Xlint:-options
JARFLAGS =
J2MEFLAGS =

SRCDIR = src
BUILDDIR = build
ASSETSDIR = assets

J2MEJARS = /usr/share/java/j2me
MICRO_JAR = $(J2MEJARS)/microemu-jsr.jar
MIDPAPI_JAR = $(J2MEJARS)/midpapi.jar
CLDCAPI_JAR = $(J2MEJARS)/cldcapi.jar
CLASSPATH = "$(MICRO_JAR):$(MIDPAPI_JAR):$(CLDCAPI_JAR):$(BUILDDIR)"


JAVASOURCES = $(shell find $(SRCDIR) -name '*.java')
JAVAOBJECTS_D = $(patsubst $(SRCDIR)/%.java,$(BUILDDIR)/%.class,$(JAVASOURCES))

MAIN = $(BUILDDIR)/com/kittenamogus/javauno/JavaUno.class

JAVAOBJECTS=$(JAVAOBJECTS_D:$(MAIN)=)


SRCDIRS = $(shell find $(SRCDIR) -mindepth 1 -type d)
BUILDDIRS = $(patsubst $(SRCDIR)/%,$(BUILDDIR)/%,$(SRCDIRS))


MANIFEST_FILE = Manifest.mf
JAR_FILE = JavaUno.jar


.PHONY: all clean run build jar

all: $(BUILDDIRS) build jar run clean

run: $(JAR_FILE)
	$(J2ME) $(J2MEFLAGS) file:/$(shell pwd)/$(JAR_FILE)

jar: $(JAVAOBJECTS) $(MAIN)
	$(JAR) $(JARFLAGS) cfm $(JAR_FILE) $(MANIFEST_FILE) -C $(BUILDDIR) .
	$(JAR) -uf $(JAR_FILE) $(ASSETSDIR)

$(MAIN): $(JAVAOBJECTS)
	@echo "--- COMPILING MAIN ---"
	$(JC) $(JCFLAGS) -cp $(CLASSPATH) -d $(BUILDDIR) $(patsubst $(BUILDDIR)/%.class,$(SRCDIR)/%.java,$@)

%.class:
	$(JC) $(JCFLAGS) -cp $(CLASSPATH) -d $(BUILDDIR) $(patsubst $(BUILDDIR)/%.class,$(SRCDIR)/%.java,$@)

clean:
	@rm -rf $(BUILDDIR)

$(BUILDDIRS):
	@mkdir -p $(BUILDDIRS)
