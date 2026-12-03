// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z88 extends FrameLayout implements ptb {
    public final TextView a;
    public nqb b;
    public final cm c;
    public final /* synthetic */ a98 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z88(a98 a98Var, Context context) {
        super(context);
        this.d = a98Var;
        int i = wtb.d6;
        h98 h98Var = a98Var.q0;
        uub.h(i, h98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, h98Var.getResourceProvider());
        boolean z = a98Var.n0;
        boolean z2 = h98Var.a;
        if (z) {
            textView.setText(qf6.M0(z2 ? 2131752270 : 2131743369, null));
        } else {
            textView.setText(qf6.M0(z2 ? 2131752283 : 2131743372, null));
        }
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new cm(pl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        rg7 rg7Var;
        qg7 d;
        int i2;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        a98 a98Var = this.d;
        h98 h98Var = a98Var.q0;
        int i3 = a98Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return h98Var.getThemedColor(wtb.r8[i3]);
            }
            if (a98Var.n0) {
                i2 = ((e) h98Var).currentAccount;
                rg7Var = ah7.s1(i2).H3;
            } else {
                i = ((e) h98Var).currentAccount;
                rg7Var = ah7.s1(i).I3;
            }
            return (rg7Var == null || (d = rg7Var.d(a98Var.h)) == null) ? h98Var.getThemedColor(wtb.r8[0]) : d.f();
        }
        int i4 = wtb.s8;
        if (pl.B(h98Var.getThemedColor(i4)) > 0.8f) {
            int i5 = wtb.n6;
            stbVar4 = ((e) h98Var).resourceProvider;
            return wtb.v0(i5, stbVar4);
        }
        if (pl.B(h98Var.getThemedColor(i4)) < 0.2f) {
            int i6 = wtb.A8;
            stbVar3 = ((e) h98Var).resourceProvider;
            return wtb.p1(0.5f, wtb.v0(i6, stbVar3));
        }
        int i7 = wtb.d6;
        stbVar = ((e) h98Var).resourceProvider;
        int v0 = wtb.v0(i7, stbVar);
        stbVar2 = ((e) h98Var).resourceProvider;
        return wtb.v(v0, wtb.p1(0.7f, h98.z0(wtb.v0(i4, stbVar2))));
    }

    public final void b(boolean z) {
        a98 a98Var = this.d;
        long j = a98Var.n;
        cm cmVar = this.c;
        if (j != 0) {
            cmVar.j(j, z);
            this.b = null;
        } else {
            cmVar.g(null, z);
            if (this.b == null) {
                this.b = new nqb(qf6.M0(a98Var.q0.a ? 2131752269 : 2131743368, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = qf6.a0;
        cm cmVar = this.c;
        int M = z ? pl.M(21.0f) : (getWidth() - cmVar.s) - pl.M(21.0f);
        int height = getHeight();
        int i = cmVar.s;
        int i2 = cmVar.s;
        cmVar.setBounds(M, (height - i) / 2, qf6.a0 ? pl.M(21.0f) + i2 : getWidth() - pl.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        cm cmVar = this.c;
        cmVar.k(valueOf);
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            nqbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(wtb.q6), canvas);
        } else {
            cmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        h98 h98Var = this.d.q0;
        setBackgroundColor(h98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(wtb.G6));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
