// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ww3 implements jp5 {
    public final /* synthetic */ xw3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s67 c;
    public final /* synthetic */ yw3 d;

    public ww3(yw3 yw3Var, xw3 xw3Var, boolean z, s67 s67Var) {
        this.d = yw3Var;
        this.a = xw3Var;
        this.b = z;
        this.c = s67Var;
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
        s67 s67Var;
        if (this.b && (s67Var = this.c) != null && s67Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
