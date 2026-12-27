// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum zzd extends u0e {
    public zzd() {
        super("BeforeDoctypeName", 51);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        boolean o = in1Var.o();
        a0e a0eVar = u0e.t0;
        if (o) {
            vxdVar.s();
            eydVar.c = a0eVar;
            return;
        }
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            vxdVar.s();
            vxdVar.e.append((char) 65533);
            eydVar.c = a0eVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                eydVar.l(this);
                vxdVar.s();
                eydVar.j();
                eydVar.c = u0e.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            vxdVar.s();
            vxdVar.e.append(d);
            eydVar.c = a0eVar;
        }
    }
}
