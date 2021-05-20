package xyz.naftus.obf;

import xyz.naftus.obf.transformers.impl.AntiCrasherTransformer;
import xyz.naftus.obf.transformers.impl.WatermarkTransformer;
import xyz.naftus.obf.transformers.impl.crashes.BadAnnotationTransformer;
import xyz.naftus.obf.transformers.impl.crashes.InvalidClassTransformer;
import xyz.naftus.obf.transformers.impl.strings.BadStringCantTransformer;
import xyz.naftus.obf.transformers.impl.strings.Base64Transformer;

public class NObf_Initializer {


    public static void main(String[] args) throws Exception {
        new NObf()
                .addTransformer(new BadAnnotationTransformer())
                .addTransformer(new AntiCrasherTransformer())
                .addTransformer(new WatermarkTransformer())
                .addTransformer(new InvalidClassTransformer())
                //.addTransformer(new BadStringCantTransformer())
                .addTransformer(new Base64Transformer())
                .run(args);
    }
}