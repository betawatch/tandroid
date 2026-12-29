// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xkb extends qv3 {
    public final /* synthetic */ rlb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xkb(rlb rlbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = rlbVar;
    }

    @Override // qv3
    public final void k0(boolean z) {
        rlb rlbVar = this.f0;
        rlbVar.s1.b(rlbVar.g1.getText());
        rlbVar.s1.a(false, z, rlbVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        vf9 vf9Var = this.f0.S0;
        if (vf9Var != null) {
            vf9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // qv3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        rlb rlbVar = this.f0;
        rlbVar.J0.setValue(isDual());
        rlbVar.J0.setContentDescription(fj6.M0(isDual() ? 2131754882 : 2131754883, null));
        rlbVar.e0(rlbVar.B());
    }
}
