// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                a89 a89Var = a1Var.m1;
                yh5 yh5Var = (yh5) obj2;
                if (a1Var.x2 == yh5Var && yh5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (a89Var.getViewTreeObserver().isAlive()) {
                    a89Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                yh5 yh5Var2 = (yh5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (yh5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.D1(yh5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((jj3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                pm.i3((po9) obj2, 100L);
                return false;
            case 3:
                vb5 vb5Var = (vb5) obj;
                vb5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                vb5Var.h4 = null;
                vb5Var.S3.h((kc2) obj2);
                pm.a4(vb5Var.d4);
                vb5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                v29 v29Var = (v29) obj;
                e31 e31Var = v29Var.a0;
                if (e31Var != null) {
                    int[] iArr = v29.h0;
                    e31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - v29Var.a0.getTranslationY();
                    e31 e31Var2 = v29Var.a0;
                    float topOffset = translationY + (e31Var2.top ? e31Var2.getTopOffset() : -e31Var2.getBottomOffset());
                    v29Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    v29Var.b0 = (v29Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + v29Var.a0.a.getLeft();
                    v29Var.c0 = (v29Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + v29Var.a0.a.getTop();
                }
                v29Var.d();
                return true;
        }
    }
}
