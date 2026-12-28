// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xi1 extends FrameLayout implements tie {
    public hua a;
    public qfe b;
    public an c;
    public wie d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = aje.u0(aje.l8[i2], this.d);
        } else {
            gj7 w1 = gj7.w1(i);
            l01 l01Var = z ? w1.K3 : w1.L3;
            b(l01Var != null ? l01Var.g(i2) : null);
        }
        invalidate();
    }

    public final void b(xi7 xi7Var) {
        wie wieVar = this.d;
        if (xi7Var != null) {
            this.f = xi7Var.e(0, wieVar);
            return;
        }
        int i = aje.m8;
        if (nm.B(aje.u0(i, wieVar)) > 0.8f) {
            this.f = aje.u0(aje.h6, wieVar);
        } else if (nm.B(aje.u0(i, wieVar)) < 0.2f) {
            this.f = aje.q1(0.5f, aje.u0(aje.u8, wieVar));
        } else {
            this.f = aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.7f, uc8.H0(aje.u0(i, wieVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        an anVar = this.c;
        if (j == 0) {
            anVar.g(null, z2);
            if (this.b == null) {
                this.b = new qfe(ki6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            anVar.j(j, z2);
            this.b = null;
        }
        anVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        an anVar = this.c;
        if (document == null) {
            anVar.g(null, false);
            if (this.b == null) {
                this.b = new qfe(ki6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            anVar.i(document, false);
            this.b = null;
        }
        anVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wie wieVar = this.d;
        super.dispatchDraw(canvas);
        f();
        an anVar = this.c;
        anVar.k(Integer.valueOf(this.f));
        qfe qfeVar = this.b;
        if (qfeVar != null) {
            canvas2 = canvas;
            qfeVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, aje.u0(aje.k6, wieVar), canvas2);
        } else {
            canvas2 = canvas;
            anVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = wieVar != null ? wieVar.c("paintDivider") : aje.h0;
            if (c != null) {
                canvas2.drawLine(ki6.a0 ? 0.0f : nm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        hua huaVar = this.a;
        if (i <= 0) {
            huaVar.i(null);
            return;
        }
        huaVar.i(new qd(i, this.d, getContext(), false));
        huaVar.setDrawablePadding(nm.M(6.0f));
    }

    public final void f() {
        an anVar = this.c;
        anVar.setBounds((getWidth() - anVar.s) - nm.M(21.0f), (getHeight() - anVar.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + anVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        hua huaVar = this.a;
        if (huaVar != null) {
            huaVar.setTextColor(aje.u0(aje.A6, this.d));
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
