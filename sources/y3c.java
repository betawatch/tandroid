// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum y3c extends g5c {
    public y3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String h = ul1Var.h(g5c.I0);
        if (h.length() > 0) {
            q2cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                b3c b3cVar = g5c.a;
                if (d == 65535) {
                    q2cVar.l(this);
                    q2cVar.c = b3cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = q2cVar.c('>', true);
                        l2c l2cVar = q2cVar.i;
                        if (c != null) {
                            l2cVar.x(c);
                            return;
                        } else {
                            l2cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case dv7.w0 /* 60 */:
                            case dv7.x0 /* 61 */:
                                break;
                            case dv7.y0 /* 62 */:
                                q2cVar.k();
                                q2cVar.c = b3cVar;
                                break;
                            default:
                                q2cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            q2cVar.m(this);
            q2cVar.i.v(d);
            return;
        }
        q2cVar.c = g5c.X;
    }
}
