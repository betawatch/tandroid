// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements nd, dkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp8 b;

    public /* synthetic */ wp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((rfc) obj).d == 1) {
            hsb hsbVar = (hsb) view;
            boolean z = !hsbVar.e.h;
            xp8 xp8Var = this.b;
            xp8Var.n = z;
            hsbVar.setChecked(z);
            xp8Var.d.g3.O(true);
            xp8Var.Z(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.d0();
                break;
            default:
                xp8Var.finishFragment();
                break;
        }
    }
}
