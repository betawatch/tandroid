// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wz1(w80 w80Var, int i, int i2, z12 z12Var, boolean z, tw0 tw0Var) {
        this.e = w80Var;
        this.c = i;
        this.d = i2;
        this.f = z12Var;
        this.b = z;
        this.g = tw0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.g;
        int i = this.d;
        int i2 = this.c;
        boolean z = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                z12 z12Var = (z12) obj2;
                tw0 tw0Var = (tw0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = im2.f(floatValue, i2, i);
                f12 f12Var = (f12) ((w80) obj3).e;
                t02 t02Var = f12Var.K1;
                a aVar = f12Var.j2;
                sja sjaVar = f12Var.k2;
                if (t02Var != z12Var && f12Var.L1 != z12Var) {
                    z12Var.setCustomActionBarBackground(i);
                    z12Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    break;
                } else {
                    f12Var.p3 = f;
                    f12Var.o3 = true;
                    if (aVar != null) {
                        aVar.updateColors();
                        aVar.invalidate();
                    }
                    f12Var.M4.a(f);
                    f12Var.o1();
                    a02 a02Var = f12Var.h1;
                    if (a02Var != null) {
                        a02Var.invalidate();
                    }
                    z12Var.setCustomActionBarBackground(f);
                    z12Var.setCustomActionBarColorsOverride(f12Var.e1);
                    f12Var.K1.invalidate();
                    f12Var.B2.invalidate();
                    tw0Var.h(aVar, floatValue);
                    if (sjaVar != null) {
                        int c = tw0Var.c(eve.A6);
                        sjaVar.setTitleColor(c);
                        sjaVar.d0(c, false);
                        sjaVar.c0(tw0Var.c(eve.o8), false);
                        sjaVar.i0();
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ox6 ox6Var = ((c79) obj3).e;
                a89 a89Var = (a89) ox6Var.f;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= a89Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - a89Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                a89Var.invalidate();
                e79 e79Var = (e79) ox6Var.i;
                if (e79Var != null) {
                    e79Var.b();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wz1(c79 c79Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = c79Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}
