package xyz.naftus.obf.transformers.impl.names;

import xyz.naftus.obf.transformers.Transformer;
import org.objectweb.asm.tree.ClassNode;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class FieldNameTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        AtomicInteger a = new AtomicInteger();
        classNodeMap.values().forEach(classNode -> {
            if(classNode.name.startsWith("net.minecraft")){
                return;
            }
            classNode.fields.forEach(fieldNode -> {
                /*if(fieldNode.name.contains("DEMO")) {
                    fieldNode.name = "asdf_field" + a.incrementAndGet();
                }
                if(!alphaNumeric(fieldNode.name)){
                    fieldNode.name = "asdf_field" + a.incrementAndGet();
                } */
                String name = fieldNode.name.replace(fieldNode.name, "asdf_field" + a.incrementAndGet());
                fieldNode.name = name;
            });
        });
    }

    public static boolean alphaNumeric(String string) {
        return string != null && string.matches("^[a-zA-Z0-9]*$");
    }
}