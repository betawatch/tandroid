// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zi0 implements yi0 {
    public final /* synthetic */ m2b a;

    public zi0(m2b m2bVar) {
        this.a = m2bVar;
    }

    @Override // yi0
    public final void a(mx2 mx2Var) {
        boolean d = mx2Var.d();
        m2b m2bVar = this.a;
        if (d) {
            m2bVar.j(null, m2bVar.E);
            return;
        }
        hde hdeVar = m2bVar.u;
        if (hdeVar != null) {
            ((yb5) hdeVar.b).onConnectionFailed(mx2Var);
        }
    }
}
