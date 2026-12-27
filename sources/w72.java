// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w72 extends xp6 {
    public final /* synthetic */ byte H = 1;
    public final /* synthetic */ m28 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(vp6 vp6Var, Context context, bqd bqdVar, boolean z) {
        super(bqdVar, context, false, z);
        this.I = vp6Var;
    }

    @Override // un9
    public final void f() {
        byte b = this.H;
        m28 m28Var = this.I;
        switch (b) {
            case 0:
                z72 z72Var = (z72) m28Var;
                w72 w72Var = z72Var.l0;
                v3b v3bVar = z72Var.Q;
                if (v3bVar != null) {
                    v3bVar.setShowSearchProgress(w72Var.w);
                }
                TextView textView = z72Var.P;
                if (textView != null) {
                    textView.setText(oo6.a0(null, null, 2131747734, w72Var.h));
                }
                super.f();
                break;
            default:
                vp6 vp6Var = (vp6) m28Var;
                v3b v3bVar2 = vp6Var.r;
                if (v3bVar2 != null) {
                    v3bVar2.setShowSearchProgress(vp6Var.W.w);
                }
                TextView textView2 = vp6Var.n;
                if (textView2 != null) {
                    textView2.setText(oo6.a0(null, null, 2131747734, vp6Var.W.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(z72 z72Var, Context context, bqd bqdVar, boolean z) {
        super(bqdVar, context, z, false);
        this.I = z72Var;
    }
}
