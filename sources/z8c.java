// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z8c {
    public static final z8c a;
    public static final z8c b;
    public static final z8c c;
    public static final /* synthetic */ z8c[] d;

    static {
        z8c z8cVar = new z8c("TOP", 0);
        a = z8cVar;
        z8c z8cVar2 = new z8c("LEFT", 1);
        b = z8cVar2;
        z8c z8cVar3 = new z8c("BOTTOM", 2);
        c = z8cVar3;
        d = new z8c[]{z8cVar, z8cVar2, z8cVar3};
    }

    public static z8c valueOf(String str) {
        return (z8c) Enum.valueOf(z8c.class, str);
    }

    public static z8c[] values() {
        return (z8c[]) d.clone();
    }
}
