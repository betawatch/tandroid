// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum w5c extends e7c {
    public w5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String h = ul1Var.h(e7c.I0);
        if (h.length() > 0) {
            o4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                z4c z4cVar = e7c.a;
                if (d == 65535) {
                    o4cVar.l(this);
                    o4cVar.c = z4cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = o4cVar.c('>', true);
                        i4c i4cVar = o4cVar.i;
                        if (c != null) {
                            i4cVar.x(c);
                            return;
                        } else {
                            i4cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case uv7.w0 /* 60 */:
                            case uv7.x0 /* 61 */:
                                break;
                            case uv7.y0 /* 62 */:
                                o4cVar.k();
                                o4cVar.c = z4cVar;
                                break;
                            default:
                                o4cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            o4cVar.m(this);
            o4cVar.i.v(d);
            return;
        }
        o4cVar.c = e7c.X;
    }
}
