// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wi1 extends FrameLayout implements xxb {
    public wva a;
    public vub b;
    public om c;
    public ayb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = eyb.u0(eyb.l8[i2], this.d);
        } else {
            mj7 s1 = mj7.s1(i);
            cj7 cj7Var = z ? s1.H3 : s1.I3;
            b(cj7Var != null ? cj7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(bj7 bj7Var) {
        ayb aybVar = this.d;
        if (bj7Var != null) {
            this.f = bj7Var.e(0, aybVar);
            return;
        }
        int i = eyb.m8;
        if (bm.B(eyb.u0(i, aybVar)) > 0.8f) {
            this.f = eyb.u0(eyb.h6, aybVar);
        } else if (bm.B(eyb.u0(i, aybVar)) < 0.2f) {
            this.f = eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar));
        } else {
            this.f = eyb.s(eyb.u0(eyb.X5, aybVar), eyb.p1(0.7f, yc8.A0(eyb.u0(i, aybVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        om omVar = this.c;
        if (j == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new vub(ii6.M0(2131752271, null), 16.0f, null);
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
                this.b = new vub(ii6.M0(2131752271, null), 16.0f, null);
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
        ayb aybVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        vub vubVar = this.b;
        if (vubVar != null) {
            canvas2 = canvas;
            vubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, eyb.u0(eyb.k6, aybVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = aybVar != null ? aybVar.c("paintDivider") : eyb.h0;
            if (c != null) {
                canvas2.drawLine(ii6.a0 ? 0.0f : bm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        wva wvaVar = this.a;
        if (i <= 0) {
            wvaVar.i(null);
            return;
        }
        wvaVar.i(new sc(i, this.d, getContext(), false));
        wvaVar.setDrawablePadding(bm.M(6.0f));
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

    @Override // xxb
    public final void updateColors() {
        wva wvaVar = this.a;
        if (wvaVar != null) {
            wvaVar.setTextColor(eyb.u0(eyb.A6, this.d));
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
