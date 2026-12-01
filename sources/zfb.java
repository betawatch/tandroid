// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zfb extends jt3 {
    public final /* synthetic */ ugb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfb(ugb ugbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ugbVar;
    }

    @Override // jt3
    public final void k0(boolean z) {
        ugb ugbVar = this.c0;
        ugbVar.p1.b(ugbVar.d1.getText());
        ugbVar.p1.a(false, z, ugbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        la9 la9Var = this.c0.P0;
        if (la9Var != null) {
            la9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // jt3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        ugb ugbVar = this.c0;
        ugbVar.G0.setValue(isDual());
        ugbVar.G0.setContentDescription(ve6.M0(isDual() ? 2131754882 : 2131754883, null));
        ugbVar.e0(ugbVar.B());
    }
}
