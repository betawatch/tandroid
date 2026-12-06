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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x86 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final pn0 c;
    public LinearLayout d;
    public final /* synthetic */ z86 e;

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
    public x86(z86 z86Var, Context context) {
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
        e eVar = z86Var.n1;
        this.e = z86Var;
        setOrientation(1);
        int i13 = z86.N2;
        setPadding(ul.M(6.0f) + z86Var.s0, 0, ul.M(6.0f) + z86Var.s0, 0);
        int i14 = z86Var.Y1;
        y86 a1 = z86.a1(i14, z86Var.a);
        z86Var.D2 = a1;
        int i15 = a1.a;
        qh7 s1 = qh7.s1(z86Var.a);
        yr yrVar = s1.n4;
        boolean N3 = s1.N3();
        boolean d1 = z86Var.d1();
        if (i14 == 31) {
            str = fg6.M0(d1 ? 2131753588 : 2131753587, null);
        } else if (i14 == 32) {
            str = z86Var.X0(true);
        } else if (i14 == 19) {
            qd2 qd2Var = z86Var.X1;
            if (qd2Var != null) {
                int i16 = qd2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat Z0 = z86Var.Z0();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fg6.G(i16, "GroupBoostedByUserWithTimes", ijc.k(z86Var.X1.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) fg6.a0(null, null, 2131749244, Z0 == null ? "" : Z0.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof mg5) {
                str = fg6.G(ro0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z86Var.X0(true));
                if (se2.N(z86Var.Z0()) && d1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) fg6.M0(2131753315, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z86Var.S1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = d1 ? 2131749168 : 2131752318;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = fg6.a0(null, null, i17, fg6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = d1 ? 2131749166 : 2131752316;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = fg6.a0(null, null, i19, fg6.G(i20, "MoreBoosts", Integer.valueOf(i20)), fg6.G(z86Var.S1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = fg6.a0(null, null, d1 ? 2131749165 : 2131752314, Integer.valueOf(z86Var.V0()));
        } else if (i14 == 24) {
            str = fg6.a0(null, null, d1 ? 2131749161 : 2131752311, Integer.valueOf(z86Var.V0()));
        } else if (i14 == 29) {
            str = fg6.a0(null, null, 2131749164, Integer.valueOf(yrVar.o2.f()));
        } else if (i14 == 30) {
            str = fg6.a0(null, null, 2131752308, Integer.valueOf(yrVar.e2.f()));
        } else if (i14 == 35) {
            str = fg6.a0(null, null, 2131752315, Integer.valueOf(yrVar.f2.f()));
        } else if (i14 == 25) {
            if (d1) {
                f5 = yrVar.n2.f();
                i5 = 2131749162;
            } else {
                f5 = yrVar.i2.f();
                i5 = 2131752312;
            }
            str = fg6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (d1) {
                f4 = yrVar.n2.f();
                i4 = 2131749157;
            } else {
                f4 = yrVar.i2.f();
                i4 = 2131752306;
            }
            str = fg6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = fg6.a0(null, null, d1 ? 2131749159 : 2131752309, Integer.valueOf(yrVar.g2.f()));
        } else if (i14 == 28) {
            if (d1) {
                f3 = yrVar.p2.f();
                i3 = 2131749160;
            } else {
                f3 = yrVar.h2.f();
                i3 = 2131752310;
            }
            str = fg6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (d1) {
                f2 = yrVar.m2.f();
                i2 = 2131749158;
            } else {
                f2 = yrVar.q2.f();
                i2 = 2131752307;
            }
            str = fg6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (d1) {
                f = yrVar.j2.f();
                i = 2131749163;
            } else {
                f = yrVar.r2.f();
                i = 2131752313;
            }
            str = fg6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = z86Var.I2;
            str = fg6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = z86Var.P1;
                TLRPC.Chat chat = z86Var.F2;
                if (z3) {
                    boolean V = se2.V(chat);
                    ArrayList arrayList4 = z86Var.s2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = z86Var.s2;
                        a0 = size3 == 1 ? fg6.a0(null, null, 2131748902, nx2.p((TLRPC.User) arrayList5.get(0))) : fg6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(z86Var.s2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = z86Var.s2;
                        a0 = size4 == 1 ? fg6.a0(null, null, 2131748867, nx2.p((TLRPC.User) arrayList6.get(0))) : fg6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(z86Var.s2.size()));
                    }
                } else {
                    boolean V2 = se2.V(chat);
                    ArrayList arrayList7 = z86Var.s2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = z86Var.s2;
                        a0 = size5 == 1 ? fg6.a0(null, null, 2131748905, nx2.p((TLRPC.User) arrayList8.get(0))) : fg6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(z86Var.s2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = z86Var.s2;
                        a0 = size6 == 1 ? fg6.a0(null, null, 2131748870, nx2.p((TLRPC.User) arrayList9.get(0))) : fg6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(z86Var.s2.size()));
                    }
                }
                str2 = a0;
                z = true;
                y86 y86Var = z86Var.D2;
                int i22 = y86Var.e;
                int i23 = y86Var.f;
                i6 = z86Var.n2;
                if (i14 != 3) {
                    i6 = qh7.s1(z86Var.a).I0.size() - 1;
                } else if (i14 == 7) {
                    i6 = uic.c();
                } else if (i14 == 0) {
                    ArrayList W0 = qh7.s1(z86Var.a).W0(0);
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
                    if (!uic.h(z86Var.a).p() || z86Var.E2) {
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
                    if ((i14 != 11 || i14 == 34) && !qh7.s1(z86Var.a).N3() && (!((arrayList = z86Var.u2) == null || arrayList.isEmpty()) || ((arrayList2 = z86Var.t2) != null && arrayList2.size() >= z86Var.s2.size()))) {
                        arrayList3 = z86Var.u2.isEmpty() ? z86Var.t2 : z86Var.u2;
                        md0 md0Var = new md0(context, false);
                        md0Var.a.q = ul.M(3.33f);
                        md0Var.setSize(ul.M(72.0f));
                        md0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        md0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            md0Var.b(i8, z86Var.a, qh7.s1(z86Var.a).X1(l));
                        }
                        md0Var.a(false);
                        addView(md0Var, n0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        er8.v(textView, i7, 20.0f);
                        int i28 = svb.j5;
                        er8.x(textView, i28, z86Var.H0, null, 2131748875);
                        addView(textView, n0f.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        qwb.X(textView2, i28, z86Var.H0);
                        addView(textView2, n0f.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = z86Var.t2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= z86Var.u2.size();
                        if (arrayList3.size() == 1) {
                            str3 = fg6.a0(null, null, z4 ? 2131748914 : z5 ? 2131748884 : 2131748879, ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = fg6.a0(null, null, z4 ? 2131748912 : z5 ? 2131748882 : 2131748874, ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(0))), ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = fg6.a0(null, null, z4 ? 2131748913 : z5 ? 2131748883 : 2131748876, ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(0))), ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(1))), ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = fg6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(0))), ijc.l(qh7.s1(z86Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int w0 = svb.w0(svb.h5, z86Var.H0);
                            md0Var.b = new wr8(svb.Ak, svb.Bk, -1, -1, null);
                            md0Var.c = new hsb(to9.k(size8, "+"), 12.0f, ul.p1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            md0Var.d = paint;
                            paint.setColor(w0);
                            str3 = G;
                        }
                        textView2.setText(ul.U2(str3));
                        ArrayList arrayList11 = z86Var.u2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = z86Var.t2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !z86Var.P1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = ul.M(8.0f);
                            z86Var.a2 = true;
                        } else {
                            final byte b2 = 0;
                            kr8 kr8Var = new kr8(z86Var.H0, context, false);
                            b7f.b(kr8Var, 0.02f, 1.2f);
                            kr8Var.b(fg6.M0(2131748877, null), new View.OnClickListener(this) { // from class: v86
                                public final /* synthetic */ x86 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    x86 x86Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = x86Var.e.B2;
                                            if (eVar2 != null) {
                                                eh0 eh0Var = new eh0();
                                                eh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), eh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            z86 z86Var2 = x86Var.e;
                                            z86Var2.n1.presentFragment(gw1.ga(z86Var2.R1));
                                            z86Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (z86Var.s0 / ul.p) + 4.0f;
                            addView(kr8Var, n0f.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            v8 v8Var = new v8(this, context);
                            v8Var.setGravity(17);
                            qwb.X(v8Var, svb.z6, z86Var.H0);
                            v8Var.setText(" " + fg6.M0(2131748878, null) + " ");
                            v8Var.setTextSize(14.0f);
                            addView(v8Var, n0f.t(yt7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            er8.v(textView3, 1, 20.0f);
                            er8.x(textView3, i28, z86Var.H0, null, 2131748918);
                            addView(textView3, n0f.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            qwb.X(textView4, i28, z86Var.H0);
                            if (z86Var.u2.size() <= 1) {
                                textView4.setText(fg6.M0(2131748919, null));
                            } else {
                                textView4.setText(fg6.L0(2131748920));
                            }
                            addView(textView4, n0f.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        z86Var.r1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        w86 w86Var = new w86(this, context, i15, i27, i23, f11, z86Var.H0);
                        z86Var.o2 = w86Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = z86Var.S1;
                            if (tL_premium_boostsStatus2 != null) {
                                di1 di1Var = z86Var.T1;
                                w86Var.h(tL_premium_boostsStatus2, di1Var != null && di1Var.l);
                            }
                        } else {
                            w86Var.setBagePosition(f6);
                            z86Var.o2.setType(i14);
                            z86Var.o2.x.setVisibility(8);
                            if (z) {
                                w86 w86Var2 = z86Var.o2;
                                w86Var2.J.setVisibility(8);
                                e86 e86Var = w86Var2.e;
                                if (e86Var != null) {
                                    e86Var.setPadding(ul.M(24.0f), ul.M(3.0f), ul.M(24.0f), ul.M(3.0f));
                                }
                                w86Var2.K = true;
                            } else if (uic.h(z86Var.a).p() || z86Var.E2) {
                                z86Var.o2.w.setVisibility(8);
                                w86 w86Var3 = z86Var.o2;
                                i9 = 6;
                                if (i14 == 6) {
                                    w86Var3.x.setText("2 GB");
                                } else {
                                    w86Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                z86Var.o2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    z86Var.o2.I = z2;
                                }
                                addView(z86Var.o2, n0f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        z86Var.o2.I = z2;
                        addView(z86Var.o2, n0f.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, n0f.e(-2, -2, 17));
                        int M = ul.M(79.0f);
                        int i29 = svb.Di;
                        ShapeDrawable K = svb.K(M, svb.v0(i29));
                        mwb M2 = qwb.M(i29);
                        frameLayout.setBackground(K);
                        qwb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, n0f.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(ul.o());
                    if (i14 == 31) {
                        this.a.setText(fg6.L0(2131753586));
                    } else if (i14 == 32) {
                        this.a.setText(z86Var.Y0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof mg5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(fg6.L0(2131753339));
                        } else {
                            textView6.setText(z86Var.Y0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(z86Var.Y0());
                    } else if (i14 == 35) {
                        this.a.setText(fg6.L0(2131743472));
                    } else if (i14 == 18) {
                        int i30 = z86Var.S1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(fg6.L0(2131753515));
                        } else {
                            textView7.setText(fg6.L0(2131753330));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(fg6.L0(2131746080));
                    } else if (i14 == 20) {
                        this.a.setText(fg6.L0(2131753521));
                    } else if (i14 == 24) {
                        this.a.setText(fg6.L0(2131753517));
                    } else if (i14 == 27) {
                        this.a.setText(fg6.L0(2131753518));
                    } else if (i14 == 28) {
                        this.a.setText(fg6.L0(2131753516));
                    } else if (i14 == 25) {
                        this.a.setText(fg6.L0(2131753520));
                    } else if (i14 == 26) {
                        this.a.setText(fg6.L0(2131753511));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(fg6.L0(2131753512));
                            } else if (i14 == 11) {
                                boolean z7 = z86Var.P1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(fg6.L0(2131752367));
                                } else {
                                    textView8.setText(fg6.L0(2131752365));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(fg6.L0(2131752595));
                            } else if (i14 == i9) {
                                this.a.setText(fg6.L0(2131750785));
                            } else if (i14 != 14 || z86Var.O1 <= 1) {
                                this.a.setText(fg6.L0(2131748722));
                            } else {
                                this.a.setText(fg6.L0(2131751676));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = svb.G6;
                            qwb.X(textView9, i31, z86Var.H0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || z86Var.e1()) {
                                pn0 pn0Var = new pn0(context);
                                this.c = pn0Var;
                                pn0Var.a(z86Var.T1.i, false);
                                if (i14 == 32) {
                                    pn0Var.setVisibility(8);
                                }
                                if (z86Var.V1) {
                                    addView(this.a, n0f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = ul.M(f7);
                                    int i32 = svb.a7;
                                    qwb.B(frameLayout2, svb.b0(M3, svb.w0(i32, z86Var.H0)), qwb.M(i32), z86Var.H0);
                                    gf0 gf0Var = new gf0(getContext());
                                    gf0Var.setRoundRadius(ul.M(f7));
                                    TLRPC.Chat M0 = qh7.s1(z86Var.a).M0(Long.valueOf(-z86Var.R1));
                                    uc0 uc0Var = new uc0();
                                    uc0Var.p(M0);
                                    gf0Var.g(M0, uc0Var);
                                    frameLayout2.addView(gf0Var, n0f.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    qwb.X(textView10, i31, z86Var.H0);
                                    frameLayout2.addView(textView10, n0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, n0f.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(pn0Var, n0f.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, n0f.t(-2, 38, 17, 0, -4, 0, 12));
                                    b7f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: v86
                                        public final /* synthetic */ x86 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            x86 x86Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = x86Var.e.B2;
                                                    if (eVar2 != null) {
                                                        eh0 eh0Var = new eh0();
                                                        eh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), eh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    z86 z86Var2 = x86Var.e;
                                                    z86Var2.n1.presentFragment(gw1.ga(z86Var2.R1));
                                                    z86Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(ul.U2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        nvb nvbVar = z86Var.H0;
                                        boolean z8 = nvbVar instanceof b83;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            qwb.X(textView13, svb.y6, nvbVar);
                                        } else {
                                            qwb.X(textView13, i31, nvbVar);
                                        }
                                    } else {
                                        qwb.X(this.b, i31, z86Var.H0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, n0f.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, n0f.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = ul.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = ul.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ul.M(12.0f);
                                    }
                                    z86Var.r1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, n0f.p(-2, -2, 1.0f, 0));
                                this.d.addView(pn0Var, n0f.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, n0f.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, n0f.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(ul.U2(str2));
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
                            z86Var.r1();
                            return;
                        }
                        this.a.setText(fg6.L0(2131753519));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = svb.G6;
                    qwb.X(textView92, i312, z86Var.H0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    pn0 pn0Var2 = new pn0(context);
                    this.c = pn0Var2;
                    pn0Var2.a(z86Var.T1.i, false);
                    if (i14 == 32) {
                    }
                    if (z86Var.V1) {
                    }
                }
                i7 = 1;
                if (uic.h(z86Var.a).p()) {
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
                if (z86Var.u2.isEmpty()) {
                }
                md0 md0Var2 = new md0(context, false);
                md0Var2.a.q = ul.M(3.33f);
                md0Var2.setSize(ul.M(72.0f));
                md0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                md0Var2.setCount(min);
                while (i8 < min) {
                }
                md0Var2.a(false);
                addView(md0Var2, n0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                er8.v(textView14, i7, 20.0f);
                int i282 = svb.j5;
                er8.x(textView14, i282, z86Var.H0, null, 2131748875);
                addView(textView14, n0f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                qwb.X(textView22, i282, z86Var.H0);
                addView(textView22, n0f.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = z86Var.t2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(ul.U2(str3));
                ArrayList arrayList112 = z86Var.u2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = z86Var.t2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = ul.M(8.0f);
                z86Var.a2 = true;
                z86Var.r1();
            }
            if (i14 == 34) {
                int size9 = z86Var.s2.size();
                ArrayList arrayList13 = z86Var.s2;
                str = size9 == 1 ? fg6.a0(null, null, 2131748910, nx2.p((TLRPC.User) arrayList13.get(0))) : fg6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(z86Var.s2.size()));
            } else {
                str = N3 ? z86Var.D2.d : (uic.h(z86Var.a).p() || z86Var.E2) ? z86Var.D2.c : z86Var.D2.b;
            }
        }
        z = N3;
        str2 = str;
        y86 y86Var2 = z86Var.D2;
        int i222 = y86Var2.e;
        int i232 = y86Var2.f;
        i6 = z86Var.n2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (uic.h(z86Var.a).p()) {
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
        if (z86Var.u2.isEmpty()) {
        }
        md0 md0Var22 = new md0(context, false);
        md0Var22.a.q = ul.M(3.33f);
        md0Var22.setSize(ul.M(72.0f));
        md0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        md0Var22.setCount(min);
        while (i8 < min) {
        }
        md0Var22.a(false);
        addView(md0Var22, n0f.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        er8.v(textView142, i7, 20.0f);
        int i2822 = svb.j5;
        er8.x(textView142, i2822, z86Var.H0, null, 2131748875);
        addView(textView142, n0f.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        qwb.X(textView222, i2822, z86Var.H0);
        addView(textView222, n0f.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = z86Var.t2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(ul.U2(str3));
        ArrayList arrayList1122 = z86Var.u2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = z86Var.t2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = ul.M(8.0f);
        z86Var.a2 = true;
        z86Var.r1();
    }
}
