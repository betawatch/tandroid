// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wa6 extends fg9 {
    public final /* synthetic */ eb6 c;

    public wa6(eb6 eb6Var) {
        this.c = eb6Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        eb6 eb6Var = this.c;
        int i = eb6Var.Y1;
        if ((i == 11 || i == 34) && !eb6Var.P1) {
            return false;
        }
        int i2 = hh9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // lg9
    public final int b() {
        return this.c.b2;
    }

    @Override // lg9
    public final int d(int i) {
        int i2;
        eb6 eb6Var = this.c;
        if (eb6Var.c2 == i) {
            return 0;
        }
        if (eb6Var.d2 == i) {
            return 2;
        }
        if (eb6Var.e2 == i) {
            return 3;
        }
        if (eb6Var.h2 == i) {
            return 5;
        }
        if (eb6Var.i2 == i) {
            return 6;
        }
        if (eb6Var.Q1 == i) {
            return 7;
        }
        if (eb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = eb6Var.l2;
        if (arrayList != null && i >= (i2 = eb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = eb6Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        eb6 eb6Var = this.c;
        int i2 = eb6Var.Y1;
        HashSet hashSet = eb6Var.p2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) eb6Var.Z1.get(i - eb6Var.f2);
            nb nbVar = (nb) view;
            TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
            nbVar.a(chat, false);
            nbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                yl5 yl5Var = (yl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        yl5Var.setText(ki6.M0(2131742248, null));
                        return;
                    } else {
                        yl5Var.setText(ki6.M0(2131748751, null));
                        return;
                    }
                }
                if (eb6Var.P1) {
                    yl5Var.setText(ki6.M0(2131752368, null));
                    return;
                } else if (eb6Var.s2.size() == 1) {
                    yl5Var.setText(ki6.M0(2131752365, null));
                    return;
                } else {
                    yl5Var.setText(ki6.M0(2131752364, null));
                    return;
                }
            }
            if (i3 == 4) {
                mj5 mj5Var = (mj5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) eb6Var.q2.get(i - eb6Var.f2);
                    mj5Var.e(chat2, chat2.title, (String) eb6Var.r2.get(i - eb6Var.f2), ((float) i) != ((float) eb6Var.g2) - 1.0f);
                    mj5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) eb6Var.s2.get(i - eb6Var.f2);
                        ArrayList arrayList = eb6Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        mj5Var.S = true;
                        mj5Var.R = requirementtocontactpremium;
                        mj5Var.g();
                        mj5Var.e(user, by2.m(0, user.first_name, user.last_name), z ? ki6.M0(2131748847, null) : ki6.d0(eb6Var.a, user, null, null), ((float) i) != ((float) eb6Var.g2) - 1.0f);
                        mj5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - eb6Var.k2;
        ArrayList arrayList2 = eb6Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        za6 za6Var = (za6) view;
        ya6 ya6Var = (ya6) eb6Var.l2.get(i4);
        sp0 sp0Var = za6Var.c;
        ImageView imageView = za6Var.a;
        yva yvaVar = za6Var.b;
        if (ya6Var instanceof xa6) {
            za6Var.f = (xa6) ya6Var;
            za6Var.e = null;
            imageView.setVisibility(8);
            yvaVar.setVisibility(8);
            sp0Var.setVisibility(0);
            yva yvaVar2 = za6Var.d;
            xa6 xa6Var = za6Var.f;
            yvaVar2.l(ki6.G(xa6Var.g, xa6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (ya6Var != null) {
            za6Var.f = null;
            za6Var.e = ya6Var;
            imageView.setVisibility(0);
            imageView.setImageResource(za6Var.e.a);
            yvaVar.setVisibility(0);
            ya6 ya6Var2 = za6Var.e;
            if (ya6Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(za6Var.e.d);
                sb.append("_");
                int i5 = za6Var.e.e;
                ki6.D0();
                sb.append(ki6.f1(ki6.D0().A.a(i5)));
                String N0 = ki6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = ki6.N0(za6Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(ss9.k(new StringBuilder(), za6Var.e.e, ""));
                    spannableString.setSpan(new hic(bm.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                yvaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = ki6.M0(ya6Var2.b, null);
                if (za6Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(za6Var.e.c);
                        spannableString2.setSpan(new hic(bm.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    yvaVar.l(spannableStringBuilder2, false);
                } else {
                    yvaVar.l(M0, false);
                }
            }
            sp0Var.setVisibility(8);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        eb6 eb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new va6(this), true, 9);
                view = nbVar;
                break;
            case 2:
                int i2 = gyb.U6;
                View cmaVar = new cma(context, gyb.u0(i2, eb6Var.H0), 0);
                izb.h(i2, eb6Var.H0, cmaVar);
                view = cmaVar;
                break;
            case 3:
                View yl5Var = new yl5(context);
                yl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                view = yl5Var;
                break;
            case 4:
                View mj5Var = new mj5(1, 0, eb6Var.H0, context, false, false);
                int i3 = eb6Var.s0;
                mj5Var.setPadding(i3, 0, i3, 0);
                view = mj5Var;
                break;
            case 5:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setViewType(eb6Var.Y1 == 2 ? 22 : 21);
                ro4Var.setIsSingleCell(true);
                ro4Var.setIgnoreHeightCheck(true);
                ro4Var.setItemsCount(10);
                view = ro4Var;
                break;
            case 6:
                view = new n82(eb6Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                nbVar = new FrameLayout(eb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + eb6Var.s0, 0, bm.M(6.0f) + eb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (eb6Var.H2 == null && bf2.N(eb6Var.Z0())) {
                    eb6Var.H2 = new g76(this, (byte) 3);
                }
                textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(eb6Var.H2 == null ? 18.0f : 50.0f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, l3f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = bm.M(8.0f);
                int i4 = gyb.Y6;
                int u0 = gyb.u0(i4, eb6Var.H0);
                int i5 = gyb.c6;
                int o = hp2.o(gyb.u0(i5, eb6Var.H0), 76);
                zv9 g0 = gyb.g0(M, M, M, M, u0, o, o);
                ezb M2 = izb.M(i4);
                ezb g = izb.g(i5, 76);
                cyb cybVar = eb6Var.H0;
                textView.setBackground(g0);
                izb.j(textView, g0, M2, g, cybVar);
                izb.X(textView, gyb.A6, eb6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: ua6
                    public final /* synthetic */ wa6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        wa6 wa6Var = this.b;
                        switch (b3) {
                            case 0:
                                eb6 eb6Var2 = wa6Var.c;
                                mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                break;
                            case 1:
                                eb6 eb6Var3 = wa6Var.c;
                                bm.g(eb6Var3.W0());
                                eb6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(wa6Var.c.W0());
                                break;
                            default:
                                eb6 eb6Var4 = wa6Var.c;
                                eb6Var4.H2.run();
                                eb6Var4.dismiss();
                                break;
                        }
                    }
                });
                if (eb6Var.H2 != null) {
                    ImageView imageView = new ImageView(eb6Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    izb.s(imageView, gyb.d5, eb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M3 = bm.M(20.0f);
                    int o2 = hp2.o(gyb.u0(i5, eb6Var.H0), 76);
                    zv9 g02 = gyb.g0(M3, M3, M3, M3, 0, o2, o2);
                    ezb g2 = izb.g(i5, 76);
                    cyb cybVar2 = eb6Var.H0;
                    imageView.setBackground(g02);
                    izb.j(imageView, g02, null, g2, cybVar2);
                    nbVar.addView(imageView, l3f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ua6
                        public final /* synthetic */ wa6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            wa6 wa6Var = this.b;
                            switch (b32) {
                                case 0:
                                    eb6 eb6Var2 = wa6Var.c;
                                    mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                    break;
                                case 1:
                                    eb6 eb6Var3 = wa6Var.c;
                                    bm.g(eb6Var3.W0());
                                    eb6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(wa6Var.c.W0());
                                    break;
                                default:
                                    eb6 eb6Var4 = wa6Var.c;
                                    eb6Var4.H2.run();
                                    eb6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(eb6Var.W0());
                textView.setGravity(17);
                view = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + eb6Var.s0, 0, bm.M(6.0f) + eb6Var.s0, 0);
                linearLayout.setOrientation(1);
                oo6 oo6Var = new oo6(context);
                id6 id6Var = new id6(context, null);
                SpannableStringBuilder V2 = bm.V2(ki6.M0(eb6Var.d1() ? 2131753176 : 2131753177, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = eb6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = gyb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i6);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                id6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                id6Var.setTextSize(1, 14.0f);
                id6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                cyb cybVar3 = eb6Var.H0;
                if (cybVar3 instanceof s83) {
                    izb.X(id6Var, gyb.s6, cybVar3);
                } else {
                    izb.X(id6Var, gyb.A6, cybVar3);
                }
                id6Var.setGravity(1);
                id6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ua6
                    public final /* synthetic */ wa6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        wa6 wa6Var = this.b;
                        switch (b32) {
                            case 0:
                                eb6 eb6Var2 = wa6Var.c;
                                mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                break;
                            case 1:
                                eb6 eb6Var3 = wa6Var.c;
                                bm.g(eb6Var3.W0());
                                eb6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(wa6Var.c.W0());
                                break;
                            default:
                                eb6 eb6Var4 = wa6Var.c;
                                eb6Var4.H2.run();
                                eb6Var4.dismiss();
                                break;
                        }
                    }
                });
                oo6Var.setOnClickListener(new tg5(id6Var, (byte) 20));
                if (eb6Var.e1()) {
                    final byte b4 = 1;
                    o61 o61Var = new o61(eb6Var.H0, context, true);
                    o61Var.i(ki6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ua6
                        public final /* synthetic */ wa6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            wa6 wa6Var = this.b;
                            switch (b32) {
                                case 0:
                                    eb6 eb6Var2 = wa6Var.c;
                                    mo0.y0(eb6Var2.n1, eb6Var2.H0, eb6Var2.R1, null);
                                    break;
                                case 1:
                                    eb6 eb6Var3 = wa6Var.c;
                                    bm.g(eb6Var3.W0());
                                    eb6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(wa6Var.c.W0());
                                    break;
                                default:
                                    eb6 eb6Var4 = wa6Var.c;
                                    eb6Var4.H2.run();
                                    eb6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(eb6Var.x2, l3f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, l3f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, l3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(eb6Var.w2, l3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(oo6Var, l3f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(id6Var, l3f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new za6(eb6Var, context, eb6Var.H0);
                break;
            default:
                cb6 cb6Var = new cb6(eb6Var, context);
                eb6Var.U1 = cb6Var;
                view = cb6Var;
                break;
        }
        return g37.h(view, view, -1, -2);
    }
}
