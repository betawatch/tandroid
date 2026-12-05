// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb4 implements nc4, qr5 {
    public final /* synthetic */ ic4 a;

    public /* synthetic */ wb4(ic4 ic4Var) {
        this.a = ic4Var;
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        ic4 ic4Var = this.a;
        if (ic4Var.d0 >= 1.0f) {
            ic4Var.post(new vb4(ic4Var, (byte) 1));
        }
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }
}
