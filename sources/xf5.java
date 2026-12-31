// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ zf5 b;

    public xf5(zf5 zf5Var, FrameLayout frameLayout) {
        this.b = zf5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        zf5 zf5Var = this.b;
        ni1 ni1Var = zf5Var.D0;
        if (ni1Var == null) {
            ni1Var = (ni1) zf5Var.K0(zf5Var.d0);
            zf5Var.D0 = ni1Var;
        }
        ni1Var.f.setOnClickListener(new c15(this, (byte) 9));
    }
}
