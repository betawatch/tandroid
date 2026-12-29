// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y4g {
    public static final y4g c;
    public static final y4g d;
    public static final y4g e;
    public static final y4g f;
    public static final /* synthetic */ y4g[] h;
    public static final /* synthetic */ q74 n;
    public final char a;
    public final char b;

    static {
        y4g y4gVar = new y4g("OBJ", 0, '{', '}');
        c = y4gVar;
        y4g y4gVar2 = new y4g("LIST", 1, '[', ']');
        d = y4gVar2;
        y4g y4gVar3 = new y4g("MAP", 2, '{', '}');
        e = y4gVar3;
        y4g y4gVar4 = new y4g("POLY_OBJ", 3, '[', ']');
        f = y4gVar4;
        y4g[] y4gVarArr = {y4gVar, y4gVar2, y4gVar3, y4gVar4};
        h = y4gVarArr;
        n = new q74(y4gVarArr);
    }

    public y4g(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static y4g valueOf(String str) {
        return (y4g) Enum.valueOf(y4g.class, str);
    }

    public static y4g[] values() {
        return (y4g[]) h.clone();
    }
}
