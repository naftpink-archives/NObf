package xyz.naftus.obf.utils;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.util.Printer;
import org.objectweb.asm.util.Textifier;
import org.objectweb.asm.util.TraceMethodVisitor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;

import static org.objectweb.asm.Opcodes.*;

public class ObfUtils {

    public static boolean isMainMethod(MethodNode methodNode) {
        return methodNode.name.equals("main") && methodNode.desc.equals("([Ljava/lang/String;)V") && isPublic(methodNode.access) && isStatic(methodNode.access);
    }

    public static boolean isMainMethod_plg(MethodNode methodNode) {
        return methodNode.name.equals("onEnable") || methodNode.name.equals("onDisable");
    }

    public static boolean isMainClass(ClassNode classNode) {
        for (MethodNode method : classNode.methods) {
            if (isMainMethod(method)) {
                return true;
            }
        }
        return false;
    }

    public static void applyMappings(Map<String, ClassNode> classMap, Map<String, String> remap) {
        for (Map.Entry<String, String> entry : remap.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            if (k.equals(v))
                continue;
            int n = k.indexOf('.');
            if (n != -1 && v.length() >= n && v.substring(n).equals(k)) {
                continue;
            }
        }
        SimpleRemapper remapper = new SimpleRemapper(remap);
        for (ClassNode node : new ArrayList<>(classMap.values())) {
            ClassNode copy = new ClassNode();
            ClassRemapper adapter = new ClassRemapper(copy, remapper);
            node.accept(adapter);
            classMap.put(node.name, copy);
        }
    }

    public static boolean isPublic(int access) {
        return (access & ACC_PUBLIC) != 0;
    }

    public static boolean isStatic(int access){
        return (access & ACC_STATIC) != 0;
    }

}
