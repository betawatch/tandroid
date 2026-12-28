// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yya implements y55, z55 {
    public final /* synthetic */ gza a;

    @Override // z55
    public final int k() {
        return this.a.U0();
    }

    @Override // y55
    public final void q(int i) {
        gza gzaVar = this.a;
        iu3 iu3Var = gzaVar.l2;
        if (Build.VERSION.SDK_INT < 31 || iu3Var == null) {
            return;
        }
        if (esg.a(i, 4)) {
            iu3Var.h(gzaVar.Y0.e());
        }
        iu3Var.e(gzaVar.q2, gzaVar.b.getWidth(), gzaVar.b.getHeight());
    }
}
