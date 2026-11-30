// default package

import android.view.TextureView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y85 implements cg8 {
    public final /* synthetic */ ha5 a;

    public y85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override // cg8
    public final TextureView D() {
        return null;
    }

    @Override // cg8
    public final void J(y57 y57Var) {
        this.a.b.invalidate();
    }

    @Override // cg8
    public final void k(y57 y57Var) {
        ha5 ha5Var = this.a;
        ha5Var.J1.L0(true);
        ha5Var.V3.f.r0(gl.M(13.0f), gl.M(13.0f), 0, 0);
        ha5Var.b.invalidate();
    }
}
