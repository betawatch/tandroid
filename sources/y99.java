// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class y99 extends xlc {
    public final rna W;
    public boolean a0;
    public View b0;
    public View c0;

    public y99(Context context, wqb wqbVar, rna rnaVar) {
        super(context, wqbVar);
        this.W = rnaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // xlc
    public final void B(int i) {
        rna rnaVar = this.W;
        rnaVar.g("PAGER_TAB_END");
        rnaVar.s();
    }

    @Override // xlc
    public final boolean C(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean C = super.C(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                rna rnaVar = this.W;
                rnaVar.g("PAGER_DRAG_ABORTED");
                rnaVar.s();
            }
        }
        return C;
    }

    @Override // xlc
    public final void G(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.G(view, f);
        invalidate();
    }

    public final void M(View view) {
        this.b0 = null;
        this.c0 = null;
        rna rnaVar = this.W;
        rnaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (rnaVar.P == null) {
            return;
        }
        if (rnaVar.e0) {
            rnaVar.i("page_bound");
        }
        RecyclerView k = rnaVar.P.k(view);
        rnaVar.b(k);
        rnaVar.P.q(k);
        rnaVar.s();
    }

    public final void N(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rna rnaVar = this.W;
        boolean o = rnaVar.o(x, y);
        this.a0 = o;
        rnaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // xlc
    public final boolean c(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        rna rnaVar = this.W;
        canvas.clipRect(x, -rnaVar.getTopBleed(), view.getX() + view.getWidth(), rnaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // xlc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // xlc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        N(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // xlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rna rnaVar = this.W;
        if (motionEvent == null) {
            rnaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return C(null);
        }
        N(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            rnaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && C(motionEvent);
    }

    @Override // xlc
    public final void v() {
        rna rnaVar = this.W;
        rnaVar.g("PAGER_SCROLL_END");
        rnaVar.s();
    }

    @Override // xlc
    public final void w() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // xlc
    public final void x(boolean z) {
        this.W.s();
    }
}
