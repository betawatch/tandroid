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
import java.io.Serializable;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class yma extends FrameLayout implements qrb, hq7, wf3, la9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final kg3 u2 = new kg3((byte) 3);
    public static final int v2 = hl.M(7.0f);
    public static final int w2 = hl.M(7.0f) + hl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ul4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final gd0 G0;
    public final nla G1;
    public final a H;
    public final ArrayList H0;
    public ni5 H1;
    public final cpa I;
    public final ArrayList I0;
    public final trb I1;
    public final kpa J;
    public final ArrayList J0;
    public final g15 J1;
    public final fla K;
    public final ArrayList K0;
    public final nca K1;
    public final sma L;
    public final vka L0;
    public boolean L1;
    public final mma M;
    public final ska M0;
    public final pn M1;
    public final lma N;
    public final fl1 N0;
    public o69 N1;
    public final lma O;
    public AnimatorSet O0;
    public int O1;
    public final lma P;
    public final yia P0;
    public boolean P1;
    public final hma Q;
    public final ArrayList Q0;
    public int Q1;
    public final ola R;
    public float R0;
    public AnimatorSet R1;
    public final mla S;
    public final jk3 S0;
    public final SparseArray S1;
    public final kla T;
    public final FrameLayout T0;
    public long T1;
    public final jma U;
    public final rka U0;
    public boolean U1;
    public final kma V;
    public final int V0;
    public int V1;
    public final gla W;
    public final Paint W0;
    public final cla W1;
    public boolean X0;
    public s9b X1;
    public boolean Y0;
    public float Y1;
    public k89 Z0;
    public boolean Z1;
    public boolean a;
    public final vja a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final wja b0;
    public int b1;
    public int b2;
    public boolean c;
    public final zja c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final lla d0;
    public int d1;
    public int d2;
    public int e;
    public final pw5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final ila f0;
    public long f1;
    public int f2;
    public final vma g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final uja h0;
    public TLRPC.UserFull h1;
    public n05 h2;
    public final vma i0;
    public AnimatorSet i1;
    public float i2;
    public final vla j0;
    public boolean j1;
    public final RectF j2;
    public final vla k0;
    public boolean k1;
    public Runnable k2;
    public final vla l0;
    public boolean l1;
    public int l2;
    public final rla m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final tla[] n0;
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
    public final fka u1;
    public final s59 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final nma[] w1;
    public int x;
    public final r7 x0;
    public final qma x1;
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
    public yma(Context context, long j, qma qmaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, nla nlaVar, int i4, trb trbVar, ll0 ll0Var) {
        super(context);
        float f;
        float f2;
        ll0 ll0Var2;
        int i5;
        boolean z;
        ll0 ll0Var3;
        ?? r14;
        yma ymaVar;
        boolean z2;
        tla tlaVar;
        bka bkaVar;
        ba9 ba9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        yma ymaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        trb trbVar2 = trbVar;
        ymaVar2.y = new Rect();
        ymaVar2.n0 = new tla[2];
        ymaVar2.H0 = new ArrayList(10);
        ymaVar2.I0 = new ArrayList(10);
        ymaVar2.J0 = new ArrayList(10);
        ymaVar2.K0 = new ArrayList(10);
        ymaVar2.P0 = new yia(ymaVar2, (byte) 14);
        ymaVar2.Q0 = new ArrayList();
        ymaVar2.W0 = new Paint();
        ymaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        ymaVar2.n1 = false;
        ymaVar2.o1 = false;
        ymaVar2.p1 = new int[]{3, 3};
        ymaVar2.u1 = new fka(ymaVar2);
        ymaVar2.v1 = -5.0f;
        ymaVar2.w1 = new nma[9];
        ymaVar2.M1 = new pn((int[]) null);
        ymaVar2.S1 = new SparseArray();
        ymaVar2.V1 = -1;
        ymaVar2.W1 = new cla(ymaVar2);
        ymaVar2.Y1 = 0.0f;
        ymaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        ymaVar2.j2 = new RectF();
        ymaVar2.l2 = -1;
        ymaVar2.m2 = new HashMap();
        ymaVar2.n2 = new HashMap();
        ymaVar2.q2 = true;
        g15 g15Var = new g15();
        ymaVar2.J1 = g15Var;
        g15Var.a(ymaVar2.c0(xrb.d6));
        ll0 ll0Var4 = ll0Var == null ? new ll0(g15Var, g15Var, g15Var) : ll0Var;
        ymaVar2.F = i4;
        ymaVar2.I1 = trbVar2;
        ul4 ul4Var = new ul4(context, null);
        ymaVar2.E = ul4Var;
        ul4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        ymaVar2.x1 = qmaVar;
        ymaVar2.G1 = nlaVar;
        int[] iArr = qmaVar.c;
        long j2 = qmaVar.s;
        ymaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        ymaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            ymaVar2.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            ymaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            ymaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || ymaVar2.s0()))) {
            ymaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    ymaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                ymaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                ymaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                ymaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                ymaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || ymaVar2.s0())) {
                ymaVar2.b1 = ymaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = ymaVar2.a1;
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
                    ymaVar2.b1 = i13;
                } else {
                    ymaVar2.b1 = i2;
                }
            } else {
                ymaVar2.b1 = 14;
            }
        } else {
            ymaVar2.b1 = 14;
        }
        ymaVar2.T0(i2);
        ymaVar2.g1 = chatFull2;
        ymaVar2.h1 = userFull;
        if (chatFull2 != null) {
            ymaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        ymaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            nma[] nmaVarArr = ymaVar2.w1;
            if (i15 >= nmaVarArr.length) {
                break;
            }
            nmaVarArr[i15] = new nma();
            ymaVar2.w1[i15].j[0] = ig3.B(ymaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            ymaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            ymaVar2.J(i15);
            if (ymaVar2.f1 != 0 && ymaVar2.g1 != null && ymaVar2.w1[i15].b[1].size() == 0) {
                nma nmaVar = ymaVar2.w1[i15];
                nmaVar.j[1] = ymaVar2.g1.migrated_from_max_id;
                nmaVar.i[1] = false;
            }
            i15++;
        }
        ymaVar2.y1 = eVar;
        ymaVar2.H = eVar.getActionBar();
        ymaVar2.I = eVar.getSimpleActionBar();
        ymaVar2.p1[0] = ymaVar2.Z0() <= 0 ? qia.p1 : ymaVar2.Z0();
        ymaVar2.p1[1] = ymaVar2.Z0() <= 0 ? qia.q1 : ymaVar2.Z0();
        lq7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar = new nca(notificationCenter, ymaVar2);
        ncaVar.b(lq7.V);
        ncaVar.b(lq7.v);
        ncaVar.b(1);
        ncaVar.b(lq7.J);
        ncaVar.b(lq7.f2);
        ncaVar.b(lq7.g2);
        ncaVar.b(lq7.h2);
        ncaVar.b(lq7.A5);
        ncaVar.b(lq7.y5);
        ncaVar.b(lq7.g3);
        ncaVar.b(lq7.h3);
        ncaVar.b(lq7.r);
        ncaVar.b(lq7.H3);
        ncaVar.b(lq7.Y3);
        ncaVar.b(lq7.f1);
        ymaVar2.K1 = ncaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                qka qkaVar = new qka(ymaVar2, context);
                qkaVar.U.c();
                ymaVar2.J0.add(qkaVar);
            }
        }
        ymaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ymaVar2.Y0 = false;
        ymaVar2.Z0 = null;
        ska skaVar = ymaVar2.M0;
        if (skaVar != null) {
            skaVar.g(false);
        }
        ymaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        ymaVar2.B0 = drawable;
        vsb.x(ymaVar2, drawable, xrb.b7, trbVar2, PorterDuff.Mode.MULTIPLY);
        vka vkaVar = ymaVar2.L0;
        int currentTabId = vkaVar != null ? vkaVar.getCurrentTabId() : i2;
        vka vkaVar2 = new vka(ymaVar2, context, ymaVar2.I1);
        int i17 = ymaVar2.b1;
        if (i17 != -1) {
            vkaVar2.setInitialTabId(i17);
            ymaVar2.b1 = -1;
        }
        vkaVar2.c0 = (short) 320;
        int i18 = xrb.wi;
        int i19 = xrb.vi;
        vkaVar2.M = i18;
        vkaVar2.N = i19;
        vkaVar2.updateColors();
        vkaVar2.setUseMinimalWidth(true);
        vkaVar2.setDelegate(new xka(ymaVar2));
        ymaVar2.L0 = vkaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            ymaVar2.c1[i20].clear();
        }
        ymaVar2.d1 = 0;
        ymaVar2.Q0.clear();
        jma jmaVar = ymaVar2.U;
        if (jmaVar != null) {
            jmaVar.x.clear();
        }
        if (ymaVar2 instanceof tg5) {
            f = 10.0f;
        } else {
            cpa cpaVar = ymaVar2.I;
            if (cpaVar != null) {
                jpa u = cpaVar.u();
                a = u.a(0, R.drawable.outline_header_search);
                if (ymaVar2.k0() || ymaVar2.q0()) {
                    f = 10.0f;
                } else {
                    kpa a2 = u.a(0, R.drawable.ic_ab_other);
                    ymaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(xd6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 t = ymaVar2.H.t();
                t.addOnLayoutChangeListener(new wka(ymaVar2));
                if (ymaVar2.m1 == ymaVar2.y1.getUserConfig().e() && (ymaVar2.y1 instanceof lo6) && ymaVar2.q()) {
                    ymaVar2.p0 = t.a(11, R.drawable.outline_header_search);
                }
                a = t.a(0, 0);
            }
            r7 K = a.M().K(new dla(ymaVar2));
            ymaVar2.q0 = K;
            ska skaVar2 = ymaVar2.M0;
            K.setSearchFieldHint(xd6.M0((skaVar2 != null && skaVar2.a() && ymaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(xd6.M0(2131745556, "Search"));
            if (ymaVar2.I != null) {
                ((kpa) K).Y(false, false);
            } else {
                K.setTranslationY(hl.M(f));
                ymaVar2.setSearchItemVisibility(ymaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        ymaVar2.u0 = imageView;
        imageView.setContentDescription(xd6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(hl.M(f));
        imageView.setVisibility(4);
        if (ymaVar2.I != null || ymaVar2.k0() || ymaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            ymaVar2.H.addView(imageView, rwe.e(48, 56, 85));
            s59 s59Var = new s59(context);
            ymaVar2.v0 = s59Var;
            s59Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            s59Var.e(R.raw.options_to_search, 24, 24);
            s59Var.getAnimatedDrawable().G *= 2.0f;
            s59Var.getAnimatedDrawable().h = true;
            vsb.s(s59Var, xrb.y8, trbVar2, PorterDuff.Mode.SRC_IN);
            s59Var.setVisibility(8);
            ymaVar2.H.addView(s59Var, rwe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new xia(ymaVar2, (byte) 4));
        kpa kpaVar = ymaVar2.J;
        if (kpaVar != null) {
            kpaVar.setOnClickListener(new xia(ymaVar2, (byte) 0));
        }
        r7 r7Var = ymaVar2.q0;
        if (r7Var != null && ymaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = xrb.G6;
            vsb.X(searchField, i21, trbVar2);
            vsb.D(searchField, xrb.Jj, trbVar2);
            vsb.v(searchField, i21, trbVar2);
        }
        ymaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        ymaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        ymaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        ymaVar2.G0 = gd0Var;
        imageView2.setImageDrawable(gd0Var);
        int i22 = xrb.y8;
        gd0Var.a(ymaVar2.c0(i22));
        int i23 = xrb.z8;
        vsb.R(imageView2, xrb.e0(ymaVar2.c0(i23), 1), null, vsb.M(i23), trbVar2);
        imageView2.setContentDescription(xd6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        ymaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new xia(ymaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        ymaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(hl.o());
        numberTextView.setTextColor(ymaVar2.c0(i22));
        linearLayout.addView(numberTextView, rwe.m(1.0f, 0, -1, 18, 0, 0));
        ymaVar2.Q0.add(numberTextView);
        if (!ig3.B(ymaVar2.m1)) {
            if (!ymaVar2.s0()) {
                ymaVar2.x0 = ymaVar2.F(context, lq7.m1, R.drawable.msg_message, xd6.L0(2131754873));
                ymaVar2.w0 = ymaVar2.F(context, 100, R.drawable.msg_forward, xd6.L0(2131750539));
            }
            r7 F = ymaVar2.F(context, lq7.n1, R.drawable.msg_pin, xd6.L0(2131746964));
            ymaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = ymaVar2.F(context, lq7.o1, R.drawable.msg_unpin, xd6.L0(2131743491));
            ymaVar2.z0 = F2;
            F2.setVisibility(8);
            ymaVar2.E1();
        }
        ymaVar2.o0 = ymaVar2.F(context, 101, R.drawable.msg_delete, xd6.M0(2131751555, "Delete"));
        ymaVar2.K = new fla(ymaVar2, context);
        ymaVar2.L = new sma(ymaVar2, context);
        ymaVar2.N = new lma(ymaVar2, context, 1);
        ymaVar2.O = new lma(ymaVar2, context, 2);
        ymaVar2.P = new lma(ymaVar2, context, 4);
        ymaVar2.Q = new hma(ymaVar2, context, ymaVar2.y1.getCurrentAccount(), ymaVar2.y1.getResourceProvider());
        ymaVar2.R = new ola(ymaVar2, context);
        ymaVar2.j0 = new vla(ymaVar2, context, 1);
        ymaVar2.k0 = new vla(ymaVar2, context, 4);
        ymaVar2.l0 = new vla(ymaVar2, context, 3);
        ymaVar2.m0 = new rla(ymaVar2, context);
        ymaVar2.S = new mla(ymaVar2, context);
        ymaVar2.T = new kla(ymaVar2, context);
        ymaVar2.U = new jma(ymaVar2, context);
        ymaVar2.V = new kma(ymaVar2, context);
        if (!ymaVar2.s0() && !ymaVar2.h0() && ymaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ymaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            gla glaVar = new gla(ymaVar2, context, ymaVar2.y1.getParentLayout(), bundle);
            ymaVar2.W = glaVar;
            long j4 = ymaVar2.m1;
            jv1 jv1Var = glaVar.a;
            jv1Var.s4 = j4;
            jv1Var.pb = true;
            glaVar.setClipToOutline(true);
            glaVar.setOutlineProvider(new hla());
        }
        lla llaVar = new lla(ymaVar2, context);
        ymaVar2.d0 = llaVar;
        if (ymaVar2.G == 0) {
            llaVar.e = arrayList;
            llaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        ymaVar2.f0 = new ila(ymaVar2, context);
        ymaVar2.e0 = new pw5(new jla(ymaVar2));
        ymaVar2.g0 = new vma(ymaVar2, context, false);
        ymaVar2.h0 = new uja(ymaVar2, context);
        ymaVar2.i0 = new vma(ymaVar2, context, true);
        ymaVar2.M = new mma(ymaVar2, context);
        boolean l0 = ymaVar2.l0();
        e eVar2 = ymaVar2.y1;
        if (l0) {
            ymaVar2.a0 = new vja(ymaVar2, context, eVar2, ymaVar2.m1);
            ll0Var3 = ll0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                ymaVar2.t0 = textView;
                textView.setText(xd6.L0(2131745666).toUpperCase());
                textView.setTypeface(hl.o());
                int i24 = xrb.Fi;
                vsb.X(textView, i24, trbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                vsb.R(textView, xrb.e0(xrb.p1(0.15f, ymaVar2.c0(i24)), 3), null, vsb.K(0.15f, i24), trbVar2);
                textView.setPadding(hl.M(19.0f), 0, hl.M(19.0f), 0);
                ViewGroup viewGroup = ymaVar2.I;
                (viewGroup == null ? ymaVar2.H : viewGroup).addView(textView, rwe.e(-2, 56, 85));
                textView.setOnClickListener(new xia(ymaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = ymaVar2.y1;
                ll0 ll0Var5 = ll0Var4;
                i5 = 1;
                wja wjaVar = new wja(ymaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) ymaVar2.y1).a(), trbVar2, ll0Var5);
                trbVar2 = trbVar2;
                ymaVar2.b0 = wjaVar;
                ymaVar2.F1();
                ymaVar2.c0 = new zja(ymaVar2, context, ymaVar2.getStoriesController().A(ymaVar2.m1, true), new yja(ymaVar2, context, eVar, trbVar2));
                ll0Var2 = ll0Var5;
            } else {
                ll0Var2 = ll0Var4;
                i5 = 1;
            }
            z = false;
            ll0Var3 = ll0Var2;
        }
        ymaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            tla[] tlaVarArr = ymaVar2.n0;
            if (i27 >= tlaVarArr.length) {
                break;
            }
            if (i27 == 0 && (tlaVar = tlaVarArr[i27]) != null && (bkaVar = tlaVar.x) != null) {
                i26 = bkaVar.K0();
                if (i26 == ymaVar2.n0[i27].x.A() - i5 || (ba9Var = (ba9) ymaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = ba9Var.a.getTop();
                }
            }
            aka akaVar = new aka(ymaVar2, context);
            ymaVar2.addView(akaVar, rwe.d(-1, -1.0f, 51, 0.0f, ymaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                akaVar.setTranslationX(hl.q.x);
            }
            ymaVar2.n0[i27] = akaVar;
            akaVar.O = trbVar2;
            bka bkaVar2 = new bka(ymaVar2, akaVar);
            akaVar.x = bkaVar2;
            bkaVar2.O = new cka(ymaVar2, akaVar);
            ymaVar2.n0[i27].d = new lc3();
            ymaVar2.n0[i27].d.n(280L);
            ymaVar2.n0[i27].d.o(v43.h);
            tla tlaVar2 = ymaVar2.n0[i27];
            tlaVar2.d.m = false;
            dka dkaVar = new dka(ymaVar2, context, trbVar2, akaVar, bkaVar2);
            int i28 = i26;
            tlaVar2.h = dkaVar;
            ymaVar2.n0[i27].h.setFastScrollEnabled(1);
            ymaVar2.n0[i27].h.setScrollingTouchSlop(1);
            ymaVar2.n0[i27].h.setPinnedSectionOffsetY(-hl.M(f2));
            ymaVar2.n0[i27].h.setPadding(0, hl.M(54.0f), 0, 0);
            ymaVar2.n0[i27].h.setItemAnimator(null);
            ymaVar2.n0[i27].h.setClipToPadding(false);
            ymaVar2.n0[i27].h.setSectionsType(2);
            ymaVar2.n0[i27].h.setLayoutManager(bkaVar2);
            tla tlaVar3 = ymaVar2.n0[i27];
            int i29 = i25;
            tlaVar3.addView(tlaVar3.h, rwe.c(-1.0f, -1));
            ymaVar2.n0[i27].n = new sla(context);
            tla tlaVar4 = ymaVar2.n0[i27];
            sla slaVar = tlaVar4.n;
            eka ekaVar = new eka(ymaVar2);
            tlaVar4.r = ekaVar;
            slaVar.setLayoutManager(ekaVar);
            tla tlaVar5 = ymaVar2.n0[i27];
            tlaVar5.addView(tlaVar5.n, rwe.c(-1.0f, -1));
            ymaVar2.n0[i27].n.setVisibility(8);
            ymaVar2.n0[i27].n.i(new gka(akaVar));
            ymaVar2.n0[i27].h.i(new hka(ymaVar2, akaVar));
            ymaVar2.n0[i27].h.setOnItemClickListener(new qo1(ymaVar2, akaVar, context, j3, trbVar, (byte) 1));
            ymaVar2.n0[i27].h.setOnScrollListener(new kka(ymaVar2, akaVar, bkaVar2));
            ymaVar2.n0[i27].h.setOnItemLongClickListener(new lka(ymaVar2, akaVar));
            if (i27 == 0 && i28 != -1) {
                bkaVar2.g1(i28, i29);
            }
            tla tlaVar6 = ymaVar2.n0[i27];
            tlaVar6.y = new mka(context, tlaVar6.h);
            ymaVar2.n0[i27].y.setVisibility(8);
            tla tlaVar7 = ymaVar2.n0[i27];
            dka dkaVar2 = tlaVar7.h;
            mka mkaVar = tlaVar7.y;
            FrameLayout.LayoutParams c = rwe.c(-1.0f, -1);
            i46 i46Var = dkaVar2.c1;
            if (i46Var == null) {
                i46Var = new i46((byte) 17, dkaVar2.getContext(), dkaVar2);
                dkaVar2.c1 = i46Var;
            }
            i46Var.addView(mkaVar, c);
            ymaVar2.n0[i27].s = new nka(ymaVar2, context, akaVar);
            nka nkaVar = ymaVar2.n0[i27].s;
            nkaVar.x = false;
            nkaVar.setClipToOutline(true);
            ymaVar2.n0[i27].s.setOutlineProvider(new oka());
            if (i27 != 0) {
                ymaVar2.n0[i27].setVisibility(8);
            }
            tla tlaVar8 = ymaVar2.n0[i27];
            tlaVar8.w = new pka(ymaVar2, context, tlaVar8.s);
            ymaVar2.n0[i27].w.d(8, false);
            ymaVar2.n0[i27].w.setAnimateLayoutChange(true);
            tla tlaVar9 = ymaVar2.n0[i27];
            tlaVar9.addView(tlaVar9.w, rwe.c(-1.0f, -1));
            ymaVar2.n0[i27].w.setOnTouchListener(new e02((byte) 25));
            ymaVar2.n0[i27].w.e(true, false);
            ymaVar2.n0[i27].w.d.setText(xd6.M0(2131747890, "NoResult"));
            ymaVar2.n0[i27].w.f.setVisibility(8);
            ymaVar2.n0[i27].w.e.setText(xd6.L0(2131745527));
            ymaVar2.n0[i27].w.f.setVisibility(8);
            tla tlaVar10 = ymaVar2.n0[i27];
            tlaVar10.w.addView(tlaVar10.s, rwe.d(-1, -1.0f, lq7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            tla tlaVar11 = ymaVar2.n0[i27];
            tlaVar11.h.setEmptyView(tlaVar11.w);
            ymaVar2.n0[i27].h.s1(0, true);
            tla[] tlaVarArr2 = ymaVar2.n0;
            tla tlaVar12 = tlaVarArr2[i27];
            tlaVar12.E = new my6(tlaVar12.h, tlaVarArr2[i27].x);
            i27++;
            trbVar2 = trbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = ymaVar2.c0;
        if (view != null) {
            ymaVar2.addView(view, rwe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fl1 fl1Var = new fl1(context);
        ymaVar2.N0 = fl1Var;
        fl1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        fl1Var.setAlpha(0.0f);
        int i30 = xrb.nd;
        int i31 = xrb.be;
        fl1Var.U0 = i30;
        fl1Var.V0 = i31;
        fl1Var.setTranslationY(-hl.M(48.0f));
        ymaVar2.addView(fl1Var, rwe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (tla tlaVar13 : ymaVar2.n0) {
            y99 fastScroll = tlaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(ll0Var3, ymaVar2.I != null ? cyd.l(trbVar) : cyd.n(trbVar));
            }
        }
        if (ymaVar2.H()) {
            r14 = 0;
            ymaVar = ymaVar2;
        } else {
            ol0 l = ymaVar2.I != null ? cyd.l(trbVar) : cyd.n(trbVar);
            jk3 jk3Var = new jk3(context);
            ymaVar2.S0 = jk3Var;
            int M = hl.M(11.0f);
            int i32 = w2;
            jk3Var.setPadding(M, i32, hl.M(11.0f), i32);
            jl0 b = ll0Var3.b(jk3Var, l);
            b.s(hl.M(24.0f));
            b.r(hl.M(7.0f));
            jk3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            ymaVar2.T0 = frameLayout;
            jk3Var.addView(frameLayout);
            jk3Var.j(frameLayout, true, false);
            jk3Var.setOnAnimatedHeightChangedListener(new yia(ymaVar2, (byte) 0));
            rka rkaVar = new rka(ymaVar2, context, eVar, this, trbVar);
            ymaVar2.U0 = rkaVar;
            frameLayout.addView(rkaVar);
            jk3Var.setCallFragmentContextView(rkaVar);
            ymaVar2.addView(jk3Var, rwe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            rkaVar.setDelegate(new zia(ymaVar2));
            jl0 b2 = ll0Var3.b(ymaVar2.L0, l);
            tn8.r(b2, hl.M(18.0f), 6.666f);
            ymaVar2.L0.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
            ymaVar2.L0.setClipToPadding(false);
            ymaVar2.L0.setBackground(null);
            ymaVar2.L0.setBlurredBackground(b2);
            ymaVar2.L0.setOpen(false);
            ymaVar2.addView(ymaVar2.L0, rwe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = ymaVar2.getContext();
            e eVar4 = ymaVar2.y1;
            ska skaVar3 = new ska(ymaVar2, context2, eVar4, eVar4.getCurrentAccount(), ymaVar2.h0() ? 0L : ymaVar2.m1, trbVar);
            yma ymaVar3 = ymaVar2;
            ymaVar3.M0 = skaVar3;
            skaVar3.d(ll0Var3, l);
            skaVar3.setShown(0.0f);
            ymaVar3.addView(skaVar3, rwe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (ymaVar3.I == null) {
                jl0 b3 = ll0Var3.b(ymaVar3.E0, l);
                tn8.r(b3, hl.M(18.0f), 6.666f);
                ymaVar3.E0.setBackground(b3);
                z2 = false;
                ymaVar3.E0.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                ymaVar3.addView(ymaVar3.E0, rwe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            ymaVar3.n();
            ymaVar = ymaVar3;
            r14 = z2;
        }
        ymaVar.N1(r14);
        ymaVar.z1(r14);
        ymaVar.B(r14, r14);
        if (ymaVar.a1[r14] >= 0) {
            ymaVar.G0(r14);
        }
        zja zjaVar = ymaVar.c0;
        if (zjaVar == null || i3 <= 0) {
            return;
        }
        zjaVar.setInitialTabId(i3);
    }

    public static ci G(int i, long j, trb trbVar, Context context) {
        ci ciVar = new ci(context, trbVar);
        ImageView imageView = (ImageView) ciVar.d;
        TextView textView = (TextView) ciVar.c;
        if (i == 0) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747919, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747921, null));
            return ciVar;
        }
        if (i == 1) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747880, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747881, null));
            return ciVar;
        }
        if (i == 2) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747875, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747876, null));
            return ciVar;
        }
        if (i == 3) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747877, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747878, null));
            return ciVar;
        }
        if (i == 4) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747882, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747883, null));
            return ciVar;
        }
        if (i == 5) {
            if (ig3.B(j)) {
                textView.setText(xd6.M0(2131747879, null));
                return ciVar;
            }
            textView.setText(xd6.M0(2131747931, null));
            return ciVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(xd6.M0(2131747929, null));
            return ciVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return ciVar;
    }

    public static int Q(View view) {
        if (view instanceof cna) {
            return ((cna) view).getMessageId();
        }
        if (view instanceof sia) {
            return ((sia) view).getMessage().e1();
        }
        if (view instanceof oia) {
            return ((oia) view).getMessage().e1();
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
        if (gd2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z9b getStoriesController() {
        return ef7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(tla tlaVar, nma[] nmaVarArr, boolean z) {
        yaa yaaVar;
        if (!z) {
            if (tlaVar.G == null || (yaaVar = tlaVar.H) == null) {
                return;
            }
            hl.r(yaaVar);
            tlaVar.H.run();
            tlaVar.H = null;
            tlaVar.G = null;
            return;
        }
        if (qia.r1 <= 0 || tlaVar.G != null || tlaVar.I || tlaVar.h.getFastScroll() == null || !tlaVar.h.getFastScroll().b0 || tlaVar.h.getFastScroll().getVisibility() != 0 || nmaVarArr[0].e() < 50) {
            return;
        }
        int i = qia.r1;
        int i2 = i - 1;
        if (i != i2) {
            qia.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", qia.r1).apply();
        }
        tlaVar.I = true;
        Context context = tlaVar.getContext();
        byte b = 7;
        xu8 xu8Var = new xu8(context, b);
        TextView textView = new TextView(context);
        se4.v(14.0f, 2131745128, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = xrb.gg;
        vsb.X(textView, i3, null);
        int M = hl.M(6.0f);
        int i4 = xrb.hg;
        ShapeDrawable b0 = xrb.b0(M, xrb.w0(null, i4, false));
        rsb M2 = vsb.M(i4);
        xu8Var.setBackground(b0);
        vsb.j(xu8Var, b0, M2, null, null);
        xu8Var.addView(textView, rwe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        wia wiaVar = new wia(context);
        wiaVar.a = new Random();
        Paint paint = new Paint(1);
        wiaVar.b = paint;
        Paint paint2 = new Paint(1);
        wiaVar.c = paint2;
        wiaVar.f = 1.0f;
        wiaVar.h = 0.0f;
        paint.setColor(fn2.o(xrb.w0(null, i3, false), 76));
        paint2.setColor(xrb.w0(null, i3, false));
        Paint paint3 = new Paint();
        wiaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, hl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        wiaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        xu8Var.addView(wiaVar, rwe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        tlaVar.G = xu8Var;
        tlaVar.addView(xu8Var, rwe.c(-2.0f, -2));
        tlaVar.G.setAlpha(0.0f);
        tlaVar.G.setScaleX(0.8f);
        tlaVar.G.setScaleY(0.8f);
        tlaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        tlaVar.invalidate();
        yaa yaaVar2 = new yaa(tlaVar, xu8Var, b);
        tlaVar.H = yaaVar2;
        hl.e3(yaaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            cpaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(sla slaVar) {
        if (!this.c2 || slaVar == null) {
            return;
        }
        slaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) slaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.e2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.f2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.f2;
            slaVar.setLayoutParams(marginLayoutParams);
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
        vja vjaVar;
        float f;
        float f2;
        tla[] tlaVarArr = this.n0;
        int i = tlaVarArr[0].F;
        if (i == 13 && (vjaVar = this.a0) != null) {
            View currentView = vjaVar.n.getCurrentView();
            if (currentView instanceof gr0) {
                gr0 gr0Var = (gr0) currentView;
                br0 br0Var = gr0Var.w;
                yq0 yq0Var = gr0Var.f;
                if (gr0Var.a != null && gr0Var.getParent() != null) {
                    if (!gr0Var.b || gr0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (gr0Var.M && !gr0Var.L && motionEvent.getPointerCount() == 2) {
                                gr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                gr0Var.R = 1.0f;
                                gr0Var.O = motionEvent.getPointerId(0);
                                gr0Var.P = motionEvent.getPointerId(1);
                                yq0Var.L0(false);
                                yq0Var.cancelLongPress();
                                yq0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) gr0Var.getParent();
                                gr0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - gr0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - gr0Var.getY());
                                int i2 = gr0Var.V;
                                Rect rect = gr0Var.W;
                                gr0Var.T = -1;
                                int top = y - yq0Var.getTop();
                                for (int i3 = 0; i3 < yq0Var.getChildCount(); i3++) {
                                    View childAt = yq0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        gr0Var.T = RecyclerView.T(childAt);
                                        gr0Var.U = childAt.getTop();
                                    }
                                }
                                gr0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) gr0Var.getParent()).getY()) - gr0Var.getY() > 0.0f) {
                                    gr0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (gr0Var.L || gr0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (gr0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (gr0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                gr0Var.M = false;
                                gr0Var.N = false;
                                gr0Var.L = false;
                                gr0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / gr0Var.Q;
                            gr0Var.R = hypot;
                            if (!gr0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                gr0Var.L = true;
                                boolean z = hypot > 1.0f;
                                gr0Var.S = z;
                                gr0Var.b(z);
                            }
                            if (gr0Var.L) {
                                boolean z2 = gr0Var.S;
                                float f3 = gr0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = se4.y(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gr0Var.c = f2;
                                    }
                                    gr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gr0Var.c = f2;
                                    }
                                    gr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = gr0Var.e;
                                    int ceil = (((int) Math.ceil(gr0Var.T / gr0Var.e)) * i7) + ((int) ((gr0Var.a0.H.C1 / (yq0Var.getMeasuredWidth() - ((int) (yq0Var.getMeasuredWidth() / gr0Var.e)))) * (i7 - 1)));
                                    if (ceil >= br0Var.b()) {
                                        ceil = br0Var.b() - 1;
                                    }
                                    gr0Var.T = ceil;
                                }
                                gr0Var.a();
                                if (gr0Var.c == 0.0f) {
                                    gr0Var.S = !gr0Var.S;
                                }
                                gr0Var.b(gr0Var.S);
                                gr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                yq0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((gr0Var.O == motionEvent.getPointerId(0) && gr0Var.P == motionEvent.getPointerId(1)) || (gr0Var.O == motionEvent.getPointerId(1) && gr0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && gr0Var.L) {
                            gr0Var.N = false;
                            gr0Var.M = false;
                            gr0Var.L = false;
                            gr0Var.a();
                        }
                        return gr0Var.L;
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
                        tlaVarArr[0].h.L0(false);
                        tlaVarArr[0].h.cancelLongPress();
                        tlaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - tlaVarArr[0].getX());
                        int y2 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - tlaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y2 - tlaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < tlaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = tlaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                tlaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.W() && this.s == -1) {
                            this.s = (int) (((this.p1[j0(tlaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / tlaVarArr[0].h.getMeasuredWidth(), 0.0f))) + tlaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - tlaVarArr[0].getY() > this.d2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? se4.y(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            xa9 v1 = j0(this.s1) ? v1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (tlaVarArr[0].h.getMeasuredWidth() - ((int) (tlaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        tlaVarArr[0].h.invalidate();
                        tla tlaVar = tlaVarArr[0];
                        if (tlaVar.G != null) {
                            tlaVar.invalidate();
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
            hl.B3(f, a8Var, null);
        }
    }

    public final void B(boolean z, boolean z2) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.q2 && !o0();
            r7 r7Var = this.q0;
            if (r7Var != null) {
                ((kpa) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            kpa kpaVar = this.J;
            if (kpaVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                kpaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        o69 o69Var = new o69((Object) this, i, (Object) storyItem, (byte) 7);
        z9b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        e31.b0(this.y1).K(R.raw.chats_archived, hl.T2(xd6.G(1, "StoryRemovedFromAlbumTitle", str)), xd6.M0(2131743532, null), o69Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(xrb.y8);
                int c02 = c0(xrb.z8);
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
                            xrb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public final void C() {
        float abs;
        float measuredWidth;
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[0];
        if (tlaVar == null || tlaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        zja zjaVar = this.c0;
        if (zjaVar != null) {
            char c = (!j0(tlaVar.F) || tlaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (tlaVarArr[1].getVisibility() == 0 ? (!j0(tlaVarArr[1].F) || tlaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = tlaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                zjaVar.setTranslationX(measuredWidth);
            } else {
                zjaVar.setTranslationX(tlaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(zjaVar.getTranslationX()) / zjaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < tlaVarArr.length; i++) {
                if (tlaVarArr[i].getVisibility() == 0) {
                    dka dkaVar = tlaVarArr[i].h;
                    View childAt = dkaVar.getChildCount() == 0 ? null : dkaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (tlaVarArr[i].getTranslationX() / tlaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - dkaVar.getPaddingTop() : dkaVar.getChildCount() == 0 ? 0.0f : -hl.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / hl.O(48.0f)));
            float S1 = hl.S1(0.9f, 1.0f, l);
            zjaVar.setAlpha(l);
            zjaVar.setScaleX(S1);
            zjaVar.setScaleY(S1);
            zjaVar.setTranslationY(this.O1 + f2);
            f = abs;
        }
        jk3 jk3Var = this.S0;
        if (jk3Var != null) {
            jk3Var.setTranslationY(this.O1);
        }
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        e31.b0(this.y1).G(R.raw.chats_archived, 5000, xd6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new yia(this, (byte) 12));
            return;
        }
        fla flaVar = this.K;
        if (flaVar != null) {
            flaVar.f();
        }
        lma lmaVar = this.N;
        if (lmaVar != null) {
            lmaVar.f();
        }
        lma lmaVar2 = this.O;
        if (lmaVar2 != null) {
            lmaVar2.f();
        }
        mma mmaVar = this.M;
        if (mmaVar != null) {
            mmaVar.X(false);
        }
        lma lmaVar3 = this.P;
        if (lmaVar3 != null) {
            lmaVar3.f();
        }
        hma hmaVar = this.Q;
        if (hmaVar != null) {
            hmaVar.f();
        }
        ola olaVar = this.R;
        if (olaVar != null) {
            olaVar.f();
        }
        ila ilaVar = this.f0;
        if (ilaVar != null) {
            ilaVar.f();
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            ((xma) it.next()).c.f();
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
        tla[] tlaVarArr = this.n0;
        if (!z) {
            if (Math.abs(tlaVarArr[1].getTranslationX()) < 1.0f) {
                tlaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                tlaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            T0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(tlaVarArr[0].getTranslationX()) < 1.0f) {
            tlaVarArr[0].setTranslationX(0.0f);
            tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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

    public final void D1(tla tlaVar, boolean z) {
        boolean z2 = tlaVar.b && this.d;
        y99 fastScroll = tlaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = tlaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            tlaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<y99, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new jg4(fastScroll));
                tlaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<y99, Float>) property, fastScroll.getAlpha(), 1.0f);
            tlaVar.c = ofFloat2;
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
        vja vjaVar = this.a0;
        if (vjaVar != null) {
            vjaVar.h();
            vjaVar.j();
        }
        l1(false);
        J1(z);
        jma jmaVar = this.U;
        if (jmaVar != null) {
            jmaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        o9b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        t9b t9bVar = (t9b) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ef7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = t9bVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        r7 r7Var = this.w0;
        if (r7Var != null) {
            boolean z = this.y1.getMessagesController().E2(this.m1) || e0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = xrb.z8;
                hf0 f0 = xrb.f0(c0(i), 5, -1);
                rsb M = vsb.M(i);
                r7Var.setBackground(f0);
                vsb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            r7Var = cpaVar.r().a(i, i2);
        } else {
            int i3 = xrb.z8;
            int c0 = c0(i3);
            int i4 = xrb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            s59 iconView = r7Var2.getIconView();
            trb trbVar = this.I1;
            if (iconView != null) {
                vsb.s(r7Var2.getIconView(), i4, trbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                rsb M = vsb.M(i3);
                r7Var2.setBackground(background);
                vsb.j(r7Var2, background, null, M, trbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        o9b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((t9b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ef7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            int M = hl.M(48.0f) + this.d2;
            jk3 jk3Var = this.S0;
            wjaVar.setPaddingTop(M + (jk3Var != null ? (int) jk3Var.c(hl.M(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            nma[] nmaVarArr = this.w1;
            if (nmaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (ig3.B(j2)) {
                return;
            }
            nmaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = nmaVarArr[i2].q;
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
            tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j2);
            if (j != 0 && eVar.getUserConfig().e() == j2) {
                tL_messages_getSearchResultsPositions.flags |= 4;
                tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new tp6(this, nmaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        wja wjaVar;
        zja zjaVar;
        B(true, true);
        s59 s59Var = this.v0;
        if (s59Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((wjaVar = this.b0) == null || !wjaVar.g()) && ((zjaVar = this.c0) == null || !zjaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        s59Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof tg5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        nma[] nmaVarArr = this.w1;
        if (i == 0) {
            byte b = nmaVarArr[0].q;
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
        nmaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, nmaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), nmaVarArr[i].p, null, null);
    }

    public final void H1(tla tlaVar) {
        boolean f1 = tlaVar.h.f1();
        if (f1) {
            tlaVar.h.setSectionsDrawBackground(this.c2);
        }
        tlaVar.setDrawPageBackground((!this.c2 || f1 || tlaVar.F == 15) ? false : true);
        if (tlaVar.F != 15) {
            tlaVar.setClipToOutline(false);
            tlaVar.setBackground(null);
            tlaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = tlaVar.P;
        if (drawable == null) {
            drawable = tlaVar.getBackground();
        }
        Drawable d = zp8.d(drawable, this.y1.getCurrentAccount(), this.m1, xrb.I.o());
        if (this.c2) {
            tlaVar.setBackground(null);
            tlaVar.setClipToOutline(false);
            tlaVar.setWallpaper(d);
        } else {
            tlaVar.setWallpaper(null);
            tlaVar.setBackground(d);
            tlaVar.setOutlineProvider(new yi((byte) 17));
            tlaVar.setClipToOutline(true);
        }
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        tla[] tlaVarArr = this.n0;
        motionEvent.offsetLocation(x - tlaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - tlaVarArr[0].getY()) - tlaVarArr[0].h.getFastScroll().getY());
        return tlaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(tla tlaVar) {
        int i = tlaVar.F;
        boolean z = i == 0 || j0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = rwe.d(-1, -1.0f, lq7.D1, f, f2, f3, f3);
        d.topMargin = X(tlaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = tlaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        tlaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        nma[] nmaVarArr = this.x1.n;
        if (nmaVarArr == null) {
            return false;
        }
        nma[] nmaVarArr2 = this.w1;
        if (i == 0) {
            nma nmaVar = nmaVarArr2[i];
            if (!nmaVar.h) {
                int[] iArr = nmaVar.f;
                int[] iArr2 = nmaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = nmaVarArr2[i].f;
            int[] iArr4 = nmaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        nmaVarArr2[i].a.addAll(nmaVarArr[i].a);
        nmaVarArr2[i].c.addAll(nmaVarArr[i].c);
        for (Map.Entry entry : nmaVarArr[i].d.entrySet()) {
            nmaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            nmaVarArr2[i].b[i2] = nmaVarArr[i].b[i2].clone();
            nma nmaVar2 = nmaVarArr2[i];
            int[] iArr5 = nmaVar2.j;
            nma nmaVar3 = nmaVarArr[i];
            iArr5[i2] = nmaVar3.j[i2];
            nmaVar2.i[i2] = nmaVar3.i[i2];
        }
        nmaVarArr2[i].e.addAll(nmaVarArr[i].e);
        return !nmaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return;
            }
            int childCount = tlaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = tlaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof sia) {
                    ((sia) childAt).b(false, z);
                } else if (childAt instanceof cna) {
                    ((cna) childAt).i(false, z);
                } else if (childAt instanceof via) {
                    ((via) childAt).f(false, z);
                } else if (childAt instanceof oia) {
                    ((oia) childAt).e(false, z);
                } else if (childAt instanceof gx2) {
                    ((gx2) childAt).c(false, z);
                } else if (childAt instanceof ag3) {
                    ((ag3) childAt).e0(false, z);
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
    public final boolean K(int i, xla xlaVar) {
        final ?? r15;
        xla xlaVar2;
        xla xlaVar3;
        s9b s9bVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        vja vjaVar;
        vja vjaVar2;
        ?? r11;
        byte b;
        String str;
        a8 a8Var;
        boolean z;
        xla xlaVar4;
        a8 a8Var2;
        a8 a8Var3;
        xma u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ef7 s1 = ef7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i2 = u1.b;
            xlaVar.Y(R.drawable.menu_add_stories, new cja(this, i2, b4), xd6.M0(2131744447, null), false, true);
            g(xlaVar, eVar, this.m1, i2);
            xlaVar.Y(R.drawable.tabs_reorder, new cja(this, i2, b3), xd6.M0(2131744439, null), false, true);
            xlaVar.Y(R.drawable.msg_delete, new cja(this, i2, b2), xd6.M0(2131744445, null), true, true);
            xlaVar.C();
            h(xlaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            wja wjaVar = this.b0;
            if (wjaVar != null) {
                px8 currentPage = wjaVar.getCurrentPage();
                v0b v0bVar = currentPage == null ? null : currentPage.e;
                if (v0bVar != null) {
                    long j2 = wjaVar.c;
                    int i3 = wjaVar.b;
                    boolean w = j2 == wec.h(i3).e() ? true : j2 >= 0 ? false : gd2.w(5, ef7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (v0bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = xlaVar.Y(R.drawable.menu_sort_value, new yaa(v0bVar, runnableArr, b7), xd6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (wjaVar.b()) {
                        xlaVar.Y(R.drawable.menu_folder_add, new yia(this, (byte) 10), xd6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (wjaVar.e.h()) {
                        if (!v0bVar.i().isEmpty() || currentPage.d) {
                            xlaVar.Y(R.drawable.tabs_reorder, new yia(this, b6), xd6.M0(2131749983, str), false, true);
                            xlaVar4 = xlaVar;
                        } else {
                            xlaVar4 = xlaVar;
                        }
                        z = true;
                    } else {
                        xlaVar4 = xlaVar;
                    }
                    if (z) {
                        xlaVar4.C();
                    }
                    a8 H = xlaVar4.H(xd6.M0(2131750146, str));
                    a8 H2 = xlaVar4.H(xd6.M0(2131750150, str));
                    a8 H3 = xlaVar4.H(xd6.M0(2131750145, str));
                    a8 H4 = xlaVar4.H(xd6.M0(2131750147, str));
                    if (w) {
                        xlaVar4.C();
                        a8 H5 = xlaVar4.H(xd6.M0(2131750152, str));
                        a8Var3 = xlaVar4.H(xd6.M0(2131750151, str));
                        a8Var2 = H5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    v0b v0bVar2 = v0bVar;
                    x5a x5aVar = new x5a(a8Var, v0bVar2, H, H2, H3, H4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = x5aVar;
                    x5aVar.run();
                    tx8.j(H, v0bVar2, runnableArr[0], 1);
                    tx8.j(H2, v0bVar2, runnableArr[0], 2);
                    tx8.j(H3, v0bVar2, runnableArr[0], 4);
                    tx8.j(H4, v0bVar2, runnableArr[0], 8);
                    if (w) {
                        tx8.j(a8Var4, v0bVar2, runnableArr[0], 256);
                        tx8.j(a8Var5, v0bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (vjaVar = this.a0) == null) {
            if (i == 11) {
                xlaVar.Y(R.drawable.msg_discussion, new yia(this, (byte) 7), xd6.M0(2131745584, null), false, true);
                xlaVar.C();
                xlaVar.Y(R.drawable.msg_home, new yia(this, b7), xd6.M0(2131754383, null), false, true);
                xlaVar.Y(R.drawable.msg_delete, new yia(this, (byte) 9), xd6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                xlaVar2 = xlaVar;
                xlaVar2.Y(R.drawable.menu_album_add, new yia(this, b5), xd6.M0(2131744456, null), false, true);
                xlaVar2.C();
            } else {
                xlaVar2 = xlaVar;
                r15 = 1;
            }
            h(xlaVar2);
            if (ig3.B(j)) {
                return r15;
            }
            if (X1 != null && X1.bot) {
                return r15;
            }
            xlaVar2.Y(R.drawable.msg_calendar2, new cja(this, i, r15), xd6.M0(2131752615, null), false, true);
            if (this.g1 == null || s0() || (M0 = ef7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                xlaVar3 = xlaVar;
            } else {
                xlaVar3 = xlaVar;
                xlaVar3.Y(R.drawable.msg_archive, new yia(this, b3), xd6.M0(2131747529, null), false, true);
            }
            nma[] nmaVarArr = this.w1;
            if (!j0) {
                nma nmaVar = nmaVarArr[0];
                if (!nmaVar.w || !nmaVar.v) {
                    boolean[] zArr = nmaVar.i;
                    if (zArr[0] && zArr[r15] && nmaVar.l) {
                        return r15;
                    }
                }
            }
            xlaVar3.C();
            final a8 H6 = xlaVar3.H(xd6.M0(2131748399, null));
            final a8 H7 = xlaVar3.H(xd6.M0(2131748398, null));
            if (!j0) {
                byte b8 = nmaVarArr[0].q;
                H6.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = nmaVarArr[0].q;
                H7.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                H6.setOnClickListener(new View.OnClickListener(this) { // from class: eja
                    public final /* synthetic */ yma b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b4;
                        final a8 a8Var6 = H7;
                        final a8 a8Var7 = H6;
                        final yma ymaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 1;
                                ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        yma ymaVar2 = ymaVar;
                                        switch (b12) {
                                            case 0:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ymaVar2.x();
                                                break;
                                            default:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ymaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 0;
                                ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        yma ymaVar2 = ymaVar;
                                        switch (b122) {
                                            case 0:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ymaVar2.x();
                                                break;
                                            default:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ymaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                H7.setOnClickListener(new View.OnClickListener(this) { // from class: eja
                    public final /* synthetic */ yma b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final a8 a8Var6 = H6;
                        final a8 a8Var7 = H7;
                        final yma ymaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 1;
                                ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        yma ymaVar2 = ymaVar;
                                        switch (b122) {
                                            case 0:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ymaVar2.x();
                                                break;
                                            default:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ymaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 0;
                                ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        yma ymaVar2 = ymaVar;
                                        switch (b122) {
                                            case 0:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ymaVar2.x();
                                                break;
                                            default:
                                                ymaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ymaVar2.x();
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
            final vma v1 = v1(i);
            if (v1 != null && (s9bVar = v1.s) != null) {
                H6.setChecked(s9bVar.n);
                H7.setChecked(v1.s.o);
            }
            final byte b10 = 0;
            H6.setOnClickListener(new View.OnClickListener(this) { // from class: dja
                public final /* synthetic */ yma b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final vma vmaVar = v1;
                    final a8 a8Var6 = H7;
                    final a8 a8Var7 = H6;
                    yma ymaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 1;
                            ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: fja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s9b s9bVar2;
                                    s9b s9bVar3;
                                    byte b13 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    vma vmaVar2 = vmaVar;
                                    switch (b13) {
                                        case 0:
                                            if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s9bVar2.n = z2;
                                                s9bVar2.o = z3;
                                                s9bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s9bVar3.n = z4;
                                                s9bVar3.o = z5;
                                                s9bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 0;
                            ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: fja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s9b s9bVar2;
                                    s9b s9bVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    vma vmaVar2 = vmaVar;
                                    switch (b132) {
                                        case 0:
                                            if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s9bVar2.n = z2;
                                                s9bVar2.o = z3;
                                                s9bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s9bVar3.n = z4;
                                                s9bVar3.o = z5;
                                                s9bVar3.d(true);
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
            final byte b11 = 1;
            H7.setOnClickListener(new View.OnClickListener(this) { // from class: dja
                public final /* synthetic */ yma b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final vma vmaVar = v1;
                    final a8 a8Var6 = H6;
                    final a8 a8Var7 = H7;
                    yma ymaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 1;
                            ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: fja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s9b s9bVar2;
                                    s9b s9bVar3;
                                    byte b132 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    vma vmaVar2 = vmaVar;
                                    switch (b132) {
                                        case 0:
                                            if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s9bVar2.n = z2;
                                                s9bVar2.o = z3;
                                                s9bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s9bVar3.n = z4;
                                                s9bVar3.o = z5;
                                                s9bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 0;
                            ymaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: fja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s9b s9bVar2;
                                    s9b s9bVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    vma vmaVar2 = vmaVar;
                                    switch (b132) {
                                        case 0:
                                            if (vmaVar2 != null && (s9bVar2 = vmaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                s9bVar2.n = z2;
                                                s9bVar2.o = z3;
                                                s9bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (vmaVar2 != null && (s9bVar3 = vmaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                s9bVar3.n = z4;
                                                s9bVar3.o = z5;
                                                s9bVar3.d(true);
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
        int itemsCount = vjaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
            r11 = 0;
            vjaVar2 = vjaVar;
            b = 5;
            xlaVar.Y(R.drawable.msg_addbot, new yia(this, (byte) 3), xd6.M0(2131746436, null), false, true);
        } else {
            vjaVar2 = vjaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !vjaVar2.d()) {
            xlaVar.Y(R.drawable.tabs_reorder, new yia(this, (byte) 4), xd6.M0(2131746409, r11), false, true);
        }
        if (itemsCount > 0) {
            xlaVar.Y(R.drawable.msg_select, new yia(this, b), xd6.M0(vjaVar2.d() ? 2131746407 : 2131746408, r11), false, true);
        }
        if (!TextUtils.isEmpty(vjaVar2.getCurrentLang())) {
            xlaVar.Y(R.drawable.msg_delete, new yia(this, (byte) 6), xd6.a0(r11, r11, 2131746410, p7c.K0(vjaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        float f2 = 0.0f;
        if (tlaVar != null && tlaVar.F == 11) {
            f2 = 0.0f + f;
        }
        tla tlaVar2 = tlaVarArr[0];
        if (tlaVar2 != null && tlaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final void L(int i, ra9 ra9Var, boolean z) {
        yla ylaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((e76) ra9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    ylaVar = null;
                    break;
                } else {
                    if (K0 <= ((yla) arrayList.get(i2)).b) {
                        ylaVar = (yla) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (ylaVar == null) {
                ylaVar = (yla) b00.g(1, arrayList);
            }
            if (ylaVar != null) {
                v0(i, ylaVar.d, ylaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        s9b s9bVar;
        s9b s9bVar2;
        this.K1.a();
        ila ilaVar = this.f0;
        if (ilaVar != null && (s9bVar2 = ilaVar.s) != null && s9bVar2 != null) {
            s9bVar2.z(ilaVar.w);
        }
        uja ujaVar = this.h0;
        if (ujaVar != null && (s9bVar = ujaVar.s) != null && s9bVar != null) {
            s9bVar.z(ujaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            wma wmaVar = ((xma) it.next()).c;
            s9b s9bVar3 = wmaVar.s;
            if (s9bVar3 != null && s9bVar3 != null) {
                s9bVar3.z(wmaVar.w);
            }
        }
    }

    public final void L1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        tla tlaVar = this.n0[1];
        boolean z = tlaVar != null && tlaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new x68((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(v43.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        tla[] tlaVarArr;
        tla tlaVar;
        int i;
        xa9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                tlaVarArr = this.n0;
                if (i2 >= tlaVarArr.length) {
                    tlaVar = null;
                    break;
                }
                tlaVar = tlaVarArr[i2];
                if (tlaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (tlaVar != null) {
                boolean j0 = j0(tlaVar.F);
                float f = this.q1;
                nma[] nmaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            nmaVarArr[0].g(false);
                        }
                        tlaVar.n.setVisibility(8);
                        tlaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new uka(this, tlaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new hq1(this, z, j0 ? 1 : 0, tlaVar));
                    ofFloat.setInterpolator(v43.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[j0 ? 1 : 0] = i3;
                if (!j0) {
                    qia.A(i3);
                } else if (W(tlaVar.F) >= 5) {
                    qia.E(this.t1);
                }
                for (int i4 = 0; i4 < tlaVarArr.length; i4++) {
                    tla tlaVar2 = tlaVarArr[i4];
                    if (tlaVar2 != null && tlaVar2.h != null && (((i = tlaVar2.F) == 0 || j0(i)) && (adapter = tlaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            nmaVarArr[0].g(false);
                        }
                        tlaVarArr[i4].n.setVisibility(8);
                        tlaVarArr[i4].x.x1(iArr[j0 ? 1 : 0]);
                        tlaVarArr[i4].h.c0();
                        tlaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            hl.W3(tlaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (int i5 = 0; i5 < tlaVarArr.length; i5++) {
                    tla tlaVar3 = tlaVarArr[i5];
                    if (tlaVar3.F == this.s1) {
                        View m = tlaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        tla tlaVar4 = tlaVarArr[i5];
                        tlaVar4.x.g1(this.s, (-tlaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void M0(int i, View view, a77 a77Var, int i2) {
        String str;
        if (a77Var == null || this.r1) {
            return;
        }
        zja zjaVar = this.c0;
        if (zjaVar == null || !zjaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !p()) {
                    return;
                }
                char c = a77.B0(a77Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(a77Var.e1());
                    if (!a77Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(a77Var.e1(), a77Var);
                    if (!a77Var.s(null, false)) {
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
                if (view instanceof sia) {
                    ((sia) view).b(sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                } else if (view instanceof dna) {
                    ((dna) view).b(0, sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                } else if (view instanceof via) {
                    ((via) view).f(sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                } else if (view instanceof oia) {
                    ((oia) view).e(sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                } else if (view instanceof gx2) {
                    ((gx2) view).c(sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                } else if (view instanceof cna) {
                    ((cna) view).i(sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0, true);
                }
            } else {
                fka fkaVar = this.u1;
                nma[] nmaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    nma nmaVar = nmaVarArr[i2];
                    int i5 = i - nmaVar.m;
                    if (i5 >= 0 && i5 < nmaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(nmaVarArr[i2].a, i5, this.m1, this.f1, this.G, fkaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof oia) {
                        ((oia) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = nmaVarArr[i2].a.indexOf(a77Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(se4.u(a77Var), 0, 0L, 0L, 0L, fkaVar);
                    } else {
                        PhotoViewer.r0().n1(nmaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, fkaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof sia) {
                        sia siaVar = (sia) view;
                        TLRPC.Document F0 = a77Var.F0();
                        if (siaVar.H) {
                            if (a77Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = nmaVarArr[i2].a.indexOf(a77Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(se4.u(a77Var), 0, 0L, 0L, 0L, fkaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(nmaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, fkaVar);
                                    return;
                                }
                            }
                            hl.r2(a77Var, eVar.getParentActivity(), eVar);
                        } else if (siaVar.G) {
                            eVar.getFileLoader().g(F0);
                            siaVar.f(true);
                        } else {
                            a77 message = siaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Y(F0, message, 0, 0);
                            siaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = a77.n1(a77Var.k) != null ? a77.n1(a77Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a77Var) == null) {
                                    eVar.createArticleViewer(false).L(a77Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                uv3.J0(eVar, a77Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((via) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                } else if (j0(i2)) {
                    vma v1 = v1(i2);
                    s9b s9bVar = v1 != null ? v1.s : null;
                    if (s9bVar == null) {
                        return;
                    }
                    jgb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = a77Var.e1();
                    hab a = hab.a(this.n0[0].h);
                    a.e = new pi9(s9bVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = hl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, s9bVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        s9b s9bVar;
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
            a77 a77Var = (a77) sparseArrayArr[0].valueAt(i);
            ila ilaVar = this.f0;
            if (ilaVar != null && (s9bVar = ilaVar.s) != null && !s9bVar.m(a77Var.e1())) {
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
            if (hl.P1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.D0.setTextSize(20);
            } else {
                this.D0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(a77 a77Var, View view, int i, boolean z) {
        zja zjaVar;
        final TL_stories.StoryItem storyItem;
        ila ilaVar;
        s9b s9bVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && a77Var != null && ((zjaVar = this.c0) == null || !zjaVar.f)) {
                hl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = a77.B0(a77Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(a77Var.e1(), a77Var);
                    if (!a77Var.s(null, false)) {
                        this.d1++;
                    }
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i2 = 0;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    j1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.Q0;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i3);
                        hl.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof sia) {
                        ((sia) view).b(true, true);
                    } else if (view instanceof dna) {
                        ((dna) view).b(i, true, true);
                    } else if (view instanceof via) {
                        ((via) view).f(true, true);
                    } else if (view instanceof oia) {
                        ((oia) view).e(true, true);
                    } else if (view instanceof gx2) {
                        ((gx2) view).c(true, true);
                    } else if (view instanceof cna) {
                        ((cna) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof cna) {
                    cna cnaVar = (cna) view;
                    cnaVar.k(cnaVar.r, cnaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = a77Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    jw5 L = jw5.L(eVar, view);
                    jw5 M = L.M();
                    M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(L, b), false);
                    M.k();
                    jw5.e(M, getStoriesController().A(j, true), hashSet, true, new oq9((Object) this, (Object) storyItem2, (Object) L, (byte) 20), new ku0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, xd6.M0(2131744454, null), new b10(L, M, (byte) 12), false);
                    L.k();
                    final yma ymaVar = this;
                    L.b(R.drawable.msg_select, xd6.M0(2131744438, null), new lja((Object) ymaVar, (Object) a77Var, (Object) view, i, (byte) 0), false);
                    final byte b3 = 3;
                    if (t0) {
                        int s1 = ymaVar.s1(ymaVar.getClosestTab());
                        String v = ymaVar.getStoriesController().v(s1, j);
                        L.b(R.drawable.tabs_reorder, xd6.M0(2131744439, null), new cja(ymaVar, s1, (byte) 4), false);
                        String M0 = xd6.M0(2131744440, null);
                        lja ljaVar = new lja((byte) 1, s1, (Serializable) v, (Object) this, (Object) storyItem2);
                        ymaVar = this;
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, M0, ljaVar, false);
                    } else {
                        storyItem = storyItem2;
                        if (ymaVar.getClosestTab() == 8 && (ilaVar = ymaVar.f0) != null && (s9bVar = ilaVar.s) != null) {
                            if (s9bVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, xd6.M0(2131744436, null), new Runnable(ymaVar) { // from class: kja
                                    public final /* synthetic */ yma b;

                                    {
                                        this.b = ymaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        yma ymaVar2 = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                                String M02 = xd6.M0(2131751444, null);
                                                id idVar = alertDialog$Builder.a;
                                                idVar.S = M02;
                                                idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                                alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                                idVar.show();
                                                idVar.h();
                                                break;
                                            case 1:
                                                ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                ymaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, xd6.M0(2131744441, null), new Runnable(ymaVar) { // from class: kja
                                    public final /* synthetic */ yma b;

                                    {
                                        this.b = ymaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        yma ymaVar2 = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                                String M02 = xd6.M0(2131751444, null);
                                                id idVar = alertDialog$Builder.a;
                                                idVar.S = M02;
                                                idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                                alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                                idVar.show();
                                                idVar.h();
                                                break;
                                            case 1:
                                                ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                ymaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, xd6.M0(2131744446, null), new Runnable(ymaVar) { // from class: kja
                            public final /* synthetic */ yma b;

                            {
                                this.b = ymaVar;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                yma ymaVar2 = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                        String M02 = xd6.M0(2131751444, null);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.S = M02;
                                        idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                        alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                        idVar.show();
                                        idVar.h();
                                        break;
                                    case 1:
                                        ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        ymaVar2.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, xd6.M0(2131751555, null), new Runnable(ymaVar) { // from class: kja
                        public final /* synthetic */ yma b;

                        {
                            this.b = ymaVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            yma ymaVar2 = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ymaVar2.I1, ymaVar2.getContext());
                                    String M02 = xd6.M0(2131751444, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M02;
                                    idVar.U = xd6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new oja(ymaVar2, storyItem3));
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), new qja((byte) 0));
                                    idVar.show();
                                    idVar.h();
                                    break;
                                case 1:
                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    ymaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    ymaVar2.C0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.Q = true;
                    L.R = (byte) 3;
                    Point point = hl.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.S = min;
                    L.T = (min << 2) / 3;
                    L.t = true;
                    L.a0 = true;
                    L.h0 = true;
                    L.c0();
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
        wja wjaVar;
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
        qma qmaVar;
        vka vkaVar = this.L0;
        if (vkaVar == null) {
            return;
        }
        boolean z11 = !this.G1.t() ? false : z;
        boolean z12 = (this.W == null || (qmaVar = this.x1) == null || !qmaVar.f) ? false : true;
        long j = this.m1;
        int i12 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.y1;
        if (i12 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().X1(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i13 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.h1) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i14 = ((ig3.D(j) || ig3.y(j)) && !ig3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || s0())) && i0()) ? i : 0;
        wja wjaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (wjaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.U1 == vkaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == vkaVar.d(8) ? i18 + 1 : i18;
                if (z13 != vkaVar.d(13)) {
                    i2++;
                }
                if (q0() != vkaVar.d(8)) {
                    i2++;
                }
                if (z14 == vkaVar.d(14) || (wjaVar2 != null && z14 && this.T1 != wjaVar2.getLastEmojisHash())) {
                    i2++;
                }
                s0 = s0();
                int i19 = 14;
                lla llaVar = this.d0;
                int[] iArr2 = this.a1;
                if (s0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (llaVar.d == null ? i : false) == vkaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == vkaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == vkaVar.d(i9) ? i24 + 1 : i24;
                    if (ig3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == vkaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == vkaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == vkaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == vkaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == vkaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != vkaVar.d(10) ? i32 + 1 : i32;
                    z3 = h0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != vkaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != vkaVar.d(12)) {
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
                        TransitionManager.beginDelayedTransition(vkaVar.getTabsContainer(), transitionSet);
                        vkaVar.V = vkaVar.w;
                        vkaVar.W = vkaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = vkaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (q0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, xd6.M0(2131746354, null)));
                        vkaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, xd6.M0(2131746411, str)));
                    } else if ((ig3.D(j) || ig3.y(j)) && !ig3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, xd6.M0(2131746446, null)));
                            vkaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, xd6.M0(2131746354, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, xd6.M0(2131746446, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = xd6.M0(2131746395, null);
                        HashMap hashMap = tx8.V;
                        v0b v0bVar = wjaVar2.d;
                        Object obj2 = "";
                        if (v0bVar == null) {
                            wjaVar = wjaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = v0bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(wec.t0), Long.valueOf(wjaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (v0bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                wjaVar = wjaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    wjaVar = wjaVar2;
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
                                    wjaVar2 = wjaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) hl.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) hl.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new hm(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.T1 = wjaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = wjaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = wjaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, xd6.M0(2131746411, null)));
                    }
                    int i35 = 2131745133;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, xd6.M0(2131745627, null)));
                        } else {
                            str3 = null;
                        }
                        if (llaVar.d != null) {
                            arrayList.add(new Pair(7, xd6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && llaVar.d == null) {
                                arrayList.add(new Pair(0, xd6.M0(2131745126, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, xd6.M0(2131745127, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, xd6.M0(2131745613, str4)));
                                    ef7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, xd6.M0(2131745134, null)));
                                } else {
                                    str5 = null;
                                }
                                if (ig3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, xd6.M0(2131745130, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, xd6.M0(2131745125, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, xd6.M0(2131745123, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, xd6.M0(2131745125, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, xd6.M0(2131745122, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, xd6.M0(2131745133, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, xd6.M0(2131745132, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, xd6.M0(i3 > 0 ? 2131745038 : 2131745034, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (ig3.B(j)) {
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
                    if (vkaVar.o0) {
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
                                        M0 = xd6.M0(2131745126, null);
                                    } else if (i36 == 1) {
                                        M0 = xd6.M0(2131745134, null);
                                    } else if (i36 == 2) {
                                        M0 = xd6.M0(2131745122, null);
                                    } else if (i36 == 3) {
                                        M0 = xd6.M0(2131745130, null);
                                    } else if (i36 == 4) {
                                        M0 = xd6.M0(2131745125, null);
                                    } else if (i36 == 5) {
                                        M0 = xd6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = xd6.M0(2131746354, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = xd6.M0(2131746395, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745133;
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
                                if (vkaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    vkaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.U1 = vkaVar.o0;
                vkaVar.c();
                S0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.U1 == vkaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == vkaVar.d(8)) {
        }
        if (z13 != vkaVar.d(13)) {
        }
        if (q0() != vkaVar.d(8)) {
        }
        if (z14 == vkaVar.d(14)) {
        }
        i2++;
        s0 = s0();
        int i192 = 14;
        lla llaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (s0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.U1 = vkaVar.o0;
        vkaVar.c();
        S0();
        C();
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        vja vjaVar;
        if (!l0()) {
            return xd6.M0(2131752990, null);
        }
        if (z && (vjaVar = this.a0) != null) {
            return vjaVar.getBotPreviewsSubtitle();
        }
        ila ilaVar = this.f0;
        if (ilaVar == null || ilaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < ilaVar.s.i.size(); i3++) {
                a77 a77Var = (a77) ilaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = a77Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (a77.J4(messageMedia.document)) {
                        i2++;
                    } else if (a77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return xd6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(xd6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(xd6.G(i2, "Videos", new Object[0]));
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
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[0];
        if (tlaVar == null) {
            return null;
        }
        int i = tlaVar.F;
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
                qia.A(R);
            } else if (W(tlaVarArr[0].F) >= 5 || t0(tlaVarArr[0].F)) {
                qia.E(R);
            }
            l(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, true));
    }

    public final tla P(int i) {
        int i2 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                return null;
            }
            tla tlaVar = tlaVarArr[i2];
            if (tlaVar != null && tlaVar.F == i) {
                return tlaVar;
            }
            i2++;
        }
    }

    public final void P0(float f) {
        tla[] tlaVarArr = this.n0;
        if (f != 1.0f || tlaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                tlaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() - (tlaVarArr[0].getMeasuredWidth() * f));
            } else {
                tlaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                tlaVarArr[1].setTranslationX((tlaVarArr[0].getMeasuredWidth() * f) - tlaVarArr[0].getMeasuredWidth());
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
                tla tlaVar = tlaVarArr[0];
                tlaVarArr[0] = tlaVarArr[1];
                tlaVarArr[1] = tlaVar;
                tlaVar.setVisibility(8);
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
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[0];
        if (tlaVar == null) {
            return null;
        }
        if (this.n1 && j0(tlaVar.F)) {
            return null;
        }
        int i = tlaVarArr[0].F;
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
                qia.A(R);
            } else if (W(tlaVarArr[0].F) >= 5 || t0(tlaVarArr[0].F)) {
                qia.E(R);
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
        return this.b2 + this.f2 + (z ? hl.M(52.0f) : 0);
    }

    public void S0() {
        boolean z = s0() || k0();
        tma tmaVar = this.h0.x;
        if (tmaVar != null) {
            tmaVar.b(z && getClosestTab() == 9);
        }
        tma tmaVar2 = this.f0.x;
        if (tmaVar2 != null) {
            tmaVar2.b(z && getClosestTab() == 8);
        }
        for (xma xmaVar : this.m2.values()) {
            wma wmaVar = xmaVar.c;
            if (wmaVar.s != null) {
                wmaVar.x.b(z && getClosestTab() == xmaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            ska skaVar = this.M0;
            r7Var.setSearchFieldHint(xd6.M0((skaVar != null && skaVar.a() && getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        return X(i) + hl.M(54.0f) + this.d2 + this.e2 + this.p2 + (i == 9 ? hl.M(64.0f) : 0);
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && f0(tlaVar.F)) {
            f2 = 0.0f + f;
        }
        tla tlaVar2 = tlaVarArr[0];
        return (tlaVar2 == null || !f0(tlaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(int i, long j, e eVar) {
        new c6a(eVar, j, this.p1[1], new pw7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && p0(tlaVar.F) && tlaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        tla tlaVar2 = tlaVarArr[0];
        return (tlaVar2 == null || !p0(tlaVar2.F) || tlaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(int i, long j, e eVar) {
        jj.s0(eVar, xd6.M0(2131751555, null), hl.T2(xd6.a0(null, null, 2131744444, getStoriesController().v(i, j))), xd6.M0(2131751555, null), true, new tb2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        vma v1;
        s9b s9bVar;
        if (!j0(i) || (v1 = v1(i)) == null || (s9bVar = v1.s) == null) {
            return 0;
        }
        return s9bVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        trb resourceProvider = eVar.getResourceProvider();
        lf lfVar = new lf((Object) this, j, i, (byte) 6);
        Pattern pattern = jj.a;
        jj.O(context, eVar, xd6.M0(2131744431, null), xd6.M0(2131744430, null), xd6.M0(2131744429, null), v, 12, xd6.M0(2131745997, null), resourceProvider, lfVar);
    }

    public final int X(int i) {
        zja zjaVar = this.c0;
        return (int) ((zjaVar == null || !(t0(i) || i == 8)) ? 0.0f : zjaVar.getVisibilityFactor() * hl.M(40.0f));
    }

    public final void X0(int i, boolean z) {
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr[0].F == i) {
            return;
        }
        tla tlaVar = tlaVarArr[1];
        tlaVar.F = i;
        tlaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = hl.E3(str);
        e eVar = this.y1;
        if (E3) {
            jj.n0(eVar, str, true, true);
        } else {
            n01.u(eVar.getParentActivity(), str);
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
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                break;
            }
            tla tlaVar = tlaVarArr[i2];
            if (tlaVar != null) {
                int i4 = tlaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = tlaVarArr[i2].getTranslationX();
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
        ila ilaVar = this.f0;
        if (ilaVar == null || ilaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
            b00.v(xd6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        s9b s9bVar = ilaVar.s;
        int i = s9bVar.c;
        ArrayList arrayList2 = s9bVar.g;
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
        boolean z3 = arrayList3.size() > ef7.s1(i).l4.y2.f();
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
                s9bVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ef7.s1(i).j1(s9bVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new hf2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            b00.v(xd6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            e31.b0(eVar).I(R.raw.ic_pin, hl.T2(xd6.G(arrayList.size(), "StoriesPinned", new Object[0])), xd6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            b00.v(xd6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), e31.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Ci));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.Ai));
        hashSet.add(Integer.valueOf(xrb.Bi));
        hashSet.add(Integer.valueOf(xrb.K6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.sj));
        hashSet.add(Integer.valueOf(xrb.zi));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.li));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.x7));
        hashSet.add(Integer.valueOf(xrb.t7));
        hashSet.add(Integer.valueOf(xrb.w7));
        hashSet.add(Integer.valueOf(xrb.be));
        hashSet.add(Integer.valueOf(xrb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                return f;
            }
            tla tlaVar = tlaVarArr[i2];
            if (tlaVar != null) {
                int i3 = tlaVar.F;
                if ((z && i == 8 && t0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(tlaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        tla tlaVar;
        vja vjaVar;
        int closestTab = getClosestTab();
        vka vkaVar = this.L0;
        int i = -1;
        int i2 = vkaVar.P.get(vkaVar.n + (z ? 1 : -1), -1);
        zja zjaVar = this.c0;
        if (zjaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                tmc tmcVar = zjaVar.b;
                i = tmcVar.c0.get(tmcVar.G + (z ? 1 : -1), -1);
            } else if (t0(i2) || i2 == 8) {
                i = zjaVar.getCurrentAlbumId();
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
                tla[] tlaVarArr = this.n0;
                tla tlaVar2 = tlaVarArr[0];
                if (tlaVar2 != null && tlaVar2.F == 13 && (vjaVar = this.a0) != null) {
                    uq0 uq0Var = vjaVar.n;
                    if (!z) {
                    }
                }
                tla tlaVar3 = tlaVarArr[0];
                wja wjaVar = this.b0;
                if (tlaVar3 != null && tlaVar3.F == 14 && wjaVar != null) {
                    uq0 uq0Var2 = wjaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (tlaVar = tlaVarArr[0]) == null || tlaVar.F != 13) && ((wjaVar == null || !wjaVar.g()) && (zjaVar == null || !zjaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    vkaVar.setEnabled(false);
                    tla tlaVar4 = tlaVarArr[1];
                    tlaVar4.F = i2;
                    tlaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth());
                    } else {
                        tlaVarArr[1].setTranslationX(-tlaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        trb trbVar = this.I1;
        return trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(xa9 xa9Var) {
        if (xa9Var instanceof sma) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (xa9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        hma hmaVar = this.Q;
        if (xa9Var == hmaVar) {
            hmaVar.r = null;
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
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dka dkaVar;
        a77 a77Var;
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
        fla flaVar;
        dka dkaVar2;
        int i7;
        int i8;
        dka dkaVar3;
        int i9 = lq7.V;
        xa9 xa9Var = this.R;
        xa9 xa9Var2 = this.P;
        mma mmaVar = this.M;
        xa9 xa9Var3 = this.O;
        xa9 xa9Var4 = this.N;
        e eVar = this.y1;
        hma hmaVar = this.Q;
        fla flaVar2 = this.K;
        long j = this.m1;
        tla[] tlaVarArr = this.n0;
        nma[] nmaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != nmaVarArr[intValue3].p) {
                if (this.x1 == null || !nmaVarArr[intValue3].a.isEmpty() || nmaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    xa9Var = flaVar2;
                } else if (intValue3 == 1) {
                    xa9Var = xa9Var4;
                } else if (intValue3 == 2) {
                    xa9Var = xa9Var3;
                } else if (intValue3 == 3) {
                    xa9Var = mmaVar;
                } else if (intValue3 == 4) {
                    xa9Var = xa9Var2;
                } else if (intValue3 != 5) {
                    xa9Var = intValue3 == 15 ? hmaVar : null;
                }
                if (xa9Var != null) {
                    for (int i10 = 0; i10 < tlaVarArr.length; i10++) {
                        tla tlaVar = tlaVarArr[i10];
                        if (tlaVar != null && (dkaVar2 = tlaVar.h) != null && dkaVar2.getAdapter() == xa9Var) {
                            tlaVarArr[i10].h.F0();
                        }
                    }
                    xa9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = ig3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                nmaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                xa9Var = flaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                xa9Var = xa9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                xa9Var = xa9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                xa9Var = mmaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                xa9Var = xa9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                xa9Var = hmaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                xa9Var = null;
            }
            int size2 = nmaVarArr[i7].a.size();
            if (xa9Var != null) {
                i8 = xa9Var.b();
                if (xa9Var instanceof ma9) {
                    ((ma9) xa9Var).L();
                }
            } else {
                i8 = 0;
            }
            nmaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    a77 a77Var2 = (a77) arrayList.get(size3);
                    if (nmaVarArr[i7].a(a77Var2, i11, r13, B)) {
                        sparseBooleanArray.put(a77Var2.e1(), r13);
                        nma nmaVar = nmaVarArr[i7];
                        int i12 = nmaVar.m - r13;
                        nmaVar.m = i12;
                        if (i12 < 0) {
                            nmaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                nmaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                nma nmaVar2 = nmaVarArr[i7];
                if (nmaVar2.l) {
                    nmaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    a77 a77Var3 = (a77) arrayList.get(i13);
                    if (nmaVarArr[i7].a(a77Var3, i11, r12, B)) {
                        sparseBooleanArray.put(a77Var3.e1(), true);
                        nma nmaVar3 = nmaVarArr[i7];
                        int i14 = nmaVar3.n - 1;
                        nmaVar3.n = i14;
                        if (i14 < 0) {
                            nmaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                nma nmaVar4 = nmaVarArr[i7];
                if (nmaVar4.o && nmaVar4.a.size() > 0) {
                    nma nmaVar5 = nmaVarArr[i7];
                    nmaVar5.k = ((a77) nmaVar5.a.get(0)).e1();
                }
                nmaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                nma nmaVar6 = nmaVarArr[i7];
                if (nmaVar6.i[i11]) {
                    int size4 = nmaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += nmaVarArr[i7].m;
                    }
                    nmaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                nma nmaVar7 = nmaVarArr[i7];
                if (nmaVar7.i[i11] && this.f1 != 0) {
                    nmaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, nmaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), nmaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (xa9Var != null) {
                dka dkaVar4 = null;
                for (int i16 = 0; i16 < tlaVarArr.length; i16++) {
                    tla tlaVar2 = tlaVarArr[i16];
                    if (tlaVar2 != null && (dkaVar3 = tlaVar2.h) != null && dkaVar3.getAdapter() == xa9Var) {
                        dka dkaVar5 = tlaVarArr[i16].h;
                        dkaVar5.F0();
                        dkaVar4 = dkaVar5;
                    }
                }
                int b = xa9Var.b();
                if (xa9Var != flaVar2) {
                    try {
                        xa9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (flaVar2.b() == i8) {
                    hl.W3(dkaVar4);
                } else {
                    flaVar2.f();
                }
                if (!nmaVarArr[i15].a.isEmpty() || nmaVarArr[i15].g) {
                    if (dkaVar4 != null && (xa9Var == flaVar2 || b >= i8)) {
                        i(dkaVar4, i8, sparseBooleanArray);
                    }
                } else if (dkaVar4 != null) {
                    i(dkaVar4, i8, sparseBooleanArray);
                }
                if (dkaVar4 != null && !nmaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (tlaVarArr[i17].F == 0) {
                                ((e76) dkaVar4.getLayoutManager()).g1(flaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            nma nmaVar8 = nmaVarArr[i15];
            if (nmaVar8.o) {
                if (nmaVar8.a.size() == 0) {
                    H0(i15);
                } else {
                    nmaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == lq7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = ig3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (gd2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        flaVar = flaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < nmaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (nmaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        flaVar2 = flaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (flaVar != null) {
                            flaVar.f();
                        }
                        if (xa9Var4 != null) {
                            xa9Var4.f();
                        }
                        if (xa9Var3 != null) {
                            xa9Var3.f();
                        }
                        if (mmaVar != null) {
                            mmaVar.X(false);
                        }
                        if (xa9Var2 != null) {
                            xa9Var2.f();
                        }
                        if (hmaVar != null) {
                            hmaVar.f();
                        }
                        if (xa9Var != null) {
                            xa9Var.f();
                        }
                        if (i18 == 0 || i18 == 1 || i18 == 2 || i18 == 4) {
                            G0(true);
                        }
                    }
                    P(i18);
                    return;
                }
                if (longValue2 != M0.id) {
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
                flaVar = flaVar2;
                if (i6 < size) {
                }
                i6++;
                flaVar2 = flaVar;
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
            boolean B2 = ig3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                a77 a77Var4 = (a77) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (a77.n1(a77Var4.k) == null || a77Var4.l5()) {
                    i4 = i20;
                } else {
                    int h0 = qu6.h0(a77Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    nma nmaVar9 = nmaVarArr[h0];
                    if (nmaVar9.l) {
                        z = z4;
                        if (nmaVar9.a(a77Var4, a77.B0(a77Var4.k) == j ? 0 : 1, true, B2)) {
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
                while (i21 < tlaVarArr.length) {
                    int i22 = tlaVarArr[i21].F;
                    xa9 xa9Var5 = i22 == 0 ? flaVar2 : i22 == z6 ? xa9Var4 : i22 == 2 ? xa9Var3 : i22 == 3 ? mmaVar : i22 == 4 ? xa9Var2 : i22 == 5 ? xa9Var : i22 == 15 ? hmaVar : null;
                    if (xa9Var5 != null) {
                        xa9Var5.b();
                        flaVar2.f();
                        xa9Var4.f();
                        xa9Var3.f();
                        mmaVar.X(false);
                        xa9Var2.f();
                        hmaVar.f();
                        xa9Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                N1(z6);
                return;
            }
            return;
        }
        if (i == lq7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (nma nmaVar10 : nmaVarArr) {
                    nmaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = lq7.h2;
        int i25 = lq7.f2;
        int i26 = lq7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((a77) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < tlaVarArr.length; i27++) {
                        int childCount = tlaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = tlaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof oia) {
                                oia oiaVar = (oia) childAt;
                                if (oiaVar.getMessage() != null) {
                                    oiaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < tlaVarArr.length; i29++) {
                tla tlaVar3 = tlaVarArr[i29];
                if (tlaVar3 != null && (dkaVar = tlaVar3.h) != null) {
                    int childCount2 = dkaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = tlaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof oia) {
                            oia oiaVar2 = (oia) childAt2;
                            if (oiaVar2.getMessage() != null) {
                                oiaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == lq7.A5) {
            s9b s9bVar = (s9b) objArr[0];
            ila ilaVar = this.f0;
            if (ilaVar == null || s9bVar != ilaVar.s) {
                uja ujaVar = this.h0;
                if (ujaVar == null || s9bVar != ujaVar.s) {
                    Iterator it = this.m2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        xma xmaVar = (xma) it.next();
                        if (xmaVar.c.s == s9bVar) {
                            i3 = xmaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            tla P = P(i3);
            if (P != null) {
                if (P.b != (s9bVar.g() > 0)) {
                    P.b = s9bVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                hl.q2(P.h);
                if (P.h.getLayoutManager() instanceof e76) {
                    ra9 ra9Var = P.h;
                    z(P, ra9Var, (e76) ra9Var.getLayoutManager());
                }
            }
            nla nlaVar = this.G1;
            if (nlaVar != null) {
                nlaVar.U();
                return;
            }
            return;
        }
        if (i == lq7.y5) {
            for (tla tlaVar4 : tlaVarArr) {
                if (tlaVar4 != null && tlaVar4.h != null && j0(tlaVar4.F)) {
                    if (!l0() || tlaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < tlaVar4.h.getChildCount(); i31++) {
                            View childAt3 = tlaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof cna) {
                                cna cnaVar = (cna) childAt3;
                                hn hnVar = cnaVar.O;
                                if (!cnaVar.e0 || (a77Var = cnaVar.n) == null || (storyItem = a77Var.l) == null || (storyViews = storyItem.views) == null) {
                                    cnaVar.M = false;
                                    hnVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    cnaVar.M = i32 > 0;
                                    hnVar.t(hl.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        hl.q2(tlaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == lq7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = lq7.h3;
        jma jmaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                jmaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == lq7.r) {
            jmaVar.F(true);
            return;
        }
        if (i == lq7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == lq7.Y3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                lla llaVar = this.d0;
                if (llaVar != null) {
                    TLRPC.ChatFull chatFull = llaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < llaVar.d.participants.participants.size(); i34++) {
                            llaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (tla tlaVar5 : tlaVarArr) {
                        if (tlaVar5.F == 7) {
                            hl.W3(tlaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < tlaVarArr.length; i35++) {
                if (tlaVarArr[i35].h.getAdapter() == hmaVar) {
                    dka dkaVar6 = tlaVarArr[i35].h;
                    ArrayList arrayList6 = hmaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        a77 a77Var5 = (a77) arrayList6.get(i36);
                        if (a77Var5 != null && a77Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = a77Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                a77.c6(tL_messageMediaPoll, pollResults);
                                hmaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vka vkaVar = this.L0;
        if (vkaVar != null) {
            canvas.save();
            canvas.translate(vkaVar.getX(), vkaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        rka rkaVar = this.U0;
        if (rkaVar != null) {
            int i = rkaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(rkaVar.getX(), rkaVar.getY());
                rkaVar.setDrawOverlay(true);
                rkaVar.draw(canvas);
                rkaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof tla) && this.g2 < this.e2) {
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
        tla[] tlaVarArr = this.n0;
        float top = tlaVarArr[0].getTop();
        zja zjaVar = this.c0;
        if (zjaVar != null && ((i = tlaVarArr[0].F) == 8 || t0(i))) {
            top -= zjaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + hl.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e(View view) {
        tla[] tlaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(tlaVarArr[0]), indexOfChild(tlaVarArr[1])) + 1, rwe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        a77 a77Var;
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
                if (num.intValue() > 0 && (a77Var = (a77) sparseArrayArr[i].get(num.intValue())) != null && (message = a77Var.k) != null && message.noforwards) {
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
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                return;
            }
            dka dkaVar = tlaVarArr[i2].h;
            if (dkaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < dkaVar.getChildCount(); i5++) {
                    View childAt = dkaVar.getChildAt(i5);
                    if (childAt instanceof cna) {
                        cna cnaVar = (cna) childAt;
                        int messageId = cnaVar.getMessageId();
                        i4 = cnaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof sia) {
                        sia siaVar = (sia) childAt;
                        int e1 = siaVar.getMessage().e1();
                        i4 = siaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof oia) {
                        oia oiaVar = (oia) childAt;
                        i3 = oiaVar.getMessage().e1();
                        i4 = oiaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = tlaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        vma v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((a77) v1.s.i.get(i8)).e1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        nma[] nmaVarArr = this.w1;
                        if (i6 < nmaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= nmaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((a77) nmaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = nmaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((e76) dkaVar.getLayoutManager()).g1(i, (-tlaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            tla tlaVar = tlaVarArr[i2];
                            tlaVar.r.g1(i, (-tlaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) xd6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new gn2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131744458, null));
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
        vka vkaVar;
        if (this.P1 || (vkaVar = this.L0) == null) {
            return;
        }
        vkaVar.g(null, i, vkaVar.Q.get(i));
    }

    public final void g(xla xlaVar, e eVar, long j, int i) {
        String p = j > 0 ? jfc.p(ef7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : gd2.K(ef7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        uv6.v(sb, ef7.s1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        xlaVar.Y(R.drawable.media_share, new oq9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 19), xd6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        hl.r(this.P0);
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            return;
        }
        fl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fl1Var, (Property<fl1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fl1Var, (Property<fl1, Float>) View.TRANSLATION_Y, (-hl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(v43.g);
        this.O0.addListener(new yka(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        vka vkaVar = this.L0;
        if (vkaVar != null) {
            vkaVar.i(f, t0(i) ? 8 : i);
        }
        zja zjaVar = this.c0;
        if (zjaVar != null) {
            tmc tmcVar = zjaVar.b;
            if (t0(i)) {
                tmcVar.g(f, s1(i));
            } else if (i == 8) {
                tmcVar.g(f, 0);
            }
        }
    }

    public SparseArray<a77> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        tla tlaVar;
        tla tlaVar2;
        s9b s9bVar;
        s9b s9bVar2;
        float f = 1.0f;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (tlaVar2 = tlaVarArr[1]) != null && tlaVar.w != null && tlaVar2.w != null) {
            int i = tlaVar.F;
            int i2 = tlaVar2.F;
            boolean z = t0(i) || i == 8;
            boolean z2 = t0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - tlaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - tlaVarArr[1].w.getVisibilityFactor();
                vma v1 = v1(tlaVarArr[0].F);
                if (i == 8 || (v1 != null && (s9bVar2 = v1.s) != null && s9bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                vma v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (s9bVar = v12.s) == null || s9bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return hl.S1(visibilityFactor, f, Math.abs(tlaVarArr[0].getTranslationX() / tlaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        tla[] tlaVarArr = this.n0;
        tla tlaVar = tlaVarArr[1];
        if (tlaVar != null && tlaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return tlaVarArr[1].F;
            }
            if (Math.abs(tlaVarArr[1].getTranslationX()) < tlaVarArr[1].getMeasuredWidth() / 2.0f) {
                return tlaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ra9 getCurrentListView() {
        gla glaVar;
        tla tlaVar = this.n0[0];
        int i = tlaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (glaVar = this.W) == null) ? tlaVar.h : glaVar.a.A0;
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

    public s59 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        zja zjaVar = this.c0;
        if (zjaVar != null && currentTabId == 8) {
            int currentAlbumId = zjaVar.getCurrentAlbumId();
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
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return f;
            }
            tla tlaVar = tlaVarArr[i];
            if (tlaVar != null) {
                f = ((1.0f - Math.abs(tlaVar.getTranslationX() / getWidth())) * tlaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.z6));
        int i = xrb.z8;
        arrayList.add(new xsb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new xsb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new xsb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = xrb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new xsb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (wsb) null, i2));
        arrayList.add(new xsb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (wsb) null, xrb.xi));
        vka vkaVar = this.L0;
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wi));
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.vi));
        arrayList.add(new xsb(vkaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.yi));
        rka rkaVar = this.U0;
        if (rkaVar != null) {
            arrayList.add(new xsb(rkaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.v7));
            arrayList.add(new xsb(rkaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.u7));
            arrayList.add(new xsb(rkaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.y7));
            arrayList.add(new xsb(rkaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.A7));
        }
        final int i3 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i3 >= tlaVarArr.length) {
                return arrayList;
            }
            wsb wsbVar = new wsb() { // from class: jja
                @Override // wsb
                public final void b() {
                    tla[] tlaVarArr2 = yma.this.n0;
                    int i4 = i3;
                    dka dkaVar = tlaVarArr2[i4].h;
                    if (dkaVar != null) {
                        int childCount = dkaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = tlaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof dna) {
                                dna dnaVar = (dna) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    dnaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof qy8) {
                                ((qy8) childAt).C(0);
                            } else if (childAt instanceof tec) {
                                ((tec) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // wsb
                public final void a(float f) {
                }
            };
            arrayList.add(new xsb(tlaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i6));
            arrayList.add(new xsb(tlaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
            int i4 = xrb.h6;
            arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, i4));
            arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, wsbVar, xrb.n6));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.O7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.P7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.Q7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.R7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.S7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.T7));
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, xrb.U7));
            int i5 = xrb.i7;
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_13, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
            int i6 = xrb.k7;
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_14, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
            arrayList.add(new xsb(tlaVarArr[i3].h, 8, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.qj));
            arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, i4));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_13, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_14, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_13, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_14, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i6));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_13, new Class[]{dna.class}, (Paint) null, (Drawable[]) null, wsbVar, i5));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_14, new Class[]{dna.class}, (Paint) null, (Drawable[]) null, wsbVar, i6));
            arrayList.add(new xsb(tlaVarArr[i3].h, 0, new Class[]{gx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (wsb) null, xrb.Ci));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_13, new Class[]{gx2.class}, (Paint) null, (Drawable[]) null, wsbVar, i5));
            arrayList.add(new xsb(tlaVarArr[i3].h, TLObject.FLAG_14, new Class[]{gx2.class}, (Paint) null, (Drawable[]) null, wsbVar, i6));
            arrayList.add(new xsb(tlaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (wsb) null, xrb.b7));
            arrayList.add(new xsb(tlaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
            arrayList.add(new xsb(tlaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(xla xlaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = xlaVar.Y(R.drawable.msg_zoomin, new Runnable(this) { // from class: hja
            public final /* synthetic */ yma b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                yma ymaVar = this.b;
                switch (b2) {
                    case 0:
                        ymaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        ymaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, xd6.M0(2131748396, null), false, false);
        final byte b2 = 1;
        viewArr[1] = xlaVar.Y(R.drawable.msg_zoomout, new Runnable(this) { // from class: hja
            public final /* synthetic */ yma b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                yma ymaVar = this.b;
                switch (b22) {
                    case 0:
                        ymaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        ymaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, xd6.M0(2131748395, null), false, false);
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
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                if (this.G == 0) {
                    lla llaVar = this.d0;
                    llaVar.d = chatFull;
                    llaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < tlaVarArr.length; i2++) {
                    tla tlaVar = tlaVarArr[i2];
                    if (tlaVar.F == 7 && tlaVar.h.getAdapter() != null) {
                        hl.q2(tlaVarArr[i2].h);
                    }
                }
                return;
            }
            tla tlaVar2 = tlaVarArr[i];
            if (tlaVar2.F == 7 && tlaVar2.h.getAdapter() != null && tlaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(dka dkaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = dkaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dkaVar.getChildAt(i2);
            if (childAt instanceof ul4) {
                view = childAt;
            }
        }
        if (view != null) {
            dkaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new ala(this, dkaVar, sparseBooleanArray, (ul4) view, i));
    }

    public boolean i0() {
        return !(this instanceof tg5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            if (wjaVar.M != i2 || wjaVar.N != i3) {
                wjaVar.M = i2;
                wjaVar.N = i3;
                wjaVar.setClipChildren(i2 == 0 && i3 == 0);
                wjaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                wjaVar.n();
            }
            F1();
        }
        for (tla tlaVar : this.n0) {
            if (tlaVar != null) {
                tlaVar.setClipChildren(false);
                H1(tlaVar);
                setPageOverscan(tlaVar.h);
                setPageOverscan(tlaVar.n);
                int paddingTop = tlaVar.h.getPaddingTop();
                dka dkaVar = tlaVar.h;
                int paddingLeft = dkaVar.getPaddingLeft();
                dka dkaVar2 = tlaVar.h;
                int T = T(tlaVar.F);
                dkaVar2.h3 = T;
                int paddingRight = tlaVar.h.getPaddingRight();
                dka dkaVar3 = tlaVar.h;
                int S = S(s0());
                dkaVar3.i3 = S;
                dkaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - tlaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    hl.K(tlaVar.h, new bja(tlaVar, paddingTop2, b));
                }
                tlaVar.w.setPadding(0, i, 0, i4);
                gla glaVar = this.W;
                if (glaVar != null && glaVar.getParent() == tlaVar) {
                    k1(hl.M(56.0f) + i, glaVar);
                }
                vja vjaVar = this.a0;
                if (vjaVar != null && vjaVar.getParent() == tlaVar) {
                    k1(i, vjaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        s59 s59Var = this.v0;
        if (s59Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || s59Var.getAnimatedDrawable().b0 >= 20) {
            s59Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            s59Var.getAnimatedDrawable().K(0);
        }
        s59Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        cpa cpaVar = this.I;
        if (cpaVar != null) {
            cpaVar.H(i, z);
        }
    }

    @Override // wf3
    public final void k(ag3 ag3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(ag3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        jgb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ag3Var.getDialogId();
        hab a = hab.a((ra9) ag3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? hl.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void l(int i) {
        int i2;
        tla P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.F0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            sla slaVar = P.n;
            if (j0) {
                slaVar.setAdapter(w1(this.s1));
            } else {
                slaVar.setAdapter(this.L);
            }
            sla slaVar2 = P.n;
            int paddingLeft = slaVar2.getPaddingLeft();
            sla slaVar3 = P.n;
            int T = T(P.F);
            slaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            sla slaVar4 = P.n;
            int S = S(s0());
            slaVar4.i3 = S;
            slaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                tla[] tlaVarArr = this.n0;
                if (i3 >= tlaVarArr.length) {
                    break;
                }
                tla tlaVar = tlaVarArr[i3];
                if (tlaVar != null && ((i2 = tlaVar.F) == 0 || j0(i2))) {
                    hl.W3(tlaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new uka(this, P, b));
            ofFloat.addListener(new mw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(v43.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = ef7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    public void l1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            cpa cpaVar = this.I;
            if (cpaVar != null) {
                if (z) {
                    M1();
                    cpaVar.L();
                } else {
                    cpaVar.x();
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
            this.R1.addListener(new a5a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override // wf3
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return gd2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((hl.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(hl.M(52.0f) + i + i2, this.N0);
        k1(hl.M(4.0f) + i + i2, this.M0);
        k1(hl.M(48.0f) + i + i2, this.c0);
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
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return false;
            }
            tla tlaVar = tlaVarArr[i];
            if (tlaVar != null) {
                dka dkaVar = tlaVar.h;
                if (dkaVar != null && dkaVar.e0()) {
                    return true;
                }
                sla slaVar = tlaVarArr[i].n;
                if (slaVar != null && slaVar.e0()) {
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
        tla P;
        yla ylaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && j0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        nma[] nmaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = nmaVarArr[0].e;
            int K0 = P.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        ylaVar = null;
                        break;
                    } else {
                        if (K0 <= ((yla) arrayList.get(i3)).b) {
                            ylaVar = (yla) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (ylaVar == null) {
                    ylaVar = (yla) b00.g(1, arrayList);
                }
                if (ylaVar != null) {
                    i2 = ylaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    l81 l81Var = new l81(nmaVarArr[0].q, i2, bundle);
                    l81Var.N = new d39(this, (byte) 10);
                    this.y1.presentFragment(l81Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        l81 l81Var2 = new l81(nmaVarArr[0].q, i2, bundle);
        l81Var2.N = new d39(this, (byte) 10);
        this.y1.presentFragment(l81Var2);
    }

    public final boolean o0() {
        wja wjaVar = this.b0;
        if (wjaVar != null && wjaVar.g()) {
            return true;
        }
        zja zjaVar = this.c0;
        return zjaVar != null && zjaVar.f;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        zja zjaVar = this.c0;
        if (s1 != i) {
            if (zjaVar != null) {
                zjaVar.b.e(i, zjaVar.d.i(i));
                return;
            }
            return;
        }
        zjaVar.setReorderingAlbums(true);
        xma t1 = t1(i);
        tla P = P(t1.a);
        if (P == null) {
            return;
        }
        dka dkaVar = P.h;
        for (int i2 = 0; i2 < dkaVar.getChildCount(); i2++) {
            View childAt = dkaVar.getChildAt(i2);
            if (childAt instanceof cna) {
                ((cna) childAt).l(true, true);
            }
        }
        wma wmaVar = t1.c;
        if (wmaVar != null && !wmaVar.y) {
            wmaVar.y = true;
        }
        G1(true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return;
            }
            dka dkaVar = tlaVarArr[i].h;
            if (dkaVar != null) {
                dkaVar.getViewTreeObserver().addOnPreDrawListener(new bla(this, i, b));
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
        yma ymaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        nla nlaVar = this.G1;
        int height = nlaVar.d() != null ? nlaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                ymaVar = this;
                i3 = i;
            } else if (childAt instanceof tla) {
                ymaVar = this;
                i3 = i;
                ymaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                dka dkaVar = ((tla) childAt).h;
                dkaVar.setPadding(0, dkaVar.f3, 0, dkaVar.g3);
            } else {
                ymaVar = this;
                i3 = i;
                i4 = i2;
                ymaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = ymaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = ymaVar;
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
                    ni5 ni5Var = this.H1;
                    if (ni5Var != null) {
                        ni5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= hl.M(90.0f) + this.d2) {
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
                    tla[] tlaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!b1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            tlaVarArr[0].setTranslationX(0.0f);
                            tlaVarArr[1].setTranslationX(this.k1 ? tlaVarArr[0].getMeasuredWidth() : -tlaVarArr[0].getMeasuredWidth());
                            g1(0.0f, tlaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= hl.a1(true, 0.3f) && Math.abs(x) > abs) {
                            b1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        tlaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            tlaVarArr[1].setTranslationX(x - tlaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / tlaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, tlaVarArr[1].F);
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
            TLRPC.User X1 = ef7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (s0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean p0(int i) {
        return i == 7 ? this.G1.W() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(boolean z) {
        tla[] tlaVarArr;
        tla tlaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                tlaVar = null;
                break;
            }
            int i2 = tlaVarArr[i].F;
            if (i2 == 0 || j0(i2)) {
                break;
            } else {
                i++;
            }
        }
        tlaVar = tlaVarArr[i];
        if (tlaVar != null) {
            int i3 = tlaVar.F;
            this.s1 = i3;
            boolean j0 = j0(i3);
            int[] iArr = this.p1;
            int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
            this.t1 = R;
            if (R != iArr[j0 ? 1 : 0]) {
                if (this.n1 && j0(this.s1)) {
                    return;
                }
                tlaVar.n.setVisibility(0);
                boolean j02 = j0(this.s1);
                sla slaVar = tlaVar.n;
                if (j02) {
                    slaVar.setAdapter(w1(this.s1));
                } else {
                    slaVar.setAdapter(this.L);
                }
                sla slaVar2 = tlaVar.n;
                slaVar2.setPadding(slaVar2.getPaddingLeft(), T(this.s1), tlaVar.n.getPaddingRight(), S(s0()));
                tlaVar.r.x1(R);
                tlaVar.n.c0();
                tlaVar.r.O = new tka(this, tlaVar, objArr == true ? 1 : 0);
                hl.W3(tlaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (tla tlaVar2 : tlaVarArr) {
                    if (tlaVar2.F == this.s1) {
                        tlaVar2.r.g1(this.s, this.w - tlaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof tg5);
    }

    public boolean q0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return;
            }
            int childCount = tlaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = tlaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof gx2) {
                    ImageReceiver photoImage = ((gx2) childAt).getPhotoImage();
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
                tla[] tlaVarArr = this.n0;
                float x = tlaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) tlaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new q79(this, (byte) 27));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], (Property<tla, Float>) property, 0.0f), ObjectAnimator.ofFloat(tlaVarArr[1], (Property<tla, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], (Property<tla, Float>) property, 0.0f), ObjectAnimator.ofFloat(tlaVarArr[1], (Property<tla, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = tlaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], (Property<tla, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(tlaVarArr[1], (Property<tla, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tlaVarArr[0], (Property<tla, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(tlaVarArr[1], (Property<tla, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (hl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(lq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new yka(this, b));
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
        tla tlaVar;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null) {
            boolean j0 = j0(tlaVar.F);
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
        xma u1 = u1(i);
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
                    nma[] nmaVarArr = this.w1;
                    if (i >= nmaVarArr.length) {
                        break;
                    }
                    if (nmaVarArr[i].b[1].size() == 0) {
                        nma nmaVar = nmaVarArr[i];
                        nmaVar.j[1] = this.g1.migrated_from_max_id;
                        nmaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        vka vkaVar = this.L0;
        if (vkaVar != null) {
            vkaVar.setInitialTabId(k0() ? 9 : 8);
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

    public void setForwardRestrictedHint(ni5 ni5Var) {
        this.H1 = ni5Var;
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
            tla[] tlaVarArr = this.n0;
            if (i5 >= tlaVarArr.length) {
                break;
            }
            tlaVarArr[i5].setTranslationY(this.O1);
            i5++;
        }
        jk3 jk3Var = this.S0;
        if (jk3Var == null) {
            rka rkaVar = this.U0;
            if (rkaVar != null) {
                rkaVar.setTranslationY(hl.M(48.0f) + i2);
            }
        } else if (jk3Var != null) {
            jk3Var.setTranslationY(this.O1);
        }
        this.R0 = i2;
        fl1 fl1Var = this.N0;
        fl1Var.setTranslationY((fl1Var.getTag() == null ? -hl.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(n05 n05Var) {
        this.h2 = n05Var;
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.setGlassEngine(n05Var);
        }
        for (tla tlaVar : this.n0) {
            if (tlaVar != null) {
                tlaVar.h.setCaptureSectionsDecoratorAllowed(true);
                n05Var.b(tlaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            tla[] tlaVarArr = this.n0;
            if (tlaVarArr != null) {
                for (tla tlaVar : tlaVarArr) {
                    if (tlaVar != null) {
                        dka dkaVar = tlaVar.h;
                        int paddingLeft = dkaVar.getPaddingLeft();
                        dka dkaVar2 = tlaVar.h;
                        int i2 = dkaVar2.f3;
                        int paddingRight = dkaVar2.getPaddingRight();
                        dka dkaVar3 = tlaVar.h;
                        int S = S(s0());
                        dkaVar3.i3 = S;
                        dkaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
            tla[] tlaVarArr = this.n0;
            if (i >= tlaVarArr.length) {
                return;
            }
            D1(tlaVarArr[i], true);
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
            tla[] tlaVarArr = this.n0;
            if (i2 >= tlaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, hl.M(tlaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            tlaVarArr[i2].w.setTranslationY(f);
            tlaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        vja vjaVar = this.a0;
        if (vjaVar != null) {
            vjaVar.setVisibleHeight(i);
        }
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        tla tlaVar;
        tla[] tlaVarArr = this.n0;
        if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (!this.n1 || !j0(tlaVar.F))) {
            boolean j0 = j0(tlaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final xma t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        xma xmaVar = (xma) hashMap.get(valueOf);
        if (xmaVar != null) {
            return xmaVar;
        }
        xma xmaVar2 = new xma(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), xmaVar2);
        this.n2.put(Integer.valueOf(xmaVar2.a), Integer.valueOf(i));
        return xmaVar2;
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        wja wjaVar = this.b0;
        if (wjaVar != null && wjaVar.g()) {
            return false;
        }
        zja zjaVar = this.c0;
        return ((zjaVar != null && zjaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final xma u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (xma) this.m2.get(num);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.J1.a(c0(xrb.d6));
            gd0 gd0Var = this.G0;
            if (gd0Var != null) {
                gd0Var.a(c0(xrb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(xrb.y8));
            }
            B1();
            invalidate();
            for (tla tlaVar : this.n0) {
                if (tlaVar != null && tlaVar.M) {
                    tlaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        nma[] nmaVarArr = this.w1;
        nmaVarArr[i].a.clear();
        nmaVarArr[i].b[0].clear();
        nmaVarArr[i].b[1].clear();
        nma nmaVar = nmaVarArr[i];
        nmaVar.j[0] = i2;
        nmaVar.i[0] = false;
        nmaVar.l = false;
        nmaVar.m = i3;
        nmaVar.n = (nmaVar.e() - i3) - 1;
        nma nmaVar2 = nmaVarArr[i];
        if (nmaVar2.n < 0) {
            nmaVar2.n = 0;
        }
        nmaVar2.k = i2;
        nmaVar2.o = true;
        nmaVar2.g = false;
        nmaVar2.p++;
        tla P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            tla[] tlaVarArr = this.n0;
            if (i4 >= tlaVarArr.length) {
                return;
            }
            tla tlaVar = tlaVarArr[i4];
            if (tlaVar.F == i) {
                tlaVar.x.g1(Math.min(nmaVarArr[i].e() - 1, nmaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final vma v1(int i) {
        xma u1;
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
        vja vjaVar;
        gla glaVar;
        wja wjaVar;
        tla[] tlaVarArr = this.n0;
        int length = tlaVarArr.length;
        for (int i = 0; i < length; i++) {
            tla tlaVar = tlaVarArr[i];
            if (tlaVar != null && tlaVar.getVisibility() == 0) {
                if (tlaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (xmc.c(tlaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        tlaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (tlaVar.F == 14 && (wjaVar = this.b0) != null && wjaVar.getParent() == tlaVar) {
                    for (View view : wjaVar.h.getViewPages()) {
                        if ((view instanceof px8) && view.getVisibility() == 0) {
                            wa waVar = ((px8) view).f;
                            uk0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    ra9 currentListView = (tlaVar.F == 12 && (glaVar = this.W) != null && glaVar.getParent() == tlaVar) ? glaVar.a.A0 : (tlaVar.F == 13 && (vjaVar = this.a0) != null && vjaVar.getParent() == tlaVar) ? vjaVar.getCurrentListView() : tlaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        uk0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final /* synthetic */ void w0(String str) {
        getStoriesController().q(this.m1, str, new sja(this, (byte) 0));
    }

    public final vma w1(int i) {
        xma u1;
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        yma ymaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        tla P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ed4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                ymaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new eb2((Object) ymaVar, (Object) view, (Object) P, (Object) bitmap2, (byte) 4)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new q79(P, (byte) 28)).setDuration(200L).start();
                qma qmaVar = ymaVar.x1;
                int[] iArr = qmaVar.c;
                arrayList = qmaVar.n[0].a;
                nma[] nmaVarArr = ymaVar.w1;
                nma nmaVar = nmaVarArr[0];
                int[] iArr2 = nmaVar.f;
                iArr2[1] = 0;
                b = nmaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                nmaVar.h = false;
                long j = ymaVar.m1;
                ymaVar.v0(0, !ig3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                ymaVar.G0(false);
                ymaVar.G1.U();
                boolean B = ig3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    a77 a77Var = (a77) arrayList.get(i);
                    nma nmaVar2 = nmaVarArr[0];
                    byte b2 = nmaVar2.q;
                    if (b2 == 0) {
                        nmaVar2.a(a77Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (a77.R3(a77Var.k)) {
                            nmaVarArr[0].a(a77Var, 0, false, B);
                        }
                    } else if (!a77.R3(a77Var.k)) {
                        nmaVarArr[0].a(a77Var, 0, false, B);
                    }
                }
            }
        }
        ymaVar = this;
        qma qmaVar2 = ymaVar.x1;
        int[] iArr3 = qmaVar2.c;
        arrayList = qmaVar2.n[0].a;
        nma[] nmaVarArr2 = ymaVar.w1;
        nma nmaVar3 = nmaVarArr2[0];
        int[] iArr22 = nmaVar3.f;
        iArr22[1] = 0;
        b = nmaVar3.q;
        if (b != 0) {
        }
        nmaVar3.h = false;
        long j2 = ymaVar.m1;
        ymaVar.v0(0, !ig3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        ymaVar.G0(false);
        ymaVar.G1.U();
        boolean B2 = ig3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, t9b t9bVar) {
        getStoriesController().b(t9bVar.a, this.m1, storyItem);
        hl.e3(new yaa((Object) this, (Object) t9bVar, (byte) 9), 100L);
    }

    public final int x1(xa9 xa9Var) {
        if (xa9Var == this.f0) {
            return 8;
        }
        if (xa9Var == this.h0) {
            return 9;
        }
        for (xma xmaVar : this.m2.values()) {
            if (xmaVar.c == xa9Var) {
                return xmaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        vka vkaVar = this.L0;
        if (vkaVar.d(vkaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = vkaVar.getFirstTabId();
        vkaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        z1(false);
    }

    public final /* synthetic */ void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new wu9(this, storyItem, (byte) 7));
    }

    public final int y1(xa9 xa9Var) {
        if (xa9Var == this.g0) {
            return 8;
        }
        if (xa9Var == this.i0) {
            return 9;
        }
        for (xma xmaVar : this.m2.values()) {
            if (xmaVar.d == xa9Var) {
                return xmaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, dka] */
    public final void z(tla tlaVar, ra9 ra9Var, e76 e76Var) {
        boolean z;
        int i;
        int i2;
        ub9 L;
        boolean z2;
        a77 a77Var;
        ?? r4;
        s9b s9bVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (ra9Var.getFastScroll() == null || !ra9Var.getFastScroll().n || currentTimeMillis - tlaVar.a >= 300) {
            tlaVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && tlaVar.F != 11) || tlaVar.F == 7) {
                return;
            }
            int K0 = e76Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(e76Var.M0() - K0) + 1;
            int b = ra9Var.getAdapter() == null ? 0 : ra9Var.getAdapter().b();
            int i3 = tlaVar.F;
            int[] iArr = this.p1;
            byte b2 = 6;
            nma[] nmaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = nmaVarArr[i3].d() + nmaVarArr[i3].a.size();
                nma nmaVar = nmaVarArr[i3];
                z = false;
                if (nmaVar.h && nmaVar.e.size() > 2 && tlaVar.F == 0 && nmaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((ra9Var.getMeasuredHeight() / (ra9Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((yla) nmaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((yla) nmaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < nmaVarArr[i3].m && nmaVarArr[0].m - i > measuredHeight)) {
                        o69 o69Var = new o69(this, i3, ra9Var, b2);
                        this.N1 = o69Var;
                        hl.d3(o69Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = tlaVar.F;
            if (i4 != 7) {
                boolean j0 = j0(i4);
                int i5 = tlaVar.F;
                if (j0) {
                    vma v1 = v1(i5);
                    if (v1 == null || (s9bVar = v1.s) == null || K0 + abs <= s9bVar.i() - iArr[1]) {
                        return;
                    }
                    v1.P();
                    return;
                }
                if (i5 == 6) {
                    if (abs > 0) {
                        mla mlaVar = this.S;
                        boolean z3 = mlaVar.h;
                        ArrayList arrayList = mlaVar.d;
                        if (z3 || mlaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        mlaVar.E(((TLRPC.Chat) b00.g(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i6 = -1;
                    while (true) {
                        int childCount = tlaVar.h.getChildCount();
                        r4 = tlaVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        tlaVar.h.getClass();
                        i6 = Math.max(RecyclerView.S(childAt), i6);
                        r2++;
                    }
                    xa9 adapter = r4.getAdapter();
                    kma kmaVar = this.V;
                    int i7 = i6 + 1;
                    if (adapter != kmaVar) {
                        if (i7 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i7 < kmaVar.h.size() + kmaVar.e.size() || kmaVar.s || kmaVar.r) {
                            return;
                        }
                        kmaVar.r = true;
                        kmaVar.F();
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
                if (abs + K0 > b - i8 || nmaVarArr[i9].o) {
                    nma nmaVar2 = nmaVarArr[i9];
                    if (!nmaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = nmaVarArr[0].q;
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
                        boolean[] zArr = nmaVar2.i;
                        if (!zArr[0]) {
                            nmaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.m1, 50, nmaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), nmaVarArr[i9].p, null, null);
                        } else if (this.f1 != 0 && !zArr[1]) {
                            nmaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.f1, 50, nmaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), nmaVarArr[i9].p, null, null);
                        }
                    }
                }
                int i11 = nmaVarArr[i9].m;
                if (i9 == 0) {
                    i11 = this.K.L(0);
                }
                if (K0 - i11 < i8 + 1) {
                    nma nmaVar3 = nmaVarArr[i9];
                    if (!nmaVar3.g && !nmaVar3.l && !nmaVar3.o) {
                        H0(tlaVar.F);
                    }
                }
                tla tlaVar2 = this.n0[0];
                if (tlaVar2.h == ra9Var) {
                    int i12 = tlaVar2.F;
                    if ((i12 != 0 && i12 != 5) || K0 == -1 || (L = ra9Var.L(K0)) == null) {
                        return;
                    }
                    int i13 = L.f;
                    if (i13 == 0 || i13 == 12) {
                        View view = L.a;
                        boolean z4 = view instanceof dna;
                        fl1 fl1Var = this.N0;
                        if (!z4) {
                            if (view instanceof gx2) {
                                fl1Var.i0(((gx2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        dna dnaVar = (dna) view;
                        if (dnaVar.e <= 0) {
                            a77Var = null;
                            z2 = false;
                        } else {
                            z2 = false;
                            a77Var = dnaVar.b[0];
                        }
                        if (a77Var != null) {
                            fl1Var.i0(a77Var.k.date, z2, true);
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, jw5 jw5Var, t9b t9bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(t9bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(t9bVar.a, j, storyItem);
            a0 = xd6.a0(null, null, 2131744380, t9bVar.b);
        } else {
            z9b storiesController = getStoriesController();
            int i = t9bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = xd6.a0(null, null, 2131744140, t9bVar.b);
        }
        e31.b0(this.y1).Q(R.raw.contact_check, 36, hl.T2(a0)).j();
        jw5Var.v();
    }

    public final void z1(boolean z) {
        tla[] tlaVarArr;
        tla[] tlaVarArr2;
        r7 r7Var;
        mb9 mb9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        mb9 mb9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        mb9 mb9Var3;
        int i4;
        int i5;
        boolean z6;
        mb9 mb9Var4;
        wja wjaVar = this.b0;
        if (wjaVar != null) {
            wjaVar.i();
        }
        int i6 = 0;
        while (true) {
            tlaVarArr = this.n0;
            if (i6 >= tlaVarArr.length) {
                break;
            }
            tlaVarArr[i6].h.F0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tlaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = hl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        xa9 adapter = tlaVarArr[z ? 1 : 0].h.getAdapter();
        xa9 xa9Var = this.f0;
        pw5 pw5Var = this.e0;
        if (adapter == xa9Var) {
            pw5Var.h(null);
        }
        boolean z7 = this.Y0;
        cpa cpaVar = this.I;
        nla nlaVar = this.G1;
        a aVar = this.H;
        hma hmaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            tla tlaVar = tlaVarArr[z ? 1 : 0];
            if (tlaVar.f == null) {
                tlaVar.f = new mb9();
            }
            tla tlaVar2 = tlaVarArr[z ? 1 : 0];
            mb9 mb9Var5 = tlaVar2.f;
            kma kmaVar = this.V;
            rla rlaVar = this.m0;
            vla vlaVar = this.k0;
            vla vlaVar2 = this.l0;
            vla vlaVar3 = this.j0;
            if (z) {
                int i8 = tlaVar2.F;
                if (i8 != 0) {
                    mb9Var4 = mb9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || nlaVar.W())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i9 = tlaVarArr[z ? 1 : 0].F;
                        if (i9 == 1) {
                            if (vlaVar3 != null) {
                                vlaVar3.G(obj, false);
                                if (adapter != vlaVar3) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (vlaVar2 != null) {
                                vlaVar2.G(obj, false);
                                if (adapter != vlaVar2) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (vlaVar != null) {
                                vlaVar.G(obj, false);
                                if (adapter != vlaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (rlaVar != null) {
                                rlaVar.F(obj, false);
                                if (adapter != rlaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(rlaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (kmaVar != null) {
                                kmaVar.E(this.Z0, obj);
                                if (adapter != kmaVar) {
                                    d1(adapter);
                                    tlaVarArr[z ? 1 : 0].h.setAdapter(kmaVar);
                                }
                            }
                        } else if (i9 == 15 && hmaVar != null && adapter != hmaVar) {
                            d1(adapter);
                            dka dkaVar = tlaVarArr[z ? 1 : 0].h;
                            hmaVar.r = dkaVar;
                            dkaVar.setAdapter(hmaVar);
                        }
                    }
                }
                this.Y0 = false;
                ska skaVar = this.M0;
                if (skaVar != null) {
                    skaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            mb9Var4 = mb9Var5;
            if (tlaVar2.h != null) {
                int i10 = tlaVar2.F;
                if (i10 == 1) {
                    if (adapter != vlaVar3) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar3);
                    }
                    vlaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != vlaVar2) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar2);
                    }
                    vlaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != vlaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(vlaVar);
                    }
                    vlaVar.f();
                } else if (i10 == 7) {
                    if (adapter != rlaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(rlaVar);
                    }
                    rlaVar.f();
                } else if (i10 == 11) {
                    if (adapter != kmaVar) {
                        d1(adapter);
                        tlaVarArr[z ? 1 : 0].h.setAdapter(kmaVar);
                    }
                    kmaVar.f();
                }
            }
            tlaVarArr2 = tlaVarArr;
            r7Var = r7Var2;
            mb9Var3 = mb9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            tla tlaVar3 = tlaVarArr[z ? 1 : 0];
            if (tlaVar3.e == null) {
                tlaVar3.e = new mb9();
            }
            tla tlaVar4 = tlaVarArr[z ? 1 : 0];
            mb9 mb9Var6 = tlaVar4.e;
            tlaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = tlaVarArr[z ? 1 : 0].F;
            if (i11 == 8 || t0(i11)) {
                layoutParams.topMargin = hl.M(I0());
            }
            dka dkaVar2 = tlaVarArr[z ? 1 : 0].h;
            int paddingLeft = dkaVar2.getPaddingLeft();
            tla tlaVar5 = tlaVarArr[z ? 1 : 0];
            tlaVarArr2 = tlaVarArr;
            dka dkaVar3 = tlaVar5.h;
            int T = T(tlaVar5.F);
            dkaVar3.h3 = T;
            int paddingRight = tlaVarArr2[z ? 1 : 0].h.getPaddingRight();
            dka dkaVar4 = tlaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            dkaVar4.i3 = S;
            dkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = tlaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            xa9 xa9Var2 = this.N;
            mla mlaVar = this.S;
            jma jmaVar = this.U;
            View view = this.a0;
            gla glaVar = this.W;
            r7Var = r7Var2;
            nma[] nmaVarArr = this.w1;
            if (i12 == 0) {
                xa9 xa9Var3 = this.K;
                if (adapter != xa9Var3) {
                    d1(adapter);
                    tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var3);
                }
                int i13 = -hl.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                nma nmaVar = nmaVarArr[0];
                boolean z8 = nmaVar.h && !nmaVar.e.isEmpty();
                i7 = iArr[0];
                tlaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                mb9Var = nmaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    nma nmaVar2 = nmaVarArr[1];
                    z3 = nmaVar2.h && !nmaVar2.e.isEmpty();
                    if (adapter != xa9Var2) {
                        d1(adapter);
                        tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var2);
                    }
                } else if (i12 == 2) {
                    nma nmaVar3 = nmaVarArr[2];
                    z3 = nmaVar3.h && !nmaVar3.e.isEmpty();
                    xa9 xa9Var4 = this.O;
                    if (adapter != xa9Var4) {
                        d1(adapter);
                        tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        xa9 xa9Var5 = this.M;
                        if (adapter != xa9Var5) {
                            d1(adapter);
                            tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var5);
                        }
                    } else if (i12 == 4) {
                        nma nmaVar4 = nmaVarArr[4];
                        z3 = nmaVar4.h && !nmaVar4.e.isEmpty();
                        xa9 xa9Var6 = this.P;
                        if (adapter != xa9Var6) {
                            d1(adapter);
                            tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            xa9 xa9Var7 = this.R;
                            if (adapter != xa9Var7) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != hmaVar) {
                                d1(adapter);
                                dka dkaVar5 = tlaVarArr2[z ? 1 : 0].h;
                                hmaVar.r = dkaVar5;
                                dkaVar5.setAdapter(hmaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != mlaVar) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(mlaVar);
                            }
                        } else if (i12 == 7) {
                            xa9 xa9Var8 = this.d0;
                            if (adapter != xa9Var8) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var8);
                            }
                        } else if (j0(i12)) {
                            xa9 v1 = v1(tlaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                tlaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                tlaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            tla tlaVar6 = tlaVarArr2[z ? 1 : 0];
                            if (tlaVar6.F != 9) {
                                pw5Var.h(tlaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = tlaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                xa9 xa9Var9 = this.T;
                                if (adapter != xa9Var9) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(xa9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != jmaVar) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(jmaVar);
                                    pw5 pw5Var2 = jmaVar.w;
                                    dka dkaVar6 = tlaVarArr2[z ? 1 : 0].h;
                                    jmaVar.s = dkaVar6;
                                    pw5Var2.h(dkaVar6);
                                }
                                mb9Var = jmaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (glaVar.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(glaVar);
                                    tlaVarArr2[z ? 1 : 0].addView(glaVar, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(hl.M(56.0f) + this.d2, glaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(view);
                                    tlaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    tlaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (wjaVar != null && wjaVar.getParent() != tlaVarArr2[z ? 1 : 0]) {
                                    hl.C2(wjaVar);
                                    tlaVarArr2[z ? 1 : 0].addView(wjaVar);
                                    tlaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        mb9Var = mb9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    mb9Var = mb9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                mb9Var = mb9Var6;
                z2 = true;
            }
            I1(tlaVarArr2[z ? 1 : 0]);
            if (z2) {
                tlaVarArr2[z ? 1 : 0].h.setSections(false);
                mb9Var2 = mb9Var;
            } else {
                dka dkaVar7 = tlaVarArr2[z ? 1 : 0].h;
                dkaVar7.getClass();
                mb9Var2 = mb9Var;
                vsb.l(dkaVar7, 20, xrb.i6, dkaVar7.o2);
                dkaVar7.U2 = false;
                dkaVar7.I2 = null;
                dkaVar7.J2 = null;
                dkaVar7.M2 = 0.0f;
                dkaVar7.N2 = null;
                dkaVar7.O2 = null;
                dkaVar7.K2 = null;
                da9 da9Var = dkaVar7.H2;
                if (da9Var != null) {
                    dkaVar7.t0(da9Var);
                    dkaVar7.H2 = null;
                }
                zj0 zj0Var = dkaVar7.S2;
                if (zj0Var != null) {
                    dkaVar7.t0(zj0Var);
                    dkaVar7.S2 = null;
                }
            }
            H1(tlaVarArr2[z ? 1 : 0]);
            tla tlaVar7 = tlaVarArr2[z ? 1 : 0];
            int i15 = tlaVar7.F;
            dka dkaVar8 = tlaVar7.h;
            if (i15 == 11) {
                dkaVar8.setItemAnimator(tlaVar7.d);
            } else {
                dkaVar8.setItemAnimator(null);
                if (jmaVar != null && tlaVarArr2[z ? 1 : 0].h == jmaVar.s) {
                    pw5 pw5Var3 = jmaVar.w;
                    jmaVar.s = null;
                    pw5Var3.h(null);
                }
            }
            if (glaVar != null && tlaVarArr2[z ? 1 : 0].F != 12 && glaVar.getParent() == tlaVarArr2[z ? 1 : 0]) {
                glaVar.a.onRemoveFromParent();
                tlaVarArr2[z ? 1 : 0].removeView(glaVar);
            }
            if (view != null && tlaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                tla tlaVar8 = tlaVarArr2[z ? 1 : 0];
                if (parent == tlaVar8) {
                    tlaVar8.removeView(view);
                }
            }
            if (wjaVar != null && tlaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = wjaVar.getParent();
                tla tlaVar9 = tlaVarArr2[z ? 1 : 0];
                if (parent2 == tlaVar9) {
                    tlaVar9.removeView(wjaVar);
                }
            }
            int i16 = tlaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = tlaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !nlaVar.W()) || (i5 = tlaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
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
                    if (!(cpaVar != null ? cpaVar.L : aVar.o0)) {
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
            int i17 = tlaVarArr2[z ? 1 : 0].F;
            if (i17 == 6) {
                if (!mlaVar.e && !mlaVar.h && mlaVar.d.isEmpty()) {
                    mlaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (j0(i17)) {
                    vma v12 = v1(tlaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        s9b s9bVar = v12.s;
                        v12.P();
                        tlaVarArr2[z ? 1 : 0].w.e(s9bVar != null && (s9bVar.k() || (d0() && s9bVar.g() > 0)), z);
                        z4 = (s9bVar == null || s9bVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = tlaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        nma nmaVar5 = nmaVarArr[i18];
                        if (!nmaVar5.g && !nmaVar5.i[0] && nmaVar5.a.isEmpty()) {
                            nmaVarArr[i18].g = true;
                            xa9Var2.f();
                            if (i18 == 0) {
                                byte b = nmaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), nmaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), nmaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i19 = tlaVarArr2[z ? 1 : 0].F;
            if (i19 == 8 || t0(i19)) {
                tla tlaVar10 = tlaVarArr2[z ? 1 : 0];
                pka pkaVar = tlaVar10.w;
                boolean t0 = t0(tlaVar10.F);
                int s1 = s1(tlaVarArr2[z ? 1 : 0].F);
                de0 de0Var = pkaVar.b;
                d51 d51Var = pkaVar.f;
                de0Var.setVisibility((t0 || r0() || l0()) ? 8 : 0);
                if (t0) {
                    d51Var.setVisibility(0);
                    d51Var.h(xd6.M0(2131744454, null), false);
                    i3 = 8;
                } else if (r0()) {
                    i3 = 8;
                    d51Var.setVisibility(8);
                } else {
                    i3 = 8;
                    pkaVar.setStickerType(11);
                    d51Var.setVisibility(!q0() ? 0 : 8);
                    d51Var.h(f(), false);
                }
                nta ntaVar = pkaVar.d;
                if (t0) {
                    ntaVar.setText(xd6.M0(2131744432, null));
                    pkaVar.e.setText(xd6.M0(2131744433, null));
                } else {
                    ntaVar.setText(xd6.M0(!q0() ? s0() ? 2131747899 : 2131747870 : 2131747927, null));
                    pkaVar.e.setText(s0() ? xd6.M0(2131747871, null) : "");
                }
                d51Var.setOnClickListener(new zw8(this, t0, s1, (byte) 1));
            } else {
                tla tlaVar11 = tlaVarArr2[z ? 1 : 0];
                if (tlaVar11.F == 9) {
                    if (r0()) {
                        tlaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        tlaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        tlaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        tlaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        tlaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        tlaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    tlaVarArr2[z ? 1 : 0].w.d.setText(xd6.M0(2131747969, null));
                    tlaVarArr2[z ? 1 : 0].w.e.setText(s0() ? xd6.M0(2131747970, null) : "");
                    tlaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new xia(this, (byte) 3));
                    i3 = 8;
                } else {
                    tlaVar11.w.b.setVisibility(0);
                    tlaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    tlaVarArr2[z ? 1 : 0].w.d.setText(xd6.M0(2131747890, null));
                    tlaVarArr2[z ? 1 : 0].w.e.setText(xd6.M0(2131745527, null));
                    i3 = 8;
                    tlaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            tlaVarArr2[z ? 1 : 0].h.setVisibility(0);
            mb9Var3 = mb9Var2;
        }
        int i20 = i7;
        tla tlaVar12 = tlaVarArr2[z ? 1 : 0];
        tlaVar12.b = z4;
        D1(tlaVar12, z5);
        tlaVarArr2[z ? 1 : 0].x.x1(i20);
        tlaVarArr2[z ? 1 : 0].h.c0();
        if (mb9Var3 != null) {
            tlaVarArr2[z ? 1 : 0].h.setRecycledViewPool(mb9Var3);
            tlaVarArr2[z ? 1 : 0].n.setRecycledViewPool(mb9Var3);
        }
        if (this.A0 == 2) {
            if (cpaVar != null ? cpaVar.L : aVar.o0) {
                this.C0 = true;
                if (cpaVar != null) {
                    cpaVar.o(true);
                } else {
                    aVar.o(true);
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

    public void J0(SparseArray sparseArray) {
    }

    public void K0() {
    }

    public void Q0() {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override // wf3
    public final void o(ag3 ag3Var) {
    }

    @Override // wf3
    public final void r() {
    }

    @Override // wf3
    public final void u(ag3 ag3Var) {
    }

    @Override // wf3
    public final void v(ag3 ag3Var) {
    }
}
