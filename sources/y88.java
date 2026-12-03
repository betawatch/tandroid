// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y88 extends FrameLayout implements otb {
    public final TextView a;
    public mqb b;
    public final bm c;
    public final /* synthetic */ z88 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y88(z88 z88Var, Context context) {
        super(context);
        this.d = z88Var;
        int i = wtb.d6;
        g98 g98Var = z88Var.q0;
        uub.h(i, g98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, g98Var.getResourceProvider());
        boolean z = z88Var.n0;
        boolean z2 = g98Var.a;
        if (z) {
            textView.setText(of6.M0(z2 ? 2131752270 : 2131743371, null));
        } else {
            textView.setText(of6.M0(z2 ? 2131752283 : 2131743374, null));
        }
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new bm(ol.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        pg7 pg7Var;
        og7 d;
        int i2;
        rtb rtbVar;
        rtb rtbVar2;
        rtb rtbVar3;
        rtb rtbVar4;
        z88 z88Var = this.d;
        g98 g98Var = z88Var.q0;
        int i3 = z88Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return g98Var.getThemedColor(wtb.r8[i3]);
            }
            if (z88Var.n0) {
                i2 = ((e) g98Var).currentAccount;
                pg7Var = yg7.s1(i2).F3;
            } else {
                i = ((e) g98Var).currentAccount;
                pg7Var = yg7.s1(i).G3;
            }
            return (pg7Var == null || (d = pg7Var.d(z88Var.h)) == null) ? g98Var.getThemedColor(wtb.r8[0]) : d.f();
        }
        int i4 = wtb.s8;
        if (ol.B(g98Var.getThemedColor(i4)) > 0.8f) {
            int i5 = wtb.n6;
            rtbVar4 = ((e) g98Var).resourceProvider;
            return wtb.v0(i5, rtbVar4);
        }
        if (ol.B(g98Var.getThemedColor(i4)) < 0.2f) {
            int i6 = wtb.A8;
            rtbVar3 = ((e) g98Var).resourceProvider;
            return wtb.p1(0.5f, wtb.v0(i6, rtbVar3));
        }
        int i7 = wtb.d6;
        rtbVar = ((e) g98Var).resourceProvider;
        int v0 = wtb.v0(i7, rtbVar);
        rtbVar2 = ((e) g98Var).resourceProvider;
        return wtb.v(v0, wtb.p1(0.7f, g98.z0(wtb.v0(i4, rtbVar2))));
    }

    public final void b(boolean z) {
        z88 z88Var = this.d;
        long j = z88Var.n;
        bm bmVar = this.c;
        if (j != 0) {
            bmVar.j(j, z);
            this.b = null;
        } else {
            bmVar.g(null, z);
            if (this.b == null) {
                this.b = new mqb(of6.M0(z88Var.q0.a ? 2131752269 : 2131743370, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = of6.a0;
        bm bmVar = this.c;
        int M = z ? ol.M(21.0f) : (getWidth() - bmVar.s) - ol.M(21.0f);
        int height = getHeight();
        int i = bmVar.s;
        int i2 = bmVar.s;
        bmVar.setBounds(M, (height - i) / 2, of6.a0 ? ol.M(21.0f) + i2 : getWidth() - ol.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        bm bmVar = this.c;
        bmVar.k(valueOf);
        mqb mqbVar = this.b;
        if (mqbVar != null) {
            mqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(wtb.q6), canvas);
        } else {
            bmVar.draw(canvas);
        }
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        g98 g98Var = this.d.q0;
        setBackgroundColor(g98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(g98Var.getThemedColor(wtb.G6));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
