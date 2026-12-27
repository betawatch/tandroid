// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vub extends su5 {
    public final /* synthetic */ gvb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vub(gvb gvbVar, Context context) {
        super(context);
        this.d = gvbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gvb gvbVar = this.d;
        fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
        lla llaVar = gvbVar.x;
        if (llaVar != null && currentPeerView != null) {
            ml8 ml8Var = currentPeerView.G0;
            llaVar.setOffset(gvbVar.i0);
            float f = gvbVar.x.f;
            wub wubVar = gvbVar.r0;
            if (f == 1.0f) {
                wubVar.setVisibility(4);
            } else {
                wubVar.setVisibility(0);
            }
            gvbVar.r0.B();
            float top = ml8Var.getTop() + currentPeerView.getTop();
            float f2 = gvbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ml8Var.getMeasuredHeight() > 0) {
                gvbVar.t1 = ml8Var.getMeasuredHeight();
            }
            float V1 = an.V1(1.0f, gvbVar.x.n / gvbVar.t1, f2);
            gvbVar.r0.setPivotY(top);
            gvbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            gvbVar.r0.setScaleX(V1);
            gvbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (gvbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, gvbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) an.V1(10.0f, 6.0f / r6, gvbVar.x.f);
            ml8Var.invalidateOutline();
            gvbVar.r0.setTranslationY((gvbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            gvbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - gvbVar.g1.getTop()) - an.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        gvb gvbVar = this.d;
        if (!gvbVar.b || gvbVar.c) {
            View rootView = getRootView();
            Rect rect = an.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? an.m : 0)) - an.s1(rootView)) - (rect.bottom - rect.top));
            }
            gvbVar.g(i3);
            size += gvbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        wub wubVar = gvbVar.r0;
        if (size > i4) {
            wubVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            wubVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        gvbVar.C0.getLayoutParams().height = size + 1;
        gvbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) gvbVar.C0.getLayoutParams()).topMargin = an.m;
        super.onMeasure(i, i2);
    }
}
