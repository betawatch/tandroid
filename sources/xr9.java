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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xr9 extends np9 implements n7d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public j7d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public o7d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final n99 k0;
    public int l0;
    public int m0;
    public String n0;
    public z7d o0;
    public jsb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xr9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(rq9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new n99(this, (byte) 19);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = c7d.h(pageblockembed.url);
        this.l0 = l0();
        String j = c7d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            pl.e3(new mq5(pageblockembed.url, v0(), rq9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = c7d.a;
        z6d z6dVar = (z6d) concurrentHashMap.get(str);
        xr9 xr9Var = z6dVar == null ? null : z6dVar.w;
        if (xr9Var != null && xr9Var != this && xr9Var.l0 != this.l0) {
            p0(xr9Var.l0, "new layout, width " + Math.round(xr9Var.v0() / pl.p) + " -> " + Math.round(v0() / pl.p), xr9Var.n0, false);
        }
        z6d z6dVar2 = (z6d) concurrentHashMap.get(pageblockembed.url);
        if (z6dVar2 != null) {
            z6dVar2.w = this;
        }
        u87 u87Var = this.a.b;
        if (this.a0 == null || u87Var == null || u87Var.k == null) {
            return;
        }
        if ((u87Var.Q2() && !u87Var.P3()) || (!TextUtils.isEmpty(u87Var.k.message) && !u87Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!u87Var.r1) {
            TLRPC.Message message2 = u87Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || u87Var.Z2())) {
                z2 = true;
                String O3 = md2.O3(u87Var, u87Var, z2, u87Var.k.edit_date);
                paint = wtb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(pl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(O3));
                message = u87Var.k;
                if ((message.flags & 1024) != 0 && wtb.M3 != null) {
                    String S = qf6.S(null, Math.max(1, message.views));
                    Drawable drawable = wtb.M3;
                    ceil = (int) ((((paint.getTextSize() - pl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + pl.M(10.0f) + ceil);
                }
                this.a0.j(m0(pl.M(23.0f)), m0(u0(ceil, u87Var.P3())), false);
            }
        }
        z2 = false;
        String O32 = md2.O3(u87Var, u87Var, z2, u87Var.k.edit_date);
        paint = wtb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(O32));
        message = u87Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = qf6.S(null, Math.max(1, message.views));
            Drawable drawable2 = wtb.M3;
            ceil = (int) ((((paint.getTextSize() - pl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + pl.M(10.0f) + ceil);
        }
        this.a0.j(m0(pl.M(23.0f)), m0(u0(ceil, u87Var.P3())), false);
    }

    public static int k0() {
        int i = mka.T0;
        return (pl.M(9.0f) + (i >= 15 ? pl.M(2.0f) : i >= 11 ? pl.M(1.0f) : 0)) - pl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return pl.M(4.0f) + pl.M(6.0f) + i + (pl.M(mka.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? pl.M(20.0f) : 0);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // np9
    public final jsb[] M() {
        return this.p0;
    }

    @Override // np9
    public final boolean R() {
        o7d o7dVar = this.g0;
        if (o7dVar == null || !this.h0 || !o7dVar.w || (o7dVar.L & 3) == 2) {
            return false;
        }
        return o7dVar.z || o7dVar.o();
    }

    @Override // np9
    public final void U() {
        j7d j7dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (j7dVar == null) {
            j7dVar = c7d.h(pageblockembed.url);
            this.a0 = j7dVar;
        }
        if (j7dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new o7d(this, pl.p);
        }
        z6d z6dVar = (z6d) c7d.a.get(pageblockembed.url);
        if (z6dVar != null) {
            ArrayList arrayList = z6dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (c7d.p(arrayList) != this) {
                o7d o7dVar = this.g0;
                j7d j7dVar2 = this.a0;
                o7dVar.r();
                o7dVar.p = j7dVar2;
                o7dVar.r = j7dVar2 != null;
                return;
            }
            xr9 xr9Var = z6dVar.y;
            z6dVar.y = this;
            if (xr9Var != null && xr9Var != this && xr9Var.h0 && xr9Var.g0 != null) {
                xr9Var.t0();
                o7d o7dVar2 = xr9Var.g0;
                j7d j7dVar3 = xr9Var.a0;
                o7dVar2.r();
                o7dVar2.p = j7dVar3;
                o7dVar2.r = j7dVar3 != null;
                View view = xr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // np9
    public final void W() {
        o7d o7dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            z6d z6dVar = (z6d) c7d.a.get(this.Z.url);
            if (z6dVar != null) {
                ArrayList arrayList = z6dVar.x;
                arrayList.remove(this);
                if (z6dVar.y == this) {
                    xr9 p = c7d.p(arrayList);
                    z6dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (o7dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    o7dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // np9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        md2 md2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        rq9 rq9Var = this.a;
        md2 md2Var2 = rq9Var.E;
        td2 td2Var = null;
        if (i2 != u7d.e(md2Var2 != null ? md2Var2.getResourcesProvider() : null, rq9Var.D())) {
            md2 md2Var3 = rq9Var.E;
            stb resourcesProvider = md2Var3 != null ? md2Var3.getResourcesProvider() : null;
            this.c0 = u7d.e(resourcesProvider, rq9Var.D());
            this.a0.k(u7d.a(resourcesProvider, rq9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), rq9Var.S - pl.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (md2Var = rq9Var.E) != null) {
            td2Var = md2Var.getTransitionParams();
        }
        if (td2Var != null) {
            if (td2Var.x0) {
                this.s0 = true;
                f2 = td2Var.k0 + 0.0f;
                f3 += td2Var.j0;
                f = j0() ? td2Var.j0 : td2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = mka.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = pl.M(i);
                int min = Math.min(pl.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || rq9Var.A() || (!rq9Var.D() && rq9Var.F())) ? min : M;
                float f5 = (z || (rq9Var.D() && rq9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !rq9Var.D()) ? min : M;
                float f7 = (this.t0 || rq9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = pl.P;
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
        i = mka.T0;
        if (i > 2) {
        }
        int M2 = pl.M(i);
        int min2 = Math.min(pl.M(3.0f), M2);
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
        RectF rectF2 = pl.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        z6d z6dVar = c7d.m(str) ? (z6d) c7d.a.get(str) : null;
        if (z6dVar != null && z6dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // n7d
    public final void d() {
        md2 md2Var = this.a.E;
        if (md2Var == null || md2Var.ib == null) {
            return;
        }
        try {
            md2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        md2Var.ib.v(md2Var, md2Var.h1, md2Var.i1);
    }

    @Override // n7d
    public final void i() {
        j7d j7dVar = this.a0;
        s7d d = j7dVar == null ? null : j7dVar.d();
        z7d z7dVar = d == null ? null : d.g;
        if (z7dVar != this.o0) {
            this.o0 = z7dVar;
            if (z7dVar != null) {
                ArrayList arrayList = z7dVar.a;
                this.p0 = new jsb[arrayList.size()];
                int i = 0;
                while (true) {
                    jsb[] jsbVarArr = this.p0;
                    if (i >= jsbVarArr.length) {
                        break;
                    }
                    jsbVarArr[i] = new lk9(this, (x7d) arrayList.get(i));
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
        j7d j7dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = c7d.a;
        if (j7dVar != null && j7dVar.h > 0) {
            return j7dVar.k;
        }
        z6d z6dVar = c7d.m(str) ? (z6d) c7d.a.get(str) : null;
        a7d a7dVar = z6dVar != null ? (a7d) c7d.b.get(z6dVar.a()) : null;
        if (a7dVar != null) {
            synchronized (a7dVar) {
                if (!a7dVar.a.isEmpty() && ((int[]) a7dVar.a.get(0)).length > 2) {
                    if (((int[]) a7dVar.a.get(0))[2] != 0) {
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

    @Override // n7d
    public final void k() {
        n99 n99Var = this.k0;
        pl.r(n99Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                pl.f3(n99Var, 200L);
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
            pl.f3(n99Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return c7d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (e21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            o7d o7dVar = this.g0;
            if (o7dVar != null && o7dVar.s != 0) {
                j = SystemClock.uptimeMillis() - o7dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / pl.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / pl.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / pl.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? op8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = op8.n(j, ", touched ", " ms ago");
            }
            ep9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            j7d j7dVar = this.a0;
            if ((j7dVar == null || j7dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = c7d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        rq9 rq9Var = this.a;
        rq9Var.P();
        u87 u87Var = rq9Var.b;
        if (u87Var != null) {
            u87Var.M1 = true;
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
        this.n0 = c7d.j(this.Z.url, this.a0, v0());
        rq9 rq9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            rq9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        u87 u87Var = rq9Var.b;
        if (u87Var != null) {
            u87Var.M1 = true;
        }
        md2 md2Var = rq9Var.E;
        gd2 gd2Var = rq9Var.F;
        View view = this.Y;
        if (view == null || md2Var == null || gd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (md2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) md2Var.getParent();
            if (md2Var.getBottom() > view2.getPaddingTop() && md2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            gd2Var.r1(md2Var, z2, z2);
        } else {
            gd2Var.h2(md2Var, z2, z2);
        }
    }

    public final void s0() {
        u87 u87Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        rq9 rq9Var = this.a;
        md2 md2Var = rq9Var.E;
        stb resourcesProvider = md2Var != null ? md2Var.getResourcesProvider() : null;
        this.c0 = u7d.e(resourcesProvider, rq9Var.D());
        this.a0.k(u7d.a(resourcesProvider, rq9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        z6d z6dVar = (z6d) c7d.a.get(this.Z.url);
        if (z6dVar != null) {
            z6dVar.w = this;
        }
        c7d.u(this.a0);
        boolean z = this.q0 && (u87Var = rq9Var.b) != null && u87Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            pl.e3(new r88((byte) 6, (Object) this, z));
        }
    }

    @Override // n7d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ji0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            pl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            j7d j7dVar = this.a0;
            if (j7dVar != null) {
                c7d.r(j7dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
