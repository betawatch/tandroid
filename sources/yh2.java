// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh2 implements md, nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ yh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((bec) obj, (View) obj2);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.f0();
                break;
            case 1:
                bi2Var.finishFragment();
                break;
            default:
                bi2Var.f0();
                break;
        }
    }
}
