// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum x1c extends m4c {
    public x1c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = pl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // m4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char c;
        pl1Var.b();
        int i = pl1Var.e;
        int i2 = pl1Var.c;
        char[] cArr = pl1Var.a;
        while (true) {
            int i3 = pl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                pl1Var.e = i3 + 1;
            }
        }
        String str = "";
        w1cVar.i.y(str);
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.i.y(m4c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                w1cVar.c = m4c.f0;
                return;
            }
            h2c h2cVar = m4c.a;
            if (d == '>') {
                w1cVar.k();
                w1cVar.c = h2cVar;
                return;
            }
            if (d == 65535) {
                w1cVar.l(this);
                w1cVar.c = h2cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                r1c r1cVar = w1cVar.i;
                r1cVar.getClass();
                r1cVar.y(String.valueOf(d));
                return;
            }
        }
        w1cVar.c = m4c.X;
    }
}
