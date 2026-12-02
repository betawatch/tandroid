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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class zyc implements Runnable {
    public final /* synthetic */ ezc a;

    public zyc(ezc ezcVar) {
        this.a = ezcVar;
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
        czc czcVar;
        ul ulVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        syc sycVar;
        float f5;
        l79 y;
        double d;
        float f6;
        float f7;
        czc czcVar2;
        float f8;
        float f9;
        boolean optBoolean;
        ezc ezcVar = this.a;
        if (ezcVar.b1 || !ezcVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = ezcVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        ezcVar.N0 = uptimeMillis;
        if (ezcVar.B()) {
            Iterator it = ezcVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                dzc dzcVar = (dzc) it.next();
                long j2 = j;
                boolean z3 = dzcVar.K;
                czc czcVar3 = dzcVar.m;
                czc czcVar4 = dzcVar.i;
                String str = dzcVar.a;
                czc czcVar5 = dzcVar.j;
                ul ulVar2 = dzcVar.c;
                czc czcVar6 = dzcVar.g;
                czc czcVar7 = dzcVar.f;
                czc czcVar8 = dzcVar.e;
                czc czcVar9 = dzcVar.h;
                Iterator it2 = it;
                if (!z3) {
                    dzcVar.K = true;
                    String string = ezcVar.b ? null : ezcVar.e.getString(str, null);
                    if (ezcVar.c1 != null) {
                        TL_wallet.cardSticker S = ezcVar.S(str);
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
                                ezcVar.L(dzcVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            ezcVar.L(dzcVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                ulVar = ulVar2;
                                czcVar = czcVar6;
                                try {
                                    czcVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    czcVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    dzcVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * ezcVar.Z0, ((float) jSONObject.getDouble("y")) * ezcVar.a1, czcVar9.b};
                                    czcVar8.a(fArr[0]);
                                    czcVar7.a(fArr[1]);
                                    czcVar9.a(fArr[2]);
                                    dzcVar.H = (byte) 2;
                                    long j3 = ezcVar.O0 + 1;
                                    ezcVar.O0 = j3;
                                    dzcVar.I = j3;
                                    czcVar3.a(1.0f);
                                    if (dzcVar.J == j2) {
                                        long j4 = ezcVar.S0 + 1;
                                        ezcVar.S0 = j4;
                                        dzcVar.J = j4;
                                    }
                                    if (str.equals(ezcVar.Q0)) {
                                        ezcVar.U0 = dzcVar;
                                        ezcVar.T0 = dzcVar;
                                        ezcVar.V0 = 1.0f;
                                        ezcVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (dzcVar.b()) {
                                dzcVar.a();
                            }
                            for (czc czcVar10 : dzcVar.s) {
                                z |= czcVar10.b(min);
                            }
                            b2 = dzcVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(czcVar8.a + dzcVar.n.a, czcVar7.a + dzcVar.o.a, czcVar8.b, czcVar7.b);
                                if (dzcVar.M || czcVar5.a >= 0.36f || t >= ol.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    dzcVar.M = true;
                                    ArrayList arrayList2 = ezcVar.n;
                                    float f10 = czcVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = czcVar7.b;
                                    azc azcVar = new azc();
                                    azcVar.a = f10;
                                    azcVar.b = f11;
                                    arrayList2.add(azcVar);
                                }
                                if (dzcVar.L || czcVar5.a >= 0.22f || t >= ol.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    dzcVar.L = true;
                                    czc czcVar11 = dzcVar.p;
                                    czcVar11.a(1.0f);
                                    czcVar11.b = 0.0f;
                                    czc czcVar12 = ezcVar.Q;
                                    boolean z4 = dzcVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    czcVar12.d = f8;
                                    czcVar12.e = f9;
                                    czcVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    czc czcVar13 = ezcVar.R;
                                    float f13 = czcVar13.c;
                                    float f14 = czcVar8.b;
                                    f7 = 1.4f;
                                    czcVar13.c = (((f14 / ezcVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    czc czcVar14 = ezcVar.S;
                                    float f15 = czcVar14.c;
                                    float f16 = czcVar7.b;
                                    czcVar14.c = (((f16 / ezcVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            bzc bzcVar = new bzc();
                                            float e = op8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * ol.M(180.0f)) + ol.M(265.0f);
                                            bzcVar.a = f14;
                                            bzcVar.b = f16;
                                            double d2 = e;
                                            bzcVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            bzcVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            bzcVar.e = (random.nextFloat() * ol.M(1.1f)) + ol.M(0.8f);
                                            bzcVar.f = op8.e(random, 0.35f, 0.7f);
                                            bzcVar.g = random.nextFloat() * 360.0f;
                                            ezcVar.T.add(bzcVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(ezcVar.R0)) {
                                        ezcVar.Y(dzcVar, false);
                                        ezcVar.R0 = null;
                                    }
                                }
                                if (dzcVar.Q || dzcVar.k.a >= 0.3f) {
                                    czcVar2 = czcVar;
                                } else {
                                    dzcVar.Q = true;
                                    czcVar2 = czcVar;
                                    czcVar2.c -= f7;
                                    ezcVar.performHapticFeedback(3);
                                }
                                if (dzcVar.Q && f6 < 0.5f && Math.abs(czcVar2.a - 1.0f) < 0.004f && Math.abs(czcVar2.c) < 0.02f) {
                                    dzcVar.H = (byte) 2;
                                    czcVar8.a(czcVar8.b);
                                    czcVar7.a(czcVar7.b);
                                }
                                f2 = min;
                            } else {
                                czc czcVar15 = czcVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = ny6.z(min, dzcVar.b0, dzcVar.W, 1.0f);
                                    dzcVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    syc j5 = ezcVar.j(dzcVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = ol.S1(dzcVar.c0, 1.0f, utb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = ezcVar.b0(dzcVar);
                                    if (b0 == null) {
                                        czcVar15.a((f17 - f19) * dzcVar.Z);
                                        f2 = min;
                                        sycVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        sycVar = j5;
                                        float min2 = Math.min(ol.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), dzcVar.X, dzcVar.Y) * 0.28f);
                                        czcVar8.a(ol.S1(dzcVar.X, b0.centerX(), f19));
                                        czcVar7.a(ol.S1(dzcVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        czcVar15.a(ol.S1(1.0f, f4, f19) * utb.z(sin, 0.05f, 1.0f, ol.S1(dzcVar.Z, (ezcVar.f(dzcVar) * (b0.width() / f4)) / ezcVar.V(), f19)));
                                        czcVar5.a(sin * 0.8f);
                                        float f20 = dzcVar.a0;
                                        czcVar4.a((ezc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        czcVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        ezcVar.g(dzcVar);
                                        if (sycVar != null) {
                                            sycVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new vyc(sycVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (czcVar15.a < 0.03f) {
                                            ezcVar.g(dzcVar);
                                        }
                                    }
                                    if (!dzcVar.b()) {
                                        dzcVar.R = true;
                                    } else if (dzcVar.H == 0) {
                                        dzcVar.R = false;
                                    }
                                    y = ulVar.y();
                                    if (y == null && y.l0) {
                                        l79 y2 = ulVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            dzcVar.T = true;
                                        }
                                        boolean z6 = dzcVar.S && !dzcVar.T && dzcVar.H == 2;
                                        if (dzcVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            ulVar.x0();
                                            ulVar.v0 = false;
                                            dzcVar.S = false;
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
                            if (!dzcVar.b()) {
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
                    czcVar = czcVar6;
                    if (dzcVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = dzcVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!dzcVar.b()) {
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
                czcVar = czcVar6;
                if (dzcVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = dzcVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!dzcVar.b()) {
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
            boolean Z = z2 | ezcVar.Z(min);
            int size = ezcVar.T.size();
            while (true) {
                size--;
                arrayList = ezcVar.T;
                if (size < 0) {
                    break;
                }
                bzc bzcVar2 = (bzc) arrayList.get(size);
                bzcVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = bzcVar2.c * exp;
                bzcVar2.c = f21;
                float f22 = bzcVar2.d * exp;
                bzcVar2.d = f22;
                bzcVar2.a = (f21 * min) + bzcVar2.a;
                bzcVar2.b = (f22 * min) + bzcVar2.b;
                bzcVar2.g = (min * 90.0f) + bzcVar2.g;
                if (bzcVar2.h >= bzcVar2.f) {
                    ezcVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = ezcVar.n.size() - 1; size2 >= 0; size2--) {
                azc azcVar2 = (azc) ezcVar.n.get(size2);
                float f23 = azcVar2.c + min;
                azcVar2.c = f23;
                if (f23 > 0.42f) {
                    ezcVar.n.remove(size2);
                }
            }
            float f24 = ezcVar.V0;
            if (f24 < 1.0f) {
                ezcVar.V0 = ny6.z(min, ezcVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                ezcVar.e();
                Z = true;
            }
            Iterator it3 = ezcVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((dzc) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            czc czcVar16 = ezcVar.O;
            czcVar16.b = ((ezcVar.n0 && ezcVar.p0 && czcVar16.b > 0.0f) || z7 || ezcVar.g0) ? 1.0f : 0.0f;
            czc czcVar17 = ezcVar.P;
            boolean z8 = ezcVar.u0;
            czcVar17.b = (z8 || z7 || ezcVar.g0) ? 1.0f : 0.0f;
            boolean z9 = ezcVar.g0;
            czc czcVar18 = ezcVar.d0;
            if (z9) {
                czcVar18.a(Math.min(66.0f, (60.0f * min) + czcVar18.a));
                czc czcVar19 = ezcVar.d0;
                if (czcVar19.a >= 66.0f) {
                    ezcVar.g0 = false;
                    f = 0.0f;
                    czcVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                czcVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | czcVar18.b(min);
            }
            boolean b3 = b | ezcVar.O.b(min) | ezcVar.P.b(min) | ezcVar.Q.b(min) | ezcVar.R.b(min) | ezcVar.S.b(min);
            ezcVar.c.setStickerImpact(ezcVar.Q.a);
            lxc lxcVar = ezcVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, ezcVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, ezcVar.S.a));
            int i4 = lxcVar.c0;
            if (i4 == 0) {
                zf4 zf4Var = new zf4();
                float[] fArr2 = new float[8];
                zf4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                lxcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                zf4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                lxcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = lxcVar.d0 * max * 10.0f;
            fxc fxcVar = lxcVar.E;
            if (fxcVar.m0 != f25 || fxcVar.n0 != f26) {
                fxcVar.m0 = f25;
                fxcVar.n0 = f26;
                fxcVar.b(fxcVar.d0, fxcVar.g0);
            }
            ezcVar.b0 = ezcVar.c.getCardRotationX();
            ezcVar.c0 = ezcVar.c.getCardRotationY();
            ArrayList arrayList3 = ezcVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                syc sycVar2 = (syc) obj;
                dzc dzcVar2 = (dzc) ezcVar.f.get(sycVar2.x0.address);
                if (dzcVar2 != null) {
                    sycVar2.k(dzcVar2.R, true, dzcVar2.H == 0 ? f : 1.0f);
                }
            }
            ezcVar.invalidate();
            ezcVar.M.invalidate();
            ezcVar.N.invalidate();
            if (b3 || !ezcVar.n.isEmpty() || ezcVar.q0) {
                ezcVar.postOnAnimation(this);
            } else {
                ezcVar.N0 = j6;
            }
        }
    }
}
