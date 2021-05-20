package xyz.naftus.obf.transformers.impl;

import xyz.naftus.obf.transformers.Transformer;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Map;

import static org.objectweb.asm.Opcodes.*;

public class WatermarkTransformer extends Transformer {


    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        classNodeMap.values().forEach(classNode -> {
            classNode.methods.add(createMethod(classNode));
        });
    }


    public MethodNode createMethod(ClassNode classNode) {
        MethodNode mv = new MethodNode(ACC_PUBLIC, "Obf_by_naftus", "()V", null, null);;
        mv.visitCode();
        Label l0 = new Label();
        mv.visitLabel(l0);
        mv.visitLineNumber(27, l0);
        mv.visitFieldInsn(GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        mv.visitLdcInsn("Obf by naftus");
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/io/PrintStream", "println", "(Ljava/lang/String;)V", false);
        Label l1 = new Label();
        mv.visitLabel(l1);
        mv.visitLineNumber(28, l1);
        mv.visitInsn(RETURN);
        Label l2 = new Label();
        return mv;
    }
}