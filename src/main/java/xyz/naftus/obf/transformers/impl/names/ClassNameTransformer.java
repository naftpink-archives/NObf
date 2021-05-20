package xyz.naftus.obf.transformers.impl.names;

import xyz.naftus.obf.NObf;
import xyz.naftus.obf.transformers.Transformer;
import org.objectweb.asm.tree.ClassNode;
import xyz.naftus.obf.utils.ObfUtils;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ClassNameTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        AtomicInteger a = new AtomicInteger();
        classNodeMap.values().forEach(classNode -> {
            if(classNode.name.startsWith("net.minecraft")){
                return;
            }
            classNode.methods.forEach(methodNode -> {
                if((ObfUtils.isPublic(methodNode.access) && ObfUtils.isMainMethod(methodNode) && ObfUtils.isMainMethod_plg(methodNode))){
                    NObf.do_not_change_methods.add(methodNode.name);
                    NObf.do_not_change_class.add(classNode.name);
                }
                if((ObfUtils.isPublic(methodNode.access) && ObfUtils.isMainMethod_plg(methodNode))){
                    NObf.do_not_change_methods.add(methodNode.name);
                    NObf.do_not_change_class.add(classNode.name);
                }
            });
            if(!NObf.do_not_change_class.equals(classNode.name)){
                if(!classNode.name.contains("/")){
                    String name = classNode.name.replace(classNode.name, "nobf_class" + a.incrementAndGet());
                    classNode.name = name;
                }
                else {
                    String name = classNode.name.replace(classNode.name.substring(classNode.name.lastIndexOf("/")).substring(1), "nobf_class" + a.incrementAndGet());
                    classNode.name = name;
                }
            }
        });
    }
}