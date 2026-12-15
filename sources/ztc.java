// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ztc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;

    public /* synthetic */ ztc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                oucVar.u0.b();
                break;
            case 1:
                oucVar.u0.b();
                break;
            case 2:
                oucVar.u0.b();
                break;
            case 3:
                wtc wtcVar = oucVar.a0;
                wtcVar.d0 = false;
                wtcVar.invalidate();
                break;
            case 4:
                oucVar.u0.b();
                break;
            case 5:
                oucVar.q0 = oucVar.p0;
                oucVar.y();
                break;
            case 6:
                oucVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                oucVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                oucVar.e.getLocationOnScreen(iArr);
                oucVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                oucVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                oucVar.h.getLocationOnScreen(iArr);
                oucVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                oucVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                oucVar.f.getLocationOnScreen(iArr);
                oucVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                oucVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                oucVar.n.getLocationOnScreen(iArr);
                oucVar.n.setTranslationX((((oucVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                oucVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                oucVar.n.setAlpha(1.0f);
                oucVar.e.setAlpha(1.0f);
                oucVar.h.setAlpha(1.0f);
                oucVar.f.setAlpha(1.0f);
                oucVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                oucVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                oucVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                oucVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                oucVar.u0.b();
                break;
            case 9:
                int i3 = doa.b1;
                if (i3 < 2) {
                    doa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", doa.b1);
                    edit.apply();
                    oucVar.O0.setTranslationY(oucVar.O.getY() + bm.M(36.0f));
                    oucVar.O0.w();
                    break;
                }
                break;
            case 10:
                oucVar.u0.b();
                break;
            case 11:
                oucVar.u0.setAlpha(1.0f);
                oucVar.u0.invalidate();
                ValueAnimator a = oucVar.a(true);
                oucVar.I.setAlpha(0.0f);
                oucVar.J.setAlpha(0.0f);
                oucVar.O.setAlpha(0.0f);
                oucVar.Y.setAlpha(0.0f);
                oucVar.j0.setAlpha(0.0f);
                oucVar.h0.setAlpha(0.0f);
                oucVar.i0.setAlpha(0.0f);
                oucVar.L.setAlpha(0.0f);
                oucVar.M0.setAlpha(0.0f);
                oucVar.Z.c0 = true;
                bm.g3(new alc(oucVar, a, (byte) 26), 32L);
                break;
            case 12:
                oucVar.R0 = false;
                zwc zwcVar = oucVar.N0;
                boolean z = zwcVar != null && zwcVar.W;
                if (oucVar.z0 && oucVar.x0 && !oucVar.C0 && !z) {
                    oucVar.K0 = System.currentTimeMillis();
                    oucVar.r(false);
                    oucVar.q0 = oucVar.p0;
                    oucVar.y();
                    break;
                }
                break;
            case 13:
                if (oucVar.p0 == 3) {
                    oucVar.E.b(true, false);
                    ywc ywcVar = oucVar.w;
                    if (!ywcVar.S) {
                        ywcVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!oucVar.G0 && !oucVar.E0) {
                    oucVar.g();
                    break;
                }
                break;
        }
    }
}
