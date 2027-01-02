// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zh0 implements yh0 {
    public final /* synthetic */ sia a;

    public zh0(sia siaVar) {
        this.a = siaVar;
    }

    @Override // yh0
    public final void a(ks2 ks2Var) {
        boolean d = ks2Var.d();
        sia siaVar = this.a;
        if (d) {
            siaVar.j(null, siaVar.E);
            return;
        }
        abb abbVar = siaVar.u;
        if (abbVar != null) {
            ((h35) abbVar.b).onConnectionFailed(ks2Var);
        }
    }
}
