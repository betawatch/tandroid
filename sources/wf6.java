// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wf6 {
    public static final wf6 a;
    public static final wf6 b;
    public static final wf6 c;
    public static final wf6 d;
    public static final wf6 e;
    public static final /* synthetic */ wf6[] f;

    static {
        wf6 wf6Var = new wf6("DESTROYED", 0);
        a = wf6Var;
        wf6 wf6Var2 = new wf6("INITIALIZED", 1);
        b = wf6Var2;
        wf6 wf6Var3 = new wf6("CREATED", 2);
        c = wf6Var3;
        wf6 wf6Var4 = new wf6("STARTED", 3);
        d = wf6Var4;
        wf6 wf6Var5 = new wf6("RESUMED", 4);
        e = wf6Var5;
        f = new wf6[]{wf6Var, wf6Var2, wf6Var3, wf6Var4, wf6Var5};
    }

    public static wf6 valueOf(String str) {
        return (wf6) Enum.valueOf(wf6.class, str);
    }

    public static wf6[] values() {
        return (wf6[]) f.clone();
    }
}
