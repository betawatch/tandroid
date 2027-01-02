// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s4f s4fVar = (s4f) obj;
                s4fVar.d = null;
                s4fVar.e = null;
                s4fVar.f = null;
                s4fVar.g = null;
                s4fVar.g(null);
                break;
            case 1:
                ((zg9) obj).invalidateSelf();
                break;
            case 2:
                ((gh9) obj).c();
                break;
            case 3:
                sj9 sj9Var = (sj9) obj;
                al9 al9Var = sj9Var.e;
                if (al9Var == null || !al9Var.G()) {
                    sj9Var.w.k0();
                    break;
                }
                break;
            case 4:
                View view = ((yj9) obj).b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                View view2 = ((zj9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                gb2 gb2Var = ((al9) obj).F;
                if (gb2Var != null) {
                    gb2Var.p();
                    break;
                }
                break;
            case 7:
                zk9 zk9Var = (zk9) obj;
                zk9Var.N = null;
                if (zk9Var.U == null) {
                    if (zk9Var.Q != null) {
                        zk9Var.O = true;
                        View view3 = zk9Var.W;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        zk9Var.h(zk9Var.Q, true);
                        u76 u76Var = zk9Var.M;
                        if (u76Var != null) {
                            u76Var.f(true);
                            break;
                        }
                    }
                } else {
                    zk9Var.O = true;
                    View view4 = zk9Var.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    zj9 zj9Var = zk9Var.U;
                    al9 al9Var2 = zk9Var.a;
                    nb2 nb2Var = al9Var2.E;
                    gb2 gb2Var2 = al9Var2.F;
                    zj9Var.getClass();
                    if (nb2Var != null && gb2Var2 != null) {
                        gb2Var2.K0(nb2Var, zj9Var.b);
                        break;
                    }
                }
                break;
            case 8:
                yl9 yl9Var = (yl9) obj;
                if (yl9Var.k0 && yl9Var.l0() != yl9Var.o0) {
                    yl9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 9:
                ((aj3) obj).invalidate();
                break;
            case 10:
                s9f s9fVar = ((s9f[]) obj)[0];
                if (s9fVar != null) {
                    s9fVar.b();
                    break;
                }
                break;
            case 11:
                sc1 sc1Var = (sc1) obj;
                if (sc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) sc1Var.getParent()).removeView(sc1Var);
                    break;
                }
                break;
            case 12:
                ((xp9) obj).a.C(false);
                break;
            case 13:
                zp9 zp9Var = (zp9) ((vm7) obj).b;
                if (!zp9Var.w && zp9Var.Y != null) {
                    xc4.b("[LivePlayer] stream asks to rejoin");
                    zp9Var.a0 = true;
                    zp9Var.n();
                    break;
                }
                break;
            case 14:
                fq9 fq9Var = (fq9) ((mq6) obj).b;
                if (!fq9Var.w && fq9Var.R != null) {
                    xc4.b("[LivePlayer] stream asks to rejoin");
                    fq9Var.K();
                    break;
                }
                break;
            case 15:
                ib6 ib6Var = ((eq9) obj).a.b0;
                if (ib6Var != null) {
                    ib6Var.run();
                    break;
                }
                break;
            case 16:
                ar9 ar9Var = ((xq9) obj).h;
                bh8 bh8Var = ar9Var.a;
                if (bh8Var != null) {
                    bh8Var.e();
                }
                zq9 zq9Var = ar9Var.f;
                if (zq9Var != null) {
                    zq9Var.a();
                    break;
                }
                break;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.k0();
                break;
            case 18:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 19:
                pf5 pf5Var = (pf5) obj;
                pf5Var.dismiss();
                i4h.u(pf5Var.getContext(), md6.M0(2131746149, null));
                break;
            case 20:
                ((uv9) obj).invalidateSelf();
                break;
            case 21:
                ((dw9) obj).f.setVisibility(8);
                break;
            case 22:
                ((mj3) obj).q();
                break;
            case 23:
                jx9 jx9Var = (jx9) obj;
                ArrayList arrayList = jx9Var.f;
                if (!arrayList.isEmpty()) {
                    jx9Var.getMessagesController().c4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 24:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((t38) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            case 25:
                yx9 yx9Var = (yx9) ((dk8) obj).b;
                yx9Var.U = true;
                yx9Var.R.invalidate();
                yx9Var.c.invalidate();
                break;
            case 26:
                ((by9) obj).k();
                break;
            case 27:
                nb2 nb2Var2 = ((oy9) obj).n;
                if (nb2Var2 != null) {
                    nb2Var2.invalidate();
                    break;
                }
                break;
            case 28:
                ty9 ty9Var = (ty9) obj;
                ty9Var.q = false;
                ty9Var.b.run();
                break;
            default:
                pm.U3(((wz9) obj).c, true, true);
                break;
        }
    }
}
