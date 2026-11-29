// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class zla extends FrameLayout implements tqb, kp7, tg3, o99 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final hh3 u2 = new hh3((byte) 3);
    public static final int v2 = hm.L(7.0f);
    public static final int w2 = hm.L(7.0f) + hm.L(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final xl4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ge0 G0;
    public final oka G1;
    public final a H;
    public final ArrayList H0;
    public ei5 H1;
    public final eoa I;
    public final ArrayList I0;
    public final wqb I1;
    public final moa J;
    public final ArrayList J0;
    public final h15 J1;
    public final gka K;
    public final ArrayList K0;
    public final nba K1;
    public final tla L;
    public final wja L0;
    public boolean L1;
    public final nla M;
    public final tja M0;
    public final qo M1;
    public final mla N;
    public final dm1 N0;
    public p59 N1;
    public final mla O;
    public AnimatorSet O0;
    public int O1;
    public final mla P;
    public final aia P0;
    public boolean P1;
    public final ila Q;
    public final ArrayList Q0;
    public int Q1;
    public final pka R;
    public float R0;
    public AnimatorSet R1;
    public final nka S;
    public final el3 S0;
    public final SparseArray S1;
    public final lka T;
    public final FrameLayout T0;
    public long T1;
    public final kla U;
    public final sja U0;
    public boolean U1;
    public final lla V;
    public final int V0;
    public int V1;
    public final hka W;
    public final Paint W0;
    public final dka W1;
    public boolean X0;
    public s8b X1;
    public boolean Y0;
    public float Y1;
    public l79 Z0;
    public boolean Z1;
    public boolean a;
    public final wia a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final xia b0;
    public int b1;
    public int b2;
    public boolean c;
    public final aja c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final mka d0;
    public int d1;
    public int d2;
    public int e;
    public final hw5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final jka f0;
    public long f1;
    public int f2;
    public final wla g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final via h0;
    public TLRPC.UserFull h1;
    public o05 h2;
    public final wla i0;
    public AnimatorSet i1;
    public float i2;
    public final wka j0;
    public boolean j1;
    public final RectF j2;
    public final wka k0;
    public boolean k1;
    public Runnable k2;
    public final wka l0;
    public boolean l1;
    public int l2;
    public final ska m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final uka[] n0;
    public boolean n1;
    public final HashMap n2;
    public final r7 o0;
    public boolean o1;
    public int o2;
    public final r7 p0;
    public final int[] p1;
    public int p2;
    public final r7 q0;
    public float q1;
    public boolean q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public int s2;
    public final TextView t0;
    public int t1;
    public final ImageView u0;
    public final gja u1;
    public final t49 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final ola[] w1;
    public int x;
    public final r7 x0;
    public final rla x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v61 */
    public zla(Context context, long j, rla rlaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, oka okaVar, int i4, wqb wqbVar, lm0 lm0Var) {
        super(context);
        float f;
        float f2;
        lm0 lm0Var2;
        int i5;
        boolean z;
        lm0 lm0Var3;
        ?? r14;
        zla zlaVar;
        boolean z2;
        uka ukaVar;
        cja cjaVar;
        e99 e99Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        zla zlaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        wqb wqbVar2 = wqbVar;
        zlaVar2.y = new Rect();
        zlaVar2.n0 = new uka[2];
        zlaVar2.H0 = new ArrayList(10);
        zlaVar2.I0 = new ArrayList(10);
        zlaVar2.J0 = new ArrayList(10);
        zlaVar2.K0 = new ArrayList(10);
        zlaVar2.P0 = new aia(zlaVar2, (byte) 14);
        zlaVar2.Q0 = new ArrayList();
        zlaVar2.W0 = new Paint();
        zlaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        zlaVar2.n1 = false;
        zlaVar2.o1 = false;
        zlaVar2.p1 = new int[]{3, 3};
        zlaVar2.u1 = new gja(zlaVar2);
        zlaVar2.v1 = -5.0f;
        zlaVar2.w1 = new ola[9];
        zlaVar2.M1 = new qo((int[]) null);
        zlaVar2.S1 = new SparseArray();
        zlaVar2.V1 = -1;
        zlaVar2.W1 = new dka(zlaVar2);
        zlaVar2.Y1 = 0.0f;
        zlaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        zlaVar2.j2 = new RectF();
        zlaVar2.l2 = -1;
        zlaVar2.m2 = new HashMap();
        zlaVar2.n2 = new HashMap();
        zlaVar2.q2 = true;
        h15 h15Var = new h15();
        zlaVar2.J1 = h15Var;
        h15Var.a(zlaVar2.c0(brb.d6));
        lm0 lm0Var4 = lm0Var == null ? new lm0(h15Var, h15Var, h15Var) : lm0Var;
        zlaVar2.F = i4;
        zlaVar2.I1 = wqbVar2;
        xl4 xl4Var = new xl4(context, null);
        zlaVar2.E = xl4Var;
        xl4Var.setIsSingleCell(true);
        TLRPC.User Y1 = eVar.getMessagesController().Y1(Long.valueOf(j));
        zlaVar2.x1 = rlaVar;
        zlaVar2.G1 = okaVar;
        int[] iArr = rlaVar.c;
        long j2 = rlaVar.s;
        zlaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        zlaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            zlaVar2.b1 = i2;
        } else if (Y1 != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit) {
            zlaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            zlaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || zlaVar2.s0()))) {
            zlaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    zlaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                zlaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                zlaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                zlaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                zlaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || zlaVar2.s0())) {
                zlaVar2.b1 = zlaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = zlaVar2.a1;
                        if (i13 >= iArr3.length) {
                            break;
                        }
                        int i14 = iArr3[i13];
                        if (i14 == i12 || i14 > 0) {
                            break;
                        }
                        i13++;
                        i12 = -1;
                    }
                    zlaVar2.b1 = i13;
                } else {
                    zlaVar2.b1 = i2;
                }
            } else {
                zlaVar2.b1 = 14;
            }
        } else {
            zlaVar2.b1 = 14;
        }
        zlaVar2.T0(i2);
        zlaVar2.g1 = chatFull2;
        zlaVar2.h1 = userFull;
        if (chatFull2 != null) {
            zlaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        zlaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            ola[] olaVarArr = zlaVar2.w1;
            if (i15 >= olaVarArr.length) {
                break;
            }
            olaVarArr[i15] = new ola();
            zlaVar2.w1[i15].j[0] = fh3.B(zlaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            zlaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            zlaVar2.J(i15);
            if (zlaVar2.f1 != 0 && zlaVar2.g1 != null && zlaVar2.w1[i15].b[1].size() == 0) {
                ola olaVar = zlaVar2.w1[i15];
                olaVar.j[1] = zlaVar2.g1.migrated_from_max_id;
                olaVar.i[1] = false;
            }
            i15++;
        }
        zlaVar2.y1 = eVar;
        zlaVar2.H = eVar.getActionBar();
        zlaVar2.I = eVar.getSimpleActionBar();
        zlaVar2.p1[0] = zlaVar2.Z0() <= 0 ? rha.p1 : zlaVar2.Z0();
        zlaVar2.p1[1] = zlaVar2.Z0() <= 0 ? rha.q1 : zlaVar2.Z0();
        op7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar = new nba(notificationCenter, zlaVar2);
        nbaVar.b(op7.V);
        nbaVar.b(op7.v);
        nbaVar.b(1);
        nbaVar.b(op7.J);
        nbaVar.b(op7.f2);
        nbaVar.b(op7.g2);
        nbaVar.b(op7.h2);
        nbaVar.b(op7.A5);
        nbaVar.b(op7.y5);
        nbaVar.b(op7.g3);
        nbaVar.b(op7.h3);
        nbaVar.b(op7.r);
        nbaVar.b(op7.H3);
        nbaVar.b(op7.Y3);
        nbaVar.b(op7.f1);
        zlaVar2.K1 = nbaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                rja rjaVar = new rja(zlaVar2, context);
                rjaVar.U.c();
                zlaVar2.J0.add(rjaVar);
            }
        }
        zlaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        zlaVar2.Y0 = false;
        zlaVar2.Z0 = null;
        tja tjaVar = zlaVar2.M0;
        if (tjaVar != null) {
            tjaVar.g(false);
        }
        zlaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        zlaVar2.B0 = drawable;
        asb.x(zlaVar2, drawable, brb.b7, wqbVar2, PorterDuff.Mode.MULTIPLY);
        wja wjaVar = zlaVar2.L0;
        int currentTabId = wjaVar != null ? wjaVar.getCurrentTabId() : i2;
        wja wjaVar2 = new wja(zlaVar2, context, zlaVar2.I1);
        int i17 = zlaVar2.b1;
        if (i17 != -1) {
            wjaVar2.setInitialTabId(i17);
            zlaVar2.b1 = -1;
        }
        wjaVar2.c0 = (short) 320;
        int i18 = brb.wi;
        int i19 = brb.vi;
        wjaVar2.M = i18;
        wjaVar2.N = i19;
        wjaVar2.updateColors();
        wjaVar2.setUseMinimalWidth(true);
        wjaVar2.setDelegate(new yja(zlaVar2));
        zlaVar2.L0 = wjaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            zlaVar2.c1[i20].clear();
        }
        zlaVar2.d1 = 0;
        zlaVar2.Q0.clear();
        kla klaVar = zlaVar2.U;
        if (klaVar != null) {
            klaVar.x.clear();
        }
        if (zlaVar2 instanceof kg5) {
            f = 10.0f;
        } else {
            eoa eoaVar = zlaVar2.I;
            if (eoaVar != null) {
                loa v = eoaVar.v();
                a = v.a(0, R.drawable.outline_header_search);
                if (zlaVar2.k0() || zlaVar2.q0()) {
                    f = 10.0f;
                } else {
                    moa a2 = v.a(0, R.drawable.ic_ab_other);
                    zlaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(nd6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 u = zlaVar2.H.u();
                u.addOnLayoutChangeListener(new xja(zlaVar2));
                if (zlaVar2.m1 == zlaVar2.y1.getUserConfig().e() && (zlaVar2.y1 instanceof co6) && zlaVar2.q()) {
                    zlaVar2.p0 = u.a(11, R.drawable.outline_header_search);
                }
                a = u.a(0, 0);
            }
            r7 K = a.M().K(new eka(zlaVar2));
            zlaVar2.q0 = K;
            tja tjaVar2 = zlaVar2.M0;
            K.setSearchFieldHint(nd6.M0((tjaVar2 != null && tjaVar2.a() && zlaVar2.getSelectedTab() == 11) ? 2131745564 : 2131745532, null));
            K.setContentDescription(nd6.M0(2131745532, "Search"));
            if (zlaVar2.I != null) {
                ((moa) K).Y(false, false);
            } else {
                K.setTranslationY(hm.L(f));
                zlaVar2.setSearchItemVisibility(zlaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        zlaVar2.u0 = imageView;
        imageView.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(hm.L(f));
        imageView.setVisibility(4);
        if (zlaVar2.I != null || zlaVar2.k0() || zlaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            zlaVar2.H.addView(imageView, dve.e(48, 56, 85));
            t49 t49Var = new t49(context);
            zlaVar2.v0 = t49Var;
            t49Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            t49Var.e(R.raw.options_to_search, 24, 24);
            t49Var.getAnimatedDrawable().G *= 2.0f;
            t49Var.getAnimatedDrawable().h = true;
            asb.s(t49Var, brb.y8, wqbVar2, PorterDuff.Mode.SRC_IN);
            t49Var.setVisibility(8);
            zlaVar2.H.addView(t49Var, dve.e(48, 56, 85));
        }
        imageView.setOnClickListener(new zha(zlaVar2, (byte) 4));
        moa moaVar = zlaVar2.J;
        if (moaVar != null) {
            moaVar.setOnClickListener(new zha(zlaVar2, (byte) 0));
        }
        r7 r7Var = zlaVar2.q0;
        if (r7Var != null && zlaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = brb.G6;
            asb.X(searchField, i21, wqbVar2);
            asb.D(searchField, brb.Jj, wqbVar2);
            asb.v(searchField, i21, wqbVar2);
        }
        zlaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        zlaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        zlaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        ge0 ge0Var = new ge0(true);
        zlaVar2.G0 = ge0Var;
        imageView2.setImageDrawable(ge0Var);
        int i22 = brb.y8;
        ge0Var.a(zlaVar2.c0(i22));
        int i23 = brb.z8;
        asb.R(imageView2, brb.e0(zlaVar2.c0(i23), 1), null, asb.M(i23), wqbVar2);
        imageView2.setContentDescription(nd6.M0(2131751974, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
        zlaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new zha(zlaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        zlaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(hm.o());
        numberTextView.setTextColor(zlaVar2.c0(i22));
        linearLayout.addView(numberTextView, dve.m(1.0f, 0, -1, 18, 0, 0));
        zlaVar2.Q0.add(numberTextView);
        if (!fh3.B(zlaVar2.m1)) {
            if (!zlaVar2.s0()) {
                zlaVar2.x0 = zlaVar2.F(context, op7.m1, R.drawable.msg_message, nd6.L0(2131754873));
                zlaVar2.w0 = zlaVar2.F(context, 100, R.drawable.msg_forward, nd6.L0(2131750515));
            }
            r7 F = zlaVar2.F(context, op7.n1, R.drawable.msg_pin, nd6.L0(2131746940));
            zlaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = zlaVar2.F(context, op7.o1, R.drawable.msg_unpin, nd6.L0(2131743467));
            zlaVar2.z0 = F2;
            F2.setVisibility(8);
            zlaVar2.E1();
        }
        zlaVar2.o0 = zlaVar2.F(context, 101, R.drawable.msg_delete, nd6.M0(2131751531, "Delete"));
        zlaVar2.K = new gka(zlaVar2, context);
        zlaVar2.L = new tla(zlaVar2, context);
        zlaVar2.N = new mla(zlaVar2, context, 1);
        zlaVar2.O = new mla(zlaVar2, context, 2);
        zlaVar2.P = new mla(zlaVar2, context, 4);
        zlaVar2.Q = new ila(zlaVar2, context, zlaVar2.y1.getCurrentAccount(), zlaVar2.y1.getResourceProvider());
        zlaVar2.R = new pka(zlaVar2, context);
        zlaVar2.j0 = new wka(zlaVar2, context, 1);
        zlaVar2.k0 = new wka(zlaVar2, context, 4);
        zlaVar2.l0 = new wka(zlaVar2, context, 3);
        zlaVar2.m0 = new ska(zlaVar2, context);
        zlaVar2.S = new nka(zlaVar2, context);
        zlaVar2.T = new lka(zlaVar2, context);
        zlaVar2.U = new kla(zlaVar2, context);
        zlaVar2.V = new lla(zlaVar2, context);
        if (!zlaVar2.s0() && !zlaVar2.h0() && zlaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", zlaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            hka hkaVar = new hka(zlaVar2, context, zlaVar2.y1.getParentLayout(), bundle);
            zlaVar2.W = hkaVar;
            long j4 = zlaVar2.m1;
            gw1 gw1Var = hkaVar.a;
            gw1Var.s4 = j4;
            gw1Var.ob = true;
            hkaVar.setClipToOutline(true);
            hkaVar.setOutlineProvider(new ika());
        }
        mka mkaVar = new mka(zlaVar2, context);
        zlaVar2.d0 = mkaVar;
        if (zlaVar2.G == 0) {
            mkaVar.e = arrayList;
            mkaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        zlaVar2.f0 = new jka(zlaVar2, context);
        zlaVar2.e0 = new hw5(new kka(zlaVar2));
        zlaVar2.g0 = new wla(zlaVar2, context, false);
        zlaVar2.h0 = new via(zlaVar2, context);
        zlaVar2.i0 = new wla(zlaVar2, context, true);
        zlaVar2.M = new nla(zlaVar2, context);
        boolean l0 = zlaVar2.l0();
        e eVar2 = zlaVar2.y1;
        if (l0) {
            zlaVar2.a0 = new wia(zlaVar2, context, eVar2, zlaVar2.m1);
            lm0Var3 = lm0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                zlaVar2.t0 = textView;
                textView.setText(nd6.L0(2131745642).toUpperCase());
                textView.setTypeface(hm.o());
                int i24 = brb.Fi;
                asb.X(textView, i24, wqbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                asb.R(textView, brb.e0(brb.p1(0.15f, zlaVar2.c0(i24)), 3), null, asb.K(0.15f, i24), wqbVar2);
                textView.setPadding(hm.L(19.0f), 0, hm.L(19.0f), 0);
                ViewGroup viewGroup = zlaVar2.I;
                (viewGroup == null ? zlaVar2.H : viewGroup).addView(textView, dve.e(-2, 56, 85));
                textView.setOnClickListener(new zha(zlaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = zlaVar2.y1;
                lm0 lm0Var5 = lm0Var4;
                i5 = 1;
                xia xiaVar = new xia(zlaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) zlaVar2.y1).a(), wqbVar2, lm0Var5);
                wqbVar2 = wqbVar2;
                zlaVar2.b0 = xiaVar;
                zlaVar2.F1();
                zlaVar2.c0 = new aja(zlaVar2, context, zlaVar2.getStoriesController().A(zlaVar2.m1, true), new zia(zlaVar2, context, eVar, wqbVar2));
                lm0Var2 = lm0Var5;
            } else {
                lm0Var2 = lm0Var4;
                i5 = 1;
            }
            z = false;
            lm0Var3 = lm0Var2;
        }
        zlaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            uka[] ukaVarArr = zlaVar2.n0;
            if (i27 >= ukaVarArr.length) {
                break;
            }
            if (i27 == 0 && (ukaVar = ukaVarArr[i27]) != null && (cjaVar = ukaVar.x) != null) {
                i26 = cjaVar.K0();
                if (i26 == zlaVar2.n0[i27].x.A() - i5 || (e99Var = (e99) zlaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = e99Var.a.getTop();
                }
            }
            bja bjaVar = new bja(zlaVar2, context);
            zlaVar2.addView(bjaVar, dve.d(-1, -1.0f, 51, 0.0f, zlaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                bjaVar.setTranslationX(hm.q.x);
            }
            zlaVar2.n0[i27] = bjaVar;
            bjaVar.O = wqbVar2;
            cja cjaVar2 = new cja(zlaVar2, bjaVar);
            bjaVar.x = cjaVar2;
            cjaVar2.O = new dja(zlaVar2, bjaVar);
            zlaVar2.n0[i27].d = new hd3();
            zlaVar2.n0[i27].d.n(280L);
            zlaVar2.n0[i27].d.o(r53.h);
            uka ukaVar2 = zlaVar2.n0[i27];
            ukaVar2.d.m = false;
            eja ejaVar = new eja(zlaVar2, context, wqbVar2, bjaVar, cjaVar2);
            int i28 = i26;
            ukaVar2.h = ejaVar;
            zlaVar2.n0[i27].h.setFastScrollEnabled(1);
            zlaVar2.n0[i27].h.setScrollingTouchSlop(1);
            zlaVar2.n0[i27].h.setPinnedSectionOffsetY(-hm.L(f2));
            zlaVar2.n0[i27].h.setPadding(0, hm.L(54.0f), 0, 0);
            zlaVar2.n0[i27].h.setItemAnimator(null);
            zlaVar2.n0[i27].h.setClipToPadding(false);
            zlaVar2.n0[i27].h.setSectionsType(2);
            zlaVar2.n0[i27].h.setLayoutManager(cjaVar2);
            uka ukaVar3 = zlaVar2.n0[i27];
            int i29 = i25;
            ukaVar3.addView(ukaVar3.h, dve.c(-1.0f, -1));
            zlaVar2.n0[i27].n = new tka(context);
            uka ukaVar4 = zlaVar2.n0[i27];
            tka tkaVar = ukaVar4.n;
            fja fjaVar = new fja(zlaVar2);
            ukaVar4.r = fjaVar;
            tkaVar.setLayoutManager(fjaVar);
            uka ukaVar5 = zlaVar2.n0[i27];
            ukaVar5.addView(ukaVar5.n, dve.c(-1.0f, -1));
            zlaVar2.n0[i27].n.setVisibility(8);
            zlaVar2.n0[i27].n.i(new hja(bjaVar));
            zlaVar2.n0[i27].h.i(new ija(zlaVar2, bjaVar));
            zlaVar2.n0[i27].h.setOnItemClickListener(new op1(zlaVar2, bjaVar, context, j3, wqbVar, (byte) 1));
            zlaVar2.n0[i27].h.setOnScrollListener(new lja(zlaVar2, bjaVar, cjaVar2));
            zlaVar2.n0[i27].h.setOnItemLongClickListener(new mja(zlaVar2, bjaVar));
            if (i27 == 0 && i28 != -1) {
                cjaVar2.g1(i28, i29);
            }
            uka ukaVar6 = zlaVar2.n0[i27];
            ukaVar6.y = new nja(context, ukaVar6.h);
            zlaVar2.n0[i27].y.setVisibility(8);
            uka ukaVar7 = zlaVar2.n0[i27];
            eja ejaVar2 = ukaVar7.h;
            nja njaVar = ukaVar7.y;
            FrameLayout.LayoutParams c = dve.c(-1.0f, -1);
            a46 a46Var = ejaVar2.c1;
            if (a46Var == null) {
                a46Var = new a46((byte) 17, ejaVar2.getContext(), ejaVar2);
                ejaVar2.c1 = a46Var;
            }
            a46Var.addView(njaVar, c);
            zlaVar2.n0[i27].s = new oja(zlaVar2, context, bjaVar);
            oja ojaVar = zlaVar2.n0[i27].s;
            ojaVar.x = false;
            ojaVar.setClipToOutline(true);
            zlaVar2.n0[i27].s.setOutlineProvider(new pja());
            if (i27 != 0) {
                zlaVar2.n0[i27].setVisibility(8);
            }
            uka ukaVar8 = zlaVar2.n0[i27];
            ukaVar8.w = new qja(zlaVar2, context, ukaVar8.s);
            zlaVar2.n0[i27].w.d(8, false);
            zlaVar2.n0[i27].w.setAnimateLayoutChange(true);
            uka ukaVar9 = zlaVar2.n0[i27];
            ukaVar9.addView(ukaVar9.w, dve.c(-1.0f, -1));
            zlaVar2.n0[i27].w.setOnTouchListener(new a12((byte) 25));
            zlaVar2.n0[i27].w.e(true, false);
            zlaVar2.n0[i27].w.d.setText(nd6.M0(2131747866, "NoResult"));
            zlaVar2.n0[i27].w.f.setVisibility(8);
            zlaVar2.n0[i27].w.e.setText(nd6.L0(2131745503));
            zlaVar2.n0[i27].w.f.setVisibility(8);
            uka ukaVar10 = zlaVar2.n0[i27];
            ukaVar10.w.addView(ukaVar10.s, dve.d(-1, -1.0f, op7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            uka ukaVar11 = zlaVar2.n0[i27];
            ukaVar11.h.setEmptyView(ukaVar11.w);
            zlaVar2.n0[i27].h.r1(0, true);
            uka[] ukaVarArr2 = zlaVar2.n0;
            uka ukaVar12 = ukaVarArr2[i27];
            ukaVar12.E = new ey6(ukaVar12.h, ukaVarArr2[i27].x);
            i27++;
            wqbVar2 = wqbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = zlaVar2.c0;
        if (view != null) {
            zlaVar2.addView(view, dve.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        dm1 dm1Var = new dm1(context);
        zlaVar2.N0 = dm1Var;
        dm1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        dm1Var.setAlpha(0.0f);
        int i30 = brb.nd;
        int i31 = brb.be;
        dm1Var.U0 = i30;
        dm1Var.V0 = i31;
        dm1Var.setTranslationY(-hm.L(48.0f));
        zlaVar2.addView(dm1Var, dve.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (uka ukaVar13 : zlaVar2.n0) {
            b99 fastScroll = ukaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(lm0Var3, zlaVar2.I != null ? swd.l(wqbVar) : swd.n(wqbVar));
            }
        }
        if (zlaVar2.H()) {
            r14 = 0;
            zlaVar = zlaVar2;
        } else {
            om0 l = zlaVar2.I != null ? swd.l(wqbVar) : swd.n(wqbVar);
            el3 el3Var = new el3(context);
            zlaVar2.S0 = el3Var;
            int L = hm.L(11.0f);
            int i32 = w2;
            el3Var.setPadding(L, i32, hm.L(11.0f), i32);
            jm0 b = lm0Var3.b(el3Var, l);
            b.s(hm.L(24.0f));
            b.r(hm.L(7.0f));
            el3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            zlaVar2.T0 = frameLayout;
            el3Var.addView(frameLayout);
            el3Var.j(frameLayout, true, false);
            el3Var.setOnAnimatedHeightChangedListener(new aia(zlaVar2, (byte) 0));
            sja sjaVar = new sja(zlaVar2, context, eVar, this, wqbVar);
            zlaVar2.U0 = sjaVar;
            frameLayout.addView(sjaVar);
            el3Var.setCallFragmentContextView(sjaVar);
            zlaVar2.addView(el3Var, dve.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            sjaVar.setDelegate(new bia(zlaVar2));
            jm0 b2 = lm0Var3.b(zlaVar2.L0, l);
            um8.r(b2, hm.L(18.0f), 6.666f);
            zlaVar2.L0.setPadding(0, hm.L(7.0f), 0, hm.L(7.0f));
            zlaVar2.L0.setClipToPadding(false);
            zlaVar2.L0.setBackground(null);
            zlaVar2.L0.setBlurredBackground(b2);
            zlaVar2.L0.setOpen(false);
            zlaVar2.addView(zlaVar2.L0, dve.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = zlaVar2.getContext();
            e eVar4 = zlaVar2.y1;
            tja tjaVar3 = new tja(zlaVar2, context2, eVar4, eVar4.getCurrentAccount(), zlaVar2.h0() ? 0L : zlaVar2.m1, wqbVar);
            zla zlaVar3 = zlaVar2;
            zlaVar3.M0 = tjaVar3;
            tjaVar3.d(lm0Var3, l);
            tjaVar3.setShown(0.0f);
            zlaVar3.addView(tjaVar3, dve.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (zlaVar3.I == null) {
                jm0 b3 = lm0Var3.b(zlaVar3.E0, l);
                um8.r(b3, hm.L(18.0f), 6.666f);
                zlaVar3.E0.setBackground(b3);
                z2 = false;
                zlaVar3.E0.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                zlaVar3.addView(zlaVar3.E0, dve.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            zlaVar3.n();
            zlaVar = zlaVar3;
            r14 = z2;
        }
        zlaVar.N1(r14);
        zlaVar.z1(r14);
        zlaVar.B(r14, r14);
        if (zlaVar.a1[r14] >= 0) {
            zlaVar.G0(r14);
        }
        aja ajaVar = zlaVar.c0;
        if (ajaVar == null || i3 <= 0) {
            return;
        }
        ajaVar.setInitialTabId(i3);
    }

    public static cj G(int i, long j, wqb wqbVar, Context context) {
        cj cjVar = new cj(context, wqbVar);
        ImageView imageView = (ImageView) cjVar.d;
        TextView textView = (TextView) cjVar.c;
        if (i == 0) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747895, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747897, null));
            return cjVar;
        }
        if (i == 1) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747856, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747857, null));
            return cjVar;
        }
        if (i == 2) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747851, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747852, null));
            return cjVar;
        }
        if (i == 3) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747853, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747854, null));
            return cjVar;
        }
        if (i == 4) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747858, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747859, null));
            return cjVar;
        }
        if (i == 5) {
            if (fh3.B(j)) {
                textView.setText(nd6.M0(2131747855, null));
                return cjVar;
            }
            textView.setText(nd6.M0(2131747907, null));
            return cjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(nd6.M0(2131747905, null));
            return cjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return cjVar;
    }

    public static int Q(View view) {
        if (view instanceof dma) {
            return ((dma) view).getMessageId();
        }
        if (view instanceof tha) {
            return ((tha) view).getMessage().e1();
        }
        if (view instanceof pha) {
            return ((pha) view).getMessage().e1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return new TLRPC.TL_profileTabMedia();
        }
        if (i == 1) {
            return new TLRPC.TL_profileTabFiles();
        }
        if (i == 2) {
            return new TLRPC.TL_profileTabVoice();
        }
        if (i == 3) {
            return new TLRPC.TL_profileTabLinks();
        }
        if (i == 4) {
            return new TLRPC.TL_profileTabMusic();
        }
        if (i == 5) {
            return new TLRPC.TL_profileTabGifs();
        }
        if (i == 8) {
            return new TLRPC.TL_profileTabPosts();
        }
        if (i != 14) {
            return null;
        }
        return new TLRPC.TL_profileTabGifts();
    }

    public static int Z(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        return profileTab instanceof TLRPC.TL_profileTabGifs ? 5 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (de2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z8b getStoriesController() {
        return ye7.t1(this.y1.getCurrentAccount()).P1();
    }

    public static boolean j0(int i) {
        return i == 8 || i == 9 || t0(i);
    }

    public static void k1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void m1(uka ukaVar, ola[] olaVarArr, boolean z) {
        naa naaVar;
        if (!z) {
            if (ukaVar.G == null || (naaVar = ukaVar.H) == null) {
                return;
            }
            hm.r(naaVar);
            ukaVar.H.run();
            ukaVar.H = null;
            ukaVar.G = null;
            return;
        }
        if (rha.r1 <= 0 || ukaVar.G != null || ukaVar.I || ukaVar.h.getFastScroll() == null || !ukaVar.h.getFastScroll().b0 || ukaVar.h.getFastScroll().getVisibility() != 0 || olaVarArr[0].e() < 50) {
            return;
        }
        int i = rha.r1;
        int i2 = i - 1;
        if (i != i2) {
            rha.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", rha.r1).apply();
        }
        ukaVar.I = true;
        Context context = ukaVar.getContext();
        xt8 xt8Var = new xt8(context, (byte) 7);
        TextView textView = new TextView(context);
        te4.u(14.0f, 2131745104, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = brb.gg;
        asb.X(textView, i3, null);
        int L = hm.L(6.0f);
        int i4 = brb.hg;
        ShapeDrawable b0 = brb.b0(L, brb.w0(null, i4, false));
        wrb M = asb.M(i4);
        xt8Var.setBackground(b0);
        asb.j(xt8Var, b0, M, null, null);
        xt8Var.addView(textView, dve.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        xha xhaVar = new xha(context);
        xhaVar.a = new Random();
        Paint paint = new Paint(1);
        xhaVar.b = paint;
        Paint paint2 = new Paint(1);
        xhaVar.c = paint2;
        xhaVar.f = 1.0f;
        xhaVar.h = 0.0f;
        paint.setColor(co2.p(brb.w0(null, i3, false), 76));
        paint2.setColor(brb.w0(null, i3, false));
        Paint paint3 = new Paint();
        xhaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, hm.L(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        xhaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        xt8Var.addView(xhaVar, dve.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        ukaVar.G = xt8Var;
        ukaVar.addView(xt8Var, dve.c(-2.0f, -2));
        ukaVar.G.setAlpha(0.0f);
        ukaVar.G.setScaleX(0.8f);
        ukaVar.G.setScaleY(0.8f);
        ukaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        ukaVar.invalidate();
        naa naaVar2 = new naa((Object) ukaVar, (Object) xt8Var, (byte) 4);
        ukaVar.H = naaVar2;
        hm.d3(naaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            eoaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(tka tkaVar) {
        if (!this.c2 || tkaVar == null) {
            return;
        }
        tkaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tkaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.e2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.f2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.f2;
            tkaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean t0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        if (r5 == 0.0f) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(MotionEvent motionEvent) {
        float max;
        wia wiaVar;
        float f;
        float f2;
        uka[] ukaVarArr = this.n0;
        int i = ukaVarArr[0].F;
        if (i == 13 && (wiaVar = this.a0) != null) {
            View currentView = wiaVar.n.getCurrentView();
            if (currentView instanceof gs0) {
                gs0 gs0Var = (gs0) currentView;
                bs0 bs0Var = gs0Var.w;
                yr0 yr0Var = gs0Var.f;
                if (gs0Var.a != null && gs0Var.getParent() != null) {
                    if (!gs0Var.b || gs0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (gs0Var.M && !gs0Var.L && motionEvent.getPointerCount() == 2) {
                                gs0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                gs0Var.R = 1.0f;
                                gs0Var.O = motionEvent.getPointerId(0);
                                gs0Var.P = motionEvent.getPointerId(1);
                                yr0Var.K0(false);
                                yr0Var.cancelLongPress();
                                yr0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) gs0Var.getParent();
                                gs0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - gs0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - gs0Var.getY());
                                int i2 = gs0Var.V;
                                Rect rect = gs0Var.W;
                                gs0Var.T = -1;
                                int top = y - yr0Var.getTop();
                                for (int i3 = 0; i3 < yr0Var.getChildCount(); i3++) {
                                    View childAt = yr0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        gs0Var.T = RecyclerView.T(childAt);
                                        gs0Var.U = childAt.getTop();
                                    }
                                }
                                gs0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) gs0Var.getParent()).getY()) - gs0Var.getY() > 0.0f) {
                                    gs0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (gs0Var.L || gs0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (gs0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (gs0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                gs0Var.M = false;
                                gs0Var.N = false;
                                gs0Var.L = false;
                                gs0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / gs0Var.Q;
                            gs0Var.R = hypot;
                            if (!gs0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                gs0Var.L = true;
                                boolean z = hypot > 1.0f;
                                gs0Var.S = z;
                                gs0Var.b(z);
                            }
                            if (gs0Var.L) {
                                boolean z2 = gs0Var.S;
                                float f3 = gs0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = te4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gs0Var.c = f2;
                                    }
                                    gs0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gs0Var.c = f2;
                                    }
                                    gs0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = gs0Var.e;
                                    int ceil = (((int) Math.ceil(gs0Var.T / gs0Var.e)) * i7) + ((int) ((gs0Var.a0.H.C1 / (yr0Var.getMeasuredWidth() - ((int) (yr0Var.getMeasuredWidth() / gs0Var.e)))) * (i7 - 1)));
                                    if (ceil >= bs0Var.b()) {
                                        ceil = bs0Var.b() - 1;
                                    }
                                    gs0Var.T = ceil;
                                }
                                gs0Var.a();
                                if (gs0Var.c == 0.0f) {
                                    gs0Var.S = !gs0Var.S;
                                }
                                gs0Var.b(gs0Var.S);
                                gs0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                yr0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((gs0Var.O == motionEvent.getPointerId(0) && gs0Var.P == motionEvent.getPointerId(1)) || (gs0Var.O == motionEvent.getPointerId(1) && gs0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && gs0Var.L) {
                            gs0Var.N = false;
                            gs0Var.M = false;
                            gs0Var.L = false;
                            gs0Var.a();
                        }
                        return gs0Var.L;
                    }
                    return true;
                }
            }
            return false;
        }
        if ((i == 0 || j0(i)) && getParent() != null) {
            if (!this.r1 || this.a) {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (this.b && !this.a && motionEvent.getPointerCount() == 2) {
                        this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        this.n = 1.0f;
                        this.e = motionEvent.getPointerId(0);
                        this.f = motionEvent.getPointerId(1);
                        ukaVarArr[0].h.K0(false);
                        ukaVarArr[0].h.cancelLongPress();
                        ukaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - ukaVarArr[0].getX());
                        int y2 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - ukaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y2 - ukaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < ukaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = ukaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                ukaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[j0(ukaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / ukaVarArr[0].h.getMeasuredWidth(), 0.0f))) + ukaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - ukaVarArr[0].getY() > this.d2) {
                            this.b = true;
                        }
                    }
                } else if (motionEvent.getActionMasked() == 2 && (this.a || this.c)) {
                    int i10 = -1;
                    int i11 = -1;
                    for (int i12 = 0; i12 < motionEvent.getPointerCount(); i12++) {
                        if (this.e == motionEvent.getPointerId(i12)) {
                            i10 = i12;
                        }
                        if (this.f == motionEvent.getPointerId(i12)) {
                            i11 = i12;
                        }
                    }
                    if (i10 == -1 || i11 == -1) {
                        this.b = false;
                        this.c = false;
                        this.a = false;
                        M();
                        return false;
                    }
                    float hypot2 = ((float) Math.hypot(motionEvent.getX(i11) - motionEvent.getX(i10), motionEvent.getY(i11) - motionEvent.getY(i10))) / this.h;
                    this.n = hypot2;
                    if (!this.a && (hypot2 > 1.01f || hypot2 < 0.99f)) {
                        this.a = true;
                        boolean z3 = hypot2 > 1.0f;
                        this.r = z3;
                        p1(z3);
                    }
                    if (this.a) {
                        boolean z4 = this.r;
                        float f4 = this.n;
                        if (!z4 ? f4 <= 1.0f : f4 >= 1.0f) {
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? te4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            aa9 v1 = j0(this.s1) ? v1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (ukaVarArr[0].h.getMeasuredWidth() - ((int) (ukaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
                                if (ceil2 >= v1.b()) {
                                    ceil2 = v1.b() - 1;
                                }
                                this.s = ceil2;
                            }
                            M();
                            if (this.q1 == 0.0f) {
                                this.r = !this.r;
                            }
                            p1(this.r);
                            this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        }
                        ukaVarArr[0].h.invalidate();
                        uka ukaVar = ukaVarArr[0];
                        if (ukaVar.G != null) {
                            ukaVar.invalidate();
                        }
                    }
                } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.e == motionEvent.getPointerId(0) && this.f == motionEvent.getPointerId(1)) || (this.e == motionEvent.getPointerId(1) && this.f == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && this.a) {
                    this.c = false;
                    this.b = false;
                    this.a = false;
                    M();
                }
                return this.a;
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void A0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void A1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (a8Var2.getCheckView().a.q || !a8Var.getCheckView().a.q) {
            a8Var.setChecked(!a8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.v1;
            this.v1 = f;
            hm.A3(f, a8Var, null);
        }
    }

    public final void B(boolean z, boolean z2) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.q2 && !o0();
            r7 r7Var = this.q0;
            if (r7Var != null) {
                ((moa) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            moa moaVar = this.J;
            if (moaVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                moaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        p59 p59Var = new p59((Object) this, i, (Object) storyItem, (byte) 7);
        z8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        d41.b0(this.y1).K(R.raw.chats_archived, hm.S2(nd6.G(1, "StoryRemovedFromAlbumTitle", str)), nd6.M0(2131743508, null), p59Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(brb.y8);
                int c02 = c0(brb.z8);
                if (c0 == this.r2 && c02 == this.s2) {
                    return;
                }
                this.r2 = c0;
                this.s2 = c02;
                r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                for (int i = 0; i < 5; i++) {
                    r7 r7Var = r7VarArr[i];
                    if (r7Var != null) {
                        r7Var.setIconColor(c0);
                        if (r7Var.getBackground() != null) {
                            brb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void C() {
        float abs;
        float measuredWidth;
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[0];
        if (ukaVar == null || ukaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        aja ajaVar = this.c0;
        if (ajaVar != null) {
            char c = (!j0(ukaVar.F) || ukaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (ukaVarArr[1].getVisibility() == 0 ? (!j0(ukaVarArr[1].F) || ukaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = ukaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                ajaVar.setTranslationX(measuredWidth);
            } else {
                ajaVar.setTranslationX(ukaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(ajaVar.getTranslationX()) / ajaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < ukaVarArr.length; i++) {
                if (ukaVarArr[i].getVisibility() == 0) {
                    eja ejaVar = ukaVarArr[i].h;
                    View childAt = ejaVar.getChildCount() == 0 ? null : ejaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (ukaVarArr[i].getTranslationX() / ukaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - ejaVar.getPaddingTop() : ejaVar.getChildCount() == 0 ? 0.0f : -hm.L(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / hm.N(48.0f)));
            float R1 = hm.R1(0.9f, 1.0f, l);
            ajaVar.setAlpha(l);
            ajaVar.setScaleX(R1);
            ajaVar.setScaleY(R1);
            ajaVar.setTranslationY(this.O1 + f2);
            f = abs;
        }
        el3 el3Var = this.S0;
        if (el3Var != null) {
            el3Var.setTranslationY(this.O1);
        }
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d41.b0(this.y1).G(R.raw.chats_archived, 5000, nd6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new aia(this, (byte) 12));
            return;
        }
        gka gkaVar = this.K;
        if (gkaVar != null) {
            gkaVar.f();
        }
        mla mlaVar = this.N;
        if (mlaVar != null) {
            mlaVar.f();
        }
        mla mlaVar2 = this.O;
        if (mlaVar2 != null) {
            mlaVar2.f();
        }
        nla nlaVar = this.M;
        if (nlaVar != null) {
            nlaVar.X(false);
        }
        mla mlaVar3 = this.P;
        if (mlaVar3 != null) {
            mlaVar3.f();
        }
        ila ilaVar = this.Q;
        if (ilaVar != null) {
            ilaVar.f();
        }
        pka pkaVar = this.R;
        if (pkaVar != null) {
            pkaVar.f();
        }
        jka jkaVar = this.f0;
        if (jkaVar != null) {
            jkaVar.f();
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            ((yla) it.next()).c.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.j1) {
            return false;
        }
        boolean z = this.l1;
        uka[] ukaVarArr = this.n0;
        if (!z) {
            if (Math.abs(ukaVarArr[1].getTranslationX()) < 1.0f) {
                ukaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                ukaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            T0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(ukaVarArr[0].getTranslationX()) < 1.0f) {
            ukaVarArr[0].setTranslationX(0.0f);
            ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
            animatorSet = this.i1;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.i1 = null;
            }
            this.j1 = false;
        }
        T0(getTabProgress());
        return this.j1;
    }

    public final /* synthetic */ void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(uka ukaVar, boolean z) {
        boolean z2 = ukaVar.b && this.d;
        b99 fastScroll = ukaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = ukaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            ukaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setVisibility(z2 ? 0 : 8);
            fastScroll.setTag(z2 ? 1 : null);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (!z2) {
            if (fastScroll.getTag() != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<b99, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new kg4(fastScroll));
                ukaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.animate().setListener(null).cancel();
                fastScroll.setTag(null);
                return;
            }
            return;
        }
        if (fastScroll.getTag() == null) {
            fastScroll.animate().setListener(null).cancel();
            if (fastScroll.getVisibility() != 0) {
                fastScroll.setVisibility(0);
                fastScroll.setAlpha(0.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<b99, Float>) property, fastScroll.getAlpha(), 1.0f);
            ukaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.F1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.c1;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.d1 = 0;
        J0(sparseArrayArr[0]);
        wia wiaVar = this.a0;
        if (wiaVar != null) {
            wiaVar.h();
            wiaVar.j();
        }
        l1(false);
        J1(z);
        kla klaVar = this.U;
        if (klaVar != null) {
            klaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        o8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        t8b t8bVar = (t8b) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ye7.t1(i2).k1(A.b);
        tL_deleteAlbum.album_id = t8bVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        r7 r7Var = this.w0;
        if (r7Var != null) {
            boolean z = this.y1.getMessagesController().F2(this.m1) || e0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = brb.z8;
                hg0 f0 = brb.f0(c0(i), 5, -1);
                wrb M = asb.M(i);
                r7Var.setBackground(f0);
                asb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            r7Var = eoaVar.s().a(i, i2);
        } else {
            int i3 = brb.z8;
            int c0 = c0(i3);
            int i4 = brb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
            this.Q0.add(r7Var2);
            t49 iconView = r7Var2.getIconView();
            wqb wqbVar = this.I1;
            if (iconView != null) {
                asb.s(r7Var2.getIconView(), i4, wqbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wrb M = asb.M(i3);
                r7Var2.setBackground(background);
                asb.j(r7Var2, background, null, M, wqbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        o8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((t8b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ye7.t1(i2).k1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            int L = hm.L(48.0f) + this.d2;
            el3 el3Var = this.S0;
            xiaVar.setPaddingTop(L + (el3Var != null ? (int) el3Var.c(hm.L(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            ola[] olaVarArr = this.w1;
            if (olaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (fh3.B(j2)) {
                return;
            }
            olaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = olaVarArr[i2].q;
                if (b2 == 1) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i2 == 1) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i2 == 2) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            tL_messages_getSearchResultsPositions.limit = 100;
            e eVar = this.y1;
            tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().k1(j2);
            if (j != 0 && eVar.getUserConfig().e() == j2) {
                tL_messages_getSearchResultsPositions.flags |= 4;
                tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().k1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new kp6(this, olaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        xia xiaVar;
        aja ajaVar;
        B(true, true);
        t49 t49Var = this.v0;
        if (t49Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((xiaVar = this.b0) == null || !xiaVar.g()) && ((ajaVar = this.c0) == null || !ajaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        t49Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof kg5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        ola[] olaVarArr = this.w1;
        if (i == 0) {
            byte b = olaVarArr[0].q;
            if (b == 1) {
                i3 = 6;
            } else if (b == 2) {
                i3 = 7;
            } else {
                i2 = 0;
            }
            i2 = i3;
        } else if (i == 1) {
            i2 = 1;
        } else {
            if (i != 2) {
                i3 = 4;
                if (i != 4) {
                    i3 = 5;
                    if (i != 5) {
                        i3 = 3;
                    }
                }
            }
            i2 = i3;
        }
        olaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, olaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), olaVarArr[i].p, null, null);
    }

    public final void H1(uka ukaVar) {
        boolean e1 = ukaVar.h.e1();
        if (e1) {
            ukaVar.h.setSectionsDrawBackground(this.c2);
        }
        ukaVar.setDrawPageBackground((!this.c2 || e1 || ukaVar.F == 15) ? false : true);
        if (ukaVar.F != 15) {
            ukaVar.setClipToOutline(false);
            ukaVar.setBackground(null);
            ukaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = ukaVar.P;
        if (drawable == null) {
            drawable = ukaVar.getBackground();
        }
        Drawable d = ap8.d(drawable, this.y1.getCurrentAccount(), this.m1, brb.I.o());
        if (this.c2) {
            ukaVar.setBackground(null);
            ukaVar.setClipToOutline(false);
            ukaVar.setWallpaper(d);
        } else {
            ukaVar.setWallpaper(null);
            ukaVar.setBackground(d);
            ukaVar.setOutlineProvider(new yj((byte) 17));
            ukaVar.setClipToOutline(true);
        }
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        uka[] ukaVarArr = this.n0;
        motionEvent.offsetLocation(x - ukaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - ukaVarArr[0].getY()) - ukaVarArr[0].h.getFastScroll().getY());
        return ukaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(uka ukaVar) {
        int i = ukaVar.F;
        boolean z = i == 0 || j0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = dve.d(-1, -1.0f, op7.D1, f, f2, f3, f3);
        d.topMargin = X(ukaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = ukaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        ukaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        ola[] olaVarArr = this.x1.n;
        if (olaVarArr == null) {
            return false;
        }
        ola[] olaVarArr2 = this.w1;
        if (i == 0) {
            ola olaVar = olaVarArr2[i];
            if (!olaVar.h) {
                int[] iArr = olaVar.f;
                int[] iArr2 = olaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = olaVarArr2[i].f;
            int[] iArr4 = olaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        olaVarArr2[i].a.addAll(olaVarArr[i].a);
        olaVarArr2[i].c.addAll(olaVarArr[i].c);
        for (Map.Entry entry : olaVarArr[i].d.entrySet()) {
            olaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            olaVarArr2[i].b[i2] = olaVarArr[i].b[i2].clone();
            ola olaVar2 = olaVarArr2[i];
            int[] iArr5 = olaVar2.j;
            ola olaVar3 = olaVarArr[i];
            iArr5[i2] = olaVar3.j[i2];
            olaVar2.i[i2] = olaVar3.i[i2];
        }
        olaVarArr2[i].e.addAll(olaVarArr[i].e);
        return !olaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return;
            }
            int childCount = ukaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ukaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof tha) {
                    ((tha) childAt).b(false, z);
                } else if (childAt instanceof dma) {
                    ((dma) childAt).i(false, z);
                } else if (childAt instanceof wha) {
                    ((wha) childAt).f(false, z);
                } else if (childAt instanceof pha) {
                    ((pha) childAt).e(false, z);
                } else if (childAt instanceof by2) {
                    ((by2) childAt).c(false, z);
                } else if (childAt instanceof xg3) {
                    ((xg3) childAt).e0(false, z);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean K(int i, yka ykaVar) {
        final ?? r15;
        yka ykaVar2;
        yka ykaVar3;
        s8b s8bVar;
        TLRPC.Chat N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        wia wiaVar;
        wia wiaVar2;
        ?? r11;
        byte b;
        String str;
        a8 a8Var;
        boolean z;
        yka ykaVar4;
        a8 a8Var2;
        a8 a8Var3;
        yla u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ye7 t1 = ye7.t1(currentAccount);
        long j = this.m1;
        TLRPC.User Y1 = t1.Y1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i2 = u1.b;
            ykaVar.Y(R.drawable.menu_add_stories, new eia(this, i2, b4), nd6.M0(2131744423, null), false, true);
            g(ykaVar, eVar, this.m1, i2);
            ykaVar.Y(R.drawable.tabs_reorder, new eia(this, i2, b3), nd6.M0(2131744415, null), false, true);
            ykaVar.Y(R.drawable.msg_delete, new eia(this, i2, b2), nd6.M0(2131744421, null), true, true);
            ykaVar.C();
            h(ykaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 5;
        byte b8 = 8;
        if (i == 14) {
            xia xiaVar = this.b0;
            if (xiaVar != null) {
                qw8 currentPage = xiaVar.getCurrentPage();
                vza vzaVar = currentPage == null ? null : currentPage.e;
                if (vzaVar != null) {
                    long j2 = xiaVar.c;
                    int i3 = xiaVar.b;
                    boolean w = j2 == aec.h(i3).e() ? true : j2 >= 0 ? false : de2.w(5, ye7.t1(i3).N0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (vzaVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = ykaVar.Y(R.drawable.menu_sort_value, new naa(vzaVar, runnableArr, b7), nd6.M0(2131750124, null), false, false);
                        z = true;
                    }
                    if (xiaVar.b()) {
                        ykaVar.Y(R.drawable.menu_folder_add, new aia(this, (byte) 10), nd6.M0(2131750025, str), false, true);
                        z = true;
                    }
                    if (xiaVar.e.h()) {
                        if (!vzaVar.i().isEmpty() || currentPage.d) {
                            ykaVar.Y(R.drawable.tabs_reorder, new aia(this, b6), nd6.M0(2131749959, str), false, true);
                            ykaVar4 = ykaVar;
                        } else {
                            ykaVar4 = ykaVar;
                        }
                        z = true;
                    } else {
                        ykaVar4 = ykaVar;
                    }
                    if (z) {
                        ykaVar4.C();
                    }
                    a8 H = ykaVar4.H(nd6.M0(2131750122, str));
                    a8 H2 = ykaVar4.H(nd6.M0(2131750126, str));
                    a8 H3 = ykaVar4.H(nd6.M0(2131750121, str));
                    a8 H4 = ykaVar4.H(nd6.M0(2131750123, str));
                    if (w) {
                        ykaVar4.C();
                        a8 H5 = ykaVar4.H(nd6.M0(2131750128, str));
                        a8Var3 = ykaVar4.H(nd6.M0(2131750127, str));
                        a8Var2 = H5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    vza vzaVar2 = vzaVar;
                    x4a x4aVar = new x4a(a8Var, vzaVar2, H, H2, H3, H4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = x4aVar;
                    x4aVar.run();
                    uw8.j(H, vzaVar2, runnableArr[0], 1);
                    uw8.j(H2, vzaVar2, runnableArr[0], 2);
                    uw8.j(H3, vzaVar2, runnableArr[0], 4);
                    uw8.j(H4, vzaVar2, runnableArr[0], 8);
                    if (w) {
                        uw8.j(a8Var4, vzaVar2, runnableArr[0], 256);
                        uw8.j(a8Var5, vzaVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || Y1 == null || !Y1.bot || !Y1.bot_has_main_app || !Y1.bot_can_edit || (wiaVar = this.a0) == null) {
            if (i == 11) {
                ykaVar.Y(R.drawable.msg_discussion, new aia(this, (byte) 7), nd6.M0(2131745560, null), false, true);
                ykaVar.C();
                ykaVar.Y(R.drawable.msg_home, new aia(this, b8), nd6.M0(2131754383, null), false, true);
                ykaVar.Y(R.drawable.msg_delete, new aia(this, (byte) 9), nd6.M0(2131751523, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                ykaVar2 = ykaVar;
                ykaVar2.Y(R.drawable.menu_album_add, new aia(this, b5), nd6.M0(2131744432, null), false, true);
                ykaVar2.C();
            } else {
                ykaVar2 = ykaVar;
                r15 = 1;
            }
            h(ykaVar2);
            if (fh3.B(j)) {
                return r15;
            }
            if (Y1 != null && Y1.bot) {
                return r15;
            }
            ykaVar2.Y(R.drawable.msg_calendar2, new eia(this, i, r15), nd6.M0(2131752591, null), false, true);
            if (this.g1 == null || s0() || (N0 = ye7.t1(currentAccount).N0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                ykaVar3 = ykaVar;
            } else {
                ykaVar3 = ykaVar;
                ykaVar3.Y(R.drawable.msg_archive, new aia(this, b3), nd6.M0(2131747505, null), false, true);
            }
            ola[] olaVarArr = this.w1;
            if (!j0) {
                ola olaVar = olaVarArr[0];
                if (!olaVar.w || !olaVar.v) {
                    boolean[] zArr = olaVar.i;
                    if (zArr[0] && zArr[r15] && olaVar.l) {
                        return r15;
                    }
                }
            }
            ykaVar3.C();
            final a8 H6 = ykaVar3.H(nd6.M0(2131748375, null));
            final a8 H7 = ykaVar3.H(nd6.M0(2131748374, null));
            if (!j0) {
                byte b9 = olaVarArr[0].q;
                H6.setChecked((b9 == 0 || b9 == r15) ? r15 : false);
                byte b10 = olaVarArr[0].q;
                H7.setChecked((b10 == 0 || b10 == 2) ? r15 : false);
                H6.setOnClickListener(new View.OnClickListener(this) { // from class: gia
                    public final /* synthetic */ zla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b4;
                        final a8 a8Var6 = H7;
                        final a8 a8Var7 = H6;
                        final zla zlaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: iia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        zla zlaVar2 = zlaVar;
                                        switch (b13) {
                                            case 0:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                zlaVar2.x();
                                                break;
                                            default:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                zlaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: iia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        zla zlaVar2 = zlaVar;
                                        switch (b132) {
                                            case 0:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                zlaVar2.x();
                                                break;
                                            default:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                zlaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                H7.setOnClickListener(new View.OnClickListener(this) { // from class: gia
                    public final /* synthetic */ zla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r15;
                        final a8 a8Var6 = H6;
                        final a8 a8Var7 = H7;
                        final zla zlaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: iia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        zla zlaVar2 = zlaVar;
                                        switch (b132) {
                                            case 0:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                zlaVar2.x();
                                                break;
                                            default:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                zlaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: iia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        zla zlaVar2 = zlaVar;
                                        switch (b132) {
                                            case 0:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                zlaVar2.x();
                                                break;
                                            default:
                                                zlaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                zlaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r15;
            }
            final wla v1 = v1(i);
            if (v1 != null && (s8bVar = v1.s) != null) {
                H6.setChecked(s8bVar.n);
                H7.setChecked(v1.s.o);
            }
            final byte b11 = 0;
            H6.setOnClickListener(new View.OnClickListener(this) { // from class: fia
                public final /* synthetic */ zla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final wla wlaVar = v1;
                    final a8 a8Var6 = H7;
                    final a8 a8Var7 = H6;
                    zla zlaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 1;
                            zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: hia
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s8b s8bVar2;
                                    s8b s8bVar3;
                                    byte b14 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    wla wlaVar2 = wlaVar;
                                    switch (b14) {
                                        case 0:
                                            if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s8bVar2.n = z2;
                                                s8bVar2.o = z3;
                                                s8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s8bVar3.n = z4;
                                                s8bVar3.o = z5;
                                                s8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: hia
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s8b s8bVar2;
                                    s8b s8bVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    wla wlaVar2 = wlaVar;
                                    switch (b142) {
                                        case 0:
                                            if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s8bVar2.n = z2;
                                                s8bVar2.o = z3;
                                                s8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s8bVar3.n = z4;
                                                s8bVar3.o = z5;
                                                s8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            final byte b12 = 1;
            H7.setOnClickListener(new View.OnClickListener(this) { // from class: fia
                public final /* synthetic */ zla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final wla wlaVar = v1;
                    final a8 a8Var6 = H6;
                    final a8 a8Var7 = H7;
                    zla zlaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 1;
                            zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: hia
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s8b s8bVar2;
                                    s8b s8bVar3;
                                    byte b142 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    wla wlaVar2 = wlaVar;
                                    switch (b142) {
                                        case 0:
                                            if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s8bVar2.n = z2;
                                                s8bVar2.o = z3;
                                                s8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s8bVar3.n = z4;
                                                s8bVar3.o = z5;
                                                s8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            zlaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: hia
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s8b s8bVar2;
                                    s8b s8bVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    wla wlaVar2 = wlaVar;
                                    switch (b142) {
                                        case 0:
                                            if (wlaVar2 != null && (s8bVar2 = wlaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s8bVar2.n = z2;
                                                s8bVar2.o = z3;
                                                s8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wlaVar2 != null && (s8bVar3 = wlaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s8bVar3.n = z4;
                                                s8bVar3.o = z5;
                                                s8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return r15;
        }
        int itemsCount = wiaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().m4.A2.f()) {
            r11 = 0;
            wiaVar2 = wiaVar;
            b = 5;
            ykaVar.Y(R.drawable.msg_addbot, new aia(this, (byte) 3), nd6.M0(2131746412, null), false, true);
        } else {
            wiaVar2 = wiaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !wiaVar2.d()) {
            ykaVar.Y(R.drawable.tabs_reorder, new aia(this, (byte) 4), nd6.M0(2131746385, r11), false, true);
        }
        if (itemsCount > 0) {
            ykaVar.Y(R.drawable.msg_select, new aia(this, b), nd6.M0(wiaVar2.d() ? 2131746383 : 2131746384, r11), false, true);
        }
        if (!TextUtils.isEmpty(wiaVar2.getCurrentLang())) {
            ykaVar.Y(R.drawable.msg_delete, new aia(this, (byte) 6), nd6.a0(r11, r11, 2131746386, s6c.K0(wiaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        float f2 = 0.0f;
        if (ukaVar != null && ukaVar.F == 11) {
            f2 = 0.0f + f;
        }
        uka ukaVar2 = ukaVarArr[0];
        if (ukaVar2 != null && ukaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final void L(int i, u99 u99Var, boolean z) {
        zka zkaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((v66) u99Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    zkaVar = null;
                    break;
                } else {
                    if (K0 <= ((zka) arrayList.get(i2)).b) {
                        zkaVar = (zka) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (zkaVar == null) {
                zkaVar = (zka) b10.g(1, arrayList);
            }
            if (zkaVar != null) {
                v0(i, zkaVar.d, zkaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        s8b s8bVar;
        s8b s8bVar2;
        this.K1.a();
        jka jkaVar = this.f0;
        if (jkaVar != null && (s8bVar2 = jkaVar.s) != null && s8bVar2 != null) {
            s8bVar2.z(jkaVar.w);
        }
        via viaVar = this.h0;
        if (viaVar != null && (s8bVar = viaVar.s) != null && s8bVar != null) {
            s8bVar.z(viaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            xla xlaVar = ((yla) it.next()).c;
            s8b s8bVar3 = xlaVar.s;
            if (s8bVar3 != null && s8bVar3 != null) {
                s8bVar3.z(xlaVar.w);
            }
        }
    }

    public final void L1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        uka ukaVar = this.n0[1];
        boolean z = ukaVar != null && ukaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new z58((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(r53.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        uka[] ukaVarArr;
        uka ukaVar;
        int i;
        aa9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                ukaVarArr = this.n0;
                if (i2 >= ukaVarArr.length) {
                    ukaVar = null;
                    break;
                }
                ukaVar = ukaVarArr[i2];
                if (ukaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (ukaVar != null) {
                boolean j0 = j0(ukaVar.F);
                float f = this.q1;
                ola[] olaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            olaVarArr[0].g(false);
                        }
                        ukaVar.n.setVisibility(8);
                        ukaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new vja(this, ukaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new fr1(this, z, j0 ? 1 : 0, ukaVar));
                    ofFloat.setInterpolator(r53.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[j0 ? 1 : 0] = i3;
                if (!j0) {
                    rha.A(i3);
                } else if (W(ukaVar.F) >= 5) {
                    rha.E(this.t1);
                }
                for (int i4 = 0; i4 < ukaVarArr.length; i4++) {
                    uka ukaVar2 = ukaVarArr[i4];
                    if (ukaVar2 != null && ukaVar2.h != null && (((i = ukaVar2.F) == 0 || j0(i)) && (adapter = ukaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            olaVarArr[0].g(false);
                        }
                        ukaVarArr[i4].n.setVisibility(8);
                        ukaVarArr[i4].x.x1(iArr[j0 ? 1 : 0]);
                        ukaVarArr[i4].h.c0();
                        ukaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            hm.V3(ukaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (int i5 = 0; i5 < ukaVarArr.length; i5++) {
                    uka ukaVar3 = ukaVarArr[i5];
                    if (ukaVar3.F == this.s1) {
                        View m = ukaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        uka ukaVar4 = ukaVarArr[i5];
                        ukaVar4.x.g1(this.s, (-ukaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void M0(int i, View view, s67 s67Var, int i2) {
        String str;
        if (s67Var == null || this.r1) {
            return;
        }
        aja ajaVar = this.c0;
        if (ajaVar == null || !ajaVar.f) {
            int i3 = 0;
            i3 = 0;
            byte b = 1;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !p()) {
                    return;
                }
                char c = s67.B0(s67Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(s67Var.e1());
                    if (!s67Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(s67Var.e1(), s67Var);
                    if (!s67Var.s(null, false)) {
                        this.d1++;
                    }
                }
                J0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    l1(false);
                } else {
                    j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        r7Var2.setVisibility(i4);
                    }
                    M1();
                }
                this.e1 = false;
                if (view instanceof tha) {
                    ((tha) view).b(sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                } else if (view instanceof ema) {
                    ((ema) view).b(0, sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                } else if (view instanceof wha) {
                    ((wha) view).f(sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                } else if (view instanceof pha) {
                    ((pha) view).e(sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                } else if (view instanceof by2) {
                    ((by2) view).c(sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                } else if (view instanceof dma) {
                    ((dma) view).i(sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0, true);
                }
            } else {
                gja gjaVar = this.u1;
                ola[] olaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    ola olaVar = olaVarArr[i2];
                    int i5 = i - olaVar.m;
                    if (i5 >= 0 && i5 < olaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(olaVarArr[i2].a, i5, this.m1, this.f1, this.G, gjaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof pha) {
                        ((pha) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = olaVarArr[i2].a.indexOf(s67Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(te4.t(s67Var), 0, 0L, 0L, 0L, gjaVar);
                    } else {
                        PhotoViewer.r0().n1(olaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, gjaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof tha) {
                        tha thaVar = (tha) view;
                        TLRPC.Document F0 = s67Var.F0();
                        if (thaVar.H) {
                            if (s67Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = olaVarArr[i2].a.indexOf(s67Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(te4.t(s67Var), 0, 0L, 0L, 0L, gjaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(olaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, gjaVar);
                                    return;
                                }
                            }
                            hm.q2(s67Var, eVar.getParentActivity(), eVar);
                        } else if (thaVar.G) {
                            eVar.getFileLoader().f(F0);
                            thaVar.f(true);
                        } else {
                            s67 message = thaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().X(F0, message, 0, 0);
                            thaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = s67.n1(s67Var.k) != null ? s67.n1(s67Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var) == null) {
                                    eVar.createArticleViewer(false).L(s67Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                nw3.J0(eVar, s67Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((wha) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                } else if (j0(i2)) {
                    wla v1 = v1(i2);
                    s8b s8bVar = v1 != null ? v1.s : null;
                    if (s8bVar == null) {
                        return;
                    }
                    lfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = s67Var.e1();
                    i9b a = i9b.a(this.n0[0].h);
                    a.e = new eha(s8bVar, b);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = hm.L(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, s8bVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        s8b s8bVar;
        boolean l0 = l0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        if (l0) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (t0(getClosestTab())) {
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            SparseArray[] sparseArrayArr = this.c1;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            s67 s67Var = (s67) sparseArrayArr[0].valueAt(i);
            jka jkaVar = this.f0;
            if (jkaVar != null && (s8bVar = jkaVar.s) != null && !s8bVar.m(s67Var.e1())) {
                z = true;
                break;
            }
            i++;
        }
        if (r7Var2 != null) {
            r7Var2.setVisibility(z ? 0 : 8);
        }
        if (r7Var != null) {
            r7Var.setVisibility(z ? 8 : 0);
        }
    }

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (hm.O1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.D0.setTextSize(20);
            } else {
                this.D0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(s67 s67Var, View view, int i, boolean z) {
        aja ajaVar;
        final TL_stories.StoryItem storyItem;
        jka jkaVar;
        s8b s8bVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && s67Var != null && ((ajaVar = this.c0) == null || !ajaVar.f)) {
                hm.t1(eVar.getParentActivity().getCurrentFocus());
                byte b2 = 14;
                long j = this.m1;
                final byte b3 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = s67.B0(s67Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(s67Var.e1(), s67Var);
                    if (!s67Var.s(null, false)) {
                        this.d1++;
                    }
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    j1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.Q0;
                        if (i2 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i2);
                        hm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i2++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof tha) {
                        ((tha) view).b(true, true);
                    } else if (view instanceof ema) {
                        ((ema) view).b(i, true, true);
                    } else if (view instanceof wha) {
                        ((wha) view).f(true, true);
                    } else if (view instanceof pha) {
                        ((pha) view).e(true, true);
                    } else if (view instanceof by2) {
                        ((by2) view).c(true, true);
                    } else if (view instanceof dma) {
                        ((dma) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof dma) {
                    dma dmaVar = (dma) view;
                    dmaVar.k(dmaVar.r, dmaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = s67Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    bw5 J = bw5.J(eVar, view);
                    bw5 K = J.K();
                    K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(J, b), false);
                    K.j();
                    bw5.e(K, getStoriesController().A(j, true), hashSet, true, new cu9(this, storyItem2, J, b2), new kv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) J, (byte) 21));
                    J.b(R.drawable.menu_album_add, nd6.M0(2131744430, null), new b20(J, K, (byte) 10), false);
                    J.j();
                    J.b(R.drawable.msg_select, nd6.M0(2131744414, null), new yha((Object) this, (Object) s67Var, (Object) view, i, (byte) 1), false);
                    final byte b4 = 3;
                    if (t0) {
                        int s1 = s1(getClosestTab());
                        String v = getStoriesController().v(s1, j);
                        J.b(R.drawable.tabs_reorder, nd6.M0(2131744415, null), new eia(this, s1, (byte) 4), false);
                        storyItem = storyItem2;
                        J.b(R.drawable.msg_removefolder, nd6.M0(2131744416, null), new yha((Object) this, s1, (Object) storyItem, (Object) v, (byte) 2), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (jkaVar = this.f0) != null && (s8bVar = jkaVar.s) != null) {
                            if (s8bVar.m(storyItem.id)) {
                                J.b(R.drawable.chats_unpin, nd6.M0(2131744412, null), new Runnable(this) { // from class: mia
                                    public final /* synthetic */ zla b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        zla zlaVar = this.b;
                                        switch (b5) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                                String M0 = nd6.M0(2131751420, null);
                                                ie ieVar = alertDialog$Builder.a;
                                                ieVar.S = M0;
                                                ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                                alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                                ieVar.show();
                                                ieVar.h();
                                                break;
                                            case 1:
                                                zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                zlaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b5 = 2;
                                J.b(R.drawable.chats_pin, nd6.M0(2131744417, null), new Runnable(this) { // from class: mia
                                    public final /* synthetic */ zla b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        zla zlaVar = this.b;
                                        switch (b52) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                                String M0 = nd6.M0(2131751420, null);
                                                ie ieVar = alertDialog$Builder.a;
                                                ieVar.S = M0;
                                                ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                                alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                                ieVar.show();
                                                ieVar.h();
                                                break;
                                            case 1:
                                                zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                zlaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        J.b(R.drawable.msg_archive, nd6.M0(2131744422, null), new Runnable(this) { // from class: mia
                            public final /* synthetic */ zla b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                zla zlaVar = this.b;
                                switch (b52) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                        String M0 = nd6.M0(2131751420, null);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.S = M0;
                                        ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                        ieVar.show();
                                        ieVar.h();
                                        break;
                                    case 1:
                                        zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        zlaVar.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    J.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new Runnable(this) { // from class: mia
                        public final /* synthetic */ zla b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            zla zlaVar = this.b;
                            switch (b52) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zlaVar.I1, zlaVar.getContext());
                                    String M0 = nd6.M0(2131751420, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    ieVar.U = nd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new qia(zlaVar, storyItem3));
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 25));
                                    ieVar.show();
                                    ieVar.h();
                                    break;
                                case 1:
                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    zlaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    zlaVar.C0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    J.i = (byte) 3;
                    J.u = true;
                    J.v = true;
                    J.L = true;
                    J.M = (byte) 3;
                    Point point = hm.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    J.N = min;
                    J.O = (min << 2) / 3;
                    J.t = true;
                    J.V = true;
                    J.c0 = true;
                    J.a0();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.d(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.d(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void N1(boolean z) {
        int i;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ProfileTab profileTab;
        TLRPC.ProfileTab profileTab2;
        int i2;
        boolean s0;
        boolean z2;
        boolean z3;
        boolean z4;
        int selectedTab;
        int[] iArr;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        TLRPC.UserFull userFull2;
        TLRPC.ChatFull chatFull2;
        SparseArray sparseArray;
        Integer num;
        int i3;
        boolean z8;
        int i4;
        int size;
        int i5;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        xia xiaVar;
        char c;
        int i6;
        int i7;
        Object obj;
        boolean z9;
        int i8;
        int i9;
        boolean z10;
        int i10;
        int i11;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull3;
        TLRPC.UserFull userFull4;
        TL_bots.BotInfo botInfo;
        rla rlaVar;
        wja wjaVar = this.L0;
        if (wjaVar == null) {
            return;
        }
        boolean z11 = !this.G1.t() ? false : z;
        boolean z12 = (this.W == null || (rlaVar = this.x1) == null || !rlaVar.f) ? false : true;
        long j = this.m1;
        int i12 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.y1;
        if (i12 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().Y1(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i13 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.h1) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i14 = ((fh3.D(j) || fh3.y(j)) && !fh3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || s0())) && i0()) ? i : 0;
        xia xiaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (xiaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.U1 == wjaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == wjaVar.d(8) ? i18 + 1 : i18;
                if (z13 != wjaVar.d(13)) {
                    i2++;
                }
                if (q0() != wjaVar.d(8)) {
                    i2++;
                }
                if (z14 == wjaVar.d(14) || (xiaVar2 != null && z14 && this.T1 != xiaVar2.getLastEmojisHash())) {
                    i2++;
                }
                s0 = s0();
                int i19 = 14;
                mka mkaVar = this.d0;
                int[] iArr2 = this.a1;
                if (s0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (mkaVar.d == null ? i : false) == wjaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == wjaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == wjaVar.d(i9) ? i24 + 1 : i24;
                    if (fh3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == wjaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == wjaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == wjaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == wjaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == wjaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != wjaVar.d(10) ? i32 + 1 : i32;
                    z3 = h0() && !eVar.getMessagesController().G1().b && eVar.getMessagesController().G1().e();
                    z4 = z17;
                    if (z3 != wjaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != wjaVar.d(12)) {
                        i2++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i2 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new h7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(wjaVar.getTabsContainer(), transitionSet);
                        wjaVar.V = wjaVar.w;
                        wjaVar.W = wjaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = wjaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (q0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, nd6.M0(2131746330, null)));
                        wjaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, nd6.M0(2131746387, str)));
                    } else if ((fh3.D(j) || fh3.y(j)) && !fh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, nd6.M0(2131746422, null)));
                            wjaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, nd6.M0(2131746330, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, nd6.M0(2131746422, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = nd6.M0(2131746371, null);
                        HashMap hashMap = uw8.V;
                        vza vzaVar = xiaVar2.d;
                        Object obj2 = "";
                        if (vzaVar == null) {
                            xiaVar = xiaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = vzaVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(aec.t0), Long.valueOf(xiaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (vzaVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                xiaVar = xiaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    xiaVar = xiaVar2;
                                    if (arrayList3.size() >= 3 || i33 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((TL_stars.SavedStarGift) arrayList2.get(i33)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i33++;
                                    xiaVar2 = xiaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i34 = 0;
                                    while (i34 < arrayList3.size()) {
                                        TLRPC.Document document2 = (TLRPC.Document) arrayList3.get(i34);
                                        String str7 = "😀";
                                        if (document2 == null) {
                                            i7 = i34;
                                        } else {
                                            i7 = i34;
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) hm.V(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) hm.V(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new hn(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i34 = i7 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i6 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i6];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr)));
                                    this.T1 = xiaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = xiaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = xiaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, nd6.M0(2131746387, null)));
                    }
                    int i35 = 2131745109;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, nd6.M0(2131745603, null)));
                        } else {
                            str3 = null;
                        }
                        if (mkaVar.d != null) {
                            arrayList.add(new Pair(7, nd6.M0(2131749151, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && mkaVar.d == null) {
                                arrayList.add(new Pair(0, nd6.M0(2131745102, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, nd6.M0(2131745103, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, nd6.M0(2131745589, str4)));
                                    ye7.f1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, nd6.M0(2131745110, null)));
                                } else {
                                    str5 = null;
                                }
                                if (fh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, nd6.M0(2131745106, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, nd6.M0(2131745101, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, nd6.M0(2131745099, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, nd6.M0(2131745101, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, nd6.M0(2131745098, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, nd6.M0(2131745109, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, nd6.M0(2131745108, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, nd6.M0(i3 > 0 ? 2131745014 : 2131745010, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (fh3.B(j)) {
                        }
                        if (iArr[2] > 0) {
                        }
                        if (iArr[5] > 0) {
                        }
                        if (iArr[6] > 0) {
                        }
                        if (z4) {
                        }
                    }
                    if (wjaVar.o0) {
                        boolean m0 = m0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (Y(i36, m0) != null) {
                                Integer valueOf = Integer.valueOf(i36);
                                int i37 = 0;
                                while (true) {
                                    if (i37 >= arrayList.size()) {
                                        bool = Boolean.FALSE;
                                        break;
                                    } else {
                                        if (((Pair) arrayList.get(i37)).first == valueOf) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        i37++;
                                    }
                                }
                                if (!bool.booleanValue()) {
                                    Integer valueOf2 = Integer.valueOf(i36);
                                    if (i36 == 0) {
                                        M0 = nd6.M0(2131745102, null);
                                    } else if (i36 == 1) {
                                        M0 = nd6.M0(2131745110, null);
                                    } else if (i36 == 2) {
                                        M0 = nd6.M0(2131745098, null);
                                    } else if (i36 == 3) {
                                        M0 = nd6.M0(2131745106, null);
                                    } else if (i36 == 4) {
                                        M0 = nd6.M0(2131745101, null);
                                    } else if (i36 == 5) {
                                        M0 = nd6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = nd6.M0(2131746330, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = nd6.M0(2131746371, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745109;
                            i19 = 14;
                        }
                    }
                    if (profileTab != null) {
                        int Z = Z(profileTab);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == Z) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i4 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.V1 = ((Integer) ((Pair) arrayList.get(i4)).first).intValue();
                            }
                            size = arrayList.size();
                            i5 = 0;
                            while (i5 < size) {
                                Object obj3 = arrayList.get(i5);
                                i5++;
                                Pair pair2 = (Pair) obj3;
                                if (wjaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    wjaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i4 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i5 = 0;
                    while (i5 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.n0[0].F = selectedTab;
                }
                this.U1 = wjaVar.o0;
                wjaVar.c();
                S0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.U1 == wjaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == wjaVar.d(8)) {
        }
        if (z13 != wjaVar.d(13)) {
        }
        if (q0() != wjaVar.d(8)) {
        }
        if (z14 == wjaVar.d(14)) {
        }
        i2++;
        s0 = s0();
        int i192 = 14;
        mka mkaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (s0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.U1 = wjaVar.o0;
        wjaVar.c();
        S0();
        C();
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        wia wiaVar;
        if (!l0()) {
            return nd6.M0(2131752966, null);
        }
        if (z && (wiaVar = this.a0) != null) {
            return wiaVar.getBotPreviewsSubtitle();
        }
        jka jkaVar = this.f0;
        if (jkaVar == null || jkaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < jkaVar.s.i.size(); i3++) {
                s67 s67Var = (s67) jkaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = s67Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (s67.J4(messageMedia.document)) {
                        i2++;
                    } else if (s67Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return nd6.M0(2131752966, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(nd6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nd6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[0];
        if (ukaVar == null) {
            return null;
        }
        int i = ukaVar.F;
        this.s1 = i;
        boolean j0 = j0(i);
        int[] iArr = this.p1;
        int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], true);
        if (view != null && R == R(j0 ? 1 : 0, R, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[j0 ? 1 : 0] != R) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!j0) {
                rha.A(R);
            } else if (W(ukaVarArr[0].F) >= 5 || t0(ukaVarArr[0].F)) {
                rha.E(R);
            }
            l(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, true));
    }

    public final uka P(int i) {
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                return null;
            }
            uka ukaVar = ukaVarArr[i2];
            if (ukaVar != null && ukaVar.F == i) {
                return ukaVar;
            }
            i2++;
        }
    }

    public final void P0(float f) {
        uka[] ukaVarArr = this.n0;
        if (f != 1.0f || ukaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                ukaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() - (ukaVarArr[0].getMeasuredWidth() * f));
            } else {
                ukaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                ukaVarArr[1].setTranslationX((ukaVarArr[0].getMeasuredWidth() * f) - ukaVarArr[0].getMeasuredWidth());
            }
            T0(getTabProgress());
            float U = U(f);
            this.s0 = U;
            this.u0.setVisibility((U == 0.0f || !q() || k0()) ? 4 : 0);
            r7 r7Var = this.q0;
            if (r7Var == null || q()) {
                this.r0 = V(f);
                L1();
            } else {
                setSearchItemVisibility(s0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            G1(false);
            if (f == 1.0f) {
                uka ukaVar = ukaVarArr[0];
                ukaVarArr[0] = ukaVarArr[1];
                ukaVarArr[1] = ukaVar;
                ukaVar.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
                    setSearchItemVisibility(s0() ? 8 : 4);
                }
                this.A0 = (byte) 0;
                q1();
            }
        }
    }

    public final Boolean P1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[0];
        if (ukaVar == null) {
            return null;
        }
        if (this.n1 && j0(ukaVar.F)) {
            return null;
        }
        int i = ukaVarArr[0].F;
        this.s1 = i;
        boolean j0 = j0(i);
        int[] iArr = this.p1;
        int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], false);
        if (view2 != null && R == R(j0 ? 1 : 0, R, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[j0 ? 1 : 0] != R) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!j0) {
                rha.A(R);
            } else if (W(ukaVarArr[0].F) >= 5 || t0(ukaVarArr[0].F)) {
                rha.E(R);
            }
            l(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, false));
    }

    public final int R(int i, int i2, boolean z) {
        int i3 = i2 + (!z ? 1 : -1);
        if (i3 > 6) {
            i3 = !z ? 9 : 6;
        }
        return Utilities.j(i3, 9, (this.n1 && i == 1) ? 1 : 2);
    }

    public final int S(boolean z) {
        return this.b2 + this.f2 + (z ? hm.L(52.0f) : 0);
    }

    public void S0() {
        boolean z = s0() || k0();
        ula ulaVar = this.h0.x;
        if (ulaVar != null) {
            ulaVar.b(z && getClosestTab() == 9);
        }
        ula ulaVar2 = this.f0.x;
        if (ulaVar2 != null) {
            ulaVar2.b(z && getClosestTab() == 8);
        }
        for (yla ylaVar : this.m2.values()) {
            xla xlaVar = ylaVar.c;
            if (xlaVar.s != null) {
                xlaVar.x.b(z && getClosestTab() == ylaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            tja tjaVar = this.M0;
            r7Var.setSearchFieldHint(nd6.M0((tjaVar != null && tjaVar.a() && getSelectedTab() == 11) ? 2131745564 : 2131745532, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        return X(i) + hm.L(54.0f) + this.d2 + this.e2 + this.p2 + (i == 9 ? hm.L(64.0f) : 0);
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && f0(ukaVar.F)) {
            f2 = 0.0f + f;
        }
        uka ukaVar2 = ukaVarArr[0];
        return (ukaVar2 == null || !f0(ukaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(int i, long j, e eVar) {
        new c5a(eVar, j, this.p1[1], new rv7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && p0(ukaVar.F) && ukaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        uka ukaVar2 = ukaVarArr[0];
        return (ukaVar2 == null || !p0(ukaVar2.F) || ukaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(int i, long j, e eVar) {
        jk.s0(eVar, nd6.M0(2131751531, null), hm.S2(nd6.a0(null, null, 2131744420, getStoriesController().v(i, j))), nd6.M0(2131751531, null), true, new pc2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        wla v1;
        s8b s8bVar;
        if (!j0(i) || (v1 = v1(i)) == null || (s8bVar = v1.s) == null) {
            return 0;
        }
        return s8bVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        wqb resourceProvider = eVar.getResourceProvider();
        lg lgVar = new lg((Object) this, j, i, (byte) 6);
        Pattern pattern = jk.a;
        jk.O(context, eVar, nd6.M0(2131744407, null), nd6.M0(2131744406, null), nd6.M0(2131744405, null), v, 12, nd6.M0(2131745973, null), resourceProvider, lgVar);
    }

    public final int X(int i) {
        aja ajaVar = this.c0;
        return (int) ((ajaVar == null || !(t0(i) || i == 8)) ? 0.0f : ajaVar.getVisibilityFactor() * hm.L(40.0f));
    }

    public final void X0(int i, boolean z) {
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr[0].F == i) {
            return;
        }
        uka ukaVar = ukaVarArr[1];
        ukaVar.F = i;
        ukaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean D3 = hm.D3(str);
        e eVar = this.y1;
        if (D3) {
            jk.n0(eVar, str, true, true);
        } else {
            m11.u(eVar.getParentActivity(), str);
        }
    }

    public int Z0() {
        return -1;
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                break;
            }
            uka ukaVar = ukaVarArr[i2];
            if (ukaVar != null) {
                int i4 = ukaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = ukaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(ArrayList arrayList, boolean z) {
        jka jkaVar = this.f0;
        if (jkaVar == null || jkaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().m4.x2.f()) {
            b10.v(nd6.G(eVar.getMessagesController().m4.x2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        s8b s8bVar = jkaVar.s;
        int i = s8bVar.c;
        ArrayList arrayList2 = s8bVar.g;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        boolean z2 = true;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Integer num = (Integer) arrayList.get(size);
            num.getClass();
            if (z) {
                if (!arrayList3.contains(num)) {
                    arrayList3.add(0, num);
                }
            } else if (arrayList3.contains(num)) {
                arrayList3.remove(num);
            }
        }
        boolean z3 = arrayList3.size() > ye7.t1(i).m4.x2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i2) != arrayList3.get(i2)) {
                        z4 = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                s8bVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ye7.t1(i).k1(s8bVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new dg2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            b10.v(nd6.G(eVar.getMessagesController().m4.x2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            d41.b0(eVar).I(R.raw.ic_pin, hm.S2(nd6.G(arrayList.size(), "StoriesPinned", new Object[0])), nd6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            b10.v(nd6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Ci));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.Ai));
        hashSet.add(Integer.valueOf(brb.Bi));
        hashSet.add(Integer.valueOf(brb.K6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.sj));
        hashSet.add(Integer.valueOf(brb.zi));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.li));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.x7));
        hashSet.add(Integer.valueOf(brb.t7));
        hashSet.add(Integer.valueOf(brb.w7));
        hashSet.add(Integer.valueOf(brb.be));
        hashSet.add(Integer.valueOf(brb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                return f;
            }
            uka ukaVar = ukaVarArr[i2];
            if (ukaVar != null) {
                int i3 = ukaVar.F;
                if ((z && i == 8 && t0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(ukaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        uka ukaVar;
        wia wiaVar;
        int closestTab = getClosestTab();
        wja wjaVar = this.L0;
        int i = -1;
        int i2 = wjaVar.P.get(wjaVar.n + (z ? 1 : -1), -1);
        aja ajaVar = this.c0;
        if (ajaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                wlc wlcVar = ajaVar.b;
                i = wlcVar.c0.get(wlcVar.G + (z ? 1 : -1), -1);
            } else if (t0(i2) || i2 == 8) {
                i = ajaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i2 = 8;
            } else if (i > 0) {
                i2 = t1(i).a;
            }
        }
        if (i2 >= 0) {
            if (this.q0 == null || q()) {
                this.r0 = V(0.0f);
                K1(0.0f);
            } else {
                setSearchItemVisibility(s0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!p() || !this.F1 || (getClosestTab() != 8 && !t0(getClosestTab())))) {
                uka[] ukaVarArr = this.n0;
                uka ukaVar2 = ukaVarArr[0];
                if (ukaVar2 != null && ukaVar2.F == 13 && (wiaVar = this.a0) != null) {
                    ur0 ur0Var = wiaVar.n;
                    if (!z) {
                    }
                }
                uka ukaVar3 = ukaVarArr[0];
                xia xiaVar = this.b0;
                if (ukaVar3 != null && ukaVar3.F == 14 && xiaVar != null) {
                    ur0 ur0Var2 = xiaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (ukaVar = ukaVarArr[0]) == null || ukaVar.F != 13) && ((xiaVar == null || !xiaVar.g()) && (ajaVar == null || !ajaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    wjaVar.setEnabled(false);
                    uka ukaVar4 = ukaVarArr[1];
                    ukaVar4.F = i2;
                    ukaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth());
                    } else {
                        ukaVarArr[1].setTranslationX(-ukaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        wqb wqbVar = this.I1;
        return wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(aa9 aa9Var) {
        if (aa9Var instanceof tla) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (aa9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        ila ilaVar = this.Q;
        if (aa9Var == ilaVar) {
            ilaVar.r = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0375 A[EDGE_INSN: B:244:0x0375->B:245:0x0375 BREAK  A[LOOP:5: B:231:0x034d->B:243:0x0370], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0377  */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eja ejaVar;
        s67 s67Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        int i5;
        int size;
        int i6;
        boolean z3;
        gka gkaVar;
        eja ejaVar2;
        int i7;
        int i8;
        eja ejaVar3;
        int i9 = op7.V;
        t99 t99Var = this.R;
        t99 t99Var2 = this.P;
        nla nlaVar = this.M;
        t99 t99Var3 = this.O;
        t99 t99Var4 = this.N;
        e eVar = this.y1;
        ila ilaVar = this.Q;
        gka gkaVar2 = this.K;
        long j = this.m1;
        uka[] ukaVarArr = this.n0;
        ola[] olaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != olaVarArr[intValue3].p) {
                if (this.x1 == null || !olaVarArr[intValue3].a.isEmpty() || olaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    t99Var = gkaVar2;
                } else if (intValue3 == 1) {
                    t99Var = t99Var4;
                } else if (intValue3 == 2) {
                    t99Var = t99Var3;
                } else if (intValue3 == 3) {
                    t99Var = nlaVar;
                } else if (intValue3 == 4) {
                    t99Var = t99Var2;
                } else if (intValue3 != 5) {
                    t99Var = intValue3 == 15 ? ilaVar : null;
                }
                if (t99Var != null) {
                    for (int i10 = 0; i10 < ukaVarArr.length; i10++) {
                        uka ukaVar = ukaVarArr[i10];
                        if (ukaVar != null && (ejaVar2 = ukaVar.h) != null && ejaVar2.getAdapter() == t99Var) {
                            ukaVarArr[i10].h.E0();
                        }
                    }
                    t99Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = fh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                olaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                t99Var = gkaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                t99Var = t99Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                t99Var = t99Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                t99Var = nlaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                t99Var = t99Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                t99Var = ilaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                t99Var = null;
            }
            int size2 = olaVarArr[i7].a.size();
            if (t99Var != null) {
                i8 = t99Var.b();
                if (t99Var instanceof p99) {
                    ((p99) t99Var).L();
                }
            } else {
                i8 = 0;
            }
            olaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    s67 s67Var2 = (s67) arrayList.get(size3);
                    if (olaVarArr[i7].a(s67Var2, i11, r13, B)) {
                        sparseBooleanArray.put(s67Var2.e1(), r13);
                        ola olaVar = olaVarArr[i7];
                        int i12 = olaVar.m - r13;
                        olaVar.m = i12;
                        if (i12 < 0) {
                            olaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                olaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                ola olaVar2 = olaVarArr[i7];
                if (olaVar2.l) {
                    olaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    s67 s67Var3 = (s67) arrayList.get(i13);
                    if (olaVarArr[i7].a(s67Var3, i11, r12, B)) {
                        sparseBooleanArray.put(s67Var3.e1(), true);
                        ola olaVar3 = olaVarArr[i7];
                        int i14 = olaVar3.n - 1;
                        olaVar3.n = i14;
                        if (i14 < 0) {
                            olaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                ola olaVar4 = olaVarArr[i7];
                if (olaVar4.o && olaVar4.a.size() > 0) {
                    ola olaVar5 = olaVarArr[i7];
                    olaVar5.k = ((s67) olaVar5.a.get(0)).e1();
                }
                olaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                ola olaVar6 = olaVarArr[i7];
                if (olaVar6.i[i11]) {
                    int size4 = olaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += olaVarArr[i7].m;
                    }
                    olaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                ola olaVar7 = olaVarArr[i7];
                if (olaVar7.i[i11] && this.f1 != 0) {
                    olaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, olaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), olaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (t99Var != null) {
                eja ejaVar4 = null;
                for (int i16 = 0; i16 < ukaVarArr.length; i16++) {
                    uka ukaVar2 = ukaVarArr[i16];
                    if (ukaVar2 != null && (ejaVar3 = ukaVar2.h) != null && ejaVar3.getAdapter() == t99Var) {
                        eja ejaVar5 = ukaVarArr[i16].h;
                        ejaVar5.E0();
                        ejaVar4 = ejaVar5;
                    }
                }
                int b = t99Var.b();
                if (t99Var != gkaVar2) {
                    try {
                        t99Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (gkaVar2.b() == i8) {
                    hm.V3(ejaVar4);
                } else {
                    gkaVar2.f();
                }
                if (!olaVarArr[i15].a.isEmpty() || olaVarArr[i15].g) {
                    if (ejaVar4 != null && (t99Var == gkaVar2 || b >= i8)) {
                        i(ejaVar4, i8, sparseBooleanArray);
                    }
                } else if (ejaVar4 != null) {
                    i(ejaVar4, i8, sparseBooleanArray);
                }
                if (ejaVar4 != null && !olaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (ukaVarArr[i17].F == 0) {
                                ((v66) ejaVar4.getLayoutManager()).g1(gkaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            ola olaVar8 = olaVarArr[i15];
            if (olaVar8.o) {
                if (olaVar8.a.size() == 0) {
                    H0(i15);
                } else {
                    olaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == op7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat N0 = fh3.y(j) ? eVar.getMessagesController().N0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (de2.T(N0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        gkaVar = gkaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < olaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (olaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        gkaVar2 = gkaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (gkaVar != null) {
                            gkaVar.f();
                        }
                        if (t99Var4 != null) {
                            t99Var4.f();
                        }
                        if (t99Var3 != null) {
                            t99Var3.f();
                        }
                        if (nlaVar != null) {
                            nlaVar.X(false);
                        }
                        if (t99Var2 != null) {
                            t99Var2.f();
                        }
                        if (ilaVar != null) {
                            ilaVar.f();
                        }
                        if (t99Var != null) {
                            t99Var.f();
                        }
                        if (i18 == 0 || i18 == 1 || i18 == 2 || i18 == 4) {
                            G0(true);
                        }
                    }
                    P(i18);
                    return;
                }
                if (longValue2 != N0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList22 = (ArrayList) objArr[0];
            size = arrayList22.size();
            int i182 = -1;
            i6 = 0;
            z3 = false;
            while (true) {
                gkaVar = gkaVar2;
                if (i6 < size) {
                }
                i6++;
                gkaVar2 = gkaVar;
            }
            if (z3) {
            }
            P(i182);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList4 = (ArrayList) objArr[1];
            boolean B2 = fh3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                s67 s67Var4 = (s67) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (s67.n1(s67Var4.k) == null || s67Var4.l5()) {
                    i4 = i20;
                } else {
                    int h0 = iu6.h0(s67Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    ola olaVar9 = olaVarArr[h0];
                    if (olaVar9.l) {
                        z = z4;
                        if (olaVar9.a(s67Var4, s67.B0(s67Var4.k) == j ? 0 : 1, true, B2)) {
                            this.a1[h0] = 1;
                            z2 = true;
                            i20 = i4 + 1;
                            z4 = z2;
                            arrayList4 = arrayList5;
                        }
                        z2 = z;
                        i20 = i4 + 1;
                        z4 = z2;
                        arrayList4 = arrayList5;
                    }
                }
                z = z4;
                z2 = z;
                i20 = i4 + 1;
                z4 = z2;
                arrayList4 = arrayList5;
            }
            boolean z5 = z4;
            boolean z6 = true;
            if (z5) {
                this.e1 = true;
                int i21 = 0;
                while (i21 < ukaVarArr.length) {
                    int i22 = ukaVarArr[i21].F;
                    t99 t99Var5 = i22 == 0 ? gkaVar2 : i22 == z6 ? t99Var4 : i22 == 2 ? t99Var3 : i22 == 3 ? nlaVar : i22 == 4 ? t99Var2 : i22 == 5 ? t99Var : i22 == 15 ? ilaVar : null;
                    if (t99Var5 != null) {
                        t99Var5.b();
                        gkaVar2.f();
                        t99Var4.f();
                        t99Var3.f();
                        nlaVar.X(false);
                        t99Var2.f();
                        ilaVar.f();
                        t99Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                N1(z6);
                return;
            }
            return;
        }
        if (i == op7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (ola olaVar10 : olaVarArr) {
                    olaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = op7.h2;
        int i25 = op7.f2;
        int i26 = op7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((s67) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < ukaVarArr.length; i27++) {
                        int childCount = ukaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = ukaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof pha) {
                                pha phaVar = (pha) childAt;
                                if (phaVar.getMessage() != null) {
                                    phaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < ukaVarArr.length; i29++) {
                uka ukaVar3 = ukaVarArr[i29];
                if (ukaVar3 != null && (ejaVar = ukaVar3.h) != null) {
                    int childCount2 = ejaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = ukaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof pha) {
                            pha phaVar2 = (pha) childAt2;
                            if (phaVar2.getMessage() != null) {
                                phaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == op7.A5) {
            s8b s8bVar = (s8b) objArr[0];
            jka jkaVar = this.f0;
            if (jkaVar == null || s8bVar != jkaVar.s) {
                via viaVar = this.h0;
                if (viaVar == null || s8bVar != viaVar.s) {
                    Iterator it = this.m2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        yla ylaVar = (yla) it.next();
                        if (ylaVar.c.s == s8bVar) {
                            i3 = ylaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            uka P = P(i3);
            if (P != null) {
                if (P.b != (s8bVar.g() > 0)) {
                    P.b = s8bVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                hm.p2(P.h);
                if (P.h.getLayoutManager() instanceof v66) {
                    u99 u99Var = P.h;
                    z(P, u99Var, (v66) u99Var.getLayoutManager());
                }
            }
            oka okaVar = this.G1;
            if (okaVar != null) {
                okaVar.V();
                return;
            }
            return;
        }
        if (i == op7.y5) {
            for (uka ukaVar4 : ukaVarArr) {
                if (ukaVar4 != null && ukaVar4.h != null && j0(ukaVar4.F)) {
                    if (!l0() || ukaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < ukaVar4.h.getChildCount(); i31++) {
                            View childAt3 = ukaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof dma) {
                                dma dmaVar = (dma) childAt3;
                                io ioVar = dmaVar.O;
                                if (!dmaVar.e0 || (s67Var = dmaVar.n) == null || (storyItem = s67Var.l) == null || (storyViews = storyItem.views) == null) {
                                    dmaVar.M = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    dmaVar.M = i32 > 0;
                                    ioVar.t(hm.o0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        hm.p2(ukaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == op7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = op7.h3;
        kla klaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                klaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == op7.r) {
            klaVar.F(true);
            return;
        }
        if (i == op7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == op7.Y3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                mka mkaVar = this.d0;
                if (mkaVar != null) {
                    TLRPC.ChatFull chatFull = mkaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < mkaVar.d.participants.participants.size(); i34++) {
                            mkaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (uka ukaVar5 : ukaVarArr) {
                        if (ukaVar5.F == 7) {
                            hm.V3(ukaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < ukaVarArr.length; i35++) {
                if (ukaVarArr[i35].h.getAdapter() == ilaVar) {
                    eja ejaVar6 = ukaVarArr[i35].h;
                    ArrayList arrayList6 = ilaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        s67 s67Var5 = (s67) arrayList6.get(i36);
                        if (s67Var5 != null && s67Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = s67Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                s67.c6(tL_messageMediaPoll, pollResults);
                                ilaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wja wjaVar = this.L0;
        if (wjaVar != null) {
            canvas.save();
            canvas.translate(wjaVar.getX(), wjaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        sja sjaVar = this.U0;
        if (sjaVar != null) {
            int i = sjaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(sjaVar.getX(), sjaVar.getY());
                sjaVar.setDrawOverlay(true);
                sjaVar.draw(canvas);
                sjaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof uka) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.U0 || this.S0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        uka[] ukaVarArr = this.n0;
        float top = ukaVarArr[0].getTop();
        aja ajaVar = this.c0;
        if (ajaVar != null && ((i = ukaVarArr[0].F) == 8 || t0(i))) {
            top -= ajaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + hm.L(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e(View view) {
        uka[] ukaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(ukaVarArr[0]), indexOfChild(ukaVarArr[1])) + 1, dve.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        s67 s67Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                sparseArrayArr = this.c1;
                if (i2 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i2)));
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (s67Var = (s67) sparseArrayArr[i].get(num.intValue())) != null && (message = s67Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public final void e1() {
        int i;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                return;
            }
            eja ejaVar = ukaVarArr[i2].h;
            if (ejaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < ejaVar.getChildCount(); i5++) {
                    View childAt = ejaVar.getChildAt(i5);
                    if (childAt instanceof dma) {
                        dma dmaVar = (dma) childAt;
                        int messageId = dmaVar.getMessageId();
                        i4 = dmaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof tha) {
                        tha thaVar = (tha) childAt;
                        int e1 = thaVar.getMessage().e1();
                        i4 = thaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof pha) {
                        pha phaVar = (pha) childAt;
                        i3 = phaVar.getMessage().e1();
                        i4 = phaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = ukaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        wla v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((s67) v1.s.i.get(i8)).e1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        ola[] olaVarArr = this.w1;
                        if (i6 < olaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= olaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((s67) olaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = olaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((v66) ejaVar.getLayoutManager()).g1(i, (-ukaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            uka ukaVar = ukaVarArr[i2];
                            ukaVar.r.g1(i, (-ukaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final SpannableStringBuilder f() {
        if (this.a2 == null) {
            this.a2 = new SpannableStringBuilder();
            boolean l0 = l0();
            SpannableStringBuilder spannableStringBuilder = this.a2;
            if (l0) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131746397, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new do2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131744434, null));
            }
        }
        return this.a2;
    }

    public final boolean f0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || t0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.b0 != null;
    }

    public final void f1(int i) {
        wja wjaVar;
        if (this.P1 || (wjaVar = this.L0) == null) {
            return;
        }
        wjaVar.g(null, i, wjaVar.Q.get(i));
    }

    public final void g(yka ykaVar, e eVar, long j, int i) {
        String p = j > 0 ? nec.p(ye7.t1(eVar.getCurrentAccount()).Y1(Long.valueOf(j))) : de2.K(ye7.t1(eVar.getCurrentAccount()).N0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ow6.u(sb, ye7.t1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        ykaVar.Y(R.drawable.media_share, new cu9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 13), nd6.M0(2131744413, null), false, true);
    }

    public final void g0() {
        hm.r(this.P0);
        dm1 dm1Var = this.N0;
        if (dm1Var.getTag() == null) {
            return;
        }
        dm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(dm1Var, (Property<dm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(dm1Var, (Property<dm1, Float>) View.TRANSLATION_Y, (-hm.L(48.0f)) + this.R0));
        this.O0.setInterpolator(r53.g);
        this.O0.addListener(new zja(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        wja wjaVar = this.L0;
        if (wjaVar != null) {
            wjaVar.i(f, t0(i) ? 8 : i);
        }
        aja ajaVar = this.c0;
        if (ajaVar != null) {
            wlc wlcVar = ajaVar.b;
            if (t0(i)) {
                wlcVar.g(f, s1(i));
            } else if (i == 8) {
                wlcVar.g(f, 0);
            }
        }
    }

    public SparseArray<s67> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        uka ukaVar;
        uka ukaVar2;
        s8b s8bVar;
        s8b s8bVar2;
        float f = 1.0f;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (ukaVar2 = ukaVarArr[1]) != null && ukaVar.w != null && ukaVar2.w != null) {
            int i = ukaVar.F;
            int i2 = ukaVar2.F;
            boolean z = t0(i) || i == 8;
            boolean z2 = t0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - ukaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - ukaVarArr[1].w.getVisibilityFactor();
                wla v1 = v1(ukaVarArr[0].F);
                if (i == 8 || (v1 != null && (s8bVar2 = v1.s) != null && s8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                wla v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (s8bVar = v12.s) == null || s8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return hm.R1(visibilityFactor, f, Math.abs(ukaVarArr[0].getTranslationX() / ukaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        uka[] ukaVarArr = this.n0;
        uka ukaVar = ukaVarArr[1];
        if (ukaVar != null && ukaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return ukaVarArr[1].F;
            }
            if (Math.abs(ukaVarArr[1].getTranslationX()) < ukaVarArr[1].getMeasuredWidth() / 2.0f) {
                return ukaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public u99 getCurrentListView() {
        hka hkaVar;
        uka ukaVar = this.n0[0];
        int i = ukaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (hkaVar = this.W) == null) ? ukaVar.h : hkaVar.a.A0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.w1[0].q;
    }

    public TextView getSaveItem() {
        return this.t0;
    }

    public r7 getSearchItem() {
        return this.q0;
    }

    public t49 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        aja ajaVar = this.c0;
        if (ajaVar != null && currentTabId == 8) {
            int currentAlbumId = ajaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return t1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return f;
            }
            uka ukaVar = ukaVarArr[i];
            if (ukaVar != null) {
                f = ((1.0f - Math.abs(ukaVar.getTranslationX() / getWidth())) * ukaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.z6));
        int i = brb.z8;
        arrayList.add(new csb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new csb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new csb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = brb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new csb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bsb) null, i2));
        arrayList.add(new csb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bsb) null, brb.xi));
        wja wjaVar = this.L0;
        arrayList.add(new csb(wjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.wi));
        arrayList.add(new csb(wjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.vi));
        arrayList.add(new csb(wjaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.yi));
        sja sjaVar = this.U0;
        if (sjaVar != null) {
            arrayList.add(new csb(sjaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.v7));
            arrayList.add(new csb(sjaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.u7));
            arrayList.add(new csb(sjaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.y7));
            arrayList.add(new csb(sjaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.A7));
        }
        final int i3 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i3 >= ukaVarArr.length) {
                return arrayList;
            }
            bsb bsbVar = new bsb() { // from class: lia
                @Override // bsb
                public final void b() {
                    uka[] ukaVarArr2 = zla.this.n0;
                    int i4 = i3;
                    eja ejaVar = ukaVarArr2[i4].h;
                    if (ejaVar != null) {
                        int childCount = ejaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = ukaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof ema) {
                                ema emaVar = (ema) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    emaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof rx8) {
                                ((rx8) childAt).C(0);
                            } else if (childAt instanceof xdc) {
                                ((xdc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // bsb
                public final void a(float f) {
                }
            };
            arrayList.add(new csb(ukaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
            arrayList.add(new csb(ukaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
            int i4 = brb.h6;
            arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i4));
            arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{xdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bsbVar, brb.n6));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.O7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.P7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.Q7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.R7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.S7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.T7));
            arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bsbVar, brb.U7));
            int i5 = brb.i7;
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_13, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
            int i6 = brb.k7;
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_14, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
            arrayList.add(new csb(ukaVarArr[i3].h, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
            arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i4));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_13, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_14, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_13, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_14, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i6));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_13, new Class[]{ema.class}, (Paint) null, (Drawable[]) null, bsbVar, i5));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_14, new Class[]{ema.class}, (Paint) null, (Drawable[]) null, bsbVar, i6));
            arrayList.add(new csb(ukaVarArr[i3].h, 0, new Class[]{by2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bsb) null, brb.Ci));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_13, new Class[]{by2.class}, (Paint) null, (Drawable[]) null, bsbVar, i5));
            arrayList.add(new csb(ukaVarArr[i3].h, TLObject.FLAG_14, new Class[]{by2.class}, (Paint) null, (Drawable[]) null, bsbVar, i6));
            arrayList.add(new csb(ukaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (bsb) null, brb.b7));
            arrayList.add(new csb(ukaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
            arrayList.add(new csb(ukaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(yka ykaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = ykaVar.Y(R.drawable.msg_zoomin, new Runnable(this) { // from class: jia
            public final /* synthetic */ zla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                zla zlaVar = this.b;
                switch (b2) {
                    case 0:
                        zlaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        zlaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, nd6.M0(2131748372, null), false, false);
        final byte b2 = 1;
        viewArr[1] = ykaVar.Y(R.drawable.msg_zoomout, new Runnable(this) { // from class: jia
            public final /* synthetic */ zla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                zla zlaVar = this.b;
                switch (b22) {
                    case 0:
                        zlaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        zlaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, nd6.M0(2131748371, null), false, false);
        View view = viewArr[0];
        if (view != null) {
            view.setEnabled(s());
            viewArr[0].setAlpha(s() ? 1.0f : 0.5f);
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            view2.setEnabled(t());
            viewArr[1].setAlpha(t() ? 1.0f : 0.5f);
        }
    }

    public boolean h0() {
        return false;
    }

    public final void h1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                if (this.G == 0) {
                    mka mkaVar = this.d0;
                    mkaVar.d = chatFull;
                    mkaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < ukaVarArr.length; i2++) {
                    uka ukaVar = ukaVarArr[i2];
                    if (ukaVar.F == 7 && ukaVar.h.getAdapter() != null) {
                        hm.p2(ukaVarArr[i2].h);
                    }
                }
                return;
            }
            uka ukaVar2 = ukaVarArr[i];
            if (ukaVar2.F == 7 && ukaVar2.h.getAdapter() != null && ukaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().P1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(eja ejaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ejaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ejaVar.getChildAt(i2);
            if (childAt instanceof xl4) {
                view = childAt;
            }
        }
        if (view != null) {
            ejaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new bka(this, ejaVar, sparseBooleanArray, (xl4) view, i));
    }

    public boolean i0() {
        return !(this instanceof kg5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            if (xiaVar.M != i2 || xiaVar.N != i3) {
                xiaVar.M = i2;
                xiaVar.N = i3;
                xiaVar.setClipChildren(i2 == 0 && i3 == 0);
                xiaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                xiaVar.n();
            }
            F1();
        }
        for (uka ukaVar : this.n0) {
            if (ukaVar != null) {
                ukaVar.setClipChildren(false);
                H1(ukaVar);
                setPageOverscan(ukaVar.h);
                setPageOverscan(ukaVar.n);
                int paddingTop = ukaVar.h.getPaddingTop();
                eja ejaVar = ukaVar.h;
                int paddingLeft = ejaVar.getPaddingLeft();
                eja ejaVar2 = ukaVar.h;
                int T = T(ukaVar.F);
                ejaVar2.h3 = T;
                int paddingRight = ukaVar.h.getPaddingRight();
                eja ejaVar3 = ukaVar.h;
                int S = S(s0());
                ejaVar3.i3 = S;
                ejaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - ukaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    hm.J(ukaVar.h, new dia(ukaVar, paddingTop2, b));
                }
                ukaVar.w.setPadding(0, i, 0, i4);
                hka hkaVar = this.W;
                if (hkaVar != null && hkaVar.getParent() == ukaVar) {
                    k1(hm.L(56.0f) + i, hkaVar);
                }
                wia wiaVar = this.a0;
                if (wiaVar != null && wiaVar.getParent() == ukaVar) {
                    k1(i, wiaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        t49 t49Var = this.v0;
        if (t49Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || t49Var.getAnimatedDrawable().b0 >= 20) {
            t49Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            t49Var.getAnimatedDrawable().K(0);
        }
        t49Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        eoa eoaVar = this.I;
        if (eoaVar != null) {
            eoaVar.I(i, z);
        }
    }

    @Override // tg3
    public final void k(xg3 xg3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().P1().J(xg3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        lfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = xg3Var.getDialogId();
        i9b a = i9b.a((u99) xg3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? hm.L(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void l(int i) {
        int i2;
        uka P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.E0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            tka tkaVar = P.n;
            if (j0) {
                tkaVar.setAdapter(w1(this.s1));
            } else {
                tkaVar.setAdapter(this.L);
            }
            tka tkaVar2 = P.n;
            int paddingLeft = tkaVar2.getPaddingLeft();
            tka tkaVar3 = P.n;
            int T = T(P.F);
            tkaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            tka tkaVar4 = P.n;
            int S = S(s0());
            tkaVar4.i3 = S;
            tkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                uka[] ukaVarArr = this.n0;
                if (i3 >= ukaVarArr.length) {
                    break;
                }
                uka ukaVar = ukaVarArr[i3];
                if (ukaVar != null && ((i2 = ukaVar.F) == 0 || j0(i2))) {
                    hm.V3(ukaVarArr[i3].h);
                }
                i3++;
            }
            byte b = 1;
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            e1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new vja(this, P, b));
            ofFloat.addListener(new lx0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(r53.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User Y1;
        long j = this.m1;
        return j > 0 && (Y1 = ye7.t1(this.y1.getCurrentAccount()).Y1(Long.valueOf(j))) != null && Y1.bot;
    }

    public void l1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            eoa eoaVar = this.I;
            if (eoaVar != null) {
                if (z) {
                    M1();
                    eoaVar.M();
                } else {
                    eoaVar.y();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.R1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.R1.setDuration(180L);
            this.R1.addListener(new b4a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override // tg3
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return de2.V(eVar.getMessagesController().N0(Long.valueOf(this.g1.id)));
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((hm.L(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(hm.L(52.0f) + i + i2, this.N0);
        k1(hm.L(4.0f) + i + i2, this.M0);
        k1(hm.L(48.0f) + i + i2, this.c0);
        if (this.l2 != i2) {
            this.l2 = i2;
            Runnable runnable = this.k2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return false;
            }
            uka ukaVar = ukaVarArr[i];
            if (ukaVar != null) {
                eja ejaVar = ukaVar.h;
                if (ejaVar != null && ejaVar.e0()) {
                    return true;
                }
                tka tkaVar = ukaVarArr[i].n;
                if (tkaVar != null && tkaVar.e0()) {
                    return true;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(int i, boolean z) {
        int i2;
        uka P;
        zka zkaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && j0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        ola[] olaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = olaVarArr[0].e;
            int K0 = P.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        zkaVar = null;
                        break;
                    } else {
                        if (K0 <= ((zka) arrayList.get(i3)).b) {
                            zkaVar = (zka) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (zkaVar == null) {
                    zkaVar = (zka) b10.g(1, arrayList);
                }
                if (zkaVar != null) {
                    i2 = zkaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    m91 m91Var = new m91(olaVarArr[0].q, i2, bundle);
                    m91Var.N = new e29(this, (byte) 10);
                    this.y1.presentFragment(m91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        m91 m91Var2 = new m91(olaVarArr[0].q, i2, bundle);
        m91Var2.N = new e29(this, (byte) 10);
        this.y1.presentFragment(m91Var2);
    }

    public final boolean o0() {
        xia xiaVar = this.b0;
        if (xiaVar != null && xiaVar.g()) {
            return true;
        }
        aja ajaVar = this.c0;
        return ajaVar != null && ajaVar.f;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        aja ajaVar = this.c0;
        if (s1 != i) {
            if (ajaVar != null) {
                ajaVar.b.e(i, ajaVar.d.i(i));
                return;
            }
            return;
        }
        ajaVar.setReorderingAlbums(true);
        yla t1 = t1(i);
        uka P = P(t1.a);
        if (P == null) {
            return;
        }
        eja ejaVar = P.h;
        for (int i2 = 0; i2 < ejaVar.getChildCount(); i2++) {
            View childAt = ejaVar.getChildAt(i2);
            if (childAt instanceof dma) {
                ((dma) childAt).l(true, true);
            }
        }
        xla xlaVar = t1.c;
        if (xlaVar != null && !xlaVar.y) {
            xlaVar.y = true;
        }
        G1(true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return;
            }
            eja ejaVar = ukaVarArr[i].h;
            if (ejaVar != null) {
                ejaVar.getViewTreeObserver().addOnPreDrawListener(new cka(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.L0.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zla zlaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        oka okaVar = this.G1;
        int height = okaVar.d() != null ? okaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                zlaVar = this;
                i3 = i;
            } else if (childAt instanceof uka) {
                zlaVar = this;
                i3 = i;
                zlaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                eja ejaVar = ((uka) childAt).h;
                ejaVar.setPadding(0, ejaVar.f3, 0, ejaVar.g3);
            } else {
                zlaVar = this;
                i3 = i;
                i4 = i2;
                zlaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = zlaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = zlaVar;
            i = i3;
            i2 = i4;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ei5 ei5Var = this.H1;
                    if (ei5Var != null) {
                        ei5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= hm.L(90.0f) + this.d2) {
                        this.z1 = motionEvent.getPointerId(0);
                        this.B1 = true;
                        this.C1 = (int) motionEvent.getX();
                        this.D1 = (int) motionEvent.getY();
                        this.E1.clear();
                        return this.A1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.z1) {
                    int x = (int) (motionEvent.getX() - this.C1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.D1);
                    boolean z = this.A1;
                    uka[] ukaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!b1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            ukaVarArr[0].setTranslationX(0.0f);
                            ukaVarArr[1].setTranslationX(this.k1 ? ukaVarArr[0].getMeasuredWidth() : -ukaVarArr[0].getMeasuredWidth());
                            g1(0.0f, ukaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= hm.Z0(true, 0.3f) && Math.abs(x) > abs) {
                            b1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        ukaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            ukaVarArr[1].setTranslationX(x - ukaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / ukaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.r0 = V(abs2);
                            K1(abs2);
                            float U = U(abs2);
                            this.s0 = U;
                            this.u0.setVisibility((U == 0.0f || !q() || k0()) ? 4 : 0);
                        } else {
                            this.r0 = 0.0f;
                        }
                        G1(false);
                        g1(abs2, ukaVarArr[1].F);
                        T0(getTabProgress());
                        S0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    r1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean l0 = l0();
        long j = this.m1;
        e eVar = this.y1;
        if (l0) {
            TLRPC.User Y1 = ye7.t1(eVar.getCurrentAccount()).Y1(Long.valueOf(j));
            return Y1 != null && Y1.bot && Y1.bot_can_edit;
        }
        if (s0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().P1().g(j);
    }

    public final boolean p0(int i) {
        return i == 7 ? this.G1.Y() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(boolean z) {
        uka[] ukaVarArr;
        uka ukaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                ukaVar = null;
                break;
            }
            int i2 = ukaVarArr[i].F;
            if (i2 == 0 || j0(i2)) {
                break;
            } else {
                i++;
            }
        }
        ukaVar = ukaVarArr[i];
        if (ukaVar != null) {
            int i3 = ukaVar.F;
            this.s1 = i3;
            boolean j0 = j0(i3);
            int[] iArr = this.p1;
            int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
            this.t1 = R;
            if (R != iArr[j0 ? 1 : 0]) {
                if (this.n1 && j0(this.s1)) {
                    return;
                }
                ukaVar.n.setVisibility(0);
                boolean j02 = j0(this.s1);
                tka tkaVar = ukaVar.n;
                if (j02) {
                    tkaVar.setAdapter(w1(this.s1));
                } else {
                    tkaVar.setAdapter(this.L);
                }
                tka tkaVar2 = ukaVar.n;
                tkaVar2.setPadding(tkaVar2.getPaddingLeft(), T(this.s1), ukaVar.n.getPaddingRight(), S(s0()));
                ukaVar.r.x1(R);
                ukaVar.n.c0();
                ukaVar.r.O = new uja(this, ukaVar, objArr == true ? 1 : 0);
                hm.V3(ukaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (uka ukaVar2 : ukaVarArr) {
                    if (ukaVar2.F == this.s1) {
                        ukaVar2.r.g1(this.s, this.w - ukaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof kg5);
    }

    public boolean q0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return;
            }
            int childCount = ukaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ukaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof by2) {
                    ImageReceiver photoImage = ((by2) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
            i++;
        }
    }

    public boolean r0() {
        return false;
    }

    public final void r1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.E1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.V0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.E1.getXVelocity();
                f2 = this.E1.getYVelocity();
                if (!this.A1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    b1(motionEvent, f < 0.0f);
                }
            }
            if (this.A1) {
                uka[] ukaVarArr = this.n0;
                float x = ukaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) ukaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new o69(this, (byte) 29));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], (Property<uka, Float>) property, 0.0f), ObjectAnimator.ofFloat(ukaVarArr[1], (Property<uka, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], (Property<uka, Float>) property, 0.0f), ObjectAnimator.ofFloat(ukaVarArr[1], (Property<uka, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = ukaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], (Property<uka, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(ukaVarArr[1], (Property<uka, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ukaVarArr[0], (Property<uka, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(ukaVarArr[1], (Property<uka, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(op7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(I / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new zja(this, b));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                S0();
            } else {
                this.B1 = false;
                setHeaderEnabled(true);
                this.L0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.E1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.E1 = null;
            }
        }
    }

    public final boolean s() {
        uka ukaVar;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null) {
            boolean j0 = j0(ukaVar.F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean s0() {
        return false;
    }

    public final int s1(int i) {
        yla u1 = u1(i);
        if (u1 == null) {
            return -1;
        }
        return u1.b;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.g1;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.g1 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.f1 == 0) {
                this.f1 = -j;
                int i = 0;
                while (true) {
                    ola[] olaVarArr = this.w1;
                    if (i >= olaVarArr.length) {
                        break;
                    }
                    if (olaVarArr[i].b[1].size() == 0) {
                        ola olaVar = olaVarArr[i];
                        olaVar.j[1] = this.g1.migrated_from_max_id;
                        olaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        wja wjaVar = this.L0;
        if (wjaVar != null) {
            wjaVar.setInitialTabId(k0() ? 9 : 8);
        }
        N1(true);
        z1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        N1(true);
        y();
    }

    public void setForwardRestrictedHint(ei5 ei5Var) {
        this.H1 = ei5Var;
    }

    public void setMergeDialogId(long j) {
        this.f1 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.a1;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        N1(true);
        y();
        if (iArr2[0] >= 0) {
            G0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.O1 = i2;
        int i5 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i5 >= ukaVarArr.length) {
                break;
            }
            ukaVarArr[i5].setTranslationY(this.O1);
            i5++;
        }
        el3 el3Var = this.S0;
        if (el3Var == null) {
            sja sjaVar = this.U0;
            if (sjaVar != null) {
                sjaVar.setTranslationY(hm.L(48.0f) + i2);
            }
        } else if (el3Var != null) {
            el3Var.setTranslationY(this.O1);
        }
        this.R0 = i2;
        dm1 dm1Var = this.N0;
        dm1Var.setTranslationY((dm1Var.getTag() == null ? -hm.L(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(o05 o05Var) {
        this.h2 = o05Var;
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.setGlassEngine(o05Var);
        }
        for (uka ukaVar : this.n0) {
            if (ukaVar != null) {
                ukaVar.h.setCaptureSectionsDecoratorAllowed(true);
                o05Var.b(ukaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            uka[] ukaVarArr = this.n0;
            if (ukaVarArr != null) {
                for (uka ukaVar : ukaVarArr) {
                    if (ukaVar != null) {
                        eja ejaVar = ukaVar.h;
                        int paddingLeft = ejaVar.getPaddingLeft();
                        eja ejaVar2 = ukaVar.h;
                        int i2 = ejaVar2.f3;
                        int paddingRight = ejaVar2.getPaddingRight();
                        eja ejaVar3 = ukaVar.h;
                        int S = S(s0());
                        ejaVar3.i3 = S;
                        ejaVar.setPadding(paddingLeft, i2, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.g2 != i) {
            this.g2 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i >= ukaVarArr.length) {
                return;
            }
            D1(ukaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.h1;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.h1 = userFull;
        N1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        f1(8);
    }

    public void setVisibleHeight(int i) {
        this.Q1 = i;
        int i2 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i2 >= ukaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, hm.L(ukaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            ukaVarArr[i2].w.setTranslationY(f);
            ukaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        wia wiaVar = this.a0;
        if (wiaVar != null) {
            wiaVar.setVisibleHeight(i);
        }
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        uka ukaVar;
        uka[] ukaVarArr = this.n0;
        if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (!this.n1 || !j0(ukaVar.F))) {
            boolean j0 = j0(ukaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final yla t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        yla ylaVar = (yla) hashMap.get(valueOf);
        if (ylaVar != null) {
            return ylaVar;
        }
        yla ylaVar2 = new yla(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), ylaVar2);
        this.n2.put(Integer.valueOf(ylaVar2.a), Integer.valueOf(i));
        return ylaVar2;
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        xia xiaVar = this.b0;
        if (xiaVar != null && xiaVar.g()) {
            return false;
        }
        aja ajaVar = this.c0;
        return ((ajaVar != null && ajaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final yla u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (yla) this.m2.get(num);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.J1.a(c0(brb.d6));
            ge0 ge0Var = this.G0;
            if (ge0Var != null) {
                ge0Var.a(c0(brb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(brb.y8));
            }
            B1();
            invalidate();
            for (uka ukaVar : this.n0) {
                if (ukaVar != null && ukaVar.M) {
                    ukaVar.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        ola[] olaVarArr = this.w1;
        olaVarArr[i].a.clear();
        olaVarArr[i].b[0].clear();
        olaVarArr[i].b[1].clear();
        ola olaVar = olaVarArr[i];
        olaVar.j[0] = i2;
        olaVar.i[0] = false;
        olaVar.l = false;
        olaVar.m = i3;
        olaVar.n = (olaVar.e() - i3) - 1;
        ola olaVar2 = olaVarArr[i];
        if (olaVar2.n < 0) {
            olaVar2.n = 0;
        }
        olaVar2.k = i2;
        olaVar2.o = true;
        olaVar2.g = false;
        olaVar2.p++;
        uka P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            uka[] ukaVarArr = this.n0;
            if (i4 >= ukaVarArr.length) {
                return;
            }
            uka ukaVar = ukaVarArr[i4];
            if (ukaVar.F == i) {
                ukaVar.x.g1(Math.min(olaVarArr[i].e() - 1, olaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final wla v1(int i) {
        yla u1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.c;
    }

    public final void w(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        wia wiaVar;
        hka hkaVar;
        xia xiaVar;
        uka[] ukaVarArr = this.n0;
        int length = ukaVarArr.length;
        for (int i = 0; i < length; i++) {
            uka ukaVar = ukaVarArr[i];
            if (ukaVar != null && ukaVar.getVisibility() == 0) {
                if (ukaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (amc.c(ukaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        ukaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (ukaVar.F == 14 && (xiaVar = this.b0) != null && xiaVar.getParent() == ukaVar) {
                    for (View view : xiaVar.h.getViewPages()) {
                        if ((view instanceof qw8) && view.getVisibility() == 0) {
                            wa waVar = ((qw8) view).f;
                            ul0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    u99 currentListView = (ukaVar.F == 12 && (hkaVar = this.W) != null && hkaVar.getParent() == ukaVar) ? hkaVar.a.A0 : (ukaVar.F == 13 && (wiaVar = this.a0) != null && wiaVar.getParent() == ukaVar) ? wiaVar.getCurrentListView() : ukaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        ul0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final /* synthetic */ void w0(String str) {
        getStoriesController().q(this.m1, str, new tia(this, (byte) 0));
    }

    public final wla w1(int i) {
        yla u1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        zla zlaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        byte b2 = 0;
        uka P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                fd4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                zlaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new ac2((Object) zlaVar, (Object) view, (Object) P, (Object) bitmap2, (byte) 4)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new pia(P, b2)).setDuration(200L).start();
                rla rlaVar = zlaVar.x1;
                int[] iArr = rlaVar.c;
                arrayList = rlaVar.n[0].a;
                ola[] olaVarArr = zlaVar.w1;
                ola olaVar = olaVarArr[0];
                int[] iArr2 = olaVar.f;
                iArr2[1] = 0;
                b = olaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                olaVar.h = false;
                long j = zlaVar.m1;
                zlaVar.v0(0, !fh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                zlaVar.G0(false);
                zlaVar.G1.V();
                boolean B = fh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    s67 s67Var = (s67) arrayList.get(i);
                    ola olaVar2 = olaVarArr[0];
                    byte b3 = olaVar2.q;
                    if (b3 == 0) {
                        olaVar2.a(s67Var, 0, false, B);
                    } else if (b3 == 1) {
                        if (s67.R3(s67Var.k)) {
                            olaVarArr[0].a(s67Var, 0, false, B);
                        }
                    } else if (!s67.R3(s67Var.k)) {
                        olaVarArr[0].a(s67Var, 0, false, B);
                    }
                }
            }
        }
        zlaVar = this;
        rla rlaVar2 = zlaVar.x1;
        int[] iArr3 = rlaVar2.c;
        arrayList = rlaVar2.n[0].a;
        ola[] olaVarArr2 = zlaVar.w1;
        ola olaVar3 = olaVarArr2[0];
        int[] iArr22 = olaVar3.f;
        iArr22[1] = 0;
        b = olaVar3.q;
        if (b != 0) {
        }
        olaVar3.h = false;
        long j2 = zlaVar.m1;
        zlaVar.v0(0, !fh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        zlaVar.G0(false);
        zlaVar.G1.V();
        boolean B2 = fh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, t8b t8bVar) {
        getStoriesController().b(t8bVar.a, this.m1, storyItem);
        hm.d3(new naa((Object) this, (Object) t8bVar, (byte) 6), 100L);
    }

    public final int x1(aa9 aa9Var) {
        if (aa9Var == this.f0) {
            return 8;
        }
        if (aa9Var == this.h0) {
            return 9;
        }
        for (yla ylaVar : this.m2.values()) {
            if (ylaVar.c == aa9Var) {
                return ylaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        wja wjaVar = this.L0;
        if (wjaVar.d(wjaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = wjaVar.getFirstTabId();
        wjaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        z1(false);
    }

    public final /* synthetic */ void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new xt9(this, storyItem, (byte) 7));
    }

    public final int y1(aa9 aa9Var) {
        if (aa9Var == this.g0) {
            return 8;
        }
        if (aa9Var == this.i0) {
            return 9;
        }
        for (yla ylaVar : this.m2.values()) {
            if (ylaVar.d == aa9Var) {
                return ylaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, eja] */
    public final void z(uka ukaVar, u99 u99Var, v66 v66Var) {
        boolean z;
        int i;
        int i2;
        xa9 L;
        boolean z2;
        s67 s67Var;
        ?? r4;
        s8b s8bVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (u99Var.getFastScroll() == null || !u99Var.getFastScroll().n || currentTimeMillis - ukaVar.a >= 300) {
            ukaVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && ukaVar.F != 11) || ukaVar.F == 7) {
                return;
            }
            int K0 = v66Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(v66Var.M0() - K0) + 1;
            int b = u99Var.getAdapter() == null ? 0 : u99Var.getAdapter().b();
            int i3 = ukaVar.F;
            int[] iArr = this.p1;
            byte b2 = 6;
            ola[] olaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = olaVarArr[i3].d() + olaVarArr[i3].a.size();
                ola olaVar = olaVarArr[i3];
                z = false;
                if (olaVar.h && olaVar.e.size() > 2 && ukaVar.F == 0 && olaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((u99Var.getMeasuredHeight() / (u99Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((zka) olaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((zka) olaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < olaVarArr[i3].m && olaVarArr[0].m - i > measuredHeight)) {
                        p59 p59Var = new p59(this, i3, u99Var, b2);
                        this.N1 = p59Var;
                        hm.c3(p59Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = ukaVar.F;
            if (i4 != 7) {
                boolean j0 = j0(i4);
                int i5 = ukaVar.F;
                if (j0) {
                    wla v1 = v1(i5);
                    if (v1 == null || (s8bVar = v1.s) == null || K0 + abs <= s8bVar.i() - iArr[1]) {
                        return;
                    }
                    v1.P();
                    return;
                }
                if (i5 == 6) {
                    if (abs > 0) {
                        nka nkaVar = this.S;
                        boolean z3 = nkaVar.h;
                        ArrayList arrayList = nkaVar.d;
                        if (z3 || nkaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        nkaVar.E(((TLRPC.Chat) b10.g(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i6 = -1;
                    while (true) {
                        int childCount = ukaVar.h.getChildCount();
                        r4 = ukaVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        ukaVar.h.getClass();
                        i6 = Math.max(RecyclerView.S(childAt), i6);
                        r2++;
                    }
                    aa9 adapter = r4.getAdapter();
                    lla llaVar = this.V;
                    int i7 = i6 + 1;
                    if (adapter != llaVar) {
                        if (i7 >= eVar.getMessagesController().G1().i.size()) {
                            eVar.getMessagesController().G1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i7 < llaVar.h.size() + llaVar.e.size() || llaVar.s || llaVar.r) {
                            return;
                        }
                        llaVar.r = true;
                        llaVar.F();
                        return;
                    }
                }
                int i8 = 10;
                if (i5 == 10 || i5 == 12 || i5 == 13 || i5 == 14) {
                    return;
                }
                if (i5 == 0) {
                    i8 = 3;
                } else if (i5 != 5) {
                    i8 = 6;
                }
                int i9 = i5 == 15 ? 8 : i5;
                if (abs + K0 > b - i8 || olaVarArr[i9].o) {
                    ola olaVar2 = olaVarArr[i9];
                    if (!olaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = olaVarArr[0].q;
                            i2 = b3 == 1 ? 6 : b3 == 2 ? 7 : 0;
                        } else {
                            int i10 = 2;
                            if (i5 == 1) {
                                i2 = 1;
                            } else {
                                if (i5 != 2) {
                                    i10 = 4;
                                    if (i5 != 4) {
                                        i2 = i5 == 5 ? 5 : i5 == 15 ? 8 : 3;
                                    }
                                }
                                i2 = i10;
                            }
                        }
                        boolean[] zArr = olaVar2.i;
                        if (!zArr[0]) {
                            olaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.m1, 50, olaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), olaVarArr[i9].p, null, null);
                        } else if (this.f1 != 0 && !zArr[1]) {
                            olaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.f1, 50, olaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), olaVarArr[i9].p, null, null);
                        }
                    }
                }
                int i11 = olaVarArr[i9].m;
                if (i9 == 0) {
                    i11 = this.K.L(0);
                }
                if (K0 - i11 < i8 + 1) {
                    ola olaVar3 = olaVarArr[i9];
                    if (!olaVar3.g && !olaVar3.l && !olaVar3.o) {
                        H0(ukaVar.F);
                    }
                }
                uka ukaVar2 = this.n0[0];
                if (ukaVar2.h == u99Var) {
                    int i12 = ukaVar2.F;
                    if ((i12 != 0 && i12 != 5) || K0 == -1 || (L = u99Var.L(K0)) == null) {
                        return;
                    }
                    int i13 = L.f;
                    if (i13 == 0 || i13 == 12) {
                        View view = L.a;
                        boolean z4 = view instanceof ema;
                        dm1 dm1Var = this.N0;
                        if (!z4) {
                            if (view instanceof by2) {
                                dm1Var.i0(((by2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        ema emaVar = (ema) view;
                        if (emaVar.e <= 0) {
                            s67Var = null;
                            z2 = false;
                        } else {
                            z2 = false;
                            s67Var = emaVar.b[0];
                        }
                        if (s67Var != null) {
                            dm1Var.i0(s67Var.k.date, z2, true);
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, bw5 bw5Var, t8b t8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(t8bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(t8bVar.a, j, storyItem);
            a0 = nd6.a0(null, null, 2131744356, t8bVar.b);
        } else {
            z8b storiesController = getStoriesController();
            int i = t8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = nd6.a0(null, null, 2131744116, t8bVar.b);
        }
        d41.b0(this.y1).Q(R.raw.contact_check, 36, hm.S2(a0)).j();
        bw5Var.u();
    }

    public final void z1(boolean z) {
        uka[] ukaVarArr;
        uka[] ukaVarArr2;
        r7 r7Var;
        pa9 pa9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        pa9 pa9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        pa9 pa9Var3;
        int i4;
        int i5;
        boolean z6;
        pa9 pa9Var4;
        xia xiaVar = this.b0;
        if (xiaVar != null) {
            xiaVar.i();
        }
        int i6 = 0;
        while (true) {
            ukaVarArr = this.n0;
            if (i6 >= ukaVarArr.length) {
                break;
            }
            ukaVarArr[i6].h.E0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ukaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = hm.L(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        aa9 adapter = ukaVarArr[z ? 1 : 0].h.getAdapter();
        aa9 aa9Var = this.f0;
        hw5 hw5Var = this.e0;
        if (adapter == aa9Var) {
            hw5Var.h(null);
        }
        boolean z7 = this.Y0;
        eoa eoaVar = this.I;
        oka okaVar = this.G1;
        a aVar = this.H;
        ila ilaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            uka ukaVar = ukaVarArr[z ? 1 : 0];
            if (ukaVar.f == null) {
                ukaVar.f = new pa9();
            }
            uka ukaVar2 = ukaVarArr[z ? 1 : 0];
            pa9 pa9Var5 = ukaVar2.f;
            lla llaVar = this.V;
            ska skaVar = this.m0;
            wka wkaVar = this.k0;
            wka wkaVar2 = this.l0;
            wka wkaVar3 = this.j0;
            if (z) {
                int i8 = ukaVar2.F;
                if (i8 != 0) {
                    pa9Var4 = pa9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || okaVar.Y())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i9 = ukaVarArr[z ? 1 : 0].F;
                        if (i9 == 1) {
                            if (wkaVar3 != null) {
                                wkaVar3.G(obj, false);
                                if (adapter != wkaVar3) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (wkaVar2 != null) {
                                wkaVar2.G(obj, false);
                                if (adapter != wkaVar2) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (wkaVar != null) {
                                wkaVar.G(obj, false);
                                if (adapter != wkaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (skaVar != null) {
                                skaVar.F(obj, false);
                                if (adapter != skaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(skaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (llaVar != null) {
                                llaVar.E(this.Z0, obj);
                                if (adapter != llaVar) {
                                    d1(adapter);
                                    ukaVarArr[z ? 1 : 0].h.setAdapter(llaVar);
                                }
                            }
                        } else if (i9 == 15 && ilaVar != null && adapter != ilaVar) {
                            d1(adapter);
                            eja ejaVar = ukaVarArr[z ? 1 : 0].h;
                            ilaVar.r = ejaVar;
                            ejaVar.setAdapter(ilaVar);
                        }
                    }
                }
                this.Y0 = false;
                tja tjaVar = this.M0;
                if (tjaVar != null) {
                    tjaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            pa9Var4 = pa9Var5;
            if (ukaVar2.h != null) {
                int i10 = ukaVar2.F;
                if (i10 == 1) {
                    if (adapter != wkaVar3) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar3);
                    }
                    wkaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != wkaVar2) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar2);
                    }
                    wkaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != wkaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(wkaVar);
                    }
                    wkaVar.f();
                } else if (i10 == 7) {
                    if (adapter != skaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(skaVar);
                    }
                    skaVar.f();
                } else if (i10 == 11) {
                    if (adapter != llaVar) {
                        d1(adapter);
                        ukaVarArr[z ? 1 : 0].h.setAdapter(llaVar);
                    }
                    llaVar.f();
                }
            }
            ukaVarArr2 = ukaVarArr;
            r7Var = r7Var2;
            pa9Var3 = pa9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            uka ukaVar3 = ukaVarArr[z ? 1 : 0];
            if (ukaVar3.e == null) {
                ukaVar3.e = new pa9();
            }
            uka ukaVar4 = ukaVarArr[z ? 1 : 0];
            pa9 pa9Var6 = ukaVar4.e;
            ukaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = ukaVarArr[z ? 1 : 0].F;
            if (i11 == 8 || t0(i11)) {
                layoutParams.topMargin = hm.L(I0());
            }
            eja ejaVar2 = ukaVarArr[z ? 1 : 0].h;
            int paddingLeft = ejaVar2.getPaddingLeft();
            uka ukaVar5 = ukaVarArr[z ? 1 : 0];
            ukaVarArr2 = ukaVarArr;
            eja ejaVar3 = ukaVar5.h;
            int T = T(ukaVar5.F);
            ejaVar3.h3 = T;
            int paddingRight = ukaVarArr2[z ? 1 : 0].h.getPaddingRight();
            eja ejaVar4 = ukaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            ejaVar4.i3 = S;
            ejaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = ukaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            aa9 aa9Var2 = this.N;
            nka nkaVar = this.S;
            kla klaVar = this.U;
            View view = this.a0;
            hka hkaVar = this.W;
            r7Var = r7Var2;
            ola[] olaVarArr = this.w1;
            if (i12 == 0) {
                aa9 aa9Var3 = this.K;
                if (adapter != aa9Var3) {
                    d1(adapter);
                    ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var3);
                }
                int i13 = -hm.L(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                ola olaVar = olaVarArr[0];
                boolean z8 = olaVar.h && !olaVar.e.isEmpty();
                i7 = iArr[0];
                ukaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                pa9Var = olaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    ola olaVar2 = olaVarArr[1];
                    z3 = olaVar2.h && !olaVar2.e.isEmpty();
                    if (adapter != aa9Var2) {
                        d1(adapter);
                        ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var2);
                    }
                } else if (i12 == 2) {
                    ola olaVar3 = olaVarArr[2];
                    z3 = olaVar3.h && !olaVar3.e.isEmpty();
                    aa9 aa9Var4 = this.O;
                    if (adapter != aa9Var4) {
                        d1(adapter);
                        ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        aa9 aa9Var5 = this.M;
                        if (adapter != aa9Var5) {
                            d1(adapter);
                            ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var5);
                        }
                    } else if (i12 == 4) {
                        ola olaVar4 = olaVarArr[4];
                        z3 = olaVar4.h && !olaVar4.e.isEmpty();
                        aa9 aa9Var6 = this.P;
                        if (adapter != aa9Var6) {
                            d1(adapter);
                            ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            aa9 aa9Var7 = this.R;
                            if (adapter != aa9Var7) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != ilaVar) {
                                d1(adapter);
                                eja ejaVar5 = ukaVarArr2[z ? 1 : 0].h;
                                ilaVar.r = ejaVar5;
                                ejaVar5.setAdapter(ilaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != nkaVar) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(nkaVar);
                            }
                        } else if (i12 == 7) {
                            aa9 aa9Var8 = this.d0;
                            if (adapter != aa9Var8) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var8);
                            }
                        } else if (j0(i12)) {
                            aa9 v1 = v1(ukaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                ukaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                ukaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            uka ukaVar6 = ukaVarArr2[z ? 1 : 0];
                            if (ukaVar6.F != 9) {
                                hw5Var.h(ukaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = ukaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                aa9 aa9Var9 = this.T;
                                if (adapter != aa9Var9) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(aa9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != klaVar) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(klaVar);
                                    hw5 hw5Var2 = klaVar.w;
                                    eja ejaVar6 = ukaVarArr2[z ? 1 : 0].h;
                                    klaVar.s = ejaVar6;
                                    hw5Var2.h(ejaVar6);
                                }
                                pa9Var = klaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (hkaVar.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(hkaVar);
                                    ukaVarArr2[z ? 1 : 0].addView(hkaVar, dve.d(-1, -1.0f, op7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(hm.L(56.0f) + this.d2, hkaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(view);
                                    ukaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    ukaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (xiaVar != null && xiaVar.getParent() != ukaVarArr2[z ? 1 : 0]) {
                                    hm.B2(xiaVar);
                                    ukaVarArr2[z ? 1 : 0].addView(xiaVar);
                                    ukaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        pa9Var = pa9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    pa9Var = pa9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                pa9Var = pa9Var6;
                z2 = true;
            }
            I1(ukaVarArr2[z ? 1 : 0]);
            if (z2) {
                ukaVarArr2[z ? 1 : 0].h.setSections(false);
                pa9Var2 = pa9Var;
            } else {
                eja ejaVar7 = ukaVarArr2[z ? 1 : 0].h;
                ejaVar7.getClass();
                pa9Var2 = pa9Var;
                asb.l(ejaVar7, 20, brb.i6, ejaVar7.o2);
                ejaVar7.U2 = false;
                ejaVar7.I2 = null;
                ejaVar7.J2 = null;
                ejaVar7.M2 = 0.0f;
                ejaVar7.N2 = null;
                ejaVar7.O2 = null;
                ejaVar7.K2 = null;
                g99 g99Var = ejaVar7.H2;
                if (g99Var != null) {
                    ejaVar7.s0(g99Var);
                    ejaVar7.H2 = null;
                }
                zk0 zk0Var = ejaVar7.S2;
                if (zk0Var != null) {
                    ejaVar7.s0(zk0Var);
                    ejaVar7.S2 = null;
                }
            }
            H1(ukaVarArr2[z ? 1 : 0]);
            uka ukaVar7 = ukaVarArr2[z ? 1 : 0];
            int i15 = ukaVar7.F;
            eja ejaVar8 = ukaVar7.h;
            if (i15 == 11) {
                ejaVar8.setItemAnimator(ukaVar7.d);
            } else {
                ejaVar8.setItemAnimator(null);
                if (klaVar != null && ukaVarArr2[z ? 1 : 0].h == klaVar.s) {
                    hw5 hw5Var3 = klaVar.w;
                    klaVar.s = null;
                    hw5Var3.h(null);
                }
            }
            if (hkaVar != null && ukaVarArr2[z ? 1 : 0].F != 12 && hkaVar.getParent() == ukaVarArr2[z ? 1 : 0]) {
                hkaVar.a.onRemoveFromParent();
                ukaVarArr2[z ? 1 : 0].removeView(hkaVar);
            }
            if (view != null && ukaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                uka ukaVar8 = ukaVarArr2[z ? 1 : 0];
                if (parent == ukaVar8) {
                    ukaVar8.removeView(view);
                }
            }
            if (xiaVar != null && ukaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = xiaVar.getParent();
                uka ukaVar9 = ukaVarArr2[z ? 1 : 0];
                if (parent2 == ukaVar9) {
                    ukaVar9.removeView(xiaVar);
                }
            }
            int i16 = ukaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = ukaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !okaVar.Y()) || (i5 = ukaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
                i = 4;
                if (z) {
                    this.A0 = (byte) 2;
                } else {
                    this.A0 = (byte) 0;
                    if (r7Var != null) {
                        setSearchItemVisibility((s0() || this.Y0) ? 8 : 4);
                    }
                }
            } else if (z) {
                if (r7Var != null && r7Var.getVisibility() == 4) {
                    if (!(eoaVar != null ? eoaVar.L : aVar.o0)) {
                        if (q()) {
                            this.A0 = (byte) 1;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(s0() ? 8 : 4);
                        }
                        float f = z ? 1.0f : 0.0f;
                        this.r0 = V(f);
                        K1(1.0f - f);
                        i = 4;
                        z6 = false;
                        G1(z6);
                    }
                }
                z6 = false;
                this.A0 = (byte) 0;
                this.r0 = 1.0f;
                i = 4;
                G1(z6);
            } else {
                z6 = false;
                if (r7Var != null) {
                    i = 4;
                    if (r7Var.getVisibility() == 4) {
                        if (q()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(s0() ? 8 : 4);
                            this.r0 = 0.0f;
                        }
                    }
                    G1(z6);
                }
                i = 4;
                G1(z6);
            }
            int i17 = ukaVarArr2[z ? 1 : 0].F;
            if (i17 == 6) {
                if (!nkaVar.e && !nkaVar.h && nkaVar.d.isEmpty()) {
                    nkaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (j0(i17)) {
                    wla v12 = v1(ukaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        s8b s8bVar = v12.s;
                        v12.P();
                        ukaVarArr2[z ? 1 : 0].w.e(s8bVar != null && (s8bVar.k() || (d0() && s8bVar.g() > 0)), z);
                        z4 = (s8bVar == null || s8bVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = ukaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        ola olaVar5 = olaVarArr[i18];
                        if (!olaVar5.g && !olaVar5.i[0] && olaVar5.a.isEmpty()) {
                            olaVarArr[i18].g = true;
                            aa9Var2.f();
                            if (i18 == 0) {
                                byte b = olaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), olaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), olaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i19 = ukaVarArr2[z ? 1 : 0].F;
            if (i19 == 8 || t0(i19)) {
                uka ukaVar10 = ukaVarArr2[z ? 1 : 0];
                qja qjaVar = ukaVar10.w;
                boolean t0 = t0(ukaVar10.F);
                int s1 = s1(ukaVarArr2[z ? 1 : 0].F);
                df0 df0Var = qjaVar.b;
                c61 c61Var = qjaVar.f;
                df0Var.setVisibility((t0 || r0() || l0()) ? 8 : 0);
                if (t0) {
                    c61Var.setVisibility(0);
                    c61Var.h(nd6.M0(2131744430, null), false);
                    i3 = 8;
                } else if (r0()) {
                    i3 = 8;
                    c61Var.setVisibility(8);
                } else {
                    i3 = 8;
                    qjaVar.setStickerType(11);
                    c61Var.setVisibility(!q0() ? 0 : 8);
                    c61Var.h(f(), false);
                }
                osa osaVar = qjaVar.d;
                if (t0) {
                    osaVar.setText(nd6.M0(2131744408, null));
                    qjaVar.e.setText(nd6.M0(2131744409, null));
                } else {
                    osaVar.setText(nd6.M0(!q0() ? s0() ? 2131747875 : 2131747846 : 2131747903, null));
                    qjaVar.e.setText(s0() ? nd6.M0(2131747847, null) : "");
                }
                c61Var.setOnClickListener(new zv8(this, t0, s1, (byte) 1));
            } else {
                uka ukaVar11 = ukaVarArr2[z ? 1 : 0];
                if (ukaVar11.F == 9) {
                    if (r0()) {
                        ukaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        ukaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        ukaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        ukaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        ukaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        ukaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    ukaVarArr2[z ? 1 : 0].w.d.setText(nd6.M0(2131747945, null));
                    ukaVarArr2[z ? 1 : 0].w.e.setText(s0() ? nd6.M0(2131747946, null) : "");
                    ukaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new zha(this, (byte) 3));
                    i3 = 8;
                } else {
                    ukaVar11.w.b.setVisibility(0);
                    ukaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    ukaVarArr2[z ? 1 : 0].w.d.setText(nd6.M0(2131747866, null));
                    ukaVarArr2[z ? 1 : 0].w.e.setText(nd6.M0(2131745503, null));
                    i3 = 8;
                    ukaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            ukaVarArr2[z ? 1 : 0].h.setVisibility(0);
            pa9Var3 = pa9Var2;
        }
        int i20 = i7;
        uka ukaVar12 = ukaVarArr2[z ? 1 : 0];
        ukaVar12.b = z4;
        D1(ukaVar12, z5);
        ukaVarArr2[z ? 1 : 0].x.x1(i20);
        ukaVarArr2[z ? 1 : 0].h.c0();
        if (pa9Var3 != null) {
            ukaVarArr2[z ? 1 : 0].h.setRecycledViewPool(pa9Var3);
            ukaVarArr2[z ? 1 : 0].n.setRecycledViewPool(pa9Var3);
        }
        if (this.A0 == 2) {
            if (eoaVar != null ? eoaVar.L : aVar.o0) {
                this.C0 = true;
                if (eoaVar != null) {
                    eoaVar.p(true);
                } else {
                    aVar.p(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (r7Var != null) {
                    setSearchItemVisibility(s0() ? i3 : i);
                }
                G1(false);
            }
        }
    }

    public void K0() {
    }

    public void Q0() {
    }

    @Override // tg3
    public final void r() {
    }

    public void J0(SparseArray sparseArray) {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override // tg3
    public final void o(xg3 xg3Var) {
    }

    @Override // tg3
    public final void u(xg3 xg3Var) {
    }

    @Override // tg3
    public final void v(xg3 xg3Var) {
    }
}
