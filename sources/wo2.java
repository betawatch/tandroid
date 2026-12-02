// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wo2 {
    public static final wo2 a;
    public static final HashMap b;
    public static final /* synthetic */ wo2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    wo2 EF0;

    static {
        wo2 wo2Var = new wo2("X86_32", 0);
        wo2 wo2Var2 = new wo2("X86_64", 1);
        wo2 wo2Var3 = new wo2("ARM_UNKNOWN", 2);
        wo2 wo2Var4 = new wo2("PPC", 3);
        wo2 wo2Var5 = new wo2("PPC64", 4);
        wo2 wo2Var6 = new wo2("ARMV6", 5);
        wo2 wo2Var7 = new wo2("ARMV7", 6);
        wo2 wo2Var8 = new wo2("UNKNOWN", 7);
        a = wo2Var8;
        wo2 wo2Var9 = new wo2("ARMV7S", 8);
        wo2 wo2Var10 = new wo2("ARM64", 9);
        c = new wo2[]{wo2Var, wo2Var2, wo2Var3, wo2Var4, wo2Var5, wo2Var6, wo2Var7, wo2Var8, wo2Var9, wo2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", wo2Var7);
        hashMap.put("armeabi", wo2Var6);
        hashMap.put("arm64-v8a", wo2Var10);
        hashMap.put("x86", wo2Var);
    }

    public static wo2 valueOf(String str) {
        return (wo2) Enum.valueOf(wo2.class, str);
    }

    public static wo2[] values() {
        return (wo2[]) c.clone();
    }
}
