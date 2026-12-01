// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wo9 extends xo9 implements qr3, kr7 {
    public final z77 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final m3a c0;
    public final TextPaint d0;
    public StaticLayout e0;
    public StaticLayout f0;
    public String g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public final RectF p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public final int t0;

    public wo9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(bq9Var, rect, i);
        this.d0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.h0 = M;
        int M2 = gl.M(9.0f);
        this.i0 = M2;
        int M3 = gl.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        z77 z77Var = (z77) bq9Var.m.get(pageblockaudio);
        this.Z = z77Var;
        this.a0 = z77Var != null ? z77Var.F0() : null;
        this.t0 = sr3.q(bq9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        m3a m3aVar = new m3a(null);
        this.c0 = m3aVar;
        m3aVar.h = new tj9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override // qr3
    public final void B(boolean z) {
        m0(true);
    }

    @Override // xo9
    public final int K() {
        return L();
    }

    @Override // qr3
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override // xo9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // xo9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        bq9 bq9Var = this.a;
        int i = bq9Var.a;
        int i2 = bq9Var.a;
        or7.f(i).b(this, or7.h2);
        or7.f(i2).b(this, or7.f2);
        or7.f(i2).b(this, or7.g2);
        or7.f(i2).b(this, or7.e2);
    }

    @Override // xo9
    public final void W() {
        bq9 bq9Var = this.a;
        sr3.q(bq9Var.a).v(this);
        int i = bq9Var.a;
        or7.f(i).n(this, or7.h2);
        or7.f(i).n(this, or7.f2);
        or7.f(i).n(this, or7.g2);
        or7.f(i).n(this, or7.e2);
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        Drawable drawable;
        if (this.Z == null || this.a0 == null) {
            return;
        }
        int i = this.n0;
        int i2 = this.c;
        bq9 bq9Var = this.a;
        if (i != i2 + bq9Var.S + bq9Var.T || this.o0 != j0()) {
            l0();
        }
        canvas.save();
        canvas.translate(-bq9Var.S, 0.0f);
        int i3 = bq9Var.D() ? etb.Ec : etb.Ze;
        int i4 = bq9Var.D() ? etb.Fc : etb.af;
        int i5 = bq9Var.D() ? etb.Gb : etb.ld;
        int i6 = bq9Var.D() ? etb.Hb : etb.md;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = etb.v0(bq9Var.D() ? etb.uc : etb.se, bq9Var.D);
        radialProgress2.draw(canvas);
        int v0 = etb.v0(bq9Var.D() ? etb.nc : etb.le, bq9Var.D);
        int v02 = etb.v0(bq9Var.D() ? etb.oc : etb.me, bq9Var.D);
        int v03 = etb.v0(bq9Var.D() ? etb.qc : etb.oe, bq9Var.D);
        int v04 = etb.v0(bq9Var.D() ? etb.qc : etb.oe, bq9Var.D);
        int v05 = etb.v0(bq9Var.D() ? etb.pc : etb.ne, bq9Var.D);
        m3a m3aVar = this.c0;
        m3aVar.f(v0, v02, v03, v04, v05);
        canvas.save();
        canvas.translate(this.k0, this.l0);
        m3aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.f0;
        int i7 = this.h0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + i7, gl.M(6.0f) + this.l0);
            this.f0.draw(canvas);
            canvas.restore();
        }
        if (this.e0 != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + i7, this.l0 - gl.M(16.0f));
            this.e0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.o0;
        RectF rectF = this.p0;
        if (z) {
            if (bq9Var.D()) {
                atb atbVar = bq9Var.D;
                drawable = atbVar != null ? atbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = etb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = etb.c4;
            }
            int M = (this.n0 + this.b.right) - gl.M(32.0f);
            int M2 = gl.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M, gl.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // xo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        bq9 bq9Var = this.a;
        float f = x + bq9Var.S;
        float y = motionEvent.getY();
        boolean contains = this.p0.contains(f, y);
        if (actionMasked == 0 && contains) {
            this.s0 = true;
            return true;
        }
        boolean z2 = this.s0;
        TLRPC.Document document = this.a0;
        if (z2) {
            if (actionMasked == 2 && !contains) {
                this.s0 = false;
                return true;
            }
            if (actionMasked == 1) {
                if (contains) {
                    z = true;
                    this.s0 = false;
                    if (z && j0()) {
                        view = this.Y;
                        if (view != null) {
                            view.playSoundEffect(0);
                        }
                        bq9Var.F.F(bq9Var.E, document, G());
                        return true;
                    }
                    return true;
                }
            }
            z = false;
            this.s0 = false;
            if (z) {
                view = this.Y;
                if (view != null) {
                }
                bq9Var.F.F(bq9Var.E, document, G());
                return true;
            }
            return true;
        }
        if (!this.c0.e(f - this.k0, y - this.l0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.q0 != -1) {
                    if (f >= this.h0 && f <= gl.M(48.0f) + r1) {
                        if (y >= this.i0 && y <= gl.M(48.0f) + r1) {
                            this.r0 = true;
                            View view2 = this.Y;
                            if (view2 != null) {
                                view2.invalidate();
                                return true;
                            }
                        }
                    }
                }
                return this.r0;
            }
            if (actionMasked == 1) {
                if (this.r0) {
                    this.r0 = false;
                    View view3 = this.Y;
                    if (view3 != null) {
                        view3.playSoundEffect(0);
                    }
                    int i = bq9Var.a;
                    byte b = this.q0;
                    RadialProgress2 radialProgress2 = this.b0;
                    if (b == 0) {
                        if (MediaController.z().q0(bq9Var.l, this.Z, 0L, false, null, 0L)) {
                            this.q0 = (byte) 1;
                            radialProgress2.setIcon(k0(), false, true);
                            View view4 = this.Y;
                            if (view4 != null) {
                                view4.invalidate();
                            }
                        }
                    } else if (b == 1) {
                        if (MediaController.z().U(this.Z, true)) {
                            this.q0 = (byte) 0;
                            radialProgress2.setIcon(k0(), false, true);
                            View view5 = this.Y;
                            if (view5 != null) {
                                view5.invalidate();
                            }
                        }
                    } else if (b == 2) {
                        radialProgress2.o(false, 0.0f);
                        ud4.H(i).Z(document, bq9Var.b, 1, 1);
                        this.q0 = (byte) 3;
                        radialProgress2.setIcon(k0(), true, true);
                        View view6 = this.Y;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        ud4.H(i).g(document);
                        this.q0 = (byte) 2;
                        radialProgress2.setIcon(k0(), false, true);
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
                this.r0 = false;
            }
            return this.r0;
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
        return true;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.Z;
        if (z77Var2 != null) {
            if (i == or7.h2) {
                m0(true);
                return;
            }
            if (i == or7.f2 || i == or7.g2) {
                m0(true);
                return;
            }
            if (i == or7.e2) {
                if (z77Var2.e1() != ((Integer) objArr[0]).intValue() || (z77Var = MediaController.z().v0) == null) {
                    return;
                }
                z77Var2.b0 = z77Var.b0;
                z77Var2.i0 = z77Var.i0;
                z77Var2.j0 = z77Var.j0;
                n0();
            }
        }
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.t0;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.b0.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        bq9 bq9Var;
        yc2 yc2Var;
        sc2 sc2Var;
        return (this.a0 == null || (yc2Var = (bq9Var = this.a).E) == null || (sc2Var = bq9Var.F) == null || !sc2Var.Z1(yc2Var)) ? false : true;
    }

    public final int k0() {
        byte b = this.q0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    public final void l0() {
        bq9 bq9Var = this.a;
        this.n0 = this.c + bq9Var.S + bq9Var.T;
        this.o0 = j0();
        int M = gl.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        this.m0 = m00.d(this.o0 ? 42.0f : 18.0f, this.n0 - i2, 0);
        z77 z77Var = this.Z;
        String w1 = z77Var != null ? z77Var.w1(false) : null;
        String y1 = z77Var != null ? z77Var.y1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i3 = this.i0;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.e0 = null;
            this.l0 = ((i - gl.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(nf4.q(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new edc(gl.o()), 0, w1.length(), 18);
            }
            this.d0.setTextSize(gl.M(16.0f));
            int M2 = gl.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, etb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = gl.M(11.0f) + ((i - gl.M(30.0f)) / 2) + i3;
        }
        this.c0.h(this.m0, gl.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = ud4.s(null, document);
        if (document == null) {
            L = null;
        } else {
            ud4.H(i);
            L = ud4.L(document, null, true, true);
        }
        boolean z2 = L != null && L.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        z77 z77Var = this.Z;
        if (z2) {
            sr3.q(i).v(this);
            if (!MediaController.z().H(z77Var) || MediaController.z().G()) {
                this.q0 = (byte) 0;
            } else {
                this.q0 = (byte) 1;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            sr3.q(i).a(s, null, this);
            if (!wja.x0 || z77Var == null || !z77Var.I3() || z77.Q5(z77Var.k) || bh3.B(z77.B0(z77Var.k))) {
                if (ud4.H(i).U(s)) {
                    this.q0 = (byte) 3;
                    Float s2 = hq5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(k0(), true, z);
                } else {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                }
            } else {
                this.q0 = (!MediaController.z().H(z77Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(k0(), false, z);
            }
        }
        n0();
    }

    public final void n0() {
        z77 z77Var;
        int i;
        TLRPC.Document document = this.a0;
        if (document == null || (z77Var = this.Z) == null) {
            return;
        }
        m3a m3aVar = this.c0;
        if (!m3aVar.e) {
            m3aVar.g(z77Var.b0);
        }
        if (!MediaController.z().H(z77Var)) {
            int i2 = 0;
            while (true) {
                if (i2 >= document.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = z77Var.i0;
        }
        String h0 = gl.h0(i, false, false);
        String str = this.g0;
        TextPaint textPaint = this.d0;
        if (str == null || !str.equals(h0)) {
            this.g0 = h0;
            textPaint.setTextSize(gl.M(16.0f));
            this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        bq9 bq9Var = this.a;
        textPaint.setColor(etb.v0(bq9Var.D() ? etb.Wc : etb.Vc, bq9Var.D));
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
