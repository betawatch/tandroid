// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                ch9 ch9Var = a1Var.m1;
                an5 an5Var = (an5) obj2;
                if (a1Var.x2 == an5Var && an5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (ch9Var.getViewTreeObserver().isAlive()) {
                    ch9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                an5 an5Var2 = (an5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (an5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(an5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((fm3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                nm.i3((xy9) obj2, 100L);
                return false;
            case 3:
                og5 og5Var = (og5) obj;
                og5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.h4 = null;
                og5Var.S3.h((pe2) obj2);
                nm.a4(og5Var.d4);
                og5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                pb9 pb9Var = (pb9) obj;
                v31 v31Var = pb9Var.a0;
                if (v31Var != null) {
                    int[] iArr = pb9.h0;
                    v31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - pb9Var.a0.getTranslationY();
                    v31 v31Var2 = pb9Var.a0;
                    float topOffset = translationY + (v31Var2.top ? v31Var2.getTopOffset() : -v31Var2.getBottomOffset());
                    pb9Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    pb9Var.b0 = (pb9Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + pb9Var.a0.a.getLeft();
                    pb9Var.c0 = (pb9Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + pb9Var.a0.a.getTop();
                }
                pb9Var.d();
                return true;
        }
    }
}
