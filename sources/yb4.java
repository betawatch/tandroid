// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb4 implements lc4, ir5 {
    public final /* synthetic */ hc4 a;

    public /* synthetic */ yb4(hc4 hc4Var) {
        this.a = hc4Var;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        hc4 hc4Var = this.a;
        if (hc4Var.T >= 1.0f) {
            hc4Var.post(new xb4(hc4Var, (byte) 1));
        }
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }
}
