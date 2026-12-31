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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x76 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final go0 c;
    public LinearLayout d;
    public final /* synthetic */ z76 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d61  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d77  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d52  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0568 A[LOOP:0: B:230:0x0566->B:231:0x0568, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x76(z76 z76Var, Context context) {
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
        float f7;
        int i9;
        int i10;
        final byte b;
        boolean z2;
        int i11;
        float f8;
        float f9;
        float f10;
        e eVar = z76Var.q1;
        this.e = z76Var;
        setOrientation(1);
        int i12 = z76.Q2;
        setPadding(pm.M(6.0f) + z76Var.v0, 0, pm.M(6.0f) + z76Var.v0, 0);
        int i13 = z76Var.b2;
        y76 b1 = z76.b1(i13, z76Var.a);
        z76Var.G2 = b1;
        int i14 = b1.a;
        gg7 w1 = gg7.w1(z76Var.a);
        us usVar = w1.r4;
        boolean R3 = w1.R3();
        boolean e1 = z76Var.e1();
        if (i13 == 31) {
            str = rf6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i13 == 32) {
            str = z76Var.Y0(true);
        } else if (i13 == 19) {
            hc2 hc2Var = z76Var.a2;
            if (hc2Var != null) {
                int i15 = hc2Var.getMessageObject().k.from_boosts_applied;
                iqb a1 = z76Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) rf6.G(i15, "GroupBoostedByUserWithTimes", iif.k(z76Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) rf6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof zf5) {
                str = rf6.G(fp0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z76Var.Y0(true));
                if (gd2.N(z76Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) rf6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i13 == 18) {
            osd osdVar = z76Var.V1;
            if (osdVar.level == 0) {
                int i16 = e1 ? 2131749063 : 2131752284;
                int i17 = osdVar.next_level_boosts;
                str = rf6.a0(null, null, i16, rf6.G(i17, "MoreBoosts", Integer.valueOf(i17)));
            } else {
                int i18 = e1 ? 2131749061 : 2131752282;
                int i19 = osdVar.next_level_boosts - osdVar.boosts;
                str = rf6.a0(null, null, i18, rf6.G(i19, "MoreBoosts", Integer.valueOf(i19)), rf6.G(z76Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i13 == 20) {
            str = rf6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(z76Var.W0()));
        } else if (i13 == 24) {
            str = rf6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(z76Var.W0()));
        } else if (i13 == 29) {
            str = rf6.a0(null, null, 2131749059, Integer.valueOf(usVar.v2.f()));
        } else if (i13 == 30) {
            str = rf6.a0(null, null, 2131752274, Integer.valueOf(usVar.l2.f()));
        } else if (i13 == 35) {
            str = rf6.a0(null, null, 2131752281, Integer.valueOf(usVar.m2.f()));
        } else if (i13 == 25) {
            if (e1) {
                f5 = usVar.u2.f();
                i5 = 2131749057;
            } else {
                f5 = usVar.p2.f();
                i5 = 2131752278;
            }
            str = rf6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i13 == 26) {
            if (e1) {
                f4 = usVar.u2.f();
                i4 = 2131749052;
            } else {
                f4 = usVar.p2.f();
                i4 = 2131752272;
            }
            str = rf6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i13 == 27) {
            str = rf6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(usVar.n2.f()));
        } else if (i13 == 28) {
            if (e1) {
                f3 = usVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = usVar.o2.f();
                i3 = 2131752276;
            }
            str = rf6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i13 == 22) {
            if (e1) {
                f2 = usVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = usVar.x2.f();
                i2 = 2131752273;
            }
            str = rf6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i13 == 23) {
            if (e1) {
                f = usVar.q2.f();
                i = 2131749058;
            } else {
                f = usVar.y2.f();
                i = 2131752279;
            }
            str = rf6.a0(null, null, i, Integer.valueOf(f));
        } else if (i13 == 21) {
            int i20 = z76Var.L2;
            str = rf6.G(i20, "ReactionReachLvlForReaction", Integer.valueOf(i20));
        } else {
            if (i13 == 11) {
                boolean z3 = z76Var.S1;
                iqb iqbVar = z76Var.I2;
                if (z3) {
                    boolean V = gd2.V(iqbVar);
                    ArrayList arrayList4 = z76Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = z76Var.v2;
                        a0 = size3 == 1 ? rf6.a0(null, null, 2131748797, uv2.n((s8d) arrayList5.get(0))) : rf6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(z76Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = z76Var.v2;
                        a0 = size4 == 1 ? rf6.a0(null, null, 2131748762, uv2.n((s8d) arrayList6.get(0))) : rf6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(z76Var.v2.size()));
                    }
                } else {
                    boolean V2 = gd2.V(iqbVar);
                    ArrayList arrayList7 = z76Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = z76Var.v2;
                        a0 = size5 == 1 ? rf6.a0(null, null, 2131748800, uv2.n((s8d) arrayList8.get(0))) : rf6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(z76Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = z76Var.v2;
                        a0 = size6 == 1 ? rf6.a0(null, null, 2131748765, uv2.n((s8d) arrayList9.get(0))) : rf6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(z76Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                y76 y76Var = z76Var.G2;
                int i21 = y76Var.b;
                int i22 = y76Var.c;
                i6 = z76Var.q2;
                if (i13 != 3) {
                    i6 = gg7.w1(z76Var.a).L0.size() - 1;
                } else if (i13 == 7) {
                    i6 = zhf.c();
                } else if (i13 == 0) {
                    ArrayList Y0 = gg7.w1(z76Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i23 = 0;
                    for (int i24 = 0; i24 < size7; i24++) {
                        qub qubVar = (qub) Y0.get(i24);
                        if (!(qubVar instanceof gvb) && qubVar.pinned) {
                            i23++;
                        }
                    }
                    i6 = i23;
                    if (!zhf.h(z76Var.a).p() || z76Var.H2) {
                        i6 = i22;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i21 : i6;
                        if (i13 != 7) {
                            f8 = i6;
                            f9 = i22;
                        } else if (i6 > i21) {
                            f8 = i6 - i21;
                            f9 = i22 - i21;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i21 / i22;
                    int i25 = (i13 != 18 || i13 == 20 || i13 == 24 || i13 == 25 || i13 == 26 || i13 == 29 || i13 == 22 || i13 == 23 || i13 == 19 || i13 == 30 || i13 == 35 || i13 == 21 || i13 == 27 || i13 == 28 || i13 == 32) ? i7 : 0;
                    int i26 = i25 != 0 ? 0 : i6;
                    if ((i13 != 11 || i13 == 34) && !gg7.w1(z76Var.a).R3() && (!((arrayList = z76Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = z76Var.w2) != null && arrayList2.size() >= z76Var.v2.size()))) {
                        arrayList3 = z76Var.x2.isEmpty() ? z76Var.w2 : z76Var.x2;
                        de0 de0Var = new de0(context, false);
                        de0Var.a.q = pm.M(3.33f);
                        de0Var.setSize(pm.M(72.0f));
                        de0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        de0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            de0Var.b(i8, z76Var.a, gg7.w1(z76Var.a).b2(l));
                        }
                        de0Var.a(false);
                        addView(de0Var, g2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        qp8.w(textView, i7, 20.0f);
                        int i27 = ave.d5;
                        qp8.y(textView, i27, z76Var.K0, null, 2131748770);
                        addView(textView, g2i.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        bwe.X(textView2, i27, z76Var.K0);
                        addView(textView2, g2i.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i13 == 34;
                        ArrayList arrayList10 = z76Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= z76Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = rf6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = rf6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(0))), iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = rf6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(0))), iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(1))), iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = rf6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(0))), iif.l(gg7.w1(z76Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = ave.u0(ave.b5, z76Var.K0);
                            de0Var.b = new jq8(ave.uk, ave.vk, -1, -1, null);
                            de0Var.c = new ore(loa.k(size8, "+"), 12.0f, pm.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            de0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(pm.X2(str3));
                        ArrayList arrayList11 = z76Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = z76Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !z76Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = pm.M(8.0f);
                            z76Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            xp8 xp8Var = new xp8(z76Var.K0, context, false);
                            u8i.b(xp8Var, 0.02f, 1.2f);
                            xp8Var.b(rf6.L0(2131748772), new View.OnClickListener(this) { // from class: v76
                                public final /* synthetic */ x76 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    x76 x76Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = x76Var.e.E2;
                                            if (eVar2 != null) {
                                                uh0 uh0Var = new uh0();
                                                uh0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), uh0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            z76 z76Var2 = x76Var.e;
                                            z76Var2.q1.presentFragment(wu1.ra(z76Var2.U1));
                                            z76Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (z76Var.v0 / pm.p) + 4.0f;
                            addView(xp8Var, g2i.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            bwe.X(w8Var, ave.t6, z76Var.K0);
                            w8Var.setText(" " + rf6.L0(2131748773) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, g2i.t(ws7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            qp8.w(textView3, 1, 20.0f);
                            bwe.X(textView3, i27, z76Var.K0);
                            textView3.setText(rf6.L0(2131748813));
                            addView(textView3, g2i.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            bwe.X(textView4, i27, z76Var.K0);
                            if (z76Var.x2.size() <= 1) {
                                textView4.setText(rf6.L0(2131748814));
                            } else {
                                textView4.setText(rf6.L0(2131748815));
                            }
                            addView(textView4, g2i.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        z76Var.s1();
                    }
                    if (i13 == 31 || i13 == 34) {
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        w76 w76Var = new w76(this, context, i14, i26, i22, f11, z76Var.K0);
                        z76Var.r2 = w76Var;
                        if (i25 != 0) {
                            osd osdVar2 = z76Var.V1;
                            if (osdVar2 != null) {
                                vh1 vh1Var = z76Var.W1;
                                w76Var.h(osdVar2, vh1Var != null && vh1Var.l);
                            }
                        } else {
                            w76Var.setBagePosition(f6);
                            z76Var.r2.setType(i13);
                            z76Var.r2.x.setVisibility(8);
                            if (z) {
                                w76 w76Var2 = z76Var.r2;
                                w76Var2.M.setVisibility(8);
                                h76 h76Var = w76Var2.e;
                                if (h76Var != null) {
                                    h76Var.setPadding(pm.M(24.0f), pm.M(3.0f), pm.M(24.0f), pm.M(3.0f));
                                }
                                w76Var2.N = true;
                            } else if (zhf.h(z76Var.a).p() || z76Var.H2) {
                                z76Var.r2.w.setVisibility(8);
                                w76 w76Var3 = z76Var.r2;
                                if (i13 == 6) {
                                    w76Var3.x.setText("2 GB");
                                } else {
                                    w76Var3.x.setText(Integer.toString(i21));
                                }
                                z2 = false;
                                z76Var.r2.x.setVisibility(0);
                                i11 = 2;
                                if (i13 != i11 || i13 == 5) {
                                    z76Var.r2.L = z2;
                                }
                                addView(z76Var.r2, g2i.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i11 = 2;
                        z2 = false;
                        if (i13 != i11) {
                        }
                        z76Var.r2.L = z2;
                        addView(z76Var.r2, g2i.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i13 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i9 = 17;
                        frameLayout.addView(imageView, g2i.e(-2, -2, 17));
                        int M = pm.M(79.0f);
                        int i28 = ave.xi;
                        ShapeDrawable I = ave.I(M, ave.t0(i28));
                        xve M2 = bwe.M(i28);
                        frameLayout.setBackground(I);
                        bwe.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, g2i.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i9 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(pm.o());
                    if (i13 == 31) {
                        this.a.setText(rf6.L0(2131753555));
                    } else if (i13 == 32) {
                        this.a.setText(z76Var.Z0());
                    } else if (i13 == 19) {
                        boolean z6 = eVar instanceof zf5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(rf6.L0(2131753308));
                        } else {
                            textView6.setText(z76Var.Z0());
                        }
                    } else if (i13 == 30) {
                        this.a.setText(z76Var.Z0());
                    } else if (i13 == 35) {
                        this.a.setText(rf6.L0(2131743288));
                    } else if (i13 == 18) {
                        int i29 = z76Var.V1.level;
                        TextView textView7 = this.a;
                        if (i29 == 0) {
                            textView7.setText(rf6.L0(2131753484));
                        } else {
                            textView7.setText(rf6.L0(2131753299));
                        }
                    } else if (i13 == 21) {
                        this.a.setText(rf6.L0(2131745936));
                    } else if (i13 == 20) {
                        this.a.setText(rf6.L0(2131753490));
                    } else if (i13 == 24) {
                        this.a.setText(rf6.L0(2131753486));
                    } else if (i13 == 27) {
                        this.a.setText(rf6.L0(2131753487));
                    } else if (i13 == 28) {
                        this.a.setText(rf6.L0(2131753485));
                    } else if (i13 == 25) {
                        this.a.setText(rf6.L0(2131753489));
                    } else if (i13 == 26) {
                        this.a.setText(rf6.L0(2131753480));
                    } else {
                        if (i13 != 29) {
                            i10 = 22;
                            if (i13 == 22 || i13 == 23) {
                                this.a.setText(rf6.L0(2131753481));
                            } else if (i13 == 11) {
                                boolean z7 = z76Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(rf6.L0(2131752333));
                                } else {
                                    textView8.setText(rf6.L0(2131752331));
                                }
                            } else if (i13 == 34) {
                                this.a.setText(rf6.L0(2131752564));
                            } else if (i13 == 6) {
                                this.a.setText(rf6.L0(2131750750));
                            } else if (i13 != 14 || z76Var.R1 <= 1) {
                                this.a.setText(rf6.L0(2131748614));
                            } else {
                                this.a.setText(rf6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i30 = ave.A6;
                            bwe.X(textView9, i30, z76Var.K0);
                            this.a.setGravity(i9);
                            if (i13 != 19 || i13 == 32 || z76Var.f1()) {
                                go0 go0Var = new go0(context);
                                this.c = go0Var;
                                go0Var.a(z76Var.W1.i, false);
                                if (i13 == 32) {
                                    go0Var.setVisibility(8);
                                }
                                if (z76Var.Y1) {
                                    addView(this.a, g2i.t(-2, -2, 1, 0, z ? 8 : i10, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = pm.M(f7);
                                    int i31 = ave.U6;
                                    bwe.B(frameLayout2, ave.Z(M3, ave.u0(i31, z76Var.K0)), bwe.M(i31), z76Var.K0);
                                    wf0 wf0Var = new wf0(getContext());
                                    wf0Var.setRoundRadius(pm.M(f7));
                                    iqb O0 = gg7.w1(z76Var.a).O0(Long.valueOf(-z76Var.U1));
                                    nd0 nd0Var = new nd0();
                                    nd0Var.o(O0);
                                    wf0Var.g(O0, nd0Var);
                                    frameLayout2.addView(wf0Var, g2i.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    bwe.X(textView10, i30, z76Var.K0);
                                    frameLayout2.addView(textView10, g2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, g2i.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(go0Var, g2i.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, g2i.t(-2, 38, 17, 0, -4, 0, 12));
                                    u8i.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: v76
                                        public final /* synthetic */ x76 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            x76 x76Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = x76Var.e.E2;
                                                    if (eVar2 != null) {
                                                        uh0 uh0Var = new uh0();
                                                        uh0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), uh0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    z76 z76Var2 = x76Var.e;
                                                    z76Var2.q1.presentFragment(wu1.ra(z76Var2.U1));
                                                    z76Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(pm.X2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i13 != 18) {
                                        wue wueVar = z76Var.K0;
                                        boolean z8 = wueVar instanceof j63;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            bwe.X(textView13, ave.s6, wueVar);
                                        } else {
                                            bwe.X(textView13, i30, wueVar);
                                        }
                                    } else {
                                        bwe.X(this.b, i30, z76Var.K0);
                                    }
                                    View view = this.b;
                                    if (i13 != 19) {
                                        addView(view, g2i.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, g2i.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i13 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = pm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = pm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(12.0f);
                                    }
                                    z76Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, g2i.p(-2, -2, 1.0f, 0));
                                this.d.addView(go0Var, g2i.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, g2i.t(-2, -2, 1, 12, z ? 8 : i10, 12, 9));
                            } else {
                                addView(this.a, g2i.t(-2, -2, 1, 0, z ? 8 : i10, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(pm.X2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i13 != 18) {
                            }
                            View view2 = this.b;
                            if (i13 != 19) {
                            }
                            if (i13 == 31) {
                            }
                            z76Var.s1();
                            return;
                        }
                        this.a.setText(rf6.L0(2131753488));
                    }
                    i10 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i302 = ave.A6;
                    bwe.X(textView92, i302, z76Var.K0);
                    this.a.setGravity(i9);
                    if (i13 != 19) {
                    }
                    go0 go0Var2 = new go0(context);
                    this.c = go0Var2;
                    go0Var2.a(z76Var.W1.i, false);
                    if (i13 == 32) {
                    }
                    if (z76Var.Y1) {
                    }
                }
                i7 = 1;
                if (zhf.h(z76Var.a).p()) {
                }
                i6 = i22;
                f6 = 1.0f;
                float f112 = i21 / i22;
                if (i13 != 18) {
                }
                if (i25 != 0) {
                }
                if (i13 != 11) {
                }
                if (z76Var.x2.isEmpty()) {
                }
                de0 de0Var2 = new de0(context, false);
                de0Var2.a.q = pm.M(3.33f);
                de0Var2.setSize(pm.M(72.0f));
                de0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                de0Var2.setCount(min);
                while (i8 < min) {
                }
                de0Var2.a(false);
                addView(de0Var2, g2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                qp8.w(textView14, i7, 20.0f);
                int i272 = ave.d5;
                qp8.y(textView14, i272, z76Var.K0, null, 2131748770);
                addView(textView14, g2i.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                bwe.X(textView22, i272, z76Var.K0);
                addView(textView22, g2i.t(-1, -2, 1, 32, 0, 32, 19));
                if (i13 == 34) {
                }
                ArrayList arrayList102 = z76Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(pm.X2(str3));
                ArrayList arrayList112 = z76Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = z76Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = pm.M(8.0f);
                z76Var.d2 = true;
                z76Var.s1();
            }
            if (i13 == 34) {
                int size9 = z76Var.v2.size();
                ArrayList arrayList13 = z76Var.v2;
                str = size9 == 1 ? rf6.a0(null, null, 2131748805, uv2.n((s8d) arrayList13.get(0))) : rf6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(z76Var.v2.size()));
            } else if (R3) {
                str = (String) z76Var.G2.f;
            } else {
                str = (String) ((zhf.h(z76Var.a).p() || z76Var.H2) ? z76Var.G2.e : z76Var.G2.d);
            }
        }
        z = R3;
        str2 = str;
        y76 y76Var2 = z76Var.G2;
        int i212 = y76Var2.b;
        int i222 = y76Var2.c;
        i6 = z76Var.q2;
        if (i13 != 3) {
        }
        i7 = 1;
        if (zhf.h(z76Var.a).p()) {
        }
        i6 = i222;
        f6 = 1.0f;
        float f1122 = i212 / i222;
        if (i13 != 18) {
        }
        if (i25 != 0) {
        }
        if (i13 != 11) {
        }
        if (z76Var.x2.isEmpty()) {
        }
        de0 de0Var22 = new de0(context, false);
        de0Var22.a.q = pm.M(3.33f);
        de0Var22.setSize(pm.M(72.0f));
        de0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        de0Var22.setCount(min);
        while (i8 < min) {
        }
        de0Var22.a(false);
        addView(de0Var22, g2i.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        qp8.w(textView142, i7, 20.0f);
        int i2722 = ave.d5;
        qp8.y(textView142, i2722, z76Var.K0, null, 2131748770);
        addView(textView142, g2i.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        bwe.X(textView222, i2722, z76Var.K0);
        addView(textView222, g2i.t(-1, -2, 1, 32, 0, 32, 19));
        if (i13 == 34) {
        }
        ArrayList arrayList1022 = z76Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(pm.X2(str3));
        ArrayList arrayList1122 = z76Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = z76Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = pm.M(8.0f);
        z76Var.d2 = true;
        z76Var.s1();
    }
}
