// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w4b {
    public static final w4b a;
    public static final w4b b;
    public static final /* synthetic */ w4b[] c;

    static {
        w4b w4bVar = new w4b("ICON", 0);
        a = w4bVar;
        w4b w4bVar2 = new w4b("TEXT", 1);
        b = w4bVar2;
        c = new w4b[]{w4bVar, w4bVar2};
    }

    public static w4b valueOf(String str) {
        return (w4b) Enum.valueOf(w4b.class, str);
    }

    public static w4b[] values() {
        return (w4b[]) c.clone();
    }
}
