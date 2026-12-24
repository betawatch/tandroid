// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z6a {
    public static final z6a a;
    public static final z6a b;
    public static final z6a c;
    public static final /* synthetic */ z6a[] d;

    static {
        z6a z6aVar = new z6a("HIGH", 0);
        a = z6aVar;
        z6a z6aVar2 = new z6a("MEDIUM", 1);
        b = z6aVar2;
        z6a z6aVar3 = new z6a("LOW", 2);
        c = z6aVar3;
        d = new z6a[]{z6aVar, z6aVar2, z6aVar3};
    }

    public static z6a valueOf(String str) {
        return (z6a) Enum.valueOf(z6a.class, str);
    }

    public static z6a[] values() {
        return (z6a[]) d.clone();
    }
}
