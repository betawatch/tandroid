// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class yb9 extends xnc {
    public final wpa W;
    public boolean a0;
    public View b0;
    public View c0;

    public yb9(Context context, ysb ysbVar, wpa wpaVar) {
        super(context, ysbVar);
        this.W = wpaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // xnc
    public final void A(int i) {
        wpa wpaVar = this.W;
        wpaVar.g("PAGER_TAB_END");
        wpaVar.s();
    }

    @Override // xnc
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean B = super.B(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                wpa wpaVar = this.W;
                wpaVar.g("PAGER_DRAG_ABORTED");
                wpaVar.s();
            }
        }
        return B;
    }

    @Override // xnc
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.b0 = null;
        this.c0 = null;
        wpa wpaVar = this.W;
        wpaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (wpaVar.P == null) {
            return;
        }
        if (wpaVar.e0) {
            wpaVar.i("page_bound");
        }
        RecyclerView f = wpaVar.P.f(view);
        wpaVar.b(f);
        wpaVar.P.p(f);
        wpaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        wpa wpaVar = this.W;
        boolean o = wpaVar.o(x, y);
        this.a0 = o;
        wpaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // xnc
    public final boolean c(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        wpa wpaVar = this.W;
        canvas.clipRect(x, -wpaVar.getTopBleed(), view.getX() + view.getWidth(), wpaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // xnc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // xnc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // xnc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wpa wpaVar = this.W;
        if (motionEvent == null) {
            wpaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            wpaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && B(motionEvent);
    }

    @Override // xnc
    public final void t() {
        wpa wpaVar = this.W;
        wpaVar.g("PAGER_SCROLL_END");
        wpaVar.s();
    }

    @Override // xnc
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // xnc
    public final void v(boolean z) {
        this.W.s();
    }
}
