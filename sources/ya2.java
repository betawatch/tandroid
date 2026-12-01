// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ya2 implements oq5 {
    public boolean a;
    public final /* synthetic */ l41 b;
    public final /* synthetic */ n41 c;

    public ya2(n41 n41Var, l41 l41Var) {
        this.c = n41Var;
        this.b = l41Var;
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
        r69 r69Var;
        pk0 pk0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof r69;
            l41 l41Var = this.b;
            if (z && (pk0Var = (r69Var = (r69) drawable).C0) != null && pk0Var.g()) {
                r69Var.B0 = new sy1(this, l41Var, (byte) 27);
            } else {
                this.c.d();
                l41Var.run();
            }
        }
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
