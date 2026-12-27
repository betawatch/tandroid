// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x72 extends zp6 {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ a38 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x72(xp6 xp6Var, Context context, krd krdVar, boolean z) {
        super(krdVar, context, false, z);
        this.I = xp6Var;
    }

    @Override // to9
    public final void f() {
        byte b = this.H;
        a38 a38Var = this.I;
        switch (b) {
            case 0:
                a82 a82Var = (a82) a38Var;
                x72 x72Var = a82Var.l0;
                u4b u4bVar = a82Var.Q;
                if (u4bVar != null) {
                    u4bVar.setShowSearchProgress(x72Var.w);
                }
                TextView textView = a82Var.P;
                if (textView != null) {
                    textView.setText(qo6.a0(null, null, 2131747734, x72Var.h));
                }
                super.f();
                break;
            default:
                xp6 xp6Var = (xp6) a38Var;
                u4b u4bVar2 = xp6Var.r;
                if (u4bVar2 != null) {
                    u4bVar2.setShowSearchProgress(xp6Var.W.w);
                }
                TextView textView2 = xp6Var.n;
                if (textView2 != null) {
                    textView2.setText(qo6.a0(null, null, 2131747734, xp6Var.W.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x72(a82 a82Var, Context context, krd krdVar, boolean z) {
        super(krdVar, context, z, false);
        this.I = a82Var;
    }
}
