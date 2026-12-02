// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class z88 extends FrameLayout implements ptb {
    public final TextView a;
    public nqb b;
    public final bm c;
    public final /* synthetic */ a98 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z88(a98 a98Var, Context context) {
        super(context);
        this.d = a98Var;
        int i = xtb.d6;
        h98 h98Var = a98Var.q0;
        vub.h(i, h98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.G6, h98Var.getResourceProvider());
        boolean z = a98Var.n0;
        boolean z2 = h98Var.a;
        if (z) {
            textView.setText(pf6.M0(z2 ? 2131752270 : 2131743371, null));
        } else {
            textView.setText(pf6.M0(z2 ? 2131752283 : 2131743374, null));
        }
        addView(textView, tye.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new bm(ol.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        qg7 qg7Var;
        pg7 d;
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
                return h98Var.getThemedColor(xtb.r8[i3]);
            }
            if (a98Var.n0) {
                i2 = ((e) h98Var).currentAccount;
                qg7Var = zg7.s1(i2).F3;
            } else {
                i = ((e) h98Var).currentAccount;
                qg7Var = zg7.s1(i).G3;
            }
            return (qg7Var == null || (d = qg7Var.d(a98Var.h)) == null) ? h98Var.getThemedColor(xtb.r8[0]) : d.f();
        }
        int i4 = xtb.s8;
        if (ol.B(h98Var.getThemedColor(i4)) > 0.8f) {
            int i5 = xtb.n6;
            stbVar4 = ((e) h98Var).resourceProvider;
            return xtb.v0(i5, stbVar4);
        }
        if (ol.B(h98Var.getThemedColor(i4)) < 0.2f) {
            int i6 = xtb.A8;
            stbVar3 = ((e) h98Var).resourceProvider;
            return xtb.p1(0.5f, xtb.v0(i6, stbVar3));
        }
        int i7 = xtb.d6;
        stbVar = ((e) h98Var).resourceProvider;
        int v0 = xtb.v0(i7, stbVar);
        stbVar2 = ((e) h98Var).resourceProvider;
        return xtb.v(v0, xtb.p1(0.7f, h98.z0(xtb.v0(i4, stbVar2))));
    }

    public final void b(boolean z) {
        a98 a98Var = this.d;
        long j = a98Var.n;
        bm bmVar = this.c;
        if (j != 0) {
            bmVar.j(j, z);
            this.b = null;
        } else {
            bmVar.g(null, z);
            if (this.b == null) {
                this.b = new nqb(pf6.M0(a98Var.q0.a ? 2131752269 : 2131743370, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = pf6.a0;
        bm bmVar = this.c;
        int M = z ? ol.M(21.0f) : (getWidth() - bmVar.s) - ol.M(21.0f);
        int height = getHeight();
        int i = bmVar.s;
        int i2 = bmVar.s;
        bmVar.setBounds(M, (height - i) / 2, pf6.a0 ? ol.M(21.0f) + i2 : getWidth() - ol.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        bm bmVar = this.c;
        bmVar.k(valueOf);
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            nqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(xtb.q6), canvas);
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

    @Override // ptb
    public final void updateColors() {
        h98 h98Var = this.d.q0;
        setBackgroundColor(h98Var.getThemedColor(xtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(xtb.G6));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
