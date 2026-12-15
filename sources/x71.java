// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x71 extends j91 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x71(yh3 yh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = yh3Var;
    }

    public final void f(boolean z) {
        bva bvaVar;
        bva bvaVar2;
        l81 l81Var = (l81) this.J;
        if (!z) {
            bvaVar = ((e) l81Var).simpleActionBar;
            bvaVar.L();
            return;
        }
        on0 on0Var = l81Var.T;
        if (on0Var != null) {
            on0Var.a(true, true);
        }
        bvaVar2 = ((e) l81Var).simpleActionBar;
        bvaVar2.f0();
    }

    @Override // j91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((yh3) this.J).m1 - a.getCurrentActionBarHeight()) - bm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x71(l81 l81Var, Context context, l81 l81Var2, l45 l45Var, hua huaVar) {
        super(context, l81Var2, l45Var, huaVar);
        this.J = l81Var;
    }
}
