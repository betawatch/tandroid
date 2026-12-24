// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vu9 extends wu9 implements mt3, tw7 {
    public final fc7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final n9a c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public final TextPaint f0;
    public StaticLayout g0;
    public StaticLayout h0;
    public StaticLayout i0;
    public String j0;
    public float k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean s0;
    public final RectF t0;
    public byte u0;
    public int v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public final int z0;

    public vu9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(aw9Var, rect, i);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        this.f0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.l0 = M;
        int M2 = bm.M(9.0f);
        this.m0 = M2;
        int M3 = bm.M(44.0f);
        this.n0 = M3;
        this.r0 = -1;
        this.t0 = new RectF();
        this.v0 = -1;
        fc7 fc7Var = (fc7) aw9Var.m.get(pageblockaudio);
        this.Z = fc7Var;
        this.a0 = fc7Var != null ? fc7Var.I0() : null;
        this.z0 = ot3.q(aw9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.o(M - bm.M(2.0f), M2 - bm.M(2.0f), bm.M(2.0f) + M + M3, bm.M(2.0f) + M2 + M3);
        n9a n9aVar = new n9a(null);
        this.c0 = n9aVar;
        n9aVar.h = new gh9((Object) this, (byte) 9);
        n0();
        o0(false);
    }

    @Override // mt3
    public final void C(boolean z) {
        o0(true);
    }

    @Override // wu9
    public final int K() {
        return L();
    }

    @Override // mt3
    public final void N(String str) {
        this.b0.n(true, 1.0f);
        o0(true);
    }

    @Override // wu9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // wu9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.l(view);
            this.c0.s = this.Y;
        }
        this.k0 = MediaController.y().H(this.Z) ? 1.0f : 0.0f;
        o0(false);
        aw9 aw9Var = this.a;
        int i = aw9Var.a;
        int i2 = aw9Var.a;
        xw7.f(i).b(this, xw7.j2);
        xw7.f(i2).b(this, xw7.h2);
        xw7.f(i2).b(this, xw7.i2);
        xw7.f(i2).b(this, xw7.g2);
    }

    @Override // wu9
    public final void W() {
        aw9 aw9Var = this.a;
        ot3.q(aw9Var.a).v(this);
        int i = aw9Var.a;
        xw7.f(i).n(this, xw7.j2);
        xw7.f(i).n(this, xw7.h2);
        xw7.f(i).n(this, xw7.i2);
        xw7.f(i).n(this, xw7.g2);
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        Drawable drawable;
        fc7 fc7Var = this.Z;
        if (fc7Var == null || this.a0 == null) {
            return;
        }
        int i = this.r0;
        int i2 = this.c;
        aw9 aw9Var = this.a;
        if (i != i2 + aw9Var.S + aw9Var.T || this.s0 != j0()) {
            n0();
        }
        canvas.save();
        canvas.translate(-aw9Var.S, 0.0f);
        int i3 = aw9Var.D() ? p0c.yc : p0c.Te;
        int i4 = aw9Var.D() ? p0c.zc : p0c.Ue;
        int i5 = aw9Var.D() ? p0c.Ab : p0c.fd;
        int i6 = aw9Var.D() ? p0c.Bb : p0c.gd;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.f(i3, i4, i5, i6);
        radialProgress2.d = p0c.u0(aw9Var.D() ? p0c.oc : p0c.me, aw9Var.D);
        radialProgress2.k(p0c.u0(aw9Var.D() ? p0c.yc : p0c.Te, aw9Var.D));
        radialProgress2.draw(canvas);
        boolean H = MediaController.y().H(fc7Var);
        float f = this.k0;
        if (H) {
            if (f != 1.0f) {
                this.k0 = Math.min(1.0f, f + 0.16f);
                View view = this.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        } else if (f != 0.0f) {
            this.k0 = Math.max(0.0f, f - 0.16f);
            View view2 = this.Y;
            if (view2 != null) {
                view2.invalidate();
            }
        }
        int u0 = p0c.u0(aw9Var.D() ? p0c.hc : p0c.fe, aw9Var.D);
        int u02 = p0c.u0(aw9Var.D() ? p0c.ic : p0c.ge, aw9Var.D);
        int u03 = p0c.u0(aw9Var.D() ? p0c.kc : p0c.ie, aw9Var.D);
        int u04 = p0c.u0(aw9Var.D() ? p0c.kc : p0c.ie, aw9Var.D);
        int u05 = p0c.u0(aw9Var.D() ? p0c.jc : p0c.he, aw9Var.D);
        n9a n9aVar = this.c0;
        n9aVar.f(u0, u02, u03, u04, u05);
        float f2 = this.k0;
        int i7 = this.l0;
        if (f2 > 0.0f) {
            if (f2 != 1.0f) {
                canvas.saveLayerAlpha(this.o0, this.p0, bm.M(24.0f) + r2 + this.q0, bm.M(30.0f) + this.p0, (int) (this.k0 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(this.o0, this.p0);
            n9aVar.b(canvas);
            canvas.restore();
            if (this.i0 != null) {
                int u06 = p0c.u0(aw9Var.D() ? p0c.fc : p0c.de, aw9Var.D);
                TextPaint textPaint = this.d0;
                textPaint.setColor(u06);
                textPaint.setAlpha((int) (textPaint.getAlpha() * this.k0));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i7, bm.M(6.0f) + this.p0);
                this.i0.draw(canvas);
                canvas.restore();
            }
        }
        if (this.k0 < 1.0f && this.h0 != null) {
            int u07 = p0c.u0(aw9Var.D() ? p0c.fc : p0c.de, aw9Var.D);
            TextPaint textPaint2 = this.f0;
            textPaint2.setColor(u07);
            textPaint2.setAlpha((int) ((1.0f - this.k0) * textPaint2.getAlpha()));
            canvas.save();
            canvas.translate(bm.M(54.0f) + i7, bm.M(6.0f) + this.p0);
            this.h0.draw(canvas);
            canvas.restore();
        }
        if (this.g0 != null) {
            this.e0.setColor(p0c.u0(aw9Var.D() ? p0c.ec : p0c.ce, aw9Var.D));
            canvas.save();
            canvas.translate(bm.M(54.0f) + i7, this.p0 - bm.M(16.0f));
            this.g0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.s0;
        RectF rectF = this.t0;
        if (z) {
            if (aw9Var.D()) {
                k0c k0cVar = aw9Var.D;
                drawable = k0cVar != null ? k0cVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = p0c.Q0("drawableMsgOutMenu");
                }
            } else {
                drawable = p0c.W3;
            }
            int M = (this.r0 + this.b.right) - bm.M(32.0f);
            int M2 = bm.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M, bm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // wu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        aw9 aw9Var = this.a;
        int i = aw9Var.S;
        fc7 fc7Var = aw9Var.b;
        int i2 = aw9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.t0.contains(f, y);
        if (actionMasked == 0 && contains) {
            this.y0 = true;
            return true;
        }
        boolean z3 = this.y0;
        TLRPC.Document document = this.a0;
        if (z3) {
            if (actionMasked == 2 && !contains) {
                this.y0 = false;
                return true;
            }
            if (actionMasked == 1) {
                if (contains) {
                    z2 = true;
                    this.y0 = false;
                    if (z2 && j0()) {
                        view = this.Y;
                        if (view != null) {
                            view.playSoundEffect(0);
                        }
                        aw9Var.F.G(aw9Var.E, document, G());
                        return true;
                    }
                    return true;
                }
            }
            z2 = false;
            this.y0 = false;
            if (z2) {
                view = this.Y;
                if (view != null) {
                }
                aw9Var.F.G(aw9Var.E, document, G());
                return true;
            }
            return true;
        }
        int i3 = this.m0;
        int i4 = this.l0;
        if (actionMasked == 0 && this.v0 >= 0) {
            float f2 = this.n0 / 2.0f;
            if (Math.abs(f - ((i4 + f2) + bm.M(18.0f))) <= bm.M(16.0f) && Math.abs(y - ((f2 + i3) + bm.M(18.0f))) <= bm.M(16.0f)) {
                this.x0 = true;
                return true;
            }
        }
        boolean z4 = this.x0;
        fc7 fc7Var2 = this.Z;
        RadialProgress2 radialProgress2 = this.b0;
        if (!z4) {
            float f3 = this.k0;
            n9a n9aVar = this.c0;
            if ((f3 <= 0.0f && !n9aVar.e) || !n9aVar.e(f - this.o0, y - this.p0, actionMasked)) {
                if (actionMasked == 0) {
                    if (this.u0 != -1 && f >= i4 && f <= bm.M(48.0f) + i4 && y >= i3 && y <= bm.M(48.0f) + i3) {
                        this.w0 = true;
                        View view2 = this.Y;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return this.w0;
                }
                if (actionMasked == 1) {
                    if (this.w0) {
                        this.w0 = false;
                        View view3 = this.Y;
                        if (view3 != null) {
                            view3.playSoundEffect(0);
                        }
                        byte b = this.u0;
                        if (b == 0) {
                            if (this.v0 == 0) {
                                uf4.I(i2).a0(document, fc7Var, 2, 0);
                            }
                            if (MediaController.y().m0(aw9Var.l, this.Z, 0L, false, null, 0L)) {
                                if (this.v0 == 0) {
                                    this.v0 = 1;
                                    z = false;
                                    radialProgress2.j(3, false, true);
                                    radialProgress2.n(false, 0.0f);
                                } else {
                                    z = false;
                                }
                                this.u0 = (byte) 1;
                                radialProgress2.setIcon(m0(), z, true);
                                View view4 = this.Y;
                                if (view4 != null) {
                                    view4.invalidate();
                                }
                            }
                        } else if (b == 1) {
                            if (MediaController.y().P(fc7Var2, true)) {
                                this.u0 = (byte) 0;
                                radialProgress2.setIcon(m0(), false, true);
                                View view5 = this.Y;
                                if (view5 != null) {
                                    view5.invalidate();
                                }
                            }
                        } else if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            uf4.I(i2).a0(document, fc7Var, 1, 1);
                            this.u0 = (byte) 3;
                            radialProgress2.setIcon(m0(), true, true);
                            View view6 = this.Y;
                            if (view6 != null) {
                                view6.invalidate();
                            }
                        } else if (b == 3) {
                            uf4.I(i2).g(document);
                            this.u0 = (byte) 2;
                            radialProgress2.setIcon(m0(), false, true);
                            View view7 = this.Y;
                            if (view7 != null) {
                                view7.invalidate();
                            }
                        }
                        View view8 = this.Y;
                        if (view8 != null) {
                            view8.invalidate();
                        }
                    }
                } else if (actionMasked == 3) {
                    this.w0 = false;
                }
                return this.w0;
            }
            if (actionMasked == 0) {
                b0(true);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                b0(false);
            }
            View view9 = this.Y;
            if (view9 != null) {
                view9.invalidate();
                return true;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.x0 = false;
            if (actionMasked == 1) {
                View view10 = this.Y;
                if (view10 != null) {
                    view10.playSoundEffect(0);
                }
                int i5 = this.v0;
                if (i5 == 0) {
                    this.v0 = 1;
                    radialProgress2.j(3, false, true);
                    radialProgress2.n(false, 0.0f);
                    uf4.I(i2).a0(document, fc7Var, 2, 0);
                    View view11 = this.Y;
                    if (view11 != null) {
                        view11.invalidate();
                        return true;
                    }
                } else if (i5 == 1) {
                    if (MediaController.y().H(fc7Var2)) {
                        MediaController.y().l(true, true, false, false);
                    }
                    this.v0 = 0;
                    uf4.I(i2).g(document);
                    int i6 = this.v0;
                    radialProgress2.j(i6 < 0 ? 4 : i6 == 0 ? 2 : 3, false, true);
                    View view12 = this.Y;
                    if (view12 != null) {
                        view12.invalidate();
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc7 fc7Var;
        fc7 fc7Var2 = this.Z;
        if (fc7Var2 != null) {
            if (i == xw7.j2) {
                o0(true);
                return;
            }
            if (i == xw7.h2 || i == xw7.i2) {
                o0(true);
                return;
            }
            if (i == xw7.g2) {
                if (fc7Var2.i1() != ((Integer) objArr[0]).intValue() || (fc7Var = MediaController.y().v0) == null) {
                    return;
                }
                fc7Var2.b0 = fc7Var.b0;
                fc7Var2.i0 = fc7Var.i0;
                fc7Var2.j0 = fc7Var.j0;
                p0();
            }
        }
    }

    @Override // mt3
    public final int getObserverTag() {
        return this.z0;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.b0.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        int i = this.v0;
        if (i >= 0) {
            if (i == 1) {
                return;
            }
        } else if (this.u0 == 3) {
            return;
        }
        o0(true);
    }

    public final boolean j0() {
        aw9 aw9Var;
        yd2 yd2Var;
        rd2 rd2Var;
        return (this.a0 == null || (yd2Var = (aw9Var = this.a).E) == null || (rd2Var = aw9Var.F) == null || !rd2Var.j2(yd2Var)) ? false : true;
    }

    public final boolean k0() {
        fc7 fc7Var;
        return (!hqa.v0 || (fc7Var = this.Z) == null || !fc7Var.S3() || fc7.d6(fc7Var.k) || qi3.B(fc7.E0(fc7Var.k))) ? false : true;
    }

    public final int l0() {
        TLRPC.Document document = this.a0;
        if (document == null) {
            return 0;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) documentAttribute.duration;
            }
        }
        return 0;
    }

    public final int m0() {
        byte b = this.u0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    public final void n0() {
        String str;
        char c;
        char c2;
        aw9 aw9Var = this.a;
        this.r0 = this.c + aw9Var.S + aw9Var.T;
        this.s0 = j0();
        int M = bm.M(50.0f) + this.l0;
        int i = this.n0;
        int i2 = M + i;
        this.o0 = i2;
        this.q0 = o40.d(this.s0 ? 42.0f : 18.0f, this.r0 - i2, 0);
        fc7 fc7Var = this.Z;
        String A1 = fc7Var != null ? fc7Var.A1(false) : null;
        String C1 = fc7Var != null ? fc7Var.C1(false) : null;
        if (TextUtils.isEmpty(C1)) {
            str = null;
        } else {
            String str2 = A1;
            A1 = C1;
            str = str2;
        }
        int M2 = bm.M(50.0f) + this.q0;
        boolean isEmpty = TextUtils.isEmpty(A1);
        int i3 = this.m0;
        if (isEmpty) {
            c = ' ';
            c2 = '\n';
            this.g0 = null;
            this.p0 = ((i - bm.M(30.0f)) / 2) + i3;
        } else {
            float M3 = bm.M(16.0f);
            TextPaint textPaint = this.e0;
            textPaint.setTextSize(M3);
            textPaint.setTypeface(bm.o());
            c2 = '\n';
            c = ' ';
            this.g0 = new StaticLayout(TextUtils.ellipsize(A1.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.e0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.p0 = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i3;
        }
        String h0 = bm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder m = o40.m(h0, " · ");
            m.append(str.replace(c2, c));
            h0 = m.toString();
        }
        float M4 = bm.M(16.0f);
        TextPaint textPaint2 = this.f0;
        textPaint2.setTextSize(M4);
        this.h0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.f0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c0.h(this.q0, bm.M(30.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
    
        if (uf4.L(r2).exists() != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(boolean z) {
        boolean z2;
        boolean isEmpty;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String t = uf4.t(null, document);
        if (document != null) {
            uf4.I(i);
            if (!uf4.M(document, null, true, true).exists()) {
                uf4.I(i);
            }
            z2 = true;
            isEmpty = TextUtils.isEmpty(t);
            int i2 = -1;
            RadialProgress2 radialProgress2 = this.b0;
            if (!isEmpty) {
                this.v0 = -1;
                radialProgress2.setIcon(4, false, false);
                if (this.Y != null) {
                    radialProgress2.j(4, true, false);
                    return;
                }
                return;
            }
            if (!z2 && k0()) {
                i2 = uf4.I(i).V(t) ? 1 : 0;
            }
            this.v0 = i2;
            if (this.Y != null) {
                radialProgress2.j(i2 >= 0 ? i2 == 0 ? 2 : 3 : 4, true, z);
            }
            fc7 fc7Var = this.Z;
            if (z2) {
                ot3.q(i).v(this);
                if (!MediaController.y().H(fc7Var) || MediaController.y().G()) {
                    this.u0 = (byte) 0;
                } else {
                    this.u0 = (byte) 1;
                }
                radialProgress2.setIcon(m0(), false, z);
            } else {
                ot3.q(i).a(t, null, this);
                if (k0()) {
                    this.u0 = (!MediaController.y().H(fc7Var) || MediaController.y().G()) ? (byte) 0 : (byte) 1;
                    radialProgress2.setIcon(m0(), false, z);
                    if (this.v0 == 1) {
                        Float s = fu5.z().s(t);
                        radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                    }
                } else if (uf4.I(i).V(t)) {
                    this.u0 = (byte) 3;
                    Float s2 = fu5.z().s(t);
                    radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(m0(), true, z);
                } else {
                    this.u0 = (byte) 2;
                    radialProgress2.n(z, 0.0f);
                    radialProgress2.setIcon(m0(), false, z);
                }
            }
            p0();
            return;
        }
        z2 = false;
        isEmpty = TextUtils.isEmpty(t);
        int i22 = -1;
        RadialProgress2 radialProgress22 = this.b0;
        if (!isEmpty) {
        }
    }

    public final void p0() {
        fc7 fc7Var;
        if (this.a0 == null || (fc7Var = this.Z) == null) {
            return;
        }
        n9a n9aVar = this.c0;
        if (!n9aVar.e) {
            n9aVar.g(fc7Var.b0);
        }
        String h0 = bm.h0(MediaController.y().H(fc7Var) ? fc7Var.i0 : l0(), false, false);
        String str = this.j0;
        if (str == null || !str.equals(h0)) {
            this.j0 = h0;
            float M = bm.M(16.0f);
            TextPaint textPaint = this.d0;
            textPaint.setTextSize(M);
            this.i0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
