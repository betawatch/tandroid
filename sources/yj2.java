// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yj2 {
    public static final yj2 a;
    public static final /* synthetic */ yj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    yj2 EF0;

    static {
        yj2 yj2Var = new yj2("NONE", 0);
        yj2 yj2Var2 = new yj2("ALL_JSON_OBJECTS", 1);
        yj2 yj2Var3 = new yj2("POLYMORPHIC", 2);
        a = yj2Var3;
        b = new yj2[]{yj2Var, yj2Var2, yj2Var3};
    }

    public static yj2 valueOf(String str) {
        return (yj2) Enum.valueOf(yj2.class, str);
    }

    public static yj2[] values() {
        return (yj2[]) b.clone();
    }
}
