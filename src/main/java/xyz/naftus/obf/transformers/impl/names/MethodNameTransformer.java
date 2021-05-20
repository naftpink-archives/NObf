package xyz.naftus.obf.transformers.impl.names;

import xyz.naftus.obf.NObf;
import xyz.naftus.obf.transformers.Transformer;
import org.objectweb.asm.tree.ClassNode;
import xyz.naftus.obf.utils.ObfUtils;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class MethodNameTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        AtomicInteger a = new AtomicInteger();
        classNodeMap.values().forEach(classNode -> {
            if(classNode.name.startsWith("net.minecraft")){
                return;
            }
          classNode.methods.forEach(methodNode -> {
              if(!NObf.do_not_change_methods.equals(methodNode.name)){
                  String name = methodNode.name.replace(methodNode.name, "nobf_method" + a.incrementAndGet());
                  methodNode.name = name;
              }
          });
        });
    }
}