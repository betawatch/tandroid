// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        kqa kqaVar;
        kqa kqaVar2;
        l71 l71Var = (l71) this.J;
        if (!z) {
            kqaVar = ((e) l71Var).simpleActionBar;
            kqaVar.M();
            return;
        }
        qm0 qm0Var = l71Var.T;
        if (qm0Var != null) {
            qm0Var.a(true, true);
        }
        kqaVar2 = ((e) l71Var).simpleActionBar;
        kqaVar2.g0();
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
    public x61(l71 l71Var, Context context, l71 l71Var2, k15 k15Var, wpa wpaVar) {
        super(context, l71Var2, k15Var, wpaVar);
        this.J = l71Var;
    }
}
