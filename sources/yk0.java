// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yk0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        g1 g1Var = new g1();
        g1Var.b = 0;
        g1Var.c = "";
        return g1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = grf.a;
        atf atfVar = rlf.c;
        Integer valueOf = Integer.valueOf(i);
        return cz6.o("Response Code: ", (!atfVar.containsKey(valueOf) ? rlf.b : (rlf) atfVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
