// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xb2 implements xt5 {
    public boolean a;
    public final /* synthetic */ i51 b;
    public final /* synthetic */ k51 c;

    public xb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
        db9 db9Var;
        ol0 ol0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof db9;
            i51 i51Var = this.b;
            if (z && (ol0Var = (db9Var = (db9) drawable).C0) != null && ol0Var.h()) {
                db9Var.B0 = new kz1(this, i51Var, (byte) 26);
            } else {
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
