// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xb9 extends yc9 implements sm5 {
    public final qic a;
    public final lc9 b;
    public final int c;
    public final boolean d;

    public xb9(lc9 lc9Var, qic qicVar, int i, boolean z) {
        this.b = lc9Var;
        this.a = qicVar;
        this.c = i;
        this.d = z;
    }

    @Override // sm5
    public final void a(mkb mkbVar, RectF rectF) {
        mkbVar.b = true;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            od9 U = recyclerView.U(view);
            rc9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : ol.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // sm5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override // yc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof lc9) {
            ((lc9) recyclerView).U0(canvas);
        }
    }
}
