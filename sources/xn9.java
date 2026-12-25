// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class xn9 extends o4d {
    public final s2b c0;
    public boolean d0;
    public View e0;
    public View f0;

    public xn9(Context context, z6c z6cVar, s2b s2bVar) {
        super(context, z6cVar);
        this.c0 = s2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // o4d
    public final void A(int i) {
        s2b s2bVar = this.c0;
        s2bVar.g("PAGER_TAB_END");
        s2bVar.s();
    }

    @Override // o4d
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.L;
        boolean B = super.B(motionEvent);
        if (z && !this.L && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.e0 = view;
                this.f0 = view2;
                s2b s2bVar = this.c0;
                s2bVar.g("PAGER_DRAG_ABORTED");
                s2bVar.s();
            }
        }
        return B;
    }

    @Override // o4d
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.e0 = null;
        this.f0 = null;
        s2b s2bVar = this.c0;
        s2bVar.f("PAGE_BOUND", view, 0, 0, true);
        if (s2bVar.S == null) {
            return;
        }
        if (s2bVar.h0) {
            s2bVar.i("page_bound");
        }
        RecyclerView h = s2bVar.S.h(view);
        s2bVar.b(h);
        s2bVar.S.p(h);
        s2bVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        s2b s2bVar = this.c0;
        boolean o = s2bVar.o(x, y);
        this.d0 = o;
        s2bVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        s2b s2bVar = this.c0;
        canvas.clipRect(x, -s2bVar.getTopBleed(), view.getX() + view.getWidth(), s2bVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // o4d
    public final boolean f(MotionEvent motionEvent) {
        return !this.d0 && this.c0.c();
    }

    @Override // o4d
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // o4d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.d0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // o4d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s2b s2bVar = this.c0;
        if (motionEvent == null) {
            s2bVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            s2bVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.d0 && B(motionEvent);
    }

    @Override // o4d
    public final void u() {
        s2b s2bVar = this.c0;
        s2bVar.g("PAGER_SCROLL_END");
        s2bVar.s();
    }

    @Override // o4d
    public final void v() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override // o4d
    public final void w(boolean z) {
        this.c0.s();
    }
}
