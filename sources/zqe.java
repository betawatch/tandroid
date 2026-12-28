// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum zqe extends vre {
    public zqe() {
        super("Doctype", 50);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        are areVar = vre.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fpeVar.c = areVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                fpeVar.m(this);
                fpeVar.c = areVar;
                return;
            }
            fpeVar.l(this);
        }
        fpeVar.m(this);
        fpeVar.m.s();
        fpeVar.j();
        fpeVar.c = vre.a;
    }
}
