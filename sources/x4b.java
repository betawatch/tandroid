// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x4b {
    public static final x4b a;
    public static final x4b b;
    public static final /* synthetic */ x4b[] c;

    static {
        x4b x4bVar = new x4b("GLASS", 0);
        a = x4bVar;
        x4b x4bVar2 = new x4b("ACCENT", 1);
        b = x4bVar2;
        c = new x4b[]{x4bVar, x4bVar2};
    }

    public static x4b valueOf(String str) {
        return (x4b) Enum.valueOf(x4b.class, str);
    }

    public static x4b[] values() {
        return (x4b[]) c.clone();
    }
}
