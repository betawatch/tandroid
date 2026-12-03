// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        ri1 ri1Var = zf5Var.A0;
        if (ri1Var == null) {
            ri1Var = (ri1) zf5Var.C0(zf5Var.a0);
            zf5Var.A0 = ri1Var;
        }
        ri1Var.f.setOnClickListener(new oe5(this, (byte) 4));
    }
}
