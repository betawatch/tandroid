// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zj2 {
    public static final zj2 a;
    public static final /* synthetic */ zj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zj2 EF0;

    static {
        zj2 zj2Var = new zj2("NONE", 0);
        zj2 zj2Var2 = new zj2("ALL_JSON_OBJECTS", 1);
        zj2 zj2Var3 = new zj2("POLYMORPHIC", 2);
        a = zj2Var3;
        b = new zj2[]{zj2Var, zj2Var2, zj2Var3};
    }

    public static zj2 valueOf(String str) {
        return (zj2) Enum.valueOf(zj2.class, str);
    }

    public static zj2[] values() {
        return (zj2[]) b.clone();
    }
}
