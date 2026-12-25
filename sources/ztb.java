// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ztb extends uy3 {
    public final /* synthetic */ uub f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztb(uub uubVar, Context context, boolean z) {
        super(context, z);
        this.f0 = uubVar;
    }

    @Override // uy3
    public final void k0(boolean z) {
        uub uubVar = this.f0;
        uubVar.s1.b(uubVar.g1.getText());
        uubVar.s1.a(false, z, uubVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        nm9 nm9Var = this.f0.S0;
        if (nm9Var != null) {
            nm9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // uy3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        uub uubVar = this.f0;
        uubVar.J0.setValue(isDual());
        uubVar.J0.setContentDescription(uo6.M0(isDual() ? 2131754882 : 2131754883, null));
        uubVar.e0(uubVar.B());
    }
}
