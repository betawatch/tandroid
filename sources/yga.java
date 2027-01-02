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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yga extends FrameLayout implements xue, fq7, bg3, u79 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final og3 j2 = new og3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = pm.M(7.0f);
    public static final int m2 = pm.M(7.0f) + pm.M(14.0f);
    public final yr1 A0;
    public final vja A1;
    public final pl1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final hea D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final gk3 G0;
    public long G1;
    public final aaa H;
    public final FrameLayout H0;
    public boolean H1;
    public final yfa I;
    public final y91 I0;
    public int I1;
    public final ci1 J;
    public final int J0;
    public final i88 J1;
    public final mga K;
    public final Paint K0;
    public g3b K1;
    public final nga L;
    public boolean L0;
    public float L1;
    public final ufa M;
    public boolean M0;
    public boolean M1;
    public final bfa N;
    public a69 N0;
    public SpannableStringBuilder N1;
    public final cfa O;
    public final int[] O0;
    public int O1;
    public final efa P;
    public int P0;
    public bn0 P1;
    public final wfa Q;
    public int Q0;
    public en0 Q1;
    public final zv5 R;
    public boolean R0;
    public boolean R1;
    public final vfa S;
    public final SparseArray[] S0;
    public int S1;
    public final vfa T;
    public int T0;
    public int T1;
    public final fga U;
    public boolean U0;
    public int U1;
    public final fga V;
    public long V0;
    public int V1;
    public final fga W;
    public nlb W0;
    public n15 W1;
    public x8d X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final cga a0;
    public boolean a1;
    public int a2;
    public final fl4 b;
    public final ega[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final sja f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final kfa g1;
    public int g2;
    public final zja h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final pga[] i1;
    public final p39 j0;
    public final sga j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final uga n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final al8 r;
    public final NumberTextView r0;
    public boolean r1;
    public final oga s;
    public final LinearLayout s0;
    public final zfa s1;
    public final ImageView t0;
    public yh5 t1;
    public final ye0 u0;
    public final ave u1;
    public final ArrayList v0;
    public final k25 v1;
    public final oga w;
    public final ArrayList w0;
    public final f8a w1;
    public final oga x;
    public final ArrayList x0;
    public boolean x1;
    public final kga y;
    public final ArrayList y0;
    public ArrayList y1;
    public final ofa z0;
    public ft8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v56 */
    public yga(Context context, long j, sga sgaVar, int i, ArrayList arrayList, nlb nlbVar, x8d x8dVar, int i3, int i4, e eVar, zfa zfaVar, int i5, ave aveVar, bn0 bn0Var) {
        super(context);
        float f;
        float f2;
        sja sjaVar;
        byte b;
        bn0 bn0Var2;
        byte b2;
        ?? r14;
        boolean z;
        ega egaVar;
        gfa gfaVar;
        k79 k79Var;
        t7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        igb igbVar;
        Context context2 = context;
        long j3 = j;
        nlb nlbVar2 = nlbVar;
        ave aveVar2 = aveVar;
        this.b0 = new ega[2];
        this.v0 = new ArrayList(10);
        this.w0 = new ArrayList(10);
        this.x0 = new ArrayList(10);
        this.y0 = new ArrayList(10);
        this.D0 = new hea(this, (byte) 15);
        this.E0 = new ArrayList();
        this.K0 = new Paint();
        this.Q0 = -1;
        this.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.d1 = false;
        this.e1 = false;
        this.f1 = new int[]{3, 3};
        this.g1 = new kfa(this);
        this.h1 = -5.0f;
        this.i1 = new pga[9];
        this.F1 = new SparseArray();
        this.I1 = -1;
        this.J1 = new i88(this, (byte) 24);
        this.L1 = 0.0f;
        this.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Y1 = new RectF();
        this.a2 = -1;
        this.b2 = new HashMap();
        this.c2 = new HashMap();
        this.f2 = true;
        k25 k25Var = new k25();
        this.v1 = k25Var;
        k25Var.a(e0(eve.X5));
        bn0 bn0Var3 = bn0Var == null ? new bn0(k25Var, k25Var, k25Var) : bn0Var;
        this.c = i5;
        this.u1 = aveVar2;
        fl4 fl4Var = new fl4(context2, aveVar2);
        this.b = fl4Var;
        fl4Var.setIsSingleCell(true);
        w8d b22 = eVar.getMessagesController().b2(Long.valueOf(j3));
        this.j1 = sgaVar;
        this.s1 = zfaVar;
        int[] iArr = sgaVar.c;
        bn0 bn0Var4 = bn0Var3;
        long j4 = sgaVar.s;
        this.d = j4;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j4 == 0 ? i : 0, iArr[7], iArr[8]};
        this.O0 = iArr2;
        upc upcVar = x8dVar != null ? x8dVar.main_tab : nlbVar2 != null ? nlbVar2.main_tab : null;
        if (i3 == 14 || i3 == 10 || i3 == 11 || i3 == 6) {
            this.P0 = i3;
        } else if (b22 != null && b22.bot && b22.bot_has_main_app && b22.bot_can_edit) {
            this.P0 = 13;
        } else if (x8dVar != null && (igbVar = x8dVar.bot_info) != null && igbVar.has_preview_medias) {
            this.P0 = 8;
        } else if (upcVar == upc.h && ((x8dVar != null && x8dVar.stories_pinned_available) || ((nlbVar2 != null && nlbVar2.stories_pinned_available) || z0()))) {
            this.P0 = 8;
        } else if (upcVar != upc.c || ((x8dVar == null || x8dVar.stargifts_count <= 0) && (nlbVar2 == null || nlbVar2.stargifts_count <= 0))) {
            if (upcVar == upc.a) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    this.P0 = 1;
                }
            } else {
                i6 = -1;
            }
            if (upcVar == upc.b && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                this.P0 = 5;
            } else if (upcVar == upc.d && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                this.P0 = 3;
            } else if (upcVar == upc.f && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                this.P0 = 4;
            } else if (upcVar == upc.n && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                this.P0 = 2;
            } else if ((x8dVar != null && x8dVar.stories_pinned_available) || ((nlbVar2 != null && nlbVar2.stories_pinned_available) || z0())) {
                this.P0 = getInitialTab();
            } else if ((x8dVar == null || x8dVar.stargifts_count <= 0) && (nlbVar2 == null || nlbVar2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i3 == -1 || j4 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = this.O0;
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
                    this.P0 = i13;
                } else {
                    this.P0 = i3;
                }
            } else {
                this.P0 = Q(lc2.V(eVar.getMessagesController().O0(Long.valueOf(-j3))));
                int[] iArr4 = sgaVar.a;
                this.Q0 = (iArr4[0] < 0 || iArr4[1] < 0) ? this.P0 : -1;
            }
        } else {
            this.P0 = 14;
        }
        a1(i3);
        this.W0 = nlbVar2;
        this.X0 = x8dVar;
        if (nlbVar2 != null) {
            this.V0 = -nlbVar2.migrated_from_chat_id;
        }
        this.c1 = j3;
        int i15 = 0;
        while (true) {
            pga[] pgaVarArr = this.i1;
            if (i15 >= pgaVarArr.length) {
                break;
            }
            pgaVarArr[i15] = new pga();
            this.i1[i15].j[0] = pth.B(this.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.i1[i15].j[1] = Integer.MAX_VALUE;
            L(i15);
            if (this.V0 != 0 && this.W0 != null && this.i1[i15].b[1].size() == 0) {
                pga pgaVar = this.i1[i15];
                pgaVar.j[1] = this.W0.migrated_from_max_id;
                pgaVar.i[1] = false;
            }
            i15++;
        }
        this.k1 = eVar;
        this.e = eVar.getActionBar();
        this.f = eVar.getSimpleActionBar();
        int[] iArr5 = this.f1;
        int g1 = g1() <= 0 ? yda.p1 : g1();
        iArr5[0] = g1 <= 6 ? Math.max(1, g1) : g1 == 7 ? 6 : 9;
        int[] iArr6 = this.f1;
        int g12 = g1() <= 0 ? yda.q1 : g1();
        int i16 = 6;
        if (g12 <= 6) {
            i16 = Math.max(1, g12);
        } else if (g12 != 7) {
            i16 = 9;
        }
        iArr6[1] = i16;
        jq7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar = new f8a(notificationCenter, this);
        f8aVar.d(jq7.X);
        f8aVar.d(jq7.v);
        f8aVar.d(1);
        f8aVar.d(jq7.J);
        f8aVar.d(jq7.h2);
        f8aVar.d(jq7.i2);
        f8aVar.d(jq7.j2);
        f8aVar.d(jq7.G5);
        f8aVar.d(jq7.E5);
        f8aVar.d(jq7.l3);
        f8aVar.d(jq7.m3);
        f8aVar.d(jq7.r);
        f8aVar.d(jq7.M3);
        f8aVar.d(jq7.d4);
        f8aVar.d(jq7.h1);
        this.w1 = f8aVar;
        for (int i17 = 0; i17 < 10; i17++) {
            if (i3 == 4) {
                kh4 kh4Var = new kh4(this, context2, aveVar2, (byte) 1);
                kh4Var.a0.b();
                this.x0.add(kh4Var);
            }
        }
        this.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        this.M0 = false;
        this.N0 = null;
        yr1 yr1Var = this.A0;
        if (yr1Var != null) {
            yr1Var.g(false);
        }
        this.L0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        this.p0 = drawable;
        fwe.x(this, drawable, eve.V6, aveVar2, PorterDuff.Mode.MULTIPLY);
        ofa ofaVar = this.z0;
        int currentTabId = ofaVar != null ? ofaVar.getCurrentTabId() : i3;
        this.z0 = H(context);
        for (int i18 = 1; i18 >= 0; i18--) {
            this.S0[i18].clear();
        }
        this.T0 = 0;
        this.E0.clear();
        mga mgaVar = this.K;
        if (mgaVar != null) {
            mgaVar.x.clear();
        }
        if (this instanceof ig5) {
            f = 10.0f;
        } else {
            sja sjaVar2 = this.f;
            if (sjaVar2 != null) {
                yja E = sjaVar2.E();
                a = E.a(0, R.drawable.outline_header_search);
                if (!o0() && !x0()) {
                    zja a2 = E.a(0, R.drawable.ic_ab_other);
                    this.h = a2;
                    a2.setContentDescription(md6.L0(2131754834));
                    a2.Z(false, false);
                }
                f = 10.0f;
            } else {
                t6 y = this.e.y();
                y.addOnLayoutChangeListener(new kx0(this, (byte) 4));
                f = 10.0f;
                if (this.c1 == this.k1.getUserConfig().e() && (this.k1 instanceof do6) && q()) {
                    this.d0 = y.a(11, R.drawable.outline_header_search);
                }
                a = y.a(0, 0);
            }
            t7 L = a.N().L(new m30(this, (byte) 23));
            this.e0 = L;
            yr1 yr1Var2 = this.A0;
            L.setSearchFieldHint(md6.L0((yr1Var2 != null && yr1Var2.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365));
            L.setContentDescription(md6.M0(2131745365, "Search"));
            if (this.f != null) {
                ((zja) L).Z(false, false);
            } else {
                L.setTranslationY(pm.M(f));
                setSearchItemVisibility(z0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        this.i0 = imageView;
        imageView.setContentDescription(md6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pm.M(f));
        imageView.setVisibility(4);
        if (this.f != null || o0() || x0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            this.e.addView(imageView, f2i.e(48, 56, 85));
            p39 p39Var = new p39(context2);
            this.j0 = p39Var;
            p39Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            p39Var.e(R.raw.options_to_search, 24, 24);
            p39Var.getAnimatedDrawable().J *= 2.0f;
            p39Var.getAnimatedDrawable().h = true;
            fwe.s(p39Var, eve.s8, aveVar2, PorterDuff.Mode.SRC_IN);
            p39Var.setVisibility(8);
            this.e.addView(p39Var, f2i.e(48, 56, 85));
        }
        imageView.setOnClickListener(new gea(this, (byte) 3));
        zja zjaVar = this.h;
        if (zjaVar != null) {
            zjaVar.setOnClickListener(new gea(this, (byte) 4));
        }
        t7 t7Var = this.e0;
        if (t7Var != null && this.f == null) {
            EditTextBoldCursor searchField = t7Var.getSearchField();
            int i19 = eve.A6;
            fwe.X(searchField, i19, aveVar2);
            fwe.D(searchField, eve.Bj, aveVar2);
            fwe.v(searchField, i19, aveVar2);
        }
        this.o0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.s0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context2);
        this.t0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        ye0 ye0Var = new ye0(true);
        this.u0 = ye0Var;
        imageView2.setImageDrawable(ye0Var);
        int i20 = eve.s8;
        ye0Var.a(e0(i20));
        int i21 = eve.t8;
        fwe.R(imageView2, eve.c0(e0(i21), 1), null, fwe.M(i21), aveVar2);
        imageView2.setContentDescription(md6.M0(2131751964, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.E0.add(imageView2);
        imageView2.setOnClickListener(new gea(this, (byte) 0));
        NumberTextView numberTextView = new NumberTextView(context2);
        this.r0 = numberTextView;
        byte b3 = 18;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pm.o());
        numberTextView.setTextColor(e0(i20));
        linearLayout.addView(numberTextView, f2i.m(1.0f, 0, -1, 18, 0, 0));
        this.E0.add(numberTextView);
        if (!pth.B(this.c1)) {
            if (!z0()) {
                this.l0 = F(context2, jq7.m1, R.drawable.msg_message, md6.L0(2131754873));
                this.k0 = F(context2, 100, R.drawable.msg_forward, md6.L0(2131750505));
            }
            t7 F = F(context2, jq7.n1, R.drawable.msg_pin, md6.L0(2131746776));
            this.m0 = F;
            F.setVisibility(8);
            t7 F2 = F(context2, jq7.o1, R.drawable.msg_unpin, md6.L0(2131743195));
            this.n0 = F2;
            F2.setVisibility(8);
            J1();
        }
        this.c0 = F(context2, 101, R.drawable.msg_delete, md6.M0(2131751521, "Delete"));
        this.n = new uga(this, context2);
        this.s = new oga(this, context2, 1);
        this.w = new oga(this, context2, 2);
        this.x = new oga(this, context2, 4);
        this.y = new kga(this, context2, this.k1.getCurrentAccount(), this.k1.getResourceProvider());
        this.H = new aaa(this, context2, (byte) 1);
        this.U = new fga(this, context2, 1);
        this.V = new fga(this, context2, 4);
        this.W = new fga(this, context2, 3);
        this.a0 = new cga(this, context2);
        this.I = new yfa(this, context2);
        this.J = new ci1(this, context2);
        this.K = new mga(this, context2);
        this.L = new nga(this, context2);
        if (!z0() && !l0() && this.d == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.k1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            ufa ufaVar = new ufa(this, context2, this.k1.getParentLayout(), bundle);
            this.M = ufaVar;
            long j5 = this.c1;
            bh1 bh1Var = ufaVar.a;
            bh1Var.w4 = j5;
            bh1Var.zb = true;
            ufaVar.setClipToOutline(true);
            ufaVar.setOutlineProvider(new jk(b3));
        }
        wfa wfaVar = new wfa(this, context2);
        this.Q = wfaVar;
        if (this.d == 0) {
            wfaVar.e = arrayList;
            wfaVar.d = currentTabId != 7 ? null : nlbVar2;
        }
        this.S = new vfa(this, context2, (byte) 0);
        this.R = new zv5(new xg4(this));
        this.T = new vfa(this, context2, (byte) 1);
        this.r = new al8(this, context2, (byte) 1);
        boolean p0 = p0();
        e eVar2 = this.k1;
        if (p0) {
            this.N = new bfa(this, context2, eVar2, this.c1);
        } else if ((eVar2 instanceof ProfileActivity) && (sjaVar = this.f) != null) {
            vja D = sjaVar.D(1592593678, md6.L0(2131745475), null, null);
            this.A1 = D;
            D.a(true, false);
            D.c(false, false);
        }
        if ((this.k1 instanceof ProfileActivity) && this.h0 == null && this.A1 == null && this.e != null) {
            TextView textView = new TextView(context2);
            this.h0 = textView;
            textView.setText(md6.L0(2131745475).toUpperCase());
            textView.setTypeface(pm.o());
            int i22 = eve.xi;
            fwe.X(textView, i22, aveVar2);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            fwe.R(textView, eve.c0(eve.q1(0.15f, e0(i22)), 3), null, fwe.K(0.15f, i22), aveVar2);
            textView.setPadding(pm.M(19.0f), 0, pm.M(19.0f), 0);
            this.e.addView(textView, f2i.e(-2, 56, 85));
            b = 1;
            textView.setOnClickListener(new gea(this, b));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            b = 1;
        }
        if (this.k1 instanceof ProfileActivity) {
            e eVar3 = this.k1;
            bn0 bn0Var5 = bn0Var4;
            boolean z2 = b;
            cfa cfaVar = new cfa(this, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) this.k1).a(), aveVar2, bn0Var5);
            aveVar2 = aveVar2;
            this.O = cfaVar;
            bn0 bn0Var6 = this.P1;
            if (bn0Var6 != null) {
                cfaVar.k(bn0Var6, this.Q1);
            }
            K1();
            this.P = new efa(this, context2, getStoriesController().A(this.c1, z2), new f8a(this, context2, eVar, aveVar2), aveVar2);
            bn0Var2 = bn0Var5;
            b2 = z2;
        } else {
            bn0Var2 = bn0Var4;
            b2 = b;
        }
        setWillNotDraw(false);
        int i23 = 0;
        int i24 = 0;
        int i25 = -1;
        byte b4 = b2;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i23 >= egaVarArr.length) {
                break;
            }
            if (i23 == 0 && (egaVar = egaVarArr[i23]) != null && (gfaVar = egaVar.s) != null) {
                i25 = gfaVar.K0();
                if (i25 == this.b0[i23].s.A() - b4 || (k79Var = (k79) this.b0[i23].h.N(i25)) == null) {
                    i25 = -1;
                } else {
                    i24 = k79Var.a.getTop();
                }
            }
            ffa ffaVar = new ffa(this, context2);
            addView(ffaVar, f2i.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
            if (i23 == b4) {
                ffaVar.setTranslationX(pm.q.x);
            }
            this.b0[i23] = ffaVar;
            ffaVar.R = aveVar2;
            gfa gfaVar2 = new gfa(this, ffaVar);
            ffaVar.s = gfaVar2;
            gfaVar2.O = new hfa(this, ffaVar, (byte) 0);
            this.b0[i23].d = new wb3();
            int i26 = i24;
            this.b0[i23].d.n(280L);
            this.b0[i23].d.o(q33.h);
            ega egaVar2 = this.b0[i23];
            egaVar2.d.m = false;
            egaVar2.h = new ifa(this, context, aveVar2, ffaVar, gfaVar2);
            this.b0[i23].h.setFastScrollEnabled(b4);
            this.b0[i23].h.setScrollingTouchSlop(b4);
            this.b0[i23].h.setPinnedSectionOffsetY(-pm.M(f2));
            this.b0[i23].h.setPadding(0, pm.M(54.0f), 0, 0);
            this.b0[i23].h.setItemAnimator(null);
            this.b0[i23].h.setClipToPadding(false);
            this.b0[i23].h.setSectionsType(2);
            this.b0[i23].h.setLayoutManager(gfaVar2);
            ega egaVar3 = this.b0[i23];
            egaVar3.addView(egaVar3.h, f2i.c(-1.0f, -1));
            this.b0[i23].h.i(new g4a(this, ffaVar));
            lu6 lu6Var = new lu6(this, ffaVar);
            f95 f95Var = new f95(ffaVar.h, lu6Var, k2);
            ffaVar.O = f95Var;
            ifa ifaVar = ffaVar.h;
            j95 j95Var = new j95(ifaVar, f95Var, lu6Var);
            ifaVar.s3 = f95Var;
            ifaVar.t3 = j95Var;
            ffaVar.h.k(ffaVar.O.d);
            int i27 = i23;
            int i28 = i25;
            context2 = context;
            this.b0[i23].h.setOnItemClickListener(new cp1(this, ffaVar, context2, j3, aveVar, (byte) 1));
            this.b0[i27].h.setOnScrollListener(new mfa(this, ffaVar, gfaVar2));
            this.b0[i27].h.setOnItemLongClickListener(new u38(this, ffaVar, (byte) 17));
            if (i27 == 0 && i28 != -1) {
                gfaVar2.g1(i28, i26);
            }
            ega egaVar4 = this.b0[i27];
            egaVar4.w = new nfa(context2, egaVar4.h);
            this.b0[i27].w.setVisibility(8);
            ega egaVar5 = this.b0[i27];
            egaVar5.h.K0(egaVar5.w, f2i.c(-1.0f, -1));
            this.b0[i27].n = new js0(this, context2, aveVar, ffaVar);
            ega[] egaVarArr2 = this.b0;
            egaVarArr2[i27].n.x = false;
            egaVarArr2[i27].n.setClipToOutline(true);
            this.b0[i27].n.setOutlineProvider(new jk((byte) 16));
            if (i27 != 0) {
                this.b0[i27].setVisibility(8);
            }
            ega egaVar6 = this.b0[i27];
            egaVar6.r = new y22(this, context2, egaVar6.n, aveVar, (byte) 2);
            this.b0[i27].r.d(8, false);
            this.b0[i27].r.setAnimateLayoutChange(true);
            this.b0[i27].r.a.addOnLayoutChangeListener(new fl1(this, (byte) 11));
            ega egaVar7 = this.b0[i27];
            egaVar7.addView(egaVar7.r, f2i.c(-1.0f, -1));
            this.b0[i27].r.setOnTouchListener(new a42((byte) 21));
            this.b0[i27].r.e(true, false);
            this.b0[i27].r.d.setText(md6.M0(2131747703, "NoResult"));
            this.b0[i27].r.f.setVisibility(8);
            this.b0[i27].r.e.setText(md6.L0(2131745336));
            this.b0[i27].r.f.setVisibility(8);
            ega egaVar8 = this.b0[i27];
            egaVar8.r.addView(egaVar8.n, f2i.d(-1, -1.0f, jq7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            ega egaVar9 = this.b0[i27];
            egaVar9.h.setEmptyView(egaVar9.r);
            this.b0[i27].h.x1(0, true);
            ega egaVar10 = this.b0[i27];
            egaVar10.x = new ox6(egaVar10.h, egaVar10.s);
            i23 = i27 + 1;
            aveVar2 = aveVar;
            i25 = i28;
            i24 = i26;
            b4 = 1;
            j3 = j;
        }
        efa efaVar = this.P;
        if (efaVar != null) {
            addView(efaVar, f2i.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        pl1 pl1Var = new pl1(context2);
        this.B0 = pl1Var;
        pl1Var.Z((int) (System.currentTimeMillis() / 1000), false, false);
        pl1Var.setAlpha(0.0f);
        pl1Var.setOverrideBackgroundColor(eve.hd);
        pl1Var.setTranslationY(-pm.M(48.0f));
        addView(pl1Var, f2i.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (ega egaVar11 : this.b0) {
            h79 fastScroll = egaVar11.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(bn0Var2, this.f != null ? n3h.m(aveVar) : n3h.o(aveVar));
            }
        }
        if (I()) {
            r14 = 0;
        } else {
            en0 m = this.f != null ? n3h.m(aveVar) : n3h.o(aveVar);
            gk3 gk3Var = new gk3(context2);
            this.G0 = gk3Var;
            int M = pm.M(11.0f);
            int i29 = m2;
            gk3Var.setPadding(M, i29, pm.M(11.0f), i29);
            zm0 b5 = bn0Var2.b(gk3Var, m);
            b5.s(pm.M(24.0f));
            b5.r(pm.M(7.0f));
            gk3Var.setBlurredBackground(b5);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.H0 = frameLayout;
            gk3Var.addView(frameLayout);
            gk3Var.j(frameLayout, true, false);
            gk3Var.setOnAnimatedHeightChangedListener(new hea(this, (byte) 0));
            y91 y91Var = new y91(this, context2, eVar, this, aveVar, (byte) 1);
            this.I0 = y91Var;
            frameLayout.addView(y91Var);
            gk3Var.setCallFragmentContextView(y91Var);
            addView(gk3Var, f2i.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            y91Var.setDelegate(new iea(this));
            zm0 b6 = bn0Var2.b(this.z0, m);
            qm8.s(b6, pm.M(18.0f), 6.666f);
            this.z0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
            this.z0.setClipToPadding(false);
            this.z0.setBackground(null);
            this.z0.setBlurredBackground(b6);
            this.z0.setOpen(false);
            addView(this.z0, f2i.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = getContext();
            e eVar4 = this.k1;
            yr1 yr1Var3 = new yr1(this, context3, eVar4, eVar4.getCurrentAccount(), l0() ? 0L : this.c1, aveVar, (byte) 1);
            this.A0 = yr1Var3;
            yr1Var3.d(bn0Var2, m);
            yr1Var3.setShown(0.0f);
            addView(yr1Var3, f2i.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (this.f == null) {
                zm0 b7 = bn0Var2.b(this.s0, m);
                qm8.s(b7, pm.M(18.0f), 6.666f);
                this.s0.setBackground(b7);
                z = false;
                this.s0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                addView(this.s0, f2i.e(-1, 50, 51));
            } else {
                z = false;
            }
            o();
            r14 = z;
        }
        T1(r14);
        E1(r14);
        B(r14, r14);
        if (this.O0[r14] >= 0) {
            N0(r14);
        }
        efa efaVar2 = this.P;
        if (efaVar2 == null || i4 <= 0) {
            return;
        }
        efaVar2.setInitialTabId(i4);
    }

    public static boolean A0(int i) {
        return (i & (-65536)) == 65536;
    }

    public static pj G(int i, long j, ave aveVar, Context context) {
        pj pjVar = new pj(context, aveVar);
        ImageView imageView = (ImageView) pjVar.d;
        TextView textView = (TextView) pjVar.c;
        if (i == 0) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747732, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747734, null));
            return pjVar;
        }
        if (i == 1) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747693, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747694, null));
            return pjVar;
        }
        if (i == 2) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747688, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747689, null));
            return pjVar;
        }
        if (i == 3) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747690, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747691, null));
            return pjVar;
        }
        if (i == 4) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747695, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747696, null));
            return pjVar;
        }
        if (i == 5) {
            if (pth.B(j)) {
                textView.setText(md6.M0(2131747692, null));
                return pjVar;
            }
            textView.setText(md6.M0(2131747744, null));
            return pjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(md6.M0(2131747742, null));
            return pjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return pjVar;
    }

    public static void L1(ffa ffaVar, int i) {
        int i3;
        int i4;
        if (!s0(ffaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            gfa gfaVar = ffaVar.s;
            b12 b12Var = ffaVar.N;
            int i5 = gfaVar.J;
            b12Var.e(i, f0(i5), i5, f0(i5));
            i3 = b12Var.d;
            i4 = b12Var.e;
        }
        if (ffaVar.h.getPaddingLeft() == i3 && ffaVar.h.getPaddingRight() == i4) {
            return;
        }
        ifa ifaVar = ffaVar.h;
        ifaVar.setPadding(i3, ifaVar.getPaddingTop(), i4, ffaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof bha) {
            return ((bha) view).getMessageId();
        }
        if (view instanceof aea) {
            return ((aea) view).getMessage().j1();
        }
        if (view instanceof wda) {
            return ((wda) view).getMessage().j1();
        }
        return 0;
    }

    public static upc a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return upc.e;
        }
        if (i == 1) {
            return upc.a;
        }
        if (i == 2) {
            return upc.n;
        }
        if (i == 3) {
            return upc.d;
        }
        if (i == 4) {
            return upc.f;
        }
        if (i == 5) {
            return upc.b;
        }
        if (i == 8) {
            return upc.h;
        }
        if (i != 14) {
            return null;
        }
        return upc.c;
    }

    public static int b0(upc upcVar) {
        if (upcVar == upc.h) {
            return 8;
        }
        if (upcVar == upc.e) {
            return 0;
        }
        if (upcVar == upc.c) {
            return 14;
        }
        if (upcVar == upc.f) {
            return 4;
        }
        if (upcVar == upc.n) {
            return 2;
        }
        if (upcVar == upc.d) {
            return 3;
        }
        if (upcVar == upc.a) {
            return 1;
        }
        return upcVar == upc.b ? 5 : -1;
    }

    public static int f0(int i) {
        return pm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (lc2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private wga getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o3b getStoriesController() {
        return rd7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(a89 a89Var) {
        int i = 0;
        if (a89Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = a89Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof bha) {
            a89Var.getLayoutManager().getClass();
            i = ((l89) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean n0(int i) {
        return i == 8 || i == 9 || A0(i);
    }

    public static void r1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean s0(ega egaVar) {
        ifa ifaVar;
        return (egaVar == null || (ifaVar = egaVar.h) == null || !(ifaVar.getAdapter() instanceof uga)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        sja sjaVar = this.f;
        if (sjaVar != null) {
            sjaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(dga dgaVar) {
        if (!this.R1 || dgaVar == null) {
            return;
        }
        dgaVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dgaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            dgaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        vja vjaVar = this.A1;
        if (vjaVar != null) {
            vjaVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new rea(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static void t1(ega egaVar, pga[] pgaVarArr, boolean z) {
        iy9 iy9Var;
        if (!z) {
            if (egaVar.H == null || (iy9Var = egaVar.I) == null) {
                return;
            }
            pm.r(iy9Var);
            egaVar.I.run();
            egaVar.I = null;
            egaVar.H = null;
            return;
        }
        if (yda.r1 <= 0 || egaVar.H != null || egaVar.J || egaVar.h.getFastScroll() == null || !egaVar.h.getFastScroll().e0 || egaVar.h.getFastScroll().getVisibility() != 0 || pgaVarArr[0].c() < 50) {
            return;
        }
        int i = yda.r1;
        int i3 = i - 1;
        if (i != i3) {
            yda.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", yda.r1).apply();
        }
        egaVar.J = true;
        Context context = egaVar.getContext();
        eg8 eg8Var = new eg8(context, (byte) 12);
        TextView textView = new TextView(context);
        vd4.v(14.0f, 2131744931, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = eve.ag;
        fwe.X(textView, i4, null);
        int M = pm.M(6.0f);
        int i5 = eve.bg;
        ShapeDrawable Z = eve.Z(M, eve.v0(null, i5, false));
        bwe M2 = fwe.M(i5);
        eg8Var.setBackground(Z);
        fwe.j(eg8Var, Z, M2, null, null);
        eg8Var.addView(textView, f2i.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        eea eeaVar = new eea(context);
        eeaVar.a = new Random();
        Paint paint = new Paint(1);
        eeaVar.b = paint;
        Paint paint2 = new Paint(1);
        eeaVar.c = paint2;
        eeaVar.f = 1.0f;
        eeaVar.h = 0.0f;
        paint.setColor(im2.p(eve.v0(null, i4, false), 76));
        paint2.setColor(eve.v0(null, i4, false));
        Paint paint3 = new Paint();
        eeaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, pm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        eeaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        eg8Var.addView(eeaVar, f2i.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        egaVar.H = eg8Var;
        egaVar.addView(eg8Var, f2i.c(-2.0f, -2));
        egaVar.H.setAlpha(0.0f);
        egaVar.H.setScaleX(0.8f);
        egaVar.H.setScaleY(0.8f);
        egaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        egaVar.invalidate();
        iy9 iy9Var2 = new iy9((Object) egaVar, (Object) eg8Var, (byte) 15);
        egaVar.I = iy9Var2;
        pm.i3(iy9Var2, 4000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(ega egaVar, a89 a89Var, h66 h66Var) {
        int i;
        int i3;
        boolean[] zArr;
        z89 N;
        ifa ifaVar;
        g3b g3bVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (a89Var.getFastScroll() == null || !a89Var.getFastScroll().n || currentTimeMillis - egaVar.a >= 300) {
                egaVar.a = currentTimeMillis;
                if (this.M0 && this.L0 && egaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (egaVar.y != 7) {
                    int K0 = h66Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(h66Var.M0() - K0) + 1;
                    int b = a89Var.getAdapter() == null ? 0 : a89Var.getAdapter().b();
                    int i5 = egaVar.y;
                    int[] iArr = this.f1;
                    pga[] pgaVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        pga pgaVar = pgaVarArr[i5];
                        b = pgaVar.a.size() + pgaVar.m;
                        pga pgaVar2 = pgaVarArr[i5];
                        if (pgaVar2.h && pgaVar2.e.size() > 2 && egaVar.y == 0 && pgaVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((a89Var.getMeasuredHeight() / (a89Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((iga) pgaVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((iga) pgaVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < pgaVarArr[i5].m && pgaVarArr[0].m - i > measuredHeight)) {
                                ft8 ft8Var = new ft8((Object) this, i5, (Object) a89Var, (byte) 9);
                                this.z1 = ft8Var;
                                pm.h3(ft8Var);
                                return;
                            }
                        }
                    }
                    int i6 = egaVar.y;
                    if (i6 != 7) {
                        boolean n0 = n0(i6);
                        int i7 = egaVar.y;
                        if (n0) {
                            wga C1 = C1(i7);
                            if (C1 == null || (g3bVar = C1.s) == null || K0 + abs <= g3bVar.i() - iArr[1]) {
                                return;
                            }
                            C1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                yfa yfaVar = this.I;
                                boolean z = yfaVar.h;
                                ArrayList arrayList = yfaVar.d;
                                if (z || yfaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                yfaVar.E(((jlb) b50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = egaVar.h.getChildCount();
                                ifaVar = egaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = ifaVar.getChildAt(i9);
                                egaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            d89 adapter = ifaVar.getAdapter();
                            nga ngaVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != ngaVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < ngaVar.h.size() + ngaVar.e.size() || ngaVar.s || ngaVar.r) {
                                    return;
                                }
                                ngaVar.r = true;
                                ngaVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || pgaVarArr[i13].o) {
                            pga pgaVar3 = pgaVarArr[i13];
                            if (!pgaVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = pgaVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = pgaVar3.i;
                                            if (zArr[0]) {
                                                pgaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, pgaVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), pgaVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                pgaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, pgaVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), pgaVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = pgaVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = pgaVar3.i;
                                    if (zArr[0]) {
                                    }
                                } else {
                                    i8 = 2;
                                    if (i7 == 1) {
                                        i3 = 1;
                                    } else {
                                        if (i7 != 2) {
                                            i4 = 4;
                                            if (i7 != 4) {
                                                i3 = i7 == 5 ? 5 : i7 == 15 ? 8 : 3;
                                            }
                                            i3 = i4;
                                        }
                                        i3 = i8;
                                    }
                                    zArr = pgaVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = pgaVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            pga pgaVar4 = pgaVarArr[i13];
                            if (!pgaVar4.g && !pgaVar4.l && !pgaVar4.o) {
                                O0(egaVar.y);
                            }
                        }
                        ega egaVar2 = this.b0[0];
                        if (egaVar2.h == a89Var) {
                            int i15 = egaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = a89Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof cha;
                                pl1 pl1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof ew2) {
                                        pl1Var.Z(((ew2) view).getDate(), false, true);
                                    }
                                } else {
                                    cha chaVar = (cha) view;
                                    n57 n57Var = chaVar.e <= 0 ? null : chaVar.b[0];
                                    if (n57Var != null) {
                                        pl1Var.Z(n57Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final xga A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        xga xgaVar = (xga) hashMap.get(valueOf);
        if (xgaVar != null) {
            return xgaVar;
        }
        xga xgaVar2 = new xga(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), xgaVar2);
        this.c2.put(Integer.valueOf(xgaVar2.a), Integer.valueOf(i));
        return xgaVar2;
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !v0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((zja) t7Var).Z(z4 && q() && (w0(closestTab) || (closestTab == 11 && l0())), z);
            }
            zja zjaVar = this.h;
            if (zjaVar != null) {
                if (z4 && q() && !o0() && i0(closestTab)) {
                    z3 = true;
                }
                zjaVar.Z(z3, z2);
            }
        }
    }

    public final boolean B0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || A0(getClosestTab())) && this.r1)) {
            return false;
        }
        cfa cfaVar = this.O;
        if (cfaVar != null && cfaVar.h()) {
            return false;
        }
        efa efaVar = this.P;
        return ((efaVar != null && efaVar.f) || t0() || this.Z0) ? false : true;
    }

    public final xga B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (xga) this.b2.get(num);
    }

    public final void C() {
        float abs;
        float measuredWidth;
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[0];
        if (egaVar == null || egaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        efa efaVar = this.P;
        if (efaVar != null) {
            char c = (!n0(egaVar.y) || egaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (egaVarArr[1].getVisibility() == 0 ? (!n0(egaVarArr[1].y) || egaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = egaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                efaVar.setTranslationX(measuredWidth);
            } else {
                efaVar.setTranslationX(egaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(efaVar.getTranslationX()) / efaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < egaVarArr.length; i++) {
                if (egaVarArr[i].getVisibility() == 0) {
                    ifa ifaVar = egaVarArr[i].h;
                    View childAt = ifaVar.getChildCount() == 0 ? null : ifaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (egaVarArr[i].getTranslationX() / egaVarArr[i].getMeasuredWidth())) * (egaVarArr[i].e() ? Math.max(-pm.M(48.0f), egaVarArr[i].d() - ifaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - ifaVar.getPaddingTop() : ifaVar.getChildCount() == 0 ? 0.0f : -pm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / pm.O(48.0f)));
            float V1 = pm.V1(0.9f, 1.0f, l);
            efaVar.setAlpha(l);
            efaVar.setScaleX(V1);
            efaVar.setScaleY(V1);
            efaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        gk3 gk3Var = this.G0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        pga[] pgaVarArr = this.i1;
        pgaVarArr[i].a.clear();
        pgaVarArr[i].b[0].clear();
        pgaVarArr[i].b[1].clear();
        pga pgaVar = pgaVarArr[i];
        pgaVar.j[0] = i3;
        pgaVar.i[0] = false;
        pgaVar.l = false;
        pgaVar.m = i4;
        pgaVar.n = (pgaVar.c() - i4) - 1;
        pga pgaVar2 = pgaVarArr[i];
        if (pgaVar2.n < 0) {
            pgaVar2.n = 0;
        }
        pgaVar2.k = i3;
        pgaVar2.o = true;
        pgaVar2.g = false;
        pgaVar2.p++;
        ega R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i5 >= egaVarArr.length) {
                return;
            }
            ega egaVar = egaVarArr[i5];
            if (egaVar.y == i) {
                egaVar.s.g1(Math.min(pgaVarArr[i].c() - 1, pgaVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final wga C1(int i) {
        xga B1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (!A0(i) || (B1 = B1(i)) == null) {
            return null;
        }
        return B1.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.Z0) {
            return false;
        }
        boolean z = this.b1;
        ega[] egaVarArr = this.b0;
        if (!z) {
            if (Math.abs(egaVarArr[1].getTranslationX()) < 1.0f) {
                egaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                egaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            a1(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(egaVarArr[0].getTranslationX()) < 1.0f) {
            egaVarArr[0].setTranslationX(0.0f);
            egaVarArr[1].setTranslationX(egaVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
            animatorSet = this.Y0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Y0 = null;
            }
            this.Z0 = false;
        }
        a1(getTabProgress());
        return this.Z0;
    }

    public final /* synthetic */ void D0(String str) {
        getStoriesController().q(this.c1, str, new xea(this, (byte) 0));
    }

    public final int D1(d89 d89Var) {
        if (d89Var == this.S) {
            return 8;
        }
        if (d89Var == this.T) {
            return 9;
        }
        for (xga xgaVar : this.b2.values()) {
            if (xgaVar.c == d89Var) {
                return xgaVar.a;
            }
        }
        return -1;
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        Q0(sparseArrayArr[0]);
        bfa bfaVar = this.N;
        if (bfaVar != null) {
            bfaVar.h();
            bfaVar.j();
        }
        s1(false);
        P1(z);
        mga mgaVar = this.K;
        if (mgaVar != null) {
            mgaVar.x.clear();
        }
        return true;
    }

    public final void E0(i0d i0dVar, h3b h3bVar) {
        getStoriesController().b(h3bVar.a, this.c1, i0dVar);
        pm.i3(new iy9((Object) this, (Object) h3bVar, (byte) 17), 100L);
    }

    public final void E1(boolean z) {
        ega[] egaVarArr;
        ega[] egaVarArr2;
        t7 t7Var;
        r89 r89Var;
        boolean z2;
        boolean z3;
        boolean z4;
        r89 r89Var2;
        int i;
        int i3;
        int i4;
        boolean z5;
        r89 r89Var3;
        int i5;
        int i6;
        boolean z6;
        r89 r89Var4;
        w();
        cfa cfaVar = this.O;
        if (cfaVar != null) {
            cfaVar.j();
        }
        int i7 = 0;
        while (true) {
            egaVarArr = this.b0;
            if (i7 >= egaVarArr.length) {
                break;
            }
            egaVarArr[i7].h.I0();
            i7++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) egaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        d89 adapter = egaVarArr[z ? 1 : 0].h.getAdapter();
        d89 d89Var = this.S;
        zv5 zv5Var = this.R;
        if (adapter == d89Var) {
            zv5Var.h(null);
        }
        boolean z7 = this.M0;
        sja sjaVar = this.f;
        zfa zfaVar = this.s1;
        a aVar = this.e;
        kga kgaVar = this.y;
        t7 t7Var2 = this.e0;
        int i8 = 100;
        if (z7 && this.L0) {
            ega egaVar = egaVarArr[z ? 1 : 0];
            if (egaVar.f == null) {
                egaVar.f = new r89();
            }
            ega egaVar2 = egaVarArr[z ? 1 : 0];
            r89 r89Var5 = egaVar2.f;
            nga ngaVar = this.L;
            cga cgaVar = this.a0;
            fga fgaVar = this.V;
            fga fgaVar2 = this.W;
            fga fgaVar3 = this.U;
            if (z) {
                int i9 = egaVar2.y;
                if (i9 != 0) {
                    r89Var4 = r89Var5;
                    if (i9 != 2 && i9 != 5 && i9 != 6 && (i9 != 7 || zfaVar.q0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i10 = egaVarArr[z ? 1 : 0].y;
                        if (i10 == 1) {
                            if (fgaVar3 != null) {
                                fgaVar3.G(obj, false);
                                if (adapter != fgaVar3) {
                                    k1(adapter);
                                    egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar3);
                                }
                            }
                        } else if (i10 == 3) {
                            if (fgaVar2 != null) {
                                fgaVar2.G(obj, false);
                                if (adapter != fgaVar2) {
                                    k1(adapter);
                                    egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar2);
                                }
                            }
                        } else if (i10 == 4) {
                            if (fgaVar != null) {
                                fgaVar.G(obj, false);
                                if (adapter != fgaVar) {
                                    k1(adapter);
                                    egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar);
                                }
                            }
                        } else if (i10 == 7) {
                            if (cgaVar != null) {
                                cgaVar.F(obj, false);
                                if (adapter != cgaVar) {
                                    k1(adapter);
                                    egaVarArr[z ? 1 : 0].h.setAdapter(cgaVar);
                                }
                            }
                        } else if (i10 == 11) {
                            if (ngaVar != null) {
                                ngaVar.E(this.N0, obj);
                                if (adapter != ngaVar) {
                                    k1(adapter);
                                    egaVarArr[z ? 1 : 0].h.setAdapter(ngaVar);
                                }
                            }
                        } else if (i10 == 15 && kgaVar != null && adapter != kgaVar) {
                            k1(adapter);
                            ifa ifaVar = egaVarArr[z ? 1 : 0].h;
                            kgaVar.r = ifaVar;
                            ifaVar.setAdapter(kgaVar);
                        }
                    }
                }
                this.M0 = false;
                yr1 yr1Var = this.A0;
                if (yr1Var != null) {
                    yr1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            r89Var4 = r89Var5;
            if (egaVar2.h != null) {
                int i11 = egaVar2.y;
                if (i11 == 1) {
                    if (adapter != fgaVar3) {
                        k1(adapter);
                        egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar3);
                    }
                    fgaVar3.f();
                } else if (i11 == 3) {
                    if (adapter != fgaVar2) {
                        k1(adapter);
                        egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar2);
                    }
                    fgaVar2.f();
                } else if (i11 == 4) {
                    if (adapter != fgaVar) {
                        k1(adapter);
                        egaVarArr[z ? 1 : 0].h.setAdapter(fgaVar);
                    }
                    fgaVar.f();
                } else if (i11 == 7) {
                    if (adapter != cgaVar) {
                        k1(adapter);
                        egaVarArr[z ? 1 : 0].h.setAdapter(cgaVar);
                    }
                    cgaVar.f();
                } else if (i11 == 11) {
                    if (adapter != ngaVar) {
                        k1(adapter);
                        egaVarArr[z ? 1 : 0].h.setAdapter(ngaVar);
                    }
                    ngaVar.f();
                }
            }
            egaVarArr2 = egaVarArr;
            t7Var = t7Var2;
            r89Var3 = r89Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i4 = 8;
        } else {
            ega egaVar3 = egaVarArr[z ? 1 : 0];
            if (egaVar3.e == null) {
                egaVar3.e = new r89();
            }
            ega egaVar4 = egaVarArr[z ? 1 : 0];
            r89 r89Var6 = egaVar4.e;
            egaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i12 = egaVarArr[z ? 1 : 0].y;
            if (i12 == 8 || A0(i12)) {
                layoutParams.topMargin = pm.M(P0());
            }
            ifa ifaVar2 = egaVarArr[z ? 1 : 0].h;
            int paddingLeft = ifaVar2.getPaddingLeft();
            ega egaVar5 = egaVarArr[z ? 1 : 0];
            egaVarArr2 = egaVarArr;
            ifa ifaVar3 = egaVar5.h;
            int V = V(egaVar5.y);
            ifaVar3.k3 = V;
            int paddingRight = egaVarArr2[z ? 1 : 0].h.getPaddingRight();
            ifa ifaVar4 = egaVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            ifaVar4.l3 = U;
            ifaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i13 = egaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            d89 d89Var2 = this.s;
            yfa yfaVar = this.I;
            mga mgaVar = this.K;
            View view = this.N;
            ufa ufaVar = this.M;
            t7Var = t7Var2;
            pga[] pgaVarArr = this.i1;
            if (i13 == 0) {
                d89 d89Var3 = this.n;
                if (adapter != d89Var3) {
                    k1(adapter);
                    egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var3);
                }
                int i14 = -pm.M(1.0f);
                layoutParams.rightMargin = i14;
                layoutParams.leftMargin = i14;
                pga pgaVar = pgaVarArr[0];
                boolean z8 = pgaVar.h && !pgaVar.e.isEmpty();
                i8 = iArr[0];
                egaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                r89Var = pgaVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i13 == 1) {
                    pga pgaVar2 = pgaVarArr[1];
                    z3 = pgaVar2.h && !pgaVar2.e.isEmpty();
                    if (adapter != d89Var2) {
                        k1(adapter);
                        egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var2);
                    }
                } else if (i13 == 2) {
                    pga pgaVar3 = pgaVarArr[2];
                    z3 = pgaVar3.h && !pgaVar3.e.isEmpty();
                    d89 d89Var4 = this.w;
                    if (adapter != d89Var4) {
                        k1(adapter);
                        egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var4);
                    }
                } else {
                    if (i13 == 3) {
                        d89 d89Var5 = this.r;
                        if (adapter != d89Var5) {
                            k1(adapter);
                            egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var5);
                        }
                    } else if (i13 == 4) {
                        pga pgaVar4 = pgaVarArr[4];
                        z3 = pgaVar4.h && !pgaVar4.e.isEmpty();
                        d89 d89Var6 = this.x;
                        if (adapter != d89Var6) {
                            k1(adapter);
                            egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var6);
                        }
                    } else {
                        if (i13 == 5) {
                            d89 d89Var7 = this.H;
                            if (adapter != d89Var7) {
                                k1(adapter);
                                egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var7);
                            }
                        } else if (i13 == 15) {
                            if (adapter != kgaVar) {
                                k1(adapter);
                                ifa ifaVar5 = egaVarArr2[z ? 1 : 0].h;
                                kgaVar.r = ifaVar5;
                                ifaVar5.setAdapter(kgaVar);
                            }
                        } else if (i13 == 6) {
                            if (adapter != yfaVar) {
                                k1(adapter);
                                egaVarArr2[z ? 1 : 0].h.setAdapter(yfaVar);
                            }
                        } else if (i13 == 7) {
                            d89 d89Var8 = this.Q;
                            if (adapter != d89Var8) {
                                k1(adapter);
                                egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var8);
                            }
                        } else if (n0(i13)) {
                            d89 C1 = C1(egaVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                egaVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                egaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            ega egaVar6 = egaVarArr2[z ? 1 : 0];
                            if (egaVar6.y != 9) {
                                zv5Var.h(egaVar6.h);
                            }
                            i8 = iArr[1];
                        } else {
                            int i15 = egaVarArr2[z ? 1 : 0].y;
                            if (i15 == 10) {
                                d89 d89Var9 = this.J;
                                if (adapter != d89Var9) {
                                    k1(adapter);
                                    egaVarArr2[z ? 1 : 0].h.setAdapter(d89Var9);
                                }
                            } else if (i15 == 11) {
                                if (adapter != mgaVar) {
                                    k1(adapter);
                                    egaVarArr2[z ? 1 : 0].h.setAdapter(mgaVar);
                                    zv5 zv5Var2 = mgaVar.w;
                                    ifa ifaVar6 = egaVarArr2[z ? 1 : 0].h;
                                    mgaVar.s = ifaVar6;
                                    zv5Var2.h(ifaVar6);
                                }
                                r89Var = mgaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i15 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    egaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ufaVar.getParent() != egaVarArr2[z ? 1 : 0]) {
                                    pm.F2(ufaVar);
                                    egaVarArr2[z ? 1 : 0].addView(ufaVar, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(pm.M(56.0f) + this.S1, ufaVar);
                                }
                            } else if (i15 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    egaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != egaVarArr2[z ? 1 : 0]) {
                                    pm.F2(view);
                                    egaVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i15 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    egaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (cfaVar != null && cfaVar.getParent() != egaVarArr2[z ? 1 : 0]) {
                                    pm.F2(cfaVar);
                                    egaVarArr2[z ? 1 : 0].addView(cfaVar);
                                    egaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        r89Var = r89Var6;
                        z2 = false;
                        z4 = false;
                    }
                    r89Var = r89Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                r89Var = r89Var6;
                z2 = true;
            }
            O1(egaVarArr2[z ? 1 : 0]);
            if (z2) {
                egaVarArr2[z ? 1 : 0].h.setSections(false);
                r89Var2 = r89Var;
            } else {
                ifa ifaVar7 = egaVarArr2[z ? 1 : 0].h;
                ifaVar7.getClass();
                r89Var2 = r89Var;
                fwe.l(ifaVar7, 20, eve.c6, ifaVar7.r2);
                ifaVar7.X2 = false;
                ifaVar7.L2 = null;
                ifaVar7.M2 = null;
                ifaVar7.P2 = 0.0f;
                ifaVar7.Q2 = null;
                ifaVar7.R2 = null;
                ifaVar7.N2 = null;
                m79 m79Var = ifaVar7.K2;
                if (m79Var != null) {
                    ifaVar7.v0(m79Var);
                    ifaVar7.K2 = null;
                }
                ml0 ml0Var = ifaVar7.V2;
                if (ml0Var != null) {
                    ifaVar7.v0(ml0Var);
                    ifaVar7.V2 = null;
                }
            }
            N1(egaVarArr2[z ? 1 : 0]);
            ega egaVar7 = egaVarArr2[z ? 1 : 0];
            int i16 = egaVar7.y;
            ifa ifaVar8 = egaVar7.h;
            if (i16 == 11) {
                ifaVar8.setItemAnimator(egaVar7.d);
            } else {
                ifaVar8.setItemAnimator(null);
                if (mgaVar != null && egaVarArr2[z ? 1 : 0].h == mgaVar.s) {
                    zv5 zv5Var3 = mgaVar.w;
                    mgaVar.s = null;
                    zv5Var3.h(null);
                }
            }
            if (ufaVar != null && egaVarArr2[z ? 1 : 0].y != 12 && ufaVar.getParent() == egaVarArr2[z ? 1 : 0]) {
                ufaVar.a.onRemoveFromParent();
                egaVarArr2[z ? 1 : 0].removeView(ufaVar);
            }
            if (view != null && egaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                ega egaVar8 = egaVarArr2[z ? 1 : 0];
                if (parent == egaVar8) {
                    egaVar8.removeView(view);
                }
            }
            if (cfaVar != null && egaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = cfaVar.getParent();
                ega egaVar9 = egaVarArr2[z ? 1 : 0];
                if (parent2 == egaVar9) {
                    egaVar9.removeView(cfaVar);
                }
            }
            int i17 = egaVarArr2[z ? 1 : 0].y;
            if (i17 == 0 || i17 == 11 || n0(i17) || (i5 = egaVarArr2[z ? 1 : 0].y) == 2 || i5 == 5 || i5 == 6 || ((i5 == 7 && !zfaVar.q0()) || (i6 = egaVarArr2[z ? 1 : 0].y) == 10 || i6 == 13 || i6 == 14)) {
                i = 4;
                if (z) {
                    this.o0 = (byte) 2;
                } else {
                    this.o0 = (byte) 0;
                    if (t7Var != null) {
                        setSearchItemVisibility((z0() || this.M0) ? 8 : 4);
                    }
                }
            } else if (z) {
                if (t7Var != null && t7Var.getVisibility() == 4) {
                    if (!(sjaVar != null ? sjaVar.Q : aVar.r0)) {
                        if (q()) {
                            this.o0 = (byte) 1;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(z0() ? 8 : 4);
                        }
                        float f = z ? 1.0f : 0.0f;
                        this.f0 = X(f);
                        Q1(1.0f - f);
                        i = 4;
                        z6 = false;
                        M1(z6);
                    }
                }
                z6 = false;
                this.o0 = (byte) 0;
                this.f0 = 1.0f;
                i = 4;
                M1(z6);
            } else {
                z6 = false;
                if (t7Var != null) {
                    i = 4;
                    if (t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(z0() ? 8 : 4);
                            this.f0 = 0.0f;
                        }
                    }
                    M1(z6);
                }
                i = 4;
                M1(z6);
            }
            int i18 = egaVarArr2[z ? 1 : 0].y;
            if (i18 == 6) {
                if (!yfaVar.e && !yfaVar.h && yfaVar.d.isEmpty()) {
                    yfaVar.E(0L);
                }
            } else if (i18 != 7) {
                if (n0(i18)) {
                    wga C12 = C1(egaVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        g3b g3bVar = C12.s;
                        C12.Q();
                        egaVarArr2[z ? 1 : 0].r.e(g3bVar != null && (g3bVar.k() || (g0() && g3bVar.g() > 0)), z);
                        z4 = (g3bVar == null || g3bVar.g() <= 0 || x0()) ? false : true;
                    }
                } else {
                    int i19 = egaVarArr2[z ? 1 : 0].y;
                    if (i19 != 10 && i19 != 11 && i19 != 12 && i19 != 13 && i19 != 14) {
                        if (i19 == 15) {
                            i19 = 8;
                        }
                        pga pgaVar5 = pgaVarArr[i19];
                        if (!pgaVar5.g && !pgaVar5.i[0] && pgaVar5.a.isEmpty()) {
                            pgaVarArr[i19].g = true;
                            d89Var2.f();
                            if (i19 == 0) {
                                byte b = pgaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), pgaVarArr[i3].p, null, null);
                            }
                            i3 = i19;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), pgaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i20 = egaVarArr2[z ? 1 : 0].y;
            if (i20 == 8 || A0(i20)) {
                ega egaVar10 = egaVarArr2[z ? 1 : 0];
                y22 y22Var = egaVar10.r;
                boolean A0 = A0(egaVar10.y);
                int z1 = z1(egaVarArr2[z ? 1 : 0].y);
                vf0 vf0Var = y22Var.b;
                e61 e61Var = y22Var.f;
                vf0Var.setVisibility((A0 || y0() || p0()) ? 8 : 0);
                if (A0) {
                    e61Var.setVisibility(0);
                    e61Var.h(md6.M0(2131744188, null), false);
                    i4 = 8;
                } else if (y0()) {
                    i4 = 8;
                    e61Var.setVisibility(8);
                } else {
                    i4 = 8;
                    y22Var.setStickerType(11);
                    e61Var.setVisibility(!x0() ? 0 : 8);
                    e61Var.h(g(), false);
                }
                coa coaVar = y22Var.d;
                if (A0) {
                    coaVar.setText(md6.M0(2131744166, null));
                    y22Var.e.setText(md6.M0(2131744167, null));
                } else {
                    coaVar.setText(md6.M0(!x0() ? z0() ? 2131747712 : 2131747683 : 2131747740, null));
                    y22Var.e.setText(z0() ? md6.M0(2131747684, null) : "");
                }
                e61Var.setOnClickListener(new gv8(this, A0, z1, (byte) 1));
            } else {
                ega egaVar11 = egaVarArr2[z ? 1 : 0];
                if (egaVar11.y == 9) {
                    if (y0()) {
                        egaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        egaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        egaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        egaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        egaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        egaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    egaVarArr2[z ? 1 : 0].r.d.setText(md6.M0(2131747782, null));
                    egaVarArr2[z ? 1 : 0].r.e.setText(z0() ? md6.M0(2131747783, null) : "");
                    egaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new gea(this, (byte) 2));
                    i4 = 8;
                } else {
                    egaVar11.r.b.setVisibility(0);
                    egaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    egaVarArr2[z ? 1 : 0].r.d.setText(md6.M0(2131747703, null));
                    egaVarArr2[z ? 1 : 0].r.e.setText(md6.M0(2131745336, null));
                    i4 = 8;
                    egaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            egaVarArr2[z ? 1 : 0].h.setVisibility(0);
            r89Var3 = r89Var2;
        }
        int i21 = i8;
        ega egaVar12 = egaVarArr2[z ? 1 : 0];
        egaVar12.b = z4;
        I1(egaVar12, z5);
        egaVarArr2[z ? 1 : 0].s.x1(i21);
        egaVarArr2[z ? 1 : 0].h.e0();
        if (r89Var3 != null) {
            egaVarArr2[z ? 1 : 0].h.setRecycledViewPool(r89Var3);
        }
        if (this.o0 == 2) {
            if (sjaVar != null ? sjaVar.Q : aVar.r0) {
                this.q0 = true;
                if (sjaVar != null) {
                    sjaVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(z0() ? i4 : i);
                }
                M1(false);
            }
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        sja sjaVar = this.f;
        if (sjaVar != null) {
            t7Var = sjaVar.B().a(i, i3);
        } else {
            int i4 = eve.t8;
            int e0 = e0(i4);
            int i5 = eve.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
            this.E0.add(t7Var2);
            p39 iconView = t7Var2.getIconView();
            ave aveVar = this.u1;
            if (iconView != null) {
                fwe.s(t7Var2.getIconView(), i5, aveVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                bwe M = fwe.M(i4);
                t7Var2.setBackground(background);
                fwe.j(t7Var2, background, null, M, aveVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void F0(i0d i0dVar, String str) {
        getStoriesController().q(this.c1, str, new qe9(this, i0dVar, (byte) 10));
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.h1;
            this.h1 = f;
            pm.F3(f, c8Var, null);
        }
    }

    public final void G0(HashSet hashSet, i0d i0dVar, uv5 uv5Var, h3b h3bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(h3bVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(h3bVar.a, j, i0dVar);
            a0 = md6.a0(null, null, 2131744114, h3bVar.b);
        } else {
            o3b storiesController = getStoriesController();
            int i = h3bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(i0dVar);
            storiesController.e0(i, j, arrayList);
            a0 = md6.a0(null, null, 2131743855, h3bVar.b);
        }
        d41.b0(this.k1).Q(R.raw.contact_check, 36, pm.X2(a0)).j();
        uv5Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(eve.s8);
                int e02 = e0(eve.t8);
                if (e0 == this.g2 && e02 == this.h2) {
                    return;
                }
                this.g2 = e0;
                this.h2 = e02;
                t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(e0);
                        if (t7Var.getBackground() != null) {
                            eve.G1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final ofa H(Context context) {
        ofa ofaVar = new ofa(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            ofaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        ofaVar.f0 = (short) 320;
        int i3 = eve.oi;
        int i4 = eve.ni;
        ofaVar.P = i3;
        ofaVar.Q = i4;
        ofaVar.updateColors();
        ofaVar.setUseMinimalWidth(true);
        ofaVar.setDelegate(new mq6((Object) this, (byte) 28));
        return ofaVar;
    }

    public final /* synthetic */ void H0(int i, i0d i0dVar) {
        getStoriesController().b(i, this.c1, i0dVar);
    }

    public final void H1() {
        ifa ifaVar;
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                uga ugaVar = this.n;
                if (ugaVar != null) {
                    ugaVar.f();
                }
                oga ogaVar = this.s;
                if (ogaVar != null) {
                    ogaVar.f();
                }
                oga ogaVar2 = this.w;
                if (ogaVar2 != null) {
                    ogaVar2.f();
                }
                al8 al8Var = this.r;
                if (al8Var != null) {
                    al8Var.X(false);
                }
                oga ogaVar3 = this.x;
                if (ogaVar3 != null) {
                    ogaVar3.f();
                }
                kga kgaVar = this.y;
                if (kgaVar != null) {
                    kgaVar.f();
                }
                aaa aaaVar = this.H;
                if (aaaVar != null) {
                    aaaVar.f();
                }
                vfa vfaVar = this.S;
                if (vfaVar != null) {
                    vfaVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((xga) it.next()).c.f();
                }
                return;
            }
            ega egaVar = egaVarArr[i];
            if (egaVar != null && (ifaVar = egaVar.h) != null && ifaVar.g0()) {
                post(new hea(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public boolean I() {
        return this instanceof ig5;
    }

    public final void I0(int i, i0d i0dVar, String str) {
        ft8 ft8Var = new ft8((Object) this, i, (Object) i0dVar, (byte) 10);
        o3b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(i0dVar);
        storiesController.e0(i, this.c1, arrayList);
        d41.b0(this.k1).K(R.raw.chats_archived, pm.X2(md6.G(1, "StoryRemovedFromAlbumTitle", str)), md6.M0(2131743236, null), ft8Var).j();
    }

    public final void I1(ega egaVar, boolean z) {
        boolean z2 = egaVar.b && this.a && !egaVar.e();
        h79 fastScroll = egaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = egaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            egaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<h79, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ph4(fastScroll));
                egaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<h79, Float>) property, fastScroll.getAlpha(), 1.0f);
            egaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        cfa cfaVar = this.O;
        if (cfaVar != null && cfaVar.h()) {
            uv8 currentPage = cfaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            cfaVar.m(false, false);
        }
        efa efaVar = this.P;
        if (efaVar == null || !efaVar.f) {
            return;
        }
        x1(false);
    }

    public final /* synthetic */ void J0(i0d i0dVar) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(i0dVar)), false, null);
        d41.b0(this.k1).G(R.raw.chats_archived, 5000, md6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void J1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.k1.getMessagesController().I2(this.c1) || h0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = eve.t8;
                km9 d0 = eve.d0(e0(i), 5, -1);
                bwe M = fwe.M(i);
                t7Var.setBackground(d0);
                fwe.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        ega[] egaVarArr = this.b0;
        motionEvent.offsetLocation(x - egaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - egaVarArr[0].getY()) - egaVarArr[0].h.getFastScroll().getY());
        return egaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final /* synthetic */ void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        cfa cfaVar = this.O;
        if (cfaVar != null) {
            int M = pm.M(48.0f) + this.S1;
            gk3 gk3Var = this.G0;
            cfaVar.setPaddingTop(M + (gk3Var != null ? (int) gk3Var.c(pm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        pga[] pgaVarArr = this.j1.n;
        if (pgaVarArr == null) {
            return false;
        }
        pga[] pgaVarArr2 = this.i1;
        if (i == 0) {
            pga pgaVar = pgaVarArr2[i];
            if (!pgaVar.h) {
                int[] iArr = pgaVar.f;
                int[] iArr2 = pgaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = pgaVarArr2[i].f;
            int[] iArr4 = pgaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        pgaVarArr2[i].a.addAll(pgaVarArr[i].a);
        pgaVarArr2[i].c.addAll(pgaVarArr[i].c);
        for (Map.Entry entry : pgaVarArr[i].d.entrySet()) {
            pgaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            pgaVarArr2[i].b[i3] = pgaVarArr[i].b[i3].clone();
            pga pgaVar2 = pgaVarArr2[i];
            int[] iArr5 = pgaVar2.j;
            pga pgaVar3 = pgaVarArr[i];
            iArr5[i3] = pgaVar3.j[i3];
            pgaVar2.i[i3] = pgaVar3.i[i3];
        }
        pgaVarArr2[i].e.addAll(pgaVarArr[i].e);
        return !pgaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        c3b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        h3b h3bVar = (h3b) A.h.remove(c);
        ime imeVar = new ime();
        imeVar.peer = rd7.w1(i3).n1(A.b);
        imeVar.album_id = h3bVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(imeVar, null);
        A.g(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean M(int i, hga hgaVar) {
        final ?? r15;
        hga hgaVar2;
        hga hgaVar3;
        g3b g3bVar;
        jlb O0;
        klb klbVar;
        bfa bfaVar;
        bfa bfaVar2;
        ?? r11;
        byte b;
        String str;
        c8 c8Var;
        boolean z;
        hga hgaVar4;
        c8 c8Var2;
        c8 c8Var3;
        xga B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        rd7 w1 = rd7.w1(currentAccount);
        long j = this.c1;
        w8d b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b3 = 3;
        byte b4 = 2;
        final byte b5 = 0;
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i3 = B1.b;
            hgaVar.i0(R.drawable.menu_add_stories, new lea(this, i3, b5), md6.M0(2131744181, null), false, true);
            h(hgaVar, eVar, this.c1, i3);
            hgaVar.i0(R.drawable.tabs_reorder, new lea(this, i3, b4), md6.M0(2131744173, null), false, true);
            hgaVar.i0(R.drawable.msg_delete, new lea(this, i3, b3), md6.M0(2131744179, null), true, true);
            hgaVar.P();
            i(hgaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            cfa cfaVar = this.O;
            if (cfaVar != null) {
                uv8 currentPage = cfaVar.getCurrentPage();
                eva evaVar = currentPage == null ? null : currentPage.e;
                if (evaVar != null) {
                    long j3 = cfaVar.c;
                    int i4 = cfaVar.b;
                    boolean w = j3 == yhf.h(i4).e() ? true : j3 >= 0 ? false : lc2.w(5, rd7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (evaVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = hgaVar.i0(R.drawable.menu_sort_value, new iy9((Object) evaVar, (Object) runnableArr, (byte) 16), md6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (cfaVar.b()) {
                        hgaVar.i0(R.drawable.menu_folder_add, new hea(this, b6), md6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (cfaVar.e.h()) {
                        if (!evaVar.i().isEmpty() || currentPage.d) {
                            hgaVar.i0(R.drawable.tabs_reorder, new hea(this, (byte) 12), md6.M0(2131749910, str), false, true);
                            hgaVar4 = hgaVar;
                        } else {
                            hgaVar4 = hgaVar;
                        }
                        z = true;
                    } else {
                        hgaVar4 = hgaVar;
                    }
                    if (z) {
                        hgaVar4.P();
                    }
                    c8 V = hgaVar4.V(md6.M0(2131750073, str));
                    c8 V2 = hgaVar4.V(md6.M0(2131750077, str));
                    c8 V3 = hgaVar4.V(md6.M0(2131750072, str));
                    c8 V4 = hgaVar4.V(md6.M0(2131750074, str));
                    if (w) {
                        hgaVar4.P();
                        c8 V5 = hgaVar4.V(md6.M0(2131750079, str));
                        c8Var3 = hgaVar4.V(md6.M0(2131750078, str));
                        c8Var2 = V5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    eva evaVar2 = evaVar;
                    q1a q1aVar = new q1a(c8Var, evaVar2, V, V2, V3, V4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = q1aVar;
                    q1aVar.run();
                    xv8.l(V, evaVar2, runnableArr[0], 1);
                    xv8.l(V2, evaVar2, runnableArr[0], 2);
                    xv8.l(V3, evaVar2, runnableArr[0], 4);
                    xv8.l(V4, evaVar2, runnableArr[0], 8);
                    if (w) {
                        xv8.l(c8Var4, evaVar2, runnableArr[0], 256);
                        xv8.l(c8Var5, evaVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (bfaVar = this.N) == null) {
            if (i == 11) {
                hgaVar.i0(R.drawable.msg_discussion, new hea(this, b7), md6.M0(2131745393, null), false, true);
                hgaVar.P();
                hgaVar.i0(R.drawable.msg_home, new hea(this, (byte) 9), md6.M0(2131754383, null), false, true);
                hgaVar.i0(R.drawable.msg_delete, new hea(this, (byte) 10), md6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || A0(i)) && h) {
                r15 = 1;
                hgaVar2 = hgaVar;
                hgaVar2.i0(R.drawable.menu_album_add, new hea(this, b4), md6.M0(2131744190, null), false, true);
                hgaVar2.P();
            } else {
                hgaVar2 = hgaVar;
                r15 = 1;
            }
            i(hgaVar2);
            if (pth.B(j)) {
                return r15;
            }
            if (b2 != null && b2.bot) {
                return r15;
            }
            hgaVar2.i0(R.drawable.msg_calendar2, new lea(this, i, r15), md6.M0(2131752585, null), false, true);
            if (this.W0 == null || z0() || (O0 = rd7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (klbVar = O0.admin_rights) == null || !klbVar.edit_stories) {
                hgaVar3 = hgaVar;
            } else {
                hgaVar3 = hgaVar;
                hgaVar3.i0(R.drawable.msg_archive, new hea(this, (byte) 3), md6.M0(2131747342, null), false, true);
            }
            pga[] pgaVarArr = this.i1;
            if (!n0) {
                pga pgaVar = pgaVarArr[0];
                if (!pgaVar.s || !pgaVar.r) {
                    boolean[] zArr = pgaVar.i;
                    if (zArr[0] && zArr[r15] && pgaVar.l) {
                        return r15;
                    }
                }
            }
            hgaVar3.P();
            final c8 V6 = hgaVar3.V(md6.M0(2131748259, null));
            final c8 V7 = hgaVar3.V(md6.M0(2131748258, null));
            if (!n0) {
                byte b8 = pgaVarArr[0].q;
                V6.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = pgaVarArr[0].q;
                V7.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                V6.setOnClickListener(new View.OnClickListener(this) { // from class: nea
                    public final /* synthetic */ yga b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b5;
                        final c8 c8Var6 = V7;
                        final c8 c8Var7 = V6;
                        final yga ygaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: qea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        yga ygaVar2 = ygaVar;
                                        switch (b12) {
                                            case 0:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ygaVar2.y();
                                                break;
                                            default:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ygaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: qea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        yga ygaVar2 = ygaVar;
                                        switch (b122) {
                                            case 0:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ygaVar2.y();
                                                break;
                                            default:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ygaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                V7.setOnClickListener(new View.OnClickListener(this) { // from class: nea
                    public final /* synthetic */ yga b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final c8 c8Var6 = V6;
                        final c8 c8Var7 = V7;
                        final yga ygaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: qea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        yga ygaVar2 = ygaVar;
                                        switch (b122) {
                                            case 0:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ygaVar2.y();
                                                break;
                                            default:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ygaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: qea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        yga ygaVar2 = ygaVar;
                                        switch (b122) {
                                            case 0:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                ygaVar2.y();
                                                break;
                                            default:
                                                ygaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                ygaVar2.y();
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
            final wga C1 = C1(i);
            if (C1 != null && (g3bVar = C1.s) != null) {
                V6.setChecked(g3bVar.n);
                V7.setChecked(C1.s.o);
            }
            final byte b10 = 0;
            V6.setOnClickListener(new View.OnClickListener(this) { // from class: mea
                public final /* synthetic */ yga b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final wga wgaVar = C1;
                    final c8 c8Var6 = V7;
                    final c8 c8Var7 = V6;
                    yga ygaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: oea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g3b g3bVar2;
                                    g3b g3bVar3;
                                    byte b13 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    wga wgaVar2 = wgaVar;
                                    switch (b13) {
                                        case 0:
                                            if (wgaVar2 != null && (g3bVar2 = wgaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                g3bVar2.n = z2;
                                                g3bVar2.o = z3;
                                                g3bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wgaVar2 != null && (g3bVar3 = wgaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                g3bVar3.n = z4;
                                                g3bVar3.o = z5;
                                                g3bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: oea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g3b g3bVar2;
                                    g3b g3bVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    wga wgaVar2 = wgaVar;
                                    switch (b132) {
                                        case 0:
                                            if (wgaVar2 != null && (g3bVar2 = wgaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                g3bVar2.n = z2;
                                                g3bVar2.o = z3;
                                                g3bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wgaVar2 != null && (g3bVar3 = wgaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                g3bVar3.n = z4;
                                                g3bVar3.o = z5;
                                                g3bVar3.d(true);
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
            V7.setOnClickListener(new View.OnClickListener(this) { // from class: mea
                public final /* synthetic */ yga b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final wga wgaVar = C1;
                    final c8 c8Var6 = V6;
                    final c8 c8Var7 = V7;
                    yga ygaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: oea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g3b g3bVar2;
                                    g3b g3bVar3;
                                    byte b132 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    wga wgaVar2 = wgaVar;
                                    switch (b132) {
                                        case 0:
                                            if (wgaVar2 != null && (g3bVar2 = wgaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                g3bVar2.n = z2;
                                                g3bVar2.o = z3;
                                                g3bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wgaVar2 != null && (g3bVar3 = wgaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                g3bVar3.n = z4;
                                                g3bVar3.o = z5;
                                                g3bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            ygaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: oea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g3b g3bVar2;
                                    g3b g3bVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    wga wgaVar2 = wgaVar;
                                    switch (b132) {
                                        case 0:
                                            if (wgaVar2 != null && (g3bVar2 = wgaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                g3bVar2.n = z2;
                                                g3bVar2.o = z3;
                                                g3bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (wgaVar2 != null && (g3bVar3 = wgaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                g3bVar3.n = z4;
                                                g3bVar3.o = z5;
                                                g3bVar3.d(true);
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
        int itemsCount = bfaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.K2.f()) {
            r11 = 0;
            bfaVar2 = bfaVar;
            b = 5;
            hgaVar.i0(R.drawable.msg_addbot, new hea(this, (byte) 4), md6.M0(2131746248, null), false, true);
        } else {
            bfaVar2 = bfaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !bfaVar2.d()) {
            hgaVar.i0(R.drawable.tabs_reorder, new hea(this, b), md6.M0(2131746221, r11), false, true);
        }
        if (itemsCount > 0) {
            hgaVar.i0(R.drawable.msg_select, new hea(this, (byte) 6), md6.M0(bfaVar2.d() ? 2131746219 : 2131746220, r11), false, true);
        }
        if (!TextUtils.isEmpty(bfaVar2.getCurrentLang())) {
            hgaVar.i0(R.drawable.msg_delete, new hea(this, (byte) 7), md6.a0(r11, r11, 2131746222, qaf.H0(bfaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(int i, String str, long j) {
        c3b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((h3b) A.h.get(c)).b = str;
        ine ineVar = new ine();
        ineVar.peer = rd7.w1(i3).n1(A.b);
        ineVar.album_id = i;
        ineVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(ineVar, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        cfa cfaVar;
        efa efaVar;
        B(true, true);
        p39 p39Var = this.j0;
        if (p39Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((cfaVar = this.O) == null || !cfaVar.h()) && ((efaVar = this.P) == null || !efaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        p39Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    public final void N(int i, a89 a89Var, boolean z) {
        iga igaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((h66) a89Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    igaVar = null;
                    break;
                } else {
                    if (K0 <= ((iga) arrayList.get(i3)).b) {
                        igaVar = (iga) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (igaVar == null) {
                igaVar = (iga) b50.g(1, arrayList);
            }
            if (igaVar != null) {
                C0(i, igaVar.d, igaVar.b + 1, z);
            }
        }
    }

    public final void N0(boolean z) {
        long j = this.d;
        if (j != 0 || x0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i3 = i2[i];
            pga[] pgaVarArr = this.i1;
            if (pgaVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (pth.B(j3)) {
                return;
            }
            pgaVarArr[i3].h = false;
            ice iceVar = new ice();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = pgaVarArr[i3].q;
                if (b2 == 1) {
                    iceVar.filter = new phc();
                } else if (b2 == 2) {
                    iceVar.filter = new thc();
                } else {
                    iceVar.filter = new ohc();
                }
            } else if (i3 == 1) {
                iceVar.filter = new khc();
            } else if (i3 == 2) {
                iceVar.filter = new rhc();
            } else {
                iceVar.filter = new mhc();
            }
            iceVar.limit = 100;
            e eVar = this.k1;
            iceVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                iceVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(iceVar, new gp6(this, pgaVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void N1(ega egaVar) {
        boolean h1 = egaVar.h.h1();
        if (h1) {
            egaVar.h.setSectionsDrawBackground(this.R1);
        }
        egaVar.setDrawPageBackground((!this.R1 || h1 || egaVar.y == 15) ? false : true);
        if (egaVar.y != 15) {
            egaVar.setClipToOutline(false);
            egaVar.setBackground(null);
            egaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = egaVar.S;
        if (drawable == null) {
            drawable = egaVar.getBackground();
        }
        Drawable d = ro8.d(drawable, this.k1.getCurrentAccount(), this.c1, eve.I.o());
        if (this.R1) {
            egaVar.setBackground(null);
            egaVar.setClipToOutline(false);
            egaVar.setWallpaper(d);
        } else {
            egaVar.setWallpaper(null);
            egaVar.setBackground(d);
            egaVar.setOutlineProvider(new jk((byte) 17));
            egaVar.setClipToOutline(true);
        }
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (pm.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.r0.setTextSize(20);
            } else {
                this.r0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public final void O0(int i) {
        int i3;
        int i4 = 2;
        pga[] pgaVarArr = this.i1;
        if (i == 0) {
            byte b = pgaVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        pgaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, pgaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), pgaVarArr[i].p, null, null);
    }

    public final void O1(ega egaVar) {
        int i = egaVar.y;
        boolean z = i == 0 || n0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = f2i.d(-1, -1.0f, jq7.D1, f, f2, f3, f3);
        d.topMargin = Z(egaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = egaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        egaVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        bfa bfaVar;
        if (!p0()) {
            return md6.M0(2131752960, null);
        }
        if (z && (bfaVar = this.N) != null) {
            return bfaVar.getBotPreviewsSubtitle();
        }
        vfa vfaVar = this.S;
        if (vfaVar == null || vfaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < vfaVar.s.i.size(); i4++) {
                i0d i0dVar = ((n57) vfaVar.s.i.get(i4)).l;
                if (i0dVar != null && kdi.a(i0dVar) != null) {
                    if (n57.Y4(kdi.a(i0dVar).document)) {
                        i3++;
                    } else if (kdi.a(i0dVar).photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return md6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(md6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(md6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                return;
            }
            int childCount = egaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = egaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof aea) {
                    ((aea) childAt).b(false, z);
                } else if (childAt instanceof bha) {
                    ((bha) childAt).j(false, z);
                } else if (childAt instanceof dea) {
                    ((dea) childAt).f(false, z);
                } else if (childAt instanceof wda) {
                    ((wda) childAt).e(false, z);
                } else if (childAt instanceof ew2) {
                    ((ew2) childAt).c(false, z);
                } else if (childAt instanceof fg3) {
                    ((fg3) childAt).Y(false, z);
                }
            }
            i++;
        }
    }

    public final int Q(boolean z) {
        if (!z) {
            return 14;
        }
        int[] iArr = this.O0;
        if (iArr[0] != 0) {
            return 0;
        }
        if (this.j1.f) {
            return 12;
        }
        return iArr[1] != 0 ? 1 : 14;
    }

    public final void Q1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[1];
        float f2 = 0.0f;
        if (egaVar != null && egaVar.y == 11) {
            f2 = 0.0f + f;
        }
        ega egaVar2 = egaVarArr[0];
        if (egaVar2 != null && egaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final ega R(int i) {
        int i3 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i3 >= egaVarArr.length) {
                return null;
            }
            ega egaVar = egaVarArr[i3];
            if (egaVar != null && egaVar.y == i) {
                return egaVar;
            }
            i3++;
        }
    }

    public final void R1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        ega egaVar = this.b0[1];
        byte b = 0;
        boolean z = egaVar != null && egaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new rea(this, z, b)).setDuration(420L).setInterpolator(q33.h).start();
    }

    public final void S0() {
        g3b g3bVar;
        g3b g3bVar2;
        this.w1.c();
        vfa vfaVar = this.S;
        if (vfaVar != null && (g3bVar2 = vfaVar.s) != null && g3bVar2 != null) {
            g3bVar2.z(vfaVar.w);
        }
        vfa vfaVar2 = this.T;
        if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null && g3bVar != null) {
            g3bVar.z(vfaVar2.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            vfa vfaVar3 = ((xga) it.next()).c;
            g3b g3bVar3 = vfaVar3.s;
            if (g3bVar3 != null && g3bVar3 != null) {
                g3bVar3.z(vfaVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        g3b g3bVar;
        boolean p0 = p0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        if (p0) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (A0(getClosestTab())) {
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            SparseArray[] sparseArrayArr = this.S0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            n57 n57Var = (n57) sparseArrayArr[0].valueAt(i);
            vfa vfaVar = this.S;
            if (vfaVar != null && (g3bVar = vfaVar.s) != null && !g3bVar.m(n57Var.j1())) {
                z = true;
                break;
            }
            i++;
        }
        if (t7Var2 != null) {
            t7Var2.setVisibility(z ? 0 : 8);
        }
        if (t7Var != null) {
            t7Var.setVisibility(z ? 8 : 0);
        }
    }

    public final int T(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.d1 && i == 1) ? 1 : 2);
    }

    public final void T0(int i, View view, n57 n57Var, int i3) {
        String str;
        if (n57Var == null || t0()) {
            return;
        }
        efa efaVar = this.P;
        if (efaVar == null || !efaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = n57.E0(n57Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0) {
                    sparseArrayArr[c].remove(n57Var.j1());
                    if (!n57Var.s(false, null)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(n57Var.j1(), n57Var);
                    if (!n57Var.s(false, null)) {
                        this.T0++;
                    }
                }
                Q0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    s1(false);
                } else {
                    q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    S1();
                }
                this.U0 = false;
                if (view instanceof aea) {
                    ((aea) view).b(sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                } else if (view instanceof cha) {
                    ((cha) view).b(0, sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                } else if (view instanceof dea) {
                    ((dea) view).f(sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                } else if (view instanceof wda) {
                    ((wda) view).e(sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                } else if (view instanceof ew2) {
                    ((ew2) view).c(sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                } else if (view instanceof bha) {
                    ((bha) view).j(sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0, true);
                }
            } else {
                kfa kfaVar = this.g1;
                pga[] pgaVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    pga pgaVar = pgaVarArr[i3];
                    int i6 = i - pgaVar.m;
                    if (i6 >= 0 && i6 < pgaVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(pgaVarArr[i3].a, i6, this.c1, this.V0, this.d, kfaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof wda) {
                        ((wda) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = pgaVarArr[i3].a.indexOf(n57Var);
                    if (indexOf < 0) {
                        PhotoViewer.s0().o1(tm6.u(n57Var), 0, 0L, 0L, 0L, kfaVar);
                    } else {
                        PhotoViewer.s0().o1(pgaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, kfaVar);
                    }
                } else if (i3 == 1) {
                    if (view instanceof aea) {
                        aea aeaVar = (aea) view;
                        dsb I0 = n57Var.I0();
                        if (aeaVar.K) {
                            if (n57Var.x()) {
                                PhotoViewer.s0().U1(null, eVar, null);
                                int indexOf2 = pgaVarArr[i3].a.indexOf(n57Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.s0().o1(tm6.u(n57Var), 0, 0L, 0L, 0L, kfaVar);
                                    return;
                                } else {
                                    PhotoViewer.s0().o1(pgaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, kfaVar);
                                    return;
                                }
                            }
                            pm.u2(n57Var, eVar.getParentActivity(), eVar);
                        } else if (aeaVar.J) {
                            eVar.getFileLoader().g(I0);
                            aeaVar.g(true);
                        } else {
                            n57 message = aeaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().a0(I0, message, 0, 0);
                            aeaVar.g(true);
                        }
                    }
                } else if (i3 == 3) {
                    try {
                        xcd xcdVar = n57.s1(n57Var.k) != null ? n57.s1(n57Var.k).webpage : null;
                        if (xcdVar == null || (xcdVar instanceof idd)) {
                            str = null;
                        } else {
                            if (xcdVar.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(n57Var) == null) {
                                    eVar.createArticleViewer(false).L(n57Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = xcdVar.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                ew3.E0(eVar, n57Var, this.g1, xcdVar.site_name, xcdVar.description, xcdVar.url, xcdVar.embed_url, xcdVar.embed_width, xcdVar.embed_height, -1, false);
                                return;
                            }
                            str = xcdVar.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((dea) view).I;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            f1(str);
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                } else if (n0(i3)) {
                    wga C1 = C1(i3);
                    g3b g3bVar = C1 != null ? C1.s : null;
                    if (g3bVar == null) {
                        return;
                    }
                    v9b orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int j1 = n57Var.j1();
                    w3b a = w3b.a(this.b0[0].h);
                    a.e = new mr9(g3bVar, (byte) 9);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i4 = pm.M(68.0f);
                    }
                    a.s += i4;
                    orCreateStoryViewer.G(context, j1, g3bVar, a);
                }
            }
            J1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void T1(boolean z) {
        int i;
        w8d w8dVar;
        x8d x8dVar;
        nlb nlbVar;
        upc upcVar;
        upc upcVar2;
        int i3;
        boolean z0;
        boolean z2;
        boolean z3;
        boolean z4;
        int selectedTab;
        int[] iArr;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        x8d x8dVar2;
        nlb nlbVar2;
        SparseArray sparseArray;
        Integer num;
        int i4;
        boolean z8;
        Pair pair;
        int i5;
        int size;
        int i6;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String M02;
        String str3;
        String str4;
        String str5;
        String str6;
        cfa cfaVar;
        char c;
        int i7;
        int i8;
        Object obj;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        x8d x8dVar3;
        nlb nlbVar3;
        x8d x8dVar4;
        igb igbVar;
        sga sgaVar;
        ofa ofaVar = this.z0;
        if (ofaVar == null) {
            return;
        }
        boolean z11 = !this.s1.v() ? false : z;
        boolean z12 = (this.M == null || (sgaVar = this.j1) == null || !sgaVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            w8dVar = null;
        } else {
            i = 1;
            w8dVar = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (w8dVar != null && w8dVar.bot && w8dVar.bot_has_main_app && w8dVar.bot_can_edit) ? i : false;
        int i14 = (w8dVar == null || !w8dVar.bot || w8dVar.bot_can_edit || (x8dVar4 = this.X0) == null || (igbVar = x8dVar4.bot_info) == null || !igbVar.has_preview_medias || z13) ? 0 : i;
        int i15 = ((pth.D(j) || pth.y(j)) && !pth.B(j) && (((x8dVar = this.X0) != null && x8dVar.stories_pinned_available) || (((nlbVar = this.W0) != null && nlbVar.stories_pinned_available) || z0())) && m0()) ? i : 0;
        cfa cfaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (cfaVar2 == null || (((x8dVar3 = this.X0) == null || x8dVar3.stargifts_count <= 0) && ((nlbVar3 = this.W0) == null || nlbVar3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        nlb nlbVar4 = this.W0;
        if (nlbVar4 != null) {
            upcVar2 = nlbVar4.main_tab;
        } else {
            x8d x8dVar5 = this.X0;
            if (x8dVar5 == null) {
                upcVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == ofaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == ofaVar.e(8) ? i19 + 1 : i19;
                if (z13 != ofaVar.e(13)) {
                    i3++;
                }
                if (x0() != ofaVar.e(8)) {
                    i3++;
                }
                if (z14 == ofaVar.e(14) || (cfaVar2 != null && z14 && this.G1 != cfaVar2.getLastEmojisHash())) {
                    i3++;
                }
                z0 = z0();
                int i20 = 14;
                wfa wfaVar = this.Q;
                int[] iArr2 = this.O0;
                if (z0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (wfaVar.d == null ? i : false) == ofaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == ofaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == ofaVar.e(i10) ? i25 + 1 : i25;
                    if (pth.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == ofaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == ofaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == ofaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == ofaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == ofaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !((ArrayList) this.J.f).isEmpty();
                    int i33 = i32;
                    i3 = z17 != ofaVar.e(10) ? i33 + 1 : i33;
                    z3 = l0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != ofaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != ofaVar.e(12)) {
                        i3++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i3 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new j7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(ofaVar.getTabsContainer(), transitionSet);
                        ofaVar.b0 = ofaVar.w;
                        ofaVar.c0 = ofaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = ofaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (x0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, md6.M0(2131746166, null)));
                        ofaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, md6.M0(2131746223, str)));
                    } else if ((pth.D(j) || pth.y(j)) && !pth.B(j) && ((((x8dVar2 = this.X0) != null && x8dVar2.stories_pinned_available) || (((nlbVar2 = this.W0) != null && nlbVar2.stories_pinned_available) || z0())) && m0())) {
                        if (o0()) {
                            arrayList.add(new Pair(9, md6.M0(2131746258, null)));
                            ofaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, md6.M0(2131746166, null)));
                            if (z0()) {
                                arrayList.add(new Pair(9, md6.M0(2131746258, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = md6.M0(2131746207, null);
                        HashMap hashMap = xv8.d0;
                        eva evaVar = cfaVar2.d;
                        Object obj2 = "";
                        if (evaVar == null) {
                            cfaVar = cfaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = evaVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(yhf.w0), Long.valueOf(cfaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (evaVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                cfaVar = cfaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    cfaVar = cfaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    dsb b = vci.b(((btc) arrayList2.get(i34)).gift);
                                    boolean z18 = z5;
                                    if (b != null && !hashSet.contains(Long.valueOf(b.id))) {
                                        hashSet.add(Long.valueOf(b.id));
                                        arrayList3.add(b);
                                    }
                                    i34++;
                                    cfaVar2 = cfaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i35 = 0;
                                    while (i35 < arrayList3.size()) {
                                        dsb dsbVar = (dsb) arrayList3.get(i35);
                                        String str7 = "😀";
                                        if (dsbVar == null) {
                                            i8 = i35;
                                        } else {
                                            i8 = i35;
                                            isb isbVar = (isb) pm.W(isb.class, dsbVar.attributes);
                                            if (isbVar == null || TextUtils.isEmpty(isbVar.alt)) {
                                                msb msbVar = (msb) pm.W(msb.class, dsbVar.attributes);
                                                if (msbVar != null && !TextUtils.isEmpty(msbVar.alt)) {
                                                    str7 = msbVar.alt;
                                                }
                                            } else {
                                                str7 = isbVar.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new pn(dsbVar, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i35 = i8 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair2, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i7 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i7];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    pair = new Pair(14, TextUtils.concat(charSequenceArr));
                                    this.G1 = cfaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = cfaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = cfaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i4 = i13;
                        z8 = z5;
                        pair = null;
                    }
                    boolean z19 = !z0() && q0();
                    if (pair != null && !z19) {
                        arrayList.add(pair);
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, md6.M0(2131746223, null)));
                    }
                    if (!z0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, md6.M0(2131745436, null)));
                        } else {
                            str3 = null;
                        }
                        if (wfaVar.d != null) {
                            arrayList.add(new Pair(7, md6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && wfaVar.d == null) {
                                arrayList.add(new Pair(0, md6.M0(2131744929, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, md6.M0(2131744930, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, md6.M0(2131745422, str4)));
                                    rd7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, md6.M0(2131744937, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (pth.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, md6.M0(2131744933, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, md6.M0(2131744928, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, md6.M0(2131744926, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, md6.M0(2131744928, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, md6.M0(2131744925, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, md6.M0(2131744936, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, md6.M0(2131744935, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, md6.M0(i4 > 0 ? 2131744810 : 2131744806, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] > 0) {
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        if (pth.B(j)) {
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
                    if (ofaVar.s0) {
                        boolean q0 = q0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (a0(i36, q0) != null) {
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
                                        M0 = md6.M0(2131744929, null);
                                    } else if (i36 == 1) {
                                        M0 = md6.M0(2131744937, null);
                                    } else if (i36 == 2) {
                                        M0 = md6.M0(2131744925, null);
                                    } else if (i36 == 3) {
                                        M0 = md6.M0(2131744933, null);
                                    } else if (i36 == 4) {
                                        M0 = md6.M0(2131744928, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = md6.M0(2131746166, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = md6.M0(2131746207, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = md6.M0(2131744936, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (upcVar != null) {
                        int b0 = b0(upcVar);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == b0) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i5 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.I1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair3 = (Pair) obj3;
                                if (ofaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    ofaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i5 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i6 = 0;
                    while (i6 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.b0[0].y = selectedTab;
                }
                this.H1 = ofaVar.s0;
                ofaVar.c();
                Z0();
                C();
            }
            upcVar2 = x8dVar5.main_tab;
        }
        upcVar = upcVar2;
        boolean z152 = z11;
        if (this.H1 == ofaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == ofaVar.e(8)) {
        }
        if (z13 != ofaVar.e(13)) {
        }
        if (x0() != ofaVar.e(8)) {
        }
        if (z14 == ofaVar.e(14)) {
        }
        i3++;
        z0 = z0();
        int i202 = 14;
        wfa wfaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (z0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = ofaVar.s0;
        ofaVar.c();
        Z0();
        C();
    }

    public final int U(boolean z) {
        return this.O1 + this.U1 + (z ? pm.M(52.0f) : 0);
    }

    public final boolean U0(n57 n57Var, View view, int i, boolean z) {
        efa efaVar;
        final i0d i0dVar;
        final byte b;
        vfa vfaVar;
        g3b g3bVar;
        final byte b2 = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && n57Var != null && ((efaVar = this.P) == null || !efaVar.f)) {
                pm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b3 = 1;
                if (!z || (!(A0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = n57.E0(n57Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(n57Var.j1(), n57Var);
                    if (!n57Var.s(false, null)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    q1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        pm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof aea) {
                        ((aea) view).b(true, true);
                    } else if (view instanceof cha) {
                        ((cha) view).b(i, true, true);
                    } else if (view instanceof dea) {
                        ((dea) view).f(true, true);
                    } else if (view instanceof wda) {
                        ((wda) view).e(true, true);
                    } else if (view instanceof ew2) {
                        ((ew2) view).c(true, true);
                    } else if (view instanceof bha) {
                        ((bha) view).j(true, true);
                    }
                    if (!this.r1) {
                        s1(true);
                    }
                    Q0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof bha) {
                    bha bhaVar = (bha) view;
                    bhaVar.k(bhaVar.r, bhaVar.n, true);
                }
                i0d i0dVar2 = n57Var.l;
                if (i0dVar2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = i0dVar2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean A0 = A0(getClosestTab());
                    uv5 L = uv5.L(eVar, view);
                    uv5 M = L.M();
                    M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, b2), false);
                    M.k();
                    uv5.e(M, getStoriesController().A(j, true), hashSet, true, new y9a((Object) this, (Object) i0dVar2, (Object) L, (byte) 3), new mv0((Object) this, (Object) hashSet, (Object) i0dVar2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, md6.M0(2131744188, null), new x20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, md6.M0(2131744172, null), new yba((Object) this, (Object) n57Var, (Object) view, i, (byte) 3), false);
                    if (A0) {
                        int z1 = z1(getClosestTab());
                        String v = getStoriesController().v(z1, j);
                        L.b(R.drawable.tabs_reorder, md6.M0(2131744173, null), new lea(this, z1, (byte) 4), false);
                        i0dVar = i0dVar2;
                        L.b(R.drawable.msg_removefolder, md6.M0(2131744174, null), new yba((Object) this, z1, (Object) i0dVar, (Object) v, (byte) 4), false);
                        b = 3;
                    } else {
                        i0dVar = i0dVar2;
                        if (getClosestTab() == 8 && (vfaVar = this.S) != null && (g3bVar = vfaVar.s) != null) {
                            if (g3bVar.m(i0dVar.id)) {
                                L.b(R.drawable.chats_unpin, md6.M0(2131744170, null), new Runnable(this) { // from class: tea
                                    public final /* synthetic */ yga b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        i0d i0dVar3 = i0dVar;
                                        yga ygaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ygaVar.u1, ygaVar.getContext());
                                                String M0 = md6.M0(2131751410, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = md6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(md6.M0(2131751521, null), new yea(ygaVar, i0dVar3));
                                                alertDialog$Builder.g(md6.M0(2131752532, null), new d7a((byte) 10));
                                                bfVar.show();
                                                bfVar.i();
                                                break;
                                            case 1:
                                                ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), false);
                                                break;
                                            case 2:
                                                ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), true);
                                                break;
                                            default:
                                                ygaVar.J0(i0dVar3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, md6.M0(2131744175, null), new Runnable(this) { // from class: tea
                                    public final /* synthetic */ yga b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        i0d i0dVar3 = i0dVar;
                                        yga ygaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ygaVar.u1, ygaVar.getContext());
                                                String M0 = md6.M0(2131751410, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = md6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(md6.M0(2131751521, null), new yea(ygaVar, i0dVar3));
                                                alertDialog$Builder.g(md6.M0(2131752532, null), new d7a((byte) 10));
                                                bfVar.show();
                                                bfVar.i();
                                                break;
                                            case 1:
                                                ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), false);
                                                break;
                                            case 2:
                                                ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), true);
                                                break;
                                            default:
                                                ygaVar.J0(i0dVar3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        b = 3;
                        L.b(R.drawable.msg_archive, md6.M0(2131744180, null), new Runnable(this) { // from class: tea
                            public final /* synthetic */ yga b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b;
                                i0d i0dVar3 = i0dVar;
                                yga ygaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ygaVar.u1, ygaVar.getContext());
                                        String M0 = md6.M0(2131751410, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        bfVar.X = md6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(md6.M0(2131751521, null), new yea(ygaVar, i0dVar3));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), new d7a((byte) 10));
                                        bfVar.show();
                                        bfVar.i();
                                        break;
                                    case 1:
                                        ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), false);
                                        break;
                                    case 2:
                                        ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), true);
                                        break;
                                    default:
                                        ygaVar.J0(i0dVar3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, md6.M0(2131751521, null), new Runnable(this) { // from class: tea
                        public final /* synthetic */ yga b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b2;
                            i0d i0dVar3 = i0dVar;
                            yga ygaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ygaVar.u1, ygaVar.getContext());
                                    String M0 = md6.M0(2131751410, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = md6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(md6.M0(2131751521, null), new yea(ygaVar, i0dVar3));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), new d7a((byte) 10));
                                    bfVar.show();
                                    bfVar.i();
                                    break;
                                case 1:
                                    ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), false);
                                    break;
                                case 2:
                                    ygaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(i0dVar3.id))), true);
                                    break;
                                default:
                                    ygaVar.J0(i0dVar3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = b;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = b;
                    Point point = pm.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.U = min;
                    L.V = (min << 2) / b;
                    L.t = true;
                    L.g0 = true;
                    L.o0 = true;
                    L.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void U1(int i, int i3) {
        ega egaVar = this.b0[0];
        if (s0(egaVar)) {
            f95 f95Var = egaVar.O;
            e95 e95Var = f95Var.b;
            a89 a89Var = f95Var.a;
            if (f95Var.e == 0 && f95Var.c.g(i3) >= 0 && a89Var.getWidth() > 0 && a89Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(a89Var.getHeight(), e95Var.n0()));
                float height = a89Var.getHeight() - a89Var.getPaddingBottom();
                float width = a89Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : a89Var.getHeight() / 2.0f;
                if (e95Var.P(height2)) {
                    g95 g95Var = f95Var.d;
                    if (g95Var.e == 2) {
                        g95Var.e = (byte) 3;
                        g95Var.g = -1;
                        g95Var.f = -1;
                    }
                    if (f95Var.b(width, height2)) {
                        f95Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(egaVar)) {
            egaVar.s.x1(i3);
            egaVar.h.e0();
            pm.a4(egaVar.h);
        }
    }

    public final int V(int i) {
        return Z(i) + pm.M(54.0f) + this.S1 + this.T1 + this.e2 + (i == 9 ? pm.M(64.0f) : 0) + ((i == 0 || n0(i)) ? pm.M(2.0f) : 0);
    }

    public boolean V0(qnb qnbVar, boolean z, View view) {
        return false;
    }

    public final Boolean V1(View view, View view2) {
        if (t0()) {
            return null;
        }
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[0];
        if (egaVar == null) {
            return null;
        }
        boolean n0 = n0(egaVar.y);
        int[] iArr = this.f1;
        int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], true);
        if (view != null && T == T(n0 ? 1 : 0, T, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[n0 ? 1 : 0] != T) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!n0) {
                yda.C(T);
            } else if (Y(egaVarArr[0].y) >= 5 || A0(egaVarArr[0].y)) {
                yda.G(T);
            }
            U1(n0 ? 1 : 0, T);
        }
        return Boolean.valueOf(T != T(n0 ? 1 : 0, T, true));
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[1];
        if (egaVar != null && i0(egaVar.y)) {
            f2 = 0.0f + f;
        }
        ega egaVar2 = egaVarArr[0];
        return (egaVar2 == null || !i0(egaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void W0(float f) {
        ega[] egaVarArr = this.b0;
        if (f != 1.0f || egaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                egaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                egaVarArr[1].setTranslationX(egaVarArr[0].getMeasuredWidth() - (egaVarArr[0].getMeasuredWidth() * f));
            } else {
                egaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                egaVarArr[1].setTranslationX((egaVarArr[0].getMeasuredWidth() * f) - egaVarArr[0].getMeasuredWidth());
            }
            a1(getTabProgress());
            float W = W(f);
            this.g0 = W;
            this.i0.setVisibility((W == 0.0f || !q() || o0()) ? 4 : 0);
            t7 t7Var = this.e0;
            if (t7Var == null || q()) {
                this.f0 = X(f);
                R1();
            } else {
                setSearchItemVisibility(z0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            M1(false);
            if (f == 1.0f) {
                ega egaVar = egaVarArr[0];
                egaVarArr[0] = egaVarArr[1];
                egaVarArr[1] = egaVar;
                egaVar.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    setSearchItemVisibility(z0() ? 8 : 4);
                }
                this.o0 = (byte) 0;
                w1();
            }
        }
    }

    public final Boolean W1(View view, View view2) {
        if (t0()) {
            return null;
        }
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[0];
        if (egaVar == null) {
            return null;
        }
        if (this.d1 && n0(egaVar.y)) {
            return null;
        }
        boolean n0 = n0(egaVarArr[0].y);
        int[] iArr = this.f1;
        int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], false);
        if (view2 != null && T == T(n0 ? 1 : 0, T, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[n0 ? 1 : 0] != T) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!n0) {
                yda.C(T);
            } else if (Y(egaVarArr[0].y) >= 5 || A0(egaVarArr[0].y)) {
                yda.G(T);
            }
            U1(n0 ? 1 : 0, T);
        }
        return Boolean.valueOf(T != T(n0 ? 1 : 0, T, false));
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[1];
        if (egaVar != null && w0(egaVar.y) && egaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        ega egaVar2 = egaVarArr[0];
        return (egaVar2 == null || !w0(egaVar2.y) || egaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int Y(int i) {
        wga C1;
        g3b g3bVar;
        if (!n0(i) || (C1 = C1(i)) == null || (g3bVar = C1.s) == null) {
            return 0;
        }
        return g3bVar.g();
    }

    public final int Z(int i) {
        efa efaVar = this.P;
        return (int) ((efaVar == null || !(A0(i) || i == 8)) ? 0.0f : efaVar.getVisibilityFactor() * pm.M(40.0f));
    }

    public void Z0() {
        boolean z = z0() || o0();
        vga vgaVar = this.T.x;
        if (vgaVar != null) {
            vgaVar.b(z && getClosestTab() == 9);
        }
        vga vgaVar2 = this.S.x;
        if (vgaVar2 != null) {
            vgaVar2.b(z && getClosestTab() == 8);
        }
        for (xga xgaVar : this.b2.values()) {
            vfa vfaVar = xgaVar.c;
            if (vfaVar.s != null) {
                vfaVar.x.b(z && getClosestTab() == xgaVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            yr1 yr1Var = this.A0;
            t7Var.setSearchFieldHint(md6.M0((yr1Var != null && yr1Var.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ui));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.si));
        hashSet.add(Integer.valueOf(eve.ti));
        hashSet.add(Integer.valueOf(eve.E6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.kj));
        hashSet.add(Integer.valueOf(eve.ri));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.di));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.r7));
        hashSet.add(Integer.valueOf(eve.n7));
        hashSet.add(Integer.valueOf(eve.q7));
        hashSet.add(Integer.valueOf(eve.Vd));
        hashSet.add(Integer.valueOf(eve.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new v1a(eVar, j, this.f1[1], new ho7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i3 >= egaVarArr.length) {
                break;
            }
            ega egaVar = egaVarArr[i3];
            if (egaVar != null) {
                int i5 = egaVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = egaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(int i, long j, e eVar) {
        sk.s0(eVar, md6.M0(2131751521, null), pm.X2(md6.a0(null, null, 2131744178, getStoriesController().v(i, j))), md6.M0(2131751521, null), true, new tx1((Object) this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i3 >= egaVarArr.length) {
                return f;
            }
            ega egaVar = egaVarArr[i3];
            if (egaVar != null) {
                int i4 = egaVar.y;
                if ((z && i == 8 && A0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(egaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void d1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ave resourceProvider = eVar.getResourceProvider();
        gh ghVar = new gh((Object) this, j, i, (byte) 6);
        Pattern pattern = sk.a;
        sk.O(context, eVar, md6.M0(2131744165, null), md6.M0(2131744164, null), md6.M0(2131744163, null), v, 12, md6.M0(2131745809, null), resourceProvider, ghVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x045c  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        ifa ifaVar;
        n57 n57Var;
        i0d i0dVar;
        c1d c1dVar;
        int i4;
        ArrayList arrayList;
        uga ugaVar;
        int i5;
        int size;
        int i6;
        boolean z;
        ifa ifaVar2;
        int i7;
        int i8;
        ifa ifaVar3;
        int i9;
        int i10;
        ifa ifaVar4;
        int i11 = jq7.X;
        d89 d89Var = this.H;
        d89 d89Var2 = this.x;
        al8 al8Var = this.r;
        d89 d89Var3 = this.w;
        d89 d89Var4 = this.s;
        e eVar = this.k1;
        kga kgaVar = this.y;
        uga ugaVar2 = this.n;
        long j = this.c1;
        ega[] egaVarArr = this.b0;
        pga[] pgaVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != pgaVarArr[intValue3].p) {
                if (this.j1 == null || !pgaVarArr[intValue3].a.isEmpty() || pgaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    d89Var = ugaVar2;
                } else if (intValue3 == 1) {
                    d89Var = d89Var4;
                } else if (intValue3 == 2) {
                    d89Var = d89Var3;
                } else if (intValue3 == 3) {
                    d89Var = al8Var;
                } else if (intValue3 == 4) {
                    d89Var = d89Var2;
                } else if (intValue3 != 5) {
                    d89Var = intValue3 == 15 ? kgaVar : null;
                }
                if (d89Var != null) {
                    for (int i12 = 0; i12 < egaVarArr.length; i12++) {
                        ega egaVar = egaVarArr[i12];
                        if (egaVar != null && (ifaVar2 = egaVar.h) != null && ifaVar2.getAdapter() == d89Var) {
                            egaVarArr[i12].h.I0();
                        }
                    }
                    d89Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = pth.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                pgaVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                d89Var = ugaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                d89Var = d89Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                d89Var = d89Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                d89Var = al8Var;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                d89Var = d89Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                d89Var = kgaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                d89Var = null;
            }
            int size2 = pgaVarArr[i7].a.size();
            if (d89Var != null) {
                i8 = d89Var.b();
                if (d89Var instanceof v79) {
                    ((v79) d89Var).L();
                }
            } else {
                i8 = 0;
            }
            pgaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    n57 n57Var2 = (n57) arrayList2.get(size3);
                    if (pgaVarArr[i7].a(n57Var2, i13, r11, B)) {
                        sparseBooleanArray.put(n57Var2.j1(), r11);
                        pga pgaVar = pgaVarArr[i7];
                        int i14 = pgaVar.m - r11;
                        pgaVar.m = i14;
                        if (i14 < 0) {
                            pgaVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                pgaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                pga pgaVar2 = pgaVarArr[i7];
                if (pgaVar2.l) {
                    pgaVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    n57 n57Var3 = (n57) arrayList2.get(i15);
                    if (pgaVarArr[i7].a(n57Var3, i13, r10, B)) {
                        sparseBooleanArray.put(n57Var3.j1(), true);
                        pga pgaVar3 = pgaVarArr[i7];
                        int i16 = pgaVar3.n - 1;
                        pgaVar3.n = i16;
                        if (i16 < 0) {
                            pgaVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                pga pgaVar4 = pgaVarArr[i7];
                if (pgaVar4.o && pgaVar4.a.size() > 0) {
                    pga pgaVar5 = pgaVarArr[i7];
                    pgaVar5.k = ((n57) pgaVar5.a.get(0)).j1();
                }
                pgaVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                pga pgaVar6 = pgaVarArr[i7];
                if (pgaVar6.i[i13]) {
                    int size4 = pgaVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += pgaVarArr[i7].m;
                    }
                    pgaVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                pga pgaVar7 = pgaVarArr[i7];
                if (pgaVar7.i[i13] && this.V0 != 0) {
                    pgaVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, pgaVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), pgaVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (d89Var != null) {
                ifa ifaVar5 = null;
                for (int i18 = 0; i18 < egaVarArr.length; i18++) {
                    ega egaVar2 = egaVarArr[i18];
                    if (egaVar2 != null && (ifaVar4 = egaVar2.h) != null && ifaVar4.getAdapter() == d89Var) {
                        ifa ifaVar6 = egaVarArr[i18].h;
                        ifaVar6.I0();
                        ifaVar5 = ifaVar6;
                    }
                }
                int b = d89Var.b();
                if (d89Var != ugaVar2) {
                    try {
                        d89Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (ugaVar2.b() == i8) {
                    pm.a4(ifaVar5);
                } else {
                    ugaVar2.f();
                }
                if (!pgaVarArr[i17].a.isEmpty() || pgaVarArr[i17].g) {
                    if (ifaVar5 != null && (d89Var == ugaVar2 || b >= i8)) {
                        j(ifaVar5, i8, sparseBooleanArray);
                    }
                } else if (ifaVar5 != null) {
                    j(ifaVar5, i8, sparseBooleanArray);
                }
                if (ifaVar5 != null && !pgaVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (egaVarArr[i19].y == 0) {
                                int L = ugaVar2.L(0);
                                w();
                                ((h66) ifaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < egaVarArr.length; i20++) {
                            if (!egaVarArr[i20].e() && (ifaVar3 = egaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < ifaVar3.getChildCount(); i23++) {
                                    View childAt = ifaVar3.getChildAt(i23);
                                    if (childAt instanceof bha) {
                                        bha bhaVar = (bha) childAt;
                                        int messageId = bhaVar.getMessageId();
                                        i22 = bhaVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof aea) {
                                        aea aeaVar = (aea) childAt;
                                        int j1 = aeaVar.getMessage().j1();
                                        i22 = aeaVar.getTop();
                                        i21 = j1;
                                    }
                                    if (childAt instanceof wda) {
                                        wda wdaVar = (wda) childAt;
                                        i21 = wdaVar.getMessage().j1();
                                        i22 = wdaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = egaVarArr[i20].y;
                                    if (n0(i24)) {
                                        wga C1 = C1(i24);
                                        if (C1 != null && C1.s != null) {
                                            i9 = 0;
                                            while (i9 < C1.s.i.size()) {
                                                if (i21 == ((n57) C1.s.i.get(i9)).j1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < pgaVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= pgaVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((n57) pgaVarArr[i24].a.get(i9)).j1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = pgaVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((h66) ifaVar3.getLayoutManager()).g1(i10, (-egaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            pga pgaVar8 = pgaVarArr[i17];
            if (pgaVar8.o) {
                if (pgaVar8.a.size() == 0) {
                    O0(i17);
                } else {
                    pgaVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        uga ugaVar3 = ugaVar2;
        if (i == jq7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            jlb O0 = pth.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (lc2.T(O0)) {
                if (longValue2 == 0 && this.V0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < pgaVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (pgaVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
                                i25 = i27;
                                z = true;
                            }
                            i27++;
                            arrayList3 = arrayList4;
                        }
                        i6++;
                        size = i26;
                    }
                    if (z) {
                        this.U0 = true;
                        if (ugaVar3 != null) {
                            ugaVar3.f();
                        }
                        if (d89Var4 != null) {
                            d89Var4.f();
                        }
                        if (d89Var3 != null) {
                            d89Var3.f();
                        }
                        if (al8Var != null) {
                            al8Var.X(false);
                        }
                        if (d89Var2 != null) {
                            d89Var2.f();
                        }
                        if (kgaVar != null) {
                            kgaVar.f();
                        }
                        if (d89Var != null) {
                            d89Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            N0(true);
                        }
                    }
                    R(i25);
                    return;
                }
                if (longValue2 != O0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList32 = (ArrayList) objArr[0];
            size = arrayList32.size();
            i6 = 0;
            z = false;
            int i252 = -1;
            while (i6 < size) {
            }
            if (z) {
            }
            R(i252);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[1];
            boolean B2 = pth.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                n57 n57Var4 = (n57) arrayList5.get(i28);
                if (n57.s1(n57Var4.k) == null || n57Var4.C5()) {
                    arrayList = arrayList5;
                    ugaVar = ugaVar3;
                } else {
                    int i0 = ut6.i0(n57Var4.k);
                    ugaVar = ugaVar3;
                    if (i0 == -1) {
                        return;
                    }
                    pga pgaVar9 = pgaVarArr[i0];
                    arrayList = arrayList5;
                    if (pgaVar9.l) {
                        if (pgaVar9.a(n57Var4, n57.E0(n57Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                ugaVar3 = ugaVar;
            }
            uga ugaVar4 = ugaVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < egaVarArr.length) {
                    int i30 = egaVarArr[i29].y;
                    d89 d89Var5 = i30 == 0 ? ugaVar4 : i30 == z3 ? d89Var4 : i30 == 2 ? d89Var3 : i30 == 3 ? al8Var : i30 == 4 ? d89Var2 : i30 == 5 ? d89Var : i30 == 15 ? kgaVar : null;
                    if (d89Var5 != null) {
                        d89Var5.b();
                        ugaVar4.f();
                        d89Var4.f();
                        d89Var3.f();
                        al8Var.X(false);
                        d89Var2.f();
                        kgaVar.f();
                        d89Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                T1(z3);
                return;
            }
            return;
        }
        if (i == jq7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (pga pgaVar10 : pgaVarArr) {
                    pgaVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = jq7.j2;
        int i33 = jq7.h2;
        int i34 = jq7.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((n57) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < egaVarArr.length; i35++) {
                        int childCount = egaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = egaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof wda) {
                                wda wdaVar2 = (wda) childAt2;
                                if (wdaVar2.getMessage() != null) {
                                    wdaVar2.h(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < egaVarArr.length; i37++) {
                ega egaVar3 = egaVarArr[i37];
                if (egaVar3 != null && (ifaVar = egaVar3.h) != null) {
                    int childCount2 = ifaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = egaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof wda) {
                            wda wdaVar3 = (wda) childAt3;
                            if (wdaVar3.getMessage() != null) {
                                wdaVar3.h(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == jq7.G5) {
            g3b g3bVar = (g3b) objArr[0];
            vfa vfaVar = this.S;
            if (vfaVar == null || g3bVar != vfaVar.s) {
                vfa vfaVar2 = this.T;
                if (vfaVar2 == null || g3bVar != vfaVar2.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        xga xgaVar = (xga) it.next();
                        if (xgaVar.c.s == g3bVar) {
                            i4 = xgaVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            ega R = R(i4);
            if (R != null) {
                if (R.b != (g3bVar.g() > 0)) {
                    R.b = g3bVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                pm.t2(R.h);
                if (R.h.getLayoutManager() instanceof h66) {
                    a89 a89Var = R.h;
                    A(R, a89Var, (h66) a89Var.getLayoutManager());
                }
            }
            zfa zfaVar = this.s1;
            if (zfaVar != null) {
                zfaVar.o0();
                return;
            }
            return;
        }
        if (i == jq7.E5) {
            for (ega egaVar4 : egaVarArr) {
                if (egaVar4 != null && egaVar4.h != null && n0(egaVar4.y)) {
                    if (!p0() || egaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < egaVar4.h.getChildCount(); i39++) {
                            View childAt4 = egaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof bha) {
                                bha bhaVar2 = (bha) childAt4;
                                wo woVar = bhaVar2.T;
                                if (!bhaVar2.h0 || (n57Var = bhaVar2.n) == null || (i0dVar = n57Var.l) == null || (c1dVar = i0dVar.views) == null) {
                                    bhaVar2.R = false;
                                    woVar.t("", false, true);
                                } else {
                                    int i40 = c1dVar.views_count;
                                    bhaVar2.R = i40 > 0;
                                    woVar.t(pm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        pm.t2(egaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == jq7.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                T1(true);
                z();
                return;
            }
            return;
        }
        int i41 = jq7.m3;
        mga mgaVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                mgaVar.F(true);
                T1(true);
                z();
                Z0();
                return;
            }
            return;
        }
        if (i == jq7.r) {
            mgaVar.F(true);
            return;
        }
        if (i == jq7.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                T1(true);
                return;
            }
            return;
        }
        if (i == jq7.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                wfa wfaVar = this.Q;
                if (wfaVar != null) {
                    nlb nlbVar = wfaVar.d;
                    if (nlbVar != null && nlbVar.participants != null) {
                        for (int i42 = 0; i42 < wfaVar.d.participants.participants.size(); i42++) {
                            yeb.a(wfaVar.d.participants.participants.get(i42), longValue4, str);
                        }
                    }
                    for (ega egaVar5 : egaVarArr) {
                        if (egaVar5.y == 7) {
                            pm.a4(egaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            aoc aocVar = (aoc) objArr[1];
            ioc iocVar = (ioc) objArr[2];
            for (int i43 = 0; i43 < egaVarArr.length; i43++) {
                if (egaVarArr[i43].h.getAdapter() == kgaVar) {
                    ifa ifaVar7 = egaVarArr[i43].h;
                    ArrayList arrayList6 = kgaVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        n57 n57Var5 = (n57) arrayList6.get(i44);
                        if (n57Var5 != null && n57Var5.I1() == longValue5) {
                            fec fecVar = n57Var5.k.media;
                            if (fecVar instanceof bfc) {
                                bfc bfcVar = (bfc) fecVar;
                                if (aocVar != null) {
                                    bfcVar.poll = aocVar;
                                }
                                n57.t6(bfcVar, iocVar);
                                kgaVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ofa ofaVar = this.z0;
        if (ofaVar != null) {
            canvas.save();
            canvas.translate(ofaVar.getX(), ofaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        y91 y91Var = this.I0;
        if (y91Var != null) {
            int i = y91Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(y91Var.getX(), y91Var.getY());
                y91Var.setDrawOverlay(true);
                y91Var.draw(canvas);
                y91Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof ega) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.I0 || this.G0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ega[] egaVarArr = this.b0;
        float top = egaVarArr[0].getTop();
        efa efaVar = this.P;
        if (efaVar != null && ((i = egaVarArr[0].y) == 8 || A0(i))) {
            top -= efaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        ave aveVar = this.u1;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        ega[] egaVarArr = this.b0;
        if (egaVarArr[0].y == i) {
            return;
        }
        ega egaVar = egaVarArr[1];
        egaVar.y = i;
        egaVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        ega[] egaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(egaVarArr[0]), indexOfChild(egaVarArr[1])) + 1, f2i.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = pm.I3(str);
        e eVar = this.k1;
        if (I3) {
            sk.n0(eVar, str, true, true);
        } else {
            i4h.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) md6.M0(2131746233, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new jm2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) md6.M0(2131744192, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        return this.k1.getConnectionsManager().getConnectionState() == 3;
    }

    public int g1() {
        return -1;
    }

    public SparseArray<n57> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        ega egaVar;
        ega egaVar2;
        g3b g3bVar;
        g3b g3bVar2;
        float f = 1.0f;
        ega[] egaVarArr = this.b0;
        if (egaVarArr != null && (egaVar = egaVarArr[0]) != null && (egaVar2 = egaVarArr[1]) != null && egaVar.r != null && egaVar2.r != null) {
            int i = egaVar.y;
            int i3 = egaVar2.y;
            boolean z = A0(i) || i == 8;
            boolean z2 = A0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - egaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - egaVarArr[1].r.getVisibilityFactor();
                wga C1 = C1(egaVarArr[0].y);
                if (i == 8 || (C1 != null && (g3bVar2 = C1.s) != null && g3bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                wga C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (g3bVar = C12.s) == null || g3bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pm.V1(visibilityFactor, f, Math.abs(egaVarArr[0].getTranslationX() / egaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[1];
        if (egaVar != null && egaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return egaVarArr[1].y;
            }
            if (Math.abs(egaVarArr[1].getTranslationX()) < egaVarArr[1].getMeasuredWidth() / 2.0f) {
                return egaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public a89 getCurrentListView() {
        ufa ufaVar;
        ega egaVar = this.b0[0];
        int i = egaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (ufaVar = this.M) == null) ? egaVar.h : ufaVar.a.E0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public p39 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        efa efaVar = this.P;
        if (efaVar != null && currentTabId == 8) {
            int currentAlbumId = efaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public m8c getStoriesArea() {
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
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                return f;
            }
            ega egaVar = egaVarArr[i];
            if (egaVar != null) {
                f = ((1.0f - Math.abs(egaVar.getTranslationX() / getWidth())) * egaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        arrayList.add(new hwe(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.t6));
        int i = eve.t8;
        arrayList.add(new hwe(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new hwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new hwe(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = eve.s8;
        ImageView imageView = this.t0;
        arrayList.add(new hwe(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (gwe) null, i3));
        arrayList.add(new hwe(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (gwe) null, eve.pi));
        ofa ofaVar = this.z0;
        arrayList.add(new hwe(ofaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.oi));
        arrayList.add(new hwe(ofaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.ni));
        arrayList.add(new hwe(ofaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.qi));
        y91 y91Var = this.I0;
        if (y91Var != null) {
            arrayList.add(new hwe(y91Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (gwe) null, eve.p7));
            arrayList.add(new hwe(y91Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (gwe) null, eve.o7));
            arrayList.add(new hwe(y91Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (gwe) null, eve.s7));
            arrayList.add(new hwe(y91Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (gwe) null, eve.u7));
        }
        final int i4 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i4 >= egaVarArr.length) {
                return arrayList;
            }
            gwe gweVar = new gwe() { // from class: uea
                @Override // gwe
                public final void b() {
                    ega[] egaVarArr2 = yga.this.b0;
                    int i5 = i4;
                    ifa ifaVar = egaVarArr2[i5].h;
                    if (ifaVar != null) {
                        int childCount = ifaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = egaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof cha) {
                                cha chaVar = (cha) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    chaVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof ww8) {
                                ((ww8) childAt).w(0);
                            } else if (childAt instanceof vhf) {
                                ((vhf) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // gwe
                public final void a(float f) {
                }
            };
            arrayList.add(new hwe(egaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c6));
            arrayList.add(new hwe(egaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
            int i5 = eve.b6;
            arrayList.add(new hwe(egaVarArr[i4].h, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, i5));
            arrayList.add(new hwe(egaVarArr[i4].h, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, gweVar, eve.h6));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.I7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.J7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.K7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.L7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.M7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.N7));
            arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, eve.O7));
            int i6 = eve.c7;
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_13, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i6));
            int i7 = eve.e7;
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_14, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i7));
            arrayList.add(new hwe(egaVarArr[i4].h, 8, new Class[]{aea.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (gwe) null, eve.ij));
            arrayList.add(new hwe(egaVarArr[i4].h, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, i5));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_13, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i6));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_14, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i7));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_13, new Class[]{dea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i6));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_14, new Class[]{dea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i7));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_13, new Class[]{cha.class}, (Paint) null, (Drawable[]) null, gweVar, i6));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_14, new Class[]{cha.class}, (Paint) null, (Drawable[]) null, gweVar, i7));
            arrayList.add(new hwe(egaVarArr[i4].h, 0, new Class[]{ew2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (gwe) null, eve.ui));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_13, new Class[]{ew2.class}, (Paint) null, (Drawable[]) null, gweVar, i6));
            arrayList.add(new hwe(egaVarArr[i4].h, TLObject.FLAG_14, new Class[]{ew2.class}, (Paint) null, (Drawable[]) null, gweVar, i7));
            arrayList.add(new hwe(egaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (gwe) null, eve.V6));
            arrayList.add(new hwe(egaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
            arrayList.add(new hwe(egaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(hga hgaVar, e eVar, long j, int i) {
        String p = j > 0 ? hif.p(rd7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : lc2.K(false, rd7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)));
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        s98.r(sb, rd7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        hgaVar.i0(R.drawable.media_share, new y9a((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 2), md6.M0(2131744171, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        n57 n57Var;
        a9c a9cVar;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (n57Var = (n57) sparseArrayArr[i].get(num.intValue())) != null && (a9cVar = n57Var.k) != null && a9cVar.noforwards) {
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

    public final void h1(ArrayList arrayList, boolean z) {
        vfa vfaVar = this.S;
        if (vfaVar == null || vfaVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.H2.f()) {
            b50.w(md6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        g3b g3bVar = vfaVar.s;
        int i = g3bVar.c;
        ArrayList arrayList2 = g3bVar.g;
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
        boolean z3 = arrayList3.size() > rd7.w1(i).r4.H2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i3) != arrayList3.get(i3)) {
                        z4 = true;
                        break;
                    }
                    i3++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                g3bVar.d(true);
                hne hneVar = new hne();
                hneVar.id.addAll(arrayList2);
                hneVar.peer = rd7.w1(i).n1(g3bVar.d);
                ConnectionsManager.getInstance(i).sendRequest(hneVar, new gf1((byte) 13));
            }
            z2 = z3;
        }
        if (z2) {
            b50.w(md6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), d41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            d41.b0(eVar).I(R.raw.ic_pin, pm.X2(md6.G(arrayList.size(), "StoriesPinned", new Object[0])), md6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            b50.w(md6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void i(hga hgaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = hgaVar.i0(R.drawable.msg_zoomin, new Runnable(this) { // from class: pea
            public final /* synthetic */ yga b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                yga ygaVar = this.b;
                switch (b2) {
                    case 0:
                        ygaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        ygaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, md6.M0(2131748256, null), false, false);
        final byte b2 = 1;
        viewArr[1] = hgaVar.i0(R.drawable.msg_zoomout, new Runnable(this) { // from class: pea
            public final /* synthetic */ yga b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                yga ygaVar = this.b;
                switch (b22) {
                    case 0:
                        ygaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        ygaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, md6.M0(2131748255, null), false, false);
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

    public final boolean i0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || A0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.O != null;
    }

    public final boolean i1(MotionEvent motionEvent, boolean z) {
        ega egaVar;
        bfa bfaVar;
        int closestTab = getClosestTab();
        ofa ofaVar = this.z0;
        int i = -1;
        int i3 = ofaVar.S.get(ofaVar.n + (z ? 1 : -1), -1);
        efa efaVar = this.P;
        if (efaVar != null) {
            if (A0(closestTab) || closestTab == 8) {
                rrf rrfVar = efaVar.b;
                i = rrfVar.f0.get(rrfVar.J + (z ? 1 : -1), -1);
            } else if (A0(i3) || i3 == 8) {
                i = efaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = A1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.e0 == null || q()) {
                this.f0 = X(0.0f);
                Q1(0.0f);
            } else {
                setSearchItemVisibility(z0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !A0(getClosestTab())))) {
                ega[] egaVarArr = this.b0;
                ega egaVar2 = egaVarArr[0];
                if (egaVar2 != null && egaVar2.y == 13 && (bfaVar = this.N) != null) {
                    es0 es0Var = bfaVar.n;
                    if (!z) {
                    }
                }
                ega egaVar3 = egaVarArr[0];
                cfa cfaVar = this.O;
                if (egaVar3 != null && egaVar3.y == 14 && cfaVar != null) {
                    es0 es0Var2 = cfaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (egaVar = egaVarArr[0]) == null || egaVar.y != 13) && ((cfaVar == null || !cfaVar.h()) && (efaVar == null || !efaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    ofaVar.setEnabled(false);
                    ega egaVar4 = egaVarArr[1];
                    egaVar4.y = i3;
                    egaVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        egaVarArr[1].setTranslationX(egaVarArr[0].getMeasuredWidth());
                    } else {
                        egaVarArr[1].setTranslationX(-egaVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(ifa ifaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ifaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = ifaVar.getChildAt(i3);
            if (childAt instanceof fl4) {
                view = childAt;
            }
        }
        if (view != null) {
            ifaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new sfa(this, ifaVar, sparseBooleanArray, (fl4) view, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        cfa cfaVar = this.O;
        if (cfaVar != null && cfaVar.h()) {
            return cfaVar.g();
        }
        efa efaVar = this.P;
        if (efaVar == null || !efaVar.f) {
            return false;
        }
        if (efaVar.a()) {
            return true;
        }
        wga reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    @Override // bg3
    public final void k(fg3 fg3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(fg3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        v9b orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = fg3Var.getDialogId();
        w3b a = w3b.a((a89) fg3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? pm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public final void k0() {
        pm.r(this.D0);
        pl1 pl1Var = this.B0;
        if (pl1Var.getTag() == null) {
            return;
        }
        pl1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(pl1Var, (Property<pl1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pl1Var, (Property<pl1, Float>) View.TRANSLATION_Y, (-pm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(q33.g);
        this.C0.addListener(new pfa(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(d89 d89Var) {
        if (d89Var instanceof uga) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (d89Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        kga kgaVar = this.y;
        if (d89Var == kgaVar) {
            kgaVar.r = null;
        }
    }

    @Override // bg3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public final void m(boolean z) {
        p39 p39Var = this.j0;
        if (p39Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || p39Var.getAnimatedDrawable().e0 >= 20) {
            p39Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            p39Var.getAnimatedDrawable().L(0);
        }
        p39Var.getAnimatedDrawable().start();
    }

    public boolean m0() {
        return !(this instanceof ig5);
    }

    public final void m1(int i) {
        ofa ofaVar;
        if (this.C1 || (ofaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        ofaVar.h(null, i, ofaVar.T.get(i));
    }

    public final void n1(float f, int i) {
        ofa ofaVar = this.z0;
        if (ofaVar != null) {
            ofaVar.j(f, A0(i) ? 8 : i);
        }
        efa efaVar = this.P;
        if (efaVar != null) {
            rrf rrfVar = efaVar.b;
            if (A0(i)) {
                rrfVar.h(f, z1(i));
            } else if (i == 8) {
                rrfVar.h(f, 0);
            }
        }
    }

    public final void o() {
        int i = this.S1;
        int i3 = this.e2;
        r1((pm.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        r1(i4, this.z0);
        r1(i4, this.s0);
        r1(pm.M(52.0f) + i + i3, this.B0);
        r1(pm.M(4.0f) + i + i3, this.A0);
        r1(pm.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, nlb nlbVar) {
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                if (this.d == 0) {
                    wfa wfaVar = this.Q;
                    wfaVar.d = nlbVar;
                    wfaVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < egaVarArr.length; i3++) {
                    ega egaVar = egaVarArr[i3];
                    if (egaVar.y == 7 && egaVar.h.getAdapter() != null) {
                        pm.t2(egaVarArr[i3].h);
                    }
                }
                return;
            }
            ega egaVar2 = egaVarArr[i];
            if (egaVar2.y == 7 && egaVar2.h.getAdapter() != null && egaVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                return;
            }
            ifa ifaVar = egaVarArr[i].h;
            if (ifaVar != null) {
                ifaVar.getViewTreeObserver().addOnPreDrawListener(new tfa(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.z0.L || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        yga ygaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        zfa zfaVar = this.s1;
        int i6 = 0;
        int height = zfaVar.j() != null ? zfaVar.j().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                ygaVar = this;
                i4 = i;
            } else if (childAt instanceof ega) {
                ygaVar = this;
                i4 = i;
                ygaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                ifa ifaVar = ((ega) childAt).h;
                ifaVar.setPadding(ifaVar.getPaddingLeft(), ifaVar.i3, ifaVar.getPaddingRight(), ifaVar.j3);
            } else {
                ygaVar = this;
                i4 = i;
                i5 = i3;
                ygaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = ygaVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = ygaVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !t0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    yh5 yh5Var = this.t1;
                    if (yh5Var != null) {
                        yh5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= pm.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z = this.m1;
                    ega[] egaVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!i1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            egaVarArr[0].setTranslationX(0.0f);
                            egaVarArr[1].setTranslationX(this.a1 ? egaVarArr[0].getMeasuredWidth() : -egaVarArr[0].getMeasuredWidth());
                            n1(0.0f, egaVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= pm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            i1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        egaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            egaVarArr[1].setTranslationX(egaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            egaVarArr[1].setTranslationX(x - egaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / egaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.f0 = X(abs2);
                            Q1(abs2);
                            float W = W(abs2);
                            this.g0 = W;
                            this.i0.setVisibility((W == 0.0f || !q() || o0()) ? 4 : 0);
                        } else {
                            this.f0 = 0.0f;
                        }
                        M1(false);
                        n1(abs2, egaVarArr[1].y);
                        a1(getTabProgress());
                        Z0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    y1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean p0 = p0();
        long j = this.c1;
        e eVar = this.k1;
        if (p0) {
            w8d b2 = rd7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (z0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        w8d b2;
        long j = this.c1;
        return j > 0 && (b2 = rd7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        o();
        byte b = 0;
        cfa cfaVar = this.O;
        if (cfaVar != null) {
            if (cfaVar.Q != i3 || cfaVar.R != i4) {
                cfaVar.Q = i3;
                cfaVar.R = i4;
                cfaVar.setClipChildren(i3 == 0 && i4 == 0);
                cfaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                cfaVar.q();
            }
            K1();
        }
        for (ega egaVar : this.b0) {
            if (egaVar != null) {
                egaVar.setClipChildren(false);
                N1(egaVar);
                setPageOverscan(egaVar.h);
                int paddingTop = egaVar.h.getPaddingTop();
                ifa ifaVar = egaVar.h;
                int paddingLeft = ifaVar.getPaddingLeft();
                ifa ifaVar2 = egaVar.h;
                int V = V(egaVar.y);
                ifaVar2.k3 = V;
                int paddingRight = egaVar.h.getPaddingRight();
                ifa ifaVar3 = egaVar.h;
                int U = U(z0());
                ifaVar3.l3 = U;
                ifaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - egaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(egaVar.h, new jea(egaVar, paddingTop2, b));
                }
                egaVar.r.setPadding(0, i, 0, i5);
                ufa ufaVar = this.M;
                if (ufaVar != null && ufaVar.getParent() == egaVar) {
                    r1(pm.M(56.0f) + i, ufaVar);
                }
                bfa bfaVar = this.N;
                if (bfaVar != null && bfaVar.getParent() == egaVar) {
                    r1(i, bfaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof ig5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return lc2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        sja sjaVar = this.f;
        if (sjaVar != null) {
            sjaVar.Z(i, z);
        }
    }

    public final boolean r0() {
        if (v0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.r1) {
            return closestTab == 8 || closestTab == 13 || A0(closestTab);
        }
        return false;
    }

    public final boolean s() {
        ega egaVar;
        ega[] egaVarArr = this.b0;
        if (egaVarArr != null && (egaVar = egaVarArr[0]) != null) {
            boolean n0 = n0(egaVar.y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public void s1(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            X0();
            sja sjaVar = this.f;
            if (sjaVar != null) {
                if (z) {
                    S1();
                    sjaVar.h0();
                } else {
                    sjaVar.M();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            byte b = 0;
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.E1.setDuration(180L);
            this.E1.addListener(new qfa(this, z, b));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(nlb nlbVar) {
        nlb nlbVar2 = this.W0;
        boolean z = nlbVar2 != null && nlbVar2.stories_pinned_available;
        this.W0 = nlbVar;
        if (nlbVar != null) {
            long j = nlbVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    pga[] pgaVarArr = this.i1;
                    if (i >= pgaVarArr.length) {
                        break;
                    }
                    if (pgaVarArr[i].b[1].size() == 0) {
                        pga pgaVar = pgaVarArr[i];
                        pgaVar.j[1] = this.W0.migrated_from_max_id;
                        pgaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        nlb nlbVar3 = this.W0;
        if (nlbVar3 == null || z == nlbVar3.stories_pinned_available) {
            return;
        }
        ofa ofaVar = this.z0;
        if (ofaVar != null) {
            ofaVar.setInitialTabId(o0() ? 9 : 8);
        }
        T1(true);
        E1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        T1(true);
        z();
    }

    public void setForwardRestrictedHint(yh5 yh5Var) {
        this.t1 = yh5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        T1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                ofa ofaVar = this.z0;
                int currentTabId = ofaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != ofaVar.getFirstTabId()) {
                    int firstTabId = ofaVar.getFirstTabId();
                    ofaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    E1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            N0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i6 >= egaVarArr.length) {
                break;
            }
            egaVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        gk3 gk3Var = this.G0;
        if (gk3Var == null) {
            y91 y91Var = this.I0;
            if (y91Var != null) {
                y91Var.setTranslationY(pm.M(48.0f) + i3);
            }
        } else if (gk3Var != null) {
            gk3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        pl1 pl1Var = this.B0;
        pl1Var.setTranslationY((pl1Var.getTag() == null ? -pm.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(n15 n15Var) {
        this.W1 = n15Var;
        cfa cfaVar = this.O;
        if (cfaVar != null) {
            cfaVar.setGlassEngine(n15Var);
        }
        for (ega egaVar : this.b0) {
            if (egaVar != null) {
                egaVar.h.setCaptureSectionsDecoratorAllowed(true);
                n15Var.b(egaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            ega[] egaVarArr = this.b0;
            if (egaVarArr != null) {
                for (ega egaVar : egaVarArr) {
                    if (egaVar != null) {
                        ifa ifaVar = egaVar.h;
                        int paddingLeft = ifaVar.getPaddingLeft();
                        ifa ifaVar2 = egaVar.h;
                        int i3 = ifaVar2.i3;
                        int paddingRight = ifaVar2.getPaddingRight();
                        ifa ifaVar3 = egaVar.h;
                        int U = U(z0());
                        ifaVar3.l3 = U;
                        ifaVar.setPadding(paddingLeft, i3, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a == z) {
            return;
        }
        w();
        this.a = z;
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                return;
            }
            I1(egaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(x8d x8dVar) {
        x8d x8dVar2 = this.X0;
        boolean z = x8dVar2 != null && x8dVar2.stories_pinned_available;
        this.X0 = x8dVar;
        T1(true);
        if (x8dVar == null || z == x8dVar.stories_pinned_available) {
            return;
        }
        m1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i3 >= egaVarArr.length) {
                break;
            }
            y22 y22Var = egaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            ega egaVar = egaVarArr[i3];
            y22 y22Var2 = egaVar.r;
            int i4 = egaVar.y;
            boolean z = i4 == 8 || A0(i4);
            int M2 = pm.M(12.0f) + pm.M(48.0f) + this.S1 + (z ? pm.M(42.0f) : 0);
            if (y22Var2.a.getMeasuredHeight() > 0) {
                M = y22Var2.a.getMeasuredHeight();
            } else {
                M = pm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, pm.M(30.0f) + (((M2 << 1) + M) - (y22Var2.getPaddingTop() - y22Var2.getPaddingBottom()))))) / 2.0f;
            y22Var.setTranslationY(f);
            egaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        bfa bfaVar = this.N;
        if (bfaVar != null) {
            bfaVar.setVisibleHeight(i);
        }
        cfa cfaVar = this.O;
        if (cfaVar != null) {
            cfaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        ega egaVar;
        ega[] egaVarArr = this.b0;
        if (egaVarArr != null && (egaVar = egaVarArr[0]) != null && (!this.d1 || !n0(egaVar.y))) {
            boolean n0 = n0(egaVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        ega[] egaVarArr = this.b0;
        if (egaVarArr == null) {
            return false;
        }
        for (ega egaVar : egaVarArr) {
            if (egaVar != null && egaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        ega[] egaVarArr = this.b0;
        ega egaVar = egaVarArr[0];
        return (egaVar == null || egaVar.h.getFastScroll() == null || !egaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(int i, boolean z) {
        int i3;
        ega R;
        iga igaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && n0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        pga[] pgaVarArr = this.i1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = pgaVarArr[0].e;
            int K0 = R.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        igaVar = null;
                        break;
                    } else {
                        if (K0 <= ((iga) arrayList.get(i4)).b) {
                            igaVar = (iga) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (igaVar == null) {
                    igaVar = (iga) b50.g(1, arrayList);
                }
                if (igaVar != null) {
                    i3 = igaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    k91 k91Var = new k91(pgaVarArr[0].q, i3, bundle);
                    k91Var.Q = new vm7(this, (byte) 24);
                    this.k1.presentFragment(k91Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        k91 k91Var2 = new k91(pgaVarArr[0].q, i3, bundle);
        k91Var2.Q = new vm7(this, (byte) 24);
        this.k1.presentFragment(k91Var2);
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.v1.a(e0(eve.X5));
            ye0 ye0Var = this.u0;
            if (ye0Var != null) {
                ye0Var.a(e0(eve.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(eve.s8));
            }
            G1();
            invalidate();
            for (ega egaVar : this.b0) {
                if (egaVar != null && egaVar.P) {
                    egaVar.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final boolean v0() {
        cfa cfaVar = this.O;
        if (cfaVar != null && cfaVar.h()) {
            return true;
        }
        efa efaVar = this.P;
        return efaVar != null && efaVar.f;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        efa efaVar = this.P;
        if (z1 != i) {
            if (efaVar != null) {
                efaVar.b.f(i, efaVar.d.i(i));
                return;
            }
            return;
        }
        efaVar.setReorderingAlbums(true);
        xga A1 = A1(i);
        vfa vfaVar = A1.c;
        ega R = R(A1.a);
        if (R == null) {
            return;
        }
        ifa ifaVar = R.h;
        for (int i3 = 0; i3 < ifaVar.getChildCount(); i3++) {
            View childAt = ifaVar.getChildAt(i3);
            if (childAt instanceof bha) {
                ((bha) childAt).l(true, true);
            }
        }
        if (vfaVar != null) {
            if (!vfaVar.y) {
                vfaVar.y = true;
            }
            this.y1 = vfaVar.P();
        }
        M1(true);
    }

    public final void w() {
        f95 f95Var;
        View[] viewPages;
        bfa bfaVar = this.N;
        if (bfaVar != null && (viewPages = bfaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof ns0) {
                    ((ns0) view).h.c();
                }
            }
        }
        ega[] egaVarArr = this.b0;
        if (egaVarArr != null) {
            for (ega egaVar : egaVarArr) {
                if (egaVar != null && (f95Var = egaVar.O) != null) {
                    f95Var.c();
                }
            }
        }
    }

    public final boolean w0(int i) {
        return i == 7 ? this.s1.q0() : (x0() || i == 0 || n0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void w1() {
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.b0;
            if (i >= egaVarArr.length) {
                return;
            }
            int childCount = egaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = egaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof ew2) {
                    ImageReceiver photoImage = ((ew2) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.v0();
                    }
                }
            }
            i++;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        bfa bfaVar;
        ufa ufaVar;
        cfa cfaVar;
        ega[] egaVarArr = this.b0;
        int length = egaVarArr.length;
        for (int i = 0; i < length; i++) {
            ega egaVar = egaVarArr[i];
            if (egaVar != null && egaVar.getVisibility() == 0) {
                if (egaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (vrf.c(egaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        egaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (egaVar.y == 14 && (cfaVar = this.O) != null && cfaVar.getParent() == egaVar) {
                    for (View view : cfaVar.h.getViewPages()) {
                        if ((view instanceof uv8) && view.getVisibility() == 0) {
                            za zaVar = ((uv8) view).f;
                            mm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    a89 currentListView = (egaVar.y == 12 && (ufaVar = this.M) != null && ufaVar.getParent() == egaVar) ? ufaVar.a.E0 : (egaVar.y == 13 && (bfaVar = this.N) != null && bfaVar.getParent() == egaVar) ? bfaVar.getCurrentListView() : egaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        mm0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void x1(boolean z) {
        xga A1 = A1(z1(getClosestTab()));
        vfa vfaVar = A1.c;
        if (vfaVar != null && vfaVar.s != null) {
            ArrayList P = vfaVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    vfaVar.s.C(P, true);
                }
            } else if (z2) {
                vfaVar.s.C(this.y1, false);
                vfaVar.f();
            }
        }
        this.y1 = null;
        efa efaVar = this.P;
        if (z) {
            efaVar.setReorderingAlbums(false);
        } else {
            efaVar.d(false, false);
        }
        ega R = R(A1.a);
        if (R != null) {
            ifa ifaVar = R.h;
            for (int i = 0; i < ifaVar.getChildCount(); i++) {
                View childAt = ifaVar.getChildAt(i);
                if (childAt instanceof bha) {
                    ((bha) childAt).l(false, true);
                }
            }
        }
        if (vfaVar == null || !vfaVar.y) {
            return;
        }
        vfaVar.y = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        yga ygaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        ega R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                xc4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                ygaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new m02(ygaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new vx9(R, (byte) 12)).setDuration(200L).start();
                sga sgaVar = ygaVar.j1;
                int[] iArr = sgaVar.c;
                arrayList = sgaVar.n[0].a;
                pga[] pgaVarArr = ygaVar.i1;
                pga pgaVar = pgaVarArr[0];
                int[] iArr2 = pgaVar.f;
                iArr2[1] = 0;
                b = pgaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                pgaVar.h = false;
                long j = ygaVar.c1;
                ygaVar.C0(0, !pth.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                ygaVar.N0(false);
                ygaVar.s1.o0();
                boolean B = pth.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    n57 n57Var = (n57) arrayList.get(i);
                    pga pgaVar2 = pgaVarArr[0];
                    byte b2 = pgaVar2.q;
                    if (b2 == 0) {
                        pgaVar2.a(n57Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (n57.f4(n57Var.k)) {
                            pgaVarArr[0].a(n57Var, 0, false, B);
                        }
                    } else if (!n57.f4(n57Var.k)) {
                        pgaVarArr[0].a(n57Var, 0, false, B);
                    }
                }
            }
        }
        ygaVar = this;
        sga sgaVar2 = ygaVar.j1;
        int[] iArr3 = sgaVar2.c;
        arrayList = sgaVar2.n[0].a;
        pga[] pgaVarArr2 = ygaVar.i1;
        pga pgaVar3 = pgaVarArr2[0];
        int[] iArr22 = pgaVar3.f;
        iArr22[1] = 0;
        b = pgaVar3.q;
        if (b != 0) {
        }
        pgaVar3.h = false;
        long j3 = ygaVar.c1;
        ygaVar.C0(0, !pth.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        ygaVar.N0(false);
        ygaVar.s1.o0();
        boolean B2 = pth.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final void y1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    i1(motionEvent, f < 0.0f);
                }
            }
            if (this.m1) {
                ega[] egaVarArr = this.b0;
                float x = egaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) egaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vx9(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(egaVarArr[0], (Property<ega, Float>) property, 0.0f), ObjectAnimator.ofFloat(egaVarArr[1], (Property<ega, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(egaVarArr[0], (Property<ega, Float>) property, 0.0f), ObjectAnimator.ofFloat(egaVarArr[1], (Property<ega, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = egaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(egaVarArr[0], (Property<ega, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(egaVarArr[1], (Property<ega, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(egaVarArr[0], (Property<ega, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(egaVarArr[1], (Property<ega, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(jq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new pfa(this, b));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Z0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    public final void z() {
        ofa ofaVar = this.z0;
        if (ofaVar.e(ofaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = ofaVar.getFirstTabId();
        ofaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        E1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? ofaVar.getCurrentTabId() : -1;
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        xga B1 = B1(i);
        if (B1 == null) {
            return -1;
        }
        return B1.b;
    }

    public void R0() {
    }

    public void X0() {
    }

    @Override // bg3
    public final void r() {
    }

    public void Q0(SparseArray sparseArray) {
    }

    public void Y0(boolean z) {
    }

    public int j1(int i) {
        return i;
    }

    @Override // bg3
    public final void n(fg3 fg3Var) {
    }

    @Override // bg3
    public final void u(fg3 fg3Var) {
    }

    @Override // bg3
    public final void v(fg3 fg3Var) {
    }
}
