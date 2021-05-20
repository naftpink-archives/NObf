package xyz.naftus.obf.transformers.impl.strings;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import xyz.naftus.obf.transformers.Transformer;

import java.util.Base64;
import java.util.Map;

public class Base64Transformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        classNodeMap.values().forEach(classNode -> {
            classNode.methods.forEach(methodNode -> {
                for(AbstractInsnNode insn : methodNode.instructions.toArray()) {
                    if(insn instanceof LdcInsnNode) {
                        LdcInsnNode ldc = (LdcInsnNode)insn;
                        if(insn.getNext() != null && insn.getNext() instanceof MethodInsnNode) {
                            if (ldc.cst instanceof String) {
                                if (((String) ldc.cst).length() <= 10) {
                                    ldc.cst = encode((String) ldc.cst);
                                    methodNode.instructions.remove(insn.getNext());
                                }
                            }
                        }
                    }
                }
            });
        });
    }
    public static String encode(String string) {
        byte[] bytes = Base64.getMimeEncoder().encode(string.getBytes());
        return new String(bytes);
    }
}