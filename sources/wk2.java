// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wk2 {
    public static final wk2 a;
    public static final /* synthetic */ wk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wk2 EF0;

    static {
        wk2 wk2Var = new wk2("UNKNOWN", 0);
        wk2 wk2Var2 = new wk2("ANDROID_FIREBASE", 1);
        a = wk2Var2;
        b = new wk2[]{wk2Var, wk2Var2};
    }

    public static wk2 valueOf(String str) {
        return (wk2) Enum.valueOf(wk2.class, str);
    }

    public static wk2[] values() {
        return (wk2[]) b.clone();
    }
}
