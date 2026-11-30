// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zc5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ bd5 b;

    public zc5(bd5 bd5Var, FrameLayout frameLayout) {
        this.b = bd5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        bd5 bd5Var = this.b;
        rh1 rh1Var = bd5Var.A0;
        if (rh1Var == null) {
            rh1Var = (rh1) bd5Var.B0(bd5Var.a0);
            bd5Var.A0 = rh1Var;
        }
        rh1Var.f.setOnClickListener(new qb5(this, (byte) 4));
    }
}
