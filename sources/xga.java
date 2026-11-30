// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class xga extends nx0 implements ap7 {
    public static final /* synthetic */ int T2 = 0;
    public final yfa A1;
    public TL_stories.StoryItem A2;
    public final yfa B1;
    public lr5 B2;
    public final r65 C1;
    public int C2;
    public final r65 D1;
    public boolean D2;
    public final oe4 E1;
    public m8 E2;
    public final qga F1;
    public int F2;
    public final vga G1;
    public boolean G2;
    public final uga H1;
    public boolean H2;
    public final ArrayList I1;
    public int I2;
    public final String[] J1;
    public final dr3 J2;
    public final byte K1;
    public final l05 K2;
    public final o5b L1;
    public final ll0 L2;
    public final Drawable M1;
    public final ll0 M2;
    public final View[] N1;
    public final ll0 N2;
    public final AnimatorSet[] O1;
    public final mr0 O2;
    public final ej6 P1;
    public final jl0 P2;
    public final HashMap Q1;
    public final rl0 Q2;
    public final lga R1;
    public final jl0 R2;
    public int S1;
    public boolean S2;
    public boolean T1;
    public final boolean U1;
    public boolean V1;
    public final int W1;
    public final FrameLayout X1;
    public final LinearLayout Y1;
    public final xg2 Z1;
    public final cv1 a2;
    public final Activity b2;
    public final boolean c2;
    public boolean d2;
    public final TextPaint e2;
    public TLRPC.TL_exportedMessageLink f2;
    public boolean g2;
    public boolean h2;
    public final boolean i2;
    public final String[] j2;
    public int k2;
    public final FrameLayout l1;
    public int l2;
    public final bga m1;
    public boolean m2;
    public final cga n1;
    public nga n2;
    public final mi3 o1;
    public float o2;
    public final bga p1;
    public float p2;
    public final FrameLayout q1;
    public float q2;
    public float r1;
    public ValueAnimator r2;
    public final vs8 s1;
    public final q89 s2;
    public final FrameLayout t1;
    public final or4 t2;
    public final qoa u1;
    public final a u2;
    public final FrameLayout v1;
    public boolean v2;
    public final FrameLayout w1;
    public hsa w2;
    public final LinearLayout x1;
    public TLRPC.Dialog x2;
    public AnimatorSet y1;
    public final jga y2;
    public final l99 z1;
    public ArrayList z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xga(Context context, cv1 cv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, kqb kqbVar) {
        super(1, kqbVar, context, true);
        byte b;
        int i;
        float f;
        yfa yfaVar;
        yfa yfaVar2;
        float f2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.J1 = strArr;
        this.N1 = new View[2];
        this.O1 = new AnimatorSet[2];
        this.P1 = new ej6();
        this.Q1 = new HashMap();
        this.S1 = -1;
        final byte b4 = 0;
        this.T1 = false;
        new Paint(1);
        this.e2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.j2 = strArr2;
        this.z2 = new ArrayList();
        byte b5 = 4;
        int i3 = 4;
        while (true) {
            b = 12;
            if (i3 >= 32) {
                i = 80;
                break;
            }
            i = (1 << i3) - 12;
            if (80 <= i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = i / 8;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        this.B2 = lr5.e;
        this.C2 = 4;
        this.D2 = true;
        this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        gl.T(getWindow());
        l05 d = this.X0.d(new sfa(this, b5));
        this.K2 = d;
        if (Build.VERSION.SDK_INT < 31 || !kha.f()) {
            this.J2 = null;
            ll0 ll0Var = new ll0(d, d, d);
            ll0Var.j = this.X0;
            this.M2 = ll0Var;
            this.L2 = ll0Var;
            this.N2 = ll0Var;
        } else {
            dr3 dr3Var = new dr3(false);
            this.J2 = dr3Var;
            this.X0.a(dr3Var);
            o05 o05Var = new o05(d);
            o05Var.f = d;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            o05 o05Var2 = new o05(d);
            o05Var2.f = d;
            o05Var2.d = dr3Var;
            o05Var2.e = -3;
            ll0 ll0Var2 = new ll0(o05Var, o05Var, o05Var);
            this.L2 = ll0Var2;
            ll0Var2.k = true;
            int M = l96.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var2.j = this.X0;
            ll0 ll0Var3 = new ll0(o05Var2, o05Var2, o05Var2);
            this.M2 = ll0Var3;
            ll0Var3.k = true;
            int M2 = gl.M(48.0f);
            ll0Var3.d = M2;
            ll0Var3.e = M2;
            sz4 sz4Var = this.X0;
            ll0Var3.j = sz4Var;
            ll0 ll0Var4 = new ll0(d, d, d);
            this.N2 = ll0Var4;
            ll0Var4.j = sz4Var;
        }
        this.J0 = kqbVar;
        this.U1 = z4;
        this.b2 = gl.X(context);
        this.c2 = z3;
        byte b6 = 3;
        if (z3) {
            this.J0 = new f63(b6);
        }
        d.a(pqb.v0(pqb.d6, this.J0));
        this.a2 = cv1Var;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.M1 = e;
        int i5 = pqb.h5;
        this.b0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(pqb.v0(i5, this.J0), PorterDuff.Mode.MULTIPLY));
        this.y = true;
        this.W = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            y57 y57Var = (y57) arrayList.get(0);
            String q = fg3.q(ce7.s1(this.a).b2(y57.B0(y57Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                uv6.u(sb, ce7.s1(this.a).N2, "/", q, "/");
                sb.append(y57Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && y57Var.z2()) {
                    strArr2[0] = b00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.I1 = arrayList;
        this.H1 = new uga(this, context);
        this.i2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.G = true;
        this.z0 = new tt(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                y57 y57Var2 = (y57) this.I1.get(i6);
                if (y57Var2.C4()) {
                    this.K1 = (byte) 3;
                } else if (y57Var2.S3()) {
                    byte b7 = y57Var2.Y3() ? (byte) 2 : (byte) 1;
                    this.K1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.g2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((y57) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = ce7.s1(this.a).h1(((y57) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new zm7(this, context, (byte) 27));
        }
        jga jgaVar = new jga(this, context);
        this.y2 = jgaVar;
        this.b = jgaVar;
        jgaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.u0;
        viewGroup.setPadding(i7, 0, i7, this.B2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        frameLayout.setBackground(new kga(this));
        if (this.c2 && this.j2[1] != null) {
            lga lgaVar = new lga(this, context);
            this.R1 = lgaVar;
            frameLayout.addView(lgaVar, que.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        or4 or4Var = new or4(context, this.J0);
        this.t2 = or4Var;
        dga dgaVar = new dga(this, b2);
        l7 l7Var = or4Var.r;
        l7Var.addTextChangedListener(dgaVar);
        l7Var.setHint(sc6.M0(2131745160, null));
        l7Var.setOnEditorActionListener(new j(this, (byte) 24));
        or4Var.setCloseButtonOnClickListener(new tfa(this, b4));
        frameLayout.addView(or4Var, que.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.u2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = pqb.j5;
        nrb.l(aVar, 5, i8, this.J0);
        nrb.l(aVar, 6, pqb.q5, this.J0);
        nrb.l(aVar, 1, pqb.z6, null);
        nrb.l(aVar, 3, pqb.u8, null);
        aVar.setActionBarMenuOnItemClick(new xp8(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, que.e(-1, 58, 83));
        l99 l99Var = new l99(context, this.J0);
        this.z1 = l99Var;
        r65 r65Var = new r65(4);
        this.D1 = r65Var;
        l99Var.setLayoutManager(r65Var);
        r65Var.O = new zfa(this, b3);
        l99Var.setOnScrollListener(new aga(this, b3));
        vga vgaVar = new vga(this, context);
        this.G1 = vgaVar;
        l99Var.setAdapter(vgaVar);
        int i9 = pqb.A5;
        nrb.l(l99Var, 21, i9, this.J0);
        l99Var.setVerticalScrollBarEnabled(false);
        l99Var.setHorizontalScrollBarEnabled(false);
        l99Var.setOverScrollMode(2);
        l99Var.setSelectorDrawableColor(0);
        byte b8 = 14;
        l99Var.setItemSelectorColorProvider(new eu9(b8));
        l99Var.setPadding(0, 0, 0, gl.M(48.0f));
        l99Var.setClipToPadding(false);
        byte b9 = 11;
        l99Var.i(new dr1(b9));
        l99Var.setOnItemClickListener(new z89(this) { // from class: ufa
            public final /* synthetic */ xga b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // z89
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                xga xgaVar = this.b;
                switch (b10) {
                    case 0:
                        or4 or4Var2 = xgaVar.t2;
                        HashMap hashMap = xgaVar.Q1;
                        ej6 ej6Var = xgaVar.P1;
                        qga qgaVar = xgaVar.F1;
                        vga vgaVar2 = xgaVar.G1;
                        if (vgaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = xgaVar.x2;
                            if (dialog3 != null) {
                                ej6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar.e.f(dialog3.id)) == null) {
                                        qgaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = qgaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    qgaVar.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < xgaVar.K0().getChildCount(); i11++) {
                                    View childAt = xgaVar.K0().getChildAt(i11);
                                    if (childAt instanceof aha) {
                                        aha ahaVar = (aha) childAt;
                                        if (ahaVar.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar.d(null, false, true);
                                            ahaVar.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = vgaVar2.E(i10);
                            if (E != null && (dialog = xgaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ce7.s1(xgaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = xgaVar.x2;
                                ej6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar.e.f(dialog4.id)) == null) {
                                        qgaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = qgaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    qgaVar.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < xgaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = xgaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof aha) {
                                        aha ahaVar2 = (aha) childAt2;
                                        if (ahaVar2.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar2.d(E, B2, true);
                                            ahaVar2.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = xgaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                xgaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            uga ugaVar = xgaVar.H1;
                            xga xgaVar2 = ugaVar.L;
                            int i14 = ugaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ugaVar.d.size();
                                    ArrayList arrayList5 = ugaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((mga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ugaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    xgaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < xgaVar2.z2.size()) {
                                    TLObject tLObject2 = ((cm3) xgaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        l99Var.setVisibility(8);
        this.b.addView(l99Var, que.e(-1, -1, 51));
        yfa yfaVar3 = new yfa(this, context, this.J0, b4);
        this.A1 = yfaVar3;
        yfaVar3.setSelectorDrawableColor(0);
        yfaVar3.setItemSelectorColorProvider(new eu9(b8));
        yfaVar3.setPadding(0, 0, 0, gl.M(48.0f));
        yfaVar3.setClipToPadding(false);
        getContext();
        r65 r65Var2 = new r65(4);
        this.C1 = r65Var2;
        yfaVar3.setLayoutManager(r65Var2);
        this.O2 = new mr0(this, b9);
        r65Var2.O = new zfa(this, b4);
        yfaVar3.setHorizontalScrollBarEnabled(false);
        yfaVar3.setVerticalScrollBarEnabled(false);
        yfaVar3.setOverScrollMode(2);
        yfaVar3.i(new dr1(b));
        this.b.addView(yfaVar3, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        qga qgaVar = new qga(this, context);
        this.F1 = qgaVar;
        yfaVar3.setAdapter(qgaVar);
        nrb.l(yfaVar3, 21, i9, this.J0);
        final byte b10 = 1;
        yfaVar3.setOnItemClickListener(new z89(this) { // from class: ufa
            public final /* synthetic */ xga b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // z89
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                xga xgaVar = this.b;
                switch (b102) {
                    case 0:
                        or4 or4Var2 = xgaVar.t2;
                        HashMap hashMap = xgaVar.Q1;
                        ej6 ej6Var = xgaVar.P1;
                        qga qgaVar2 = xgaVar.F1;
                        vga vgaVar2 = xgaVar.G1;
                        if (vgaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = xgaVar.x2;
                            if (dialog3 != null) {
                                ej6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar2.e.f(dialog3.id)) == null) {
                                        qgaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = qgaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    qgaVar2.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < xgaVar.K0().getChildCount(); i11++) {
                                    View childAt = xgaVar.K0().getChildAt(i11);
                                    if (childAt instanceof aha) {
                                        aha ahaVar = (aha) childAt;
                                        if (ahaVar.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar.d(null, false, true);
                                            ahaVar.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = vgaVar2.E(i10);
                            if (E != null && (dialog = xgaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ce7.s1(xgaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = xgaVar.x2;
                                ej6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar2.e.f(dialog4.id)) == null) {
                                        qgaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = qgaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    qgaVar2.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < xgaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = xgaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof aha) {
                                        aha ahaVar2 = (aha) childAt2;
                                        if (ahaVar2.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar2.d(E, B2, true);
                                            ahaVar2.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = xgaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                xgaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            uga ugaVar = xgaVar.H1;
                            xga xgaVar2 = ugaVar.L;
                            int i14 = ugaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ugaVar.d.size();
                                    ArrayList arrayList5 = ugaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((mga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ugaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    xgaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < xgaVar2.z2.size()) {
                                    TLObject tLObject2 = ((cm3) xgaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        yfaVar3.setOnScrollListener(new aga(this, b4));
        this.X0.b(yfaVar3);
        yfa yfaVar4 = new yfa(this, context, this.J0, b10);
        this.B1 = yfaVar4;
        yfaVar4.setItemSelectorColorProvider(new eu9(b8));
        yfaVar4.setSelectorDrawableColor(0);
        yfaVar4.setPadding(0, 0, 0, gl.M(48.0f));
        yfaVar4.setClipToPadding(false);
        getContext();
        oe4 oe4Var = new oe4(4, 0, yfaVar4);
        this.E1 = oe4Var;
        yfaVar4.setLayoutManager(oe4Var);
        byte b11 = 1;
        oe4Var.O = new zfa(this, b11);
        yfaVar4.setOnItemClickListener(new z89(this) { // from class: ufa
            public final /* synthetic */ xga b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // z89
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                xga xgaVar = this.b;
                switch (b102) {
                    case 0:
                        or4 or4Var2 = xgaVar.t2;
                        HashMap hashMap = xgaVar.Q1;
                        ej6 ej6Var = xgaVar.P1;
                        qga qgaVar2 = xgaVar.F1;
                        vga vgaVar2 = xgaVar.G1;
                        if (vgaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = xgaVar.x2;
                            if (dialog3 != null) {
                                ej6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar2.e.f(dialog3.id)) == null) {
                                        qgaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = qgaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    qgaVar2.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < xgaVar.K0().getChildCount(); i11++) {
                                    View childAt = xgaVar.K0().getChildAt(i11);
                                    if (childAt instanceof aha) {
                                        aha ahaVar = (aha) childAt;
                                        if (ahaVar.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar.d(null, false, true);
                                            ahaVar.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = vgaVar2.E(i10);
                            if (E != null && (dialog = xgaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ce7.s1(xgaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = xgaVar.x2;
                                ej6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                xgaVar.X0(2);
                                if (xgaVar.G2 || xgaVar.H2) {
                                    if (((TLRPC.Dialog) qgaVar2.e.f(dialog4.id)) == null) {
                                        qgaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = qgaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    qgaVar2.f();
                                    xgaVar.v2 = false;
                                    or4Var2.r.setText("");
                                    xgaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < xgaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = xgaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof aha) {
                                        aha ahaVar2 = (aha) childAt2;
                                        if (ahaVar2.getCurrentDialog() == xgaVar.x2.id) {
                                            ahaVar2.d(E, B2, true);
                                            ahaVar2.b(true, true);
                                        }
                                    }
                                }
                                xgaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = xgaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                xgaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            uga ugaVar = xgaVar.H1;
                            xga xgaVar2 = ugaVar.L;
                            int i14 = ugaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ugaVar.d.size();
                                    ArrayList arrayList5 = ugaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((mga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ugaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    xgaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < xgaVar2.z2.size()) {
                                    TLObject tLObject2 = ((cm3) xgaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        yfaVar4.setHasFixedSize(true);
        yfaVar4.setItemAnimator(null);
        yfaVar4.setHorizontalScrollBarEnabled(false);
        yfaVar4.setVerticalScrollBarEnabled(false);
        yfaVar4.setOnScrollListener(new aga(this, b11));
        yfaVar4.i(new dr1((byte) 13));
        yfaVar4.setAdapter(this.H1);
        nrb.l(yfaVar4, 21, i9, this.J0);
        this.s2 = new q89(yfaVar4, true);
        pl4 pl4Var = new pl4(context, this.J0);
        pl4Var.setViewType(12);
        o5b o5bVar = new o5b(context, pl4Var, 1, this.J0);
        this.L1 = o5bVar;
        o5bVar.addView(pl4Var, 0);
        o5bVar.setAnimateLayoutChange(true);
        o5bVar.e(false, false);
        boolean z5 = this.c2;
        fsa fsaVar = o5bVar.d;
        if (z5) {
            nrb.X(fsaVar, pqb.eh, this.J0);
        }
        fsaVar.setText(sc6.M0(2131747890, null));
        yfaVar4.setEmptyView(o5bVar);
        yfaVar4.setHideIfEmpty(false);
        yfaVar4.X1 = true;
        yfaVar4.Y1 = false;
        this.b.addView(o5bVar, que.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(yfaVar4, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        vs8 vs8Var = new vs8((byte) 5, context, this);
        this.s1 = vs8Var;
        this.b.addView(vs8Var, que.e(-1, ep7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M((!this.c2 || this.j2[1] == null) ? 58.0f : 111.0f);
        this.N1[0] = new View(context);
        View view = this.N1[0];
        int i10 = pqb.V5;
        nrb.h(i10, this.J0, view);
        this.N1[0].setAlpha(0.0f);
        this.N1[0].setTag(1);
        this.b.addView(this.N1[0], layoutParams);
        this.b.addView(frameLayout, que.e(-1, (!this.c2 || this.j2[1] == null) ? 58 : ep7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
        layoutParams2.bottomMargin = gl.M(48.0f);
        this.N1[1] = new View(context);
        nrb.h(i10, this.J0, this.N1[1]);
        this.N1[1].setLayoutParams(layoutParams2);
        if (this.i2 || this.j2[0] != null) {
            f = 4.0f;
            if (this.c2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.q1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.t1 = frameLayout3;
                frameLayout2.addView(frameLayout3, que.d(-1, -1.0f, ep7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, que.e(-1, -1, ep7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                g1f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new rfa(this, (byte) 4));
                qoa qoaVar = new qoa(context);
                this.u1 = qoaVar;
                qoaVar.setTextSize(15);
                nrb.W(qoaVar, pqb.Kl, this.J0);
                qoaVar.setEllipsizeByGradient(true);
                W0();
                linearLayout3.addView(qoaVar, que.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                nrb.X(textView, pqb.G6, this.J0);
                textView.setText(sc6.M0(2131751724, null).toUpperCase());
                textView.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                int i11 = pqb.i6;
                hf0 Y = pqb.Y(pqb.v0(i11, this.J0), 4, 4);
                jrb M3 = nrb.M(i11);
                kqb kqbVar2 = this.J0;
                textView.setBackground(Y);
                yfaVar2 = yfaVar4;
                nrb.j(textView, Y, null, M3, kqbVar2);
                linearLayout3.addView(textView, que.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new rfa(this, (byte) 5));
                g1f.a(textView);
                this.b.addView(frameLayout2, que.e(-1, 58, 83));
                ArrayList arrayList2 = this.I1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((y57) this.I1.get(0)).k != null && ((y57) this.I1.get(0)).k.forwards > 0) {
                    final y57 y57Var3 = (y57) this.I1.get(0);
                    if (fd2.N(ce7.s1(this.a).M0(Long.valueOf(-y57.B0(y57Var3.k)))) && !y57.l3(y57Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = ck9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: xfa
                            public final /* synthetic */ xga b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                y57 y57Var4 = y57Var3;
                                xga xgaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = xgaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            xgaVar.dismiss();
                                            eVar.presentFragment(new g87(y57Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = xgaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            xgaVar.dismiss();
                                            eVar2.presentFragment(new g87(y57Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), gl.M(4.0f));
                        hf0 Y2 = pqb.Y(pqb.v0(i11, this.J0), 6, 6);
                        jrb M4 = nrb.M(i11);
                        kqb kqbVar3 = this.J0;
                        linearLayout.setBackground(Y2);
                        nrb.j(linearLayout, Y2, null, M4, kqbVar3);
                        g1f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = pqb.Ml;
                        nrb.s(imageView, i12, this.J0, PorterDuff.Mode.SRC_IN);
                        yfaVar = yfaVar3;
                        linearLayout.addView(imageView, que.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        nrb.X(textView2, i12, this.J0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(sc6.E(y57Var3.k.forwards, ','));
                        linearLayout.addView(textView2, que.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, que.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, que.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                yfaVar = yfaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, que.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                yfaVar = yfaVar3;
                yfaVar2 = yfaVar4;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.q1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.t1 = frameLayout5;
                frameLayout4.addView(frameLayout5, que.d(-1, -1.0f, ep7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = pqb.i6;
                hf0 Y3 = pqb.Y(pqb.v0(i13, this.J0), 20, 20);
                jrb M5 = nrb.M(i13);
                kqb kqbVar4 = this.J0;
                textView3.setBackground(Y3);
                nrb.j(textView3, Y3, null, M5, kqbVar4);
                nrb.X(textView3, this.c2 ? pqb.gh : pqb.n5, this.J0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                textView3.setTypeface(gl.o());
                textView3.setGravity(17);
                if (!this.c2 || this.j2[1] == null) {
                    textView3.setText(sc6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(sc6.M0(2131743031, null).toUpperCase());
                }
                textView3.setOnClickListener(new rfa(this, (byte) 6));
                frameLayout5.addView(textView3, que.e(-1, -1, ep7.D1));
                this.b.addView(frameLayout4, que.e(-1, 58, 87));
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((y57) this.I1.get(0)).k != null && ((y57) this.I1.get(0)).k.forwards > 0) {
                    final y57 y57Var4 = (y57) this.I1.get(0);
                    if (fd2.N(ce7.s1(this.a).M0(Long.valueOf(-y57.B0(y57Var4.k)))) && !y57.l3(y57Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.x1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        hf0 Y4 = pqb.Y(pqb.v0(this.c2 ? pqb.Vg : i13, this.J0), 20, 20);
                        jrb M6 = nrb.M(this.c2 ? pqb.Vg : i13);
                        kqb kqbVar5 = this.J0;
                        linearLayout4.setBackground(Y4);
                        nrb.j(linearLayout4, Y4, null, M6, kqbVar5);
                        frameLayout5.addView(linearLayout4, que.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: xfa
                            public final /* synthetic */ xga b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                y57 y57Var42 = y57Var4;
                                xga xgaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = xgaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            xgaVar.dismiss();
                                            eVar.presentFragment(new g87(y57Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = xgaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            xgaVar.dismiss();
                                            eVar2.presentFragment(new g87(y57Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        nrb.s(imageView2, this.c2 ? pqb.gh : pqb.n5, this.J0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, que.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(y57Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        nrb.X(textView4, this.c2 ? pqb.gh : pqb.n5, this.J0);
                        textView4.setGravity(16);
                        textView4.setTypeface(gl.o());
                        linearLayout4.addView(textView4, que.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.N1[1].setAlpha(0.0f);
            yfaVar = yfaVar3;
            yfaVar2 = yfaVar4;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.v1 = frameLayout6;
        this.b.addView(frameLayout6, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.t1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w1 = frameLayout7;
        this.b.addView(frameLayout7, que.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bga bgaVar = new bga(this, context, (byte) 0);
        this.m1 = bgaVar;
        bgaVar.setWillNotDraw(false);
        bgaVar.setAlpha(0.0f);
        bgaVar.setVisibility(4);
        this.b.addView(bgaVar, que.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        bgaVar.setOnTouchListener(new e02((byte) 24));
        ex0 ex0Var = this.c;
        boolean z6 = gl.B(pqb.v0(pqb.h5, this.J0)) > 0.721f;
        this.S2 = z6;
        gl.k3(ex0Var, z6);
        cga cgaVar = new cga(this, context, jgaVar, this.J0);
        this.n1 = cgaVar;
        cgaVar.K = true;
        if (this.c2) {
            hu3 editText = cgaVar.getEditText();
            int i14 = pqb.eh;
            editText.setTextColor(pqb.v0(i14, this.J0));
            cgaVar.getEditText().setCursorColor(pqb.v0(i14, this.J0));
        }
        cgaVar.setHint(sc6.M0(2131745182, null));
        cgaVar.s();
        cgaVar.setPadding(0, 0, gl.M(84.0f), 0);
        bgaVar.addView(cgaVar, que.e(-1, -2, 51));
        bgaVar.setClipChildren(false);
        bgaVar.setClipToPadding(false);
        cgaVar.setClipChildren(false);
        cgaVar.getEditText().addTextChangedListener(new dga(this, (byte) 0));
        bga bgaVar2 = new bga(this, context, (byte) 1);
        this.p1 = bgaVar2;
        bgaVar2.setFocusable(true);
        bgaVar2.setFocusableInTouchMode(true);
        bgaVar2.setVisibility(4);
        bgaVar2.setScaleX(0.2f);
        bgaVar2.setScaleY(0.2f);
        bgaVar2.setAlpha(0.0f);
        this.b.addView(bgaVar2, que.e(ep7.u1, 50, 85));
        mi3 mi3Var = new mi3(this, context, this.J0);
        this.o1 = mi3Var;
        int M7 = gl.M(52.0f);
        int M8 = gl.M(38.0f);
        mi3Var.L = M7;
        mi3Var.M = M8;
        float M9 = gl.M(1.0f);
        float M10 = gl.M(6.0f);
        mi3Var.P = M9;
        mi3Var.Q = M10;
        mi3Var.t0 = true;
        bgaVar2.addView(mi3Var, que.g());
        mi3Var.setOnClickListener(new rfa(this, (byte) 0));
        mi3Var.setOnLongClickListener(new ys(this, (byte) 16));
        this.e2.setTextSize(gl.M(12.0f));
        this.e2.setTypeface(gl.o());
        if (num != null) {
            this.W1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.X1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.Y1 = linearLayout5;
            linearLayout5.setPadding(gl.M(12.0f), gl.M(f), gl.M(12.0f), gl.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = pqb.i6;
            nrb.R(linearLayout5, pqb.Y(T(i15), 6, 6), null, nrb.M(i15), this.J0);
            xg2 xg2Var = new xg2(24, this.J0, context);
            this.Z1 = xg2Var;
            xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(false, false);
            xg2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            nrb.X(textView5, i8, this.J0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(sc6.Z(2131743225, gl.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, que.t(-2, -2, 16, 9, 0, 0, 0));
            g1f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new rfa(this, (byte) 1));
            frameLayout8.addView(linearLayout5, que.e(-2, -2, 17));
            if (this.q1 == null) {
                View view2 = new View(context);
                nrb.h(pqb.d7, this.J0, view2);
                frameLayout8.addView(view2, que.a(-1.0f, this.c2 ? 0.66f : 1.0f / gl.p, 55));
            }
            this.b.addView(frameLayout8, que.e(-1, 58, 83));
            if (this.q1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rl0 rl0Var = new rl0(this.N2.b(vs8Var, null));
        this.Q2 = rl0Var;
        if (kha.f()) {
            l96.e(262144);
        }
        rl0Var.b(gl.M(72.0f), true);
        jl0 b14 = this.M2.b(this.y2, awd.f(this.J0));
        this.P2 = b14;
        b14.U = true;
        b14.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        b14.v(gl.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        jl0 b15 = this.L2.b(bgaVar, awd.f(this.J0));
        this.R2 = b15;
        b15.s(gl.M(22.0f));
        b15.r(gl.M(f2));
        bgaVar.setPadding(gl.M(f2), gl.M(7.0f), gl.M(f2), gl.M(7.0f));
        FrameLayout frameLayout9 = this.t1;
        if (frameLayout9 != null) {
            jl0 b16 = this.L2.b(frameLayout9, awd.f(this.J0));
            b16.r(gl.M(f2));
            b16.s(gl.M(22.0f));
            this.t1.setBackground(b16);
            this.t1.setPadding(gl.M(f2), gl.M(f2), gl.M(f2), gl.M(f2));
        }
        FrameLayout frameLayout10 = this.X1;
        if (frameLayout10 != null) {
            jl0 b17 = this.L2.b(frameLayout10, awd.f(this.J0));
            b17.r(gl.M(f2));
            b17.s(gl.M(22.0f));
            this.X1.setBackground(b17);
            this.X1.setPadding(gl.M(f2), gl.M(f2), gl.M(f2), gl.M(f2));
        }
        X0(0);
        dk3.w4(k5.a(this.a));
        if (qgaVar.d.isEmpty()) {
            ep7.f(this.a).b(this, ep7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        rg7.a0(i16).a.c(new at(i16, (int) b18, (Object) new ega(this), (byte) 6));
        ot6.d0(this.a).P0(true);
        this.X0.i(this.b);
        sz4 sz4Var2 = this.X0;
        sz4Var2.a = new sfa(this, b18);
        sz4Var2.d = new d05(gl.M(48.0f));
        gl.R3(1.0f, yfaVar, true, false);
        gl.R3(1.0f, yfaVar2, false, false);
        ex0 ex0Var2 = this.c;
        sfa sfaVar = new sfa(this, (byte) 1);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(ex0Var2, sfaVar);
    }

    public static xga H0(Context context, y57 y57Var, String str, boolean z, String str2) {
        return new xga(context, y57Var != null ? me4.t(y57Var) : null, str, null, z, str2, null, false);
    }

    public static void R0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, kqb kqbVar) {
        int v0 = pqb.v0(i, kqbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            nrb.R(childAt, pqb.Y(v0, i4, i3), null, nrb.M(i), kqbVar);
            i2++;
        }
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        or4 or4Var = this.t2;
        l7 l7Var = or4Var.r;
        l7 l7Var2 = or4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        yfa yfaVar = this.A1;
        yfa yfaVar2 = this.B1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.H2)) {
            this.v2 = true;
            if (this.x2 == null) {
                gl.U3(yfaVar, false, 0.98f, true, true);
                gl.S3(yfaVar2, true);
            }
        } else {
            if (this.x2 == null) {
                gl.U3(yfaVar, true, 0.98f, true, true);
                gl.S3(yfaVar2, false);
            }
            z2 = false;
        }
        if (this.G2 != z2 || z) {
            this.G2 = z2;
            uga ugaVar = this.H1;
            ugaVar.f();
            this.F1.f();
            boolean z3 = this.G2;
            int i = this.F2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((a66) yfaVar2.getLayoutManager()).g1(0, -yfaVar2.getPaddingTop());
                } else {
                    ((a66) yfaVar2.getLayoutManager()).g1(0, this.F2 - yfaVar2.getPaddingTop());
                }
                ugaVar.E(l7Var2.getText().toString());
                return;
            }
            r65 r65Var = this.C1;
            if (i == Integer.MAX_VALUE) {
                r65Var.g1(0, 0);
            } else {
                r65Var.g1(0, 0);
            }
        }
    }

    public final void F0() {
        TLRPC.Dialog dialog = this.x2;
        if (dialog != null) {
            View view = null;
            this.x2 = null;
            byte b = 0;
            for (int i = 0; i < K0().getChildCount(); i++) {
                View childAt = K0().getChildAt(i);
                if ((childAt instanceof aha) && ((aha) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            hsa hsaVar = this.w2;
            if (hsaVar != null) {
                hsaVar.d();
            }
            K0().setVisibility(0);
            or4 or4Var = this.t2;
            or4Var.setVisibility(0);
            l7 l7Var = or4Var.r;
            if (this.G2 || this.H2) {
                this.y2.I.v = true;
                l7Var.requestFocus();
                gl.F3(l7Var);
            }
            int[] iArr = new int[2];
            hsa hsaVar2 = new hsa(new tl4(1000.0f));
            isa isaVar = new isa(0.0f);
            cv1 cv1Var = this.a2;
            isaVar.b((cv1Var == null || !cv1Var.b) ? 800.0f : 10.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            this.w2 = hsaVar2;
            hsaVar2.b(new qfa(this, (aha) view, iArr, b));
            this.w2.a(new iw0(this, (byte) 10));
            this.w2.h();
        }
    }

    public final void G0() {
        boolean z = false;
        if (this.f2 == null && this.j2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", J0()));
            nga ngaVar = this.n2;
            if ((ngaVar == null || !ngaVar.E()) && (this.b2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.b2).H0(new t64((byte) 7, z));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nx0
    public void H() {
        super.H();
        cga cgaVar = this.n1;
        if (cgaVar != null) {
            cgaVar.o();
        }
    }

    public final int I0() {
        yfa yfaVar = this.A1;
        if (yfaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = yfaVar.getChildAt(0);
        v89 v89Var = (v89) yfaVar.H(childAt);
        if (v89Var == null) {
            return -1000;
        }
        int paddingTop = yfaVar.getPaddingTop();
        if (v89Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String J0() {
        String str;
        String[] strArr = this.j2;
        lga lgaVar = this.R1;
        if (lgaVar != null) {
            str = strArr[lgaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        xg2 xg2Var = this.Z1;
        if (xg2Var != null && xg2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", gl.o0(this.W1)).build().toString();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final l99 K0() {
        return (this.G2 || this.H2) ? this.B1 : this.A1;
    }

    public final void L0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        l99 l99Var = this.z1;
        l99Var.setPivotX(width);
        l99Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        l99Var.setScaleX(f3);
        l99Var.setScaleY(f3);
        l99Var.setAlpha(f);
        l99 K0 = K0();
        K0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        K0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        K0.setScaleX(f4);
        K0.setScaleY(f4);
        float f5 = 1.0f - f;
        K0.setAlpha(f5);
        or4 or4Var = this.t2;
        or4Var.setPivotX(or4Var.getWidth() / 2.0f);
        or4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        or4Var.setScaleX(f6);
        or4Var.setScaleY(f6);
        or4Var.setAlpha(f5);
        a aVar = this.u2;
        aVar.getBackButton().setTranslationX((-gl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.setAlpha(f);
        l99Var.getLocationInWindow(iArr);
        float interpolation = t43.g.getInterpolation(f);
        for (int i = 0; i < K0.getChildCount(); i++) {
            View childAt = K0.getChildAt(i);
            if (childAt instanceof aha) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < l99Var.getChildCount(); i2++) {
            View childAt2 = l99Var.getChildAt(i2);
            if (childAt2 instanceof gha) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((l99Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        K0.invalidate();
    }

    public final void O0(boolean z) {
        byte b = 0;
        View[] viewArr = this.N1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        viewArr[0].setTag(z ? null : 1);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.O1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new hga(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // nx0
    public final int P() {
        return this.b.getMeasuredHeight() - this.S1;
    }

    public final void P0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        tga tgaVar;
        if (dialog instanceof pga) {
            N0(view);
            return;
        }
        if (((view instanceof aha) && ((aha) view).G) || ((view instanceof hx8) && ((hx8) view).p0)) {
            T0(dialog.id, view);
            return;
        }
        l99 l99Var = this.z1;
        if (l99Var.getVisibility() != 8 || (activity = this.b2) == null) {
            return;
        }
        boolean y = fg3.y(dialog.id);
        byte b = this.K1;
        if (y) {
            TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (fd2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = ce7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!fd2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = sc6.M0(2131745316, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M03;
                    if (b == 3) {
                        if (fd2.P(10, M0)) {
                            hdVar.U = sc6.M0(2131751041, null);
                        } else {
                            hdVar.U = sc6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        hdVar.U = sc6.M0(2131752406, null);
                    } else if (this.i2) {
                        hdVar.U = sc6.M0(2131746306, null);
                    } else if (fd2.P(10, M0)) {
                        hdVar.U = sc6.M0(2131751049, null);
                    } else {
                        hdVar.U = sc6.M0(2131751050, null);
                    }
                    km8.y(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (fg3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = sc6.M0(2131745316, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M04;
            if (b == 3) {
                hdVar2.U = sc6.M0(2131743735, null);
            } else if (b != 0) {
                hdVar2.U = sc6.M0(2131746895, null);
            } else {
                hdVar2.U = sc6.M0(2131748850, null);
            }
            km8.y(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        ej6 ej6Var = this.P1;
        if (ej6Var.h(j) >= 0) {
            ej6Var.l(dialog.id);
            this.Q1.remove(dialog);
            if (view instanceof hx8) {
                ((hx8) view).A(false, true);
            } else if (view instanceof aha) {
                ((aha) view).b(false, true);
            }
            X0(1);
        } else {
            TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = ce7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((cec.w(X1) && (((l = ce7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !ce7.s1(this.a).h4.e(-X1.id))) || (fg3.y(dialog.id) && (fd2.c0(M05) || (fd2.p0(M05) && fd2.A(this.a, M05, 24))))) {
                this.x2 = dialog;
                this.D1.g1(0, this.k2 - l99Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                fga fgaVar = new fga(this, dialog, atomicReference, view);
                atomicReference.set(new rr8((Object) this, (Object) atomicReference, (Object) fgaVar, (Object) dialog, (byte) 25));
                ep7 f = ep7.f(this.a);
                int i = ep7.t5;
                f.a(fgaVar, i);
                ArrayList l2 = ce7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    fgaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    ce7.s1(i2).h4.o(-dialog.id);
                    gl.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            ej6Var.k(dialog.id, dialog);
            if (view instanceof hx8) {
                ((hx8) view).A(true, true);
            } else if (view instanceof aha) {
                ((aha) view).b(true, true);
            }
            X0(2);
            long j2 = pdc.h(this.a).n;
            if (this.G2) {
                qga qgaVar = this.F1;
                ej6 ej6Var2 = qgaVar.e;
                ArrayList arrayList = qgaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) ej6Var2.f(dialog.id);
                if (dialog2 == null) {
                    qgaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                qgaVar.f();
                this.v2 = false;
                or4 or4Var = this.t2;
                or4Var.r.setText("");
                E0(false);
                gl.u1(or4Var.r);
            }
        }
        uga ugaVar = this.H1;
        if (ugaVar == null || (tgaVar = ugaVar.I) == null) {
            return;
        }
        tgaVar.l(0, tgaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void Q0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ej6 ej6Var = this.P1;
            int m = ej6Var.m();
            bga bgaVar = this.m1;
            cga cgaVar = this.n1;
            if (i3 >= m) {
                Editable text = cgaVar.getText();
                mu3 mu3Var = cgaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = ot6.d0(this.a).Y(charSequenceArr, true, true);
                xg2 xg2Var = this.Z1;
                int i4 = (xg2Var == null || !xg2Var.a.q) ? -1 : this.W1;
                ArrayList arrayList = new ArrayList();
                if (this.I1 != null) {
                    i = 0;
                    while (i2 < ej6Var.m()) {
                        long j = ej6Var.j(i2);
                        long M1 = ce7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = fg3.j(ce7.s1(this.a).P2(j));
                        }
                        if (bgaVar.getTag() != null && mu3Var.length() > 0 && M1 > 0) {
                            i++;
                        }
                        if (M1 > 0) {
                            i++;
                        }
                        if (M1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    lga lgaVar = this.R1;
                    ?? r9 = lgaVar != null ? lgaVar.e : 0;
                    if (this.A2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < ej6Var.m()) {
                            long j2 = ej6Var.j(i5);
                            long M12 = ce7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = fg3.j(ce7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.A2 != null && bgaVar.getTag() != null && mu3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.J1[r9] != null) {
                            for (int i9 = 0; i9 < ej6Var.m(); i9++) {
                                long j3 = ej6Var.j(i9);
                                long M13 = ce7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = fg3.j(ce7.s1(this.a).P2(j3));
                                }
                                if (bgaVar.getTag() != null && mu3Var.length() > 0 && M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                ij.Z(this.a, arrayList, i, new gfc() { // from class: wfa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [kqb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // gfc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        y57 y57Var;
                        cga cgaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        y57 y57Var2;
                        caa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        y57 y57Var3;
                        y57 y57Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        xga xgaVar = xga.this;
                        String[] strArr2 = xgaVar.J1;
                        bga bgaVar2 = xgaVar.m1;
                        cga cgaVar3 = xgaVar.n1;
                        HashMap hashMap3 = xgaVar.Q1;
                        Long l3 = 0L;
                        ej6 ej6Var2 = xgaVar.P1;
                        ArrayList arrayList4 = xgaVar.I1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= ej6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = ej6Var2.j(i15);
                                boolean B2 = ce7.s1(xgaVar.a).B2(j7);
                                bga bgaVar3 = bgaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = fg3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    y57Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    y57Var3 = new y57(xgaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (y57Var3 != null) {
                                    y57Var3.p = true;
                                }
                                if (bgaVar3.getTag() == null || cgaVar3.a.length() <= 0) {
                                    y57Var4 = y57Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    y57Var4 = y57Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    caa b2 = caa.b(charSequence == null ? null : charSequence.toString(), j7, y57Var4, y57Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    eaa.B(xgaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = eaa.B(xgaVar.a).p0(xgaVar.I1, j7, !xgaVar.D2, false, z10, 0, 0, y57Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (ej6Var2.m() == 1) {
                                    ij.q0(p0, r11, xgaVar.a2);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                bgaVar2 = bgaVar3;
                                z7 = z9;
                                l3 = l2;
                                arrayList4 = arrayList2;
                                charSequenceArr3 = charSequenceArr2;
                            }
                            int size = arrayList6.size();
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj2 = arrayList6.get(i16);
                                i16++;
                                long longValue2 = ((Long) obj2).longValue();
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ej6Var2.f(longValue2);
                                ej6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!ej6Var2.i()) {
                                xgaVar.M0(ej6Var2, arrayList2.size(), ej6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            lga lgaVar2 = xgaVar.R1;
                            ?? r12 = lgaVar2 != null ? lgaVar2.e : 0;
                            if (xgaVar.A2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < ej6Var2.m()) {
                                    long j8 = ej6Var2.j(i17);
                                    boolean B22 = ce7.s1(xgaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = fg3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        y57Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        y57Var2 = new y57(xgaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (xgaVar.A2 != null) {
                                        if (bgaVar2.getTag() != null && cgaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            y57 y57Var5 = y57Var2;
                                            y57Var2 = y57Var5;
                                            eaa.B(xgaVar.a).q0(caa.b(charSequenceArr3[0].toString(), j8, null, y57Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = caa.b(null, j8, y57Var2, y57Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = xgaVar.A2;
                                    } else if (bgaVar2.getTag() == null || cgaVar3.a.length() <= 0) {
                                        b = caa.b(strArr[r12], j8, y57Var2, y57Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = caa.b(charSequence2 == null ? null : charSequence2.toString(), j8, y57Var2, y57Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    eaa.B(xgaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < ej6Var2.m()) {
                                    long j9 = ej6Var2.j(i18);
                                    boolean B23 = ce7.s1(xgaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = fg3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        y57Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        y57Var = new y57(xgaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (bgaVar2.getTag() == null || cgaVar3.a.length() <= 0) {
                                        cgaVar2 = cgaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        caa b3 = caa.b(charSequence3 == null ? null : charSequence3.toString(), j9, y57Var, y57Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            cgaVar2 = cgaVar3;
                                            longValue = 0;
                                        } else {
                                            cgaVar2 = cgaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        eaa.B(xgaVar.a).q0(b3);
                                    }
                                    y57 y57Var6 = y57Var;
                                    caa b4 = caa.b(strArr2[r12], j9, y57Var6, y57Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    eaa.B(xgaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    cgaVar3 = cgaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                xgaVar.M0(ej6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            xgaVar.M0(ej6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ej6Var2.n(i11)), !z2);
                        }
                        nga ngaVar = xgaVar.n2;
                        if (ngaVar != null) {
                            ngaVar.u();
                        }
                        xgaVar.dismiss();
                    }
                });
                return;
            }
            if (ij.h(getContext(), this.a, ej6Var.j(i3), bgaVar.getTag() != null && cgaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void S0(boolean z) {
        bga bgaVar = this.m1;
        byte b = 1;
        if (z == (bgaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        bgaVar.setTag(z ? 1 : null);
        cga cgaVar = this.n1;
        if (cgaVar.getEditText().isFocused()) {
            gl.u1(cgaVar.getEditText());
        }
        cgaVar.k(true);
        FrameLayout frameLayout = this.X1;
        bga bgaVar2 = this.p1;
        FrameLayout frameLayout2 = this.q1;
        if (z) {
            bgaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            bgaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = zjc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = zjc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.y1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bgaVar, (Property<bga, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(bgaVar2, (Property<bga, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(bgaVar2, (Property<bga, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(bgaVar2, (Property<bga, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.N1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.t1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.c2 && z) {
                f = gl.M(this.Y1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.y1.playTogether(arrayList);
        this.y1.setInterpolator(new DecelerateInterpolator());
        this.y1.setDuration(180L);
        this.y1.addListener(new hga(this, z, b));
        this.y1.start();
    }

    public final void T0(long j, View view) {
        int i = -this.C2;
        this.C2 = i;
        gl.B3(i, view, null);
        yw0.E.a();
        String r = j >= 0 ? cec.r(ce7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean M3 = ce7.s1(this.a).M3();
        kqb kqbVar = this.J0;
        byte b = 1;
        FrameLayout frameLayout = this.v1;
        (M3 ? new e31(frameLayout, kqbVar).Q(R.raw.star_premium_2, 36, gl.T2(sc6.a0(null, null, 2131743407, r))) : new e31(frameLayout, kqbVar).K(R.raw.star_premium_2, gl.T2(sc6.a0(null, null, 2131743407, r)), sc6.M0(2131743406, null), new tfa(this, b))).j();
    }

    public final void U0() {
        gb gbVar;
        bga bgaVar = this.m1;
        if (bgaVar == null) {
            return;
        }
        cga cgaVar = this.n1;
        if (cgaVar == null || !cgaVar.m()) {
            jga jgaVar = this.y2;
            if (jgaVar != null && (gbVar = jgaVar.I) != null && !gbVar.f) {
                Typeface typeface = gl.a;
            }
        } else {
            cgaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.X1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + gl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.q1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        bgaVar.setTranslationY(f2);
        this.p1.setTranslationY(f2);
    }

    public final void V0() {
        if (this.m2) {
            return;
        }
        boolean z = this.G2;
        yfa yfaVar = this.A1;
        yfa yfaVar2 = this.B1;
        yfa yfaVar3 = z ? yfaVar2 : yfaVar;
        if (yfaVar3.getChildCount() > 0) {
            View childAt = yfaVar3.getChildAt(0);
            for (int i = 0; i < yfaVar3.getChildCount(); i++) {
                if (yfaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = yfaVar3.getChildAt(i);
                }
            }
            v89 v89Var = (v89) yfaVar3.H(childAt);
            int top = childAt.getTop() - gl.M(8.0f);
            int i2 = (top <= 0 || v89Var == null || v89Var.b() != 0) ? 0 : top;
            if (top < 0 || v89Var == null || v89Var.b() != 0) {
                this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                O0(true);
                top = i2;
            } else {
                this.F2 = childAt.getTop();
                O0(false);
            }
            l99 l99Var = this.z1;
            if (l99Var.getVisibility() == 0) {
                if (l99Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = l99Var.getChildAt(0);
                for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
                    if (l99Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = l99Var.getChildAt(i3);
                    }
                }
                v89 v89Var2 = (v89) l99Var.H(childAt2);
                int top2 = childAt2.getTop() - gl.M(8.0f);
                int i4 = (top2 <= 0 || v89Var2 == null || v89Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || v89Var2 == null || v89Var2.b() != 0) {
                    this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    O0(true);
                    top2 = i4;
                } else {
                    this.F2 = childAt2.getTop();
                    O0(false);
                }
                top = gl.V1(l99Var.getAlpha(), top, top2);
            }
            int i5 = this.k2;
            if (i5 != top) {
                this.l2 = i5;
                float f = top;
                int i6 = (int) (this.o2 + f);
                this.k2 = i6;
                yfaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.o2 + f);
                this.k2 = i7;
                yfaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.o2);
                this.k2 = i8;
                l99Var.setTopGlowOffset(i8);
                this.l1.setTranslationY(this.k2 + this.o2);
                this.L1.setTranslationY(this.k2 + this.o2);
                this.b.invalidate();
            }
        }
    }

    public final void W0() {
        qoa qoaVar = this.u1;
        if (qoaVar != null) {
            String J0 = J0();
            if (J0.startsWith("https://")) {
                J0 = J0.substring(8);
            } else if (J0.startsWith("http://")) {
                J0 = J0.substring(7);
            }
            qoaVar.l(J0, false);
        }
    }

    public final void X0(int i) {
        ej6 ej6Var = this.P1;
        if (ej6Var.m() == 0) {
            S0(false);
            return;
        }
        ArrayList arrayList = this.I1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.m1.getTag();
        cga cgaVar = this.n1;
        if (tag != null && cgaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < ej6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) ej6Var.n(i2)).id;
            long M1 = ce7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = fg3.j(ce7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, ej6Var.m());
        boolean z = i != 0;
        mi3 mi3Var = this.o1;
        mi3Var.g(max, z);
        mi3Var.i(size, j, i != 0);
        S0(true);
        cgaVar.setPadding(0, 0, Math.max(gl.M(84.0f), mi3Var.l()), 0);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.r;
        if (i == i3) {
            qga qgaVar = this.F1;
            if (qgaVar != null) {
                qgaVar.E();
            }
            ep7.f(this.a).n(this, i3);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        cga cgaVar = this.n1;
        if (cgaVar != null) {
            gl.u1(cgaVar.getEditText());
        }
        this.T1 = false;
        super.dismiss();
        ep7.f(this.a).n(this, ep7.r);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        if (this.x2 != null) {
            F0();
            return;
        }
        cga cgaVar = this.n1;
        if (cgaVar == null || !cgaVar.e) {
            super.onBackPressed();
        } else {
            cgaVar.k(true);
        }
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            l05 l05Var = this.K2;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.d6, this.J0));
            }
            ex0 ex0Var = this.c;
            if (ex0Var != null) {
                boolean z = gl.B(pqb.v0(pqb.h5, this.J0)) > 0.721f;
                if (z != this.S2) {
                    this.S2 = z;
                    gl.k3(ex0Var, z);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void N0(View view) {
    }

    public void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public xga(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public xga(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, kqb kqbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, kqbVar);
    }
}
