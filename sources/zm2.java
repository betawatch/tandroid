// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zm2 {
    public static final zm2 a;
    public static final /* synthetic */ zm2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zm2 EF0;

    static {
        zm2 zm2Var = new zm2("NONE", 0);
        zm2 zm2Var2 = new zm2("ALL_JSON_OBJECTS", 1);
        zm2 zm2Var3 = new zm2("POLYMORPHIC", 2);
        a = zm2Var3;
        b = new zm2[]{zm2Var, zm2Var2, zm2Var3};
    }

    public static zm2 valueOf(String str) {
        return (zm2) Enum.valueOf(zm2.class, str);
    }

    public static zm2[] values() {
        return (zm2[]) b.clone();
    }
}
