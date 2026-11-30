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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ywc implements Runnable {
    public final /* synthetic */ dxc a;

    public ywc(dxc dxcVar) {
        this.a = dxcVar;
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
        bxc bxcVar;
        nl nlVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        rwc rwcVar;
        float f5;
        p59 y;
        double d;
        float f6;
        float f7;
        bxc bxcVar2;
        float f8;
        float f9;
        boolean optBoolean;
        dxc dxcVar = this.a;
        if (dxcVar.b1 || !dxcVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = dxcVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        dxcVar.N0 = uptimeMillis;
        if (dxcVar.B()) {
            Iterator it = dxcVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                cxc cxcVar = (cxc) it.next();
                long j2 = j;
                boolean z3 = cxcVar.K;
                bxc bxcVar3 = cxcVar.m;
                bxc bxcVar4 = cxcVar.i;
                String str = cxcVar.a;
                bxc bxcVar5 = cxcVar.j;
                nl nlVar2 = cxcVar.c;
                bxc bxcVar6 = cxcVar.g;
                bxc bxcVar7 = cxcVar.f;
                bxc bxcVar8 = cxcVar.e;
                bxc bxcVar9 = cxcVar.h;
                Iterator it2 = it;
                if (!z3) {
                    cxcVar.K = true;
                    String string = dxcVar.b ? null : dxcVar.e.getString(str, null);
                    if (dxcVar.c1 != null) {
                        TL_wallet.cardSticker S = dxcVar.S(str);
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
                                dxcVar.L(cxcVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            dxcVar.L(cxcVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                nlVar = nlVar2;
                                bxcVar = bxcVar6;
                                try {
                                    bxcVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    bxcVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    cxcVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * dxcVar.Z0, ((float) jSONObject.getDouble("y")) * dxcVar.a1, bxcVar9.b};
                                    bxcVar8.a(fArr[0]);
                                    bxcVar7.a(fArr[1]);
                                    bxcVar9.a(fArr[2]);
                                    cxcVar.H = (byte) 2;
                                    long j3 = dxcVar.O0 + 1;
                                    dxcVar.O0 = j3;
                                    cxcVar.I = j3;
                                    bxcVar3.a(1.0f);
                                    if (cxcVar.J == j2) {
                                        long j4 = dxcVar.S0 + 1;
                                        dxcVar.S0 = j4;
                                        cxcVar.J = j4;
                                    }
                                    if (str.equals(dxcVar.Q0)) {
                                        dxcVar.U0 = cxcVar;
                                        dxcVar.T0 = cxcVar;
                                        dxcVar.V0 = 1.0f;
                                        dxcVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (cxcVar.b()) {
                                cxcVar.a();
                            }
                            for (bxc bxcVar10 : cxcVar.s) {
                                z |= bxcVar10.b(min);
                            }
                            b2 = cxcVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(bxcVar8.a + cxcVar.n.a, bxcVar7.a + cxcVar.o.a, bxcVar8.b, bxcVar7.b);
                                if (cxcVar.M || bxcVar5.a >= 0.36f || t >= hl.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    cxcVar.M = true;
                                    ArrayList arrayList2 = dxcVar.n;
                                    float f10 = bxcVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = bxcVar7.b;
                                    zwc zwcVar = new zwc();
                                    zwcVar.a = f10;
                                    zwcVar.b = f11;
                                    arrayList2.add(zwcVar);
                                }
                                if (cxcVar.L || bxcVar5.a >= 0.22f || t >= hl.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    cxcVar.L = true;
                                    bxc bxcVar11 = cxcVar.p;
                                    bxcVar11.a(1.0f);
                                    bxcVar11.b = 0.0f;
                                    bxc bxcVar12 = dxcVar.Q;
                                    boolean z4 = cxcVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    bxcVar12.d = f8;
                                    bxcVar12.e = f9;
                                    bxcVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    bxc bxcVar13 = dxcVar.R;
                                    float f13 = bxcVar13.c;
                                    float f14 = bxcVar8.b;
                                    f7 = 1.4f;
                                    bxcVar13.c = (((f14 / dxcVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    bxc bxcVar14 = dxcVar.S;
                                    float f15 = bxcVar14.c;
                                    float f16 = bxcVar7.b;
                                    bxcVar14.c = (((f16 / dxcVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            axc axcVar = new axc();
                                            float e = tn8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * hl.M(180.0f)) + hl.M(265.0f);
                                            axcVar.a = f14;
                                            axcVar.b = f16;
                                            double d2 = e;
                                            axcVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            axcVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            axcVar.e = (random.nextFloat() * hl.M(1.1f)) + hl.M(0.8f);
                                            axcVar.f = tn8.e(random, 0.35f, 0.7f);
                                            axcVar.g = random.nextFloat() * 360.0f;
                                            dxcVar.T.add(axcVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(dxcVar.R0)) {
                                        dxcVar.Y(cxcVar, false);
                                        dxcVar.R0 = null;
                                    }
                                }
                                if (cxcVar.Q || cxcVar.k.a >= 0.3f) {
                                    bxcVar2 = bxcVar;
                                } else {
                                    cxcVar.Q = true;
                                    bxcVar2 = bxcVar;
                                    bxcVar2.c -= f7;
                                    dxcVar.performHapticFeedback(3);
                                }
                                if (cxcVar.Q && f6 < 0.5f && Math.abs(bxcVar2.a - 1.0f) < 0.004f && Math.abs(bxcVar2.c) < 0.02f) {
                                    cxcVar.H = (byte) 2;
                                    bxcVar8.a(bxcVar8.b);
                                    bxcVar7.a(bxcVar7.b);
                                }
                                f2 = min;
                            } else {
                                bxc bxcVar15 = bxcVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float A = uv6.A(min, cxcVar.b0, cxcVar.W, 1.0f);
                                    cxcVar.W = A;
                                    float f18 = 1.0f - A;
                                    float f19 = 1.0f - (f18 * f18);
                                    rwc j5 = dxcVar.j(cxcVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f17 = 1.0f;
                                        f4 = hl.S1(cxcVar.c0, 1.0f, irb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = dxcVar.b0(cxcVar);
                                    if (b0 == null) {
                                        bxcVar15.a((f17 - f19) * cxcVar.Z);
                                        f2 = min;
                                        rwcVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        rwcVar = j5;
                                        float min2 = Math.min(hl.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), cxcVar.X, cxcVar.Y) * 0.28f);
                                        bxcVar8.a(hl.S1(cxcVar.X, b0.centerX(), f19));
                                        bxcVar7.a(hl.S1(cxcVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        bxcVar15.a(hl.S1(1.0f, f4, f19) * irb.A(sin, 0.05f, 1.0f, hl.S1(cxcVar.Z, (dxcVar.f(cxcVar) * (b0.width() / f4)) / dxcVar.V(), f19)));
                                        bxcVar5.a(sin * 0.8f);
                                        float f20 = cxcVar.a0;
                                        bxcVar4.a((dxc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        bxcVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        dxcVar.g(cxcVar);
                                        if (rwcVar != null) {
                                            rwcVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new uwc(rwcVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (bxcVar15.a < 0.03f) {
                                            dxcVar.g(cxcVar);
                                        }
                                    }
                                    if (!cxcVar.b()) {
                                        cxcVar.R = true;
                                    } else if (cxcVar.H == 0) {
                                        cxcVar.R = false;
                                    }
                                    y = nlVar.y();
                                    if (y == null && y.l0) {
                                        p59 y2 = nlVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            cxcVar.T = true;
                                        }
                                        boolean z5 = cxcVar.S && !cxcVar.T && cxcVar.H == 2;
                                        if (cxcVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            nlVar.x0();
                                            nlVar.v0 = false;
                                            cxcVar.S = false;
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
                            if (!cxcVar.b()) {
                            }
                            y = nlVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    nlVar = nlVar2;
                    bxcVar = bxcVar6;
                    if (cxcVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = cxcVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!cxcVar.b()) {
                    }
                    y = nlVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                nlVar = nlVar2;
                bxcVar = bxcVar6;
                if (cxcVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = cxcVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!cxcVar.b()) {
                }
                y = nlVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | dxcVar.Z(min);
            int size = dxcVar.T.size();
            while (true) {
                size--;
                arrayList = dxcVar.T;
                if (size < 0) {
                    break;
                }
                axc axcVar2 = (axc) arrayList.get(size);
                axcVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = axcVar2.c * exp;
                axcVar2.c = f21;
                float f22 = axcVar2.d * exp;
                axcVar2.d = f22;
                axcVar2.a = (f21 * min) + axcVar2.a;
                axcVar2.b = (f22 * min) + axcVar2.b;
                axcVar2.g = (min * 90.0f) + axcVar2.g;
                if (axcVar2.h >= axcVar2.f) {
                    dxcVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = dxcVar.n.size() - 1; size2 >= 0; size2--) {
                zwc zwcVar2 = (zwc) dxcVar.n.get(size2);
                float f23 = zwcVar2.c + min;
                zwcVar2.c = f23;
                if (f23 > 0.42f) {
                    dxcVar.n.remove(size2);
                }
            }
            float f24 = dxcVar.V0;
            if (f24 < 1.0f) {
                dxcVar.V0 = uv6.A(min, dxcVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                dxcVar.e();
                Z = true;
            }
            Iterator it3 = dxcVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((cxc) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            bxc bxcVar16 = dxcVar.O;
            bxcVar16.b = ((dxcVar.n0 && dxcVar.p0 && bxcVar16.b > 0.0f) || z6 || dxcVar.g0) ? 1.0f : 0.0f;
            bxc bxcVar17 = dxcVar.P;
            boolean z7 = dxcVar.u0;
            bxcVar17.b = (z7 || z6 || dxcVar.g0) ? 1.0f : 0.0f;
            boolean z8 = dxcVar.g0;
            bxc bxcVar18 = dxcVar.d0;
            if (z8) {
                bxcVar18.a(Math.min(66.0f, (60.0f * min) + bxcVar18.a));
                bxc bxcVar19 = dxcVar.d0;
                if (bxcVar19.a >= 66.0f) {
                    dxcVar.g0 = false;
                    f = 0.0f;
                    bxcVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                bxcVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | bxcVar18.b(min);
            }
            boolean b3 = b | dxcVar.O.b(min) | dxcVar.P.b(min) | dxcVar.Q.b(min) | dxcVar.R.b(min) | dxcVar.S.b(min);
            dxcVar.c.setStickerImpact(dxcVar.Q.a);
            lvc lvcVar = dxcVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, dxcVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, dxcVar.S.a));
            int i4 = lvcVar.c0;
            if (i4 == 0) {
                ie4 ie4Var = new ie4();
                float[] fArr2 = new float[8];
                ie4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                lvcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                ie4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                lvcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = lvcVar.d0 * max * 10.0f;
            fvc fvcVar = lvcVar.E;
            if (fvcVar.m0 != f25 || fvcVar.n0 != f26) {
                fvcVar.m0 = f25;
                fvcVar.n0 = f26;
                fvcVar.b(fvcVar.d0, fvcVar.g0);
            }
            dxcVar.b0 = dxcVar.c.getCardRotationX();
            dxcVar.c0 = dxcVar.c.getCardRotationY();
            ArrayList arrayList3 = dxcVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                rwc rwcVar2 = (rwc) obj;
                cxc cxcVar2 = (cxc) dxcVar.f.get(rwcVar2.x0.address);
                if (cxcVar2 != null) {
                    rwcVar2.k(cxcVar2.R, true, cxcVar2.H == 0 ? f : 1.0f);
                }
            }
            dxcVar.invalidate();
            dxcVar.M.invalidate();
            dxcVar.N.invalidate();
            if (b3 || !dxcVar.n.isEmpty() || dxcVar.q0) {
                dxcVar.postOnAnimation(this);
            } else {
                dxcVar.N0 = j6;
            }
        }
    }
}
