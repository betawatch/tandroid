// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y7f {
    public static final y7f a;
    public static final y7f b;
    public static final y7f c;
    public static final /* synthetic */ y7f[] d;

    static {
        y7f y7fVar = new y7f("TOP", 0);
        a = y7fVar;
        y7f y7fVar2 = new y7f("LEFT", 1);
        b = y7fVar2;
        y7f y7fVar3 = new y7f("BOTTOM", 2);
        c = y7fVar3;
        d = new y7f[]{y7fVar, y7fVar2, y7fVar3};
    }

    public static y7f valueOf(String str) {
        return (y7f) Enum.valueOf(y7f.class, str);
    }

    public static y7f[] values() {
        return (y7f[]) d.clone();
    }
}
