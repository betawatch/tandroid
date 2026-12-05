// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh2 implements nd, dkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ yh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((rfc) obj, (View) obj2);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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
