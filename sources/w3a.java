// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w3a {
    public static final w3a a;
    public static final w3a b;
    public static final /* synthetic */ w3a[] c;

    static {
        w3a w3aVar = new w3a("LINE", 0);
        a = w3aVar;
        w3a w3aVar2 = new w3a("TAB", 1);
        b = w3aVar2;
        c = new w3a[]{w3aVar, w3aVar2};
    }

    public static w3a valueOf(String str) {
        return (w3a) Enum.valueOf(w3a.class, str);
    }

    public static w3a[] values() {
        return (w3a[]) c.clone();
    }
}
