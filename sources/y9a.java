// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y9a implements z55, y55 {
    public final /* synthetic */ z9a a;

    public /* synthetic */ y9a(z9a z9aVar) {
        this.a = z9aVar;
    }

    @Override // z55
    public final int k() {
        return aje.u0(aje.X5, this.a.K0);
    }

    @Override // y55
    public final void q(int i) {
        z9a z9aVar = this.a;
        iu3 iu3Var = z9aVar.f2;
        if (Build.VERSION.SDK_INT < 31 || iu3Var == null) {
            return;
        }
        if (esg.a(i, 4)) {
            iu3Var.h(z9aVar.Y0.e());
        }
        iu3Var.e(z9aVar.h2, z9aVar.b.getWidth(), z9aVar.b.getHeight());
    }
}
