// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                eg9 eg9Var = b1Var.j1;
                vm5 vm5Var = (vm5) obj2;
                if (b1Var.u2 == vm5Var && vm5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (eg9Var.getViewTreeObserver().isAlive()) {
                    eg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                vm5 vm5Var2 = (vm5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (vm5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.U7;
                    chatActivityEnterView.v1(vm5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((xk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((h0b) obj2, 100L);
                return false;
            case 3:
                vf5 vf5Var = (vf5) obj;
                vf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                vf5Var.e4 = null;
                vf5Var.P3.h((af2) obj2);
                bm.Y3(vf5Var.a4);
                vf5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                la9 la9Var = (la9) obj;
                l31 l31Var = la9Var.X;
                if (l31Var != null) {
                    int[] iArr = la9.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - la9Var.X.getTranslationY();
                    l31 l31Var2 = la9Var.X;
                    float topOffset = translationY + (l31Var2.top ? l31Var2.getTopOffset() : -l31Var2.getBottomOffset());
                    la9Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    la9Var.Y = (la9Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + la9Var.X.a.getLeft();
                    la9Var.Z = (la9Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + la9Var.X.a.getTop();
                }
                la9Var.d();
                return true;
        }
    }
}
