// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zod {
    public static final zod c;
    public static final zod d;
    public static final zod e;
    public static final zod f;
    public static final /* synthetic */ zod[] h;
    public static final /* synthetic */ ea4 n;
    public final char a;
    public final char b;

    static {
        zod zodVar = new zod("OBJ", 0, '{', '}');
        c = zodVar;
        zod zodVar2 = new zod("LIST", 1, '[', ']');
        d = zodVar2;
        zod zodVar3 = new zod("MAP", 2, '{', '}');
        e = zodVar3;
        zod zodVar4 = new zod("POLY_OBJ", 3, '[', ']');
        f = zodVar4;
        zod[] zodVarArr = {zodVar, zodVar2, zodVar3, zodVar4};
        h = zodVarArr;
        n = new ea4(zodVarArr);
    }

    public zod(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static zod valueOf(String str) {
        return (zod) Enum.valueOf(zod.class, str);
    }

    public static zod[] values() {
        return (zod[]) h.clone();
    }
}
