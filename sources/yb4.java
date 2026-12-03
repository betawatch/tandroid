// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb4 implements lc4, jr5 {
    public final /* synthetic */ hc4 a;

    public /* synthetic */ yb4(hc4 hc4Var) {
        this.a = hc4Var;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        hc4 hc4Var = this.a;
        if (hc4Var.T >= 1.0f) {
            hc4Var.post(new xb4(hc4Var, (byte) 1));
        }
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
