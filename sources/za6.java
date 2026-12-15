// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class za6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final vn0 c;
    public LinearLayout d;
    public final /* synthetic */ bb6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0565 A[LOOP:0: B:229:0x0563->B:230:0x0565, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public za6(bb6 bb6Var, Context context) {
        super(context);
        String str;
        String a0;
        String str2;
        boolean z;
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int f4;
        int i4;
        int f5;
        int i5;
        int i6;
        int i7;
        float f6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int min;
        int i8;
        String str3;
        int size;
        int size2;
        int i9;
        float f7;
        int i10;
        int i11;
        final byte b;
        boolean z2;
        int i12;
        float f8;
        float f9;
        float f10;
        e eVar = bb6Var.n1;
        this.e = bb6Var;
        setOrientation(1);
        int i13 = bb6.N2;
        setPadding(bm.M(6.0f) + bb6Var.s0, 0, bm.M(6.0f) + bb6Var.s0, 0);
        int i14 = bb6Var.Y1;
        ab6 a1 = bb6.a1(i14, bb6Var.a);
        bb6Var.D2 = a1;
        int i15 = a1.a;
        lj7 s1 = lj7.s1(bb6Var.a);
        gs gsVar = s1.n4;
        boolean N3 = s1.N3();
        boolean d1 = bb6Var.d1();
        if (i14 == 31) {
            str = hi6.M0(d1 ? 2131753589 : 2131753588, null);
        } else if (i14 == 32) {
            str = bb6Var.X0(true);
        } else if (i14 == 19) {
            yd2 yd2Var = bb6Var.X1;
            if (yd2Var != null) {
                int i16 = yd2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = bb6Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) hi6.G(i16, "GroupBoostedByUserWithTimes", rlc.k(bb6Var.X1.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) hi6.a0(null, null, 2131749218, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof ni5) {
                str = hi6.G(xo0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(bb6Var.X0(true));
                if (bf2.N(bb6Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) hi6.M0(2131753316, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = bb6Var.S1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749142 : 2131752319;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = hi6.a0(null, null, i17, hi6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749140 : 2131752317;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = hi6.a0(null, null, i19, hi6.G(i20, "MoreBoosts", Integer.valueOf(i20)), hi6.G(bb6Var.S1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = hi6.a0(null, null, d1 ? 2131749139 : 2131752315, Integer.valueOf(bb6Var.V0()));
        } else if (i14 == 24) {
            str = hi6.a0(null, null, d1 ? 2131749135 : 2131752312, Integer.valueOf(bb6Var.V0()));
        } else if (i14 == 29) {
            str = hi6.a0(null, null, 2131749138, Integer.valueOf(gsVar.m2.f()));
        } else if (i14 == 30) {
            str = hi6.a0(null, null, 2131752309, Integer.valueOf(gsVar.c2.f()));
        } else if (i14 == 35) {
            str = hi6.a0(null, null, 2131752316, Integer.valueOf(gsVar.d2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = gsVar.l2.f();
                i5 = 2131749136;
            } else {
                f5 = gsVar.g2.f();
                i5 = 2131752313;
            }
            str = hi6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = gsVar.l2.f();
                i4 = 2131749131;
            } else {
                f4 = gsVar.g2.f();
                i4 = 2131752307;
            }
            str = hi6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = hi6.a0(null, null, d1 ? 2131749133 : 2131752310, Integer.valueOf(gsVar.e2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = gsVar.n2.f();
                i3 = 2131749134;
            } else {
                f3 = gsVar.f2.f();
                i3 = 2131752311;
            }
            str = hi6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = gsVar.k2.f();
                i2 = 2131749132;
            } else {
                f2 = gsVar.o2.f();
                i2 = 2131752308;
            }
            str = hi6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = gsVar.h2.f();
                i = 2131749137;
            } else {
                f = gsVar.p2.f();
                i = 2131752314;
            }
            str = hi6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = bb6Var.I2;
            str = hi6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = bb6Var.P1;
                TLRPC.Chat chat = bb6Var.F2;
                if (z3) {
                    boolean V = bf2.V(chat);
                    ArrayList arrayList4 = bb6Var.s2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = bb6Var.s2;
                        a0 = size3 == 1 ? hi6.a0(null, null, 2131748876, by2.p((TLRPC.User) arrayList5.get(0))) : hi6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(bb6Var.s2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = bb6Var.s2;
                        a0 = size4 == 1 ? hi6.a0(null, null, 2131748841, by2.p((TLRPC.User) arrayList6.get(0))) : hi6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(bb6Var.s2.size()));
                    }
                } else {
                    boolean V2 = bf2.V(chat);
                    ArrayList arrayList7 = bb6Var.s2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = bb6Var.s2;
                        a0 = size5 == 1 ? hi6.a0(null, null, 2131748879, by2.p((TLRPC.User) arrayList8.get(0))) : hi6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(bb6Var.s2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = bb6Var.s2;
                        a0 = size6 == 1 ? hi6.a0(null, null, 2131748844, by2.p((TLRPC.User) arrayList9.get(0))) : hi6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(bb6Var.s2.size()));
                    }
                }
                str2 = a0;
                z = true;
                ab6 ab6Var = bb6Var.D2;
                int i22 = ab6Var.e;
                int i23 = ab6Var.f;
                i6 = bb6Var.n2;
                if (i14 != 3) {
                    i6 = lj7.s1(bb6Var.a).I0.size() - 1;
                } else if (i14 == 7) {
                    i6 = dlc.c();
                } else if (i14 == 0) {
                    ArrayList W0 = lj7.s1(bb6Var.a).W0(0);
                    i7 = 1;
                    int size7 = W0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!dlc.h(bb6Var.a).p() || bb6Var.E2) {
                        i6 = i23;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i22 : i6;
                        if (i14 != 7) {
                            f8 = i6;
                            f9 = i23;
                        } else if (i6 > i22) {
                            f8 = i6 - i22;
                            f9 = i23 - i22;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i22 / i23;
                    int i26 = (i14 != 18 || i14 == 20 || i14 == 24 || i14 == 25 || i14 == 26 || i14 == 29 || i14 == 22 || i14 == 23 || i14 == 19 || i14 == 30 || i14 == 35 || i14 == 21 || i14 == 27 || i14 == 28 || i14 == 32) ? i7 : 0;
                    int i27 = i26 != 0 ? 0 : i6;
                    if ((i14 != 11 || i14 == 34) && !lj7.s1(bb6Var.a).N3() && (!((arrayList = bb6Var.u2) == null || arrayList.isEmpty()) || ((arrayList2 = bb6Var.t2) != null && arrayList2.size() >= bb6Var.s2.size()))) {
                        arrayList3 = bb6Var.u2.isEmpty() ? bb6Var.t2 : bb6Var.u2;
                        sd0 sd0Var = new sd0(context, false);
                        sd0Var.a.q = bm.M(3.33f);
                        sd0Var.setSize(bm.M(72.0f));
                        sd0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        sd0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            sd0Var.b(i8, bb6Var.a, lj7.s1(bb6Var.a).X1(l));
                        }
                        sd0Var.a(false);
                        addView(sd0Var, h3f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        ct8.w(textView, i7, 20.0f);
                        int i28 = cyb.d5;
                        ct8.y(textView, i28, bb6Var.H0, null, 2131748849);
                        addView(textView, h3f.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        ezb.X(textView2, i28, bb6Var.H0);
                        addView(textView2, h3f.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = bb6Var.t2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= bb6Var.u2.size();
                        if (arrayList3.size() == 1) {
                            str3 = hi6.a0(null, null, z4 ? 2131748888 : z5 ? 2131748858 : 2131748853, rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = hi6.a0(null, null, z4 ? 2131748886 : z5 ? 2131748856 : 2131748848, rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(0))), rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = hi6.a0(null, null, z4 ? 2131748887 : z5 ? 2131748857 : 2131748850, rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(0))), rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(1))), rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = hi6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(0))), rlc.l(lj7.s1(bb6Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = cyb.u0(cyb.b5, bb6Var.H0);
                            sd0Var.b = new ut8(cyb.uk, cyb.vk, -1, -1, null);
                            sd0Var.c = new tub(ps9.j(size8, "+"), 12.0f, bm.q1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            sd0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(bm.V2(str3));
                        ArrayList arrayList11 = bb6Var.u2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = bb6Var.t2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !bb6Var.P1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = bm.M(8.0f);
                            bb6Var.a2 = true;
                        } else {
                            final byte b2 = 0;
                            it8 it8Var = new it8(bb6Var.H0, context, false);
                            r9f.b(it8Var, 0.02f, 1.2f);
                            it8Var.b(hi6.M0(2131748851, null), new View.OnClickListener(this) { // from class: xa6
                                public final /* synthetic */ za6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    za6 za6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = za6Var.e.B2;
                                            if (eVar2 != null) {
                                                kh0 kh0Var = new kh0();
                                                kh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            bb6 bb6Var2 = za6Var.e;
                                            bb6Var2.n1.presentFragment(gw1.da(bb6Var2.R1));
                                            bb6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (bb6Var.s0 / bm.p) + 4.0f;
                            addView(it8Var, h3f.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            ezb.X(w8Var, cyb.t6, bb6Var.H0);
                            w8Var.setText(" " + hi6.M0(2131748852, null) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, h3f.t(rv7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            ct8.w(textView3, 1, 20.0f);
                            ct8.y(textView3, i28, bb6Var.H0, null, 2131748892);
                            addView(textView3, h3f.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            ezb.X(textView4, i28, bb6Var.H0);
                            if (bb6Var.u2.size() <= 1) {
                                textView4.setText(hi6.M0(2131748893, null));
                            } else {
                                textView4.setText(hi6.L0(2131748894));
                            }
                            addView(textView4, h3f.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        bb6Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        ya6 ya6Var = new ya6(this, context, i15, i27, i23, f11, bb6Var.H0);
                        bb6Var.o2 = ya6Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = bb6Var.S1;
                            if (tL_premium_boostsStatus2 != null) {
                                ii1 ii1Var = bb6Var.T1;
                                ya6Var.h(tL_premium_boostsStatus2, ii1Var != null && ii1Var.l);
                            }
                        } else {
                            ya6Var.setBagePosition(f6);
                            bb6Var.o2.setType(i14);
                            bb6Var.o2.x.setVisibility(8);
                            if (z) {
                                ya6 ya6Var2 = bb6Var.o2;
                                ya6Var2.J.setVisibility(8);
                                ha6 ha6Var = ya6Var2.e;
                                if (ha6Var != null) {
                                    ha6Var.setPadding(bm.M(24.0f), bm.M(3.0f), bm.M(24.0f), bm.M(3.0f));
                                }
                                ya6Var2.K = true;
                            } else if (dlc.h(bb6Var.a).p() || bb6Var.E2) {
                                bb6Var.o2.w.setVisibility(8);
                                ya6 ya6Var3 = bb6Var.o2;
                                i9 = 6;
                                if (i14 == 6) {
                                    ya6Var3.x.setText("2 GB");
                                } else {
                                    ya6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                bb6Var.o2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    bb6Var.o2.I = z2;
                                }
                                addView(bb6Var.o2, h3f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        bb6Var.o2.I = z2;
                        addView(bb6Var.o2, h3f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, h3f.e(-2, -2, 17));
                        int M = bm.M(79.0f);
                        int i29 = cyb.xi;
                        ShapeDrawable H = cyb.H(M, cyb.t0(i29));
                        azb M2 = ezb.M(i29);
                        frameLayout.setBackground(H);
                        ezb.j(frameLayout, H, M2, null, null);
                        addView(frameLayout, h3f.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(bm.o());
                    if (i14 == 31) {
                        this.a.setText(hi6.L0(2131753587));
                    } else if (i14 == 32) {
                        this.a.setText(bb6Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof ni5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(hi6.L0(2131753340));
                        } else {
                            textView6.setText(bb6Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(bb6Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(hi6.L0(2131743433));
                    } else if (i14 == 18) {
                        int i30 = bb6Var.S1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(hi6.L0(2131753516));
                        } else {
                            textView7.setText(hi6.L0(2131753331));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(hi6.L0(2131746047));
                    } else if (i14 == 20) {
                        this.a.setText(hi6.L0(2131753522));
                    } else if (i14 == 24) {
                        this.a.setText(hi6.L0(2131753518));
                    } else if (i14 == 27) {
                        this.a.setText(hi6.L0(2131753519));
                    } else if (i14 == 28) {
                        this.a.setText(hi6.L0(2131753517));
                    } else if (i14 == 25) {
                        this.a.setText(hi6.L0(2131753521));
                    } else if (i14 == 26) {
                        this.a.setText(hi6.L0(2131753512));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(hi6.L0(2131753513));
                            } else if (i14 == 11) {
                                boolean z7 = bb6Var.P1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(hi6.L0(2131752368));
                                } else {
                                    textView8.setText(hi6.L0(2131752366));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(hi6.L0(2131752596));
                            } else if (i14 == i9) {
                                this.a.setText(hi6.L0(2131750786));
                            } else if (i14 != 14 || bb6Var.O1 <= 1) {
                                this.a.setText(hi6.L0(2131748696));
                            } else {
                                this.a.setText(hi6.L0(2131751677));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = cyb.A6;
                            ezb.X(textView9, i31, bb6Var.H0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || bb6Var.e1()) {
                                vn0 vn0Var = new vn0(context);
                                this.c = vn0Var;
                                vn0Var.a(bb6Var.T1.i, false);
                                if (i14 == 32) {
                                    vn0Var.setVisibility(8);
                                }
                                if (bb6Var.V1) {
                                    addView(this.a, h3f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = bm.M(f7);
                                    int i32 = cyb.U6;
                                    ezb.B(frameLayout2, cyb.Y(M3, cyb.u0(i32, bb6Var.H0)), ezb.M(i32), bb6Var.H0);
                                    mf0 mf0Var = new mf0(getContext());
                                    mf0Var.setRoundRadius(bm.M(f7));
                                    TLRPC.Chat M0 = lj7.s1(bb6Var.a).M0(Long.valueOf(-bb6Var.R1));
                                    ad0 ad0Var = new ad0();
                                    ad0Var.p(M0);
                                    mf0Var.g(M0, ad0Var);
                                    frameLayout2.addView(mf0Var, h3f.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    ezb.X(textView10, i31, bb6Var.H0);
                                    frameLayout2.addView(textView10, h3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, h3f.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(vn0Var, h3f.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, h3f.t(-2, 38, 17, 0, -4, 0, 12));
                                    r9f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: xa6
                                        public final /* synthetic */ za6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            za6 za6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = za6Var.e.B2;
                                                    if (eVar2 != null) {
                                                        kh0 kh0Var = new kh0();
                                                        kh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    bb6 bb6Var2 = za6Var.e;
                                                    bb6Var2.n1.presentFragment(gw1.da(bb6Var2.R1));
                                                    bb6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(bm.V2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        yxb yxbVar = bb6Var.H0;
                                        boolean z8 = yxbVar instanceof s83;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            ezb.X(textView13, cyb.s6, yxbVar);
                                        } else {
                                            ezb.X(textView13, i31, yxbVar);
                                        }
                                    } else {
                                        ezb.X(this.b, i31, bb6Var.H0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, h3f.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, h3f.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = bm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = bm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(12.0f);
                                    }
                                    bb6Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, h3f.p(-2, -2, 1.0f, 0));
                                this.d.addView(vn0Var, h3f.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, h3f.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, h3f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(bm.V2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i14 != 18) {
                            }
                            View view2 = this.b;
                            if (i14 != 19) {
                            }
                            if (i14 == 31) {
                            }
                            bb6Var.r1();
                            return;
                        }
                        this.a.setText(hi6.L0(2131753520));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = cyb.A6;
                    ezb.X(textView92, i312, bb6Var.H0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    vn0 vn0Var2 = new vn0(context);
                    this.c = vn0Var2;
                    vn0Var2.a(bb6Var.T1.i, false);
                    if (i14 == 32) {
                    }
                    if (bb6Var.V1) {
                    }
                }
                i7 = 1;
                if (dlc.h(bb6Var.a).p()) {
                }
                i6 = i23;
                f6 = 1.0f;
                float f112 = i22 / i23;
                if (i14 != 18) {
                }
                if (i26 != 0) {
                }
                if (i14 != 11) {
                }
                if (bb6Var.u2.isEmpty()) {
                }
                sd0 sd0Var2 = new sd0(context, false);
                sd0Var2.a.q = bm.M(3.33f);
                sd0Var2.setSize(bm.M(72.0f));
                sd0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                sd0Var2.setCount(min);
                while (i8 < min) {
                }
                sd0Var2.a(false);
                addView(sd0Var2, h3f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                ct8.w(textView14, i7, 20.0f);
                int i282 = cyb.d5;
                ct8.y(textView14, i282, bb6Var.H0, null, 2131748849);
                addView(textView14, h3f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                ezb.X(textView22, i282, bb6Var.H0);
                addView(textView22, h3f.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = bb6Var.t2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(bm.V2(str3));
                ArrayList arrayList112 = bb6Var.u2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = bb6Var.t2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = bm.M(8.0f);
                bb6Var.a2 = true;
                bb6Var.r1();
            }
            if (i14 == 34) {
                int size9 = bb6Var.s2.size();
                ArrayList arrayList13 = bb6Var.s2;
                str = size9 == 1 ? hi6.a0(null, null, 2131748884, by2.p((TLRPC.User) arrayList13.get(0))) : hi6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(bb6Var.s2.size()));
            } else {
                str = N3 ? bb6Var.D2.d : (dlc.h(bb6Var.a).p() || bb6Var.E2) ? bb6Var.D2.c : bb6Var.D2.b;
            }
        }
        z = N3;
        str2 = str;
        ab6 ab6Var2 = bb6Var.D2;
        int i222 = ab6Var2.e;
        int i232 = ab6Var2.f;
        i6 = bb6Var.n2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (dlc.h(bb6Var.a).p()) {
        }
        i6 = i232;
        f6 = 1.0f;
        float f1122 = i222 / i232;
        if (i14 != 18) {
        }
        if (i26 != 0) {
        }
        if (i14 != 11) {
        }
        if (bb6Var.u2.isEmpty()) {
        }
        sd0 sd0Var22 = new sd0(context, false);
        sd0Var22.a.q = bm.M(3.33f);
        sd0Var22.setSize(bm.M(72.0f));
        sd0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        sd0Var22.setCount(min);
        while (i8 < min) {
        }
        sd0Var22.a(false);
        addView(sd0Var22, h3f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        ct8.w(textView142, i7, 20.0f);
        int i2822 = cyb.d5;
        ct8.y(textView142, i2822, bb6Var.H0, null, 2131748849);
        addView(textView142, h3f.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        ezb.X(textView222, i2822, bb6Var.H0);
        addView(textView222, h3f.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = bb6Var.t2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(bm.V2(str3));
        ArrayList arrayList1122 = bb6Var.u2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = bb6Var.t2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = bm.M(8.0f);
        bb6Var.a2 = true;
        bb6Var.r1();
    }
}
