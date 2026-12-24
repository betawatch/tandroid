// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zr2 {
    public static final zr2 a;
    public static final HashMap b;
    public static final /* synthetic */ zr2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    zr2 EF0;

    static {
        zr2 zr2Var = new zr2("X86_32", 0);
        zr2 zr2Var2 = new zr2("X86_64", 1);
        zr2 zr2Var3 = new zr2("ARM_UNKNOWN", 2);
        zr2 zr2Var4 = new zr2("PPC", 3);
        zr2 zr2Var5 = new zr2("PPC64", 4);
        zr2 zr2Var6 = new zr2("ARMV6", 5);
        zr2 zr2Var7 = new zr2("ARMV7", 6);
        zr2 zr2Var8 = new zr2("UNKNOWN", 7);
        a = zr2Var8;
        zr2 zr2Var9 = new zr2("ARMV7S", 8);
        zr2 zr2Var10 = new zr2("ARM64", 9);
        c = new zr2[]{zr2Var, zr2Var2, zr2Var3, zr2Var4, zr2Var5, zr2Var6, zr2Var7, zr2Var8, zr2Var9, zr2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", zr2Var7);
        hashMap.put("armeabi", zr2Var6);
        hashMap.put("arm64-v8a", zr2Var10);
        hashMap.put("x86", zr2Var);
    }

    public static zr2 valueOf(String str) {
        return (zr2) Enum.valueOf(zr2.class, str);
    }

    public static zr2[] values() {
        return (zr2[]) c.clone();
    }
}
