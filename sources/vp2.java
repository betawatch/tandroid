// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp2 b;

    public /* synthetic */ vp2(zp2 zp2Var, byte b) {
        this.a = b;
        this.b = zp2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c4 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xp2 xp2Var;
        long j;
        xp2 xp2Var2;
        boolean z;
        long k;
        float f;
        xp2 xp2Var3;
        byte b = this.a;
        byte b2 = 10;
        pp2 pp2Var = null;
        zp2 zp2Var = this.b;
        switch (b) {
            case 0:
                if (!zp2Var.i0 && !zp2Var.r0) {
                    yp2 yp2Var = zp2Var.n0;
                    if (yp2Var != null && (xp2Var = yp2Var.d) != null) {
                        xp2Var.setVolume(0.0f);
                    }
                    yp2 yp2Var2 = zp2Var.k0;
                    zp2Var.n0 = yp2Var2;
                    if (yp2Var2 != null && yp2Var2.n != null) {
                        Runnable runnable = zp2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        yp2 yp2Var3 = zp2Var.n0;
                        xp2 xp2Var4 = yp2Var3.d;
                        if (xp2Var4 != null) {
                            xp2Var4.setVolume(yp2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(zp2Var.getContext());
                        ImageView imageView = new ImageView(zp2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, eff.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(zp2Var.getContext());
                        pl4.u(13.0f, 2131744155, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, eff.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        d76 I = d76.I(zp2Var.a, zp2Var.b, zp2Var);
                        if (zp2Var.n0.n.K) {
                            r5b r5bVar = new r5b(zp2Var.getContext(), 0);
                            r5bVar.b = 0.0f;
                            r5bVar.c = 1.5f;
                            r5bVar.c(zp2Var.n0.n.P);
                            r5bVar.h = new fj2(zp2Var, (byte) 25);
                            r5bVar.V = cn.M(220.0f);
                            I.q(r5bVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, uo6.M0(2131744264, null), new vp2(zp2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, uo6.M0(2131751521, null), new vp2(zp2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, eff.o(v28.w3, -2));
                        I.p = new wd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = cn.M(12.0f);
                        int M2 = cn.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new vp2(zp2Var, (byte) 6);
                        I.c0();
                        try {
                            zp2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                zp2Var.invalidate();
                break;
            case 2:
                if (zp2Var.j0) {
                    zp2Var.j0 = false;
                    zp2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = zp2Var.getPosition();
                yp2 mainPart = zp2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    crb crbVar = mainPart.n;
                    j = crbVar.X + ((long) (crbVar.V * crbVar.h0));
                }
                for (int i = 0; i < zp2Var.h.size(); i++) {
                    yp2 yp2Var4 = (yp2) zp2Var.h.get(i);
                    if (yp2Var4.n != null && (xp2Var2 = yp2Var4.d) != null) {
                        long duration = xp2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - yp2Var4.n.X, duration, 0L);
                        if (!zp2Var.r0 || zp2Var.u0) {
                            float f2 = k2;
                            crb crbVar2 = yp2Var4.n;
                            float f3 = duration;
                            if (f2 > crbVar2.V * f3 && f2 < crbVar2.W * f3) {
                                z = true;
                                crb crbVar3 = yp2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (crbVar3.W * f4), (long) (crbVar3.V * f4));
                                if (yp2Var4.d.isPlaying() != z) {
                                    xp2 xp2Var5 = yp2Var4.d;
                                    if (z) {
                                        xp2Var5.play();
                                    } else {
                                        xp2Var5.pause();
                                    }
                                }
                                xp2 xp2Var6 = yp2Var4.d;
                                if (!zp2Var.z0) {
                                    crb crbVar4 = yp2Var4.n;
                                    if (!crbVar4.Y && zp2Var.r0) {
                                        f = crbVar4.P;
                                        xp2Var6.setVolume(f);
                                        if (Math.abs((yp2Var4.g >= 0 ? yp2Var4.g : yp2Var4.d.getCurrentPosition()) - k) <= 450 && yp2Var4.g < 0) {
                                            xp2 xp2Var7 = yp2Var4.d;
                                            yp2Var4.g = k;
                                            xp2Var7.seekTo(k, zp2Var.t0, new dd2(yp2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                xp2Var6.setVolume(f);
                                if (Math.abs((yp2Var4.g >= 0 ? yp2Var4.g : yp2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    xp2 xp2Var72 = yp2Var4.d;
                                    yp2Var4.g = k;
                                    xp2Var72.seekTo(k, zp2Var.t0, new dd2(yp2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        crb crbVar32 = yp2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (crbVar32.W * f42), (long) (crbVar32.V * f42));
                        if (yp2Var4.d.isPlaying() != z) {
                        }
                        xp2 xp2Var62 = yp2Var4.d;
                        if (!zp2Var.z0) {
                        }
                        f = 0.0f;
                        xp2Var62.setVolume(f);
                        if (Math.abs((yp2Var4.g >= 0 ? yp2Var4.g : yp2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                acc accVar = zp2Var.v0;
                if (accVar != null) {
                    accVar.setProgress(position);
                }
                s29 s29Var = zp2Var.w0;
                if (s29Var != null) {
                    s29Var.w(true);
                    zp2Var.w0.y(true);
                }
                if (zp2Var.r0 && zp2Var.u0) {
                    cn.h3(zp2Var.A0, (long) (1000.0f / cn.r));
                    break;
                }
                break;
            case 4:
                yp2 yp2Var5 = zp2Var.n0;
                if (yp2Var5 != null) {
                    yp2Var5.a(null);
                    zp2Var.q();
                    zp2Var.invalidate();
                    Runnable runnable2 = zp2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                yp2 yp2Var6 = zp2Var.n0;
                if (yp2Var6 != null && zp2Var.h.indexOf(yp2Var6) >= 0) {
                    pp2 pp2Var2 = zp2Var.f;
                    int indexOf = pp2Var2.e.indexOf(yp2Var6.h);
                    ArrayList arrayList = pp2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            op2 op2Var = (op2) arrayList2.get(i3);
                            if (op2Var.c != i2) {
                                sb.append("/");
                                i2 = op2Var.c;
                            }
                            sb.append(".");
                        }
                        pp2Var = new pp2(sb.toString());
                    }
                    if (pp2Var.e.size() <= 1) {
                        zp2Var.b();
                        zp2Var.invalidate();
                    }
                    zp2Var.o(pp2Var);
                    zp2Var.j0 = true;
                    zp2Var.q();
                    zp2Var.invalidate();
                    Runnable runnable3 = zp2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    uub uubVar = ((iub) zp2Var).B0;
                    uubVar.M0.a(false, true);
                    int size = pp2Var.e.size();
                    up2 up2Var = uubVar.K0;
                    if (size > 1) {
                        uubVar.D0 = pp2Var;
                        up2Var.a(new qp2(pp2Var, false), true);
                        uubVar.K0.b(true, true);
                    } else {
                        up2Var.b(false, true);
                    }
                    uubVar.m0(true);
                    n35 n35Var = uubVar.Q0;
                    if (n35Var != null) {
                        n35Var.setMultipleOnClick(uubVar.E0.i());
                        uubVar.Q0.setMaxCount(Math.min(10, pp2.b() - uubVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                yp2 yp2Var7 = zp2Var.n0;
                if (yp2Var7 != null && (xp2Var3 = yp2Var7.d) != null) {
                    xp2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
