// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum zdc extends hgc {
    public zdc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d == '!') {
            rdcVar.h("<!");
            rdcVar.c = hgc.M;
        } else if (d == '/') {
            rdcVar.e();
            rdcVar.c = hgc.K;
        } else {
            rdcVar.h("<");
            mn1Var.q();
            rdcVar.c = hgc.f;
        }
    }
}
