// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xw5 extends ky0 {
    public static final /* synthetic */ int d2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final sw5 J1;
    public final e K1;
    public final jw5 L1;
    public final TextView M1;
    public AnimatorSet N1;
    public final View O1;
    public int P1;
    public boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final long W1;
    public final boolean X1;
    public final long Y1;
    public mg1 Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public final TLRPC.TL_chatInviteExported h1;
    public final HashMap i1;
    public final TLRPC.ChatFull j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public xw5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        boolean z3 = true;
        this.a2 = true;
        this.b2 = false;
        this.h1 = tL_chatInviteExported;
        this.i1 = hashMap;
        this.K1 = eVar;
        this.j1 = chatFull;
        this.W1 = j;
        this.R1 = z;
        this.X1 = z2;
        int i = xtb.a7;
        o0(xtb.v0(i, this.H0));
        I(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        iw5 iw5Var = new iw5(this, context);
        this.b = iw5Var;
        iw5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        byte b = 4;
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        jw5 jw5Var = new jw5(this, context);
        this.L1 = jw5Var;
        jw5Var.y1();
        jw5Var.setTag(14);
        getContext();
        v86 v86Var = new v86(1, false);
        jw5Var.setLayoutManager(v86Var);
        sw5 sw5Var = new sw5(this);
        this.J1 = sw5Var;
        jw5Var.setAdapter(sw5Var);
        jw5Var.setVerticalScrollBarEnabled(false);
        jw5Var.setClipToPadding(false);
        jw5Var.setNestedScrollingEnabled(true);
        jw5Var.setOnScrollListener(new kw5(this, v86Var));
        jw5Var.setOnItemClickListener(new ac9() { // from class: ew5
            /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
            @Override // ac9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i2, View view2) {
                HashMap hashMap2;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter2;
                TLRPC.User user;
                TLRPC.ChannelParticipant channelParticipant;
                xw5 xw5Var = xw5.this;
                int i3 = xw5Var.n1;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                if (i2 == i3 && tL_chatInviteExported2.admin_id == ygc.h(xw5Var.a).n) {
                    return;
                }
                int i4 = xw5Var.s1;
                boolean z4 = i2 >= i4 && i2 < xw5Var.t1;
                int i5 = xw5Var.v1;
                boolean z5 = i2 >= i5 && i2 < xw5Var.w1;
                int i6 = xw5Var.E1;
                boolean z6 = i2 >= i6 && i2 < xw5Var.F1;
                if ((i2 != xw5Var.n1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = tL_chatInviteExported2.admin_id;
                if (z4) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) xw5Var.T1.get(i2 - i4);
                    j2 = tL_chatInviteImporter2.user_id;
                } else if (z5) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) xw5Var.U1.get(i2 - i5);
                    j2 = tL_chatInviteImporter2.user_id;
                } else {
                    if (!z6) {
                        tL_chatInviteImporter = null;
                        user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                        if (user == null) {
                            zg7.s1(ygc.t0).h4(user, false, false);
                            if (!z4 || tL_chatInviteExported2.subscription_pricing == null) {
                                ol.e3(new ph4((Object) xw5Var, (Object) user, (Object) eVar, (byte) 29), 100L);
                                xw5Var.dismiss();
                                return;
                            }
                            TLRPC.ChatFull chatFull2 = chatFull;
                            if (chatFull2 != null && chatFull2.participants != null) {
                                for (int i7 = 0; i7 < chatFull2.participants.participants.size(); i7++) {
                                    if (chatFull2.participants.participants.get(i7).user_id == j2 && (chatFull2.participants.participants.get(i7) instanceof TLRPC.TL_chatChannelParticipant)) {
                                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatFull2.participants.participants.get(i7)).channelParticipant;
                                        break;
                                    }
                                }
                            }
                            channelParticipant = null;
                            Context context2 = context;
                            long j3 = j;
                            if (channelParticipant != null) {
                                xw5.B0(context2, xw5Var.a, -j3, tL_chatInviteExported2.subscription_pricing, tL_chatInviteImporter, channelParticipant, xw5Var.H0);
                                return;
                            }
                            pd pdVar = new pd(3, null, context2);
                            pdVar.q(120L);
                            zg7.s1(xw5Var.a).K0(zg7.s1(xw5Var.a).M0(Long.valueOf(j3)), user, new gw5(xw5Var, pdVar, context2, j3, tL_chatInviteExported2, tL_chatInviteImporter, (byte) 0));
                            return;
                        }
                        return;
                    }
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) xw5Var.V1.get(i2 - i6);
                    j2 = tL_chatInviteImporter2.user_id;
                }
                tL_chatInviteImporter = tL_chatInviteImporter2;
                user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                if (user == null) {
                }
            }
        });
        TextView textView = new TextView(context);
        this.M1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(ol.o());
        if (z) {
            textView.setText(pf6.M0(2131748895, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (tL_chatInviteExported.expired) {
                textView.setText(pf6.M0(2131750832, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(pf6.M0(2131745728, null));
            } else {
                textView.setText(pf6.M0(2131748895, null));
            }
            this.S1 = true;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            sx3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(jw5Var, tye.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, tye.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(zg7.s1(ygc.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_users_getUsers, new g55(this, b));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [af0, android.view.View] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, epb] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.widget.TextView, na6] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, stb stbVar) {
        boolean z;
        int i2;
        String str;
        ky0 h = dn9.h(1, stbVar, context, false);
        ky0[] ky0VarArr = new ky0[1];
        ?? j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, tye.t(-1, -2, 7, 0, 0, 0, 10));
        ?? af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(50.0f));
        oc0 oc0Var = new oc0((stb) null);
        if (j >= 0) {
            z = 0;
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            z = 0;
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        frameLayout.addView(af0Var, tye.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = xtb.h5;
        int v0 = xtb.v0(i3, stbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        vub.x(imageView, drawable, i3, stbVar, mode);
        frameLayout.addView(imageView, tye.e(28, 28, 17));
        imageView.setTranslationX(ol.M(34.0f));
        imageView.setTranslationY(ol.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, tye.e(28, 28, 17));
        imageView2.setTranslationX(ol.M(34.0f));
        imageView2.setTranslationY(ol.M(35.0f));
        TextView textView = new TextView(context);
        jg4.w(textView, xtb.j5, stbVar, 1, 20.0f);
        dn9.q(textView, 17, null, 2131744614);
        TextView m = op8.m(j2, textView, tye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = xtb.B6;
        vub.X(m, i4, stbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(f5b.b1(z, pf6.a0(null, null, 2131744626, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z2 = z;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(f5b.b1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = op8.m(j2, m, tye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        vub.X(m2, i2, stbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(pf6.a0(null, null, 2131744701, aj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * zg7.s1(i).l4.B3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", aj0.h().e((int) (zg7.s1(i).l4.B3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, tye.t(-1, -2, 17, 20, 0, 20, 4));
        ?? epbVar = new epb(context, stbVar);
        ?? na6Var = new na6(context, stbVar);
        na6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        na6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = xtb.Xc;
        vub.X(na6Var, i7, stbVar);
        vub.G(na6Var, i7, stbVar);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setSingleLine(true);
        na6Var.setDisablePaddingsOffsetY(true);
        dd0 dd0Var = new dd0(24.0f, i, na6Var);
        TLRPC.User X12 = zg7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z3 = X12 == null;
        String r = mhc.r(X12);
        dd0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new lw5(ky0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        na6Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            epbVar.m(na6Var, pf6.M0(2131744702, null));
        }
        epbVar.g(pf6.M0(2131744697, str), pf6.a0(null, null, 2131742327, pf6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), pf6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            epbVar.g(pf6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744698 : 2131744700, null), pf6.a0(null, null, 2131742327, pf6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), pf6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(epbVar, tye.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        na6 na6Var2 = new na6(context, stbVar);
        vub.X(na6Var2, xtb.z6, stbVar);
        vub.G(na6Var2, i7, stbVar);
        na6Var2.setTextSize(1, 14.0f);
        na6Var2.setText(ol.O2(pf6.M0(2131744569, null), -1, 0, new yg1(context, (byte) 4), null));
        na6Var2.setGravity(17);
        j2.addView(na6Var2, tye.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.i(pf6.M0(2131747545, null), false, true);
        j2.addView(a61Var, tye.o(-1, 48));
        a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 2));
        h.N = j2;
        ky0VarArr[0] = h;
        h.R0 = false;
        h.F();
        ky0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof gj5) {
            ((gj5) view).getTextView().setTextColor(xtb.w0(null, xtb.L6, false));
            return;
        }
        if (view instanceof g96) {
            ((g96) view).f();
        } else if (view instanceof grb) {
            vub.X(((grb) view).getTextView(), xtb.B6, null);
        } else if (view instanceof vgc) {
            ((vgc) view).i(0);
        }
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.O1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        TextView textView = this.M1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.N1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.N1 = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        if (!this.S1) {
            this.N1.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, z ? 1.0f : 0.0f));
        }
        this.N1.setDuration(150L);
        this.N1.addListener(new ai4((byte) 8, this, z));
        this.N1.start();
    }

    public final void D0() {
        jw5 jw5Var = this.L1;
        int childCount = jw5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = jw5Var.getPaddingTop();
            this.P1 = paddingTop;
            jw5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = jw5Var.getChildAt(0);
        wb9 wb9Var = (wb9) jw5Var.H(childAt);
        int top = childAt.getTop();
        if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.P1 != i) {
            this.P1 = i;
            jw5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.P1);
            }
            view.setTranslationY(this.P1);
            this.b.invalidate();
        }
    }

    public final void E0() {
        int i;
        boolean z = false;
        this.I1 = 0;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.z1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        boolean z2 = true;
        if (this.R1) {
            i = 0;
        } else {
            this.x1 = 0;
            this.I1 = 2;
            this.y1 = 1;
            i = 2;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.k1 = i;
            i += 2;
            this.I1 = i;
            this.l1 = i2;
        }
        this.m1 = i;
        this.I1 = i + 2;
        this.n1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        boolean z3 = i3 > 0 || tL_chatInviteExported.usage_limit > 0 || tL_chatInviteExported.requested > 0 || tL_chatInviteExported.subscription_expired > 0;
        ArrayList arrayList = this.T1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = this.U1;
        boolean z4 = i3 > size || tL_chatInviteExported.subscription_expired > arrayList3.size() || (tL_chatInviteExported.request_needed && tL_chatInviteExported.requested > arrayList2.size());
        if (!arrayList.isEmpty()) {
            int i4 = this.I1;
            int i5 = i4 + 1;
            this.I1 = i5;
            this.r1 = i4;
            this.s1 = i5;
            int size2 = arrayList.size() + i5;
            this.I1 = size2;
            this.t1 = size2;
            z = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.I1;
            int i7 = i6 + 1;
            this.I1 = i7;
            this.u1 = i6;
            this.v1 = i7;
            int size3 = arrayList3.size() + i7;
            this.I1 = size3;
            this.w1 = size3;
            z = true;
        }
        if (arrayList2.isEmpty()) {
            z2 = z;
        } else {
            int i8 = this.I1;
            int i9 = i8 + 1;
            this.I1 = i9;
            this.D1 = i8;
            this.E1 = i9;
            int size4 = arrayList2.size() + i9;
            this.I1 = size4;
            this.F1 = size4;
        }
        if ((z3 || z4) && !z2) {
            int i10 = this.I1;
            this.o1 = i10;
            this.z1 = i10 + 1;
            this.I1 = i10 + 3;
            this.A1 = i10 + 2;
        }
        this.J1.f();
    }

    @Override // ky0
    public final void l0() {
        int i;
        super.l0();
        try {
            int v0 = xtb.v0(xtb.a7, this.H0);
            if (this.q0 != null) {
                o0(v0);
            }
            if (this.E0 < 0 && (i = this.F0) == this.c2 && v0 != i) {
                this.F0 = v0;
                this.c2 = v0;
                t0(v0);
            }
            y0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        this.b2 = false;
    }

    public final void updateColors() {
        TextView textView = this.M1;
        if (textView != null) {
            textView.setTextColor(xtb.w0(null, xtb.j5, false));
            textView.setLinkTextColor(xtb.w0(null, xtb.k5, false));
            textView.setHighlightColor(xtb.w0(null, xtb.l5, false));
            if (!this.S1) {
                textView.setBackgroundColor(xtb.w0(null, xtb.d6, false));
            }
        }
        int w0 = xtb.w0(null, xtb.A5, false);
        jw5 jw5Var = this.L1;
        jw5Var.setGlowColor(w0);
        this.O1.setBackgroundColor(xtb.w0(null, xtb.V5, false));
        o0(xtb.w0(null, xtb.a7, false));
        int hiddenChildCount = jw5Var.getHiddenChildCount();
        for (int i = 0; i < jw5Var.getChildCount(); i++) {
            C0(jw5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(jw5Var.X(i2));
        }
        int cachedChildCount = jw5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(jw5Var.Q(i3));
        }
        int attachedScrapChildCount = jw5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(jw5Var.P(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(xtb.w0(null, xtb.j5, false));
                textView.setLinkTextColor(xtb.w0(null, xtb.k5, false));
                textView.setHighlightColor(xtb.w0(null, xtb.l5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(xtb.w0(null, xtb.d6, false));
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        jw5 jw5Var = this.L1;
        if (jw5Var != null) {
            jw5Var.setGlowColor(xtb.w0(null, xtb.A5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(xtb.w0(null, xtb.V5, false));
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        final boolean z;
        final boolean z2;
        if (this.G1) {
            return;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        int i = tL_chatInviteExported.usage;
        ArrayList arrayList = this.T1;
        boolean z3 = i > arrayList.size();
        int i2 = tL_chatInviteExported.subscription_expired;
        ArrayList arrayList2 = this.U1;
        final boolean z4 = i2 > arrayList2.size();
        boolean z5 = tL_chatInviteExported.request_needed;
        ArrayList arrayList3 = this.V1;
        final boolean z6 = z5 && tL_chatInviteExported.requested > arrayList3.size();
        if (z3) {
            z2 = false;
            z = false;
        } else if (z4) {
            z2 = false;
            z = true;
        } else {
            if (!z6) {
                return;
            }
            z = false;
            z2 = true;
        }
        final ArrayList arrayList4 = z2 ? arrayList3 : z ? arrayList2 : arrayList;
        TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
        tL_messages_getChatInviteImporters.flags |= 2;
        tL_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
        tL_messages_getChatInviteImporters.peer = zg7.s1(ygc.t0).j1(-this.W1);
        tL_messages_getChatInviteImporters.requested = z2;
        tL_messages_getChatInviteImporters.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList4.get(arrayList4.size() - 1);
            tL_messages_getChatInviteImporters.offset_user = zg7.s1(this.a).q1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
            tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        this.G1 = true;
        ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() { // from class: fw5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final xw5 xw5Var = xw5.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                ol.d3(new Runnable() { // from class: hw5
                    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
                    
                        if (r4.size() < r1.count) goto L25;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
                    
                        r5 = false;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        xw5 xw5Var2 = xw5.this;
                        if (tL_error == null) {
                            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                            ArrayList<TLRPC.TL_chatInviteImporter> arrayList6 = tL_messages_chatInviteImporters.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < tL_messages_chatInviteImporters.users.size(); i3++) {
                                TLRPC.User user = tL_messages_chatInviteImporters.users.get(i3);
                                xw5Var2.i1.put(Long.valueOf(user.id), user);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    xw5Var2.H1 = z11;
                                    xw5Var2.E0();
                                } else {
                                    xw5Var2.H1 = z11;
                                    xw5Var2.E0();
                                }
                            }
                        }
                        xw5Var2.G1 = false;
                    }
                });
            }
        });
    }
}
