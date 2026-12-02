// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yh1 extends FrameLayout implements xsb {
    public era a;
    public upb b;
    public tl c;
    public atb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = etb.v0(etb.r8[i2], this.d);
        } else {
            fg7 s1 = fg7.s1(i);
            wf7 wf7Var = z ? s1.F3 : s1.G3;
            b(wf7Var != null ? wf7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(vf7 vf7Var) {
        atb atbVar = this.d;
        if (vf7Var != null) {
            this.f = vf7Var.e(0, atbVar);
            return;
        }
        int i = etb.s8;
        if (gl.B(etb.v0(i, atbVar)) > 0.8f) {
            this.f = etb.v0(etb.n6, atbVar);
        } else if (gl.B(etb.v0(i, atbVar)) < 0.2f) {
            this.f = etb.p1(0.5f, etb.v0(etb.A8, atbVar));
        } else {
            this.f = etb.v(etb.v0(etb.d6, atbVar), etb.p1(0.7f, r88.z0(etb.v0(i, atbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        tl tlVar = this.c;
        if (j == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new upb(ue6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.j(j, z2);
            this.b = null;
        }
        tlVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        tl tlVar = this.c;
        if (document == null) {
            tlVar.g(null, false);
            if (this.b == null) {
                this.b = new upb(ue6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.i(document, false);
            this.b = null;
        }
        tlVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        atb atbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        upb upbVar = this.b;
        if (upbVar != null) {
            canvas2 = canvas;
            upbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, etb.v0(etb.q6, atbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = atbVar != null ? atbVar.e("paintDivider") : etb.j0;
            if (e != null) {
                canvas2.drawLine(ue6.a0 ? 0.0f : gl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        era eraVar = this.a;
        if (i <= 0) {
            eraVar.i(null);
            return;
        }
        eraVar.i(new gc(i, this.d, getContext(), false));
        eraVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void f() {
        tl tlVar = this.c;
        tlVar.setBounds((getWidth() - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        era eraVar = this.a;
        if (eraVar != null) {
            eraVar.setTextColor(etb.v0(etb.G6, this.d));
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
