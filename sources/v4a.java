// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v4a {
    public static final v4a a;
    public static final v4a b;
    public static final /* synthetic */ v4a[] c;

    static {
        v4a v4aVar = new v4a("LINE", 0);
        a = v4aVar;
        v4a v4aVar2 = new v4a("TAB", 1);
        b = v4aVar2;
        c = new v4a[]{v4aVar, v4aVar2};
    }

    public static v4a valueOf(String str) {
        return (v4a) Enum.valueOf(v4a.class, str);
    }

    public static v4a[] values() {
        return (v4a[]) c.clone();
    }
}
