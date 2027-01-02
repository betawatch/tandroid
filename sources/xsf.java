// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xsf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;

    public /* synthetic */ xsf(ktf ktfVar, byte b) {
        this.a = b;
        this.b = ktfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        ktf ktfVar = this.b;
        switch (b) {
            case 0:
                ktfVar.x0.b();
                break;
            case 1:
                ktfVar.x0.b();
                break;
            case 2:
                ktfVar.x0.b();
                break;
            case 3:
                usf usfVar = ktfVar.d0;
                usfVar.g0 = false;
                usfVar.invalidate();
                break;
            case 4:
                ktfVar.x0.b();
                break;
            case 5:
                ktfVar.t0 = ktfVar.s0;
                ktfVar.y();
                break;
            case 6:
                ktfVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                ktfVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                ktfVar.e.getLocationOnScreen(iArr);
                ktfVar.e.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                ktfVar.e.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                ktfVar.h.getLocationOnScreen(iArr);
                ktfVar.h.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                ktfVar.h.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                ktfVar.f.getLocationOnScreen(iArr);
                ktfVar.f.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                ktfVar.f.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                ktfVar.n.getLocationOnScreen(iArr);
                ktfVar.n.setTranslationX((((ktfVar.i0.getWidth() + i) - iArr[0]) - pm.M(49.0f)) - pm.M(60.0f));
                ktfVar.n.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                ktfVar.n.setAlpha(1.0f);
                ktfVar.e.setAlpha(1.0f);
                ktfVar.h.setAlpha(1.0f);
                ktfVar.f.setAlpha(1.0f);
                ktfVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ktfVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ktfVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ktfVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                ktfVar.x0.b();
                break;
            case 9:
                int i3 = yda.b1;
                if (i3 < 2) {
                    yda.b1 = i3 + 1;
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", yda.b1);
                    edit.apply();
                    ktfVar.R0.setTranslationY(ktfVar.R.getY() + pm.M(36.0f));
                    ktfVar.R0.y();
                    break;
                }
                break;
            case 10:
                ktfVar.x0.b();
                break;
            case 11:
                ktfVar.x0.setAlpha(1.0f);
                ktfVar.x0.invalidate();
                ValueAnimator a = ktfVar.a(true);
                ktfVar.L.setAlpha(0.0f);
                ktfVar.M.setAlpha(0.0f);
                ktfVar.R.setAlpha(0.0f);
                ktfVar.b0.setAlpha(0.0f);
                ktfVar.m0.setAlpha(0.0f);
                ktfVar.k0.setAlpha(0.0f);
                ktfVar.l0.setAlpha(0.0f);
                ktfVar.O.setAlpha(0.0f);
                ktfVar.P0.setAlpha(0.0f);
                ktfVar.c0.f0 = true;
                pm.i3(new nsf(ktfVar, a, b2), 32L);
                break;
            case 12:
                ktfVar.U0 = false;
                vvf vvfVar = ktfVar.Q0;
                boolean z = vvfVar != null && vvfVar.c0;
                if (ktfVar.C0 && ktfVar.A0 && !ktfVar.F0 && !z) {
                    ktfVar.N0 = System.currentTimeMillis();
                    ktfVar.r(false);
                    ktfVar.t0 = ktfVar.s0;
                    ktfVar.y();
                    break;
                }
                break;
            case 13:
                if (ktfVar.s0 == 3) {
                    ktfVar.H.b(true, false);
                    uvf uvfVar = ktfVar.w;
                    if (!uvfVar.V) {
                        uvfVar.V = true;
                        break;
                    }
                }
                break;
            default:
                if (!ktfVar.J0 && !ktfVar.H0) {
                    ktfVar.g();
                    break;
                }
                break;
        }
    }
}
