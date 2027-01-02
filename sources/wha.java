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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wha extends ny0 implements fq7 {
    public final b78 k1;
    public final aaa l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final vha q1;
    public int r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wha(Context context, vha vhaVar, ave aveVar) {
        super(1, aveVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        jq7.e().b(this, jq7.M4);
        this.q1 = vhaVar;
        D();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        int i = eve.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(eve.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        ks5 ks5Var = new ks5((byte) 29, context, this);
        this.b = ks5Var;
        ks5Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        b78 b78Var = new b78((byte) 7, context, this);
        this.k1 = b78Var;
        getContext();
        b78Var.setLayoutManager(new h66(1, false));
        aaa aaaVar = new aaa(this, context, (byte) 2);
        this.l1 = aaaVar;
        b78Var.setAdapter(aaaVar);
        b78Var.setVerticalScrollBarEnabled(false);
        b78Var.setClipToPadding(false);
        b78Var.setEnabled(true);
        fwe.l(b78Var, 21, eve.u5, aveVar);
        b78Var.setOnScrollListener(new uha(this, b2));
        b78Var.setOnItemClickListener(new k09(this, (byte) 11));
        this.b.addView(b78Var, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, f2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        eg8 eg8Var = new eg8(context, b2);
        fwe.h(eve.X5, null, eg8Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = eve.Ri;
        fwe.X(textView, i3, null);
        textView.setGravity(17);
        km9 d0 = eve.d0(eve.v0(null, i3, false) & 268435455, 0, -1);
        bwe g = fwe.g(i3, 15);
        textView.setBackground(d0);
        fwe.j(textView, d0, null, g, null);
        textView.setPadding(pm.M(33.0f), 0, pm.M(33.0f), 0);
        textView.setText(md6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(pm.o());
        eg8Var.addView(textView, f2i.e(-2, -1, 51));
        LinearLayout j = s98.j(context, 0);
        km9 d02 = eve.d0(eve.v0(null, i3, false) & 268435455, 0, -1);
        bwe g2 = fwe.g(i3, 15);
        j.setBackground(d02);
        fwe.j(j, d02, null, g2, null);
        j.setPadding(pm.M(33.0f), 0, pm.M(33.0f), 0);
        eg8Var.addView(j, f2i.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        qm8.w(textView2, 1, 13.0f);
        fwe.X(textView2, eve.Ui, null);
        textView2.setGravity(17);
        int M = pm.M(11.0f);
        int i4 = eve.Ti;
        ShapeDrawable Z = eve.Z(M, eve.v0(null, i4, false));
        bwe M2 = fwe.M(i4);
        textView2.setBackground(Z);
        fwe.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(pm.M(23.0f));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(1.0f));
        TextView i5 = dja.i(j, textView2, f2i.t(-2, 23, 16, 0, 0, 10, 0), context);
        i5.setTextSize(1, 14.0f);
        fwe.X(i5, i3, null);
        i5.setGravity(17);
        i5.setCompoundDrawablePadding(pm.M(8.0f));
        i5.setText(md6.M0(2131745163, null).toUpperCase());
        i5.setTypeface(pm.o());
        j.addView(i5, f2i.r(-2, -2, 16));
        fwe.h(i, aveVar, eg8Var);
        this.b.addView(eg8Var, f2i.e(-1, 48, 83));
        textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        fwe.X(textView, eve.k7, aveVar);
        textView.setText(md6.M0(2131744223, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: tha
            public final /* synthetic */ wha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                wha whaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new ve6(df6.f(i6), (byte) 5));
                        }
                        whaVar.dismiss();
                        break;
                    default:
                        whaVar.dismiss();
                        break;
                }
            }
        });
        fwe.X(i5, eve.h5, aveVar);
        i5.setText(md6.M0(2131751964, null).toUpperCase());
        j.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) { // from class: tha
            public final /* synthetic */ wha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                wha whaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new ve6(df6.f(i6), (byte) 5));
                        }
                        whaVar.dismiss();
                        break;
                    default:
                        whaVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        aaaVar.f();
    }

    public static cf6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = df6.f(i2).M;
            if (i < arrayList.size()) {
                return (cf6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    public final void A0() {
        b78 b78Var = this.k1;
        if (b78Var.getChildCount() <= 0) {
            int paddingTop = b78Var.getPaddingTop();
            this.o1 = paddingTop;
            b78Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = b78Var.getChildAt(0);
        k79 k79Var = (k79) b78Var.J(childAt);
        int top = childAt.getTop() - pm.M(8.0f);
        if (top > 0 && k79Var != null && k79Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            b78Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.M4) {
            if (df6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.e().n(this, jq7.M4);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable == null || u0 == this.r1) {
                return;
            }
            this.r1 = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
