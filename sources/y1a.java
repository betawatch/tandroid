// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y1a {
    public static final y1a a;
    public static final y1a b;
    public static final /* synthetic */ y1a[] c;

    static {
        y1a y1aVar = new y1a("LINE", 0);
        a = y1aVar;
        y1a y1aVar2 = new y1a("TAB", 1);
        b = y1aVar2;
        c = new y1a[]{y1aVar, y1aVar2};
    }

    public static y1a valueOf(String str) {
        return (y1a) Enum.valueOf(y1a.class, str);
    }

    public static y1a[] values() {
        return (y1a[]) c.clone();
    }
}
