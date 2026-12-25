// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xed implements Runnable {
    public final /* synthetic */ dfd a;

    public xed(dfd dfdVar) {
        this.a = dfdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0145 A[LOOP:1: B:32:0x0143->B:33:0x0145, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0473  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        float f;
        boolean b;
        int i;
        boolean z;
        afd afdVar;
        in inVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        qed qedVar;
        float f5;
        vi9 x;
        double d;
        float f6;
        float f7;
        afd afdVar2;
        float f8;
        float f9;
        boolean optBoolean;
        dfd dfdVar = this.a;
        if (dfdVar.e1 || !dfdVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = dfdVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        dfdVar.Q0 = uptimeMillis;
        if (dfdVar.B()) {
            Iterator it = dfdVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                cfd cfdVar = (cfd) it.next();
                long j2 = j;
                boolean z3 = cfdVar.K;
                afd afdVar3 = cfdVar.m;
                afd afdVar4 = cfdVar.i;
                String str = cfdVar.a;
                afd afdVar5 = cfdVar.j;
                in inVar2 = cfdVar.c;
                afd afdVar6 = cfdVar.g;
                afd afdVar7 = cfdVar.f;
                afd afdVar8 = cfdVar.e;
                afd afdVar9 = cfdVar.h;
                Iterator it2 = it;
                if (!z3) {
                    cfdVar.K = true;
                    String string = dfdVar.b ? null : dfdVar.e.getString(str, null);
                    if (dfdVar.f1 != null) {
                        TL_wallet.cardSticker S = dfdVar.S(str);
                        if (S != null) {
                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                dfdVar.L(cfdVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            dfdVar.L(cfdVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                inVar = inVar2;
                                afdVar = afdVar6;
                                try {
                                    afdVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    afdVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    cfdVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * dfdVar.c1, ((float) jSONObject.getDouble("y")) * dfdVar.d1, afdVar9.b};
                                    afdVar8.a(fArr[0]);
                                    afdVar7.a(fArr[1]);
                                    afdVar9.a(fArr[2]);
                                    cfdVar.H = (byte) 2;
                                    long j3 = dfdVar.R0 + 1;
                                    dfdVar.R0 = j3;
                                    cfdVar.I = j3;
                                    afdVar3.a(1.0f);
                                    if (cfdVar.J == j2) {
                                        long j4 = dfdVar.V0 + 1;
                                        dfdVar.V0 = j4;
                                        cfdVar.J = j4;
                                    }
                                    if (str.equals(dfdVar.T0)) {
                                        dfdVar.X0 = cfdVar;
                                        dfdVar.W0 = cfdVar;
                                        dfdVar.Y0 = 1.0f;
                                        dfdVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (cfdVar.b()) {
                                cfdVar.a();
                            }
                            for (afd afdVar10 : cfdVar.s) {
                                z |= afdVar10.b(min);
                            }
                            b2 = cfdVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(afdVar8.a + cfdVar.n.a, afdVar7.a + cfdVar.o.a, afdVar8.b, afdVar7.b);
                                if (cfdVar.M || afdVar5.a >= 0.36f || t >= cn.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    cfdVar.M = true;
                                    ArrayList arrayList2 = dfdVar.n;
                                    float f10 = afdVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = afdVar7.b;
                                    yed yedVar = new yed();
                                    yedVar.a = f10;
                                    yedVar.b = f11;
                                    arrayList2.add(yedVar);
                                }
                                if (cfdVar.L || afdVar5.a >= 0.22f || t >= cn.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    cfdVar.L = true;
                                    afd afdVar11 = cfdVar.p;
                                    afdVar11.a(1.0f);
                                    afdVar11.b = 0.0f;
                                    afd afdVar12 = dfdVar.T;
                                    boolean z4 = cfdVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    afdVar12.d = f8;
                                    afdVar12.e = f9;
                                    afdVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    afd afdVar13 = dfdVar.U;
                                    float f13 = afdVar13.c;
                                    float f14 = afdVar8.b;
                                    f7 = 1.4f;
                                    afdVar13.c = (((f14 / dfdVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    afd afdVar14 = dfdVar.V;
                                    float f15 = afdVar14.c;
                                    float f16 = afdVar7.b;
                                    afdVar14.c = (((f16 / dfdVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            zed zedVar = new zed();
                                            float f17 = k09.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * cn.M(180.0f)) + cn.M(265.0f);
                                            zedVar.a = f14;
                                            zedVar.b = f16;
                                            double d2 = f17;
                                            zedVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            zedVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            zedVar.e = (random.nextFloat() * cn.M(1.1f)) + cn.M(0.8f);
                                            zedVar.f = k09.f(random, 0.35f, 0.7f);
                                            zedVar.g = random.nextFloat() * 360.0f;
                                            dfdVar.W.add(zedVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(dfdVar.U0)) {
                                        dfdVar.Y(cfdVar, false);
                                        dfdVar.U0 = null;
                                    }
                                }
                                if (cfdVar.Q || cfdVar.k.a >= 0.3f) {
                                    afdVar2 = afdVar;
                                } else {
                                    cfdVar.Q = true;
                                    afdVar2 = afdVar;
                                    afdVar2.c -= f7;
                                    dfdVar.performHapticFeedback(3);
                                }
                                if (cfdVar.Q && f6 < 0.5f && Math.abs(afdVar2.a - 1.0f) < 0.004f && Math.abs(afdVar2.c) < 0.02f) {
                                    cfdVar.H = (byte) 2;
                                    afdVar8.a(afdVar8.b);
                                    afdVar7.a(afdVar7.b);
                                }
                                f2 = min;
                            } else {
                                afd afdVar15 = afdVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float A = jz6.A(min, cfdVar.b0, cfdVar.W, 1.0f);
                                    cfdVar.W = A;
                                    float f19 = 1.0f - A;
                                    float f20 = 1.0f - (f19 * f19);
                                    qed j5 = dfdVar.j(cfdVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f18 = 1.0f;
                                        f4 = cn.V1(cfdVar.c0, 1.0f, bxb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = dfdVar.b0(cfdVar);
                                    if (b0 == null) {
                                        afdVar15.a((f18 - f20) * cfdVar.Z);
                                        f2 = min;
                                        qedVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        qedVar = j5;
                                        float min2 = Math.min(cn.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), cfdVar.X, cfdVar.Y) * 0.28f);
                                        afdVar8.a(cn.V1(cfdVar.X, b0.centerX(), f20));
                                        afdVar7.a(cn.V1(cfdVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        afdVar15.a(cn.V1(1.0f, f4, f20) * bxb.A(sin, 0.05f, 1.0f, cn.V1(cfdVar.Z, (dfdVar.f(cfdVar) * (b0.width() / f4)) / dfdVar.V(), f20)));
                                        afdVar5.a(sin * 0.8f);
                                        float f21 = cfdVar.a0;
                                        afdVar4.a((dfd.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        afdVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        dfdVar.g(cfdVar);
                                        if (qedVar != null) {
                                            qedVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new ted(qedVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (afdVar15.a < 0.03f) {
                                            dfdVar.g(cfdVar);
                                        }
                                    }
                                    if (!cfdVar.b()) {
                                        cfdVar.R = true;
                                    } else if (cfdVar.H == 0) {
                                        cfdVar.R = false;
                                    }
                                    x = inVar.x();
                                    if (x == null && x.m0) {
                                        vi9 x2 = inVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            cfdVar.T = true;
                                        }
                                        boolean z5 = cfdVar.S && !cfdVar.T && cfdVar.H == 2;
                                        if (cfdVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            inVar.w0();
                                            inVar.y0 = false;
                                            cfdVar.S = false;
                                        }
                                        z2 = true;
                                    } else {
                                        z2 = z;
                                    }
                                    j = j2;
                                    it = it2;
                                    min = f2;
                                }
                            }
                            z = true;
                            if (!cfdVar.b()) {
                            }
                            x = inVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    inVar = inVar2;
                    afdVar = afdVar6;
                    if (cfdVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = cfdVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!cfdVar.b()) {
                    }
                    x = inVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                inVar = inVar2;
                afdVar = afdVar6;
                if (cfdVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = cfdVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!cfdVar.b()) {
                }
                x = inVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | dfdVar.Z(min);
            int size = dfdVar.W.size();
            while (true) {
                size--;
                arrayList = dfdVar.W;
                if (size < 0) {
                    break;
                }
                zed zedVar2 = (zed) arrayList.get(size);
                zedVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = zedVar2.c * exp;
                zedVar2.c = f22;
                float f23 = zedVar2.d * exp;
                zedVar2.d = f23;
                zedVar2.a = (f22 * min) + zedVar2.a;
                zedVar2.b = (f23 * min) + zedVar2.b;
                zedVar2.g = (min * 90.0f) + zedVar2.g;
                if (zedVar2.h >= zedVar2.f) {
                    dfdVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = dfdVar.n.size() - 1; size2 >= 0; size2--) {
                yed yedVar2 = (yed) dfdVar.n.get(size2);
                float f24 = yedVar2.c + min;
                yedVar2.c = f24;
                if (f24 > 0.42f) {
                    dfdVar.n.remove(size2);
                }
            }
            float f25 = dfdVar.Y0;
            if (f25 < 1.0f) {
                dfdVar.Y0 = jz6.A(min, dfdVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                dfdVar.e();
                Z = true;
            }
            Iterator it3 = dfdVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((cfd) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            afd afdVar16 = dfdVar.R;
            afdVar16.b = ((dfdVar.q0 && dfdVar.s0 && afdVar16.b > 0.0f) || z6 || dfdVar.j0) ? 1.0f : 0.0f;
            afd afdVar17 = dfdVar.S;
            boolean z7 = dfdVar.x0;
            afdVar17.b = (z7 || z6 || dfdVar.j0) ? 1.0f : 0.0f;
            boolean z8 = dfdVar.j0;
            afd afdVar18 = dfdVar.g0;
            if (z8) {
                afdVar18.a(Math.min(66.0f, (60.0f * min) + afdVar18.a));
                afd afdVar19 = dfdVar.g0;
                if (afdVar19.a >= 66.0f) {
                    dfdVar.j0 = false;
                    f = 0.0f;
                    afdVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                afdVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | afdVar18.b(min);
            }
            boolean b3 = b | dfdVar.R.b(min) | dfdVar.S.b(min) | dfdVar.T.b(min) | dfdVar.U.b(min) | dfdVar.V.b(min);
            dfdVar.c.setStickerImpact(dfdVar.T.a);
            kdd kddVar = dfdVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, dfdVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, dfdVar.V.a));
            int i4 = kddVar.g0;
            if (i4 == 0) {
                ehc ehcVar = new ehc((byte) 3);
                float[] fArr2 = new float[8];
                ehcVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                kddVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                ehcVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                kddVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = kddVar.h0 * max * 10.0f;
            edd eddVar = kddVar.H;
            if (eddVar.p0 != f26 || eddVar.q0 != f27) {
                eddVar.p0 = f26;
                eddVar.q0 = f27;
                eddVar.b(eddVar.g0, eddVar.j0);
            }
            dfdVar.e0 = dfdVar.c.getCardRotationX();
            dfdVar.f0 = dfdVar.c.getCardRotationY();
            ArrayList arrayList3 = dfdVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                qed qedVar2 = (qed) obj;
                cfd cfdVar2 = (cfd) dfdVar.f.get(qedVar2.B0.address);
                if (cfdVar2 != null) {
                    qedVar2.k(cfdVar2.R, true, cfdVar2.H == 0 ? f : 1.0f);
                }
            }
            dfdVar.invalidate();
            dfdVar.P.invalidate();
            dfdVar.Q.invalidate();
            if (b3 || !dfdVar.n.isEmpty() || dfdVar.t0) {
                dfdVar.postOnAnimation(this);
            } else {
                dfdVar.Q0 = j6;
            }
        }
    }
}
