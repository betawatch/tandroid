// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zi0 implements yi0 {
    public final /* synthetic */ l3b a;

    public zi0(l3b l3bVar) {
        this.a = l3bVar;
    }

    @Override // yi0
    public final void a(nx2 nx2Var) {
        boolean d = nx2Var.d();
        l3b l3bVar = this.a;
        if (d) {
            l3bVar.j(null, l3bVar.E);
            return;
        }
        tee teeVar = l3bVar.u;
        if (teeVar != null) {
            ((zb5) teeVar.b).onConnectionFailed(nx2Var);
        }
    }
}
