// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg1(Object obj, View view, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = view;
        this.c = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        View view = this.b;
        Object obj2 = this.d;
        byte b2 = 1;
        switch (b) {
            case 0:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                dh1 dh1Var = ((ah1) obj2).n;
                int measuredHeight = dh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((ef9) obj).a;
                if (!(view2 instanceof qd2)) {
                    if (view2 instanceof km1) {
                        aVar = ((e) dh1Var).actionBar;
                        if (aVar != null && dh1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) dh1Var).actionBar;
                            ((km1) view).j0((y + aVar2.getMeasuredHeight()) - dh1Var.Y.getBackgroundTranslationY(), dh1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (dh1Var.Y.getHeightWithKeyboard() - ul.M(48.0f)) - dh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) dh1Var).actionBar;
                    ((qd2) view).B3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - dh1Var.Y.getBackgroundTranslationY(), dh1Var.Y.getMeasuredWidth(), dh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final b32 b32Var = (b32) obj2;
                b32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                p22 p22Var = (p22) view;
                if (b32Var.I1 == p22Var) {
                    yr0 yr0Var = (yr0) obj;
                    v52 v52Var = b32Var.i2;
                    AnimatorSet animatorSet = b32Var.p2;
                    if (animatorSet != null) {
                        b32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = p22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = v52Var.f;
                    } else if (to9.f(13.0f, b32Var.q0(), currentItemTop) <= p22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = v52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    jxa jxaVar = new jxa(new ao4(0.0f));
                    jxaVar.b(new yu3() { // from class: n12
                        @Override // yu3
                        public final void a(jxa jxaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            b32 b32Var2 = b32.this;
                            h22 h22Var = b32Var2.j1;
                            p22 p22Var2 = b32Var2.H1;
                            h22Var.getClass();
                            h22Var.b(p22Var2, f5);
                            b32Var2.i2.b(ul.T1(f, f2, f5));
                            b32Var2.q1(b32Var2.H1, 0);
                            b32Var2.q1(b32Var2.I1, 0);
                        }
                    });
                    jxaVar.a(new b31(b32Var, yr0Var, b2));
                    kxa kxaVar = new kxa(500.0f);
                    jxaVar.m = kxaVar;
                    kxaVar.a(1.0f);
                    jxaVar.m.b(1000.0f);
                    jxaVar.h();
                    b32Var.z2 = jxaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
