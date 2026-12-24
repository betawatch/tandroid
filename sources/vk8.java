// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vk8 extends FrameLayout implements e8c {
    public final TextView a;
    public z4c b;
    public final pn c;
    public final /* synthetic */ wk8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk8(wk8 wk8Var, Context context) {
        super(context);
        this.d = wk8Var;
        int i = l8c.X5;
        dl8 dl8Var = wk8Var.t0;
        n9c.h(i, dl8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.A6, dl8Var.getResourceProvider());
        boolean z = wk8Var.q0;
        boolean z2 = dl8Var.a;
        if (z) {
            textView.setText(xo6.M0(z2 ? 2131752237 : 2131743176, null));
        } else {
            textView.setText(xo6.M0(z2 ? 2131752250 : 2131743179, null));
        }
        addView(textView, mgf.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pn(cn.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        gq7 gq7Var;
        fq7 d;
        int i2;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        wk8 wk8Var = this.d;
        dl8 dl8Var = wk8Var.t0;
        int i3 = wk8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return dl8Var.getThemedColor(l8c.l8[i3]);
            }
            if (wk8Var.q0) {
                i2 = ((e) dl8Var).currentAccount;
                gq7Var = pq7.v1(i2).K3;
            } else {
                i = ((e) dl8Var).currentAccount;
                gq7Var = pq7.v1(i).L3;
            }
            return (gq7Var == null || (d = gq7Var.d(wk8Var.h)) == null) ? dl8Var.getThemedColor(l8c.l8[0]) : d.f();
        }
        int i4 = l8c.m8;
        if (cn.B(dl8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = l8c.h6;
            h8cVar4 = ((e) dl8Var).resourceProvider;
            return l8c.u0(i5, h8cVar4);
        }
        if (cn.B(dl8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = l8c.u8;
            h8cVar3 = ((e) dl8Var).resourceProvider;
            return l8c.q1(0.5f, l8c.u0(i6, h8cVar3));
        }
        int i7 = l8c.X5;
        h8cVar = ((e) dl8Var).resourceProvider;
        int u0 = l8c.u0(i7, h8cVar);
        h8cVar2 = ((e) dl8Var).resourceProvider;
        return l8c.s(u0, l8c.q1(0.7f, dl8.H0(l8c.u0(i4, h8cVar2))));
    }

    public final void b(boolean z) {
        wk8 wk8Var = this.d;
        long j = wk8Var.n;
        pn pnVar = this.c;
        if (j != 0) {
            pnVar.j(j, z);
            this.b = null;
        } else {
            pnVar.g(null, z);
            if (this.b == null) {
                this.b = new z4c(xo6.M0(wk8Var.t0.a ? 2131752236 : 2131743175, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = xo6.a0;
        pn pnVar = this.c;
        int M = z ? cn.M(21.0f) : (getWidth() - pnVar.s) - cn.M(21.0f);
        int height = getHeight();
        int i = pnVar.s;
        int i2 = pnVar.s;
        pnVar.setBounds(M, (height - i) / 2, xo6.a0 ? cn.M(21.0f) + i2 : getWidth() - cn.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        pn pnVar = this.c;
        pnVar.k(valueOf);
        z4c z4cVar = this.b;
        if (z4cVar != null) {
            z4cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(l8c.k6), canvas);
        } else {
            pnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        dl8 dl8Var = this.d.t0;
        setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
        this.a.setTextColor(dl8Var.getThemedColor(l8c.A6));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
