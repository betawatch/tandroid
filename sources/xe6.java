// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xe6 extends RelativeLayout {
    public r26 a;
    public boolean b;
    public final /* synthetic */ LaunchActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe6(LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity2);
        this.c = launchActivity;
        this.a = r26.e;
        s55 s55Var = new s55((Object) this, (byte) 28);
        WeakHashMap weakHashMap = dme.a;
        vle.i(this, s55Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ActionBarLayout actionBarLayout = this.c.t0;
        if (actionBarLayout != null) {
            actionBarLayout.P(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        LaunchActivity launchActivity = this.c;
        if (launchActivity.Q0) {
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
        } else {
            r26 r26Var = this.a;
            int o1 = an.o1(measuredWidth, r26Var.a, r26Var.c);
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
            launchActivity.u0.getView().layout(o1, 0, launchActivity.u0.getView().getMeasuredWidth() + o1, launchActivity.u0.getView().getMeasuredHeight());
        }
        int measuredWidth2 = (measuredWidth - launchActivity.t0.getView().getMeasuredWidth()) / 2;
        int M = an.M(8.0f) + this.a.b;
        launchActivity.t0.getView().layout(measuredWidth2, M, launchActivity.t0.getView().getMeasuredWidth() + measuredWidth2, launchActivity.t0.getView().getMeasuredHeight() + M);
        tb1 tb1Var = launchActivity.x0;
        tb1Var.layout(0, 0, tb1Var.getMeasuredWidth(), launchActivity.x0.getMeasuredHeight());
        FrameLayout frameLayout = launchActivity.w0;
        frameLayout.layout(0, 0, frameLayout.getMeasuredWidth(), launchActivity.w0.getMeasuredHeight());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        String str = LaunchActivity.I1;
        boolean z = an.E;
        LaunchActivity launchActivity = this.c;
        if ((!z && (!an.R1() || launchActivity.getResources().getConfiguration().orientation == 2)) == launchActivity.Q0 && !launchActivity.R0) {
            launchActivity.R0 = true;
            an.h3(new k46(this, (byte) 7));
        }
        if (launchActivity.Q0) {
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        } else {
            r26 r26Var = this.a;
            int o1 = an.o1(size, r26Var.a, r26Var.c);
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(o1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            launchActivity.u0.getView().measure(View.MeasureSpec.makeMeasureSpec(size - o1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        launchActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        launchActivity.w0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        ViewGroup view = launchActivity.t0.getView();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(an.M(500.0f), size - an.M(16.0f)), TLObject.FLAG_30);
        r26 r26Var2 = this.a;
        view.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((size2 - r26Var2.b) - r26Var2.d) - an.M(16.0f), TLObject.FLAG_30));
        this.b = false;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
