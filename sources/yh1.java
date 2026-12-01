// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yh1 extends FrameLayout implements vsb {
    public dra a;
    public spb b;
    public tl c;
    public ysb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ctb.v0(ctb.r8[i2], this.d);
        } else {
            fg7 s1 = fg7.s1(i);
            wf7 wf7Var = z ? s1.F3 : s1.G3;
            b(wf7Var != null ? wf7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(vf7 vf7Var) {
        ysb ysbVar = this.d;
        if (vf7Var != null) {
            this.f = vf7Var.e(0, ysbVar);
            return;
        }
        int i = ctb.s8;
        if (gl.B(ctb.v0(i, ysbVar)) > 0.8f) {
            this.f = ctb.v0(ctb.n6, ysbVar);
        } else if (gl.B(ctb.v0(i, ysbVar)) < 0.2f) {
            this.f = ctb.p1(0.5f, ctb.v0(ctb.A8, ysbVar));
        } else {
            this.f = ctb.v(ctb.v0(ctb.d6, ysbVar), ctb.p1(0.7f, q88.y0(ctb.v0(i, ysbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        tl tlVar = this.c;
        if (j == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new spb(ve6.M0(2131752269, null), 16.0f, null);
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
                this.b = new spb(ve6.M0(2131752269, null), 16.0f, null);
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
        ysb ysbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        spb spbVar = this.b;
        if (spbVar != null) {
            canvas2 = canvas;
            spbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ctb.v0(ctb.q6, ysbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = ysbVar != null ? ysbVar.e("paintDivider") : ctb.j0;
            if (e != null) {
                canvas2.drawLine(ve6.a0 ? 0.0f : gl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        dra draVar = this.a;
        if (i <= 0) {
            draVar.i(null);
            return;
        }
        draVar.i(new gc(i, this.d, getContext(), false));
        draVar.setDrawablePadding(gl.M(6.0f));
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

    @Override // vsb
    public final void updateColors() {
        dra draVar = this.a;
        if (draVar != null) {
            draVar.setTextColor(ctb.v0(ctb.G6, this.d));
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
