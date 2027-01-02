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
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yl9 extends wj9 implements v9g {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final hjc c0;
    public r9g d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public w9g j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final vf9 n0;
    public int o0;
    public int p0;
    public String q0;
    public hag r0;
    public ote[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yl9(al9 al9Var, Rect rect, int i, hjc hjcVar, boolean z) {
        super(al9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        a9c a9cVar;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new vf9(this, (byte) 8);
        this.c0 = hjcVar;
        this.e0 = z;
        this.d0 = l9g.h(hjcVar.url);
        this.o0 = l0();
        String j = l9g.j(hjcVar.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            pm.h3(new eo5(hjcVar.url, v0(), al9Var.D()));
        }
        String str = hjcVar.url;
        ConcurrentHashMap concurrentHashMap = l9g.a;
        i9g i9gVar = (i9g) concurrentHashMap.get(str);
        yl9 yl9Var = i9gVar == null ? null : i9gVar.w;
        if (yl9Var != null && yl9Var != this && yl9Var.o0 != this.o0) {
            p0(yl9Var.o0, "new layout, width " + Math.round(yl9Var.v0() / pm.p) + " -> " + Math.round(v0() / pm.p), yl9Var.q0, false);
        }
        i9g i9gVar2 = (i9g) concurrentHashMap.get(hjcVar.url);
        if (i9gVar2 != null) {
            i9gVar2.w = this;
        }
        n57 n57Var = this.a.b;
        if (this.d0 == null || n57Var == null || n57Var.k == null) {
            return;
        }
        if ((yda.B0 && !n57Var.c4()) || (!TextUtils.isEmpty(n57Var.k.message) && !n57Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!n57Var.r1) {
            a9c a9cVar2 = n57Var.k;
            if (!a9cVar2.edit_hide && ((a9cVar2.flags & 32768) != 0 || n57Var.m3())) {
                z2 = true;
                String i4 = nb2.i4(n57Var, n57Var, z2, n57Var.k.edit_date);
                paint = eve.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(pm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(i4));
                a9cVar = n57Var.k;
                if ((a9cVar.flags & 1024) != 0 && eve.G3 != null) {
                    String S = md6.S(null, Math.max(1, a9cVar.views));
                    Drawable drawable = eve.G3;
                    ceil = (int) ((((paint.getTextSize() - pm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + pm.M(10.0f) + ceil);
                }
                this.d0.j(m0(pm.M(23.0f)), m0(u0(ceil, n57Var.c4())), false);
            }
        }
        z2 = false;
        String i42 = nb2.i4(n57Var, n57Var, z2, n57Var.k.edit_date);
        paint = eve.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(i42));
        a9cVar = n57Var.k;
        if ((a9cVar.flags & 1024) != 0) {
            String S2 = md6.S(null, Math.max(1, a9cVar.views));
            Drawable drawable2 = eve.G3;
            ceil = (int) ((((paint.getTextSize() - pm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + pm.M(10.0f) + ceil);
        }
        this.d0.j(m0(pm.M(23.0f)), m0(u0(ceil, n57Var.c4())), false);
    }

    public static int k0() {
        int i = yda.U0;
        return (pm.M(9.0f) + (i >= 15 ? pm.M(2.0f) : i >= 11 ? pm.M(1.0f) : 0)) - pm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return pm.M(4.0f) + pm.M(6.0f) + i + (pm.M(yda.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? pm.M(20.0f) : 0);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // wj9
    public final ote[] M() {
        return this.s0;
    }

    @Override // wj9
    public final boolean Q() {
        w9g w9gVar = this.j0;
        if (w9gVar == null || !this.k0 || !w9gVar.w || (w9gVar.L & 3) == 2) {
            return false;
        }
        return w9gVar.z || w9gVar.o();
    }

    @Override // wj9
    public final void U() {
        r9g r9gVar = this.d0;
        hjc hjcVar = this.c0;
        if (r9gVar == null) {
            r9gVar = l9g.h(hjcVar.url);
            this.d0 = r9gVar;
        }
        if (r9gVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new w9g(this, pm.p);
        }
        i9g i9gVar = (i9g) l9g.a.get(hjcVar.url);
        if (i9gVar != null) {
            ArrayList arrayList = i9gVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (l9g.p(arrayList) != this) {
                w9g w9gVar = this.j0;
                r9g r9gVar2 = this.d0;
                w9gVar.r();
                w9gVar.p = r9gVar2;
                w9gVar.r = r9gVar2 != null;
                return;
            }
            yl9 yl9Var = i9gVar.y;
            i9gVar.y = this;
            if (yl9Var != null && yl9Var != this && yl9Var.k0 && yl9Var.j0 != null) {
                yl9Var.t0();
                w9g w9gVar2 = yl9Var.j0;
                r9g r9gVar3 = yl9Var.d0;
                w9gVar2.r();
                w9gVar2.p = r9gVar3;
                w9gVar2.r = r9gVar3 != null;
                View view = yl9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // wj9
    public final void W() {
        w9g w9gVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            i9g i9gVar = (i9g) l9g.a.get(this.c0.url);
            if (i9gVar != null) {
                ArrayList arrayList = i9gVar.x;
                arrayList.remove(this);
                if (i9gVar.y == this) {
                    yl9 p = l9g.p(arrayList);
                    i9gVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (w9gVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    w9gVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // wj9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        nb2 nb2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        al9 al9Var = this.a;
        nb2 nb2Var2 = al9Var.E;
        tb2 tb2Var = null;
        if (i2 != cag.e(nb2Var2 != null ? nb2Var2.getResourcesProvider() : null, al9Var.D())) {
            nb2 nb2Var3 = al9Var.E;
            ave resourcesProvider = nb2Var3 != null ? nb2Var3.getResourcesProvider() : null;
            this.f0 = cag.e(resourcesProvider, al9Var.D());
            this.d0.k(cag.a(resourcesProvider, al9Var.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), al9Var.S - pm.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (nb2Var = al9Var.E) != null) {
            tb2Var = nb2Var.getTransitionParams();
        }
        if (tb2Var != null) {
            if (tb2Var.x0) {
                this.v0 = true;
                f2 = tb2Var.k0 + 0.0f;
                f3 += tb2Var.j0;
                f = j0() ? tb2Var.j0 : tb2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = yda.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = pm.M(i);
                int min = Math.min(pm.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || al9Var.A() || (!al9Var.D() && al9Var.F())) ? min : M;
                float f5 = (z || (al9Var.D() && al9Var.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !al9Var.D()) ? min : M;
                float f7 = (this.w0 || al9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = pm.P;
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
        i = yda.U0;
        if (i > 2) {
        }
        int M2 = pm.M(i);
        int min2 = Math.min(pm.M(3.0f), M2);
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
        RectF rectF2 = pm.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        i9g i9gVar = l9g.m(str) ? (i9g) l9g.a.get(str) : null;
        if (i9gVar != null && i9gVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // v9g
    public final void d() {
        nb2 nb2Var = this.a.E;
        if (nb2Var == null || nb2Var.Eb == null) {
            return;
        }
        try {
            nb2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        nb2Var.Eb.L(nb2Var, nb2Var.k1, nb2Var.l1);
    }

    @Override // v9g
    public final void i() {
        r9g r9gVar = this.d0;
        aag d = r9gVar == null ? null : r9gVar.d();
        hag hagVar = d == null ? null : d.g;
        if (hagVar != this.r0) {
            this.r0 = hagVar;
            if (hagVar != null) {
                ArrayList arrayList = hagVar.a;
                this.s0 = new ote[arrayList.size()];
                int i = 0;
                while (true) {
                    ote[] oteVarArr = this.s0;
                    if (i >= oteVarArr.length) {
                        break;
                    }
                    oteVarArr[i] = new mf9(this, (fag) arrayList.get(i));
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
        r9g r9gVar = this.d0;
        ConcurrentHashMap concurrentHashMap = l9g.a;
        if (r9gVar != null && r9gVar.h > 0) {
            return r9gVar.k;
        }
        i9g i9gVar = l9g.m(str) ? (i9g) l9g.a.get(str) : null;
        j9g j9gVar = i9gVar != null ? (j9g) l9g.b.get(i9gVar.a()) : null;
        if (j9gVar != null) {
            synchronized (j9gVar) {
                if (!j9gVar.a.isEmpty() && ((int[]) j9gVar.a.get(0)).length > 2) {
                    if (((int[]) j9gVar.a.get(0))[2] != 0) {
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

    @Override // v9g
    public final void k() {
        vf9 vf9Var = this.n0;
        pm.r(vf9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                pm.i3(vf9Var, 200L);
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
            pm.i3(vf9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return l9g.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (i21.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            w9g w9gVar = this.j0;
            if (w9gVar != null && w9gVar.s != 0) {
                j = SystemClock.uptimeMillis() - w9gVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / pm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / pm.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / pm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? qm8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = qm8.n(j, ", touched ", " ms ago");
            }
            s98.q(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            r9g r9gVar = this.d0;
            if ((r9gVar == null || r9gVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = l9g.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        al9 al9Var = this.a;
        al9Var.P();
        n57 n57Var = al9Var.b;
        if (n57Var != null) {
            n57Var.M1 = true;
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
        this.q0 = l9g.j(this.c0.url, this.d0, v0());
        al9 al9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            al9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        n57 n57Var = al9Var.b;
        if (n57Var != null) {
            n57Var.M1 = true;
        }
        nb2 nb2Var = al9Var.E;
        gb2 gb2Var = al9Var.F;
        View view = this.b0;
        if (view == null || nb2Var == null || gb2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (nb2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) nb2Var.getParent();
            if (nb2Var.getBottom() > view2.getPaddingTop() && nb2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            gb2Var.b2(nb2Var, z2, z2);
        } else {
            gb2Var.V2(nb2Var, z2, z2);
        }
    }

    public final void s0() {
        n57 n57Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        al9 al9Var = this.a;
        nb2 nb2Var = al9Var.E;
        ave resourcesProvider = nb2Var != null ? nb2Var.getResourcesProvider() : null;
        this.f0 = cag.e(resourcesProvider, al9Var.D());
        this.d0.k(cag.a(resourcesProvider, al9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        i9g i9gVar = (i9g) l9g.a.get(this.c0.url);
        if (i9gVar != null) {
            i9gVar.w = this;
        }
        l9g.u(this.d0);
        boolean z = this.t0 && (n57Var = al9Var.b) != null && n57Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            pm.h3(new hu7((Object) this, z, (byte) 8));
        }
    }

    @Override // v9g
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        dj0.v(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            pm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            r9g r9gVar = this.d0;
            if (r9gVar != null) {
                l9g.r(r9gVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
