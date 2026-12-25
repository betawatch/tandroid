// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z5a {
    public static final z5a a;
    public static final z5a b;
    public static final z5a c;
    public static final /* synthetic */ z5a[] d;

    static {
        z5a z5aVar = new z5a("HIGH", 0);
        a = z5aVar;
        z5a z5aVar2 = new z5a("MEDIUM", 1);
        b = z5aVar2;
        z5a z5aVar3 = new z5a("LOW", 2);
        c = z5aVar3;
        d = new z5a[]{z5aVar, z5aVar2, z5aVar3};
    }

    public static z5a valueOf(String str) {
        return (z5a) Enum.valueOf(z5a.class, str);
    }

    public static z5a[] values() {
        return (z5a[]) d.clone();
    }
}
