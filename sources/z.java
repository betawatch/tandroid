// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                fk5 fk5Var = (fk5) obj2;
                if (b1Var.u2 == fk5Var && fk5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (mc9Var.getViewTreeObserver().isAlive()) {
                    mc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                fk5 fk5Var2 = (fk5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (fk5Var2.getParent() != null) {
                    int i = ChatActivityEnterView.Y7;
                    chatActivityEnterView.w1(fk5Var2);
                } else if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                    chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 2:
                ((ak3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                ol.e3((hwa) obj2, 100L);
                return false;
            case 3:
                ed5 ed5Var = (ed5) obj;
                ed5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.e4 = null;
                ed5Var.P3.h((me2) obj2);
                ol.W3(ed5Var.a4);
                ed5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                s69 s69Var = (s69) obj;
                a31 a31Var = s69Var.X;
                if (a31Var != null) {
                    int[] iArr = s69.e0;
                    a31Var.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float translationY = iArr[1] - s69Var.X.getTranslationY();
                    a31 a31Var2 = s69Var.X;
                    float topOffset = translationY + (a31Var2.top ? a31Var2.getTopOffset() : -a31Var2.getBottomOffset());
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
