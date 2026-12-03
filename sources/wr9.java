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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wr9 extends mp9 implements m7d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public i7d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public n7d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final ta9 k0;
    public int l0;
    public int m0;
    public String n0;
    public z7d o0;
    public isb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wr9(qq9 qq9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(qq9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new ta9(this, (byte) 18);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = b7d.h(pageblockembed.url);
        this.l0 = l0();
        String j = b7d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            ol.d3(new kq5(pageblockembed.url, v0(), qq9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = b7d.a;
        x6d x6dVar = (x6d) concurrentHashMap.get(str);
        wr9 wr9Var = x6dVar == null ? null : x6dVar.w;
        if (wr9Var != null && wr9Var != this && wr9Var.l0 != this.l0) {
            p0(wr9Var.l0, "new layout, width " + Math.round(wr9Var.v0() / ol.p) + " -> " + Math.round(v0() / ol.p), wr9Var.n0, false);
        }
        x6d x6dVar2 = (x6d) concurrentHashMap.get(pageblockembed.url);
        if (x6dVar2 != null) {
            x6dVar2.w = this;
        }
        s87 s87Var = this.a.b;
        if (this.a0 == null || s87Var == null || s87Var.k == null) {
            return;
        }
        if ((s87Var.P2() && !s87Var.O3()) || (!TextUtils.isEmpty(s87Var.k.message) && !s87Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!s87Var.r1) {
            TLRPC.Message message2 = s87Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || s87Var.Y2())) {
                z2 = true;
                String O3 = ld2.O3(s87Var, s87Var, z2, s87Var.k.edit_date);
                paint = wtb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(ol.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(O3));
                message = s87Var.k;
                if ((message.flags & 1024) != 0 && wtb.M3 != null) {
                    String S = of6.S(null, Math.max(1, message.views));
                    Drawable drawable = wtb.M3;
                    ceil = (int) ((((paint.getTextSize() - ol.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + ol.M(10.0f) + ceil);
                }
                this.a0.j(m0(ol.M(23.0f)), m0(u0(ceil, s87Var.O3())), false);
            }
        }
        z2 = false;
        String O32 = ld2.O3(s87Var, s87Var, z2, s87Var.k.edit_date);
        paint = wtb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(O32));
        message = s87Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = of6.S(null, Math.max(1, message.views));
            Drawable drawable2 = wtb.M3;
            ceil = (int) ((((paint.getTextSize() - ol.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + ol.M(10.0f) + ceil);
        }
        this.a0.j(m0(ol.M(23.0f)), m0(u0(ceil, s87Var.O3())), false);
    }

    public static int k0() {
        int i = lka.T0;
        return (ol.M(9.0f) + (i >= 15 ? ol.M(2.0f) : i >= 11 ? ol.M(1.0f) : 0)) - ol.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / ol.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return ol.M(4.0f) + ol.M(6.0f) + i + (ol.M(lka.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? ol.M(20.0f) : 0);
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // mp9
    public final isb[] M() {
        return this.p0;
    }

    @Override // mp9
    public final boolean R() {
        n7d n7dVar = this.g0;
        if (n7dVar == null || !this.h0 || !n7dVar.w || (n7dVar.L & 3) == 2) {
            return false;
        }
        return n7dVar.z || n7dVar.o();
    }

    @Override // mp9
    public final void U() {
        i7d i7dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (i7dVar == null) {
            i7dVar = b7d.h(pageblockembed.url);
            this.a0 = i7dVar;
        }
        if (i7dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new n7d(this, ol.p);
        }
        x6d x6dVar = (x6d) b7d.a.get(pageblockembed.url);
        if (x6dVar != null) {
            ArrayList arrayList = x6dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (b7d.p(arrayList) != this) {
                n7d n7dVar = this.g0;
                i7d i7dVar2 = this.a0;
                n7dVar.r();
                n7dVar.p = i7dVar2;
                n7dVar.r = i7dVar2 != null;
                return;
            }
            wr9 wr9Var = x6dVar.y;
            x6dVar.y = this;
            if (wr9Var != null && wr9Var != this && wr9Var.h0 && wr9Var.g0 != null) {
                wr9Var.t0();
                n7d n7dVar2 = wr9Var.g0;
                i7d i7dVar3 = wr9Var.a0;
                n7dVar2.r();
                n7dVar2.p = i7dVar3;
                n7dVar2.r = i7dVar3 != null;
                View view = wr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // mp9
    public final void W() {
        n7d n7dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            x6d x6dVar = (x6d) b7d.a.get(this.Z.url);
            if (x6dVar != null) {
                ArrayList arrayList = x6dVar.x;
                arrayList.remove(this);
                if (x6dVar.y == this) {
                    wr9 p = b7d.p(arrayList);
                    x6dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (n7dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    n7dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // mp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        ld2 ld2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        qq9 qq9Var = this.a;
        ld2 ld2Var2 = qq9Var.E;
        sd2 sd2Var = null;
        if (i2 != u7d.e(ld2Var2 != null ? ld2Var2.getResourcesProvider() : null, qq9Var.D())) {
            ld2 ld2Var3 = qq9Var.E;
            rtb resourcesProvider = ld2Var3 != null ? ld2Var3.getResourcesProvider() : null;
            this.c0 = u7d.e(resourcesProvider, qq9Var.D());
            this.a0.k(u7d.a(resourcesProvider, qq9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), qq9Var.S - ol.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (ld2Var = qq9Var.E) != null) {
            sd2Var = ld2Var.getTransitionParams();
        }
        if (sd2Var != null) {
            if (sd2Var.x0) {
                this.s0 = true;
                f2 = sd2Var.k0 + 0.0f;
                f3 += sd2Var.j0;
                f = j0() ? sd2Var.j0 : sd2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = lka.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = ol.M(i);
                int min = Math.min(ol.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || qq9Var.A() || (!qq9Var.D() && qq9Var.F())) ? min : M;
                float f5 = (z || (qq9Var.D() && qq9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !qq9Var.D()) ? min : M;
                float f7 = (this.t0 || qq9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = ol.P;
                rectF.set(0.0f, f2, v02, f3);
                this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.d0);
                canvas.translate(0.0f, f);
                if (this.g0.c(canvas, v02) && (view = this.Y) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.s0 || SystemClock.uptimeMillis() - this.r0 > 250) {
                this.r0 = 0L;
                this.s0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (j0()) {
        }
        this.u0 = f3;
        canvas.save();
        canvas.translate(-this.m0, 0.0f);
        this.d0.rewind();
        i = lka.T0;
        if (i > 2) {
        }
        int M2 = ol.M(i);
        int min2 = Math.min(ol.M(3.0f), M2);
        boolean z2 = this.b0;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.e0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.t0) {
        }
        if (this.t0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = ol.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        x6d x6dVar = b7d.m(str) ? (x6d) b7d.a.get(str) : null;
        if (x6dVar != null && x6dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // m7d
    public final void d() {
        ld2 ld2Var = this.a.E;
        if (ld2Var == null || ld2Var.ib == null) {
            return;
        }
        try {
            ld2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ld2Var.ib.v(ld2Var, ld2Var.h1, ld2Var.i1);
    }

    @Override // m7d
    public final void i() {
        i7d i7dVar = this.a0;
        s7d d = i7dVar == null ? null : i7dVar.d();
        z7d z7dVar = d == null ? null : d.g;
        if (z7dVar != this.o0) {
            this.o0 = z7dVar;
            if (z7dVar != null) {
                ArrayList arrayList = z7dVar.a;
                this.p0 = new isb[arrayList.size()];
                int i = 0;
                while (true) {
                    isb[] isbVarArr = this.p0;
                    if (i >= isbVarArr.length) {
                        break;
                    }
                    isbVarArr[i] = new kk9(this, (x7d) arrayList.get(i));
                    i++;
                }
            } else {
                this.p0 = null;
            }
            this.a.P();
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.Z.url;
        i7d i7dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = b7d.a;
        if (i7dVar != null && i7dVar.h > 0) {
            return i7dVar.k;
        }
        x6d x6dVar = b7d.m(str) ? (x6d) b7d.a.get(str) : null;
        y6d y6dVar = x6dVar != null ? (y6d) b7d.b.get(x6dVar.a()) : null;
        if (y6dVar != null) {
            synchronized (y6dVar) {
                if (!y6dVar.a.isEmpty() && ((int[]) y6dVar.a.get(0)).length > 2) {
                    if (((int[]) y6dVar.a.get(0))[2] != 0) {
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

    @Override // m7d
    public final void k() {
        ta9 ta9Var = this.k0;
        ol.r(ta9Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                ol.e3(ta9Var, 200L);
                return;
            } else {
                if (l0() != this.l0) {
                    r0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.a0.e()) {
            ol.e3(ta9Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return b7d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (d21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            n7d n7dVar = this.g0;
            if (n7dVar != null && n7dVar.s != 0) {
                j = SystemClock.uptimeMillis() - n7dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / ol.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / ol.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / ol.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? np8.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.a0 != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.a0.p);
                sb2.append(this.a0.f != null ? " (snapshot)" : "");
                z zVar = this.a0.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = np8.n(j, ", touched ", " ms ago");
            }
            cn9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            i7d i7dVar = this.a0;
            if ((i7dVar == null || i7dVar.h <= 0) && l0() != this.l0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.l0;
        if (l0 == i) {
            return;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = b7d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        qq9 qq9Var = this.a;
        qq9Var.P();
        s87 s87Var = qq9Var.b;
        if (s87Var != null) {
            s87Var.M1 = true;
        }
        this.q0 = true;
    }

    public final void r0(String str, boolean z) {
        int l0 = l0();
        int i = this.l0;
        boolean z2 = false;
        boolean z3 = l0 != i;
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = b7d.j(this.Z.url, this.a0, v0());
        qq9 qq9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            qq9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        s87 s87Var = qq9Var.b;
        if (s87Var != null) {
            s87Var.M1 = true;
        }
        ld2 ld2Var = qq9Var.E;
        fd2 fd2Var = qq9Var.F;
        View view = this.Y;
        if (view == null || ld2Var == null || fd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (ld2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) ld2Var.getParent();
            if (ld2Var.getBottom() > view2.getPaddingTop() && ld2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            fd2Var.r1(ld2Var, z2, z2);
        } else {
            fd2Var.h2(ld2Var, z2, z2);
        }
    }

    public final void s0() {
        s87 s87Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        qq9 qq9Var = this.a;
        ld2 ld2Var = qq9Var.E;
        rtb resourcesProvider = ld2Var != null ? ld2Var.getResourcesProvider() : null;
        this.c0 = u7d.e(resourcesProvider, qq9Var.D());
        this.a0.k(u7d.a(resourcesProvider, qq9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        x6d x6dVar = (x6d) b7d.a.get(this.Z.url);
        if (x6dVar != null) {
            x6dVar.w = this;
        }
        b7d.u(this.a0);
        boolean z = this.q0 && (s87Var = qq9Var.b) != null && s87Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            ol.d3(new q88((byte) 6, (Object) this, z));
        }
    }

    @Override // m7d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ii0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            ol.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            i7d i7dVar = this.a0;
            if (i7dVar != null) {
                b7d.r(i7dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
