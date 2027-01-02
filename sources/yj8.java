// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yj8 extends Drawable implements ar3 {
    public final wn0 H;
    public final RadialProgress2 I;
    public n57 J;
    public final yq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final wo a;
    public final ee0 b;
    public final ImageReceiver c;
    public final View d;
    public final int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public Drawable s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public yj8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new yq((byte) 13, false);
        this.e = i;
        this.d = view;
        this.H = new wn0(380L, view, q33.h);
        wo woVar = new wo(false, false, false);
        this.a = woVar;
        woVar.b = 21;
        woVar.w(pm.M(11.0f));
        woVar.setCallback(view);
        this.b = new ee0(i, view, pm.M(18.0f), pm.M(8.33f), pm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(18.0f));
        radialProgress2.d = -1;
        this.M = cr3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        qnc y = sc4.y(photo.sizes, 40, false, null, false);
        qnc y2 = sc4.y(photo.sizes, pm.M(36.0f), false, y, true);
        this.c.X(vo5.f(y2, photo), "36_36", vo5.f(y, photo), "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
    }

    public final void b(boolean z) {
        if (this.J.B4() || this.J.m3()) {
            return;
        }
        if (TextUtils.isEmpty(this.L) || !sc4.I(this.e).V(this.L)) {
            g(this.w ? 0 : 4, z);
        } else {
            g(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = pm.M(this.f ? 56.33f : 19.0f);
        if (this.H.e > 0.0f) {
            i86 i86Var = this.b.c.d;
            float f = i86Var.c.a;
            int i = (int) i86Var.f.a;
            int Y1 = (bounds.right - M) - pm.Y1(f, pm.M(2.0f), pm.M(4.0f) + i);
            if (f > 0.0f) {
                ee0 ee0Var = this.b;
                ee0Var.i = (int) (this.H.e * 255.0f);
                ee0Var.setBounds((bounds.right - M) - i, bounds.bottom - pm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - pm.M(21.33f);
            wo woVar = this.a;
            woVar.C = (int) (this.H.e * 255.0f);
            woVar.setBounds(bounds.left, pm.M(15.0f) + M2, Y1, M2 - pm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = pm.M(36.0f);
            Rect rect = pm.Q;
            rect.set(tm6.B(9.0f, bounds.right, M3), tm6.B(4.0f, bounds.bottom, M3), bounds.right - pm.M(9.0f), bounds.bottom - pm.M(4.0f));
            RectF rectF = pm.P;
            rectF.set(rect);
            this.I.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.h0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), this.x);
                } else {
                    this.y.setColor(im2.p(eve.v0(null, this.J.c4() ? eve.Qc : eve.Pc, false), 16));
                    canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = b50.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                yq yqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = eve.v0(null, this.J.c4() ? eve.dc : eve.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                yqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) yqVar.c;
                if (porterDuffColorFilter == null || yqVar.b != v0 || ((PorterDuff.Mode) yqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    yqVar.c = porterDuffColorFilter;
                    yqVar.b = v0;
                    yqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                sr3.e(this.s, rectF.centerX(), rectF.centerY(), pm.M(24.0f), pm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ee0 ee0Var = this.b;
        float c = this.a.c() + ee0Var.c.d.f.a;
        float M = ee0Var.c.d.c.a * pm.M(4.0f);
        float f2 = this.H.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.O > 0 ? pm.M((r2 * 9.34f) + 8.66f) : 0);
    }

    @Override // ar3
    public final void f(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        g(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void g(int i, boolean z) {
        if (this.P != i) {
            this.P = i;
            this.I.setIcon(i, true, z);
        }
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(n57 n57Var, fec fecVar, Object obj, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        dwb dwbVar;
        this.J = n57Var;
        String str2 = this.L;
        this.N = false;
        this.L = null;
        ImageReceiver imageReceiver2 = this.c;
        if (fecVar != null && !(fecVar instanceof nec)) {
            this.r = false;
            this.n = false;
            this.w = false;
            z2 = true;
            if (fecVar instanceof ifc) {
                xcd xcdVar = ((ifc) fecVar).webpage;
                this.n = true;
                TLRPC.Photo photo = xcdVar.photo;
                if (photo != null) {
                    this.r = true;
                    a(photo, obj);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(fecVar instanceof zec)) {
                    if (fecVar instanceof kec) {
                        kec kecVar = (kec) fecVar;
                        dsb dsbVar = kecVar.document;
                        if (dsbVar != null) {
                            this.L = !TextUtils.isEmpty(str) ? str : n57.Y0(fecVar);
                            if (n57.Y4(kecVar.document)) {
                                qnc y = sc4.y(dsbVar.thumbs, 40, false, null, false);
                                qnc y2 = sc4.y(dsbVar.thumbs, pm.M(36.0f), false, y, true);
                                this.w = true;
                                this.N = true;
                                vo5 f = vo5.f(y2, dsbVar);
                                vo5 f2 = vo5.f(y, dsbVar);
                                imageReceiver = imageReceiver2;
                                imageReceiver.X(f, "36_36", f2, "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = n57.H4(dsbVar) || n57.b5(dsbVar);
                                boolean W2 = n57.W2(dsbVar, true);
                                if (z4 || W2) {
                                    imageReceiver.a0(vo5.b(dsbVar), "36_36", iuh.e(dsbVar, eve.Wc, 1.0f, null), dsbVar.size, z4 ? "webp" : null, obj, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((fecVar instanceof pec) || (fecVar instanceof gfc)) && (dwbVar = fecVar.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(pm.p));
                        int i = k6g.i;
                        vo5 p = vo5.p(k6g.a(dwbVar.lat, dwbVar._long, dwbVar.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.Y(p, null, null, null, null, obj, 0);
                    } else {
                        imageReceiver = imageReceiver2;
                        z2 = false;
                    }
                    this.h = z2;
                    if (!z2) {
                        imageReceiver.f();
                    }
                    z3 = this.w;
                    RadialProgress2 radialProgress2 = this.I;
                    if (z3) {
                        radialProgress2.setColors(0, 0, eve.v0(null, eve.Ye, false), eve.v0(null, eve.Ze, false));
                    } else {
                        int i2 = eve.We;
                        int v0 = eve.v0(null, i2, false);
                        int i3 = eve.Xe;
                        int v02 = eve.v0(null, i3, false);
                        int i4 = eve.Ye;
                        int v03 = eve.v0(null, i4, false);
                        int i5 = eve.Ze;
                        radialProgress2.setColors(v0, v02, v03, eve.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.L)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            cr3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.L)) {
                            cr3.q(i6).a(this.L, null, this);
                        }
                    }
                    b(z);
                }
                zec zecVar = (zec) fecVar;
                this.N = true;
                this.L = !TextUtils.isEmpty(str) ? str : n57.Y0(fecVar);
                a(zecVar.photo, obj);
            }
            imageReceiver = imageReceiver2;
            this.h = z2;
            if (!z2) {
            }
            z3 = this.w;
            RadialProgress2 radialProgress22 = this.I;
            if (z3) {
            }
            if (!TextUtils.equals(str2, this.L)) {
            }
            b(z);
        }
        imageReceiver = imageReceiver2;
        z2 = false;
        this.h = z2;
        if (!z2) {
        }
        z3 = this.w;
        RadialProgress2 radialProgress222 = this.I;
        if (z3) {
        }
        if (!TextUtils.equals(str2, this.L)) {
        }
        b(z);
    }

    public final void i(ArrayList arrayList, boolean z) {
        this.O = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? md6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // ar3
    public final void o(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        g(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // ar3
    public final void F(boolean z) {
    }

    @Override // ar3
    public final void T(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
