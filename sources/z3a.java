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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z3a extends p1a implements apd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public wod d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public bpd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final hy9 n0;
    public int o0;
    public int p0;
    public String q0;
    public mpd r0;
    public w6c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z3a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(t2aVar, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new hy9(this, (byte) 7);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = ood.h(pageblockembed.url);
        this.o0 = l0();
        String j = ood.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            cn.g3(new fz5(pageblockembed.url, v0(), t2aVar.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = ood.a;
        lod lodVar = (lod) concurrentHashMap.get(str);
        z3a z3aVar = lodVar == null ? null : lodVar.w;
        if (z3aVar != null && z3aVar != this && z3aVar.o0 != this.o0) {
            p0(z3aVar.o0, "new layout, width " + Math.round(z3aVar.v0() / cn.p) + " -> " + Math.round(v0() / cn.p), z3aVar.q0, false);
        }
        lod lodVar2 = (lod) concurrentHashMap.get(pageblockembed.url);
        if (lodVar2 != null) {
            lodVar2.w = this;
        }
        fi7 fi7Var = this.a.b;
        if (this.d0 == null || fi7Var == null || fi7Var.k == null) {
            return;
        }
        if ((yxa.B0 && !fi7Var.a4()) || (!TextUtils.isEmpty(fi7Var.k.message) && !fi7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!fi7Var.r1) {
            TLRPC.Message message2 = fi7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || fi7Var.k3())) {
                z2 = true;
                String d4 = eg2.d4(fi7Var, fi7Var, z2, fi7Var.k.edit_date);
                paint = l8c.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(cn.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(d4));
                message = fi7Var.k;
                if ((message.flags & 1024) != 0 && l8c.G3 != null) {
                    String S = xo6.S(null, Math.max(1, message.views));
                    Drawable drawable = l8c.G3;
                    ceil = (int) ((((paint.getTextSize() - cn.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + cn.M(10.0f) + ceil);
                }
                this.d0.j(m0(cn.M(23.0f)), m0(u0(ceil, fi7Var.a4())), false);
            }
        }
        z2 = false;
        String d42 = eg2.d4(fi7Var, fi7Var, z2, fi7Var.k.edit_date);
        paint = l8c.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(d42));
        message = fi7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = xo6.S(null, Math.max(1, message.views));
            Drawable drawable2 = l8c.G3;
            ceil = (int) ((((paint.getTextSize() - cn.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + cn.M(10.0f) + ceil);
        }
        this.d0.j(m0(cn.M(23.0f)), m0(u0(ceil, fi7Var.a4())), false);
    }

    public static int k0() {
        int i = yxa.U0;
        return (cn.M(9.0f) + (i >= 15 ? cn.M(2.0f) : i >= 11 ? cn.M(1.0f) : 0)) - cn.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / cn.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return cn.M(4.0f) + cn.M(6.0f) + i + (cn.M(yxa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? cn.M(20.0f) : 0);
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.s0;
    }

    @Override // p1a
    public final boolean Q() {
        bpd bpdVar = this.j0;
        if (bpdVar == null || !this.k0 || !bpdVar.w || (bpdVar.L & 3) == 2) {
            return false;
        }
        return bpdVar.z || bpdVar.o();
    }

    @Override // p1a
    public final void U() {
        wod wodVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (wodVar == null) {
            wodVar = ood.h(pageblockembed.url);
            this.d0 = wodVar;
        }
        if (wodVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new bpd(this, cn.p);
        }
        lod lodVar = (lod) ood.a.get(pageblockembed.url);
        if (lodVar != null) {
            ArrayList arrayList = lodVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (ood.p(arrayList) != this) {
                bpd bpdVar = this.j0;
                wod wodVar2 = this.d0;
                bpdVar.r();
                bpdVar.p = wodVar2;
                bpdVar.r = wodVar2 != null;
                return;
            }
            z3a z3aVar = lodVar.y;
            lodVar.y = this;
            if (z3aVar != null && z3aVar != this && z3aVar.k0 && z3aVar.j0 != null) {
                z3aVar.t0();
                bpd bpdVar2 = z3aVar.j0;
                wod wodVar3 = z3aVar.d0;
                bpdVar2.r();
                bpdVar2.p = wodVar3;
                bpdVar2.r = wodVar3 != null;
                View view = z3aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // p1a
    public final void W() {
        bpd bpdVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            lod lodVar = (lod) ood.a.get(this.c0.url);
            if (lodVar != null) {
                ArrayList arrayList = lodVar.x;
                arrayList.remove(this);
                if (lodVar.y == this) {
                    z3a p = ood.p(arrayList);
                    lodVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (bpdVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    bpdVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // p1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        eg2 eg2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        t2a t2aVar = this.a;
        eg2 eg2Var2 = t2aVar.E;
        lg2 lg2Var = null;
        if (i2 != hpd.e(eg2Var2 != null ? eg2Var2.getResourcesProvider() : null, t2aVar.D())) {
            eg2 eg2Var3 = t2aVar.E;
            h8c resourcesProvider = eg2Var3 != null ? eg2Var3.getResourcesProvider() : null;
            this.f0 = hpd.e(resourcesProvider, t2aVar.D());
            this.d0.k(hpd.a(resourcesProvider, t2aVar.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), t2aVar.S - cn.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (eg2Var = t2aVar.E) != null) {
            lg2Var = eg2Var.getTransitionParams();
        }
        if (lg2Var != null) {
            if (lg2Var.x0) {
                this.v0 = true;
                f2 = lg2Var.k0 + 0.0f;
                f3 += lg2Var.j0;
                f = j0() ? lg2Var.j0 : lg2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = yxa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = cn.M(i);
                int min = Math.min(cn.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || t2aVar.A() || (!t2aVar.D() && t2aVar.F())) ? min : M;
                float f5 = (z || (t2aVar.D() && t2aVar.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !t2aVar.D()) ? min : M;
                float f7 = (this.w0 || t2aVar.D()) ? min : M;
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
        i = yxa.U0;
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

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        lod lodVar = ood.m(str) ? (lod) ood.a.get(str) : null;
        if (lodVar != null && lodVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // apd
    public final void d() {
        eg2 eg2Var = this.a.E;
        if (eg2Var == null || eg2Var.rb == null) {
            return;
        }
        try {
            eg2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        eg2Var.rb.v(eg2Var, eg2Var.k1, eg2Var.l1);
    }

    @Override // apd
    public final void h() {
        wod wodVar = this.d0;
        fpd d = wodVar == null ? null : wodVar.d();
        mpd mpdVar = d == null ? null : d.g;
        if (mpdVar != this.r0) {
            this.r0 = mpdVar;
            if (mpdVar != null) {
                ArrayList arrayList = mpdVar.a;
                this.s0 = new w6c[arrayList.size()];
                int i = 0;
                while (true) {
                    w6c[] w6cVarArr = this.s0;
                    if (i >= w6cVarArr.length) {
                        break;
                    }
                    w6cVarArr[i] = new nw9(this, (kpd) arrayList.get(i));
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
        wod wodVar = this.d0;
        ConcurrentHashMap concurrentHashMap = ood.a;
        if (wodVar != null && wodVar.h > 0) {
            return wodVar.k;
        }
        lod lodVar = ood.m(str) ? (lod) ood.a.get(str) : null;
        mod modVar = lodVar != null ? (mod) ood.b.get(lodVar.a()) : null;
        if (modVar != null) {
            synchronized (modVar) {
                if (!modVar.a.isEmpty() && ((int[]) modVar.a.get(0)).length > 2) {
                    if (((int[]) modVar.a.get(0))[2] != 0) {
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

    @Override // apd
    public final void k() {
        hy9 hy9Var = this.n0;
        cn.r(hy9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                cn.h3(hy9Var, 200L);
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
            cn.h3(hy9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return ood.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (g41.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            bpd bpdVar = this.j0;
            if (bpdVar != null && bpdVar.s != 0) {
                j = SystemClock.uptimeMillis() - bpdVar.s;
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
            sb.append(uptimeMillis >= 0 ? j19.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = j19.n(j, ", touched ", " ms ago");
            }
            dg9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            wod wodVar = this.d0;
            if ((wodVar == null || wodVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = ood.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        t2a t2aVar = this.a;
        t2aVar.P();
        fi7 fi7Var = t2aVar.b;
        if (fi7Var != null) {
            fi7Var.M1 = true;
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
        this.q0 = ood.j(this.c0.url, this.d0, v0());
        t2a t2aVar = this.a;
        if (z3) {
            p0(i, str, str2, z);
            t2aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        fi7 fi7Var = t2aVar.b;
        if (fi7Var != null) {
            fi7Var.M1 = true;
        }
        eg2 eg2Var = t2aVar.E;
        xf2 xf2Var = t2aVar.F;
        View view = this.b0;
        if (view == null || eg2Var == null || xf2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (eg2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) eg2Var.getParent();
            if (eg2Var.getBottom() > view2.getPaddingTop() && eg2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            xf2Var.p1(eg2Var, z2, z2);
        } else {
            xf2Var.d2(eg2Var, z2, z2);
        }
    }

    public final void s0() {
        fi7 fi7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        t2a t2aVar = this.a;
        eg2 eg2Var = t2aVar.E;
        h8c resourcesProvider = eg2Var != null ? eg2Var.getResourcesProvider() : null;
        this.f0 = hpd.e(resourcesProvider, t2aVar.D());
        this.d0.k(hpd.a(resourcesProvider, t2aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        lod lodVar = (lod) ood.a.get(this.c0.url);
        if (lodVar != null) {
            lodVar.w = this;
        }
        ood.u(this.d0);
        boolean z = this.t0 && (fi7Var = t2aVar.b) != null && fi7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            cn.g3(new ad8((byte) 7, (Object) this, z));
        }
    }

    @Override // apd
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        gk0.l(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cn.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            wod wodVar = this.d0;
            if (wodVar != null) {
                ood.r(wodVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
