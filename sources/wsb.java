// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class wsb extends ox3 {
    public final /* synthetic */ qtb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsb(qtb qtbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = qtbVar;
    }

    @Override // ox3
    public final void k0(boolean z) {
        qtb qtbVar = this.f0;
        qtbVar.s1.b(qtbVar.g1.getText());
        qtbVar.s1.a(false, z, qtbVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        tl9 tl9Var = this.f0.S0;
        if (tl9Var != null) {
            tl9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // ox3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        qtb qtbVar = this.f0;
        qtbVar.J0.setValue(isDual());
        qtbVar.J0.setContentDescription(on6.M0(isDual() ? 2131754882 : 2131754883, null));
        qtbVar.e0(qtbVar.B());
    }
}
