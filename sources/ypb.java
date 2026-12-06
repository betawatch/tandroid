// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ypb {
    public static final ypb a;
    public static final ypb b;
    public static final ypb c;
    public static final /* synthetic */ ypb[] d;

    static {
        ypb ypbVar = new ypb("LEFT", 0);
        a = ypbVar;
        ypb ypbVar2 = new ypb("CENTER", 1);
        b = ypbVar2;
        ypb ypbVar3 = new ypb("RIGHT", 2);
        c = ypbVar3;
        d = new ypb[]{ypbVar, ypbVar2, ypbVar3};
    }

    public static ypb valueOf(String str) {
        return (ypb) Enum.valueOf(ypb.class, str);
    }

    public static ypb[] values() {
        return (ypb[]) d.clone();
    }
}
