// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x52 extends sj6 {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ uv7 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(qj6 qj6Var, Context context, wie wieVar, boolean z) {
        super(wieVar, context, false, z);
        this.I = qj6Var;
    }

    @Override // of9
    public final void f() {
        byte b = this.H;
        uv7 uv7Var = this.I;
        switch (b) {
            case 0:
                a62 a62Var = (a62) uv7Var;
                x52 x52Var = a62Var.l0;
                tta ttaVar = a62Var.Q;
                if (ttaVar != null) {
                    ttaVar.setShowSearchProgress(x52Var.w);
                }
                TextView textView = a62Var.P;
                if (textView != null) {
                    textView.setText(ki6.a0(null, null, 2131747734, x52Var.h));
                }
                super.f();
                break;
            default:
                qj6 qj6Var = (qj6) uv7Var;
                tta ttaVar2 = qj6Var.r;
                if (ttaVar2 != null) {
                    ttaVar2.setShowSearchProgress(qj6Var.W.w);
                }
                TextView textView2 = qj6Var.n;
                if (textView2 != null) {
                    textView2.setText(ki6.a0(null, null, 2131747734, qj6Var.W.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(a62 a62Var, Context context, wie wieVar, boolean z) {
        super(wieVar, context, z, false);
        this.I = a62Var;
    }
}
