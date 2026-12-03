// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vx3 implements jr5 {
    public final /* synthetic */ wx3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u87 c;
    public final /* synthetic */ xx3 d;

    public vx3(xx3 xx3Var, wx3 wx3Var, boolean z, u87 u87Var) {
        this.d = xx3Var;
        this.a = wx3Var;
        this.b = z;
        this.c = u87Var;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
        u87 u87Var;
        if (this.b && (u87Var = this.c) != null && u87Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
