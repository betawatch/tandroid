// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                ub9 ub9Var = b1Var.j1;
                kj5 kj5Var = (kj5) obj2;
                if (b1Var.u2 == kj5Var && kj5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (ub9Var.getViewTreeObserver().isAlive()) {
                    ub9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                kj5 kj5Var2 = (kj5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (kj5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.X7;
                    chatActivityEnterView.w1(kj5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((hj3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                gl.e3((ova) obj2, 100L);
                return false;
            case 3:
                jc5 jc5Var = (jc5) obj;
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.e4 = null;
                jc5Var.P3.h((zd2) obj2);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                a69 a69Var = (a69) obj;
                o21 o21Var = a69Var.X;
                if (o21Var != null) {
                    int[] iArr = a69.e0;
                    o21Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - a69Var.X.getTranslationY();
                    o21 o21Var2 = a69Var.X;
                    float topOffset = translationY + (o21Var2.top ? o21Var2.getTopOffset() : -o21Var2.getBottomOffset());
                    a69Var.a.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float f3 = iArr[1];
                    a69Var.Y = (a69Var.X.a.getMeasuredWidth() / 2.0f) + (f - f2) + a69Var.X.a.getLeft();
                    a69Var.Z = (a69Var.X.a.getMeasuredHeight() / 2.0f) + (topOffset - f3) + a69Var.X.a.getTop();
                }
                a69Var.d();
                return true;
        }
    }
}
