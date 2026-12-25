// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y2a extends o0a implements qnd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public mnd d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public rnd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ov9 n0;
    public int o0;
    public int p0;
    public String q0;
    public cod r0;
    public p5c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y2a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(s1aVar, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new ov9(this, (byte) 9);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = gnd.h(pageblockembed.url);
        this.o0 = l0();
        String j = gnd.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            cn.g3(new bz5(pageblockembed.url, v0(), s1aVar.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = gnd.a;
        dnd dndVar = (dnd) concurrentHashMap.get(str);
        y2a y2aVar = dndVar == null ? null : dndVar.w;
        if (y2aVar != null && y2aVar != this && y2aVar.o0 != this.o0) {
            p0(y2aVar.o0, "new layout, width " + Math.round(y2aVar.v0() / cn.p) + " -> " + Math.round(v0() / cn.p), y2aVar.q0, false);
        }
        dnd dndVar2 = (dnd) concurrentHashMap.get(pageblockembed.url);
        if (dndVar2 != null) {
            dndVar2.w = this;
        }
        qh7 qh7Var = this.a.b;
        if (this.d0 == null || qh7Var == null || qh7Var.k == null) {
            return;
        }
        if ((xwa.B0 && !qh7Var.a4()) || (!TextUtils.isEmpty(qh7Var.k.message) && !qh7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!qh7Var.r1) {
            TLRPC.Message message2 = qh7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || qh7Var.k3())) {
                z2 = true;
                String d4 = dg2.d4(qh7Var, qh7Var, z2, qh7Var.k.edit_date);
                paint = d7c.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(cn.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(d4));
                message = qh7Var.k;
                if ((message.flags & 1024) != 0 && d7c.G3 != null) {
                    String S = uo6.S(null, Math.max(1, message.views));
                    Drawable drawable = d7c.G3;
                    ceil = (int) ((((paint.getTextSize() - cn.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + cn.M(10.0f) + ceil);
                }
                this.d0.j(m0(cn.M(23.0f)), m0(u0(ceil, qh7Var.a4())), false);
            }
        }
        z2 = false;
        String d42 = dg2.d4(qh7Var, qh7Var, z2, qh7Var.k.edit_date);
        paint = d7c.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(d42));
        message = qh7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = uo6.S(null, Math.max(1, message.views));
            Drawable drawable2 = d7c.G3;
            ceil = (int) ((((paint.getTextSize() - cn.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + cn.M(10.0f) + ceil);
        }
        this.d0.j(m0(cn.M(23.0f)), m0(u0(ceil, qh7Var.a4())), false);
    }

    public static int k0() {
        int i = xwa.U0;
        return (cn.M(9.0f) + (i >= 15 ? cn.M(2.0f) : i >= 11 ? cn.M(1.0f) : 0)) - cn.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / cn.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return cn.M(4.0f) + cn.M(6.0f) + i + (cn.M(xwa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? cn.M(20.0f) : 0);
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // o0a
    public final p5c[] M() {
        return this.s0;
    }

    @Override // o0a
    public final boolean Q() {
        rnd rndVar = this.j0;
        if (rndVar == null || !this.k0 || !rndVar.w || (rndVar.L & 3) == 2) {
            return false;
        }
        return rndVar.z || rndVar.o();
    }

    @Override // o0a
    public final void U() {
        mnd mndVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (mndVar == null) {
            mndVar = gnd.h(pageblockembed.url);
            this.d0 = mndVar;
        }
        if (mndVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new rnd(this, cn.p);
        }
        dnd dndVar = (dnd) gnd.a.get(pageblockembed.url);
        if (dndVar != null) {
            ArrayList arrayList = dndVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (gnd.p(arrayList) != this) {
                rnd rndVar = this.j0;
                mnd mndVar2 = this.d0;
                rndVar.r();
                rndVar.p = mndVar2;
                rndVar.r = mndVar2 != null;
                return;
            }
            y2a y2aVar = dndVar.y;
            dndVar.y = this;
            if (y2aVar != null && y2aVar != this && y2aVar.k0 && y2aVar.j0 != null) {
                y2aVar.t0();
                rnd rndVar2 = y2aVar.j0;
                mnd mndVar3 = y2aVar.d0;
                rndVar2.r();
                rndVar2.p = mndVar3;
                rndVar2.r = mndVar3 != null;
                View view = y2aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // o0a
    public final void W() {
        rnd rndVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            dnd dndVar = (dnd) gnd.a.get(this.c0.url);
            if (dndVar != null) {
                ArrayList arrayList = dndVar.x;
                arrayList.remove(this);
                if (dndVar.y == this) {
                    y2a p = gnd.p(arrayList);
                    dndVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (rndVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    rndVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // o0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        dg2 dg2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        s1a s1aVar = this.a;
        dg2 dg2Var2 = s1aVar.E;
        kg2 kg2Var = null;
        if (i2 != xnd.e(dg2Var2 != null ? dg2Var2.getResourcesProvider() : null, s1aVar.D())) {
            dg2 dg2Var3 = s1aVar.E;
            z6c resourcesProvider = dg2Var3 != null ? dg2Var3.getResourcesProvider() : null;
            this.f0 = xnd.e(resourcesProvider, s1aVar.D());
            this.d0.k(xnd.a(resourcesProvider, s1aVar.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), s1aVar.S - cn.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (dg2Var = s1aVar.E) != null) {
            kg2Var = dg2Var.getTransitionParams();
        }
        if (kg2Var != null) {
            if (kg2Var.x0) {
                this.v0 = true;
                f2 = kg2Var.k0 + 0.0f;
                f3 += kg2Var.j0;
                f = j0() ? kg2Var.j0 : kg2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = xwa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = cn.M(i);
                int min = Math.min(cn.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || s1aVar.A() || (!s1aVar.D() && s1aVar.F())) ? min : M;
                float f5 = (z || (s1aVar.D() && s1aVar.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !s1aVar.D()) ? min : M;
                float f7 = (this.w0 || s1aVar.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = cn.P;
                rectF.set(0.0f, f2, v0, f3);
                this.g0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.g0);
                canvas.translate(0.0f, f);
                if (this.j0.c(canvas, v0) && (view = this.b0) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.v0 || SystemClock.uptimeMillis() - this.u0 > 250) {
                this.u0 = 0L;
                this.v0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (j0()) {
        }
        this.x0 = f3;
        canvas.save();
        canvas.translate(-this.p0, 0.0f);
        this.g0.rewind();
        i = xwa.U0;
        if (i > 2) {
        }
        int M2 = cn.M(i);
        int min2 = Math.min(cn.M(3.0f), M2);
        boolean z2 = this.e0;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.h0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.w0) {
        }
        if (this.w0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = cn.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        dnd dndVar = gnd.m(str) ? (dnd) gnd.a.get(str) : null;
        if (dndVar != null && dndVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // qnd
    public final void d() {
        dg2 dg2Var = this.a.E;
        if (dg2Var == null || dg2Var.rb == null) {
            return;
        }
        try {
            dg2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        dg2Var.rb.v(dg2Var, dg2Var.k1, dg2Var.l1);
    }

    @Override // qnd
    public final void h() {
        mnd mndVar = this.d0;
        vnd d = mndVar == null ? null : mndVar.d();
        cod codVar = d == null ? null : d.g;
        if (codVar != this.r0) {
            this.r0 = codVar;
            if (codVar != null) {
                ArrayList arrayList = codVar.a;
                this.s0 = new p5c[arrayList.size()];
                int i = 0;
                while (true) {
                    p5c[] p5cVarArr = this.s0;
                    if (i >= p5cVarArr.length) {
                        break;
                    }
                    p5cVarArr[i] = new mv9(this, (aod) arrayList.get(i));
                    i++;
                }
            } else {
                this.s0 = null;
            }
            this.a.P();
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.c0.url;
        mnd mndVar = this.d0;
        ConcurrentHashMap concurrentHashMap = gnd.a;
        if (mndVar != null && mndVar.h > 0) {
            return mndVar.k;
        }
        dnd dndVar = gnd.m(str) ? (dnd) gnd.a.get(str) : null;
        end endVar = dndVar != null ? (end) gnd.b.get(dndVar.a()) : null;
        if (endVar != null) {
            synchronized (endVar) {
                if (!endVar.a.isEmpty() && ((int[]) endVar.a.get(0)).length > 2) {
                    if (((int[]) endVar.a.get(0))[2] != 0) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // qnd
    public final void k() {
        ov9 ov9Var = this.n0;
        cn.r(ov9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                cn.h3(ov9Var, 200L);
                return;
            } else {
                if (l0() != this.o0) {
                    r0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.d0.e()) {
            cn.h3(ov9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return gnd.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (e41.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            rnd rndVar = this.j0;
            if (rndVar != null && rndVar.s != 0) {
                j = SystemClock.uptimeMillis() - rndVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / cn.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / cn.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / cn.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? k09.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.d0 != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.d0.p);
                sb2.append(this.d0.f != null ? " (snapshot)" : "");
                z zVar = this.d0.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = k09.n(j, ", touched ", " ms ago");
            }
            hd9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            mnd mndVar = this.d0;
            if ((mndVar == null || mndVar.h <= 0) && l0() != this.o0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.o0;
        if (l0 == i) {
            return;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = gnd.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        s1a s1aVar = this.a;
        s1aVar.P();
        qh7 qh7Var = s1aVar.b;
        if (qh7Var != null) {
            qh7Var.M1 = true;
        }
        this.t0 = true;
    }

    public final void r0(String str, boolean z) {
        int l0 = l0();
        int i = this.o0;
        boolean z2 = false;
        boolean z3 = l0 != i;
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = gnd.j(this.c0.url, this.d0, v0());
        s1a s1aVar = this.a;
        if (z3) {
            p0(i, str, str2, z);
            s1aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        qh7 qh7Var = s1aVar.b;
        if (qh7Var != null) {
            qh7Var.M1 = true;
        }
        dg2 dg2Var = s1aVar.E;
        wf2 wf2Var = s1aVar.F;
        View view = this.b0;
        if (view == null || dg2Var == null || wf2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (dg2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) dg2Var.getParent();
            if (dg2Var.getBottom() > view2.getPaddingTop() && dg2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            wf2Var.o1(dg2Var, z2, z2);
        } else {
            wf2Var.d2(dg2Var, z2, z2);
        }
    }

    public final void s0() {
        qh7 qh7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        s1a s1aVar = this.a;
        dg2 dg2Var = s1aVar.E;
        z6c resourcesProvider = dg2Var != null ? dg2Var.getResourcesProvider() : null;
        this.f0 = xnd.e(resourcesProvider, s1aVar.D());
        this.d0.k(xnd.a(resourcesProvider, s1aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        dnd dndVar = (dnd) gnd.a.get(this.c0.url);
        if (dndVar != null) {
            dndVar.w = this;
        }
        gnd.u(this.d0);
        boolean z = this.t0 && (qh7Var = s1aVar.b) != null && qh7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            cn.g3(new mj8((byte) 6, (Object) this, z));
        }
    }

    @Override // qnd
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        gk0.m(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cn.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            mnd mndVar = this.d0;
            if (mndVar != null) {
                gnd.r(mndVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
