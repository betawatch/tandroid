// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v8f {
    public static final v8f a;
    public static final v8f b;
    public static final v8f c;
    public static final v8f d;
    public static final v8f e;
    public static final v8f f;
    public static final v8f h;
    public static final v8f n;
    public static final v8f r;
    public static final /* synthetic */ v8f[] s;

    static {
        v8f v8fVar = new v8f("INT", 0);
        a = v8fVar;
        v8f v8fVar2 = new v8f("LONG", 1);
        b = v8fVar2;
        v8f v8fVar3 = new v8f("FLOAT", 2);
        c = v8fVar3;
        v8f v8fVar4 = new v8f("DOUBLE", 3);
        d = v8fVar4;
        v8f v8fVar5 = new v8f("BOOLEAN", 4);
        e = v8fVar5;
        v8f v8fVar6 = new v8f("STRING", 5);
        f = v8fVar6;
        j81 j81Var = j81.c;
        v8f v8fVar7 = new v8f("BYTE_STRING", 6);
        h = v8fVar7;
        v8f v8fVar8 = new v8f("ENUM", 7);
        n = v8fVar8;
        v8f v8fVar9 = new v8f("MESSAGE", 8);
        r = v8fVar9;
        s = new v8f[]{v8fVar, v8fVar2, v8fVar3, v8fVar4, v8fVar5, v8fVar6, v8fVar7, v8fVar8, v8fVar9};
    }

    public static v8f valueOf(String str) {
        return (v8f) Enum.valueOf(v8f.class, str);
    }

    public static v8f[] values() {
        return (v8f[]) s.clone();
    }
}
