package xyz.naftus.obf.transformers.impl.strings;

import xyz.naftus.obf.transformers.Transformer;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;

import java.util.Map;

public class BadStringCantTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classMap) {
        classMap.values().forEach(classNode -> classNode.methods.forEach(methodNode -> {
            for (AbstractInsnNode abstractInsnNode : methodNode.instructions.toArray()) {
                if (abstractInsnNode instanceof MethodInsnNode) {
                    final MethodInsnNode insnNode = (MethodInsnNode) abstractInsnNode;
                    if (insnNode.owner.equals("java/lang/StringBuilder") && insnNode.name.equals("toString")) {
                        methodNode.instructions.insert(insnNode, new MethodInsnNode(Opcodes.INVOKESTATIC, "java/lang/String", "valueOf", "(Ljava/lang/Object;)Ljava/lang/String;", false));
                        methodNode.instructions.remove(insnNode);
                    }
                }
            }
        }));
    }

}
