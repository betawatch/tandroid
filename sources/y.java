// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                rb9 rb9Var = a1Var.m1;
                wj5 wj5Var = (wj5) obj2;
                if (a1Var.x2 == wj5Var && wj5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (rb9Var.getViewTreeObserver().isAlive()) {
                    rb9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                wj5 wj5Var2 = (wj5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (wj5Var2.getParent() != null) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.D1(wj5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((pk3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                pm.i3((ys9) obj2, 100L);
                return false;
            case 3:
                rd5 rd5Var = (rd5) obj;
                rd5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.h4 = null;
                rd5Var.S3.h((fd2) obj2);
                pm.a4(rd5Var.d4);
                rd5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                i69 i69Var = (i69) obj;
                j31 j31Var = i69Var.a0;
                if (j31Var != null) {
                    int[] iArr = i69.h0;
                    j31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - i69Var.a0.getTranslationY();
                    j31 j31Var2 = i69Var.a0;
                    float topOffset = translationY + (j31Var2.top ? j31Var2.getTopOffset() : -j31Var2.getBottomOffset());
                    i69Var.a.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    i69Var.b0 = (i69Var.a0.a.getMeasuredWidth() / 2.0f) + (f2 - f3) + i69Var.a0.a.getLeft();
                    i69Var.c0 = (i69Var.a0.a.getMeasuredHeight() / 2.0f) + (topOffset - f4) + i69Var.a0.a.getTop();
                }
                i69Var.d();
                return true;
        }
    }
}
