// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x61 extends i81 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(ig3 ig3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = ig3Var;
    }

    public final void f(boolean z) {
        lqa lqaVar;
        lqa lqaVar2;
        l71 l71Var = (l71) this.J;
        if (!z) {
            lqaVar = ((e) l71Var).simpleActionBar;
            lqaVar.M();
            return;
        }
        qm0 qm0Var = l71Var.T;
        if (qm0Var != null) {
            qm0Var.a(true, true);
        }
        lqaVar2 = ((e) l71Var).simpleActionBar;
        lqaVar2.g0();
    }

    @Override // i81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ig3) this.J).m1 - a.getCurrentActionBarHeight()) - gl.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(l71 l71Var, Context context, l71 l71Var2, j15 j15Var, xpa xpaVar) {
        super(context, l71Var2, j15Var, xpaVar);
        this.J = l71Var;
    }
}
