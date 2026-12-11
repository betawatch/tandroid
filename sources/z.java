// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ye9 ye9Var = b1Var.j1;
                xl5 xl5Var = (xl5) obj2;
                if (b1Var.u2 == xl5Var && xl5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (ye9Var.getViewTreeObserver().isAlive()) {
                    ye9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                xl5 xl5Var2 = (xl5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (xl5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.W7;
                    chatActivityEnterView.v1(xl5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((jk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                am.g3((tya) obj2, 100L);
                return false;
            case 3:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.e4 = null;
                xe5Var.P3.h((ue2) obj2);
                am.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                g99 g99Var = (g99) obj;
                l31 l31Var = g99Var.X;
                if (l31Var != null) {
                    int[] iArr = g99.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - g99Var.X.getTranslationY();
                    l31 l31Var2 = g99Var.X;
                    float topOffset = translationY + (l31Var2.top ? l31Var2.getTopOffset() : -l31Var2.getBottomOffset());
                    g99Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    g99Var.Y = (g99Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + g99Var.X.a.getLeft();
                    g99Var.Z = (g99Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + g99Var.X.a.getTop();
                }
                g99Var.d();
                return true;
        }
    }
}
