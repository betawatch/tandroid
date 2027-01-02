// default package

import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b() {
        yzf yzfVar = (yzf) this.b;
        h0g h0gVar = yzfVar.K;
        if (yzfVar.e0) {
            long nanoTime = System.nanoTime();
            if (h0gVar.a) {
                if (h0gVar.j == 0) {
                    h0gVar.j = nanoTime;
                } else {
                    float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r7) * 1.0E-9f));
                    h0gVar.j = nanoTime;
                    if (h0gVar.i - h0gVar.h >= 1000000000) {
                        float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                        float f = h0gVar.d;
                        h0gVar.d = vd4.A(h0gVar.b, f, exp, f);
                        float f2 = h0gVar.e;
                        h0gVar.e = vd4.A(h0gVar.c, f2, exp, f2);
                    }
                }
            }
            yzfVar.O = h0gVar.a ? dja.y(h0gVar.b, h0gVar.d, 15.0f, -15.0f) : 0.0f;
            float c = yzf.c((h0gVar.a ? dja.y(h0gVar.c, h0gVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
            float f3 = yzfVar.P;
            float A = vd4.A(yzfVar.O, f3, 1.0f, f3);
            yzfVar.P = A;
            float f4 = yzfVar.Q;
            float A2 = vd4.A(c, f4, 1.0f, f4);
            yzfVar.Q = A2;
            float f5 = yzfVar.i0;
            yzfVar.b((A * f5) + yzfVar.R + yzfVar.h0, (A2 * f5) + yzfVar.S);
            yzfVar.postOnAnimation(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0147 A[LOOP:1: B:32:0x0145->B:33:0x0147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0475  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        ArrayList arrayList;
        float f;
        boolean b;
        int i;
        boolean z;
        s1g s1gVar;
        vm vmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        k1g k1gVar;
        float f5;
        n39 x;
        double d;
        float f6;
        float f7;
        s1g s1gVar2;
        float f8;
        float f9;
        boolean optBoolean;
        u1g u1gVar = (u1g) this.b;
        if (u1gVar.e1 || !u1gVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = u1gVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        u1gVar.Q0 = uptimeMillis;
        if (u1gVar.B()) {
            Iterator it = u1gVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                t1g t1gVar = (t1g) it.next();
                long j2 = j;
                boolean z3 = t1gVar.K;
                s1g s1gVar3 = t1gVar.m;
                s1g s1gVar4 = t1gVar.i;
                String str = t1gVar.a;
                s1g s1gVar5 = t1gVar.j;
                vm vmVar2 = t1gVar.c;
                s1g s1gVar6 = t1gVar.g;
                s1g s1gVar7 = t1gVar.f;
                s1g s1gVar8 = t1gVar.e;
                s1g s1gVar9 = t1gVar.h;
                Iterator it2 = it;
                if (!z3) {
                    t1gVar.K = true;
                    String string = u1gVar.b ? null : u1gVar.e.getString(str, null);
                    if (u1gVar.f1 != null) {
                        uud S = u1gVar.S(str);
                        if (S != null) {
                            n8c n8cVar = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                u1gVar.L(t1gVar, n8cVar, optBoolean);
                            }
                            optBoolean = false;
                            u1gVar.L(t1gVar, n8cVar, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                vmVar = vmVar2;
                                s1gVar = s1gVar6;
                                try {
                                    s1gVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    s1gVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    t1gVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * u1gVar.c1, ((float) jSONObject.getDouble("y")) * u1gVar.d1, s1gVar9.b};
                                    s1gVar8.a(fArr[0]);
                                    s1gVar7.a(fArr[1]);
                                    s1gVar9.a(fArr[2]);
                                    t1gVar.H = (byte) 2;
                                    long j3 = u1gVar.R0 + 1;
                                    u1gVar.R0 = j3;
                                    t1gVar.I = j3;
                                    s1gVar3.a(1.0f);
                                    if (t1gVar.J == j2) {
                                        long j4 = u1gVar.V0 + 1;
                                        u1gVar.V0 = j4;
                                        t1gVar.J = j4;
                                    }
                                    if (str.equals(u1gVar.T0)) {
                                        u1gVar.X0 = t1gVar;
                                        u1gVar.W0 = t1gVar;
                                        u1gVar.Y0 = 1.0f;
                                        u1gVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (t1gVar.b()) {
                                t1gVar.a();
                            }
                            for (s1g s1gVar10 : t1gVar.s) {
                                z |= s1gVar10.b(min);
                            }
                            b2 = t1gVar.H;
                            if (b2 == 1) {
                                float u = Utilities.u(s1gVar8.a + t1gVar.n.a, s1gVar7.a + t1gVar.o.a, s1gVar8.b, s1gVar7.b);
                                if (t1gVar.M || s1gVar5.a >= 0.36f || u >= pm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    t1gVar.M = true;
                                    ArrayList arrayList2 = u1gVar.n;
                                    float f10 = s1gVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = s1gVar7.b;
                                    q1g q1gVar = new q1g();
                                    q1gVar.a = f10;
                                    q1gVar.b = f11;
                                    arrayList2.add(q1gVar);
                                }
                                if (t1gVar.L || s1gVar5.a >= 0.22f || u >= pm.M(12.0f)) {
                                    f6 = u;
                                    f7 = 1.4f;
                                } else {
                                    t1gVar.L = true;
                                    s1g s1gVar11 = t1gVar.p;
                                    s1gVar11.a(1.0f);
                                    s1gVar11.b = 0.0f;
                                    s1g s1gVar12 = u1gVar.T;
                                    boolean z4 = t1gVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    s1gVar12.d = f8;
                                    s1gVar12.e = f9;
                                    s1gVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    s1g s1gVar13 = u1gVar.U;
                                    float f13 = s1gVar13.c;
                                    float f14 = s1gVar8.b;
                                    f7 = 1.4f;
                                    s1gVar13.c = (((f14 / u1gVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    s1g s1gVar14 = u1gVar.V;
                                    float f15 = s1gVar14.c;
                                    float f16 = s1gVar7.b;
                                    s1gVar14.c = (((f16 / u1gVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            r1g r1gVar = new r1g();
                                            float f17 = qm8.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * pm.M(180.0f)) + pm.M(265.0f);
                                            r1gVar.a = f14;
                                            r1gVar.b = f16;
                                            double d2 = f17;
                                            r1gVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            r1gVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            r1gVar.e = (random.nextFloat() * pm.M(1.1f)) + pm.M(0.8f);
                                            r1gVar.f = qm8.f(random, 0.35f, 0.7f);
                                            r1gVar.g = random.nextFloat() * 360.0f;
                                            u1gVar.W.add(r1gVar);
                                            i2++;
                                            u = u;
                                        }
                                    }
                                    f6 = u;
                                    if (str.equals(u1gVar.U0)) {
                                        u1gVar.Y(t1gVar, false);
                                        u1gVar.U0 = null;
                                    }
                                }
                                if (t1gVar.Q || t1gVar.k.a >= 0.3f) {
                                    s1gVar2 = s1gVar;
                                } else {
                                    t1gVar.Q = true;
                                    s1gVar2 = s1gVar;
                                    s1gVar2.c -= f7;
                                    u1gVar.performHapticFeedback(3);
                                }
                                if (t1gVar.Q && f6 < 0.5f && Math.abs(s1gVar2.a - 1.0f) < 0.004f && Math.abs(s1gVar2.c) < 0.02f) {
                                    t1gVar.H = (byte) 2;
                                    s1gVar8.a(s1gVar8.b);
                                    s1gVar7.a(s1gVar7.b);
                                }
                                f2 = min;
                            } else {
                                s1g s1gVar15 = s1gVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float d3 = s98.d(min, t1gVar.b0, t1gVar.W, 1.0f);
                                    t1gVar.W = d3;
                                    float f19 = 1.0f - d3;
                                    float f20 = 1.0f - (f19 * f19);
                                    k1g j5 = u1gVar.j(t1gVar);
                                    float l = Utilities.l(d3 / 0.5f);
                                    if (j5 != null) {
                                        f3 = d3;
                                        f18 = 1.0f;
                                        f4 = pm.V1(t1gVar.c0, 1.0f, dja.A(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = d3;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = u1gVar.b0(t1gVar);
                                    if (b0 == null) {
                                        s1gVar15.a((f18 - f20) * t1gVar.Z);
                                        f2 = min;
                                        k1gVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        k1gVar = j5;
                                        float min2 = Math.min(pm.M(90.0f), Utilities.u(b0.centerX(), b0.centerY(), t1gVar.X, t1gVar.Y) * 0.28f);
                                        s1gVar8.a(pm.V1(t1gVar.X, b0.centerX(), f20));
                                        s1gVar7.a(pm.V1(t1gVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        s1gVar15.a(pm.V1(1.0f, f4, f20) * dja.z(sin, 0.05f, 1.0f, pm.V1(t1gVar.Z, (u1gVar.f(t1gVar) * (b0.width() / f4)) / u1gVar.V(), f20)));
                                        s1gVar5.a(sin * 0.8f);
                                        float f21 = t1gVar.a0;
                                        s1gVar4.a((u1g.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        s1gVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        u1gVar.g(t1gVar);
                                        if (k1gVar != null) {
                                            k1gVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new n1g(k1gVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (s1gVar15.a < 0.03f) {
                                            u1gVar.g(t1gVar);
                                        }
                                    }
                                    if (!t1gVar.b()) {
                                        t1gVar.R = true;
                                    } else if (t1gVar.H == 0) {
                                        t1gVar.R = false;
                                    }
                                    x = vmVar.x();
                                    if (x == null && x.m0) {
                                        n39 x2 = vmVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            t1gVar.T = true;
                                        }
                                        boolean z5 = t1gVar.S && !t1gVar.T && t1gVar.H == 2;
                                        if (t1gVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            vmVar.v0();
                                            vmVar.y0 = false;
                                            t1gVar.S = false;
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
                            if (!t1gVar.b()) {
                            }
                            x = vmVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    vmVar = vmVar2;
                    s1gVar = s1gVar6;
                    if (t1gVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = t1gVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!t1gVar.b()) {
                    }
                    x = vmVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                vmVar = vmVar2;
                s1gVar = s1gVar6;
                if (t1gVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = t1gVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!t1gVar.b()) {
                }
                x = vmVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | u1gVar.Z(min);
            int size = u1gVar.W.size();
            while (true) {
                size--;
                arrayList = u1gVar.W;
                if (size < 0) {
                    break;
                }
                r1g r1gVar2 = (r1g) arrayList.get(size);
                r1gVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = r1gVar2.c * exp;
                r1gVar2.c = f22;
                float f23 = r1gVar2.d * exp;
                r1gVar2.d = f23;
                r1gVar2.a = (f22 * min) + r1gVar2.a;
                r1gVar2.b = (f23 * min) + r1gVar2.b;
                r1gVar2.g = (min * 90.0f) + r1gVar2.g;
                if (r1gVar2.h >= r1gVar2.f) {
                    u1gVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = u1gVar.n.size() - 1; size2 >= 0; size2--) {
                q1g q1gVar2 = (q1g) u1gVar.n.get(size2);
                float f24 = q1gVar2.c + min;
                q1gVar2.c = f24;
                if (f24 > 0.42f) {
                    u1gVar.n.remove(size2);
                }
            }
            float f25 = u1gVar.Y0;
            if (f25 < 1.0f) {
                u1gVar.Y0 = s98.d(min, u1gVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                u1gVar.e();
                Z = true;
            }
            Iterator it3 = u1gVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((t1g) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            s1g s1gVar16 = u1gVar.R;
            s1gVar16.b = ((u1gVar.q0 && u1gVar.s0 && s1gVar16.b > 0.0f) || z6 || u1gVar.j0) ? 1.0f : 0.0f;
            s1g s1gVar17 = u1gVar.S;
            boolean z7 = u1gVar.x0;
            s1gVar17.b = (z7 || z6 || u1gVar.j0) ? 1.0f : 0.0f;
            boolean z8 = u1gVar.j0;
            s1g s1gVar18 = u1gVar.g0;
            if (z8) {
                s1gVar18.a(Math.min(66.0f, (60.0f * min) + s1gVar18.a));
                s1g s1gVar19 = u1gVar.g0;
                if (s1gVar19.a >= 66.0f) {
                    u1gVar.j0 = false;
                    f = 0.0f;
                    s1gVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                s1gVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | s1gVar18.b(min);
            }
            boolean b3 = b | u1gVar.R.b(min) | u1gVar.S.b(min) | u1gVar.T.b(min) | u1gVar.U.b(min) | u1gVar.V.b(min);
            u1gVar.c.setStickerImpact(u1gVar.T.a);
            e0g e0gVar = u1gVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, u1gVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, u1gVar.V.a));
            int i4 = e0gVar.g0;
            if (i4 == 0) {
                s4f s4fVar = new s4f((byte) 3);
                float[] fArr2 = new float[8];
                s4fVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                e0gVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                s4fVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                e0gVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = e0gVar.h0 * max * 10.0f;
            yzf yzfVar = e0gVar.H;
            if (yzfVar.p0 != f26 || yzfVar.q0 != f27) {
                yzfVar.p0 = f26;
                yzfVar.q0 = f27;
                yzfVar.b(yzfVar.g0, yzfVar.j0);
            }
            u1gVar.e0 = u1gVar.c.getCardRotationX();
            u1gVar.f0 = u1gVar.c.getCardRotationY();
            ArrayList arrayList3 = u1gVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                k1g k1gVar2 = (k1g) obj;
                t1g t1gVar2 = (t1g) u1gVar.f.get(k1gVar2.B0.address);
                if (t1gVar2 != null) {
                    k1gVar2.k(t1gVar2.R, true, t1gVar2.H == 0 ? f : 1.0f);
                }
            }
            u1gVar.invalidate();
            u1gVar.P.invalidate();
            u1gVar.Q.invalidate();
            if (b3 || !u1gVar.n.isEmpty() || u1gVar.t0) {
                u1gVar.postOnAnimation(this);
            } else {
                u1gVar.Q0 = j6;
            }
        }
    }

    public final void a() {
        k2b k2bVar = (k2b) this.b;
        if (k2bVar.U) {
            return;
        }
        k2bVar.U = true;
        k2bVar.M.clear();
        k2bVar.N.clear();
        k2bVar.J.clear();
        k2bVar.I.clear();
        k2bVar.K.clear();
        k2bVar.L.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x04f9, code lost:
    
        if (r4.charAt(r5) <= 57343) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0516, code lost:
    
        if (r4.charAt(r5) != 9794) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0168  */
    /* JADX WARN: Type inference failed for: r3v9, types: [x42] */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v67, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        int C1;
        ArrayList arrayList2;
        int C12;
        int i2;
        int i3;
        e5b e5bVar;
        l3b l3bVar;
        e9 e9Var;
        b18 b18Var;
        f5b f5bVar;
        f5b f5bVar2;
        ArrayList arrayList3;
        f5b f5bVar3;
        boolean z;
        float height;
        wf8 wf8Var;
        ve8 ve8Var;
        int i4;
        float M;
        jf8 jf8Var;
        int i5;
        byte b = this.a;
        byte b2 = 21;
        byte b3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ar9 ar9Var = (ar9) obj;
                zg8 zg8Var = ar9Var.e;
                if (zg8Var != null) {
                    if (!ar9Var.b.a(ar9Var.s)) {
                        yq9 yq9Var = ar9Var.h;
                        if (yq9Var == null) {
                            yq9Var = new yq9();
                            ar9Var.h = yq9Var;
                        }
                        VideoFrame videoFrame = yq9Var.b;
                        if (videoFrame != null) {
                            zg8Var.onFrame(videoFrame);
                        }
                    }
                    pm.i3(this, 500L);
                    break;
                }
                break;
            case 1:
                zq9 zq9Var = (zq9) obj;
                zq9Var.a();
                if (zq9Var.b) {
                    pm.i3(this, 500L);
                    break;
                }
                break;
            case 2:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                if (scrollSlidingTextTabStrip.L) {
                    float f = ((SystemClock.elapsedRealtime() > 17 ? 17L : r0) / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f));
                    float f2 = scrollSlidingTextTabStrip.W;
                    if (f2 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        pm.h3(scrollSlidingTextTabStrip.h0);
                        break;
                    } else {
                        scrollSlidingTextTabStrip.L = false;
                        scrollSlidingTextTabStrip.setEnabled(true);
                        uu9 uu9Var = scrollSlidingTextTabStrip.b;
                        if (uu9Var != null) {
                            uu9Var.e(1.0f);
                            break;
                        }
                    }
                }
                break;
            case 3:
                e2a e2aVar = (e2a) obj;
                String str = e2aVar.h2;
                if (str != null) {
                    e2aVar.W0(e2aVar.l2, str, false);
                    break;
                }
                break;
            case 4:
                i4a i4aVar = (i4a) obj;
                i4aVar.a();
                RectF rectF = i4aVar.r;
                i4aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pm.i3(i4aVar.H, 1000L);
                break;
            case 5:
                dea deaVar = (dea) obj;
                yg0 yg0Var = deaVar.b;
                if (yg0Var == null) {
                    yg0Var = new yg0(deaVar, (byte) 4);
                    deaVar.b = yg0Var;
                }
                int i6 = deaVar.c + 1;
                deaVar.c = i6;
                yg0Var.b = i6;
                deaVar.postDelayed(yg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                break;
            case 6:
                sha shaVar = (sha) obj;
                RectF rectF2 = shaVar.s;
                shaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                pm.i3(shaVar.J, 1000L);
                break;
            case 7:
                ShutterButton shutterButton = (ShutterButton) obj;
                kia kiaVar = shutterButton.e;
                if (kiaVar != null) {
                    final y42 y42Var = (y42) kiaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.e;
                    f12 f12Var = chatAttachAlertPhotoLayout.d;
                    i52 i52Var = chatAttachAlertPhotoLayout.j0;
                    byte b4 = f12Var.c2;
                    e eVar = f12Var.n1;
                    if ((b4 == 2 || (eVar instanceof ku1)) && !chatAttachAlertPhotoLayout.H0 && !f12Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !f12Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                dja.u(null, 2131749197, new d41(chatAttachAlertPhotoLayout.h0, y42Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                for (int i7 = 0; i7 < 2; i7++) {
                                    chatAttachAlertPhotoLayout.k0[i7].animate().alpha(0.0f).translationX(pm.M(30.0f)).setDuration(150L).setInterpolator(q33.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-pm.M(30.0f)).setDuration(150L);
                                q33 q33Var = q33.f;
                                duration.setInterpolator(q33Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                                e eVar2 = f12Var.n1;
                                y42Var.a = pm.t0((eVar2 instanceof ku1) && ((ku1) eVar2).B());
                                pm.W3(i52Var, true);
                                final byte b5 = 0;
                                i52Var.setText(pm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: x42
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        y42 y42Var2 = y42Var;
                                        switch (b6) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i8 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i8;
                                                    chatAttachAlertPhotoLayout2.j0.setText(pm.h0(i8, true, false));
                                                    pm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.i3(y42Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                };
                                pm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = y42Var.a;
                                boolean z2 = f12Var.c2 != 0;
                                final byte b6 = 1;
                                cameraController.recordVideo(cameraSessionObject, file, z2, new rc1((Object) y42Var, (byte) 18), new Runnable() { // from class: x42
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        y42 y42Var2 = y42Var;
                                        switch (b62) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i8 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i8;
                                                    chatAttachAlertPhotoLayout2.j0.setText(pm.h0(i8, true, false));
                                                    pm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.i3(y42Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(lia.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                break;
                            } else {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    break;
                }
                break;
            case 8:
                ita itaVar = (ita) obj;
                try {
                    hta htaVar = itaVar.a;
                    if (htaVar != null) {
                        htaVar.g();
                        itaVar.invalidate();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 9:
                ((tza) obj).e0.animate().alpha(1.0f).setDuration(230L);
                break;
            case 10:
                long currentTimeMillis = System.currentTimeMillis();
                vza vzaVar = (vza) obj;
                int[][] iArr = vzaVar.f;
                int[][] iArr2 = vzaVar.e;
                long[][] jArr = vzaVar.d;
                long[][] jArr2 = vzaVar.c;
                RandomAccessFile randomAccessFile = vzaVar.r;
                qp5 qp5Var = vzaVar.s;
                if (Math.abs(currentTimeMillis - vzaVar.b) >= 2000) {
                    vzaVar.b = currentTimeMillis;
                    try {
                        qp5Var.b();
                        for (int i8 = 0; i8 < 3; i8++) {
                            for (int i9 = 0; i9 < 7; i9++) {
                                qp5Var.write(vzaVar.k(jArr2[i8][i9]), 0, 8);
                                qp5Var.write(vzaVar.k(jArr[i8][i9]), 0, 8);
                                qp5Var.write(vzaVar.j(iArr2[i8][i9]), 0, 4);
                                qp5Var.write(vzaVar.j(iArr[i8][i9]), 0, 4);
                            }
                            qp5Var.write(vzaVar.j(vzaVar.n[i8]), 0, 4);
                            qp5Var.write(vzaVar.k(vzaVar.h[i8]), 0, 8);
                        }
                        for (int i10 = 0; i10 < 3; i10++) {
                            qp5Var.write(vzaVar.k(jArr2[i10][7]), 0, 8);
                            qp5Var.write(vzaVar.k(jArr[i10][7]), 0, 8);
                            qp5Var.write(vzaVar.j(iArr2[i10][7]), 0, 4);
                            qp5Var.write(vzaVar.j(iArr[i10][7]), 0, 4);
                        }
                        randomAccessFile.seek(0L);
                        randomAccessFile.write(qp5Var.a, 0, qp5Var.b);
                        randomAccessFile.getFD().sync();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 11:
                r0b r0bVar = (r0b) obj;
                View view = r0bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    break;
                } else {
                    r0bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    break;
                }
            case 12:
                k2b k2bVar = (k2b) obj;
                HashMap hashMap = k2bVar.K;
                HashMap hashMap2 = k2bVar.L;
                HashMap hashMap3 = k2bVar.M;
                ArrayList arrayList4 = k2bVar.J;
                lq8 lq8Var = k2bVar.e;
                int i11 = k2bVar.c;
                if (!TextUtils.isEmpty(k2bVar.V)) {
                    dj2 progressDrawable = ((ddf) lq8Var.c).h.getProgressDrawable();
                    progressDrawable.e = true;
                    progressDrawable.b = System.currentTimeMillis();
                    progressDrawable.invalidateSelf();
                    k2bVar.U = false;
                    int i12 = k2bVar.T + 1;
                    k2bVar.T = i12;
                    ArrayList arrayList5 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap4 = ut6.e0(i11).h0;
                    if (k2bVar.V.length() <= 14) {
                        String str2 = k2bVar.V;
                        int length = str2.length();
                        int i13 = 0;
                        String str3 = str2;
                        while (i13 < length) {
                            if (i13 < length - 1) {
                                i2 = length;
                                if (str3.charAt(i13) == 55356) {
                                    int i14 = i13 + 1;
                                    i3 = i11;
                                    if (str3.charAt(i14) >= 57339) {
                                        break;
                                    }
                                } else {
                                    i3 = i11;
                                }
                                if (str3.charAt(i13) == 8205) {
                                    int i15 = i13 + 1;
                                    if (str3.charAt(i15) != 9792) {
                                        break;
                                    }
                                    length = i2 - 2;
                                    str3 = TextUtils.concat(str3.subSequence(0, i13), str3.subSequence(i13 + 2, str3.length()));
                                    i13--;
                                    i13++;
                                    i11 = i3;
                                    str3 = str3;
                                }
                            } else {
                                i2 = length;
                                i3 = i11;
                            }
                            if (str3.charAt(i13) == 65039) {
                                length = i2 - 1;
                                str3 = TextUtils.concat(str3.subSequence(0, i13), str3.subSequence(i13 + 1, str3.length()));
                                i13--;
                                i13++;
                                i11 = i3;
                                str3 = str3;
                            } else {
                                length = i2;
                                i13++;
                                i11 = i3;
                                str3 = str3;
                            }
                        }
                        i = i11;
                        ArrayList arrayList6 = hashMap4 != null ? (ArrayList) hashMap4.get(str3.toString()) : null;
                        if (arrayList6 != null && !arrayList6.isEmpty()) {
                            a();
                            arrayList5.addAll(arrayList6);
                            int i16 = 0;
                            for (int size = arrayList6.size(); i16 < size; size = size) {
                                dsb dsbVar = (dsb) arrayList6.get(i16);
                                longSparseArray.put(dsbVar.id, dsbVar);
                                i16++;
                                arrayList6 = arrayList6;
                            }
                            hashMap3.put(arrayList5, k2bVar.V);
                            k2bVar.N.add(arrayList5);
                        }
                    } else {
                        i = i11;
                    }
                    if (hashMap4 != null && !hashMap4.isEmpty() && k2bVar.V.length() > 1) {
                        String[] H0 = pm.H0();
                        if (!Arrays.equals(((i13) lq8Var.b).e(), H0)) {
                            ut6.e0(i).P(H0, false);
                        }
                        ((i13) lq8Var.b).n(H0);
                        ut6.e0(i).X(((i13) lq8Var.b).e(), k2bVar.V, false, new xg((Object) this, i12, (Object) hashMap4, (byte) 19), false);
                    }
                    ArrayList u0 = ut6.e0(i).u0(0);
                    int size2 = u0.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        jpd jpdVar = (jpd) u0.get(i17);
                        int C13 = pm.C1(jpdVar.set.title, k2bVar.V);
                        if (C13 >= 0) {
                            if (C13 != 0) {
                                arrayList2 = u0;
                                if (jpdVar.set.title.charAt(C13 - 1) != ' ') {
                                }
                            } else {
                                arrayList2 = u0;
                            }
                            a();
                            arrayList4.add(jpdVar);
                            hashMap2.put(jpdVar, Integer.valueOf(C13));
                        } else {
                            arrayList2 = u0;
                            String str4 = jpdVar.set.short_name;
                            if (str4 != null && (C12 = pm.C1(str4, k2bVar.V)) >= 0 && (C12 == 0 || jpdVar.set.short_name.charAt(C12 - 1) == ' ')) {
                                a();
                                arrayList4.add(jpdVar);
                                hashMap.put(jpdVar, Boolean.TRUE);
                            }
                        }
                        i17++;
                        u0 = arrayList2;
                    }
                    ArrayList u02 = ut6.e0(i).u0(3);
                    int size3 = u02.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        jpd jpdVar2 = (jpd) u02.get(i18);
                        int C14 = pm.C1(jpdVar2.set.title, k2bVar.V);
                        if (C14 >= 0) {
                            if (C14 != 0) {
                                arrayList = u02;
                                if (jpdVar2.set.title.charAt(C14 - 1) != ' ') {
                                }
                            } else {
                                arrayList = u02;
                            }
                            a();
                            arrayList4.add(jpdVar2);
                            hashMap2.put(jpdVar2, Integer.valueOf(C14));
                        } else {
                            arrayList = u02;
                            String str5 = jpdVar2.set.short_name;
                            if (str5 != null && (C1 = pm.C1(str5, k2bVar.V)) >= 0 && (C1 == 0 || jpdVar2.set.short_name.charAt(C1 - 1) == ' ')) {
                                a();
                                arrayList4.add(jpdVar2);
                                hashMap.put(jpdVar2, Boolean.TRUE);
                            }
                        }
                        i18++;
                        u02 = arrayList;
                    }
                    if (!arrayList4.isEmpty() || !hashMap3.isEmpty()) {
                        lq8Var.S(true);
                    }
                    vee veeVar = new vee();
                    veeVar.q = k2bVar.V;
                    k2bVar.R = ConnectionsManager.getInstance(i).sendRequest(veeVar, new fja(this, veeVar, (byte) 12));
                    if (lw3.h(k2bVar.V)) {
                        mce mceVar = new mce();
                        mceVar.emoticon = k2bVar.V;
                        mceVar.hash = 0L;
                        k2bVar.S = ConnectionsManager.getInstance(i).sendRequest(mceVar, new cv0((Object) this, (Object) mceVar, (Object) arrayList5, (Object) longSparseArray, (byte) 25));
                    }
                    k2bVar.f();
                    break;
                }
                break;
            case 13:
                ((m9b) obj).P0 = false;
                break;
            case 14:
                i4b i4bVar = (i4b) obj;
                i4bVar.b = false;
                i4bVar.invalidate();
                break;
            case 15:
                j5b j5bVar = (j5b) obj;
                TreeMap treeMap = j5bVar.t;
                if (!j5bVar.i && (e5bVar = j5bVar.y) != null && j5bVar.m >= 0) {
                    int c = j5b.c(e5bVar.get());
                    boolean z3 = j5bVar.n;
                    int i19 = j5bVar.m;
                    if (!z3 ? i19 < c || i19 > Math.max(0, j5bVar.d) + c : i19 != c) {
                        xc4.b("Dictation: captions: chunk " + j5bVar.m + " dropped, the video is in " + c);
                        AtomicBoolean atomicBoolean = j5bVar.o;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                            j5bVar.o = null;
                            break;
                        } else if (!j5bVar.n && (l3bVar = j5bVar.I) != null) {
                            l3bVar.run();
                            j5bVar.I = null;
                            z4b z4bVar = (z4b) treeMap.get(Integer.valueOf(j5bVar.m));
                            if (z4bVar != null && !z4bVar.c) {
                                treeMap.remove(Integer.valueOf(j5bVar.m));
                            }
                            j5bVar.m = -1;
                            j5bVar.A = false;
                            j5bVar.s();
                            j5bVar.p();
                            break;
                        } else {
                            pm.i3(this, 100L);
                            break;
                        }
                    } else {
                        pm.i3(this, 100L);
                        break;
                    }
                }
                break;
            case 16:
                ((ThemeEditorView) obj).a = false;
                try {
                    eve.k();
                    eve.n();
                    eve.p();
                    eve.j(false, false);
                    fwe.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
            case 17:
                hze hzeVar = (hze) obj;
                View view2 = hzeVar.a;
                if (hzeVar.j) {
                    float e3 = hzeVar.e();
                    if (!hzeVar.d || e3 == 0.0f) {
                        hzeVar.j = false;
                        break;
                    } else {
                        float min = Math.min(r7 - hzeVar.k, 32L) / 1000.0f;
                        hzeVar.k = SystemClock.uptimeMillis();
                        float f3 = hzeVar.f;
                        float i20 = Utilities.i(op1.f(e3, 1.0f, min, f3), 0.0f, 1.0f - hzeVar.e);
                        hzeVar.f = i20;
                        float f4 = i20 - f3;
                        if (f4 != 0.0f) {
                            hzeVar.q = f3;
                            hzeVar.b.d((-f4) * hzeVar.c.c * hzeVar.i);
                            hzeVar.q = Float.NaN;
                        }
                        if (hzeVar.f == f3) {
                            hzeVar.j = false;
                            break;
                        } else {
                            view2.invalidate();
                            view2.postOnAnimation(this);
                            break;
                        }
                    }
                }
                break;
            case 18:
                e4f e4fVar = (e4f) obj;
                e4fVar.J.setVisibility(0);
                e4fVar.J.setAlpha(0.0f);
                e4fVar.J.animate().alpha(1.0f).start();
                break;
            case 19:
                ActionMenuView actionMenuView = ((Toolbar) obj).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    break;
                }
                break;
            case 20:
                hm6 hm6Var = (hm6) obj;
                int i21 = hm6Var.b;
                ArrayList arrayList7 = (ArrayList) hm6Var.e;
                if (!arrayList7.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(arrayList7);
                    arrayList7.clear();
                    pme pmeVar = new pme();
                    pmeVar.id = new ArrayList<>();
                    for (int i22 = 0; i22 < arrayList8.size(); i22++) {
                        pmeVar.id.add(rd7.w1(i21).n1(((Long) arrayList8.get(i22)).longValue()));
                    }
                    ConnectionsManager.getInstance(i21).sendRequestTyped(pmeVar, new mc(b3), new pa7(this, arrayList8, b2));
                    break;
                }
                break;
            case 21:
                pif pifVar = (pif) obj;
                String str6 = pifVar.h2;
                if (str6 != null) {
                    if (pifVar.p2 >= 0) {
                        ConnectionsManager.getInstance(pifVar.a).cancelRequest(pifVar.p2, true);
                        pifVar.p2 = -1;
                    }
                    t5e t5eVar = new t5e();
                    t5eVar.q = str6;
                    pifVar.p2 = ConnectionsManager.getInstance(pifVar.a).sendRequest(t5eVar, new xfa(pifVar, b2));
                    break;
                }
                break;
            case 22:
                cof cofVar = (cof) obj;
                if (cofVar.d && (b18Var = cofVar.f) != null && b18Var.isAttachedToWindow()) {
                    cofVar.p();
                    PhotoViewer photoViewer = cofVar.a.a;
                    aof aofVar = photoViewer.J2;
                    long S = aofVar != null ? aofVar.S() : 0L;
                    j5b j5bVar2 = cofVar.b;
                    if (j5bVar2 != null) {
                        j5bVar2.o(S);
                    }
                    if (cofVar.g != null) {
                        for (int i23 = 0; i23 < cofVar.g.size(); i23++) {
                            f5bVar = (f5b) cofVar.g.get(i23);
                            if (S >= f5bVar.a && S < f5bVar.b) {
                                if ((f5bVar != null || TextUtils.isEmpty(f5bVar.c)) && cofVar.l && (f5bVar2 = cofVar.h) != null && (arrayList3 = cofVar.g) != null && arrayList3.contains(f5bVar2)) {
                                    f5bVar3 = cofVar.h;
                                    if (S >= f5bVar3.a && S - f5bVar3.b < 3000) {
                                        f5bVar = f5bVar3;
                                    }
                                }
                                z = f5bVar == null && !TextUtils.isEmpty(f5bVar.c);
                                if (z) {
                                    if (f5bVar != cofVar.h || !TextUtils.equals(f5bVar.c, cofVar.f.getText())) {
                                        cofVar.h = f5bVar;
                                        cofVar.f.setText(f5bVar.c);
                                    }
                                    b18 b18Var2 = cofVar.f;
                                    j5b j5bVar3 = cofVar.b;
                                    b18Var2.setSpokenWords((j5bVar3 == null || j5bVar3.L == null) ? f5bVar.d : null);
                                    cofVar.f.B(S);
                                }
                                if (z != cofVar.l) {
                                    cofVar.l = z;
                                    cofVar.f.animate().cancel();
                                    cofVar.f.animate().alpha(z ? 1.0f : 0.0f).setDuration(z ? 120L : 180L).start();
                                }
                                height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - pm.M(8.0f);
                                wf8Var = photoViewer.l3;
                                if (wf8Var != null && wf8Var.getVisibility() == 0) {
                                    height = pm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                                }
                                ve8Var = photoViewer.X1;
                                if (ve8Var != null && photoViewer.d2 != null && ve8Var.getVisibility() == 0 && (jf8Var = photoViewer.U1) != null && jf8Var.getVisibility() == 0) {
                                    height = pm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                                }
                                for (i4 = 0; i4 < photoViewer.i0.getChildCount(); i4++) {
                                    View childAt = photoViewer.i0.getChildAt(i4);
                                    if (childAt instanceof ViewGroup) {
                                        ViewGroup viewGroup = (ViewGroup) childAt;
                                        if (viewGroup.getChildCount() > 0) {
                                            View childAt2 = viewGroup.getChildAt(0);
                                            if ((childAt2 instanceof c31) && !((c31) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                                float y = childAt2.getY() + childAt.getY();
                                                if (y < photoViewer.i0.getHeight()) {
                                                    height = Math.min(height, y);
                                                }
                                            }
                                        }
                                    }
                                }
                                M = (height - pm.M(8.0f)) - photoViewer.i0.getHeight();
                                if (cofVar.f.getTranslationY() != M) {
                                    cofVar.f.setTranslationY(M);
                                }
                                cofVar.f.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    f5bVar = null;
                    if (f5bVar != null) {
                    }
                    f5bVar3 = cofVar.h;
                    if (S >= f5bVar3.a) {
                        f5bVar = f5bVar3;
                    }
                    if (f5bVar == null) {
                    }
                    if (z) {
                    }
                    if (z != cofVar.l) {
                    }
                    height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - pm.M(8.0f);
                    wf8Var = photoViewer.l3;
                    if (wf8Var != null) {
                        height = pm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    ve8Var = photoViewer.X1;
                    if (ve8Var != null) {
                        height = pm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    while (i4 < photoViewer.i0.getChildCount()) {
                    }
                    M = (height - pm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (cofVar.f.getTranslationY() != M) {
                    }
                    cofVar.f.postOnAnimation(this);
                }
                break;
            case 23:
                drf drfVar = (drf) obj;
                drfVar.setScrollState(0);
                drfVar.s();
                break;
            case 24:
                rrf rrfVar = (rrf) obj;
                if (rrfVar.N) {
                    float f5 = ((SystemClock.elapsedRealtime() > 17 ? 17L : r0) / 200.0f) + rrfVar.j0;
                    rrfVar.j0 = f5;
                    rrfVar.setAnimationIdicatorProgress(rrfVar.e0.getInterpolation(f5));
                    float f6 = rrfVar.j0;
                    if (f6 > 1.0f) {
                        rrfVar.j0 = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        pm.h3(rrfVar.m0);
                        break;
                    } else {
                        rrfVar.N = false;
                        rrfVar.setEnabled(true);
                        qrf qrfVar = rrfVar.H;
                        if (qrfVar != null) {
                            qrfVar.e(1.0f);
                            break;
                        }
                    }
                }
                break;
            case 25:
                cuf cufVar = (cuf) obj;
                ma1 ma1Var = cufVar.b;
                if (ma1Var != null) {
                    ma1Var.b();
                }
                long c2 = n5h.c();
                boolean a = ma1.a(VoIPService.getSharedInstance());
                if (c2 != cufVar.c || a != cufVar.d) {
                    cufVar.c = c2;
                    cufVar.d = a;
                    bh8 bh8Var = cufVar.a;
                    if (bh8Var != null) {
                        bh8Var.e();
                    }
                }
                pm.i3(this, 500L);
                break;
            case 26:
                szf szfVar = (szf) obj;
                if (szfVar.a != null && szfVar.e != null) {
                    szfVar.p1();
                    if (szfVar.s) {
                        szfVar.a.postOnAnimation(this);
                        break;
                    }
                }
                break;
            case 27:
                b();
                break;
            case 28:
                c();
                break;
            default:
                i8g i8gVar = (i8g) obj;
                n57 n57Var = i8gVar.n;
                if (n57Var != null && i8gVar.getParentActivity() != null && i8gVar.s != null) {
                    i5 = ((e) i8gVar).currentAccount;
                    rd7.w1(i5).U4(6, 0, n57.E0(n57Var.k), 0L, null);
                    pm.i3(i8gVar.s, 25000L);
                    break;
                }
                break;
        }
    }
}
