// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                mc9 mc9Var = b1Var.j1;
                gk5 gk5Var = (gk5) obj2;
                if (b1Var.u2 == gk5Var && gk5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (mc9Var.getViewTreeObserver().isAlive()) {
                    mc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                gk5 gk5Var2 = (gk5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (gk5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.Y7;
                    chatActivityEnterView.v1(gk5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((bk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                pl.f3((hwa) obj2, 100L);
                return false;
            case 3:
                fd5 fd5Var = (fd5) obj;
                fd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.e4 = null;
                fd5Var.P3.h((ne2) obj2);
                pl.X3(fd5Var.a4);
                fd5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                s69 s69Var = (s69) obj;
                b31 b31Var = s69Var.X;
                if (b31Var != null) {
                    int[] iArr = s69.e0;
                    b31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - s69Var.X.getTranslationY();
                    b31 b31Var2 = s69Var.X;
                    float topOffset = translationY + (b31Var2.top ? b31Var2.getTopOffset() : -b31Var2.getBottomOffset());
                    s69Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    s69Var.Y = (s69Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + s69Var.X.a.getLeft();
                    s69Var.Z = (s69Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + s69Var.X.a.getTop();
                }
                s69Var.d();
                return true;
        }
    }
}
