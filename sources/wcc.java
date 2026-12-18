// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum wcc extends lfc {
    public wcc() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = qm1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // lfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(vcc vccVar, qm1 qm1Var) {
        char c;
        qm1Var.b();
        int i = qm1Var.e;
        int i2 = qm1Var.c;
        char[] cArr = qm1Var.a;
        while (true) {
            int i3 = qm1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                qm1Var.e = i3 + 1;
            }
        }
        String str = "";
        vccVar.i.y(str);
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.i.y(lfc.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                vccVar.c = lfc.i0;
                return;
            }
            gdc gdcVar = lfc.a;
            if (d == '>') {
                vccVar.k();
                vccVar.c = gdcVar;
                return;
            }
            if (d == 65535) {
                vccVar.l(this);
                vccVar.c = gdcVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                qcc qccVar = vccVar.i;
                qccVar.getClass();
                qccVar.y(String.valueOf(d));
                return;
            }
        }
        vccVar.c = lfc.a0;
    }
}
