// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class we9 extends uf9 implements lp5 {
    public final e8f a;
    public final kf9 b;
    public final int c;
    public final boolean d;

    public we9(kf9 kf9Var, e8f e8fVar, int i, boolean z) {
        this.b = kf9Var;
        this.a = e8fVar;
        this.c = i;
        this.d = z;
    }

    @Override // lp5
    public final void a(wmb wmbVar, RectF rectF) {
        wmbVar.b = true;
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            kg9 W = recyclerView.W(view);
            of9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : nm.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // lp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // uf9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof kf9) {
            ((kf9) recyclerView).X0(canvas);
        }
    }
}
