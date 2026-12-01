// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ya2 implements nq5 {
    public boolean a;
    public final /* synthetic */ l41 b;
    public final /* synthetic */ n41 c;

    public ya2(n41 n41Var, l41 l41Var) {
        this.c = n41Var;
        this.b = l41Var;
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
        t69 t69Var;
        pk0 pk0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof t69;
            l41 l41Var = this.b;
            if (z && (pk0Var = (t69Var = (t69) drawable).C0) != null && pk0Var.g()) {
                t69Var.B0 = new sy1(this, l41Var, (byte) 27);
            } else {
                this.c.d();
                l41Var.run();
            }
        }
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
