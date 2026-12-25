// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xr2 {
    public static final xr2 a;
    public static final HashMap b;
    public static final /* synthetic */ xr2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    xr2 EF0;

    static {
        xr2 xr2Var = new xr2("X86_32", 0);
        xr2 xr2Var2 = new xr2("X86_64", 1);
        xr2 xr2Var3 = new xr2("ARM_UNKNOWN", 2);
        xr2 xr2Var4 = new xr2("PPC", 3);
        xr2 xr2Var5 = new xr2("PPC64", 4);
        xr2 xr2Var6 = new xr2("ARMV6", 5);
        xr2 xr2Var7 = new xr2("ARMV7", 6);
        xr2 xr2Var8 = new xr2("UNKNOWN", 7);
        a = xr2Var8;
        xr2 xr2Var9 = new xr2("ARMV7S", 8);
        xr2 xr2Var10 = new xr2("ARM64", 9);
        c = new xr2[]{xr2Var, xr2Var2, xr2Var3, xr2Var4, xr2Var5, xr2Var6, xr2Var7, xr2Var8, xr2Var9, xr2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", xr2Var7);
        hashMap.put("armeabi", xr2Var6);
        hashMap.put("arm64-v8a", xr2Var10);
        hashMap.put("x86", xr2Var);
    }

    public static xr2 valueOf(String str) {
        return (xr2) Enum.valueOf(xr2.class, str);
    }

    public static xr2[] values() {
        return (xr2[]) c.clone();
    }
}
