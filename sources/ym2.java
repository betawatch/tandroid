// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn2 b;

    public /* synthetic */ ym2(cn2 cn2Var, byte b) {
        this.a = b;
        this.b = cn2Var;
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
        an2 an2Var;
        long j;
        an2 an2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        an2 an2Var3;
        byte b = this.a;
        sm2 sm2Var = null;
        boolean z3 = true;
        cn2 cn2Var = this.b;
        switch (b) {
            case 0:
                if (!cn2Var.f0 && !cn2Var.o0) {
                    bn2 bn2Var = cn2Var.k0;
                    if (bn2Var != null && (an2Var = bn2Var.d) != null) {
                        an2Var.setVolume(0.0f);
                    }
                    bn2 bn2Var2 = cn2Var.h0;
                    cn2Var.k0 = bn2Var2;
                    if (bn2Var2 != null && bn2Var2.n != null) {
                        Runnable runnable = cn2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        bn2 bn2Var3 = cn2Var.k0;
                        an2 an2Var4 = bn2Var3.d;
                        if (an2Var4 != null) {
                            an2Var4.setVolume(bn2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(cn2Var.getContext());
                        ImageView imageView = new ImageView(cn2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(cn2Var.getContext());
                        en4.u(13.0f, 2131744343, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, sye.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        dy5 I = dy5.I(cn2Var.a, cn2Var.b, cn2Var);
                        if (cn2Var.k0.n.K) {
                            xsa xsaVar = new xsa(cn2Var.getContext(), 0);
                            xsaVar.b = 0.0f;
                            xsaVar.c = 1.5f;
                            xsaVar.c(cn2Var.k0.n.P);
                            xsaVar.h = new kg2(cn2Var, (byte) 25);
                            xsaVar.S = pl.M(220.0f);
                            I.q(xsaVar);
                            I.o(true);
                        }
                        I.e0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, qf6.M0(2131744452, null), new ym2(cn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new ym2(cn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, sye.o(es7.w3, -2));
                        I.p = new sc((byte) 10);
                        I.i = (byte) 1;
                        I.g0 = true;
                        I.u = true;
                        I.v = false;
                        int M = pl.M(12.0f);
                        int M2 = pl.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new ym2(cn2Var, (byte) 6);
                        I.c0();
                        try {
                            cn2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                cn2Var.invalidate();
                break;
            case 2:
                if (cn2Var.g0) {
                    cn2Var.g0 = false;
                    cn2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = cn2Var.getPosition();
                bn2 mainPart = cn2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    wdb wdbVar = mainPart.n;
                    j = wdbVar.X + ((long) (wdbVar.V * wdbVar.h0));
                }
                int i = 0;
                while (i < cn2Var.h.size()) {
                    bn2 bn2Var4 = (bn2) cn2Var.h.get(i);
                    if (bn2Var4.n != null && (an2Var2 = bn2Var4.d) != null) {
                        long duration = an2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - bn2Var4.n.X, duration, 0L);
                        if (!cn2Var.o0 || cn2Var.r0) {
                            float f2 = k2;
                            wdb wdbVar2 = bn2Var4.n;
                            float f3 = duration;
                            if (f2 > wdbVar2.V * f3 && f2 < wdbVar2.W * f3) {
                                z = z3;
                                wdb wdbVar3 = bn2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (wdbVar3.W * f4), (long) (wdbVar3.V * f4));
                                if (bn2Var4.d.isPlaying() != z2) {
                                    an2 an2Var5 = bn2Var4.d;
                                    if (z2) {
                                        an2Var5.play();
                                    } else {
                                        an2Var5.pause();
                                    }
                                }
                                an2 an2Var6 = bn2Var4.d;
                                if (!cn2Var.w0) {
                                    wdb wdbVar4 = bn2Var4.n;
                                    if (!wdbVar4.Y && cn2Var.o0) {
                                        f = wdbVar4.P;
                                        an2Var6.setVolume(f);
                                        if (Math.abs((bn2Var4.g >= 0 ? bn2Var4.g : bn2Var4.d.getCurrentPosition()) - k) <= 450 && bn2Var4.g < 0) {
                                            an2 an2Var7 = bn2Var4.d;
                                            bn2Var4.g = k;
                                            an2Var7.seekTo(k, cn2Var.q0, new ce2(bn2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                an2Var6.setVolume(f);
                                if (Math.abs((bn2Var4.g >= 0 ? bn2Var4.g : bn2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    an2 an2Var72 = bn2Var4.d;
                                    bn2Var4.g = k;
                                    an2Var72.seekTo(k, cn2Var.q0, new ce2(bn2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        wdb wdbVar32 = bn2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (wdbVar32.W * f42), (long) (wdbVar32.V * f42));
                        if (bn2Var4.d.isPlaying() != z2) {
                        }
                        an2 an2Var62 = bn2Var4.d;
                        if (!cn2Var.w0) {
                        }
                        f = 0.0f;
                        an2Var62.setVolume(f);
                        if (Math.abs((bn2Var4.g >= 0 ? bn2Var4.g : bn2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                hyb hybVar = cn2Var.s0;
                if (hybVar != null) {
                    hybVar.setProgress(position);
                }
                tr8 tr8Var = cn2Var.t0;
                if (tr8Var != null) {
                    tr8Var.w(true);
                    cn2Var.t0.y(true);
                }
                if (cn2Var.o0 && cn2Var.r0) {
                    pl.f3(cn2Var.x0, (long) (1000.0f / pl.r));
                    break;
                }
                break;
            case 4:
                bn2 bn2Var5 = cn2Var.k0;
                if (bn2Var5 != null) {
                    bn2Var5.a(null);
                    cn2Var.q();
                    cn2Var.invalidate();
                    Runnable runnable2 = cn2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                bn2 bn2Var6 = cn2Var.k0;
                if (bn2Var6 != null && cn2Var.h.indexOf(bn2Var6) >= 0) {
                    sm2 sm2Var2 = cn2Var.f;
                    int indexOf = sm2Var2.e.indexOf(bn2Var6.h);
                    ArrayList arrayList = sm2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            rm2 rm2Var = (rm2) arrayList2.get(i3);
                            if (rm2Var.c != i2) {
                                sb.append("/");
                                i2 = rm2Var.c;
                            }
                            sb.append(".");
                        }
                        sm2Var = new sm2(sb.toString());
                    }
                    if (sm2Var.e.size() <= 1) {
                        cn2Var.b();
                        cn2Var.invalidate();
                    }
                    cn2Var.o(sm2Var);
                    cn2Var.g0 = true;
                    cn2Var.q();
                    cn2Var.invalidate();
                    Runnable runnable3 = cn2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    ohb ohbVar = ((chb) cn2Var).y0;
                    ohbVar.J0.a(false, true);
                    int size = sm2Var.e.size();
                    xm2 xm2Var = ohbVar.H0;
                    if (size > 1) {
                        ohbVar.A0 = sm2Var;
                        xm2Var.a(new tm2(sm2Var, false), true);
                        ohbVar.H0.b(true, true);
                    } else {
                        xm2Var.b(false, true);
                    }
                    ohbVar.m0(true);
                    bx4 bx4Var = ohbVar.N0;
                    if (bx4Var != null) {
                        bx4Var.setMultipleOnClick(ohbVar.B0.i());
                        ohbVar.N0.setMaxCount(Math.min(10, sm2.b() - ohbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                bn2 bn2Var7 = cn2Var.k0;
                if (bn2Var7 != null && (an2Var3 = bn2Var7.d) != null) {
                    an2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
