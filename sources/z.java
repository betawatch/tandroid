// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                ra9 ra9Var = b1Var.n1;
                ni5 ni5Var = (ni5) obj2;
                if (b1Var.y2 == ni5Var && ni5Var.getParent() != null) {
                    b1Var.k1(false);
                } else if (ra9Var.getViewTreeObserver().isAlive()) {
                    ra9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ni5 ni5Var2 = (ni5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ni5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.X7;
                    chatActivityEnterView.w1(ni5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((oi3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                hl.e3((jua) obj2, 100L);
                return false;
            case 3:
                lb5 lb5Var = (lb5) obj;
                lb5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.i4 = null;
                lb5Var.T3.h((fd2) obj2);
                hl.W3(lb5Var.e4);
                lb5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                w49 w49Var = (w49) obj;
                d21 d21Var = w49Var.X;
                if (d21Var != null) {
                    int[] iArr = w49.e0;
                    d21Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - w49Var.X.getTranslationY();
                    d21 d21Var2 = w49Var.X;
                    float topOffset = translationY + (d21Var2.top ? d21Var2.getTopOffset() : -d21Var2.getBottomOffset());
                    w49Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    w49Var.Y = (w49Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + w49Var.X.a.getLeft();
                    w49Var.Z = (w49Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + w49Var.X.a.getTop();
                }
                w49Var.d();
                return true;
        }
    }
}
