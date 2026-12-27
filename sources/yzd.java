// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum yzd extends u0e {
    public yzd() {
        super("Doctype", 50);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        zzd zzdVar = u0e.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            eydVar.c = zzdVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                eydVar.m(this);
                eydVar.c = zzdVar;
                return;
            }
            eydVar.l(this);
        }
        eydVar.m(this);
        eydVar.m.s();
        eydVar.j();
        eydVar.c = u0e.a;
    }
}
