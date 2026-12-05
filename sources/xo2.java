// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xo2 {
    public static final xo2 a;
    public static final HashMap b;
    public static final /* synthetic */ xo2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    xo2 EF0;

    static {
        xo2 xo2Var = new xo2("X86_32", 0);
        xo2 xo2Var2 = new xo2("X86_64", 1);
        xo2 xo2Var3 = new xo2("ARM_UNKNOWN", 2);
        xo2 xo2Var4 = new xo2("PPC", 3);
        xo2 xo2Var5 = new xo2("PPC64", 4);
        xo2 xo2Var6 = new xo2("ARMV6", 5);
        xo2 xo2Var7 = new xo2("ARMV7", 6);
        xo2 xo2Var8 = new xo2("UNKNOWN", 7);
        a = xo2Var8;
        xo2 xo2Var9 = new xo2("ARMV7S", 8);
        xo2 xo2Var10 = new xo2("ARM64", 9);
        c = new xo2[]{xo2Var, xo2Var2, xo2Var3, xo2Var4, xo2Var5, xo2Var6, xo2Var7, xo2Var8, xo2Var9, xo2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", xo2Var7);
        hashMap.put("armeabi", xo2Var6);
        hashMap.put("arm64-v8a", xo2Var10);
        hashMap.put("x86", xo2Var);
    }

    public static xo2 valueOf(String str) {
        return (xo2) Enum.valueOf(xo2.class, str);
    }

    public static xo2[] values() {
        return (xo2[]) c.clone();
    }
}
