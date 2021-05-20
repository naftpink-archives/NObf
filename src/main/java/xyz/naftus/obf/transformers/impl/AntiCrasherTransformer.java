package xyz.naftus.obf.transformers.impl;


import org.apache.commons.lang3.RandomUtils;
import org.objectweb.asm.tree.ClassNode;
import xyz.naftus.obf.NObf;
import xyz.naftus.obf.transformers.Transformer;
import xyz.naftus.obf.utils.StringUtil;

import java.util.Map;
import java.util.Random;

public class AntiCrasherTransformer extends Transformer {

    @Override
    public void open(Map<String, ClassNode> classNodeMap) {
        Random r = new Random();
        for (int i = 0; i < 10; i++) {
            byte[] bytes = new byte[1 + r.nextInt(5)];
            r.nextBytes(bytes);

            String name = StringUtil.generate(RandomUtils.nextInt(20, 35));
            NObf.getInstance().getFiles().put(name, bytes);
        }
    }
}
