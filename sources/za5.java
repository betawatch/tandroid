// default package

import android.view.TextureView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class za5 implements pi8 {
    public final /* synthetic */ jc5 a;

    public za5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // pi8
    public final TextureView B() {
        return null;
    }

    @Override // pi8
    public final void c0(z77 z77Var) {
        this.a.b.invalidate();
    }

    @Override // pi8
    public final void o(z77 z77Var) {
        jc5 jc5Var = this.a;
        jc5Var.F1.M0(true);
        jc5Var.R3.f.r0(gl.M(13.0f), gl.M(13.0f), 0, 0);
        jc5Var.b.invalidate();
    }
}
