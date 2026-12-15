// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum z6c extends e7c {
    public z6c() {
        super("CdataSection", 66);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = o4cVar.h;
        String[] strArr = ul1Var.h;
        char[] cArr = ul1Var.a;
        int p = ul1Var.p("]]>");
        if (p != -1) {
            c = ul1.c(cArr, strArr, ul1Var.e, p);
            ul1Var.e += p;
        } else {
            ul1Var.b();
            int i = ul1Var.e;
            c = ul1.c(cArr, strArr, i, ul1Var.c - i);
            ul1Var.e = ul1Var.c;
        }
        sb.append(c);
        if (ul1Var.k("]]>") || ul1Var.j()) {
            String sb2 = sb.toString();
            b4c b4cVar = new b4c(5, (byte) 2);
            b4cVar.e = sb2;
            o4cVar.g(b4cVar);
            o4cVar.c = e7c.a;
        }
    }
}
