// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yb9 extends zc9 implements tm5 {
    public final ric a;
    public final mc9 b;
    public final int c;
    public final boolean d;

    public yb9(mc9 mc9Var, ric ricVar, int i, boolean z) {
        this.b = mc9Var;
        this.a = ricVar;
        this.c = i;
        this.d = z;
    }

    @Override // tm5
    public final void a(nkb nkbVar, RectF rectF) {
        nkbVar.b = true;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            pd9 U = recyclerView.U(view);
            sc9 adapter = recyclerView.getAdapter();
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

    @Override // tm5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override // zc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof mc9) {
            ((mc9) recyclerView).U0(canvas);
        }
    }
}
