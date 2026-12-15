// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum x6c extends c7c {
    public x6c() {
        super("CdataSection", 66);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = m4cVar.h;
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
            z3c z3cVar = new z3c(5, (byte) 2);
            z3cVar.e = sb2;
            m4cVar.g(z3cVar);
            m4cVar.c = c7c.a;
        }
    }
}
