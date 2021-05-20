package xyz.naftus.obf.transformers;

import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.analysis.AnalyzerException;

import java.util.Map;

public abstract class Transformer {

    public abstract void open(Map<String, ClassNode> classNodeMap) throws AnalyzerException;
}
