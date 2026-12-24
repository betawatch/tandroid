// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wb2 implements ku5 {
    public boolean a;
    public final /* synthetic */ f51 b;
    public final /* synthetic */ h51 c;

    public wb2(h51 h51Var, f51 f51Var) {
        this.c = h51Var;
        this.b = f51Var;
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
        cd9 cd9Var;
        nl0 nl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof cd9;
            f51 f51Var = this.b;
            if (z && (nl0Var = (cd9Var = (cd9) drawable).A0) != null && nl0Var.h()) {
                cd9Var.z0 = new dz1(this, f51Var, (byte) 26);
            } else {
                this.c.d();
                f51Var.run();
            }
        }
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
