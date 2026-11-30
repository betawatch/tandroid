// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x89 extends x99 implements xj5 {
    public final hfc a;
    public final l99 b;
    public final int c;
    public final boolean d;

    public x89(l99 l99Var, hfc hfcVar, int i, boolean z) {
        this.b = l99Var;
        this.a = hfcVar;
        this.c = i;
        this.d = z;
    }

    @Override // xj5
    public final void a(hhb hhbVar, RectF rectF) {
        hhbVar.b = true;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            na9 U = recyclerView.U(view);
            r99 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : gl.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // x99
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof l99) {
            ((l99) recyclerView).T0(canvas);
        }
    }

    @Override // xj5
    public final void g(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.T0(canvas);
        canvas.restore();
    }
}
