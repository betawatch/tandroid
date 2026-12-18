// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gd0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                zw1 zw1Var = (zw1) obj;
                zw1Var.Ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.p1.invalidate();
                break;
            case 2:
                yo2 yo2Var = (yo2) obj;
                yo2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yo2Var.p.invalidate();
                break;
            case 3:
                bp3 bp3Var = (bp3) obj;
                bp3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = bp3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 4:
                jv3 jv3Var = (jv3) obj;
                jv3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jv3Var.L = true;
                jv3Var.invalidate();
                break;
            case 5:
                mca mcaVar = ((b56) obj).e.m1;
                int i = mcaVar.G1;
                if (i != -1 && (view = mcaVar.H1) != null) {
                    mcaVar.s1(i, view);
                    mcaVar.invalidate();
                    break;
                }
                break;
            case 6:
                ((a66) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                hp7 hp7Var = (hp7) obj;
                hp7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hp7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    hp7Var.c[i2].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    hp7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    hp7Var.c[i2].setAlpha(cm.U1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, hp7Var.e));
                    hp7Var.d[i2].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    hp7Var.d[i2].setVisibility(0);
                    TextView textView = hp7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(cm.U1(f2, f, hp7Var.e));
                    i2++;
                }
                break;
            case 9:
                d09 d09Var = (d09) obj;
                d09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.e();
                break;
            case 10:
                ((zz8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                bka bkaVar = (bka) obj;
                bkaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bkaVar.invalidate();
                break;
            case 12:
                p0b p0bVar = (p0b) obj;
                p0bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0bVar.invalidate();
                break;
            case 13:
                t7b t7bVar = (t7b) obj;
                t7bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t7bVar.L = true;
                t7bVar.invalidate();
                break;
            case 14:
                ((f9c) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                p3d p3dVar = (p3d) obj;
                View[] viewArr = p3dVar.e;
                if (p3dVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    p3dVar.c = abs;
                    f3d f3dVar = p3dVar.Q;
                    if (f3dVar != null) {
                        f3dVar.g(abs, p3dVar.d, p3dVar.b);
                    }
                }
                p3dVar.x(false);
                break;
            default:
                q4d q4dVar = (q4d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4dVar.N = floatValue;
                p4d p4dVar = q4dVar.m0;
                if (p4dVar != null) {
                    ((s4d) p4dVar).b.h0.d(q4dVar.T, floatValue);
                }
                q4dVar.invalidate();
                break;
        }
    }
}
