// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x0e {
    public static final x0e a;
    public static final /* synthetic */ x0e[] b;

    static {
        x0e x0eVar = new x0e("DEFAULT", 0);
        a = x0eVar;
        b = new x0e[]{x0eVar, new x0e("SIGNED", 1), new x0e("FIXED", 2)};
    }

    public static x0e[] values() {
        return (x0e[]) b.clone();
    }
}
