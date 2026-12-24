// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y6a {
    public static final y6a a;
    public static final y6a b;
    public static final /* synthetic */ y6a[] c;

    static {
        y6a y6aVar = new y6a("FRONT", 0);
        a = y6aVar;
        y6a y6aVar2 = new y6a("BACK", 1);
        b = y6aVar2;
        c = new y6a[]{y6aVar, y6aVar2};
    }

    public static y6a valueOf(String str) {
        return (y6a) Enum.valueOf(y6a.class, str);
    }

    public static y6a[] values() {
        return (y6a[]) c.clone();
    }
}
