// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xm2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn2 b;

    public /* synthetic */ xm2(bn2 bn2Var, byte b) {
        this.a = b;
        this.b = bn2Var;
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
        zm2 zm2Var;
        long j;
        zm2 zm2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        zm2 zm2Var3;
        byte b = this.a;
        rm2 rm2Var = null;
        boolean z3 = true;
        bn2 bn2Var = this.b;
        switch (b) {
            case 0:
                if (!bn2Var.f0 && !bn2Var.o0) {
                    an2 an2Var = bn2Var.k0;
                    if (an2Var != null && (zm2Var = an2Var.d) != null) {
                        zm2Var.setVolume(0.0f);
                    }
                    an2 an2Var2 = bn2Var.h0;
                    bn2Var.k0 = an2Var2;
                    if (an2Var2 != null && an2Var2.n != null) {
                        Runnable runnable = bn2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        an2 an2Var3 = bn2Var.k0;
                        zm2 zm2Var4 = an2Var3.d;
                        if (zm2Var4 != null) {
                            zm2Var4.setVolume(an2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(bn2Var.getContext());
                        ImageView imageView = new ImageView(bn2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, tye.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(bn2Var.getContext());
                        jg4.u(13.0f, 2131744345, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, tye.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        cy5 I = cy5.I(bn2Var.a, bn2Var.b, bn2Var);
                        if (bn2Var.k0.n.K) {
                            xsa xsaVar = new xsa(bn2Var.getContext(), 0);
                            xsaVar.b = 0.0f;
                            xsaVar.c = 1.5f;
                            xsaVar.c(bn2Var.k0.n.P);
                            xsaVar.h = new jg2(bn2Var, (byte) 25);
                            xsaVar.S = ol.M(220.0f);
                            I.q(xsaVar);
                            I.o(true);
                        }
                        I.e0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, pf6.M0(2131744454, null), new xm2(bn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, pf6.M0(2131751555, null), new xm2(bn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, tye.o(es7.w3, -2));
                        I.p = new rc((byte) 10);
                        I.i = (byte) 1;
                        I.g0 = true;
                        I.u = true;
                        I.v = false;
                        int M = ol.M(12.0f);
                        int M2 = ol.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new xm2(bn2Var, (byte) 6);
                        I.c0();
                        try {
                            bn2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                bn2Var.invalidate();
                break;
            case 2:
                if (bn2Var.g0) {
                    bn2Var.g0 = false;
                    bn2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = bn2Var.getPosition();
                an2 mainPart = bn2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    wdb wdbVar = mainPart.n;
                    j = wdbVar.X + ((long) (wdbVar.V * wdbVar.h0));
                }
                int i = 0;
                while (i < bn2Var.h.size()) {
                    an2 an2Var4 = (an2) bn2Var.h.get(i);
                    if (an2Var4.n != null && (zm2Var2 = an2Var4.d) != null) {
                        long duration = zm2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - an2Var4.n.X, duration, 0L);
                        if (!bn2Var.o0 || bn2Var.r0) {
                            float f2 = k2;
                            wdb wdbVar2 = an2Var4.n;
                            float f3 = duration;
                            if (f2 > wdbVar2.V * f3 && f2 < wdbVar2.W * f3) {
                                z = z3;
                                wdb wdbVar3 = an2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (wdbVar3.W * f4), (long) (wdbVar3.V * f4));
                                if (an2Var4.d.isPlaying() != z2) {
                                    zm2 zm2Var5 = an2Var4.d;
                                    if (z2) {
                                        zm2Var5.play();
                                    } else {
                                        zm2Var5.pause();
                                    }
                                }
                                zm2 zm2Var6 = an2Var4.d;
                                if (!bn2Var.w0) {
                                    wdb wdbVar4 = an2Var4.n;
                                    if (!wdbVar4.Y && bn2Var.o0) {
                                        f = wdbVar4.P;
                                        zm2Var6.setVolume(f);
                                        if (Math.abs((an2Var4.g >= 0 ? an2Var4.g : an2Var4.d.getCurrentPosition()) - k) <= 450 && an2Var4.g < 0) {
                                            zm2 zm2Var7 = an2Var4.d;
                                            an2Var4.g = k;
                                            zm2Var7.seekTo(k, bn2Var.q0, new be2(an2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                zm2Var6.setVolume(f);
                                if (Math.abs((an2Var4.g >= 0 ? an2Var4.g : an2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    zm2 zm2Var72 = an2Var4.d;
                                    an2Var4.g = k;
                                    zm2Var72.seekTo(k, bn2Var.q0, new be2(an2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        wdb wdbVar32 = an2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (wdbVar32.W * f42), (long) (wdbVar32.V * f42));
                        if (an2Var4.d.isPlaying() != z2) {
                        }
                        zm2 zm2Var62 = an2Var4.d;
                        if (!bn2Var.w0) {
                        }
                        f = 0.0f;
                        zm2Var62.setVolume(f);
                        if (Math.abs((an2Var4.g >= 0 ? an2Var4.g : an2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                iyb iybVar = bn2Var.s0;
                if (iybVar != null) {
                    iybVar.setProgress(position);
                }
                tr8 tr8Var = bn2Var.t0;
                if (tr8Var != null) {
                    tr8Var.w(true);
                    bn2Var.t0.y(true);
                }
                if (bn2Var.o0 && bn2Var.r0) {
                    ol.e3(bn2Var.x0, (long) (1000.0f / ol.r));
                    break;
                }
                break;
            case 4:
                an2 an2Var5 = bn2Var.k0;
                if (an2Var5 != null) {
                    an2Var5.a(null);
                    bn2Var.q();
                    bn2Var.invalidate();
                    Runnable runnable2 = bn2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                an2 an2Var6 = bn2Var.k0;
                if (an2Var6 != null && bn2Var.h.indexOf(an2Var6) >= 0) {
                    rm2 rm2Var2 = bn2Var.f;
                    int indexOf = rm2Var2.e.indexOf(an2Var6.h);
                    ArrayList arrayList = rm2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            qm2 qm2Var = (qm2) arrayList2.get(i3);
                            if (qm2Var.c != i2) {
                                sb.append("/");
                                i2 = qm2Var.c;
                            }
                            sb.append(".");
                        }
                        rm2Var = new rm2(sb.toString());
                    }
                    if (rm2Var.e.size() <= 1) {
                        bn2Var.b();
                        bn2Var.invalidate();
                    }
                    bn2Var.o(rm2Var);
                    bn2Var.g0 = true;
                    bn2Var.q();
                    bn2Var.invalidate();
                    Runnable runnable3 = bn2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    ohb ohbVar = ((chb) bn2Var).y0;
                    ohbVar.J0.a(false, true);
                    int size = rm2Var.e.size();
                    wm2 wm2Var = ohbVar.H0;
                    if (size > 1) {
                        ohbVar.A0 = rm2Var;
                        wm2Var.a(new sm2(rm2Var, false), true);
                        ohbVar.H0.b(true, true);
                    } else {
                        wm2Var.b(false, true);
                    }
                    ohbVar.m0(true);
                    ax4 ax4Var = ohbVar.N0;
                    if (ax4Var != null) {
                        ax4Var.setMultipleOnClick(ohbVar.B0.i());
                        ohbVar.N0.setMaxCount(Math.min(10, rm2.b() - ohbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                an2 an2Var7 = bn2Var.k0;
                if (an2Var7 != null && (zm2Var3 = an2Var7.d) != null) {
                    zm2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
