// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wx3 implements qr5 {
    public final /* synthetic */ xx3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ e97 c;
    public final /* synthetic */ yx3 d;

    public wx3(yx3 yx3Var, xx3 xx3Var, boolean z, e97 e97Var) {
        this.d = yx3Var;
        this.a = xx3Var;
        this.b = z;
        this.c = e97Var;
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
        e97 e97Var;
        if (this.b && (e97Var = this.c) != null && e97Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }
}
