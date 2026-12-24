// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class woa extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpa b;

    public /* synthetic */ woa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f31 f31Var;
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                }
                b41 b41Var = b41.x;
                if (b41Var != null && (f31Var = b41Var.e) != null && (f31Var.getParent() instanceof View) && ((View) b41.x.e.getParent()).getParent() == tpaVar.s1) {
                    b41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    tpaVar.Q0();
                    tpaVar.h2 = tpaVar.g2;
                    break;
                }
                break;
        }
    }
}
