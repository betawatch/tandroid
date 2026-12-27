// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        int i2 = vsf.a;
        puf pufVar = gnf.c;
        Integer valueOf = Integer.valueOf(i);
        return qz6.o("Response Code: ", (!pufVar.containsKey(valueOf) ? gnf.b : (gnf) pufVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
