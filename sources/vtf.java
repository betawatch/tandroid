// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vtf implements Runnable {
    public final /* synthetic */ auf a;

    public vtf(auf aufVar) {
        this.a = aufVar;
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
        ytf ytfVar;
        tm tmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        otf otfVar;
        float f5;
        ic9 x;
        double d;
        float f6;
        float f7;
        ytf ytfVar2;
        float f8;
        float f9;
        boolean optBoolean;
        auf aufVar = this.a;
        if (aufVar.e1 || !aufVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = aufVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        aufVar.Q0 = uptimeMillis;
        if (aufVar.B()) {
            Iterator it = aufVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                ztf ztfVar = (ztf) it.next();
                long j2 = j;
                boolean z3 = ztfVar.K;
                ytf ytfVar3 = ztfVar.m;
                ytf ytfVar4 = ztfVar.i;
                String str = ztfVar.a;
                ytf ytfVar5 = ztfVar.j;
                tm tmVar2 = ztfVar.c;
                ytf ytfVar6 = ztfVar.g;
                ytf ytfVar7 = ztfVar.f;
                ytf ytfVar8 = ztfVar.e;
                ytf ytfVar9 = ztfVar.h;
                Iterator it2 = it;
                if (!z3) {
                    ztfVar.K = true;
                    String string = aufVar.b ? null : aufVar.e.getString(str, null);
                    if (aufVar.f1 != null) {
                        tld S = aufVar.S(str);
                        if (S != null) {
                            ndc ndcVar = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                aufVar.L(ztfVar, ndcVar, optBoolean);
                            }
                            optBoolean = false;
                            aufVar.L(ztfVar, ndcVar, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                tmVar = tmVar2;
                                ytfVar = ytfVar6;
                                try {
                                    ytfVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    ytfVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    ztfVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * aufVar.c1, ((float) jSONObject.getDouble("y")) * aufVar.d1, ytfVar9.b};
                                    ytfVar8.a(fArr[0]);
                                    ytfVar7.a(fArr[1]);
                                    ytfVar9.a(fArr[2]);
                                    ztfVar.H = (byte) 2;
                                    long j3 = aufVar.R0 + 1;
                                    aufVar.R0 = j3;
                                    ztfVar.I = j3;
                                    ytfVar3.a(1.0f);
                                    if (ztfVar.J == j2) {
                                        long j4 = aufVar.V0 + 1;
                                        aufVar.V0 = j4;
                                        ztfVar.J = j4;
                                    }
                                    if (str.equals(aufVar.T0)) {
                                        aufVar.X0 = ztfVar;
                                        aufVar.W0 = ztfVar;
                                        aufVar.Y0 = 1.0f;
                                        aufVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (ztfVar.b()) {
                                ztfVar.a();
                            }
                            for (ytf ytfVar10 : ztfVar.s) {
                                z |= ytfVar10.b(min);
                            }
                            b2 = ztfVar.H;
                            if (b2 == 1) {
                                float u = Utilities.u(ytfVar8.a + ztfVar.n.a, ytfVar7.a + ztfVar.o.a, ytfVar8.b, ytfVar7.b);
                                if (ztfVar.M || ytfVar5.a >= 0.36f || u >= nm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    ztfVar.M = true;
                                    ArrayList arrayList2 = aufVar.n;
                                    float f10 = ytfVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = ytfVar7.b;
                                    wtf wtfVar = new wtf();
                                    wtfVar.a = f10;
                                    wtfVar.b = f11;
                                    arrayList2.add(wtfVar);
                                }
                                if (ztfVar.L || ytfVar5.a >= 0.22f || u >= nm.M(12.0f)) {
                                    f6 = u;
                                    f7 = 1.4f;
                                } else {
                                    ztfVar.L = true;
                                    ytf ytfVar11 = ztfVar.p;
                                    ytfVar11.a(1.0f);
                                    ytfVar11.b = 0.0f;
                                    ytf ytfVar12 = aufVar.T;
                                    boolean z4 = ztfVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    ytfVar12.d = f8;
                                    ytfVar12.e = f9;
                                    ytfVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    ytf ytfVar13 = aufVar.U;
                                    float f13 = ytfVar13.c;
                                    float f14 = ytfVar8.b;
                                    f7 = 1.4f;
                                    ytfVar13.c = (((f14 / aufVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    ytf ytfVar14 = aufVar.V;
                                    float f15 = ytfVar14.c;
                                    float f16 = ytfVar7.b;
                                    ytfVar14.c = (((f16 / aufVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            xtf xtfVar = new xtf();
                                            float f17 = nu8.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * nm.M(180.0f)) + nm.M(265.0f);
                                            xtfVar.a = f14;
                                            xtfVar.b = f16;
                                            double d2 = f17;
                                            xtfVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            xtfVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            xtfVar.e = (random.nextFloat() * nm.M(1.1f)) + nm.M(0.8f);
                                            xtfVar.f = nu8.f(random, 0.35f, 0.7f);
                                            xtfVar.g = random.nextFloat() * 360.0f;
                                            aufVar.W.add(xtfVar);
                                            i2++;
                                            u = u;
                                        }
                                    }
                                    f6 = u;
                                    if (str.equals(aufVar.U0)) {
                                        aufVar.Y(ztfVar, false);
                                        aufVar.U0 = null;
                                    }
                                }
                                if (ztfVar.Q || ztfVar.k.a >= 0.3f) {
                                    ytfVar2 = ytfVar;
                                } else {
                                    ztfVar.Q = true;
                                    ytfVar2 = ytfVar;
                                    ytfVar2.c -= f7;
                                    aufVar.performHapticFeedback(3);
                                }
                                if (ztfVar.Q && f6 < 0.5f && Math.abs(ytfVar2.a - 1.0f) < 0.004f && Math.abs(ytfVar2.c) < 0.02f) {
                                    ztfVar.H = (byte) 2;
                                    ytfVar8.a(ytfVar8.b);
                                    ytfVar7.a(ytfVar7.b);
                                }
                                f2 = min;
                            } else {
                                ytf ytfVar15 = ytfVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float B = zt6.B(min, ztfVar.b0, ztfVar.W, 1.0f);
                                    ztfVar.W = B;
                                    float f19 = 1.0f - B;
                                    float f20 = 1.0f - (f19 * f19);
                                    otf j5 = aufVar.j(ztfVar);
                                    float l = Utilities.l(B / 0.5f);
                                    if (j5 != null) {
                                        f3 = B;
                                        f18 = 1.0f;
                                        f4 = nm.V1(ztfVar.c0, 1.0f, mob.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = B;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = aufVar.b0(ztfVar);
                                    if (b0 == null) {
                                        ytfVar15.a((f18 - f20) * ztfVar.Z);
                                        f2 = min;
                                        otfVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        otfVar = j5;
                                        float min2 = Math.min(nm.M(90.0f), Utilities.u(b0.centerX(), b0.centerY(), ztfVar.X, ztfVar.Y) * 0.28f);
                                        ytfVar8.a(nm.V1(ztfVar.X, b0.centerX(), f20));
                                        ytfVar7.a(nm.V1(ztfVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        ytfVar15.a(nm.V1(1.0f, f4, f20) * mob.A(sin, 0.05f, 1.0f, nm.V1(ztfVar.Z, (aufVar.f(ztfVar) * (b0.width() / f4)) / aufVar.V(), f20)));
                                        ytfVar5.a(sin * 0.8f);
                                        float f21 = ztfVar.a0;
                                        ytfVar4.a((auf.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        ytfVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        aufVar.g(ztfVar);
                                        if (otfVar != null) {
                                            otfVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new rtf(otfVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (ytfVar15.a < 0.03f) {
                                            aufVar.g(ztfVar);
                                        }
                                    }
                                    if (!ztfVar.b()) {
                                        ztfVar.R = true;
                                    } else if (ztfVar.H == 0) {
                                        ztfVar.R = false;
                                    }
                                    x = tmVar.x();
                                    if (x == null && x.m0) {
                                        ic9 x2 = tmVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            ztfVar.T = true;
                                        }
                                        boolean z5 = ztfVar.S && !ztfVar.T && ztfVar.H == 2;
                                        if (ztfVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            tmVar.v0();
                                            tmVar.y0 = false;
                                            ztfVar.S = false;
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
                            if (!ztfVar.b()) {
                            }
                            x = tmVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    tmVar = tmVar2;
                    ytfVar = ytfVar6;
                    if (ztfVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = ztfVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!ztfVar.b()) {
                    }
                    x = tmVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                tmVar = tmVar2;
                ytfVar = ytfVar6;
                if (ztfVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = ztfVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!ztfVar.b()) {
                }
                x = tmVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | aufVar.Z(min);
            int size = aufVar.W.size();
            while (true) {
                size--;
                arrayList = aufVar.W;
                if (size < 0) {
                    break;
                }
                xtf xtfVar2 = (xtf) arrayList.get(size);
                xtfVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = xtfVar2.c * exp;
                xtfVar2.c = f22;
                float f23 = xtfVar2.d * exp;
                xtfVar2.d = f23;
                xtfVar2.a = (f22 * min) + xtfVar2.a;
                xtfVar2.b = (f23 * min) + xtfVar2.b;
                xtfVar2.g = (min * 90.0f) + xtfVar2.g;
                if (xtfVar2.h >= xtfVar2.f) {
                    aufVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = aufVar.n.size() - 1; size2 >= 0; size2--) {
                wtf wtfVar2 = (wtf) aufVar.n.get(size2);
                float f24 = wtfVar2.c + min;
                wtfVar2.c = f24;
                if (f24 > 0.42f) {
                    aufVar.n.remove(size2);
                }
            }
            float f25 = aufVar.Y0;
            if (f25 < 1.0f) {
                aufVar.Y0 = zt6.B(min, aufVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                aufVar.e();
                Z = true;
            }
            Iterator it3 = aufVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((ztf) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            ytf ytfVar16 = aufVar.R;
            ytfVar16.b = ((aufVar.q0 && aufVar.s0 && ytfVar16.b > 0.0f) || z6 || aufVar.j0) ? 1.0f : 0.0f;
            ytf ytfVar17 = aufVar.S;
            boolean z7 = aufVar.x0;
            ytfVar17.b = (z7 || z6 || aufVar.j0) ? 1.0f : 0.0f;
            boolean z8 = aufVar.j0;
            ytf ytfVar18 = aufVar.g0;
            if (z8) {
                ytfVar18.a(Math.min(66.0f, (60.0f * min) + ytfVar18.a));
                ytf ytfVar19 = aufVar.g0;
                if (ytfVar19.a >= 66.0f) {
                    aufVar.j0 = false;
                    f = 0.0f;
                    ytfVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                ytfVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | ytfVar18.b(min);
            }
            boolean b3 = b | aufVar.R.b(min) | aufVar.S.b(min) | aufVar.T.b(min) | aufVar.U.b(min) | aufVar.V.b(min);
            aufVar.c.setStickerImpact(aufVar.T.a);
            isf isfVar = aufVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, aufVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, aufVar.V.a));
            int i4 = isfVar.g0;
            if (i4 == 0) {
                sve sveVar = new sve((byte) 3);
                float[] fArr2 = new float[8];
                sveVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                isfVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                sveVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                isfVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = isfVar.h0 * max * 10.0f;
            csf csfVar = isfVar.H;
            if (csfVar.p0 != f26 || csfVar.q0 != f27) {
                csfVar.p0 = f26;
                csfVar.q0 = f27;
                csfVar.b(csfVar.g0, csfVar.j0);
            }
            aufVar.e0 = aufVar.c.getCardRotationX();
            aufVar.f0 = aufVar.c.getCardRotationY();
            ArrayList arrayList3 = aufVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                otf otfVar2 = (otf) obj;
                ztf ztfVar2 = (ztf) aufVar.f.get(otfVar2.B0.address);
                if (ztfVar2 != null) {
                    otfVar2.k(ztfVar2.R, true, ztfVar2.H == 0 ? f : 1.0f);
                }
            }
            aufVar.invalidate();
            aufVar.P.invalidate();
            aufVar.Q.invalidate();
            if (b3 || !aufVar.n.isEmpty() || aufVar.t0) {
                aufVar.postOnAnimation(this);
            } else {
                aufVar.Q0 = j6;
            }
        }
    }
}
