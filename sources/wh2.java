// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wh2 {
    public static final wh2 a;
    public static final /* synthetic */ wh2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wh2 EF0;

    static {
        wh2 wh2Var = new wh2("NONE", 0);
        wh2 wh2Var2 = new wh2("ALL_JSON_OBJECTS", 1);
        wh2 wh2Var3 = new wh2("POLYMORPHIC", 2);
        a = wh2Var3;
        b = new wh2[]{wh2Var, wh2Var2, wh2Var3};
    }

    public static wh2 valueOf(String str) {
        return (wh2) Enum.valueOf(wh2.class, str);
    }

    public static wh2[] values() {
        return (wh2[]) b.clone();
    }
}
