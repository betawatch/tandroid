// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xt1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ qx1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(qx1 qx1Var, Context context, qx1 qx1Var2, bqd bqdVar, byte b) {
        super(context, qx1Var2, null, true, bqdVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = qx1Var;
                super(context, qx1Var2, null, false, bqdVar);
                break;
            default:
                this.b1 = qx1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        qx1 qx1Var = this.b1;
        switch (b) {
            case 0:
                qx1Var.f1.j(qx1Var.t2, i == 0, true);
                break;
            default:
                qx1Var.f1.j(qx1Var.r2, i == 0, true);
                break;
        }
    }
}
