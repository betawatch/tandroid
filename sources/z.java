// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                lc9 lc9Var = b1Var.j1;
                ek5 ek5Var = (ek5) obj2;
                if (b1Var.u2 == ek5Var && ek5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (lc9Var.getViewTreeObserver().isAlive()) {
                    lc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ek5 ek5Var2 = (ek5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ek5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.Y7;
                    chatActivityEnterView.w1(ek5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((ak3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                ol.e3((gwa) obj2, 100L);
                return false;
            case 3:
                dd5 dd5Var = (dd5) obj;
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.e4 = null;
                dd5Var.P3.h((me2) obj2);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                r69 r69Var = (r69) obj;
                a31 a31Var = r69Var.X;
                if (a31Var != null) {
                    int[] iArr = r69.e0;
                    a31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - r69Var.X.getTranslationY();
                    a31 a31Var2 = r69Var.X;
                    float topOffset = translationY + (a31Var2.top ? a31Var2.getTopOffset() : -a31Var2.getBottomOffset());
                    r69Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    r69Var.Y = (r69Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + r69Var.X.a.getLeft();
                    r69Var.Z = (r69Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + r69Var.X.a.getTop();
                }
                r69Var.d();
                return true;
        }
    }
}
