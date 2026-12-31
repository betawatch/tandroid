// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zx3 implements xq5 {
    public final /* synthetic */ ay3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ by3 d;

    public zx3(by3 by3Var, ay3 ay3Var, boolean z, z77 z77Var) {
        this.d = by3Var;
        this.a = ay3Var;
        this.b = z;
        this.c = z77Var;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
        z77 z77Var;
        if (this.b && (z77Var = this.c) != null && z77Var.R2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
