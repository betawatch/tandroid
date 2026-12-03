// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb4 implements kc4, hr5 {
    public final /* synthetic */ gc4 a;

    public /* synthetic */ xb4(gc4 gc4Var) {
        this.a = gc4Var;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        gc4 gc4Var = this.a;
        if (gc4Var.T >= 1.0f) {
            gc4Var.post(new wb4(gc4Var, (byte) 1));
        }
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
