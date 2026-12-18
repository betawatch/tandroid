// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo2 b;

    public /* synthetic */ vo2(zo2 zo2Var, byte b) {
        this.a = b;
        this.b = zo2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c5 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xo2 xo2Var;
        long j;
        xo2 xo2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        xo2 xo2Var3;
        byte b = this.a;
        po2 po2Var = null;
        boolean z3 = true;
        zo2 zo2Var = this.b;
        switch (b) {
            case 0:
                if (!zo2Var.i0 && !zo2Var.r0) {
                    yo2 yo2Var = zo2Var.n0;
                    if (yo2Var != null && (xo2Var = yo2Var.d) != null) {
                        xo2Var.setVolume(0.0f);
                    }
                    yo2 yo2Var2 = zo2Var.k0;
                    zo2Var.n0 = yo2Var2;
                    if (yo2Var2 != null && yo2Var2.n != null) {
                        Runnable runnable = zo2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        yo2 yo2Var3 = zo2Var.n0;
                        xo2 xo2Var4 = yo2Var3.d;
                        if (xo2Var4 != null) {
                            xo2Var4.setVolume(yo2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(zo2Var.getContext());
                        ImageView imageView = new ImageView(zo2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, zdf.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(zo2Var.getContext());
                        nk4.u(13.0f, 2131744226, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, zdf.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        y56 I = y56.I(zo2Var.a, zo2Var.b, zo2Var);
                        if (zo2Var.n0.n.K) {
                            t4b t4bVar = new t4b(zo2Var.getContext(), 0);
                            t4bVar.b = 0.0f;
                            t4bVar.c = 1.5f;
                            t4bVar.c(zo2Var.n0.n.P);
                            t4bVar.h = new di2(zo2Var, (byte) 25);
                            t4bVar.V = cm.M(220.0f);
                            I.q(t4bVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, on6.M0(2131744335, null), new vo2(zo2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, on6.M0(2131751557, null), new vo2(zo2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, zdf.o(v18.w3, -2));
                        I.p = new vc((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = cm.M(12.0f);
                        int M2 = cm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new vo2(zo2Var, (byte) 6);
                        I.c0();
                        try {
                            zo2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                zo2Var.invalidate();
                break;
            case 2:
                if (zo2Var.j0) {
                    zo2Var.j0 = false;
                    zo2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = zo2Var.getPosition();
                yo2 mainPart = zo2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    aqb aqbVar = mainPart.n;
                    j = aqbVar.X + ((long) (aqbVar.V * aqbVar.h0));
                }
                int i = 0;
                while (i < zo2Var.h.size()) {
                    yo2 yo2Var4 = (yo2) zo2Var.h.get(i);
                    if (yo2Var4.n != null && (xo2Var2 = yo2Var4.d) != null) {
                        long duration = xo2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - yo2Var4.n.X, duration, 0L);
                        if (!zo2Var.r0 || zo2Var.u0) {
                            float f2 = k2;
                            aqb aqbVar2 = yo2Var4.n;
                            float f3 = duration;
                            if (f2 > aqbVar2.V * f3 && f2 < aqbVar2.W * f3) {
                                z = z3;
                                aqb aqbVar3 = yo2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (aqbVar3.W * f4), (long) (aqbVar3.V * f4));
                                if (yo2Var4.d.isPlaying() != z2) {
                                    xo2 xo2Var5 = yo2Var4.d;
                                    if (z2) {
                                        xo2Var5.play();
                                    } else {
                                        xo2Var5.pause();
                                    }
                                }
                                xo2 xo2Var6 = yo2Var4.d;
                                if (!zo2Var.z0) {
                                    aqb aqbVar4 = yo2Var4.n;
                                    if (!aqbVar4.Y && zo2Var.r0) {
                                        f = aqbVar4.P;
                                        xo2Var6.setVolume(f);
                                        if (Math.abs((yo2Var4.g >= 0 ? yo2Var4.g : yo2Var4.d.getCurrentPosition()) - k) <= 450 && yo2Var4.g < 0) {
                                            xo2 xo2Var7 = yo2Var4.d;
                                            yo2Var4.g = k;
                                            xo2Var7.seekTo(k, zo2Var.t0, new og2(yo2Var4, (byte) 7));
                                        }
                                    }
                                }
                                f = 0.0f;
                                xo2Var6.setVolume(f);
                                if (Math.abs((yo2Var4.g >= 0 ? yo2Var4.g : yo2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    xo2 xo2Var72 = yo2Var4.d;
                                    yo2Var4.g = k;
                                    xo2Var72.seekTo(k, zo2Var.t0, new og2(yo2Var4, (byte) 7));
                                }
                            }
                        }
                        z = false;
                        aqb aqbVar32 = yo2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (aqbVar32.W * f42), (long) (aqbVar32.V * f42));
                        if (yo2Var4.d.isPlaying() != z2) {
                        }
                        xo2 xo2Var62 = yo2Var4.d;
                        if (!zo2Var.z0) {
                        }
                        f = 0.0f;
                        xo2Var62.setVolume(f);
                        if (Math.abs((yo2Var4.g >= 0 ? yo2Var4.g : yo2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                fbc fbcVar = zo2Var.v0;
                if (fbcVar != null) {
                    fbcVar.setProgress(position);
                }
                f29 f29Var = zo2Var.w0;
                if (f29Var != null) {
                    f29Var.w(true);
                    zo2Var.w0.y(true);
                }
                if (zo2Var.r0 && zo2Var.u0) {
                    cm.g3(zo2Var.A0, (long) (1000.0f / cm.r));
                    break;
                }
                break;
            case 4:
                yo2 yo2Var5 = zo2Var.n0;
                if (yo2Var5 != null) {
                    yo2Var5.a(null);
                    zo2Var.q();
                    zo2Var.invalidate();
                    Runnable runnable2 = zo2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                yo2 yo2Var6 = zo2Var.n0;
                if (yo2Var6 != null && zo2Var.h.indexOf(yo2Var6) >= 0) {
                    po2 po2Var2 = zo2Var.f;
                    int indexOf = po2Var2.e.indexOf(yo2Var6.h);
                    ArrayList arrayList = po2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            oo2 oo2Var = (oo2) arrayList2.get(i3);
                            if (oo2Var.c != i2) {
                                sb.append("/");
                                i2 = oo2Var.c;
                            }
                            sb.append(".");
                        }
                        po2Var = new po2(sb.toString());
                    }
                    if (po2Var.e.size() <= 1) {
                        zo2Var.b();
                        zo2Var.invalidate();
                    }
                    zo2Var.o(po2Var);
                    zo2Var.j0 = true;
                    zo2Var.q();
                    zo2Var.invalidate();
                    Runnable runnable3 = zo2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    qtb qtbVar = ((ftb) zo2Var).B0;
                    qtbVar.M0.a(false, true);
                    int size = po2Var.e.size();
                    uo2 uo2Var = qtbVar.K0;
                    if (size > 1) {
                        qtbVar.D0 = po2Var;
                        uo2Var.a(new qo2(po2Var, false), true);
                        qtbVar.K0.b(true, true);
                    } else {
                        uo2Var.b(false, true);
                    }
                    qtbVar.m0(true);
                    l25 l25Var = qtbVar.Q0;
                    if (l25Var != null) {
                        l25Var.setMultipleOnClick(qtbVar.E0.i());
                        qtbVar.Q0.setMaxCount(Math.min(10, po2.b() - qtbVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                yo2 yo2Var7 = zo2Var.n0;
                if (yo2Var7 != null && (xo2Var3 = yo2Var7.d) != null) {
                    xo2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
