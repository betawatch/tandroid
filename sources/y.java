// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                uo9 uo9Var = a1Var.m1;
                ws5 ws5Var = (ws5) obj2;
                if (a1Var.x2 == ws5Var && ws5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (uo9Var.getViewTreeObserver().isAlive()) {
                    uo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ws5 ws5Var2 = (ws5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ws5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(ws5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((po3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                cn.h3((yx9) obj2, 100L);
                return false;
            case 3:
                yl5 yl5Var = (yl5) obj;
                yl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.h4 = null;
                yl5Var.S3.h((gh2) obj2);
                cn.Z3(yl5Var.d4);
                yl5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                cj9 cj9Var = (cj9) obj;
                d51 d51Var = cj9Var.a0;
                if (d51Var != null) {
                    int[] iArr = cj9.h0;
                    d51Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - cj9Var.a0.getTranslationY();
                    d51 d51Var2 = cj9Var.a0;
                    float topOffset = translationY + (d51Var2.top ? d51Var2.getTopOffset() : -d51Var2.getBottomOffset());
                    cj9Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    cj9Var.b0 = (cj9Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + cj9Var.a0.a.getLeft();
                    cj9Var.c0 = (cj9Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + cj9Var.a0.a.getTop();
                }
                cj9Var.d();
                return true;
        }
    }
}
