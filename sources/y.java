// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj;
                oo9 oo9Var = a1Var.m1;
                ns5 ns5Var = (ns5) obj2;
                if (a1Var.x2 == ns5Var && ns5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (oo9Var.getViewTreeObserver().isAlive()) {
                    oo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ns5 ns5Var2 = (ns5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ns5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(ns5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((io3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                an.i3((l6a) obj2, 100L);
                return false;
            case 3:
                pl5 pl5Var = (pl5) obj;
                pl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.h4 = null;
                pl5Var.S3.h((xg2) obj2);
                an.a4(pl5Var.d4);
                pl5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                xi9 xi9Var = (xi9) obj;
                x41 x41Var = xi9Var.a0;
                if (x41Var != null) {
                    int[] iArr = xi9.h0;
                    x41Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - xi9Var.a0.getTranslationY();
                    x41 x41Var2 = xi9Var.a0;
                    float topOffset = translationY + (x41Var2.top ? x41Var2.getTopOffset() : -x41Var2.getBottomOffset());
                    xi9Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    xi9Var.b0 = (xi9Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + xi9Var.a0.a.getLeft();
                    xi9Var.c0 = (xi9Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + xi9Var.a0.a.getTop();
                }
                xi9Var.d();
                return true;
        }
    }
}
