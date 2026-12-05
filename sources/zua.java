// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zua extends h96 {
    public final /* synthetic */ lyc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zua(lyc lycVar, Context context) {
        super(context);
        this.r = lycVar;
    }

    @Override // h96, qe9
    public final void g(View view, pe9 pe9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            fe9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, fe9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                pe9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // h96
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
