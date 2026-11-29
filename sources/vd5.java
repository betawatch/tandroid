// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vd5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ xd5 b;

    public vd5(xd5 xd5Var, FrameLayout frameLayout) {
        this.b = xd5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        xd5 xd5Var = this.b;
        pi1 pi1Var = xd5Var.A0;
        if (pi1Var == null) {
            pi1Var = (pi1) xd5Var.C0(xd5Var.a0);
            xd5Var.A0 = pi1Var;
        }
        pi1Var.f.setOnClickListener(new fc5(this, (byte) 5));
    }
}
