// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wi1 extends FrameLayout implements oxb {
    public sva a;
    public mub b;
    public om c;
    public rxb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = vxb.u0(vxb.l8[i2], this.d);
        } else {
            ij7 s1 = ij7.s1(i);
            yi7 yi7Var = z ? s1.H3 : s1.I3;
            b(yi7Var != null ? yi7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(xi7 xi7Var) {
        rxb rxbVar = this.d;
        if (xi7Var != null) {
            this.f = xi7Var.e(0, rxbVar);
            return;
        }
        int i = vxb.m8;
        if (bm.B(vxb.u0(i, rxbVar)) > 0.8f) {
            this.f = vxb.u0(vxb.h6, rxbVar);
        } else if (bm.B(vxb.u0(i, rxbVar)) < 0.2f) {
            this.f = vxb.p1(0.5f, vxb.u0(vxb.u8, rxbVar));
        } else {
            this.f = vxb.s(vxb.u0(vxb.X5, rxbVar), vxb.p1(0.7f, uc8.A0(vxb.u0(i, rxbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        om omVar = this.c;
        if (j == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new mub(fi6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            omVar.j(j, z2);
            this.b = null;
        }
        omVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        om omVar = this.c;
        if (document == null) {
            omVar.g(null, false);
            if (this.b == null) {
                this.b = new mub(fi6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            omVar.i(document, false);
            this.b = null;
        }
        omVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        rxb rxbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        mub mubVar = this.b;
        if (mubVar != null) {
            canvas2 = canvas;
            mubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, vxb.u0(vxb.k6, rxbVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = rxbVar != null ? rxbVar.c("paintDivider") : vxb.h0;
            if (c != null) {
                canvas2.drawLine(fi6.a0 ? 0.0f : bm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        sva svaVar = this.a;
        if (i <= 0) {
            svaVar.i(null);
            return;
        }
        svaVar.i(new sc(i, this.d, getContext(), false));
        svaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void f() {
        om omVar = this.c;
        omVar.setBounds((getWidth() - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        sva svaVar = this.a;
        if (svaVar != null) {
            svaVar.setTextColor(vxb.u0(vxb.A6, this.d));
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
