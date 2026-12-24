// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq2 b;

    public /* synthetic */ xp2(bq2 bq2Var, byte b) {
        this.a = b;
        this.b = bq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c6 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zp2 zp2Var;
        long j;
        zp2 zp2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        zp2 zp2Var3;
        byte b = this.a;
        rp2 rp2Var = null;
        boolean z3 = true;
        bq2 bq2Var = this.b;
        switch (b) {
            case 0:
                if (!bq2Var.i0 && !bq2Var.r0) {
                    aq2 aq2Var = bq2Var.n0;
                    if (aq2Var != null && (zp2Var = aq2Var.d) != null) {
                        zp2Var.setVolume(0.0f);
                    }
                    aq2 aq2Var2 = bq2Var.k0;
                    bq2Var.n0 = aq2Var2;
                    if (aq2Var2 != null && aq2Var2.n != null) {
                        Runnable runnable = bq2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        aq2 aq2Var3 = bq2Var.n0;
                        zp2 zp2Var4 = aq2Var3.d;
                        if (zp2Var4 != null) {
                            zp2Var4.setVolume(aq2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(bq2Var.getContext());
                        ImageView imageView = new ImageView(bq2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, mgf.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(bq2Var.getContext());
                        rl4.u(13.0f, 2131744152, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, mgf.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        g76 I = g76.I(bq2Var.a, bq2Var.b, bq2Var);
                        if (bq2Var.n0.n.K) {
                            q6b q6bVar = new q6b(bq2Var.getContext(), 0);
                            q6bVar.b = 0.0f;
                            q6bVar.c = 1.5f;
                            q6bVar.c(bq2Var.n0.n.P);
                            q6bVar.h = new hj2(bq2Var, (byte) 25);
                            q6bVar.V = cn.M(220.0f);
                            I.q(q6bVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, xo6.M0(2131744261, null), new xp2(bq2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new xp2(bq2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, mgf.o(j38.w3, -2));
                        I.p = new wd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = cn.M(12.0f);
                        int M2 = cn.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new xp2(bq2Var, (byte) 6);
                        I.c0();
                        try {
                            bq2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                bq2Var.invalidate();
                break;
            case 2:
                if (bq2Var.j0) {
                    bq2Var.j0 = false;
                    bq2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = bq2Var.getPosition();
                aq2 mainPart = bq2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    bsb bsbVar = mainPart.n;
                    j = bsbVar.X + ((long) (bsbVar.V * bsbVar.h0));
                }
                int i = 0;
                while (i < bq2Var.h.size()) {
                    aq2 aq2Var4 = (aq2) bq2Var.h.get(i);
                    if (aq2Var4.n != null && (zp2Var2 = aq2Var4.d) != null) {
                        long duration = zp2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - aq2Var4.n.X, duration, 0L);
                        if (!bq2Var.r0 || bq2Var.u0) {
                            float f2 = k2;
                            bsb bsbVar2 = aq2Var4.n;
                            float f3 = duration;
                            if (f2 > bsbVar2.V * f3 && f2 < bsbVar2.W * f3) {
                                z = z3;
                                bsb bsbVar3 = aq2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (bsbVar3.W * f4), (long) (bsbVar3.V * f4));
                                if (aq2Var4.d.isPlaying() != z2) {
                                    zp2 zp2Var5 = aq2Var4.d;
                                    if (z2) {
                                        zp2Var5.play();
                                    } else {
                                        zp2Var5.pause();
                                    }
                                }
                                zp2 zp2Var6 = aq2Var4.d;
                                if (!bq2Var.z0) {
                                    bsb bsbVar4 = aq2Var4.n;
                                    if (!bsbVar4.Y && bq2Var.r0) {
                                        f = bsbVar4.P;
                                        zp2Var6.setVolume(f);
                                        if (Math.abs((aq2Var4.g >= 0 ? aq2Var4.g : aq2Var4.d.getCurrentPosition()) - k) <= 450 && aq2Var4.g < 0) {
                                            zp2 zp2Var7 = aq2Var4.d;
                                            aq2Var4.g = k;
                                            zp2Var7.seekTo(k, bq2Var.t0, new mg2(aq2Var4, (byte) 9));
                                        }
                                    }
                                }
                                f = 0.0f;
                                zp2Var6.setVolume(f);
                                if (Math.abs((aq2Var4.g >= 0 ? aq2Var4.g : aq2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    zp2 zp2Var72 = aq2Var4.d;
                                    aq2Var4.g = k;
                                    zp2Var72.seekTo(k, bq2Var.t0, new mg2(aq2Var4, (byte) 9));
                                }
                            }
                        }
                        z = false;
                        bsb bsbVar32 = aq2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (bsbVar32.W * f42), (long) (bsbVar32.V * f42));
                        if (aq2Var4.d.isPlaying() != z2) {
                        }
                        zp2 zp2Var62 = aq2Var4.d;
                        if (!bq2Var.z0) {
                        }
                        f = 0.0f;
                        zp2Var62.setVolume(f);
                        if (Math.abs((aq2Var4.g >= 0 ? aq2Var4.g : aq2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                kdc kdcVar = bq2Var.v0;
                if (kdcVar != null) {
                    kdcVar.setProgress(position);
                }
                s39 s39Var = bq2Var.w0;
                if (s39Var != null) {
                    s39Var.w(true);
                    bq2Var.w0.y(true);
                }
                if (bq2Var.r0 && bq2Var.u0) {
                    cn.h3(bq2Var.A0, (long) (1000.0f / cn.r));
                    break;
                }
                break;
            case 4:
                aq2 aq2Var5 = bq2Var.n0;
                if (aq2Var5 != null) {
                    aq2Var5.a(null);
                    bq2Var.q();
                    bq2Var.invalidate();
                    Runnable runnable2 = bq2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                aq2 aq2Var6 = bq2Var.n0;
                if (aq2Var6 != null && bq2Var.h.indexOf(aq2Var6) >= 0) {
                    rp2 rp2Var2 = bq2Var.f;
                    int indexOf = rp2Var2.e.indexOf(aq2Var6.h);
                    ArrayList arrayList = rp2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            qp2 qp2Var = (qp2) arrayList2.get(i3);
                            if (qp2Var.c != i2) {
                                sb.append("/");
                                i2 = qp2Var.c;
                            }
                            sb.append(".");
                        }
                        rp2Var = new rp2(sb.toString());
                    }
                    if (rp2Var.e.size() <= 1) {
                        bq2Var.b();
                        bq2Var.invalidate();
                    }
                    bq2Var.o(rp2Var);
                    bq2Var.j0 = true;
                    bq2Var.q();
                    bq2Var.invalidate();
                    Runnable runnable3 = bq2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    svb svbVar = ((hvb) bq2Var).B0;
                    svbVar.M0.a(false, true);
                    int size = rp2Var.e.size();
                    wp2 wp2Var = svbVar.K0;
                    if (size > 1) {
                        svbVar.D0 = rp2Var;
                        wp2Var.a(new sp2(rp2Var, false), true);
                        svbVar.K0.b(true, true);
                    } else {
                        wp2Var.b(false, true);
                    }
                    svbVar.m0(true);
                    p35 p35Var = svbVar.Q0;
                    if (p35Var != null) {
                        p35Var.setMultipleOnClick(svbVar.E0.i());
                        svbVar.Q0.setMaxCount(Math.min(10, rp2.b() - svbVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                aq2 aq2Var7 = bq2Var.n0;
                if (aq2Var7 != null && (zp2Var3 = aq2Var7.d) != null) {
                    zp2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
