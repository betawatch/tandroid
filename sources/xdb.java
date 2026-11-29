// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xdb extends jt3 {
    public final /* synthetic */ seb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdb(seb sebVar, Context context, boolean z) {
        super(context, z);
        this.c0 = sebVar;
    }

    @Override // jt3
    public final void k0(boolean z) {
        seb sebVar = this.c0;
        sebVar.p1.b(sebVar.d1.getText());
        sebVar.p1.a(false, z, sebVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        k89 k89Var = this.c0.P0;
        if (k89Var != null) {
            k89Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // jt3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        seb sebVar = this.c0;
        sebVar.G0.setValue(isDual());
        sebVar.G0.setContentDescription(nd6.M0(isDual() ? 2131754882 : 2131754883, null));
        sebVar.e0(sebVar.B());
    }
}
