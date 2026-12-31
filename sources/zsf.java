// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zsf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtf b;

    public /* synthetic */ zsf(mtf mtfVar, byte b) {
        this.a = b;
        this.b = mtfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                mtfVar.x0.b();
                break;
            case 1:
                mtfVar.x0.b();
                break;
            case 2:
                mtfVar.x0.b();
                break;
            case 3:
                wsf wsfVar = mtfVar.d0;
                wsfVar.g0 = false;
                wsfVar.invalidate();
                break;
            case 4:
                mtfVar.x0.b();
                break;
            case 5:
                mtfVar.t0 = mtfVar.s0;
                mtfVar.y();
                break;
            case 6:
                mtfVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                mtfVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                mtfVar.e.getLocationOnScreen(iArr);
                mtfVar.e.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                mtfVar.e.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                mtfVar.h.getLocationOnScreen(iArr);
                mtfVar.h.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                mtfVar.h.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                mtfVar.f.getLocationOnScreen(iArr);
                mtfVar.f.setTranslationX(pm.M(42.0f) + (i - iArr[0]));
                mtfVar.f.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                mtfVar.n.getLocationOnScreen(iArr);
                mtfVar.n.setTranslationX((((mtfVar.i0.getWidth() + i) - iArr[0]) - pm.M(49.0f)) - pm.M(60.0f));
                mtfVar.n.setTranslationY(pm.M(44.0f) + (i2 - iArr[1]));
                mtfVar.n.setAlpha(1.0f);
                mtfVar.e.setAlpha(1.0f);
                mtfVar.h.setAlpha(1.0f);
                mtfVar.f.setAlpha(1.0f);
                mtfVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mtfVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mtfVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mtfVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                mtfVar.x0.b();
                break;
            case 9:
                int i3 = oia.b1;
                if (i3 < 2) {
                    oia.b1 = i3 + 1;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", oia.b1);
                    edit.apply();
                    mtfVar.R0.setTranslationY(mtfVar.R.getY() + pm.M(36.0f));
                    mtfVar.R0.y();
                    break;
                }
                break;
            case 10:
                mtfVar.x0.b();
                break;
            case 11:
                mtfVar.x0.setAlpha(1.0f);
                mtfVar.x0.invalidate();
                ValueAnimator a = mtfVar.a(true);
                mtfVar.L.setAlpha(0.0f);
                mtfVar.M.setAlpha(0.0f);
                mtfVar.R.setAlpha(0.0f);
                mtfVar.b0.setAlpha(0.0f);
                mtfVar.m0.setAlpha(0.0f);
                mtfVar.k0.setAlpha(0.0f);
                mtfVar.l0.setAlpha(0.0f);
                mtfVar.O.setAlpha(0.0f);
                mtfVar.P0.setAlpha(0.0f);
                mtfVar.c0.f0 = true;
                pm.i3(new psf(mtfVar, a, b2), 32L);
                break;
            case 12:
                mtfVar.U0 = false;
                xvf xvfVar = mtfVar.Q0;
                boolean z = xvfVar != null && xvfVar.c0;
                if (mtfVar.C0 && mtfVar.A0 && !mtfVar.F0 && !z) {
                    mtfVar.N0 = System.currentTimeMillis();
                    mtfVar.r(false);
                    mtfVar.t0 = mtfVar.s0;
                    mtfVar.y();
                    break;
                }
                break;
            case 13:
                if (mtfVar.s0 == 3) {
                    mtfVar.H.b(true, false);
                    wvf wvfVar = mtfVar.w;
                    if (!wvfVar.V) {
                        wvfVar.V = true;
                        break;
                    }
                }
                break;
            default:
                if (!mtfVar.J0 && !mtfVar.H0) {
                    mtfVar.g();
                    break;
                }
                break;
        }
    }
}
