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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class z2d implements Runnable {
    public final /* synthetic */ e3d a;

    public z2d(e3d e3dVar) {
        this.a = e3dVar;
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
        c3d c3dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        s2d s2dVar;
        float f5;
        ab9 y;
        double d;
        float f6;
        float f7;
        c3d c3dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        e3d e3dVar = this.a;
        if (e3dVar.b1 || !e3dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = e3dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        e3dVar.N0 = uptimeMillis;
        if (e3dVar.B()) {
            Iterator it = e3dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                d3d d3dVar = (d3d) it.next();
                long j2 = j;
                boolean z3 = d3dVar.K;
                c3d c3dVar3 = d3dVar.m;
                c3d c3dVar4 = d3dVar.i;
                String str = d3dVar.a;
                c3d c3dVar5 = d3dVar.j;
                hm hmVar2 = d3dVar.c;
                c3d c3dVar6 = d3dVar.g;
                c3d c3dVar7 = d3dVar.f;
                c3d c3dVar8 = d3dVar.e;
                c3d c3dVar9 = d3dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    d3dVar.K = true;
                    String string = e3dVar.b ? null : e3dVar.e.getString(str, null);
                    if (e3dVar.c1 != null) {
                        TL_wallet.cardSticker S = e3dVar.S(str);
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
                                e3dVar.L(d3dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            e3dVar.L(d3dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                c3dVar = c3dVar6;
                                try {
                                    c3dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    c3dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    d3dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * e3dVar.Z0, ((float) jSONObject.getDouble("y")) * e3dVar.a1, c3dVar9.b};
                                    c3dVar8.a(fArr[0]);
                                    c3dVar7.a(fArr[1]);
                                    c3dVar9.a(fArr[2]);
                                    d3dVar.H = (byte) 2;
                                    long j3 = e3dVar.O0 + 1;
                                    e3dVar.O0 = j3;
                                    d3dVar.I = j3;
                                    c3dVar3.a(1.0f);
                                    if (d3dVar.J == j2) {
                                        long j4 = e3dVar.S0 + 1;
                                        e3dVar.S0 = j4;
                                        d3dVar.J = j4;
                                    }
                                    if (str.equals(e3dVar.Q0)) {
                                        e3dVar.U0 = d3dVar;
                                        e3dVar.T0 = d3dVar;
                                        e3dVar.V0 = 1.0f;
                                        e3dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (d3dVar.b()) {
                                d3dVar.a();
                            }
                            for (c3d c3dVar10 : d3dVar.s) {
                                z |= c3dVar10.b(min);
                            }
                            b2 = d3dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(c3dVar8.a + d3dVar.n.a, c3dVar7.a + d3dVar.o.a, c3dVar8.b, c3dVar7.b);
                                if (d3dVar.M || c3dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    d3dVar.M = true;
                                    ArrayList arrayList2 = e3dVar.n;
                                    float f10 = c3dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = c3dVar7.b;
                                    a3d a3dVar = new a3d();
                                    a3dVar.a = f10;
                                    a3dVar.b = f11;
                                    arrayList2.add(a3dVar);
                                }
                                if (d3dVar.L || c3dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    d3dVar.L = true;
                                    c3d c3dVar11 = d3dVar.p;
                                    c3dVar11.a(1.0f);
                                    c3dVar11.b = 0.0f;
                                    c3d c3dVar12 = e3dVar.Q;
                                    boolean z4 = d3dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    c3dVar12.d = f8;
                                    c3dVar12.e = f9;
                                    c3dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    c3d c3dVar13 = e3dVar.R;
                                    float f13 = c3dVar13.c;
                                    float f14 = c3dVar8.b;
                                    f7 = 1.4f;
                                    c3dVar13.c = (((f14 / e3dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    c3d c3dVar14 = e3dVar.S;
                                    float f15 = c3dVar14.c;
                                    float f16 = c3dVar7.b;
                                    c3dVar14.c = (((f16 / e3dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            b3d b3dVar = new b3d();
                                            float e = zs8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            b3dVar.a = f14;
                                            b3dVar.b = f16;
                                            double d2 = e;
                                            b3dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            b3dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            b3dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            b3dVar.f = zs8.e(random, 0.35f, 0.7f);
                                            b3dVar.g = random.nextFloat() * 360.0f;
                                            e3dVar.T.add(b3dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(e3dVar.R0)) {
                                        e3dVar.Y(d3dVar, false);
                                        e3dVar.R0 = null;
                                    }
                                }
                                if (d3dVar.Q || d3dVar.k.a >= 0.3f) {
                                    c3dVar2 = c3dVar;
                                } else {
                                    d3dVar.Q = true;
                                    c3dVar2 = c3dVar;
                                    c3dVar2.c -= f7;
                                    e3dVar.performHapticFeedback(3);
                                }
                                if (d3dVar.Q && f6 < 0.5f && Math.abs(c3dVar2.a - 1.0f) < 0.004f && Math.abs(c3dVar2.c) < 0.02f) {
                                    d3dVar.H = (byte) 2;
                                    c3dVar8.a(c3dVar8.b);
                                    c3dVar7.a(c3dVar7.b);
                                }
                                f2 = min;
                            } else {
                                c3d c3dVar15 = c3dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float w = a37.w(min, d3dVar.b0, d3dVar.W, 1.0f);
                                    d3dVar.W = w;
                                    float f18 = 1.0f - w;
                                    float f19 = 1.0f - (f18 * f18);
                                    s2d j5 = e3dVar.j(d3dVar);
                                    float l = Utilities.l(w / 0.5f);
                                    if (j5 != null) {
                                        f3 = w;
                                        f17 = 1.0f;
                                        f4 = bm.U1(d3dVar.c0, 1.0f, c4c.z(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = w;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = e3dVar.b0(d3dVar);
                                    if (b0 == null) {
                                        c3dVar15.a((f17 - f19) * d3dVar.Z);
                                        f2 = min;
                                        s2dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        s2dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), d3dVar.X, d3dVar.Y) * 0.28f);
                                        c3dVar8.a(bm.U1(d3dVar.X, b0.centerX(), f19));
                                        c3dVar7.a(bm.U1(d3dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        c3dVar15.a(bm.U1(1.0f, f4, f19) * c4c.f(sin, 0.05f, 1.0f, bm.U1(d3dVar.Z, (e3dVar.f(d3dVar) * (b0.width() / f4)) / e3dVar.V(), f19)));
                                        c3dVar5.a(sin * 0.8f);
                                        float f20 = d3dVar.a0;
                                        c3dVar4.a((e3d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        c3dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        e3dVar.g(d3dVar);
                                        if (s2dVar != null) {
                                            s2dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new v2d(s2dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (c3dVar15.a < 0.03f) {
                                            e3dVar.g(d3dVar);
                                        }
                                    }
                                    if (!d3dVar.b()) {
                                        d3dVar.R = true;
                                    } else if (d3dVar.H == 0) {
                                        d3dVar.R = false;
                                    }
                                    y = hmVar.y();
                                    if (y == null && y.l0) {
                                        ab9 y2 = hmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            d3dVar.T = true;
                                        }
                                        boolean z5 = d3dVar.S && !d3dVar.T && d3dVar.H == 2;
                                        if (d3dVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            hmVar.x0();
                                            hmVar.v0 = false;
                                            d3dVar.S = false;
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
                            if (!d3dVar.b()) {
                            }
                            y = hmVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    hmVar = hmVar2;
                    c3dVar = c3dVar6;
                    if (d3dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = d3dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!d3dVar.b()) {
                    }
                    y = hmVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                hmVar = hmVar2;
                c3dVar = c3dVar6;
                if (d3dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = d3dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!d3dVar.b()) {
                }
                y = hmVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | e3dVar.Z(min);
            int size = e3dVar.T.size();
            while (true) {
                size--;
                arrayList = e3dVar.T;
                if (size < 0) {
                    break;
                }
                b3d b3dVar2 = (b3d) arrayList.get(size);
                b3dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = b3dVar2.c * exp;
                b3dVar2.c = f21;
                float f22 = b3dVar2.d * exp;
                b3dVar2.d = f22;
                b3dVar2.a = (f21 * min) + b3dVar2.a;
                b3dVar2.b = (f22 * min) + b3dVar2.b;
                b3dVar2.g = (min * 90.0f) + b3dVar2.g;
                if (b3dVar2.h >= b3dVar2.f) {
                    e3dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = e3dVar.n.size() - 1; size2 >= 0; size2--) {
                a3d a3dVar2 = (a3d) e3dVar.n.get(size2);
                float f23 = a3dVar2.c + min;
                a3dVar2.c = f23;
                if (f23 > 0.42f) {
                    e3dVar.n.remove(size2);
                }
            }
            float f24 = e3dVar.V0;
            if (f24 < 1.0f) {
                e3dVar.V0 = a37.w(min, e3dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                e3dVar.e();
                Z = true;
            }
            Iterator it3 = e3dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((d3d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            c3d c3dVar16 = e3dVar.O;
            c3dVar16.b = ((e3dVar.n0 && e3dVar.p0 && c3dVar16.b > 0.0f) || z6 || e3dVar.g0) ? 1.0f : 0.0f;
            c3d c3dVar17 = e3dVar.P;
            boolean z7 = e3dVar.u0;
            c3dVar17.b = (z7 || z6 || e3dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = e3dVar.g0;
            c3d c3dVar18 = e3dVar.d0;
            if (z8) {
                c3dVar18.a(Math.min(66.0f, (60.0f * min) + c3dVar18.a));
                c3d c3dVar19 = e3dVar.d0;
                if (c3dVar19.a >= 66.0f) {
                    e3dVar.g0 = false;
                    f = 0.0f;
                    c3dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                c3dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | c3dVar18.b(min);
            }
            boolean b3 = b | e3dVar.O.b(min) | e3dVar.P.b(min) | e3dVar.Q.b(min) | e3dVar.R.b(min) | e3dVar.S.b(min);
            e3dVar.c.setStickerImpact(e3dVar.Q.a);
            l1d l1dVar = e3dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, e3dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, e3dVar.S.a));
            int i4 = l1dVar.c0;
            if (i4 == 0) {
                eh4 eh4Var = new eh4();
                float[] fArr2 = new float[8];
                eh4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                l1dVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                eh4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                l1dVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = l1dVar.d0 * max * 10.0f;
            f1d f1dVar = l1dVar.E;
            if (f1dVar.m0 != f25 || f1dVar.n0 != f26) {
                f1dVar.m0 = f25;
                f1dVar.n0 = f26;
                f1dVar.b(f1dVar.d0, f1dVar.g0);
            }
            e3dVar.b0 = e3dVar.c.getCardRotationX();
            e3dVar.c0 = e3dVar.c.getCardRotationY();
            ArrayList arrayList3 = e3dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                s2d s2dVar2 = (s2d) obj;
                d3d d3dVar2 = (d3d) e3dVar.f.get(s2dVar2.y0.address);
                if (d3dVar2 != null) {
                    s2dVar2.k(d3dVar2.R, true, d3dVar2.H == 0 ? f : 1.0f);
                }
            }
            e3dVar.invalidate();
            e3dVar.M.invalidate();
            e3dVar.N.invalidate();
            if (b3 || !e3dVar.n.isEmpty() || e3dVar.q0) {
                e3dVar.postOnAnimation(this);
            } else {
                e3dVar.N0 = j6;
            }
        }
    }
}
