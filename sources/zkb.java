// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zkb extends av3 {
    public final /* synthetic */ ulb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zkb(ulb ulbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ulbVar;
    }

    @Override // av3
    public final void k0(boolean z) {
        ulb ulbVar = this.c0;
        ulbVar.p1.b(ulbVar.d1.getText());
        ulbVar.p1.a(false, z, ulbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        ve9 ve9Var = this.c0.P0;
        if (ve9Var != null) {
            ve9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // av3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        ulb ulbVar = this.c0;
        ulbVar.G0.setValue(isDual());
        ulbVar.G0.setContentDescription(hi6.M0(isDual() ? 2131754882 : 2131754883, null));
        ulbVar.e0(ulbVar.B());
    }
}
