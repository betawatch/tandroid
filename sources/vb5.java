// default package

import android.view.TextureView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vb5 implements fj8 {
    public final /* synthetic */ fd5 a;

    public vb5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override // fj8
    public final void J(u87 u87Var) {
        this.a.b.invalidate();
    }

    @Override // fj8
    public final void o(u87 u87Var) {
        fd5 fd5Var = this.a;
        fd5Var.F1.M0(true);
        fd5Var.R3.f.r0(pl.M(13.0f), pl.M(13.0f), 0, 0);
        fd5Var.b.invalidate();
    }

    @Override // fj8
    public final TextureView t() {
        return null;
    }
}
