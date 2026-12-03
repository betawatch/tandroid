// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ xf5 b;

    public vf5(xf5 xf5Var, FrameLayout frameLayout) {
        this.b = xf5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        xf5 xf5Var = this.b;
        qi1 qi1Var = xf5Var.A0;
        if (qi1Var == null) {
            qi1Var = (qi1) xf5Var.C0(xf5Var.a0);
            xf5Var.A0 = qi1Var;
        }
        qi1Var.f.setOnClickListener(new me5(this, (byte) 4));
    }
}
