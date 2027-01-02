// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wra wraVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yx9 yx9Var = (yx9) obj;
                yx9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yx9Var.W) {
                    yx9Var.R.invalidate();
                    break;
                }
                break;
            case 1:
                ((d1a) ((hm6) obj).f).Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                wz9 wz9Var = (wz9) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz9Var.r = floatValue;
                View view = wz9Var.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    break;
                } else {
                    qj3 qj3Var = wz9Var.d;
                    if (qj3Var != null) {
                        qj3Var.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                z0a z0aVar = (z0a) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z0aVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = z0aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                rve rveVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q33.g.getInterpolation(z0aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = pm.s(z0aVar.P, i, itemsCount, 4.0f);
                    rveVar.getChildAt(i).setTranslationY((1.0f - s) * pm.M(-12.0f));
                    rveVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 4:
                ((m2a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                b3a b3aVar = (b3a) obj;
                b3aVar.r = ((Float) b3aVar.x.getAnimatedValue()).floatValue();
                b3aVar.invalidate();
                break;
            case 6:
                p3a p3aVar = (p3a) obj;
                p3aVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.e.setTranslationY(((-p3aVar.d) + p3aVar.getMeasuredHeight()) - p3aVar.w);
                break;
            case 7:
                f7a f7aVar = (f7a) obj;
                f7aVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f7aVar.invalidate();
                break;
            case 8:
                ((xaa) obj).t0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                sca scaVar = (sca) obj;
                lda ldaVar = scaVar.b;
                ldaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ldaVar.l1.invalidate();
                scaVar.invalidate();
                break;
            case 10:
                ((ou3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                yga ygaVar = (yga) obj;
                ygaVar.a1(ygaVar.getTabProgress());
                break;
            case 12:
                ((ega) obj).h.invalidate();
                break;
            case 13:
                bha bhaVar = (bha) obj;
                bhaVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bhaVar.invalidate();
                break;
            case 14:
                dka dkaVar = (dka) obj;
                dkaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkaVar.invalidate();
                break;
            case 15:
                lla llaVar = (lla) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                llaVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (eve.I.o()) {
                    pm.h(colorMatrix, (1.0f - llaVar.w) * (-0.3f));
                }
                llaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 16:
                bta btaVar = (bta) obj;
                btaVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                btaVar.P1();
                break;
            case 17:
                ((dsa) obj).h.invalidate();
                break;
            case 18:
                xra xraVar = (xra) obj;
                xraVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xraVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (wraVar = xraVar.L) != null && (z = wraVar.l) && z) {
                    wraVar.l = false;
                    wraVar.b();
                }
                xraVar.invalidate();
                break;
            case 19:
                ((ita) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 20:
                pta ptaVar = (pta) obj;
                ptaVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ptaVar.invalidate();
                break;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg2 eg2Var = ((cxa) obj).c;
                eg2Var.setScaleX(floatValue5);
                eg2Var.setScaleY(floatValue5);
                break;
            case 22:
                cya cyaVar = (cya) obj;
                cyaVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cyaVar.invalidate();
                break;
            case 23:
                gza gzaVar = (gza) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gzaVar.e.setAlpha(1.0f - floatValue6);
                gh0 gh0Var = gzaVar.b;
                gh0Var.D0.f = floatValue6;
                gzaVar.c.invalidate();
                gh0Var.invalidate();
                break;
            case 24:
                ((l0b) obj).M1(valueAnimator);
                break;
            case 25:
                r0b r0bVar = (r0b) obj;
                r0bVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r0bVar.a();
                break;
            case 26:
                e1b e1bVar = (e1b) obj;
                e1bVar.getClass();
                e1bVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 27:
                n2b n2bVar = (n2b) obj;
                n2bVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n2bVar.invalidate();
                break;
            case 28:
                ef9 ef9Var = (ef9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) ef9Var.d;
                r3b r3bVar = (r3b) arrayList.get(ef9Var.c);
                r3bVar.n = floatValue7;
                r3bVar.invalidate();
                int i2 = ef9Var.b;
                if (i2 != -1) {
                    r3b r3bVar2 = (r3b) arrayList.get(i2);
                    r3bVar2.n = 1.0f - floatValue7;
                    r3bVar2.invalidate();
                    break;
                }
                break;
            default:
                o4b o4bVar = (o4b) obj;
                o4bVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4bVar.invalidate();
                o4bVar.requestLayout();
                o4bVar.O.requestLayout();
                break;
        }
    }
}
