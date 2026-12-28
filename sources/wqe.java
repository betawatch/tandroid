// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum wqe extends vre {
    public wqe() {
        super("CommentEnd", 48);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d == 0) {
            fpeVar.m(this);
            StringBuilder sb = voeVar.e;
            sb.append("--");
            sb.append((char) 65533);
            fpeVar.c = uqeVar;
            return;
        }
        if (d == '!') {
            fpeVar.m(this);
            fpeVar.c = vre.q0;
            return;
        }
        if (d == '-') {
            fpeVar.m(this);
            voeVar.e.append('-');
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.i();
            fpeVar.c = qpeVar;
        } else if (d == 65535) {
            fpeVar.l(this);
            fpeVar.i();
            fpeVar.c = qpeVar;
        } else {
            fpeVar.m(this);
            StringBuilder sb2 = voeVar.e;
            sb2.append("--");
            sb2.append(d);
            fpeVar.c = uqeVar;
        }
    }
}
