// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ag9 ag9Var = b1Var.j1;
                sm5 sm5Var = (sm5) obj2;
                if (b1Var.u2 == sm5Var && sm5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (ag9Var.getViewTreeObserver().isAlive()) {
                    ag9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                sm5 sm5Var2 = (sm5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (sm5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.U7;
                    chatActivityEnterView.v1(sm5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((wk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((d0b) obj2, 100L);
                return false;
            case 3:
                sf5 sf5Var = (sf5) obj;
                sf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.e4 = null;
                sf5Var.P3.h((af2) obj2);
                bm.Y3(sf5Var.a4);
                sf5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                ha9 ha9Var = (ha9) obj;
                l31 l31Var = ha9Var.X;
                if (l31Var != null) {
                    int[] iArr = ha9.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - ha9Var.X.getTranslationY();
                    l31 l31Var2 = ha9Var.X;
                    float topOffset = translationY + (l31Var2.top ? l31Var2.getTopOffset() : -l31Var2.getBottomOffset());
                    ha9Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    ha9Var.Y = (ha9Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + ha9Var.X.a.getLeft();
                    ha9Var.Z = (ha9Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + ha9Var.X.a.getTop();
                }
                ha9Var.d();
                return true;
        }
    }
}
