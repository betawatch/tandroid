// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xb2 implements yt5 {
    public boolean a;
    public final /* synthetic */ i51 b;
    public final /* synthetic */ k51 c;

    public xb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
        eb9 eb9Var;
        ol0 ol0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof eb9;
            i51 i51Var = this.b;
            if (z && (ol0Var = (eb9Var = (eb9) drawable).C0) != null && ol0Var.h()) {
                eb9Var.B0 = new kz1(this, i51Var, (byte) 26);
            } else {
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
