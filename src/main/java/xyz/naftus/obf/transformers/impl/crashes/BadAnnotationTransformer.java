package xyz.naftus.obf.transformers.impl.crashes;

import org.objectweb.asm.tree.AnnotationNode;
import xyz.naftus.obf.transformers.Transformer;
import org.objectweb.asm.tree.ClassNode;

import java.util.ArrayList;
import java.util.Map;

public class BadAnnotationTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        classNodeMap.values().forEach(classNode -> {
            if(classNode.invisibleAnnotations == null){
                classNode.invisibleAnnotations = new ArrayList<>();
            }
            classNode.invisibleAnnotations.add(new AnnotationNode("@"));

            if(classNode.visibleAnnotations == null){
                classNode.visibleAnnotations = new ArrayList<>();
            }
            classNode.visibleAnnotations.add(new AnnotationNode("@"));

            classNode.methods.forEach(methodNode -> {
                if(methodNode.invisibleAnnotations == null){
                    methodNode.invisibleAnnotations = new ArrayList<>();
                }
                methodNode.invisibleAnnotations.add(new AnnotationNode("@"));

                if(methodNode.visibleAnnotations == null){
                    methodNode.visibleAnnotations = new ArrayList<>();
                }
                methodNode.visibleAnnotations.add(new AnnotationNode("@"));
            });
            classNode.fields.forEach(fieldNode -> {
                if(fieldNode.invisibleAnnotations == null){
                    fieldNode.invisibleAnnotations = new ArrayList<>();
                }
                fieldNode.invisibleAnnotations.add(new AnnotationNode("@"));

                if(fieldNode.visibleAnnotations == null){
                    fieldNode.visibleAnnotations = new ArrayList<>();
                }
                fieldNode.visibleAnnotations.add(new AnnotationNode("@"));
            });
        });
    }
}