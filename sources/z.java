// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z(Object obj, Object obj2, byte b) {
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
                b1 b1Var = (b1) obj;
                gg9 gg9Var = b1Var.j1;
                xm5 xm5Var = (xm5) obj2;
                if (b1Var.u2 == xm5Var && xm5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (gg9Var.getViewTreeObserver().isAlive()) {
                    gg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                xm5 xm5Var2 = (xm5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (xm5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.U7;
                    chatActivityEnterView.v1(xm5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((xk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((j0b) obj2, 100L);
                return false;
            case 3:
                xf5 xf5Var = (xf5) obj;
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.e4 = null;
                xf5Var.P3.h((af2) obj2);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                na9 na9Var = (na9) obj;
                l31 l31Var = na9Var.X;
                if (l31Var != null) {
                    int[] iArr = na9.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - na9Var.X.getTranslationY();
                    l31 l31Var2 = na9Var.X;
                    float topOffset = translationY + (l31Var2.top ? l31Var2.getTopOffset() : -l31Var2.getBottomOffset());
                    na9Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    na9Var.Y = (na9Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + na9Var.X.a.getLeft();
                    na9Var.Z = (na9Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + na9Var.X.a.getTop();
                }
                na9Var.d();
                return true;
        }
    }
}
