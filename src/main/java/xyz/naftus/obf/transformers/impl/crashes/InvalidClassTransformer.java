package xyz.naftus.obf.transformers.impl.crashes;

import org.apache.commons.lang3.RandomUtils;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import xyz.naftus.obf.NObf;
import xyz.naftus.obf.transformers.Transformer;
import xyz.naftus.obf.utils.StringUtil;

import java.util.ArrayList;
import java.util.Map;

import static org.objectweb.asm.Opcodes.ACC_PUBLIC;
import static org.objectweb.asm.Opcodes.V1_8;

public class InvalidClassTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        ClassNode classNode = new ClassNode();
        classNode.visit(V1_8, ACC_PUBLIC, "<?php><sdd>" + StringUtil.generate(RandomUtils.nextInt(10, 25)) + "\\>", null, null, null);
        NObf.getInstance().getClasses().put(classNode.name, classNode);
    }
}