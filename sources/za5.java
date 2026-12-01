// default package

import android.view.TextureView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
