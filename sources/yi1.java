// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yi1 extends FrameLayout implements rle {
    public bwa a;
    public mie b;
    public an c;
    public ule d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = yle.u0(yle.l8[i2], this.d);
        } else {
            mk7 w1 = mk7.w1(i);
            l01 l01Var = z ? w1.K3 : w1.L3;
            b(l01Var != null ? l01Var.g(i2) : null);
        }
        invalidate();
    }

    public final void b(ck7 ck7Var) {
        ule uleVar = this.d;
        if (ck7Var != null) {
            this.f = ck7Var.e(0, uleVar);
            return;
        }
        int i = yle.m8;
        if (nm.B(yle.u0(i, uleVar)) > 0.8f) {
            this.f = yle.u0(yle.h6, uleVar);
        } else if (nm.B(yle.u0(i, uleVar)) < 0.2f) {
            this.f = yle.q1(0.5f, yle.u0(yle.u8, uleVar));
        } else {
            this.f = yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.7f, ne8.H0(yle.u0(i, uleVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        an anVar = this.c;
        if (j == 0) {
            anVar.g(null, z2);
            if (this.b == null) {
                this.b = new mie(fj6.M0(2131752236, null), 16.0f, null);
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
                this.b = new mie(fj6.M0(2131752236, null), 16.0f, null);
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
        ule uleVar = this.d;
        super.dispatchDraw(canvas);
        f();
        an anVar = this.c;
        anVar.k(Integer.valueOf(this.f));
        mie mieVar = this.b;
        if (mieVar != null) {
            canvas2 = canvas;
            mieVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, yle.u0(yle.k6, uleVar), canvas2);
        } else {
            canvas2 = canvas;
            anVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = uleVar != null ? uleVar.c("paintDivider") : yle.h0;
            if (c != null) {
                canvas2.drawLine(fj6.a0 ? 0.0f : nm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        bwa bwaVar = this.a;
        if (i <= 0) {
            bwaVar.i(null);
            return;
        }
        bwaVar.i(new qd(i, this.d, getContext(), false));
        bwaVar.setDrawablePadding(nm.M(6.0f));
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

    @Override // rle
    public final void updateColors() {
        bwa bwaVar = this.a;
        if (bwaVar != null) {
            bwaVar.setTextColor(yle.u0(yle.A6, this.d));
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
