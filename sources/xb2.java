// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xb2 implements vt5 {
    public boolean a;
    public final /* synthetic */ i51 b;
    public final /* synthetic */ k51 c;

    public xb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
        ab9 ab9Var;
        ol0 ol0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof ab9;
            i51 i51Var = this.b;
            if (z && (ol0Var = (ab9Var = (ab9) drawable).C0) != null && ol0Var.h()) {
                ab9Var.B0 = new kz1(this, i51Var, (byte) 26);
            } else {
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
