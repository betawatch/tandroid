// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yqa extends m86 {
    public final /* synthetic */ rzf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(rzf rzfVar, Context context) {
        super(context);
        this.r = rzfVar;
    }

    @Override // m86, nc9
    public final void g(View view, mc9 mc9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            cc9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, cc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                mc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // m86
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
