// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vva extends ub6 {
    public final /* synthetic */ xnf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vva(xnf xnfVar, Context context) {
        super(context);
        this.r = xnfVar;
    }

    @Override // ub6, gg9
    public final void g(View view, fg9 fg9Var) {
        xa xaVar = this.r.a;
        if (xaVar != null) {
            vf9 layoutManager = xaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, vf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                fg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // ub6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
