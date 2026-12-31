// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x05 extends sy0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final rua C1;
    public final fn2[] D1;
    public final fn2[] E1;
    public final bg0 k1;
    public final nxc l1;
    public final String m1;
    public final long n1;
    public final kl5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final k61 u1;
    public final xo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final tq9 y1;
    public wk z1;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0079, code lost:
    
        if (r8.amount == 0) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x05(final int i, final long j, rua ruaVar, nxc nxcVar, final wue wueVar, final Context context) {
        super(1, wueVar, context, true);
        boolean z;
        boolean z2;
        wk h;
        wk j2;
        xk xkVar;
        xk xkVar2;
        s8d b2;
        tq9 tq9Var = new tq9((byte) 4);
        e17[] e17VarArr = (e17[]) tq9Var.b;
        this.y1 = tq9Var;
        this.D1 = new fn2[1];
        this.E1 = new fn2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = nxcVar;
        StringBuilder sb = new StringBuilder();
        sb.append(nxcVar.title);
        sb.append(" #");
        this.m1 = zo6.m(nxcVar.num, ',', sb);
        this.C1 = ruaVar;
        this.y = true;
        this.R0 = true;
        int i2 = ave.U6;
        p0(i2);
        F(i2);
        this.d0 = i2;
        l0b v = l0b.v(i, true);
        if (v.b) {
            a.t();
            if (!n21.a()) {
                a.q();
                xxc m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && gg7.w1(i).c2(j) == null && (b2 = gg7.w1(i).b2(Long.valueOf(j))) != null) {
                gg7.w1(i).i3(b2, 0, false, null);
            }
            us usVar = gg7.w1(i).r4;
            long j3 = nxcVar.offer_min_stars;
            xk xkVar3 = xk.a;
            wk h2 = wk.h(j3, xkVar3);
            z2 = z;
            h = wk.h(Math.max(h2.a() << 1, usVar.p.f()), xkVar3);
            xk xkVar4 = xk.b;
            wk j4 = wk.j(Math.max(h2.e(xkVar4).o(2).b, usVar.q.f()), xkVar4);
            j2 = wk.j(Math.max(j4.b << 1, usVar.r.f()), xkVar4);
            xkVar = h2.a;
            if (xkVar == h.a) {
                e17VarArr[xkVar.ordinal()] = new e17(h2, h, (byte) 3);
            }
            xkVar2 = j4.a;
            if (xkVar2 == j2.a) {
                e17VarArr[xkVar2.ordinal()] = new e17(j4, j2, (byte) 3);
            }
            LinearLayout j5 = dd8.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(rf6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(8388627);
            int i3 = ave.A6;
            bwe.X(textView, i3, wueVar);
            j5.addView(textView, g2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                kl5 kl5Var = new kl5(context, wueVar);
                this.o1 = kl5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(rf6.M0(2131743790, null));
                arrayList.add(rf6.M0(2131743789, null));
                kl5Var.b(arrayList, new bg1(this, (byte) 2));
                j5.addView(kl5Var, g2i.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout y0 = qz7.y0(context, wueVar);
            j5.addView(y0, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            os2.t(textView2, 1, 15.0f);
            bwe.X(textView2, ave.F6, wueVar);
            y0.addView(textView2, g2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            y0.addView(frameLayout, g2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(pm.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = ave.i6;
            editTextBoldCursor.setCursorColor(ave.u0(i4, wueVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(ave.u0(ave.B6, wueVar));
            bwe.X(editTextBoldCursor, i3, wueVar);
            frameLayout.addView(editTextBoldCursor, g2i.d(-1, -1.0f, ws7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            xo xoVar = new xo(context, false, false, false);
            this.v1 = xoVar;
            int i5 = ave.s6;
            bwe.U(xoVar, i5, wueVar);
            xoVar.setTextSize(pm.M(17.0f));
            xoVar.setGravity(5);
            frameLayout.addView(xoVar, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout y02 = qz7.y0(context, wueVar);
            y02.setOrientation(0);
            y02.setGravity(16);
            j5.addView(y02, g2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            of4.v(16.0f, 2131749578, 1, textView4, null);
            bwe.X(textView4, i3, wueVar);
            TextView l = dd8.l(y02, textView4, g2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = l;
            l.setTextSize(1, 16.0f);
            l.setGravity(16);
            l.setCompoundDrawablePadding(pm.M(4.0f));
            bwe.X(l, i4, wueVar);
            y02.addView(l, g2i.t(-2, -1, 16, 0, 0, 14, 0));
            y02.setOnClickListener(new dg3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            bwe.X(textView5, i5, wueVar);
            j5.addView(textView5, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            k61 i6 = loa.i(24, wueVar, context, true);
            this.u1 = i6;
            i6.setOnClickListener(new View.OnClickListener() { // from class: u05
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i7;
                    x05 x05Var;
                    int i8;
                    x05 x05Var2 = x05.this;
                    if (x05Var2.u1.h0) {
                        int i9 = i;
                        if (gg7.w1(i9).B2()) {
                            rzg.b(i9);
                            return;
                        }
                        l0b u = l0b.u(i9, x05Var2.z1.a);
                        wk m2 = u.e ? wk.m(u.m()) : null;
                        xk xkVar5 = xk.a;
                        xk xkVar6 = xk.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            wk wkVar = x05Var2.z1;
                            if (j6 >= wkVar.b) {
                                String str = x05Var2.m1;
                                long j7 = x05Var2.n1;
                                String d = wkVar.d();
                                final boolean z3 = x05Var2.z1.a == xkVar6;
                                LinearLayout linearLayout = new LinearLayout(x05Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(x05Var2.getContext());
                                textView6.setText(rf6.M0(2131749580, null));
                                int i10 = ave.d5;
                                of4.x(textView6, i10, x05Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, g2i.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(x05Var2.getContext());
                                bwe.X(textView7, i10, x05Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(pm.X2(x05Var2.z1.a == xkVar5 ? rf6.a0(null, null, 2131749531, d, nth.s(j7), str) : rf6.a0(null, null, 2131749530, d, nth.s(j7), str)));
                                linearLayout.addView(textView7, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                                mqe mqeVar = new mqe(x05Var2.getContext(), x05Var2.K0);
                                final long Q1 = gg7.w1(x05Var2.a).Q1(j7);
                                final wk h3 = wk.h(Q1, xkVar5);
                                mqeVar.g(rf6.M0(2131749552, null), n2b.j1(z3, rf6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i7 = 0;
                                    mqeVar.g(rf6.M0(2131749553, null), n2b.j1(false, rf6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                                } else {
                                    i7 = 0;
                                }
                                mqeVar.g(rf6.M0(2131749554, null), rf6.G(x05Var2.A1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                                linearLayout.addView(mqeVar, g2i.t(-1, -2, 48, 23, 16, 23, 4));
                                hba.B(x05Var2.a);
                                final long D = hba.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) n2b.e1(rf6.a0(null, null, 2131749560, d), z3));
                                    x05Var = x05Var2;
                                    i8 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(rf6.V(null, null, 2131749559, n2b.e1(rf6.a0(null, null, 2131749558, d), true), n2b.c1(rf6.a0(null, null, 2131749558, h3.d()))));
                                    x05Var = x05Var2;
                                    i8 = 0;
                                } else {
                                    x05Var = x05Var2;
                                    String d2 = wk.j(x05Var2.z1.b + h3.b, xkVar5).d();
                                    i8 = 0;
                                    spannableStringBuilder.append((CharSequence) n2b.c1(rf6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, x05Var.K0, x05Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final x05 x05Var3 = x05Var;
                                alertDialog$Builder.j(spannableStringBuilder, new te() { // from class: w05
                                    @Override // te
                                    public final void q(bf bfVar, int i11) {
                                        long j8 = Q1;
                                        x05 x05Var4 = x05.this;
                                        if (j8 > 0) {
                                            int i12 = x05Var4.a;
                                            xk xkVar7 = xk.a;
                                            l0b u2 = l0b.u(i12, xkVar7);
                                            wk m3 = u2.e ? wk.m(u2.m()) : null;
                                            wk h4 = z3 ? wk.h(j8, xkVar7) : wk.j(x05Var4.z1.b + h3.b, xkVar7);
                                            if (m3 == null || m3.b < h4.b) {
                                                new c2b(x05Var4.getContext(), x05Var4.K0, h4.a(), 14, null, null, x05Var4.n1).show();
                                                return;
                                            }
                                        }
                                        t11 h5 = bfVar.h(-1, true, true);
                                        h5.d();
                                        vie vieVar = new vie();
                                        vieVar.price = x05Var4.z1.q();
                                        vieVar.peer = gg7.w1(x05Var4.a).n1(x05Var4.n1);
                                        vieVar.duration = x05Var4.A1;
                                        vieVar.slug = x05Var4.l1.slug;
                                        vieVar.random_id = D;
                                        if (j8 > 0) {
                                            vieVar.flags |= 1;
                                            vieVar.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(x05Var4.a).sendRequestTyped(vieVar, new p(x05Var4, h5, bfVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.Y0 = true;
                                bfVar.show();
                                return;
                            }
                        }
                        wk wkVar2 = x05Var2.z1;
                        xk xkVar7 = wkVar2.a;
                        Context context2 = context;
                        wue wueVar2 = wueVar;
                        if (xkVar7 == xkVar5) {
                            new c2b(context2, wueVar2, wkVar2.a(), 14, null, null, j).show();
                        } else if (xkVar7 == xkVar6) {
                            new yoe(context2, wueVar2, wkVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(i6, g2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            bg0 bg0Var = new bg0(i, wueVar, context);
            this.k1 = bg0Var;
            u8i.a(bg0Var);
            bg0Var.setOnClickListener(new v05(this, context, wueVar, (byte) 0));
            this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
            z0(wk.j(0L, xkVar3), false, true, false);
            A0(86400, false);
            editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 2));
        }
        z = false;
        if (j > 0) {
            gg7.w1(i).i3(b2, 0, false, null);
        }
        us usVar2 = gg7.w1(i).r4;
        long j32 = nxcVar.offer_min_stars;
        xk xkVar32 = xk.a;
        wk h22 = wk.h(j32, xkVar32);
        z2 = z;
        h = wk.h(Math.max(h22.a() << 1, usVar2.p.f()), xkVar32);
        xk xkVar42 = xk.b;
        wk j42 = wk.j(Math.max(h22.e(xkVar42).o(2).b, usVar2.q.f()), xkVar42);
        j2 = wk.j(Math.max(j42.b << 1, usVar2.r.f()), xkVar42);
        xkVar = h22.a;
        if (xkVar == h.a) {
        }
        xkVar2 = j42.a;
        if (xkVar2 == j2.a) {
        }
        LinearLayout j52 = dd8.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(rf6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(pm.o());
        textView6.setGravity(8388627);
        int i32 = ave.A6;
        bwe.X(textView6, i32, wueVar);
        j52.addView(textView6, g2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout y03 = qz7.y0(context, wueVar);
        j52.addView(y03, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        os2.t(textView22, 1, 15.0f);
        bwe.X(textView22, ave.F6, wueVar);
        y03.addView(textView22, g2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        y03.addView(frameLayout2, g2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(pm.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = ave.i6;
        editTextBoldCursor2.setCursorColor(ave.u0(i42, wueVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(ave.u0(ave.B6, wueVar));
        bwe.X(editTextBoldCursor2, i32, wueVar);
        frameLayout2.addView(editTextBoldCursor2, g2i.d(-1, -1.0f, ws7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.v1 = xoVar2;
        int i52 = ave.s6;
        bwe.U(xoVar2, i52, wueVar);
        xoVar2.setTextSize(pm.M(17.0f));
        xoVar2.setGravity(5);
        frameLayout2.addView(xoVar2, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y022 = qz7.y0(context, wueVar);
        y022.setOrientation(0);
        y022.setGravity(16);
        j52.addView(y022, g2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        of4.v(16.0f, 2131749578, 1, textView42, null);
        bwe.X(textView42, i32, wueVar);
        TextView l2 = dd8.l(y022, textView42, g2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = l2;
        l2.setTextSize(1, 16.0f);
        l2.setGravity(16);
        l2.setCompoundDrawablePadding(pm.M(4.0f));
        bwe.X(l2, i42, wueVar);
        y022.addView(l2, g2i.t(-2, -1, 16, 0, 0, 14, 0));
        y022.setOnClickListener(new dg3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        bwe.X(textView52, i52, wueVar);
        j52.addView(textView52, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        k61 i62 = loa.i(24, wueVar, context, true);
        this.u1 = i62;
        i62.setOnClickListener(new View.OnClickListener() { // from class: u05
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                x05 x05Var;
                int i8;
                x05 x05Var2 = x05.this;
                if (x05Var2.u1.h0) {
                    int i9 = i;
                    if (gg7.w1(i9).B2()) {
                        rzg.b(i9);
                        return;
                    }
                    l0b u = l0b.u(i9, x05Var2.z1.a);
                    wk m2 = u.e ? wk.m(u.m()) : null;
                    xk xkVar5 = xk.a;
                    xk xkVar6 = xk.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        wk wkVar = x05Var2.z1;
                        if (j6 >= wkVar.b) {
                            String str = x05Var2.m1;
                            long j7 = x05Var2.n1;
                            String d = wkVar.d();
                            final boolean z3 = x05Var2.z1.a == xkVar6;
                            LinearLayout linearLayout = new LinearLayout(x05Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(x05Var2.getContext());
                            textView62.setText(rf6.M0(2131749580, null));
                            int i10 = ave.d5;
                            of4.x(textView62, i10, x05Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, g2i.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(x05Var2.getContext());
                            bwe.X(textView7, i10, x05Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(pm.X2(x05Var2.z1.a == xkVar5 ? rf6.a0(null, null, 2131749531, d, nth.s(j7), str) : rf6.a0(null, null, 2131749530, d, nth.s(j7), str)));
                            linearLayout.addView(textView7, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                            mqe mqeVar = new mqe(x05Var2.getContext(), x05Var2.K0);
                            final long Q1 = gg7.w1(x05Var2.a).Q1(j7);
                            final wk h3 = wk.h(Q1, xkVar5);
                            mqeVar.g(rf6.M0(2131749552, null), n2b.j1(z3, rf6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i7 = 0;
                                mqeVar.g(rf6.M0(2131749553, null), n2b.j1(false, rf6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            mqeVar.g(rf6.M0(2131749554, null), rf6.G(x05Var2.A1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(mqeVar, g2i.t(-1, -2, 48, 23, 16, 23, 4));
                            hba.B(x05Var2.a);
                            final long D = hba.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) n2b.e1(rf6.a0(null, null, 2131749560, d), z3));
                                x05Var = x05Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(rf6.V(null, null, 2131749559, n2b.e1(rf6.a0(null, null, 2131749558, d), true), n2b.c1(rf6.a0(null, null, 2131749558, h3.d()))));
                                x05Var = x05Var2;
                                i8 = 0;
                            } else {
                                x05Var = x05Var2;
                                String d2 = wk.j(x05Var2.z1.b + h3.b, xkVar5).d();
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) n2b.c1(rf6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, x05Var.K0, x05Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final x05 x05Var3 = x05Var;
                            alertDialog$Builder.j(spannableStringBuilder, new te() { // from class: w05
                                @Override // te
                                public final void q(bf bfVar, int i11) {
                                    long j8 = Q1;
                                    x05 x05Var4 = x05.this;
                                    if (j8 > 0) {
                                        int i12 = x05Var4.a;
                                        xk xkVar7 = xk.a;
                                        l0b u2 = l0b.u(i12, xkVar7);
                                        wk m3 = u2.e ? wk.m(u2.m()) : null;
                                        wk h4 = z3 ? wk.h(j8, xkVar7) : wk.j(x05Var4.z1.b + h3.b, xkVar7);
                                        if (m3 == null || m3.b < h4.b) {
                                            new c2b(x05Var4.getContext(), x05Var4.K0, h4.a(), 14, null, null, x05Var4.n1).show();
                                            return;
                                        }
                                    }
                                    t11 h5 = bfVar.h(-1, true, true);
                                    h5.d();
                                    vie vieVar = new vie();
                                    vieVar.price = x05Var4.z1.q();
                                    vieVar.peer = gg7.w1(x05Var4.a).n1(x05Var4.n1);
                                    vieVar.duration = x05Var4.A1;
                                    vieVar.slug = x05Var4.l1.slug;
                                    vieVar.random_id = D;
                                    if (j8 > 0) {
                                        vieVar.flags |= 1;
                                        vieVar.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(x05Var4.a).sendRequestTyped(vieVar, new p(x05Var4, h5, bfVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.Y0 = true;
                            bfVar.show();
                            return;
                        }
                    }
                    wk wkVar2 = x05Var2.z1;
                    xk xkVar7 = wkVar2.a;
                    Context context2 = context;
                    wue wueVar2 = wueVar;
                    if (xkVar7 == xkVar5) {
                        new c2b(context2, wueVar2, wkVar2.a(), 14, null, null, j).show();
                    } else if (xkVar7 == xkVar6) {
                        new yoe(context2, wueVar2, wkVar2, null).show();
                    }
                }
            }
        });
        j52.addView(i62, g2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        bg0 bg0Var2 = new bg0(i, wueVar, context);
        this.k1 = bg0Var2;
        u8i.a(bg0Var2);
        bg0Var2.setOnClickListener(new v05(this, context, wueVar, (byte) 0));
        this.c.addView(bg0Var2, g2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        z0(wk.j(0L, xkVar32), false, true, false);
        A0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new ez4(this, (byte) 2));
    }

    public final void A0(int i, boolean z) {
        if (this.A1 != i) {
            this.A1 = i;
            String G = rf6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new lj4(this, (byte) 24), 50L);
    }

    public final void y0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        k61 k61Var = this.u1;
        if (k61Var.h0 != z2) {
            k61Var.setEnabled(z2);
            k61Var.setClickable(z2);
            if (z) {
                qp8.t(k61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                k61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void z0(wk wkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wk wkVar2 = wkVar;
        xk xkVar = xk.a;
        xk xkVar2 = xk.b;
        wk wkVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (wkVar2 != null) {
            this.z1 = wkVar2;
        } else {
            wkVar2 = wk.j(0L, wkVar3.a);
            this.z1 = wkVar2;
            this.B1 |= 1;
        }
        long j = ((wk) ((e17[]) this.y1.b)[wkVar2.a.ordinal()].c).b;
        wk wkVar4 = this.z1;
        if (j < wkVar4.b) {
            this.B1 |= 4;
        }
        if (!wkVar4.l() && ((wk) ((e17[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || wkVar3.a != this.z1.a;
        boolean z6 = z2 || wkVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            tq9 tq9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            kl5 kl5Var = this.o1;
            boolean z8 = false;
            if (kl5Var != null) {
                kl5Var.a(this.z1.a == xkVar ? 0 : 1, z3);
            }
            String s = nth.s(this.n1);
            xk xkVar3 = this.z1.a;
            if (xkVar3 == xkVar) {
                dd8.p(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((e17[]) tq9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (xkVar3 == xkVar2) {
                dd8.p(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((e17[]) tq9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == xkVar ? 1.0f : 0.0f).scaleX(this.z1.a == xkVar ? 1.0f : 0.0f).scaleY(this.z1.a == xkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == xkVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == xkVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == xkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == xkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == xkVar2 ? 1.0f : 0.0f);
            }
            bg0 bg0Var = this.k1;
            z4 = z8;
            if (bg0Var != null) {
                xk xkVar4 = this.z1.a;
                z4 = z8;
                if (bg0Var.e != xkVar4) {
                    bg0Var.e = xkVar4;
                    bg0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(rf6.M0(this.z1.a == xkVar ? 2131749547 : 2131749539, null));
            tq9 tq9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            xk xkVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = xkVar5 == xkVar ? 2131749545 : 2131749537;
                String d = ((wk) ((e17[]) tq9Var2.b)[xkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                dd8.p(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = xkVar5 == xkVar ? 2131749544 : 2131749536;
                String d2 = ((wk) ((e17[]) tq9Var2.b)[xkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                dd8.p(null, null, i4, objArr2, textView2);
            } else {
                int i5 = xkVar5 == xkVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                dd8.p(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            bwe.X(textView2, z9 ? ave.k7 : ave.s6, this.K0);
            bwe.X(this.q1, z9 ? ave.k7 : ave.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            wk wkVar5 = this.z1;
            boolean z10 = wkVar5.a == xkVar2 ? true : z4;
            k61 k61Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? wkVar5.b() : rf6.E(wkVar5.a(), ',');
            k61Var.i(n2b.B1(n2b.h1(z10, rf6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            y0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xk xkVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = xkVar6 == xkVar2 ? gg7.w1(i6).r4.k.i : gg7.w1(i6).r4.K3.i * 1.0E-5d;
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.z1.c() * d3 * 100.0d), z4));
            this.v1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.z1.b();
            this.q1.setText(b);
            this.q1.setSelection(b.length());
        }
    }
}
