// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum v6c extends a7c {
    public v6c() {
        super("CdataSection", 66);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = k4cVar.h;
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
            x3c x3cVar = new x3c(5, (byte) 2);
            x3cVar.e = sb2;
            k4cVar.g(x3cVar);
            k4cVar.c = a7c.a;
        }
    }
}
