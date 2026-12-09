// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vb2 implements bt5 {
    public boolean a;
    public final /* synthetic */ i51 b;
    public final /* synthetic */ k51 c;

    public vb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
        ia9 ia9Var;
        nl0 nl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof ia9;
            i51 i51Var = this.b;
            if (z && (nl0Var = (ia9Var = (ia9) drawable).C0) != null && nl0Var.h()) {
                ia9Var.B0 = new kz1(this, i51Var, (byte) 28);
            } else {
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
