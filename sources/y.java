// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                pn9 pn9Var = a1Var.m1;
                ls5 ls5Var = (ls5) obj2;
                if (a1Var.x2 == ls5Var && ls5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (pn9Var.getViewTreeObserver().isAlive()) {
                    pn9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ls5 ls5Var2 = (ls5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ls5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(ls5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((ho3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                an.i3((f6a) obj2, 100L);
                return false;
            case 3:
                nl5 nl5Var = (nl5) obj;
                nl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                nl5Var.h4 = null;
                nl5Var.S3.h((wg2) obj2);
                an.a4(nl5Var.d4);
                nl5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                xh9 xh9Var = (xh9) obj;
                w41 w41Var = xh9Var.a0;
                if (w41Var != null) {
                    int[] iArr = xh9.h0;
                    w41Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - xh9Var.a0.getTranslationY();
                    w41 w41Var2 = xh9Var.a0;
                    float topOffset = translationY + (w41Var2.top ? w41Var2.getTopOffset() : -w41Var2.getBottomOffset());
                    xh9Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    xh9Var.b0 = (xh9Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + xh9Var.a0.a.getLeft();
                    xh9Var.c0 = (xh9Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + xh9Var.a0.a.getTop();
                }
                xh9Var.d();
                return true;
        }
    }
}
