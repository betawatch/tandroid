// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class vhb extends mm5 {
    public final /* synthetic */ gib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhb(gib gibVar, Context context) {
        super(context);
        this.d = gibVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gib gibVar = this.d;
        nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
        q9a q9aVar = gibVar.x;
        if (q9aVar != null && currentPeerView != null) {
            sa8 sa8Var = currentPeerView.W0;
            q9aVar.setOffset(gibVar.f0);
            float f = gibVar.x.f;
            whb whbVar = gibVar.o0;
            if (f == 1.0f) {
                whbVar.setVisibility(4);
            } else {
                whbVar.setVisibility(0);
            }
            gibVar.o0.B();
            float top = sa8Var.getTop() + currentPeerView.getTop();
            float f2 = gibVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (sa8Var.getMeasuredHeight() > 0) {
                gibVar.q1 = sa8Var.getMeasuredHeight();
            }
            float S1 = ol.S1(1.0f, gibVar.x.n / gibVar.q1, f2);
            gibVar.o0.setPivotY(top);
            gibVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            gibVar.o0.setScaleX(S1);
            gibVar.o0.setScaleY(S1);
            currentPeerView.P2 = true;
            if (gibVar.f0 == 0.0f) {
                currentPeerView.U0(0.0f, 0.0f, null);
            } else {
                currentPeerView.U0(f2, S1, gibVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.s1.b = (int) ol.S1(10.0f, 6.0f / r6, gibVar.x.f);
            sa8Var.invalidateOutline();
            gibVar.o0.setTranslationY((gibVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            gibVar.d1.setTranslationY(((currentPeerView.W0.getY() + currentPeerView.getY()) - gibVar.d1.getTop()) - ol.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        gib gibVar = this.d;
        if (!gibVar.b || gibVar.c) {
            View rootView = getRootView();
            Rect rect = ol.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? ol.m : 0)) - ol.p1(rootView)) - (rect.bottom - rect.top));
            }
            gibVar.g(i3);
            size += gibVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        whb whbVar = gibVar.o0;
        if (size > i4) {
            whbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            whbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        gibVar.z0.getLayoutParams().height = size + 1;
        gibVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) gibVar.z0.getLayoutParams()).topMargin = ol.m;
        super.onMeasure(i, i2);
    }
}
