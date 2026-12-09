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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wr9 extends xr9 implements us3, zu7 {
    public final pa7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final o6a c0;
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

    public wr9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(bt9Var, rect, i);
        this.d0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.h0 = M;
        int M2 = bm.M(9.0f);
        this.i0 = M2;
        int M3 = bm.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        pa7 pa7Var = (pa7) bt9Var.m.get(pageblockaudio);
        this.Z = pa7Var;
        this.a0 = pa7Var != null ? pa7Var.F0() : null;
        this.t0 = ws3.q(bt9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        o6a o6aVar = new o6a(null);
        this.c0 = o6aVar;
        o6aVar.h = new qj9(this, (byte) 7);
        l0();
        m0(false);
    }

    @Override // us3
    public final void C(boolean z) {
        m0(true);
    }

    @Override // xr9
    public final int K() {
        return L();
    }

    @Override // us3
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override // xr9
    public final boolean R() {
        return this.c0.e;
    }

    @Override // xr9
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        bt9 bt9Var = this.a;
        int i = bt9Var.a;
        int i2 = bt9Var.a;
        dv7.f(i).b(this, dv7.j2);
        dv7.f(i2).b(this, dv7.h2);
        dv7.f(i2).b(this, dv7.i2);
        dv7.f(i2).b(this, dv7.g2);
    }

    @Override // xr9
    public final void W() {
        bt9 bt9Var = this.a;
        ws3.q(bt9Var.a).v(this);
        int i = bt9Var.a;
        dv7.f(i).n(this, dv7.j2);
        dv7.f(i).n(this, dv7.h2);
        dv7.f(i).n(this, dv7.i2);
        dv7.f(i).n(this, dv7.g2);
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        Drawable drawable;
        if (this.Z == null || this.a0 == null) {
            return;
        }
        int i = this.n0;
        int i2 = this.c;
        bt9 bt9Var = this.a;
        if (i != i2 + bt9Var.S + bt9Var.T || this.o0 != j0()) {
            l0();
        }
        canvas.save();
        canvas.translate(-bt9Var.S, 0.0f);
        int i3 = bt9Var.D() ? nwb.Ec : nwb.Ze;
        int i4 = bt9Var.D() ? nwb.Fc : nwb.af;
        int i5 = bt9Var.D() ? nwb.Gb : nwb.ld;
        int i6 = bt9Var.D() ? nwb.Hb : nwb.md;
        RadialProgress2 radialProgress2 = this.b0;
        radialProgress2.g(i3, i4, i5, i6);
        radialProgress2.d = nwb.w0(bt9Var.D() ? nwb.uc : nwb.se, bt9Var.D);
        radialProgress2.draw(canvas);
        int w0 = nwb.w0(bt9Var.D() ? nwb.nc : nwb.le, bt9Var.D);
        int w02 = nwb.w0(bt9Var.D() ? nwb.oc : nwb.me, bt9Var.D);
        int w03 = nwb.w0(bt9Var.D() ? nwb.qc : nwb.oe, bt9Var.D);
        int w04 = nwb.w0(bt9Var.D() ? nwb.qc : nwb.oe, bt9Var.D);
        int w05 = nwb.w0(bt9Var.D() ? nwb.pc : nwb.ne, bt9Var.D);
        o6a o6aVar = this.c0;
        o6aVar.f(w0, w02, w03, w04, w05);
        canvas.save();
        canvas.translate(this.k0, this.l0);
        o6aVar.b(canvas);
        canvas.restore();
        StaticLayout staticLayout = this.f0;
        int i7 = this.h0;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(bm.M(54.0f) + i7, bm.M(6.0f) + this.l0);
            this.f0.draw(canvas);
            canvas.restore();
        }
        if (this.e0 != null) {
            canvas.save();
            canvas.translate(bm.M(54.0f) + i7, this.l0 - bm.M(16.0f));
            this.e0.draw(canvas);
            canvas.restore();
        }
        boolean z = this.o0;
        RectF rectF = this.p0;
        if (z) {
            if (bt9Var.D()) {
                iwb iwbVar = bt9Var.D;
                drawable = iwbVar != null ? iwbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = nwb.Q0("drawableMsgOutMenu");
                }
            } else {
                drawable = nwb.c4;
            }
            int M = (this.n0 + this.b.right) - bm.M(32.0f);
            int M2 = bm.M(7.0f);
            drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
            drawable.draw(canvas);
            rectF.set(M - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M, bm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r1 == 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // xr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        bt9 bt9Var = this.a;
        float f = x + bt9Var.S;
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
                        bt9Var.F.E(bt9Var.E, document, G());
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
                bt9Var.F.E(bt9Var.E, document, G());
                return true;
            }
            return true;
        }
        if (!this.c0.e(f - this.k0, y - this.l0, actionMasked)) {
            if (actionMasked == 0) {
                if (this.q0 != -1) {
                    if (f >= this.h0 && f <= bm.M(48.0f) + r1) {
                        if (y >= this.i0 && y <= bm.M(48.0f) + r1) {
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
                    int i = bt9Var.a;
                    byte b = this.q0;
                    RadialProgress2 radialProgress2 = this.b0;
                    if (b == 0) {
                        if (MediaController.z().q0(bt9Var.l, this.Z, 0L, false, null, 0L)) {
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
                        hf4.H(i).Z(document, bt9Var.b, 1, 1);
                        this.q0 = (byte) 3;
                        radialProgress2.setIcon(k0(), true, true);
                        View view6 = this.Y;
                        if (view6 != null) {
                            view6.invalidate();
                        }
                    } else if (b == 3) {
                        hf4.H(i).g(document);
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

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pa7 pa7Var;
        pa7 pa7Var2 = this.Z;
        if (pa7Var2 != null) {
            if (i == dv7.j2) {
                m0(true);
                return;
            }
            if (i == dv7.h2 || i == dv7.i2) {
                m0(true);
                return;
            }
            if (i == dv7.g2) {
                if (pa7Var2.f1() != ((Integer) objArr[0]).intValue() || (pa7Var = MediaController.z().v0) == null) {
                    return;
                }
                pa7Var2.b0 = pa7Var.b0;
                pa7Var2.i0 = pa7Var.i0;
                pa7Var2.j0 = pa7Var.j0;
                n0();
            }
        }
    }

    @Override // us3
    public final int getObserverTag() {
        return this.t0;
    }

    @Override // us3
    public final void h(long j, long j2) {
        this.b0.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        bt9 bt9Var;
        vd2 vd2Var;
        pd2 pd2Var;
        return (this.a0 == null || (vd2Var = (bt9Var = this.a).E) == null || (pd2Var = bt9Var.F) == null || !pd2Var.X1(vd2Var)) ? false : true;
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
        bt9 bt9Var = this.a;
        this.n0 = this.c + bt9Var.S + bt9Var.T;
        this.o0 = j0();
        int M = bm.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        this.m0 = k10.d(this.o0 ? 42.0f : 18.0f, this.n0 - i2, 0);
        pa7 pa7Var = this.Z;
        String x1 = pa7Var != null ? pa7Var.x1(false) : null;
        String z1 = pa7Var != null ? pa7Var.z1(false) : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i3 = this.i0;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.e0 = null;
            this.l0 = ((i - bm.M(30.0f)) / 2) + i3;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(bh4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new pgc(bm.o()), 0, x1.length(), 18);
            }
            this.d0.setTextSize(bm.M(16.0f));
            int M2 = bm.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, nwb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i3;
        }
        this.c0.h(this.m0, bm.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = hf4.s(null, document);
        if (document == null) {
            L = null;
        } else {
            hf4.H(i);
            L = hf4.L(document, null, true, true);
        }
        boolean z2 = L != null && L.exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        pa7 pa7Var = this.Z;
        if (z2) {
            ws3.q(i).v(this);
            if (!MediaController.z().H(pa7Var) || MediaController.z().G()) {
                this.q0 = (byte) 0;
            } else {
                this.q0 = (byte) 1;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ws3.q(i).a(s, null, this);
            if (!bna.w0 || pa7Var == null || !pa7Var.J3() || pa7.S5(pa7Var.k) || gi3.B(pa7.B0(pa7Var.k))) {
                if (hf4.H(i).U(s)) {
                    this.q0 = (byte) 3;
                    Float s2 = vs5.z().s(s);
                    radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                    radialProgress2.setIcon(k0(), true, z);
                } else {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                }
            } else {
                this.q0 = (!MediaController.z().H(pa7Var) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
                radialProgress2.setIcon(k0(), false, z);
            }
        }
        n0();
    }

    public final void n0() {
        pa7 pa7Var;
        int i;
        TLRPC.Document document = this.a0;
        if (document == null || (pa7Var = this.Z) == null) {
            return;
        }
        o6a o6aVar = this.c0;
        if (!o6aVar.e) {
            o6aVar.g(pa7Var.b0);
        }
        if (!MediaController.z().H(pa7Var)) {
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
            i = pa7Var.i0;
        }
        String h0 = bm.h0(i, false, false);
        String str = this.g0;
        TextPaint textPaint = this.d0;
        if (str == null || !str.equals(h0)) {
            this.g0 = h0;
            textPaint.setTextSize(bm.M(16.0f));
            this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        bt9 bt9Var = this.a;
        textPaint.setColor(nwb.w0(bt9Var.D() ? nwb.Wc : nwb.Vc, bt9Var.D));
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // us3
    public final void m(long j, long j2) {
    }
}
