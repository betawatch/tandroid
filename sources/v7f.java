// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v7f {
    public static final v7f a;
    public static final v7f b;
    public static final v7f c;
    public static final /* synthetic */ v7f[] d;

    static {
        v7f v7fVar = new v7f("TOP", 0);
        a = v7fVar;
        v7f v7fVar2 = new v7f("LEFT", 1);
        b = v7fVar2;
        v7f v7fVar3 = new v7f("BOTTOM", 2);
        c = v7fVar3;
        d = new v7f[]{v7fVar, v7fVar2, v7fVar3};
    }

    public static v7f valueOf(String str) {
        return (v7f) Enum.valueOf(v7f.class, str);
    }

    public static v7f[] values() {
        return (v7f[]) d.clone();
    }
}
