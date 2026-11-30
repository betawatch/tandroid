// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y58 extends FrameLayout implements hqb {
    public final TextView a;
    public enb b;
    public final tl c;
    public final /* synthetic */ z58 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y58(z58 z58Var, Context context) {
        super(context);
        this.d = z58Var;
        int i = pqb.d6;
        g68 g68Var = z58Var.q0;
        nrb.h(i, g68Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.G6, g68Var.getResourceProvider());
        boolean z = z58Var.n0;
        boolean z2 = g68Var.a;
        if (z) {
            textView.setText(sc6.M0(z2 ? 2131752270 : 2131743377, null));
        } else {
            textView.setText(sc6.M0(z2 ? 2131752283 : 2131743380, null));
        }
        addView(textView, que.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new tl(gl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        td7 td7Var;
        sd7 d;
        int i2;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        z58 z58Var = this.d;
        g68 g68Var = z58Var.q0;
        int i3 = z58Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return g68Var.getThemedColor(pqb.r8[i3]);
            }
            if (z58Var.n0) {
                i2 = ((e) g68Var).currentAccount;
                td7Var = ce7.s1(i2).F3;
            } else {
                i = ((e) g68Var).currentAccount;
                td7Var = ce7.s1(i).G3;
            }
            return (td7Var == null || (d = td7Var.d(z58Var.h)) == null) ? g68Var.getThemedColor(pqb.r8[0]) : d.f();
        }
        int i4 = pqb.s8;
        if (gl.B(g68Var.getThemedColor(i4)) > 0.8f) {
            int i5 = pqb.n6;
            kqbVar4 = ((e) g68Var).resourceProvider;
            return pqb.v0(i5, kqbVar4);
        }
        if (gl.B(g68Var.getThemedColor(i4)) < 0.2f) {
            int i6 = pqb.A8;
            kqbVar3 = ((e) g68Var).resourceProvider;
            return pqb.p1(0.5f, pqb.v0(i6, kqbVar3));
        }
        int i7 = pqb.d6;
        kqbVar = ((e) g68Var).resourceProvider;
        int v0 = pqb.v0(i7, kqbVar);
        kqbVar2 = ((e) g68Var).resourceProvider;
        return pqb.v(v0, pqb.p1(0.7f, g68.y0(pqb.v0(i4, kqbVar2))));
    }

    public final void b(boolean z) {
        z58 z58Var = this.d;
        long j = z58Var.n;
        tl tlVar = this.c;
        if (j != 0) {
            tlVar.j(j, z);
            this.b = null;
        } else {
            tlVar.g(null, z);
            if (this.b == null) {
                this.b = new enb(sc6.M0(z58Var.q0.a ? 2131752269 : 2131743376, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = sc6.a0;
        tl tlVar = this.c;
        int M = z ? gl.M(21.0f) : (getWidth() - tlVar.s) - gl.M(21.0f);
        int height = getHeight();
        int i = tlVar.s;
        int i2 = tlVar.s;
        tlVar.setBounds(M, (height - i) / 2, sc6.a0 ? gl.M(21.0f) + i2 : getWidth() - gl.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        tl tlVar = this.c;
        tlVar.k(valueOf);
        enb enbVar = this.b;
        if (enbVar != null) {
            enbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(pqb.q6), canvas);
        } else {
            tlVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        g68 g68Var = this.d.q0;
        setBackgroundColor(g68Var.getThemedColor(pqb.d6));
        this.a.setTextColor(g68Var.getThemedColor(pqb.G6));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
