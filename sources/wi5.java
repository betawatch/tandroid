// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wi5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ yi5 b;

    public wi5(yi5 yi5Var, FrameLayout frameLayout) {
        this.b = yi5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        yi5 yi5Var = this.b;
        dj1 dj1Var = yi5Var.D0;
        if (dj1Var == null) {
            dj1Var = (dj1) yi5Var.K0(yi5Var.d0);
            yi5Var.D0 = dj1Var;
        }
        dj1Var.f.setOnClickListener(new t35(this, (byte) 9));
    }
}
