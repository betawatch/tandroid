// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yj0 {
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
        int i2 = fug.a;
        yvg yvgVar = sog.c;
        Integer valueOf = Integer.valueOf(i);
        return tm6.q("Response Code: ", (!yvgVar.containsKey(valueOf) ? sog.b : (sog) yvgVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
