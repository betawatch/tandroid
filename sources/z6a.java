// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z6a extends my0 {
    public final qw7 l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final jo o1;
    public final c61 p1;
    public final jo q1;
    public final ynb r1;
    public final ImageView s1;
    public final ImageView t1;
    public final ok u1;
    public final ok v1;
    public final ok w1;
    public final ok x1;
    public ok y1;
    public int z1;

    public z6a(Context context, wqb wqbVar, int i, ok okVar, xt9 xt9Var) {
        super(1, wqbVar, context, true);
        this.a = i;
        this.Q0 = true;
        this.E = true;
        gs gsVar = ye7.t1(i).m4;
        long max = Math.max(gsVar.q.f(), 10000000L);
        pk pkVar = pk.b;
        this.w1 = ok.j(max, pkVar);
        this.x1 = ok.j(gsVar.r.f(), pkVar);
        long f = gsVar.o.f();
        pk pkVar2 = pk.a;
        this.u1 = ok.h(f, pkVar2);
        this.v1 = ok.h(gsVar.p.f(), pkVar2);
        L(brb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = mk9.j(context, 0);
        linearLayout.addView(j, dve.t(-1, 56, 55, 0, 0, 0, 0));
        jo joVar = new jo(context, false, false, false);
        this.o1 = joVar;
        int i2 = brb.G6;
        asb.U(joVar, i2, null);
        joVar.setTextSize(hm.L(20.0f));
        joVar.setGravity(8388627);
        joVar.setTypeface(hm.o());
        j.addView(joVar, dve.q(-1, -1, 1.0f, op7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, dve.l(1.0f, -1, -2));
        qw7 qw7Var = new qw7(context, null);
        this.l1 = qw7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(hm.L(42.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        asb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        qw7Var.setLeftPadding(hm.L(28.0f));
        qw7Var.e(editTextBoldCursor);
        qw7Var.b(1.0f, okVar != null && !okVar.l() ? 1.0f : 0.0f, false);
        qw7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ut0(this, (byte) 18));
        qw7Var.addView(editTextBoldCursor, dve.e(-1, -2, 48));
        linearLayout2.addView(qw7Var, dve.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        qw7Var.addView(imageView, dve.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.t1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        qw7Var.addView(imageView2, dve.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.q1 = joVar2;
        int i3 = brb.y6;
        asb.U(joVar2, i3, null);
        joVar2.setTextSize(hm.L(13.0f));
        joVar2.setGravity(5);
        qw7Var.addView(joVar2, dve.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n1 = textView;
        asb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, dve.t(-1, -2, 55, 33, 4, 33, 0));
        ynb ynbVar = new ynb(context);
        this.r1 = ynbVar;
        ynbVar.c.setLayoutParams(dve.d(20, 20.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        ynbVar.b(nd6.M0(2131745823, null), nd6.M0(2131745824, null), true, false);
        ynbVar.setOnClickListener(new uo8(this, (byte) 25));
        linearLayout2.addView(ynbVar, dve.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, dve.r(-1, -2, 80));
        c61 i4 = yqb.i(24, wqbVar, context, true);
        this.p1 = i4;
        i4.setOnClickListener(new y09(this, xt9Var, (byte) 10));
        i4.i(nd6.M0(2131745846, null), false, true);
        linearLayout3.addView(i4, dve.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (okVar != null) {
            F0(ok.j(okVar.b, okVar.a), !okVar.l(), true, false);
        } else {
            F0(ok.j(0L, pkVar2), false, true, false);
        }
        this.O = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ti6(this, (byte) 14));
    }

    public final ok E0() {
        return this.y1.a == pk.b ? this.x1 : this.v1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(ok okVar, boolean z, boolean z2, boolean z3) {
        int i;
        pk pkVar = pk.b;
        pk pkVar2 = pk.a;
        ok okVar2 = this.y1;
        int i2 = this.z1;
        this.z1 = 0;
        if (okVar != null) {
            this.y1 = okVar;
        } else {
            this.y1 = ok.j(0L, okVar2.a);
            this.z1 |= 1;
        }
        long j = E0().b;
        ok okVar3 = this.y1;
        if (j < okVar3.b) {
            this.z1 |= 4;
        }
        if (!okVar3.l()) {
            ok okVar4 = this.y1;
            if ((okVar4.a == pkVar ? this.w1 : this.u1).b > okVar4.b) {
                this.z1 |= 2;
            }
        }
        boolean z4 = z2 || okVar2.a != this.y1.a;
        boolean z5 = z2 || okVar2.b != this.y1.b;
        boolean z6 = z2 || i2 != this.z1;
        if (z6) {
            this.l1.a((this.z1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.t1;
            jo joVar = this.o1;
            EditTextBoldCursor editTextBoldCursor = this.m1;
            i = 0;
            pk pkVar3 = this.y1.a;
            if (pkVar3 == pkVar2) {
                joVar.c(nd6.M0(2131745818, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(E0().a()).length())});
            } else if (pkVar3 == pkVar) {
                joVar.c(nd6.M0(2131745817, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(E0().a()).length() + 3)});
            }
            this.r1.c.a(this.y1.a == pkVar, z3);
            ImageView imageView2 = this.s1;
            if (z3) {
                imageView2.animate().alpha(this.y1.a == pkVar2 ? 1.0f : 0.0f).scaleX(this.y1.a == pkVar2 ? 1.0f : 0.0f).scaleY(this.y1.a == pkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.y1.a == pkVar ? 1.0f : 0.0f).scaleX(this.y1.a == pkVar ? 1.0f : 0.0f).scaleY(this.y1.a == pkVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.y1.a == pkVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.y1.a == pkVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            qw7 qw7Var = this.l1;
            int i3 = this.z1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = E0().g();
                qw7Var.setText(nd6.a0(null, null, 2131745820, objArr));
            } else {
                int i4 = i3 & 2;
                ok okVar5 = this.y1;
                if (i4 != 0) {
                    ok okVar6 = okVar5.a == pkVar ? this.w1 : this.u1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = okVar6.g();
                    qw7Var.setText(nd6.a0(null, null, 2131745819, objArr2));
                } else {
                    qw7Var.setText(nd6.M0(okVar5.a == pkVar2 ? 2131745822 : 2131745821, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            c61 c61Var = this.p1;
            boolean z7 = (this.z1 != 0 || this.y1.b <= 0) ? i : 1;
            if (c61Var.e0 != z7) {
                c61Var.setEnabled(z7);
                c61Var.setClickable(z7);
                if (z3) {
                    um8.s(c61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    c61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            gs gsVar = ye7.t1(this.a).m4;
            ok okVar7 = this.y1;
            pk pkVar4 = okVar7.a;
            if (pkVar4 == pkVar2) {
                this.n1.setText(hm.S2(nd6.G((int) ok.j((okVar7.b * gsVar.m.f()) / 1000, okVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (pkVar4 == pkVar) {
                this.n1.setText(hm.S2(nd6.a0(null, null, 2131745827, ok.j((okVar7.b * gsVar.n.f()) / 1000, okVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            pk pkVar5 = this.y1.a;
            int i5 = this.a;
            double d = pkVar5 == pkVar ? ye7.t1(i5).m4.k.i : ye7.t1(i5).m4.A3.i * 1.0E-5d;
            dj0.h();
            sb.append(dj0.f("USD", 2, (long) (this.y1.c() * d * 100.0d), false));
            this.q1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.y1.b();
            this.m1.setText(b);
            this.m1.setSelection(b.length());
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        super.show();
        hm.d3(new xy9(this, (byte) 14), 50L);
    }
}
