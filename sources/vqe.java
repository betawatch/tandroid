// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum vqe extends vre {
    public vqe() {
        super("CommentEndDash", 47);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d == 0) {
            fpeVar.m(this);
            StringBuilder sb = voeVar.e;
            sb.append('-');
            sb.append((char) 65533);
            fpeVar.c = uqeVar;
            return;
        }
        if (d == '-') {
            fpeVar.c = vre.p0;
            return;
        }
        if (d == 65535) {
            fpeVar.l(this);
            fpeVar.i();
            fpeVar.c = vre.a;
        } else {
            StringBuilder sb2 = voeVar.e;
            sb2.append('-');
            sb2.append(d);
            fpeVar.c = uqeVar;
        }
    }
}
