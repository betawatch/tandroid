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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yyc implements Runnable {
    public final /* synthetic */ dzc a;

    public yyc(dzc dzcVar) {
        this.a = dzcVar;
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
        bzc bzcVar;
        ul ulVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        ryc rycVar;
        float f5;
        k79 y;
        double d;
        float f6;
        float f7;
        bzc bzcVar2;
        float f8;
        float f9;
        boolean optBoolean;
        dzc dzcVar = this.a;
        if (dzcVar.b1 || !dzcVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = dzcVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        dzcVar.N0 = uptimeMillis;
        if (dzcVar.B()) {
            Iterator it = dzcVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                czc czcVar = (czc) it.next();
                long j2 = j;
                boolean z3 = czcVar.K;
                bzc bzcVar3 = czcVar.m;
                bzc bzcVar4 = czcVar.i;
                String str = czcVar.a;
                bzc bzcVar5 = czcVar.j;
                ul ulVar2 = czcVar.c;
                bzc bzcVar6 = czcVar.g;
                bzc bzcVar7 = czcVar.f;
                bzc bzcVar8 = czcVar.e;
                bzc bzcVar9 = czcVar.h;
                Iterator it2 = it;
                if (!z3) {
                    czcVar.K = true;
                    String string = dzcVar.b ? null : dzcVar.e.getString(str, null);
                    if (dzcVar.c1 != null) {
                        TL_wallet.cardSticker S = dzcVar.S(str);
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
                                dzcVar.L(czcVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            dzcVar.L(czcVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                ulVar = ulVar2;
                                bzcVar = bzcVar6;
                                try {
                                    bzcVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    bzcVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    czcVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * dzcVar.Z0, ((float) jSONObject.getDouble("y")) * dzcVar.a1, bzcVar9.b};
                                    bzcVar8.a(fArr[0]);
                                    bzcVar7.a(fArr[1]);
                                    bzcVar9.a(fArr[2]);
                                    czcVar.H = (byte) 2;
                                    long j3 = dzcVar.O0 + 1;
                                    dzcVar.O0 = j3;
                                    czcVar.I = j3;
                                    bzcVar3.a(1.0f);
                                    if (czcVar.J == j2) {
                                        long j4 = dzcVar.S0 + 1;
                                        dzcVar.S0 = j4;
                                        czcVar.J = j4;
                                    }
                                    if (str.equals(dzcVar.Q0)) {
                                        dzcVar.U0 = czcVar;
                                        dzcVar.T0 = czcVar;
                                        dzcVar.V0 = 1.0f;
                                        dzcVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (czcVar.b()) {
                                czcVar.a();
                            }
                            for (bzc bzcVar10 : czcVar.s) {
                                z |= bzcVar10.b(min);
                            }
                            b2 = czcVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(bzcVar8.a + czcVar.n.a, bzcVar7.a + czcVar.o.a, bzcVar8.b, bzcVar7.b);
                                if (czcVar.M || bzcVar5.a >= 0.36f || t >= ol.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    czcVar.M = true;
                                    ArrayList arrayList2 = dzcVar.n;
                                    float f10 = bzcVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = bzcVar7.b;
                                    zyc zycVar = new zyc();
                                    zycVar.a = f10;
                                    zycVar.b = f11;
                                    arrayList2.add(zycVar);
                                }
                                if (czcVar.L || bzcVar5.a >= 0.22f || t >= ol.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    czcVar.L = true;
                                    bzc bzcVar11 = czcVar.p;
                                    bzcVar11.a(1.0f);
                                    bzcVar11.b = 0.0f;
                                    bzc bzcVar12 = dzcVar.Q;
                                    boolean z4 = czcVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    bzcVar12.d = f8;
                                    bzcVar12.e = f9;
                                    bzcVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    bzc bzcVar13 = dzcVar.R;
                                    float f13 = bzcVar13.c;
                                    float f14 = bzcVar8.b;
                                    f7 = 1.4f;
                                    bzcVar13.c = (((f14 / dzcVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    bzc bzcVar14 = dzcVar.S;
                                    float f15 = bzcVar14.c;
                                    float f16 = bzcVar7.b;
                                    bzcVar14.c = (((f16 / dzcVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            azc azcVar = new azc();
                                            float e = np8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * ol.M(180.0f)) + ol.M(265.0f);
                                            azcVar.a = f14;
                                            azcVar.b = f16;
                                            double d2 = e;
                                            azcVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            azcVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            azcVar.e = (random.nextFloat() * ol.M(1.1f)) + ol.M(0.8f);
                                            azcVar.f = np8.e(random, 0.35f, 0.7f);
                                            azcVar.g = random.nextFloat() * 360.0f;
                                            dzcVar.T.add(azcVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(dzcVar.R0)) {
                                        dzcVar.Y(czcVar, false);
                                        dzcVar.R0 = null;
                                    }
                                }
                                if (czcVar.Q || czcVar.k.a >= 0.3f) {
                                    bzcVar2 = bzcVar;
                                } else {
                                    czcVar.Q = true;
                                    bzcVar2 = bzcVar;
                                    bzcVar2.c -= f7;
                                    dzcVar.performHapticFeedback(3);
                                }
                                if (czcVar.Q && f6 < 0.5f && Math.abs(bzcVar2.a - 1.0f) < 0.004f && Math.abs(bzcVar2.c) < 0.02f) {
                                    czcVar.H = (byte) 2;
                                    bzcVar8.a(bzcVar8.b);
                                    bzcVar7.a(bzcVar7.b);
                                }
                                f2 = min;
                            } else {
                                bzc bzcVar15 = bzcVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = my6.z(min, czcVar.b0, czcVar.W, 1.0f);
                                    czcVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    ryc j5 = dzcVar.j(czcVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = ol.S1(czcVar.c0, 1.0f, ttb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = dzcVar.b0(czcVar);
                                    if (b0 == null) {
                                        bzcVar15.a((f17 - f19) * czcVar.Z);
                                        f2 = min;
                                        rycVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        rycVar = j5;
                                        float min2 = Math.min(ol.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), czcVar.X, czcVar.Y) * 0.28f);
                                        bzcVar8.a(ol.S1(czcVar.X, b0.centerX(), f19));
                                        bzcVar7.a(ol.S1(czcVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        bzcVar15.a(ol.S1(1.0f, f4, f19) * ttb.z(sin, 0.05f, 1.0f, ol.S1(czcVar.Z, (dzcVar.f(czcVar) * (b0.width() / f4)) / dzcVar.V(), f19)));
                                        bzcVar5.a(sin * 0.8f);
                                        float f20 = czcVar.a0;
                                        bzcVar4.a((dzc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        bzcVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        dzcVar.g(czcVar);
                                        if (rycVar != null) {
                                            rycVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new uyc(rycVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (bzcVar15.a < 0.03f) {
                                            dzcVar.g(czcVar);
                                        }
                                    }
                                    if (!czcVar.b()) {
                                        czcVar.R = true;
                                    } else if (czcVar.H == 0) {
                                        czcVar.R = false;
                                    }
                                    y = ulVar.y();
                                    if (y == null && y.l0) {
                                        k79 y2 = ulVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            czcVar.T = true;
                                        }
                                        boolean z6 = czcVar.S && !czcVar.T && czcVar.H == 2;
                                        if (czcVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            ulVar.x0();
                                            ulVar.v0 = false;
                                            czcVar.S = false;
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
                            if (!czcVar.b()) {
                            }
                            y = ulVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    ulVar = ulVar2;
                    bzcVar = bzcVar6;
                    if (czcVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = czcVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!czcVar.b()) {
                    }
                    y = ulVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                ulVar = ulVar2;
                bzcVar = bzcVar6;
                if (czcVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = czcVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!czcVar.b()) {
                }
                y = ulVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | dzcVar.Z(min);
            int size = dzcVar.T.size();
            while (true) {
                size--;
                arrayList = dzcVar.T;
                if (size < 0) {
                    break;
                }
                azc azcVar2 = (azc) arrayList.get(size);
                azcVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = azcVar2.c * exp;
                azcVar2.c = f21;
                float f22 = azcVar2.d * exp;
                azcVar2.d = f22;
                azcVar2.a = (f21 * min) + azcVar2.a;
                azcVar2.b = (f22 * min) + azcVar2.b;
                azcVar2.g = (min * 90.0f) + azcVar2.g;
                if (azcVar2.h >= azcVar2.f) {
                    dzcVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = dzcVar.n.size() - 1; size2 >= 0; size2--) {
                zyc zycVar2 = (zyc) dzcVar.n.get(size2);
                float f23 = zycVar2.c + min;
                zycVar2.c = f23;
                if (f23 > 0.42f) {
                    dzcVar.n.remove(size2);
                }
            }
            float f24 = dzcVar.V0;
            if (f24 < 1.0f) {
                dzcVar.V0 = my6.z(min, dzcVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                dzcVar.e();
                Z = true;
            }
            Iterator it3 = dzcVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((czc) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            bzc bzcVar16 = dzcVar.O;
            bzcVar16.b = ((dzcVar.n0 && dzcVar.p0 && bzcVar16.b > 0.0f) || z7 || dzcVar.g0) ? 1.0f : 0.0f;
            bzc bzcVar17 = dzcVar.P;
            boolean z8 = dzcVar.u0;
            bzcVar17.b = (z8 || z7 || dzcVar.g0) ? 1.0f : 0.0f;
            boolean z9 = dzcVar.g0;
            bzc bzcVar18 = dzcVar.d0;
            if (z9) {
                bzcVar18.a(Math.min(66.0f, (60.0f * min) + bzcVar18.a));
                bzc bzcVar19 = dzcVar.d0;
                if (bzcVar19.a >= 66.0f) {
                    dzcVar.g0 = false;
                    f = 0.0f;
                    bzcVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                bzcVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | bzcVar18.b(min);
            }
            boolean b3 = b | dzcVar.O.b(min) | dzcVar.P.b(min) | dzcVar.Q.b(min) | dzcVar.R.b(min) | dzcVar.S.b(min);
            dzcVar.c.setStickerImpact(dzcVar.Q.a);
            kxc kxcVar = dzcVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, dzcVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, dzcVar.S.a));
            int i4 = kxcVar.c0;
            if (i4 == 0) {
                yf4 yf4Var = new yf4();
                float[] fArr2 = new float[8];
                yf4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                kxcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                yf4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                kxcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = kxcVar.d0 * max * 10.0f;
            exc excVar = kxcVar.E;
            if (excVar.m0 != f25 || excVar.n0 != f26) {
                excVar.m0 = f25;
                excVar.n0 = f26;
                excVar.b(excVar.d0, excVar.g0);
            }
            dzcVar.b0 = dzcVar.c.getCardRotationX();
            dzcVar.c0 = dzcVar.c.getCardRotationY();
            ArrayList arrayList3 = dzcVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                ryc rycVar2 = (ryc) obj;
                czc czcVar2 = (czc) dzcVar.f.get(rycVar2.x0.address);
                if (czcVar2 != null) {
                    rycVar2.k(czcVar2.R, true, czcVar2.H == 0 ? f : 1.0f);
                }
            }
            dzcVar.invalidate();
            dzcVar.M.invalidate();
            dzcVar.N.invalidate();
            if (b3 || !dzcVar.n.isEmpty() || dzcVar.q0) {
                dzcVar.postOnAnimation(this);
            } else {
                dzcVar.N0 = j6;
            }
        }
    }
}
