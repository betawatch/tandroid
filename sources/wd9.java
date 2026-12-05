// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class wd9 extends mqc {
    public final tra W;
    public boolean a0;
    public View b0;
    public View c0;

    public wd9(Context context, hvb hvbVar, tra traVar) {
        super(context, hvbVar);
        this.W = traVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // mqc
    public final boolean A(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean A = super.A(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                tra traVar = this.W;
                traVar.g("PAGER_DRAG_ABORTED");
                traVar.s();
            }
        }
        return A;
    }

    @Override // mqc
    public final void E(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.E(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.b0 = null;
        this.c0 = null;
        tra traVar = this.W;
        traVar.f("PAGE_BOUND", view, 0, 0, true);
        if (traVar.P == null) {
            return;
        }
        if (traVar.e0) {
            traVar.i("page_bound");
        }
        RecyclerView h = traVar.P.h(view);
        traVar.b(h);
        traVar.P.q(h);
        traVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        tra traVar = this.W;
        boolean o = traVar.o(x, y);
        this.a0 = o;
        traVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // mqc
    public final boolean c(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        tra traVar = this.W;
        canvas.clipRect(x, -traVar.getTopBleed(), view.getX() + view.getWidth(), traVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // mqc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // mqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        L(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tra traVar = this.W;
        if (motionEvent == null) {
            traVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return A(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            traVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && A(motionEvent);
    }

    @Override // mqc
    public final void t() {
        tra traVar = this.W;
        traVar.g("PAGER_SCROLL_END");
        traVar.s();
    }

    @Override // mqc
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // mqc
    public final void v(boolean z) {
        this.W.s();
    }

    @Override // mqc
    public final void z(int i) {
        tra traVar = this.W;
        traVar.g("PAGER_TAB_END");
        traVar.s();
    }
}
