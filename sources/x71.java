// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        cva cvaVar;
        cva cvaVar2;
        l81 l81Var = (l81) this.J;
        if (!z) {
            cvaVar = ((e) l81Var).simpleActionBar;
            cvaVar.L();
            return;
        }
        on0 on0Var = l81Var.T;
        if (on0Var != null) {
            on0Var.a(true, true);
        }
        cvaVar2 = ((e) l81Var).simpleActionBar;
        cvaVar2.f0();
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
    public x71(l81 l81Var, Context context, l81 l81Var2, m45 m45Var, iua iuaVar) {
        super(context, l81Var2, m45Var, iuaVar);
        this.J = l81Var;
    }
}
