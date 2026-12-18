// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                bn9 bn9Var = a1Var.m1;
                pr5 pr5Var = (pr5) obj2;
                if (a1Var.x2 == pr5Var && pr5Var.getParent() != null) {
                    a1Var.e1(false);
                } else if (bn9Var.getViewTreeObserver().isAlive()) {
                    bn9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                pr5 pr5Var2 = (pr5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (pr5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.j9;
                    chatActivityEnterView.y1(pr5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((kn3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                cm.g3((hw9) obj2, 100L);
                return false;
            case 3:
                rk5 rk5Var = (rk5) obj;
                rk5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.h4 = null;
                rk5Var.S3.h((cg2) obj2);
                cm.Y3(rk5Var.d4);
                rk5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                ih9 ih9Var = (ih9) obj;
                d41 d41Var = ih9Var.a0;
                if (d41Var != null) {
                    int[] iArr = ih9.h0;
                    d41Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - ih9Var.a0.getTranslationY();
                    d41 d41Var2 = ih9Var.a0;
                    float topOffset = translationY + (d41Var2.top ? d41Var2.getTopOffset() : -d41Var2.getBottomOffset());
                    ih9Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    ih9Var.b0 = (ih9Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + ih9Var.a0.a.getLeft();
                    ih9Var.c0 = (ih9Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + ih9Var.a0.a.getTop();
                }
                ih9Var.d();
                return true;
        }
    }
}
