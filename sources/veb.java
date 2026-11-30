// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class veb extends os3 {
    public final /* synthetic */ qfb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veb(qfb qfbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = qfbVar;
    }

    @Override // os3
    public final void k0(boolean z) {
        qfb qfbVar = this.c0;
        qfbVar.p1.b(qfbVar.d1.getText());
        qfbVar.p1.a(false, z, qfbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        i99 i99Var = this.c0.P0;
        if (i99Var != null) {
            i99Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // os3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        qfb qfbVar = this.c0;
        qfbVar.G0.setValue(isDual());
        qfbVar.G0.setContentDescription(xd6.M0(isDual() ? 2131754882 : 2131754883, null));
        qfbVar.e0(qfbVar.B());
    }
}
