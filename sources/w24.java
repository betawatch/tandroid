// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w24 implements b06 {
    public final /* synthetic */ x24 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fi7 c;
    public final /* synthetic */ y24 d;

    public w24(y24 y24Var, x24 x24Var, boolean z, fi7 fi7Var) {
        this.d = y24Var;
        this.a = x24Var;
        this.b = z;
        this.c = fi7Var;
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
        fi7 fi7Var;
        if (this.b && (fi7Var = this.c) != null && fi7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
