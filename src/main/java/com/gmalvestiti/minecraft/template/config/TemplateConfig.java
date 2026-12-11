package com.gmalvestiti.minecraft.template.config;

import com.gmalvestiti.minecraft.liteconfig.api.ConfigHandle;
import com.gmalvestiti.minecraft.liteconfig.api.LiteConfig;
import com.gmalvestiti.minecraft.liteconfig.api.RestartSyncPolicy;
import com.gmalvestiti.minecraft.liteconfig.api.SyncMode;
import com.gmalvestiti.minecraft.liteconfig.api.annotations.Config;
import com.gmalvestiti.minecraft.liteconfig.api.annotations.Ignore;
import com.gmalvestiti.minecraft.liteconfig.api.annotations.Property;
import com.gmalvestiti.minecraft.template.TemplateCommon;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Map;

@Config(
        name = "template",
        comment = " Test",
        sync = SyncMode.ENABLED,
        restartSyncPolicy = RestartSyncPolicy.DISCONNECT)
public class TemplateConfig {

    public static ConfigHandle<TemplateConfig> HANDLE;

    static {
        HANDLE = LiteConfig.handle(TemplateConfig.class, codecs -> codecs
                    .registerCodec(Identifier.class, Identifier.CODEC)
                    .registerStreamCodec(Identifier.class, Identifier.STREAM_CODEC))
            .label(TemplateCommon.MOD_ID)
            .create();
    }

    public boolean enabled = true;

    @Property(name = "test_one", comment = "Test comment")
    public int test1 = 0;

    public List<String> testList = List.of("test1", "test2", "test3");
    public Map<String, Integer> testMap = Map.of("test1", 1, "test2", 2, "test3", 3);

    @Property(name = "test_inner", comment = "Test comment")
    public TestInner testInner = new TestInner();

    @Ignore
    public int test2 = 0;

    public static class TestInner {
        public double test3 = 11.1;
        public long test4 = 9L;

        @Property(name = "test_five", comment = "Test comment")
        public int test5 = 10;
    }

    @Property(restart = true)
    public int test6 = 0;

    public Identifier testMinecraft = Identifier.parse("minecraft:stone");

    @Property(sync = SyncMode.DISABLED)
    public int test7 = 0;
}
