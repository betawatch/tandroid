// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vi1 extends FrameLayout implements fwb {
    public qua a;
    public dtb b;
    public om c;
    public iwb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = nwb.w0(nwb.r8[i2], this.d);
        } else {
            xi7 s1 = xi7.s1(i);
            oi7 oi7Var = z ? s1.H3 : s1.I3;
            b(oi7Var != null ? oi7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(ni7 ni7Var) {
        iwb iwbVar = this.d;
        if (ni7Var != null) {
            this.f = ni7Var.e(0, iwbVar);
            return;
        }
        int i = nwb.s8;
        if (bm.B(nwb.w0(i, iwbVar)) > 0.8f) {
            this.f = nwb.w0(nwb.n6, iwbVar);
        } else if (bm.B(nwb.w0(i, iwbVar)) < 0.2f) {
            this.f = nwb.r1(0.5f, nwb.w0(nwb.A8, iwbVar));
        } else {
            this.f = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.7f, bc8.z0(nwb.w0(i, iwbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        om omVar = this.c;
        if (j == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new dtb(kh6.M0(2131752270, null), 16.0f, null);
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
                this.b = new dtb(kh6.M0(2131752270, null), 16.0f, null);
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
        iwb iwbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        dtb dtbVar = this.b;
        if (dtbVar != null) {
            canvas2 = canvas;
            dtbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, nwb.w0(nwb.q6, iwbVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : nwb.j0;
            if (e != null) {
                canvas2.drawLine(kh6.a0 ? 0.0f : bm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        qua quaVar = this.a;
        if (i <= 0) {
            quaVar.i(null);
            return;
        }
        quaVar.i(new sc(i, this.d, getContext(), false));
        quaVar.setDrawablePadding(bm.M(6.0f));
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

    @Override // fwb
    public final void updateColors() {
        qua quaVar = this.a;
        if (quaVar != null) {
            quaVar.setTextColor(nwb.w0(nwb.G6, this.d));
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
