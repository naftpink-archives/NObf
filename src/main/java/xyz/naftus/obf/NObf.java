package xyz.naftus.obf;

import xyz.naftus.obf.transformers.Transformer;
import org.apache.commons.io.IOUtils;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.analysis.AnalyzerException;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

public class NObf {

    public static NObf instance;
    private final List<Transformer> transformers;
    public final Map<String, ClassNode> classes = new HashMap<>();
    private static final Map<String, byte[]> files  = new HashMap<>();
    public static ArrayList<String> new_names = new ArrayList<>();
    public static ArrayList<String> do_not_change_class = new ArrayList<>();
    public static ArrayList<String> do_not_change_methods = new ArrayList<>();

    public void load_newnames(){
        new_names.add("420");
        new_names.add("69");
        new_names.add("434");
        new_names.add("1337");
    }

    public NObf(){
        instance = this;
        this.transformers = new ArrayList<>();
    }

    public void run(String[] args) throws Exception {
        if(args.length == 0) return;
        String jarinput = args[0];
        File jarinputFile = new File(jarinput);
        if(!jarinput.endsWith(".jar")){
            jarinput+=".jar";
        }
        if(!jarinputFile.exists()) {
            throw new IOException("File does not exist");
        }
        String jaroutput = jarinput;
        jaroutput = jaroutput.substring(0, jaroutput.length() - ".jar".length()) + "-Obf.jar";
        File jaroutputFile = new File(jaroutput);
        if(jaroutputFile.exists()){
            if(!jaroutputFile.delete()){
                throw new IOException("Cannot delete file");
            }
        }
        loadJar(jarinputFile);
        System.out.println("Loaded " + jarinputFile.getName() + " [" + classes.size() + " classes]" + " [" + files.size() + " files]");
        transformers.forEach(transformer -> {
           System.out.println(transformer.getClass().getSimpleName() + " active");
            try {
                transformer.open(classes);
            } catch (AnalyzerException e) {
                e.printStackTrace();
            }
        });
        System.out.println(transformers.size());
        System.out.println("Done");
        try(JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(jaroutputFile))) {
            saveJar(jarOutputStream);
        } catch(Exception e) {
            e.printStackTrace();
        }

        System.out.println("Saved");
    }

    private void loadJar(File file) {
        try (JarFile jarFile = new JarFile(file)) {
            final Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                final JarEntry jarEntry = entries.nextElement();
                try (InputStream inputStream = jarFile.getInputStream(jarEntry)) {
                    final byte[] bytes = IOUtils.toByteArray(inputStream);
                    if (!jarEntry.getName().endsWith(".class")) {
                        files.put(jarEntry.getName(), bytes);
                        continue;
                    }

                        try {
                        final ClassNode classNode = new ClassNode();
                        final ClassReader classReader = new ClassReader(bytes);
                        classReader.accept(classNode, ClassReader.EXPAND_FRAMES);
                        this.classes.put(classNode.name, classNode);
                    } catch (Exception e) {
                        System.err.println("Problem " + jarEntry.getName());
                    }
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void saveJar(JarOutputStream jarOutputStream) throws IOException {
        for (ClassNode classNode : this.classes.values()) {
            final JarEntry jarEntry = new JarEntry(classNode.name + ".class");
            final ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            jarOutputStream.putNextEntry(jarEntry);
            classNode.accept(classWriter);
            jarOutputStream.write(classWriter.toByteArray());
            jarOutputStream.closeEntry();
        }
        for (Map.Entry<String, byte[]> entry : this.files.entrySet()) {
            jarOutputStream.putNextEntry(new JarEntry(entry.getKey()));
            jarOutputStream.write(entry.getValue());
            jarOutputStream.closeEntry();
        }
    }

    public NObf addTransformer(Transformer transformer) {
        if(!transformers.contains(transformer))
            transformers.add(transformer);
        return this;
    }

    public static NObf getInstance(){
        return instance;
    }

    public Map<String, byte[]> getFiles() {
        return files;
    }

    public Map<String, ClassNode> getClasses() {
        return classes;
    }
}