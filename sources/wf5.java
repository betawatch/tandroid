// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ yf5 b;

    public wf5(yf5 yf5Var, FrameLayout frameLayout) {
        this.b = yf5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        yf5 yf5Var = this.b;
        qi1 qi1Var = yf5Var.A0;
        if (qi1Var == null) {
            qi1Var = (qi1) yf5Var.C0(yf5Var.a0);
            yf5Var.A0 = qi1Var;
        }
        qi1Var.f.setOnClickListener(new ne5(this, (byte) 4));
    }
}
