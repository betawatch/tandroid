// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wna extends nx0 implements hq7 {
    public final yz9 l1;
    public final s20 m1;
    public final Drawable n1;
    public TextView o1;
    public int p1;
    public boolean q1;
    public final vna r1;
    public int s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wna(Context context, vna vnaVar, trb trbVar) {
        super(1, trbVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        lq7.e().b(this, lq7.G4);
        this.r1 = vnaVar;
        J();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.n1 = mutate;
        int i = xrb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(i, this.J0), PorterDuff.Mode.MULTIPLY));
        i46 i46Var = new i46((byte) 24, context, this);
        this.b = i46Var;
        i46Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        yz9 yz9Var = new yz9((byte) 3, context, this);
        this.l1 = yz9Var;
        getContext();
        yz9Var.setLayoutManager(new e76(1, false));
        s20 s20Var = new s20(this, context, (byte) 15);
        this.m1 = s20Var;
        yz9Var.setAdapter(s20Var);
        yz9Var.setVerticalScrollBarEnabled(false);
        yz9Var.setClipToPadding(false);
        yz9Var.setEnabled(true);
        vsb.l(yz9Var, 21, xrb.A5, trbVar);
        yz9Var.setOnScrollListener(new jc8(this, (byte) 22));
        yz9Var.setOnItemClickListener(new h79(this, (byte) 9));
        this.b.addView(yz9Var, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, rwe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        vsb.h(xrb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = xrb.Zi;
        vsb.X(textView, i3, null);
        textView.setGravity(17);
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false) & 268435455, 0, -1);
        rsb g = vsb.g(i3, 15);
        textView.setBackground(f0);
        vsb.j(textView, f0, null, g, null);
        textView.setPadding(hl.M(33.0f), 0, hl.M(33.0f), 0);
        textView.setText(xd6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(hl.o());
        b6Var.addView(textView, rwe.e(-2, -1, 51));
        LinearLayout i4 = jl9.i(context, 0);
        hf0 f02 = xrb.f0(xrb.w0(null, i3, false) & 268435455, 0, -1);
        rsb g2 = vsb.g(i3, 15);
        i4.setBackground(f02);
        vsb.j(i4, f02, null, g2, null);
        i4.setPadding(hl.M(33.0f), 0, hl.M(33.0f), 0);
        b6Var.addView(i4, rwe.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        tn8.v(textView2, 1, 13.0f);
        vsb.X(textView2, xrb.cj, null);
        textView2.setGravity(17);
        int M = hl.M(11.0f);
        int i5 = xrb.bj;
        ShapeDrawable b0 = xrb.b0(M, xrb.w0(null, i5, false));
        rsb M2 = vsb.M(i5);
        textView2.setBackground(b0);
        vsb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(hl.M(23.0f));
        textView2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), hl.M(1.0f));
        TextView m = tn8.m(i4, textView2, rwe.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        vsb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(hl.M(8.0f));
        m.setText(xd6.M0(2131745360, null).toUpperCase());
        m.setTypeface(hl.o());
        i4.addView(m, rwe.r(-2, -2, 16));
        vsb.h(i, trbVar, b6Var);
        this.b.addView(b6Var, rwe.e(-1, 48, 83));
        textView.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        vsb.X(textView, xrb.q7, trbVar);
        textView.setText(xd6.M0(2131744489, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: una
            public final /* synthetic */ wna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                wna wnaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new if6(rf6.f(i6), (byte) 5));
                        }
                        wnaVar.dismiss();
                        break;
                    default:
                        wnaVar.dismiss();
                        break;
                }
            }
        });
        vsb.X(m, xrb.n5, trbVar);
        m.setText(xd6.M0(2131751998, null).toUpperCase());
        i4.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) { // from class: una
            public final /* synthetic */ wna b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                wna wnaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new if6(rf6.f(i6), (byte) 5));
                        }
                        wnaVar.dismiss();
                        break;
                    default:
                        wnaVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        s20Var.f();
    }

    public static qf6 E0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = rf6.f(i2).J;
            if (i < arrayList.size()) {
                return (qf6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void F0() {
        yz9 yz9Var = this.l1;
        if (yz9Var.getChildCount() <= 0) {
            int paddingTop = yz9Var.getPaddingTop();
            this.p1 = paddingTop;
            yz9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = yz9Var.getChildAt(0);
        ba9 ba9Var = (ba9) yz9Var.H(childAt);
        int top = childAt.getTop() - hl.M(8.0f);
        if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
            i = top;
        }
        if (this.p1 != i) {
            this.p1 = i;
            yz9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.G4) {
            if (rf6.g() == 0) {
                dismiss();
            } else {
                this.m1.f();
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        lq7.e().n(this, lq7.G4);
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
            int v0 = xrb.v0(xrb.h5, this.J0);
            Drawable drawable = this.n1;
            if (drawable == null || v0 == this.s1) {
                return;
            }
            this.s1 = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
