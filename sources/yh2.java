// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh2 implements md, oic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ yh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((cec) obj, (View) obj2);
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
