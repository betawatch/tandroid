// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class yub extends wy3 {
    public final /* synthetic */ svb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yub(svb svbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = svbVar;
    }

    @Override // wy3
    public final void k0(boolean z) {
        svb svbVar = this.f0;
        svbVar.s1.b(svbVar.g1.getText());
        svbVar.s1.a(false, z, svbVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        nn9 nn9Var = this.f0.S0;
        if (nn9Var != null) {
            nn9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // wy3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        svb svbVar = this.f0;
        svbVar.J0.setValue(isDual());
        svbVar.J0.setContentDescription(xo6.M0(isDual() ? 2131754882 : 2131754883, null));
        svbVar.e0(svbVar.B());
    }
}
