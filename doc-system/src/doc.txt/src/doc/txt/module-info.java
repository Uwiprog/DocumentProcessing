module doc.txt {
    requires doc.core;
    provides doc.core.documentProcessor with doc.txt.plainTextProcessor;
}
