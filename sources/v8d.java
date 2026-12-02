// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class v8d {
    public static final v8d a;
    public static final v8d b;
    public static final v8d c;
    public static final v8d d;
    public static final v8d e;
    public static final v8d f;
    public static final v8d h;
    public static final v8d n;
    public static final v8d r;
    public static final /* synthetic */ v8d[] s;

    static {
        v8d v8dVar = new v8d("INT", 0);
        a = v8dVar;
        v8d v8dVar2 = new v8d("LONG", 1);
        b = v8dVar2;
        v8d v8dVar3 = new v8d("FLOAT", 2);
        c = v8dVar3;
        v8d v8dVar4 = new v8d("DOUBLE", 3);
        d = v8dVar4;
        v8d v8dVar5 = new v8d("BOOLEAN", 4);
        e = v8dVar5;
        v8d v8dVar6 = new v8d("STRING", 5);
        f = v8dVar6;
        z51 z51Var = z51.c;
        v8d v8dVar7 = new v8d("BYTE_STRING", 6);
        h = v8dVar7;
        v8d v8dVar8 = new v8d("ENUM", 7);
        n = v8dVar8;
        v8d v8dVar9 = new v8d("MESSAGE", 8);
        r = v8dVar9;
        s = new v8d[]{v8dVar, v8dVar2, v8dVar3, v8dVar4, v8dVar5, v8dVar6, v8dVar7, v8dVar8, v8dVar9};
    }

    public static v8d valueOf(String str) {
        return (v8d) Enum.valueOf(v8d.class, str);
    }

    public static v8d[] values() {
        return (v8d[]) s.clone();
    }
}
