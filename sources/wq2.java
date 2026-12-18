// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wq2 {
    public static final wq2 a;
    public static final HashMap b;
    public static final /* synthetic */ wq2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    wq2 EF0;

    static {
        wq2 wq2Var = new wq2("X86_32", 0);
        wq2 wq2Var2 = new wq2("X86_64", 1);
        wq2 wq2Var3 = new wq2("ARM_UNKNOWN", 2);
        wq2 wq2Var4 = new wq2("PPC", 3);
        wq2 wq2Var5 = new wq2("PPC64", 4);
        wq2 wq2Var6 = new wq2("ARMV6", 5);
        wq2 wq2Var7 = new wq2("ARMV7", 6);
        wq2 wq2Var8 = new wq2("UNKNOWN", 7);
        a = wq2Var8;
        wq2 wq2Var9 = new wq2("ARMV7S", 8);
        wq2 wq2Var10 = new wq2("ARM64", 9);
        c = new wq2[]{wq2Var, wq2Var2, wq2Var3, wq2Var4, wq2Var5, wq2Var6, wq2Var7, wq2Var8, wq2Var9, wq2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", wq2Var7);
        hashMap.put("armeabi", wq2Var6);
        hashMap.put("arm64-v8a", wq2Var10);
        hashMap.put("x86", wq2Var);
    }

    public static wq2 valueOf(String str) {
        return (wq2) Enum.valueOf(wq2.class, str);
    }

    public static wq2[] values() {
        return (wq2[]) c.clone();
    }
}
