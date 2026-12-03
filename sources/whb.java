// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class whb extends om5 {
    public final /* synthetic */ hib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whb(hib hibVar, Context context) {
        super(context);
        this.d = hibVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hib hibVar = this.d;
        ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
        r9a r9aVar = hibVar.x;
        if (r9aVar != null && currentPeerView != null) {
            ta8 ta8Var = currentPeerView.W0;
            r9aVar.setOffset(hibVar.f0);
            float f = hibVar.x.f;
            xhb xhbVar = hibVar.o0;
            if (f == 1.0f) {
                xhbVar.setVisibility(4);
            } else {
                xhbVar.setVisibility(0);
            }
            hibVar.o0.B();
            float top = ta8Var.getTop() + currentPeerView.getTop();
            float f2 = hibVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ta8Var.getMeasuredHeight() > 0) {
                hibVar.q1 = ta8Var.getMeasuredHeight();
            }
            float T1 = pl.T1(1.0f, hibVar.x.n / hibVar.q1, f2);
            hibVar.o0.setPivotY(top);
            hibVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            hibVar.o0.setScaleX(T1);
            hibVar.o0.setScaleY(T1);
            currentPeerView.P2 = true;
            if (hibVar.f0 == 0.0f) {
                currentPeerView.U0(0.0f, 0.0f, null);
            } else {
                currentPeerView.U0(f2, T1, hibVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.s1.b = (int) pl.T1(10.0f, 6.0f / r6, hibVar.x.f);
            ta8Var.invalidateOutline();
            hibVar.o0.setTranslationY((hibVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            hibVar.d1.setTranslationY(((currentPeerView.W0.getY() + currentPeerView.getY()) - hibVar.d1.getTop()) - pl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        hib hibVar = this.d;
        if (!hibVar.b || hibVar.c) {
            View rootView = getRootView();
            Rect rect = pl.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pl.m : 0)) - pl.q1(rootView)) - (rect.bottom - rect.top));
            }
            hibVar.g(i3);
            size += hibVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        xhb xhbVar = hibVar.o0;
        if (size > i4) {
            xhbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            xhbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        hibVar.z0.getLayoutParams().height = size + 1;
        hibVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) hibVar.z0.getLayoutParams()).topMargin = pl.m;
        super.onMeasure(i, i2);
    }
}
