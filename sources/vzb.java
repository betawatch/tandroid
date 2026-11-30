// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum vzb extends p0c {
    public vzb() {
        super("DoctypeName", 52);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        if (kk1Var.o()) {
            qxbVar.e.append(kk1Var.e());
            return;
        }
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            qxbVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            kyb kybVar = p0c.a;
            if (d == '>') {
                zxbVar.j();
                zxbVar.c = kybVar;
                return;
            } else if (d == 65535) {
                zxbVar.l(this);
                zxbVar.j();
                zxbVar.c = kybVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                qxbVar.e.append(d);
                return;
            }
        }
        zxbVar.c = p0c.r0;
    }
}
