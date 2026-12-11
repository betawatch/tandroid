// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum v4c extends a5c {
    public v4c() {
        super("CdataSection", 66);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String c;
        StringBuilder sb = k2cVar.h;
        String[] strArr = rl1Var.h;
        char[] cArr = rl1Var.a;
        int p = rl1Var.p("]]>");
        if (p != -1) {
            c = rl1.c(cArr, strArr, rl1Var.e, p);
            rl1Var.e += p;
        } else {
            rl1Var.b();
            int i = rl1Var.e;
            c = rl1.c(cArr, strArr, i, rl1Var.c - i);
            rl1Var.e = rl1Var.c;
        }
        sb.append(c);
        if (rl1Var.k("]]>") || rl1Var.j()) {
            String sb2 = sb.toString();
            y1c y1cVar = new y1c(5, (byte) 2);
            y1cVar.e = sb2;
            k2cVar.g(y1cVar);
            k2cVar.c = a5c.a;
        }
    }
}
