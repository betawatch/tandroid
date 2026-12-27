// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class y5b extends wh6 {
    public final /* synthetic */ wve r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5b(wve wveVar, Context context) {
        super(context);
        this.r = wveVar;
    }

    @Override // wh6, mo9
    public final void g(View view, lo9 lo9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            bo9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, bo9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                lo9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // wh6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
