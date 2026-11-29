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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xvc implements Runnable {
    public final /* synthetic */ cwc a;

    public xvc(cwc cwcVar) {
        this.a = cwcVar;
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
        awc awcVar;
        nm nmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        qvc qvcVar;
        float f5;
        q49 y;
        double d;
        float f6;
        float f7;
        awc awcVar2;
        float f8;
        float f9;
        boolean optBoolean;
        cwc cwcVar = this.a;
        if (cwcVar.b1 || !cwcVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = cwcVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        cwcVar.N0 = uptimeMillis;
        if (cwcVar.B()) {
            Iterator it = cwcVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                bwc bwcVar = (bwc) it.next();
                long j2 = j;
                boolean z3 = bwcVar.K;
                awc awcVar3 = bwcVar.m;
                awc awcVar4 = bwcVar.i;
                String str = bwcVar.a;
                awc awcVar5 = bwcVar.j;
                nm nmVar2 = bwcVar.c;
                awc awcVar6 = bwcVar.g;
                awc awcVar7 = bwcVar.f;
                awc awcVar8 = bwcVar.e;
                awc awcVar9 = bwcVar.h;
                Iterator it2 = it;
                if (!z3) {
                    bwcVar.K = true;
                    String string = cwcVar.b ? null : cwcVar.e.getString(str, null);
                    if (cwcVar.c1 != null) {
                        TL_wallet.cardSticker S = cwcVar.S(str);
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
                                cwcVar.L(bwcVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            cwcVar.L(bwcVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                nmVar = nmVar2;
                                awcVar = awcVar6;
                                try {
                                    awcVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    awcVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    bwcVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * cwcVar.Z0, ((float) jSONObject.getDouble("y")) * cwcVar.a1, awcVar9.b};
                                    awcVar8.a(fArr[0]);
                                    awcVar7.a(fArr[1]);
                                    awcVar9.a(fArr[2]);
                                    bwcVar.H = (byte) 2;
                                    long j3 = cwcVar.O0 + 1;
                                    cwcVar.O0 = j3;
                                    bwcVar.I = j3;
                                    awcVar3.a(1.0f);
                                    if (bwcVar.J == j2) {
                                        long j4 = cwcVar.S0 + 1;
                                        cwcVar.S0 = j4;
                                        bwcVar.J = j4;
                                    }
                                    if (str.equals(cwcVar.Q0)) {
                                        cwcVar.U0 = bwcVar;
                                        cwcVar.T0 = bwcVar;
                                        cwcVar.V0 = 1.0f;
                                        cwcVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (bwcVar.b()) {
                                bwcVar.a();
                            }
                            for (awc awcVar10 : bwcVar.s) {
                                z |= awcVar10.b(min);
                            }
                            b2 = bwcVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(awcVar8.a + bwcVar.n.a, awcVar7.a + bwcVar.o.a, awcVar8.b, awcVar7.b);
                                if (bwcVar.M || awcVar5.a >= 0.36f || t >= hm.L(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    bwcVar.M = true;
                                    ArrayList arrayList2 = cwcVar.n;
                                    float f10 = awcVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = awcVar7.b;
                                    yvc yvcVar = new yvc();
                                    yvcVar.a = f10;
                                    yvcVar.b = f11;
                                    arrayList2.add(yvcVar);
                                }
                                if (bwcVar.L || awcVar5.a >= 0.22f || t >= hm.L(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    bwcVar.L = true;
                                    awc awcVar11 = bwcVar.p;
                                    awcVar11.a(1.0f);
                                    awcVar11.b = 0.0f;
                                    awc awcVar12 = cwcVar.Q;
                                    boolean z4 = bwcVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    awcVar12.d = f8;
                                    awcVar12.e = f9;
                                    awcVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    awc awcVar13 = cwcVar.R;
                                    float f13 = awcVar13.c;
                                    float f14 = awcVar8.b;
                                    f7 = 1.4f;
                                    awcVar13.c = (((f14 / cwcVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    awc awcVar14 = cwcVar.S;
                                    float f15 = awcVar14.c;
                                    float f16 = awcVar7.b;
                                    awcVar14.c = (((f16 / cwcVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            zvc zvcVar = new zvc();
                                            float e = um8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * hm.L(180.0f)) + hm.L(265.0f);
                                            zvcVar.a = f14;
                                            zvcVar.b = f16;
                                            double d2 = e;
                                            zvcVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            zvcVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            zvcVar.e = (random.nextFloat() * hm.L(1.1f)) + hm.L(0.8f);
                                            zvcVar.f = um8.e(random, 0.35f, 0.7f);
                                            zvcVar.g = random.nextFloat() * 360.0f;
                                            cwcVar.T.add(zvcVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(cwcVar.R0)) {
                                        cwcVar.Y(bwcVar, false);
                                        cwcVar.R0 = null;
                                    }
                                }
                                if (bwcVar.Q || bwcVar.k.a >= 0.3f) {
                                    awcVar2 = awcVar;
                                } else {
                                    bwcVar.Q = true;
                                    awcVar2 = awcVar;
                                    awcVar2.c -= f7;
                                    cwcVar.performHapticFeedback(3);
                                }
                                if (bwcVar.Q && f6 < 0.5f && Math.abs(awcVar2.a - 1.0f) < 0.004f && Math.abs(awcVar2.c) < 0.02f) {
                                    bwcVar.H = (byte) 2;
                                    awcVar8.a(awcVar8.b);
                                    awcVar7.a(awcVar7.b);
                                }
                                f2 = min;
                            } else {
                                awc awcVar15 = awcVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = ow6.z(min, bwcVar.b0, bwcVar.W, 1.0f);
                                    bwcVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    qvc j5 = cwcVar.j(bwcVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = hm.R1(bwcVar.c0, 1.0f, yqb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = cwcVar.b0(bwcVar);
                                    if (b0 == null) {
                                        awcVar15.a((f17 - f19) * bwcVar.Z);
                                        f2 = min;
                                        qvcVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        qvcVar = j5;
                                        float min2 = Math.min(hm.L(90.0f), Utilities.t(b0.centerX(), b0.centerY(), bwcVar.X, bwcVar.Y) * 0.28f);
                                        awcVar8.a(hm.R1(bwcVar.X, b0.centerX(), f19));
                                        awcVar7.a(hm.R1(bwcVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        awcVar15.a(hm.R1(1.0f, f4, f19) * yqb.z(sin, 0.05f, 1.0f, hm.R1(bwcVar.Z, (cwcVar.f(bwcVar) * (b0.width() / f4)) / cwcVar.V(), f19)));
                                        awcVar5.a(sin * 0.8f);
                                        float f20 = bwcVar.a0;
                                        awcVar4.a((cwc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        awcVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        cwcVar.g(bwcVar);
                                        if (qvcVar != null) {
                                            qvcVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new tvc(qvcVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (awcVar15.a < 0.03f) {
                                            cwcVar.g(bwcVar);
                                        }
                                    }
                                    if (!bwcVar.b()) {
                                        bwcVar.R = true;
                                    } else if (bwcVar.H == 0) {
                                        bwcVar.R = false;
                                    }
                                    y = nmVar.y();
                                    if (y == null && y.l0) {
                                        q49 y2 = nmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            bwcVar.T = true;
                                        }
                                        boolean z6 = bwcVar.S && !bwcVar.T && bwcVar.H == 2;
                                        if (bwcVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            nmVar.x0();
                                            nmVar.v0 = false;
                                            bwcVar.S = false;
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
                            if (!bwcVar.b()) {
                            }
                            y = nmVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    nmVar = nmVar2;
                    awcVar = awcVar6;
                    if (bwcVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = bwcVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!bwcVar.b()) {
                    }
                    y = nmVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                nmVar = nmVar2;
                awcVar = awcVar6;
                if (bwcVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = bwcVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!bwcVar.b()) {
                }
                y = nmVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | cwcVar.Z(min);
            int size = cwcVar.T.size();
            while (true) {
                size--;
                arrayList = cwcVar.T;
                if (size < 0) {
                    break;
                }
                zvc zvcVar2 = (zvc) arrayList.get(size);
                zvcVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = zvcVar2.c * exp;
                zvcVar2.c = f21;
                float f22 = zvcVar2.d * exp;
                zvcVar2.d = f22;
                zvcVar2.a = (f21 * min) + zvcVar2.a;
                zvcVar2.b = (f22 * min) + zvcVar2.b;
                zvcVar2.g = (min * 90.0f) + zvcVar2.g;
                if (zvcVar2.h >= zvcVar2.f) {
                    cwcVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = cwcVar.n.size() - 1; size2 >= 0; size2--) {
                yvc yvcVar2 = (yvc) cwcVar.n.get(size2);
                float f23 = yvcVar2.c + min;
                yvcVar2.c = f23;
                if (f23 > 0.42f) {
                    cwcVar.n.remove(size2);
                }
            }
            float f24 = cwcVar.V0;
            if (f24 < 1.0f) {
                cwcVar.V0 = ow6.z(min, cwcVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                cwcVar.e();
                Z = true;
            }
            Iterator it3 = cwcVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((bwc) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            awc awcVar16 = cwcVar.O;
            awcVar16.b = ((cwcVar.n0 && cwcVar.p0 && awcVar16.b > 0.0f) || z7 || cwcVar.g0) ? 1.0f : 0.0f;
            awc awcVar17 = cwcVar.P;
            boolean z8 = cwcVar.u0;
            awcVar17.b = (z8 || z7 || cwcVar.g0) ? 1.0f : 0.0f;
            boolean z9 = cwcVar.g0;
            awc awcVar18 = cwcVar.d0;
            if (z9) {
                awcVar18.a(Math.min(66.0f, (60.0f * min) + awcVar18.a));
                awc awcVar19 = cwcVar.d0;
                if (awcVar19.a >= 66.0f) {
                    cwcVar.g0 = false;
                    f = 0.0f;
                    awcVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                awcVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | awcVar18.b(min);
            }
            boolean b3 = b | cwcVar.O.b(min) | cwcVar.P.b(min) | cwcVar.Q.b(min) | cwcVar.R.b(min) | cwcVar.S.b(min);
            cwcVar.c.setStickerImpact(cwcVar.Q.a);
            kuc kucVar = cwcVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, cwcVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, cwcVar.S.a));
            int i4 = kucVar.c0;
            if (i4 == 0) {
                q0c q0cVar = new q0c();
                float[] fArr2 = new float[8];
                q0cVar.a(1000, 600, 0.0f, 5.0f, false, fArr2);
                kucVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                q0cVar.a(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                kucVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = kucVar.d0 * max * 10.0f;
            euc eucVar = kucVar.E;
            if (eucVar.m0 != f25 || eucVar.n0 != f26) {
                eucVar.m0 = f25;
                eucVar.n0 = f26;
                eucVar.b(eucVar.d0, eucVar.g0);
            }
            cwcVar.b0 = cwcVar.c.getCardRotationX();
            cwcVar.c0 = cwcVar.c.getCardRotationY();
            ArrayList arrayList3 = cwcVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                qvc qvcVar2 = (qvc) obj;
                bwc bwcVar2 = (bwc) cwcVar.f.get(qvcVar2.x0.address);
                if (bwcVar2 != null) {
                    qvcVar2.k(bwcVar2.R, true, bwcVar2.H == 0 ? f : 1.0f);
                }
            }
            cwcVar.invalidate();
            cwcVar.M.invalidate();
            cwcVar.N.invalidate();
            if (b3 || !cwcVar.n.isEmpty() || cwcVar.q0) {
                cwcVar.postOnAnimation(this);
            } else {
                cwcVar.N0 = j6;
            }
        }
    }
}
