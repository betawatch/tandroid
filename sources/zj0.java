// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zj0 {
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
        int i2 = mug.a;
        fwg fwgVar = xog.c;
        Integer valueOf = Integer.valueOf(i);
        return zo6.p("Response Code: ", (!fwgVar.containsKey(valueOf) ? xog.b : (xog) fwgVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
