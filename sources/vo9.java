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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vo9 extends lm9 implements r3d {
    public static final AtomicInteger t0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed X;
    public n3d Y;
    public final boolean Z;
    public int a0;
    private final Path b0;
    public final float[] c0;
    public final int d0;
    public s3d e0;
    public boolean f0;
    public long g0;
    public boolean h0;
    public final d89 i0;
    public int j0;
    public int k0;
    public String l0;
    public e4d m0;
    public apb[] n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public boolean r0;
    public float s0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vo9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(pn9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.b0 = new Path();
        this.c0 = new float[8];
        this.d0 = t0.incrementAndGet();
        this.i0 = new d89(this, (byte) 15);
        this.X = pageblockembed;
        this.Z = z;
        this.Y = h3d.h(pageblockembed.url);
        this.j0 = j0();
        String j = h3d.j(pageblockembed.url, this.Y, t0());
        this.l0 = j;
        if (j.equals("placeholder") || this.l0.startsWith("cache of width")) {
            gl.d3(new qn5(pageblockembed.url, t0(), pn9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = h3d.a;
        e3d e3dVar = (e3d) concurrentHashMap.get(str);
        vo9 vo9Var = e3dVar == null ? null : e3dVar.w;
        if (vo9Var != null && vo9Var != this && vo9Var.j0 != this.j0) {
            n0(vo9Var.j0, "new layout, width " + Math.round(vo9Var.t0() / gl.p) + " -> " + Math.round(t0() / gl.p), vo9Var.l0, false);
        }
        e3d e3dVar2 = (e3d) concurrentHashMap.get(pageblockembed.url);
        if (e3dVar2 != null) {
            e3dVar2.w = this;
        }
        y57 y57Var = this.a.b;
        if (this.Y == null || y57Var == null || y57Var.k == null) {
            return;
        }
        if ((y57Var.P2() && !y57Var.O3()) || (!TextUtils.isEmpty(y57Var.k.message) && !y57Var.k.invert_media)) {
            this.Y.j(0.0f, 0.0f, false);
            return;
        }
        if (!y57Var.r1) {
            TLRPC.Message message2 = y57Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || y57Var.Y2())) {
                z2 = true;
                String N3 = ec2.N3(y57Var, y57Var, z2, y57Var.k.edit_date);
                paint = pqb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(gl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(N3));
                message = y57Var.k;
                if ((message.flags & 1024) != 0 && pqb.M3 != null) {
                    String S = sc6.S(null, Math.max(1, message.views));
                    Drawable drawable = pqb.M3;
                    ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + gl.M(10.0f) + ceil);
                }
                this.Y.j(k0(gl.M(23.0f)), k0(s0(ceil, y57Var.O3())), false);
            }
        }
        z2 = false;
        String N32 = ec2.N3(y57Var, y57Var, z2, y57Var.k.edit_date);
        paint = pqb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(N32));
        message = y57Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = sc6.S(null, Math.max(1, message.views));
            Drawable drawable2 = pqb.M3;
            ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + gl.M(10.0f) + ceil);
        }
        this.Y.j(k0(gl.M(23.0f)), k0(s0(ceil, y57Var.O3())), false);
    }

    public static int i0() {
        int i = kha.U0;
        return (gl.M(9.0f) + (i >= 15 ? gl.M(2.0f) : i >= 11 ? gl.M(1.0f) : 0)) - gl.M(2.0f);
    }

    public static float k0(int i) {
        return (float) Math.ceil((i / gl.p) - 0.01f);
    }

    public static int s0(int i, boolean z) {
        return gl.M(4.0f) + gl.M(6.0f) + i + (gl.M(kha.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? gl.M(20.0f) : 0);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return rect.top + this.j0 + rect.bottom;
    }

    @Override // lm9
    public final apb[] K() {
        return this.n0;
    }

    @Override // lm9
    public final boolean P() {
        s3d s3dVar = this.e0;
        if (s3dVar == null || !this.f0 || !s3dVar.w || (s3dVar.L & 3) == 2) {
            return false;
        }
        return s3dVar.z || s3dVar.o();
    }

    @Override // lm9
    public final void S() {
        n3d n3dVar = this.Y;
        TL_iv.pageBlockEmbed pageblockembed = this.X;
        if (n3dVar == null) {
            n3dVar = h3d.h(pageblockembed.url);
            this.Y = n3dVar;
        }
        if (n3dVar == null) {
            return;
        }
        if (this.e0 == null) {
            this.e0 = new s3d(this, gl.p);
        }
        e3d e3dVar = (e3d) h3d.a.get(pageblockembed.url);
        if (e3dVar != null) {
            ArrayList arrayList = e3dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (h3d.p(arrayList) != this) {
                s3d s3dVar = this.e0;
                n3d n3dVar2 = this.Y;
                s3dVar.r();
                s3dVar.p = n3dVar2;
                s3dVar.r = n3dVar2 != null;
                return;
            }
            vo9 vo9Var = e3dVar.y;
            e3dVar.y = this;
            if (vo9Var != null && vo9Var != this && vo9Var.f0 && vo9Var.e0 != null) {
                vo9Var.r0();
                s3d s3dVar2 = vo9Var.e0;
                n3d n3dVar3 = vo9Var.Y;
                s3dVar2.r();
                s3dVar2.p = n3dVar3;
                s3dVar2.r = n3dVar3 != null;
                View view = vo9Var.W;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        q0();
    }

    @Override // lm9
    public final void U() {
        s3d s3dVar;
        if (this.e0 != null) {
            r0();
            this.e0.r();
            e3d e3dVar = (e3d) h3d.a.get(this.X.url);
            if (e3dVar != null) {
                ArrayList arrayList = e3dVar.x;
                arrayList.remove(this);
                if (e3dVar.y == this) {
                    vo9 p = h3d.p(arrayList);
                    e3dVar.y = p;
                    if (p == null || p.f0 || p.W == null || (s3dVar = p.e0) == null || p.Y == null) {
                        return;
                    }
                    s3dVar.r();
                    p.q0();
                    p.W.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // lm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        ec2 ec2Var;
        if (this.e0 == null) {
            return;
        }
        int i2 = this.a0;
        pn9 pn9Var = this.a;
        ec2 ec2Var2 = pn9Var.E;
        lc2 lc2Var = null;
        if (i2 != z3d.e(ec2Var2 != null ? ec2Var2.getResourcesProvider() : null, pn9Var.D())) {
            ec2 ec2Var3 = pn9Var.E;
            kqb resourcesProvider = ec2Var3 != null ? ec2Var3.getResourcesProvider() : null;
            this.a0 = z3d.e(resourcesProvider, pn9Var.D());
            this.Y.k(z3d.a(resourcesProvider, pn9Var.D()));
        }
        this.k0 = Q() ? 0 : Math.max(0, Math.min(i0(), pn9Var.S - gl.M(2.0f)));
        int t02 = t0();
        float f3 = this.j0;
        if (this.p0 != 0 && (ec2Var = pn9Var.E) != null) {
            lc2Var = ec2Var.getTransitionParams();
        }
        if (lc2Var != null) {
            if (lc2Var.x0) {
                this.q0 = true;
                f2 = lc2Var.k0 + 0.0f;
                f3 += lc2Var.j0;
                f = h0() ? lc2Var.j0 : lc2Var.k0;
                if (h0()) {
                    f += this.j0 - j0();
                }
                this.s0 = f3;
                canvas.save();
                canvas.translate(-this.k0, 0.0f);
                this.b0.rewind();
                i = kha.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = gl.M(i);
                int min = Math.min(gl.M(3.0f), M);
                boolean z = this.Z;
                float f4 = (z || pn9Var.A() || (!pn9Var.D() && pn9Var.F())) ? min : M;
                float f5 = (z || (pn9Var.D() && pn9Var.F())) ? min : M;
                float[] fArr = this.c0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.r0 || !pn9Var.D()) ? min : M;
                float f7 = (this.r0 || pn9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = gl.P;
                rectF.set(0.0f, f2, t02, f3);
                this.b0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.b0);
                canvas.translate(0.0f, f);
                if (this.e0.c(canvas, t02) && (view = this.W) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.q0 || SystemClock.uptimeMillis() - this.p0 > 250) {
                this.p0 = 0L;
                this.q0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (h0()) {
        }
        this.s0 = f3;
        canvas.save();
        canvas.translate(-this.k0, 0.0f);
        this.b0.rewind();
        i = kha.U0;
        if (i > 2) {
        }
        int M2 = gl.M(i);
        int min2 = Math.min(gl.M(3.0f), M2);
        boolean z2 = this.Z;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.c0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.r0) {
        }
        if (this.r0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = gl.P;
        rectF2.set(0.0f, f2, t02, f3);
        this.b0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.b0);
        canvas.translate(0.0f, f);
        if (this.e0.c(canvas, t02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        if (this.e0 == null || !this.f0) {
            return false;
        }
        String str = this.X.url;
        e3d e3dVar = h3d.m(str) ? (e3d) h3d.a.get(str) : null;
        if (e3dVar != null && e3dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.k0, 0.0f);
        try {
            return this.e0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.k0, 0.0f);
        }
    }

    @Override // r3d
    public final void d() {
        ec2 ec2Var = this.a.E;
        if (ec2Var == null || ec2Var.fb == null) {
            return;
        }
        try {
            ec2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ec2Var.fb.v(ec2Var, ec2Var.h1, ec2Var.i1);
    }

    @Override // r3d
    public final void f() {
        n3d n3dVar = this.Y;
        x3d d = n3dVar == null ? null : n3dVar.d();
        e4d e4dVar = d == null ? null : d.g;
        if (e4dVar != this.m0) {
            this.m0 = e4dVar;
            if (e4dVar != null) {
                ArrayList arrayList = e4dVar.a;
                this.n0 = new apb[arrayList.size()];
                int i = 0;
                while (true) {
                    apb[] apbVarArr = this.n0;
                    if (i >= apbVarArr.length) {
                        break;
                    }
                    apbVarArr[i] = new kh9(this, (c4d) arrayList.get(i));
                    i++;
                }
            } else {
                this.n0 = null;
            }
            this.a.P();
        }
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // r3d
    public final void h() {
        d89 d89Var = this.i0;
        gl.r(d89Var);
        if (this.h0) {
            if (SystemClock.uptimeMillis() - this.g0 < 1500) {
                gl.e3(d89Var, 200L);
                return;
            } else {
                if (j0() != this.j0) {
                    p0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.Y.e()) {
            gl.e3(d89Var, 1500L);
            return;
        }
        this.h0 = true;
        this.g0 = SystemClock.uptimeMillis();
        if (j0() != this.j0) {
            p0("on screen, loaded", true);
        }
    }

    public final boolean h0() {
        boolean z;
        String str = this.X.url;
        n3d n3dVar = this.Y;
        ConcurrentHashMap concurrentHashMap = h3d.a;
        if (n3dVar != null && n3dVar.h > 0) {
            return n3dVar.k;
        }
        e3d e3dVar = h3d.m(str) ? (e3d) h3d.a.get(str) : null;
        f3d f3dVar = e3dVar != null ? (f3d) h3d.b.get(e3dVar.a()) : null;
        if (f3dVar != null) {
            synchronized (f3dVar) {
                if (!f3dVar.a.isEmpty() && ((int[]) f3dVar.a.get(0)).length > 2) {
                    if (((int[]) f3dVar.a.get(0))[2] != 0) {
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

    public final int j0() {
        return h3d.c(this.X.url, this.Y, t0());
    }

    public final float l0() {
        return this.b.top + this.s0;
    }

    public final float m0() {
        return t0() + (this.b.left - this.k0);
    }

    public final void n0(int i, String str, String str2, boolean z) {
        String str3;
        if (g11.a) {
            long j = -1;
            long uptimeMillis = this.f0 ? SystemClock.uptimeMillis() - this.g0 : -1L;
            s3d s3dVar = this.e0;
            if (s3dVar != null && s3dVar.s != 0) {
                j = SystemClock.uptimeMillis() - s3dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.X.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / gl.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.j0 / gl.p));
            sb.append(" (");
            sb.append(this.l0);
            sb.append("), width ");
            sb.append(Math.round(t0() / gl.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.W != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? km8.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.Y != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.Y.p);
                sb2.append(this.Y.f != null ? " (snapshot)" : "");
                z zVar = this.Y.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = km8.n(j, ", touched ", " ms ago");
            }
            ck9.s(str4, sb);
        }
    }

    public final void o0(String str) {
        if (this.W != null) {
            n3d n3dVar = this.Y;
            if ((n3dVar == null || n3dVar.h <= 0) && j0() != this.j0) {
                p0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int j0 = j0();
        int i = this.j0;
        if (j0 == i) {
            return;
        }
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = h3d.j(this.X.url, this.Y, t0());
        n0(i, "away: ".concat(str), str2, false);
        pn9 pn9Var = this.a;
        pn9Var.P();
        y57 y57Var = pn9Var.b;
        if (y57Var != null) {
            y57Var.M1 = true;
        }
        this.o0 = true;
    }

    public final void p0(String str, boolean z) {
        int j0 = j0();
        int i = this.j0;
        boolean z2 = false;
        boolean z3 = j0 != i;
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = h3d.j(this.X.url, this.Y, t0());
        pn9 pn9Var = this.a;
        if (z3) {
            n0(i, str, str2, z);
            pn9Var.P();
            if (z) {
                this.p0 = SystemClock.uptimeMillis();
                this.q0 = false;
            }
        }
        y57 y57Var = pn9Var.b;
        if (y57Var != null) {
            y57Var.M1 = true;
        }
        ec2 ec2Var = pn9Var.E;
        yb2 yb2Var = pn9Var.F;
        View view = this.W;
        if (view == null || ec2Var == null || yb2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !h0() && (ec2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) ec2Var.getParent();
            if (ec2Var.getBottom() > view2.getPaddingTop() && ec2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            yb2Var.r1(ec2Var, z2, z2);
        } else {
            yb2Var.h2(ec2Var, z2, z2);
        }
    }

    public final void q0() {
        y57 y57Var;
        this.f0 = true;
        this.g0 = SystemClock.uptimeMillis();
        this.h0 = this.Y.e();
        this.Y.m(t0());
        pn9 pn9Var = this.a;
        ec2 ec2Var = pn9Var.E;
        kqb resourcesProvider = ec2Var != null ? ec2Var.getResourcesProvider() : null;
        this.a0 = z3d.e(resourcesProvider, pn9Var.D());
        this.Y.k(z3d.a(resourcesProvider, pn9Var.D()));
        this.e0.b(this.Y);
        this.e0.q(true);
        e3d e3dVar = (e3d) h3d.a.get(this.X.url);
        if (e3dVar != null) {
            e3dVar.w = this;
        }
        h3d.u(this.Y);
        boolean z = this.o0 && (y57Var = pn9Var.b) != null && y57Var.M1;
        this.o0 = false;
        if (z || j0() != this.j0) {
            gl.d3(new q58((byte) 6, (Object) this, z));
        }
    }

    public final void r0() {
        if (this.f0) {
            this.f0 = false;
            gl.r(this.i0);
            this.e0.q(false);
            this.e0.r();
            n3d n3dVar = this.Y;
            if (n3dVar != null) {
                h3d.r(n3dVar);
            }
        }
    }

    @Override // r3d
    public final void setCursor(String str) {
        View view = this.W;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        lh0.k(view, str);
    }

    public final int t0() {
        return this.c + (i0() << 1);
    }
}
