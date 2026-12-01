// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0205  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((x89) obj).I.a.setVisibility(4);
                break;
            case 1:
                ((ja9) obj).c.g3.O(true);
                break;
            case 2:
                ((ia9) obj).a();
                break;
            case 3:
                ma9 ma9Var = (ma9) ((oy0) obj).q;
                ma9Var.R = System.currentTimeMillis();
                ma9Var.S = 0L;
                ma9Var.s0 = true;
                ((vfb) ma9Var.a).a.K0.a(0L, true);
                ma9Var.invalidate();
                break;
            case 4:
                ((wx1) obj).a();
                break;
            case 5:
                oa9 oa9Var = (oa9) obj;
                rkc rkcVar = oa9Var.n;
                if (rkcVar != null) {
                    boolean c0 = rkcVar.c0();
                    float S = oa9Var.n.S() / oa9Var.n.U();
                    float f = oa9Var.s;
                    if (S < f) {
                        oa9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > oa9Var.w || (oa9Var.d0 && !c0 && oa9Var.x && oa9Var.n.S() >= oa9Var.n.U() - 50)) {
                        oa9Var.setPlaying(false);
                        if (z) {
                            gl.e3(oa9Var.y, 16L);
                        }
                        if (oa9Var.d0) {
                            oa9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (oa9Var.d0) {
                    }
                }
                oa9Var.invalidate();
                break;
            case 6:
                ub9 ub9Var = (ub9) obj;
                ub9Var.U1 = null;
                ub9Var.T1 = null;
                rf0 rf0Var = ub9Var.C1;
                if (rf0Var != null) {
                    Drawable current = rf0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                rf0 rf0Var2 = ub9Var.C1;
                if (rf0Var2 != null && rf0Var2.isStateful()) {
                    ub9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 7:
                ((hf9) ((f87) obj).b).E.a.g();
                break;
            case 8:
                ((zh9) obj).d.a(Boolean.TRUE);
                break;
            case 9:
                gl.F3(((qj9) obj).V1.d);
                break;
            case 10:
                ((xj9) obj).invalidate();
                break;
            case 11:
                v2c v2cVar = (v2c) obj;
                v2cVar.c = null;
                v2cVar.d = null;
                v2cVar.e = null;
                v2cVar.f = null;
                v2cVar.c(null);
                break;
            case 12:
                ((ol9) obj).invalidateSelf();
                break;
            case 13:
                ((vl9) obj).c();
                break;
            case 14:
                to9 to9Var = (to9) obj;
                bq9 bq9Var = to9Var.e;
                if (bq9Var == null || !bq9Var.G()) {
                    to9Var.w.k0();
                    break;
                }
                break;
            case 15:
                View view = ((zo9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 16:
                View view2 = ((ap9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                sc2 sc2Var = ((bq9) obj).F;
                if (sc2Var != null) {
                    sc2Var.h();
                    break;
                }
                break;
            case 18:
                aq9 aq9Var = (aq9) obj;
                aq9Var.K = null;
                if (aq9Var.R == null) {
                    if (aq9Var.N != null) {
                        aq9Var.L = true;
                        View view3 = aq9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        aq9Var.g(aq9Var.N, true);
                        q96 q96Var = aq9Var.J;
                        if (q96Var != null) {
                            q96Var.e(true);
                            break;
                        }
                    }
                } else {
                    aq9Var.L = true;
                    View view4 = aq9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    ap9 ap9Var = aq9Var.R;
                    bq9 bq9Var2 = aq9Var.a;
                    yc2 yc2Var = bq9Var2.E;
                    sc2 sc2Var2 = bq9Var2.F;
                    ap9Var.getClass();
                    if (yc2Var != null && sc2Var2 != null) {
                        sc2Var2.m0(yc2Var, ap9Var.b);
                        break;
                    }
                }
                break;
            case 19:
                hr9 hr9Var = (hr9) obj;
                if (hr9Var.h0 && hr9Var.l0() != hr9Var.l0) {
                    hr9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 20:
                ((qj3) obj).invalidate();
                break;
            case 21:
                kc1 kc1Var = (kc1) obj;
                if (kc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kc1Var.getParent()).removeView(kc1Var);
                    break;
                }
                break;
            case 22:
                r rVar = (r) ((th4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                zd4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 23:
                ((uu9) obj).a.C(false);
                break;
            case 24:
                xu9 xu9Var = ((wu9) obj).a;
                if (!xu9Var.w && xu9Var.V != null) {
                    zd4.b("[LivePlayer] stream asks to rejoin");
                    xu9Var.X = true;
                    xu9Var.n();
                    break;
                }
                break;
            case 25:
                ev9 ev9Var = ((cv9) obj).a;
                if (!ev9Var.w && ev9Var.O != null) {
                    zd4.b("[LivePlayer] stream asks to rejoin");
                    ev9Var.K();
                    break;
                }
                break;
            case 26:
                ed6 ed6Var = ((dv9) obj).a.Y;
                if (ed6Var != null) {
                    ed6Var.run();
                    break;
                }
                break;
            case 27:
                dw9 dw9Var = ((aw9) obj).h;
                cj8 cj8Var = dw9Var.a;
                if (cj8Var != null) {
                    cj8Var.e();
                }
                cw9 cw9Var = dw9Var.f;
                if (cw9Var != null) {
                    cw9Var.a();
                    break;
                }
                break;
            case 28:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            default:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
        }
    }
}
