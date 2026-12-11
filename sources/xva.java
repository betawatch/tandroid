// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xva extends qa6 {
    public final /* synthetic */ dzc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xva(dzc dzcVar, Context context) {
        super(context);
        this.r = dzcVar;
    }

    @Override // qa6, vf9
    public final void g(View view, uf9 uf9Var) {
        ya yaVar = this.r.a;
        if (yaVar != null) {
            kf9 layoutManager = yaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, kf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                uf9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // qa6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
