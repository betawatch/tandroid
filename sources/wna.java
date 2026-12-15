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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class wna extends vy0 implements qv7 {
    public static final /* synthetic */ int P2 = 0;
    public final sh4 A1;
    public o8 A2;
    public final ona B1;
    public int B2;
    public final una C1;
    public boolean C2;
    public final tna D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final tt3 F2;
    public final byte G1;
    public final l55 G2;
    public final zcb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final wo6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final jna N1;
    public final rm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final yi2 V1;
    public final gw1 W1;
    public final Activity X1;
    public final boolean Y1;
    public boolean Z1;
    public final TextPaint a2;
    public TLRPC.TL_exportedMessageLink b2;
    public boolean c2;
    public boolean d2;
    public final boolean e2;
    public final String[] f2;
    public int g2;
    public final FrameLayout h1;
    public int h2;
    public final zma i1;
    public boolean i2;
    public final ana j1;
    public lna j2;
    public final yk3 k1;
    public float k2;
    public final zma l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final sz8 o1;
    public final kf9 o2;
    public final FrameLayout p1;
    public final pu4 p2;
    public final yva q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public pza s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final hna u2;
    public final gg9 v1;
    public ArrayList v2;
    public final wma w1;
    public TL_stories.StoryItem w2;
    public final wma x1;
    public xw5 x2;
    public final dc5 y1;
    public int y2;
    public final dc5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wna(Context context, gw1 gw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, cyb cybVar) {
        super(1, cybVar, context, true);
        byte b;
        int i;
        float f;
        wma wmaVar;
        wma wmaVar2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new wo6();
        this.M1 = new HashMap();
        this.O1 = -1;
        final byte b4 = 0;
        this.P1 = false;
        new Paint(1);
        this.a2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.f2 = strArr2;
        this.v2 = new ArrayList();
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
        this.x2 = xw5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        l55 d = this.V0.d(new qma(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !joa.f()) {
            this.F2 = null;
            tm0 tm0Var = new tm0(d, d, d);
            tm0Var.j = this.V0;
            this.I2 = tm0Var;
            this.H2 = tm0Var;
            this.J2 = tm0Var;
        } else {
            tt3 tt3Var = new tt3(false);
            this.F2 = tt3Var;
            this.V0.a(tt3Var);
            p55 p55Var = new p55(d);
            p55Var.f = d;
            p55Var.d = tt3Var;
            p55Var.e = -2;
            p55 p55Var2 = new p55(d);
            p55Var2.f = d;
            p55Var2.d = tt3Var;
            p55Var2.e = -3;
            tm0 tm0Var2 = new tm0(p55Var, p55Var, p55Var);
            this.H2 = tm0Var2;
            tm0Var2.k = true;
            int M = bf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var2.j = this.V0;
            tm0 tm0Var3 = new tm0(p55Var2, p55Var2, p55Var2);
            this.I2 = tm0Var3;
            tm0Var3.k = true;
            int M2 = bm.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            o45 o45Var = this.V0;
            tm0Var3.j = o45Var;
            tm0 tm0Var4 = new tm0(d, d, d);
            this.J2 = tm0Var4;
            tm0Var4.j = o45Var;
        }
        this.H0 = cybVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new r83(b6);
        }
        d.a(gyb.u0(gyb.X5, this.H0));
        this.W1 = gw1Var;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = gyb.b5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(gyb.u0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            db7 db7Var = (db7) arrayList.get(0);
            String q = si3.q(oj7.s1(this.a).b2(db7.B0(db7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                g37.u(sb, oj7.s1(this.a).P2, "/", q, "/");
                sb.append(db7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && db7Var.B2()) {
                    strArr2[0] = o40.l(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new tna(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                db7 db7Var2 = (db7) this.E1.get(i6);
                if (db7Var2.E4()) {
                    this.G1 = (byte) 3;
                } else if (db7Var2.U3()) {
                    byte b7 = db7Var2.a4() ? (byte) 2 : (byte) 1;
                    this.G1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.c2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((db7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = oj7.s1(this.a).h1(((db7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new fs7(this, context, (byte) 26));
        }
        hna hnaVar = new hna(this, context);
        this.u2 = hnaVar;
        this.b = hnaVar;
        hnaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new ina(this));
        if (this.Y1 && this.f2[1] != null) {
            jna jnaVar = new jna(this, context);
            this.N1 = jnaVar;
            frameLayout.addView(jnaVar, l3f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        pu4 pu4Var = new pu4(context, this.H0);
        this.p2 = pu4Var;
        bna bnaVar = new bna(this, b2);
        n7 n7Var = pu4Var.r;
        n7Var.addTextChangedListener(bnaVar);
        n7Var.setHint(ki6.M0(2131745074, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        pu4Var.setCloseButtonOnClickListener(new rma(this, b4));
        frameLayout.addView(pu4Var, l3f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = gyb.d5;
        izb.l(aVar, 5, i8, this.H0);
        izb.l(aVar, 6, gyb.k5, this.H0);
        izb.l(aVar, 1, gyb.t6, null);
        izb.l(aVar, 3, gyb.o8, null);
        aVar.setActionBarMenuOnItemClick(new rw8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, l3f.e(-1, 58, 83));
        gg9 gg9Var = new gg9(context, this.H0);
        this.v1 = gg9Var;
        dc5 dc5Var = new dc5(4);
        this.z1 = dc5Var;
        gg9Var.setLayoutManager(dc5Var);
        dc5Var.O = new xma(this, b3);
        gg9Var.setOnScrollListener(new yma(this, b3));
        una unaVar = new una(this, context);
        this.C1 = unaVar;
        gg9Var.setAdapter(unaVar);
        int i9 = gyb.u5;
        izb.l(gg9Var, 21, i9, this.H0);
        gg9Var.setVerticalScrollBarEnabled(false);
        gg9Var.setHorizontalScrollBarEnabled(false);
        gg9Var.setOverScrollMode(2);
        gg9Var.setSelectorDrawableColor(0);
        gg9Var.setItemSelectorColorProvider(new mja(b2));
        gg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        gg9Var.setClipToPadding(false);
        gg9Var.i(new js1(b));
        gg9Var.setOnItemClickListener(new uf9(this) { // from class: sma
            public final /* synthetic */ wna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // uf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b4;
                TLRPC.Dialog dialog2 = null;
                wna wnaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = wnaVar.p2;
                        HashMap hashMap = wnaVar.M1;
                        wo6 wo6Var = wnaVar.L1;
                        ona onaVar = wnaVar.B1;
                        una unaVar2 = wnaVar.C1;
                        if (unaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = wnaVar.t2;
                            if (dialog3 != null) {
                                wo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar.e.f(dialog3.id)) == null) {
                                        onaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = onaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    onaVar.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < wnaVar.E0().getChildCount(); i11++) {
                                    View childAt = wnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof zna) {
                                        zna znaVar = (zna) childAt;
                                        if (znaVar.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar.d(null, false, true);
                                            znaVar.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = unaVar2.E(i10);
                            if (E != null && (dialog = wnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = oj7.s1(wnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = wnaVar.t2;
                                wo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar.e.f(dialog4.id)) == null) {
                                        onaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = onaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    onaVar.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < wnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = wnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof zna) {
                                        zna znaVar2 = (zna) childAt2;
                                        if (znaVar2.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar2.d(E, B2, true);
                                            znaVar2.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = wnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                wnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            tna tnaVar = wnaVar.D1;
                            wna wnaVar2 = tnaVar.L;
                            int i14 = tnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = tnaVar.d.size();
                                    ArrayList arrayList5 = tnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((kna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = tnaVar.e.d;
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
                                    wnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < wnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) wnaVar2.v2.get(i16)).a;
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
        gg9Var.setVisibility(8);
        this.b.addView(gg9Var, l3f.e(-1, -1, 51));
        wma wmaVar3 = new wma(this, context, this.H0, b4);
        this.w1 = wmaVar3;
        wmaVar3.setSelectorDrawableColor(0);
        wmaVar3.setItemSelectorColorProvider(new mja(b2));
        wmaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        wmaVar3.setClipToPadding(false);
        getContext();
        dc5 dc5Var2 = new dc5(4);
        this.y1 = dc5Var2;
        wmaVar3.setLayoutManager(dc5Var2);
        this.K2 = new jc0(this, (byte) 12);
        dc5Var2.O = new xma(this, b4);
        wmaVar3.setHorizontalScrollBarEnabled(false);
        wmaVar3.setVerticalScrollBarEnabled(false);
        wmaVar3.setOverScrollMode(2);
        wmaVar3.i(new js1((byte) 13));
        this.b.addView(wmaVar3, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ona onaVar = new ona(this, context);
        this.B1 = onaVar;
        wmaVar3.setAdapter(onaVar);
        izb.l(wmaVar3, 21, i9, this.H0);
        wmaVar3.setOnItemClickListener(new uf9(this) { // from class: sma
            public final /* synthetic */ wna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // uf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b2;
                TLRPC.Dialog dialog2 = null;
                wna wnaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = wnaVar.p2;
                        HashMap hashMap = wnaVar.M1;
                        wo6 wo6Var = wnaVar.L1;
                        ona onaVar2 = wnaVar.B1;
                        una unaVar2 = wnaVar.C1;
                        if (unaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = wnaVar.t2;
                            if (dialog3 != null) {
                                wo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar2.e.f(dialog3.id)) == null) {
                                        onaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = onaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    onaVar2.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < wnaVar.E0().getChildCount(); i11++) {
                                    View childAt = wnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof zna) {
                                        zna znaVar = (zna) childAt;
                                        if (znaVar.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar.d(null, false, true);
                                            znaVar.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = unaVar2.E(i10);
                            if (E != null && (dialog = wnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = oj7.s1(wnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = wnaVar.t2;
                                wo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar2.e.f(dialog4.id)) == null) {
                                        onaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = onaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    onaVar2.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < wnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = wnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof zna) {
                                        zna znaVar2 = (zna) childAt2;
                                        if (znaVar2.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar2.d(E, B2, true);
                                            znaVar2.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = wnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                wnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            tna tnaVar = wnaVar.D1;
                            wna wnaVar2 = tnaVar.L;
                            int i14 = tnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = tnaVar.d.size();
                                    ArrayList arrayList5 = tnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((kna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = tnaVar.e.d;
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
                                    wnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < wnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) wnaVar2.v2.get(i16)).a;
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
        wmaVar3.setOnScrollListener(new yma(this, b4));
        this.V0.b(wmaVar3);
        wma wmaVar4 = new wma(this, context, this.H0, b2);
        this.x1 = wmaVar4;
        wmaVar4.setItemSelectorColorProvider(new mja(b2));
        wmaVar4.setSelectorDrawableColor(0);
        wmaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        wmaVar4.setClipToPadding(false);
        getContext();
        sh4 sh4Var = new sh4(4, 0, wmaVar4);
        this.A1 = sh4Var;
        wmaVar4.setLayoutManager(sh4Var);
        sh4Var.O = new xma(this, b2);
        wmaVar4.setOnItemClickListener(new uf9(this) { // from class: sma
            public final /* synthetic */ wna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // uf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b3;
                TLRPC.Dialog dialog2 = null;
                wna wnaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = wnaVar.p2;
                        HashMap hashMap = wnaVar.M1;
                        wo6 wo6Var = wnaVar.L1;
                        ona onaVar2 = wnaVar.B1;
                        una unaVar2 = wnaVar.C1;
                        if (unaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = wnaVar.t2;
                            if (dialog3 != null) {
                                wo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar2.e.f(dialog3.id)) == null) {
                                        onaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = onaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    onaVar2.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < wnaVar.E0().getChildCount(); i11++) {
                                    View childAt = wnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof zna) {
                                        zna znaVar = (zna) childAt;
                                        if (znaVar.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar.d(null, false, true);
                                            znaVar.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = unaVar2.E(i10);
                            if (E != null && (dialog = wnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = oj7.s1(wnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = wnaVar.t2;
                                wo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                wnaVar.R0(2);
                                if (wnaVar.C2 || wnaVar.D2) {
                                    if (((TLRPC.Dialog) onaVar2.e.f(dialog4.id)) == null) {
                                        onaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = onaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    onaVar2.f();
                                    wnaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    wnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < wnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = wnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof zna) {
                                        zna znaVar2 = (zna) childAt2;
                                        if (znaVar2.getCurrentDialog() == wnaVar.t2.id) {
                                            znaVar2.d(E, B2, true);
                                            znaVar2.b(true, true);
                                        }
                                    }
                                }
                                wnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = wnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                wnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            tna tnaVar = wnaVar.D1;
                            wna wnaVar2 = tnaVar.L;
                            int i14 = tnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = tnaVar.d.size();
                                    ArrayList arrayList5 = tnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((kna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = tnaVar.e.d;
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
                                    wnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < wnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) wnaVar2.v2.get(i16)).a;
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
        wmaVar4.setHasFixedSize(true);
        wmaVar4.setItemAnimator(null);
        wmaVar4.setHorizontalScrollBarEnabled(false);
        wmaVar4.setVerticalScrollBarEnabled(false);
        wmaVar4.setOnScrollListener(new yma(this, b2));
        wmaVar4.i(new js1((byte) 14));
        wmaVar4.setAdapter(this.D1);
        izb.l(wmaVar4, 21, i9, this.H0);
        this.o2 = new kf9(wmaVar4, true);
        ro4 ro4Var = new ro4(context, this.H0);
        ro4Var.setViewType(12);
        zcb zcbVar = new zcb(context, ro4Var, 1, this.H0);
        this.H1 = zcbVar;
        zcbVar.addView(ro4Var, 0);
        zcbVar.setAnimateLayoutChange(true);
        zcbVar.e(false, false);
        boolean z5 = this.Y1;
        nza nzaVar = zcbVar.d;
        if (z5) {
            izb.X(nzaVar, gyb.Wg, this.H0);
        }
        nzaVar.setText(ki6.M0(2131747813, null));
        wmaVar4.setEmptyView(zcbVar);
        wmaVar4.setHideIfEmpty(false);
        wmaVar4.X1 = true;
        wmaVar4.Y1 = false;
        this.b.addView(zcbVar, l3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(wmaVar4, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        sz8 sz8Var = new sz8((byte) 6, context, this);
        this.o1 = sz8Var;
        this.b.addView(sz8Var, l3f.e(-1, uv7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = gyb.P5;
        izb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, l3f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : uv7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        izb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, l3f.d(-1, -1.0f, uv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, l3f.e(-1, -1, uv7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                v9f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new pma(this, (byte) 4));
                yva yvaVar = new yva(context);
                this.q1 = yvaVar;
                yvaVar.setTextSize(15);
                izb.W(yvaVar, gyb.Cl, this.H0);
                yvaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(yvaVar, l3f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                izb.X(textView, gyb.A6, this.H0);
                textView.setText(ki6.M0(2131751726, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = gyb.c6;
                zv9 V = gyb.V(gyb.u0(i11, this.H0), 4, 4);
                ezb M3 = izb.M(i11);
                cyb cybVar2 = this.H0;
                textView.setBackground(V);
                wmaVar2 = wmaVar4;
                izb.j(textView, V, null, M3, cybVar2);
                linearLayout3.addView(textView, l3f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new pma(this, (byte) 5));
                v9f.a(textView);
                this.b.addView(frameLayout2, l3f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((db7) this.E1.get(0)).k != null && ((db7) this.E1.get(0)).k.forwards > 0) {
                    final db7 db7Var3 = (db7) this.E1.get(0);
                    if (bf2.N(oj7.s1(this.a).M0(Long.valueOf(-db7.B0(db7Var3.k)))) && !db7.n3(db7Var3.k)) {
                        final byte b8 = 0;
                        linearLayout = ss9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vma
                            public final /* synthetic */ wna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b9 = b8;
                                db7 db7Var4 = db7Var3;
                                wna wnaVar = this.b;
                                switch (b9) {
                                    case 0:
                                        e eVar = wnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            wnaVar.dismiss();
                                            eVar.presentFragment(new od7(db7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = wnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            wnaVar.dismiss();
                                            eVar2.presentFragment(new od7(db7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        zv9 V2 = gyb.V(gyb.u0(i11, this.H0), 6, 6);
                        ezb M4 = izb.M(i11);
                        cyb cybVar3 = this.H0;
                        linearLayout.setBackground(V2);
                        izb.j(linearLayout, V2, null, M4, cybVar3);
                        v9f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = gyb.El;
                        izb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        wmaVar = wmaVar3;
                        linearLayout.addView(imageView, l3f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        izb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ki6.E(db7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, l3f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, l3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, l3f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                wmaVar = wmaVar3;
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, l3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                wmaVar = wmaVar3;
                wmaVar2 = wmaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, l3f.d(-1, -1.0f, uv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = gyb.c6;
                zv9 V3 = gyb.V(gyb.u0(i13, this.H0), 20, 20);
                ezb M5 = izb.M(i13);
                cyb cybVar4 = this.H0;
                textView3.setBackground(V3);
                izb.j(textView3, V3, null, M5, cybVar4);
                izb.X(textView3, this.Y1 ? gyb.Yg : gyb.h5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(ki6.M0(2131751721, null).toUpperCase());
                } else {
                    textView3.setText(ki6.M0(2131742941, null).toUpperCase());
                }
                textView3.setOnClickListener(new pma(this, (byte) 6));
                frameLayout5.addView(textView3, l3f.e(-1, -1, uv7.D1));
                this.b.addView(frameLayout4, l3f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((db7) this.E1.get(0)).k != null && ((db7) this.E1.get(0)).k.forwards > 0) {
                    final db7 db7Var4 = (db7) this.E1.get(0);
                    if (bf2.N(oj7.s1(this.a).M0(Long.valueOf(-db7.B0(db7Var4.k)))) && !db7.n3(db7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        zv9 V4 = gyb.V(gyb.u0(this.Y1 ? gyb.Ng : i13, this.H0), 20, 20);
                        ezb M6 = izb.M(this.Y1 ? gyb.Ng : i13);
                        cyb cybVar5 = this.H0;
                        linearLayout4.setBackground(V4);
                        izb.j(linearLayout4, V4, null, M6, cybVar5);
                        frameLayout5.addView(linearLayout4, l3f.e(-2, -1, 21));
                        final byte b9 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: vma
                            public final /* synthetic */ wna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b92 = b9;
                                db7 db7Var42 = db7Var4;
                                wna wnaVar = this.b;
                                switch (b92) {
                                    case 0:
                                        e eVar = wnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            wnaVar.dismiss();
                                            eVar.presentFragment(new od7(db7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = wnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            wnaVar.dismiss();
                                            eVar2.presentFragment(new od7(db7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        izb.s(imageView2, this.Y1 ? gyb.Yg : gyb.h5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, l3f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(db7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        izb.X(textView4, this.Y1 ? gyb.Yg : gyb.h5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, l3f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            wmaVar = wmaVar3;
            wmaVar2 = wmaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, l3f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        zma zmaVar = new zma(this, context, (byte) 0);
        this.i1 = zmaVar;
        zmaVar.setWillNotDraw(false);
        zmaVar.setAlpha(0.0f);
        zmaVar.setVisibility(4);
        this.b.addView(zmaVar, l3f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        zmaVar.setOnTouchListener(new y52((byte) 20));
        my0 my0Var = this.c;
        boolean z6 = bm.B(gyb.u0(gyb.b5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.m3(my0Var, z6);
        ana anaVar = new ana(this, context, hnaVar, this.H0);
        this.j1 = anaVar;
        anaVar.K = true;
        if (this.Y1) {
            yw3 editText = anaVar.getEditText();
            int i14 = gyb.Wg;
            editText.setTextColor(gyb.u0(i14, this.H0));
            anaVar.getEditText().setCursorColor(gyb.u0(i14, this.H0));
        }
        anaVar.setHint(ki6.M0(2131745096, null));
        anaVar.v();
        anaVar.setPadding(0, 0, bm.M(84.0f), 0);
        zmaVar.addView(anaVar, l3f.e(-1, -2, 51));
        zmaVar.setClipChildren(false);
        zmaVar.setClipToPadding(false);
        anaVar.setClipChildren(false);
        anaVar.getEditText().addTextChangedListener(new bna(this, (byte) 0));
        zma zmaVar2 = new zma(this, context, (byte) 1);
        this.l1 = zmaVar2;
        zmaVar2.setFocusable(true);
        zmaVar2.setFocusableInTouchMode(true);
        zmaVar2.setVisibility(4);
        zmaVar2.setScaleX(0.2f);
        zmaVar2.setScaleY(0.2f);
        zmaVar2.setAlpha(0.0f);
        this.b.addView(zmaVar2, l3f.e(uv7.u1, 50, 85));
        yk3 yk3Var = new yk3(this, context, this.H0);
        this.k1 = yk3Var;
        int M7 = bm.M(52.0f);
        int M8 = bm.M(38.0f);
        yk3Var.L = M7;
        yk3Var.M = M8;
        float M9 = bm.M(1.0f);
        float M10 = bm.M(6.0f);
        yk3Var.P = M9;
        yk3Var.Q = M10;
        yk3Var.t0 = true;
        zmaVar2.addView(yk3Var, l3f.g());
        yk3Var.setOnClickListener(new pma(this, (byte) 0));
        yk3Var.setOnLongClickListener(new yt(this, (byte) 16));
        this.a2.setTextSize(bm.M(12.0f));
        this.a2.setTypeface(bm.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(bm.M(12.0f), bm.M(f), bm.M(12.0f), bm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = gyb.c6;
            zv9 V5 = gyb.V(gyb.u0(i15, this.H0), 6, 6);
            ezb M11 = izb.M(i15);
            cyb cybVar6 = this.H0;
            linearLayout5.setBackground(V5);
            izb.j(linearLayout5, V5, null, M11, cybVar6);
            yi2 yi2Var = new yi2(24, this.H0, context);
            this.V1 = yi2Var;
            yi2Var.b(gyb.b7, gyb.d7, gyb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(false, false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yi2Var, l3f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            izb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ki6.Z(2131743136, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, l3f.t(-2, -2, 16, 9, 0, 0, 0));
            v9f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new pma(this, (byte) 1));
            frameLayout8.addView(linearLayout5, l3f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                izb.h(gyb.X6, this.H0, view2);
                frameLayout8.addView(view2, l3f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, l3f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        an0 an0Var = new an0(this.J2.b(sz8Var, null));
        this.M2 = an0Var;
        if (joa.f()) {
            bf6.e(262144);
        }
        an0Var.b(bm.M(72.0f), true);
        rm0 b10 = this.I2.b(this.u2, u4e.f(this.H0));
        this.L2 = b10;
        b10.V = true;
        b10.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b10.v(bm.M(32.0f));
        b10.T.g = 0.4f;
        b10.o();
        rm0 b11 = this.H2.b(zmaVar, u4e.f(this.H0));
        this.N2 = b11;
        b11.s(bm.M(22.0f));
        b11.r(bm.M(9.0f));
        zmaVar.setPadding(bm.M(9.0f), bm.M(7.0f), bm.M(9.0f), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            rm0 b12 = this.H2.b(frameLayout9, u4e.f(this.H0));
            b12.r(bm.M(9.0f));
            b12.s(bm.M(22.0f));
            this.p1.setBackground(b12);
            this.p1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            rm0 b13 = this.H2.b(frameLayout10, u4e.f(this.H0));
            b13.r(bm.M(9.0f));
            b13.s(bm.M(22.0f));
            this.T1.setBackground(b13);
            this.T1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        R0(0);
        om3.y4(k5.a(this.a));
        if (onaVar.d.isEmpty()) {
            uv7.f(this.a).b(this, uv7.r);
        }
        int i16 = this.a;
        byte b14 = 0;
        cm7.a0(i16).a.b(new au(i16, (int) b14, (Object) new cna(this), (byte) 6));
        sy6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new qma(this, b14);
        bm.T3(1.0f, wmaVar, true, false);
        bm.T3(1.0f, wmaVar2, false, false);
        my0 my0Var2 = this.c;
        qma qmaVar = new qma(this, (byte) 1);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(my0Var2, qmaVar);
    }

    public static wna B0(Context context, db7 db7Var, String str, boolean z, String str2) {
        return new wna(context, db7Var != null ? jo4.t(db7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, cyb cybVar) {
        int u0 = gyb.u0(i, cybVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            izb.R(childAt, gyb.V(u0, i4, i3), null, izb.M(i), cybVar);
            i2++;
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 == null && this.f2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            lna lnaVar = this.j2;
            if ((lnaVar == null || !lnaVar.q0()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new j94((byte) 7, z));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final int C0() {
        wma wmaVar = this.w1;
        if (wmaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = wmaVar.getChildAt(0);
        qf9 qf9Var = (qf9) wmaVar.I(childAt);
        if (qf9Var == null) {
            return -1000;
        }
        int paddingTop = wmaVar.getPaddingTop();
        if (qf9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        jna jnaVar = this.N1;
        if (jnaVar != null) {
            str = strArr[jnaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        yi2 yi2Var = this.V1;
        if (yi2Var != null && yi2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", bm.o0(this.S1)).build().toString();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final gg9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // vy0
    public void F() {
        super.F();
        ana anaVar = this.j1;
        if (anaVar != null) {
            anaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        gg9 gg9Var = this.v1;
        gg9Var.setPivotX(width);
        gg9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        gg9Var.setScaleX(f3);
        gg9Var.setScaleY(f3);
        gg9Var.setAlpha(f);
        gg9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        pu4 pu4Var = this.p2;
        pu4Var.setPivotX(pu4Var.getWidth() / 2.0f);
        pu4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        pu4Var.setScaleX(f6);
        pu4Var.setScaleY(f6);
        pu4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        gg9Var.getLocationInWindow(iArr);
        float interpolation = f73.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof zna) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < gg9Var.getChildCount(); i2++) {
            View childAt2 = gg9Var.getChildAt(i2);
            if (childAt2 instanceof foa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((gg9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
        byte b = 0;
        View[] viewArr = this.J1;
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
        AnimatorSet[] animatorSetArr = this.K1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new fna(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        sna snaVar;
        if (dialog instanceof nna) {
            H0(view);
            return;
        }
        if (((view instanceof zna) && ((zna) view).G) || ((view instanceof k49) && ((k49) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        gg9 gg9Var = this.v1;
        if (gg9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = si3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = oj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (bf2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = oj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = ki6.M0(2131745230, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (bf2.P(10, M0)) {
                            deVar.U = ki6.M0(2131751043, null);
                        } else {
                            deVar.U = ki6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        deVar.U = ki6.M0(2131752408, null);
                    } else if (this.e2) {
                        deVar.U = ki6.M0(2131746229, null);
                    } else if (bf2.P(10, M0)) {
                        deVar.U = ki6.M0(2131751051, null);
                    } else {
                        deVar.U = ki6.M0(2131751052, null);
                    }
                    ft8.z(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (si3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = ki6.M0(2131745230, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = ki6.M0(2131743646, null);
            } else if (b != 0) {
                deVar2.U = ki6.M0(2131746818, null);
            } else {
                deVar2.U = ki6.M0(2131748825, null);
            }
            ft8.z(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        wo6 wo6Var = this.L1;
        if (wo6Var.h(j) >= 0) {
            wo6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof k49) {
                ((k49) view).y(false, true);
            } else if (view instanceof zna) {
                ((zna) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = oj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((wlc.w(X1) && (((l = oj7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !oj7.s1(this.a).j4.e(-X1.id))) || (si3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - gg9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                dna dnaVar = new dna(this, dialog, atomicReference, view);
                atomicReference.set(new iy8((Object) this, (Object) atomicReference, (Object) dnaVar, (Object) dialog, (byte) 26));
                uv7 f = uv7.f(this.a);
                int i = uv7.v5;
                f.a(dnaVar, i);
                ArrayList l2 = oj7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    dnaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    oj7.s1(i2).j4.o(-dialog.id);
                    bm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            wo6Var.k(dialog.id, dialog);
            if (view instanceof k49) {
                ((k49) view).y(true, true);
            } else if (view instanceof zna) {
                ((zna) view).b(true, true);
            }
            R0(2);
            long j2 = ilc.h(this.a).n;
            if (this.C2) {
                ona onaVar = this.B1;
                wo6 wo6Var2 = onaVar.e;
                ArrayList arrayList = onaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) wo6Var2.f(dialog.id);
                if (dialog2 == null) {
                    onaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                onaVar.f();
                this.r2 = false;
                pu4 pu4Var = this.p2;
                pu4Var.r.setText("");
                y0(false);
                bm.w1(pu4Var.r);
            }
        }
        tna tnaVar = this.D1;
        if (tnaVar == null || (snaVar = tnaVar.I) == null) {
            return;
        }
        snaVar.m(0, snaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void K0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            wo6 wo6Var = this.L1;
            int m = wo6Var.m();
            zma zmaVar = this.i1;
            ana anaVar = this.j1;
            if (i3 >= m) {
                Editable text = anaVar.getText();
                fx3 fx3Var = anaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = sy6.d0(this.a).Y(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                int i4 = (yi2Var == null || !yi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < wo6Var.m()) {
                        long j = wo6Var.j(i2);
                        long M1 = oj7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = si3.j(oj7.s1(this.a).P2(j));
                        }
                        if (zmaVar.getTag() != null && fx3Var.length() > 0 && M1 > 0) {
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
                    jna jnaVar = this.N1;
                    ?? r9 = jnaVar != null ? jnaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < wo6Var.m()) {
                            long j2 = wo6Var.j(i5);
                            long M12 = oj7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = si3.j(oj7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && zmaVar.getTag() != null && fx3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                        if (this.F1[r9] != null) {
                            for (int i9 = 0; i9 < wo6Var.m(); i9++) {
                                long j3 = wo6Var.j(i9);
                                long M13 = oj7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = si3.j(oj7.s1(this.a).P2(j3));
                                }
                                if (zmaVar.getTag() != null && fx3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i, new cnc() { // from class: uma
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [cyb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // cnc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        db7 db7Var;
                        ana anaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        db7 db7Var2;
                        rga b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        db7 db7Var3;
                        db7 db7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        wna wnaVar = wna.this;
                        String[] strArr2 = wnaVar.F1;
                        zma zmaVar2 = wnaVar.i1;
                        ana anaVar3 = wnaVar.j1;
                        HashMap hashMap3 = wnaVar.M1;
                        Long l3 = 0L;
                        wo6 wo6Var2 = wnaVar.L1;
                        ArrayList arrayList4 = wnaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= wo6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = wo6Var2.j(i15);
                                boolean B2 = oj7.s1(wnaVar.a).B2(j7);
                                zma zmaVar3 = zmaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = si3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    db7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    db7Var3 = new db7(wnaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (db7Var3 != null) {
                                    db7Var3.p = true;
                                }
                                if (zmaVar3.getTag() == null || anaVar3.a.length() <= 0) {
                                    db7Var4 = db7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    db7Var4 = db7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    rga b2 = rga.b(charSequence == null ? null : charSequence.toString(), j7, db7Var4, db7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    tga.B(wnaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = tga.B(wnaVar.a).p0(wnaVar.E1, j7, !wnaVar.z2, false, z10, 0, 0, db7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (wo6Var2.m() == 1) {
                                    dk.q0(p0, r11, wnaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                zmaVar2 = zmaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) wo6Var2.f(longValue2);
                                wo6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!wo6Var2.i()) {
                                wnaVar.G0(wo6Var2, arrayList2.size(), wo6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            jna jnaVar2 = wnaVar.N1;
                            ?? r12 = jnaVar2 != null ? jnaVar2.e : 0;
                            if (wnaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < wo6Var2.m()) {
                                    long j8 = wo6Var2.j(i17);
                                    boolean B22 = oj7.s1(wnaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = si3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        db7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        db7Var2 = new db7(wnaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (wnaVar.w2 != null) {
                                        if (zmaVar2.getTag() != null && anaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            db7 db7Var5 = db7Var2;
                                            db7Var2 = db7Var5;
                                            tga.B(wnaVar.a).q0(rga.b(charSequenceArr3[0].toString(), j8, null, db7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = rga.b(null, j8, db7Var2, db7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = wnaVar.w2;
                                    } else if (zmaVar2.getTag() == null || anaVar3.a.length() <= 0) {
                                        b = rga.b(strArr[r12], j8, db7Var2, db7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = rga.b(charSequence2 == null ? null : charSequence2.toString(), j8, db7Var2, db7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    tga.B(wnaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < wo6Var2.m()) {
                                    long j9 = wo6Var2.j(i18);
                                    boolean B23 = oj7.s1(wnaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = si3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        db7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        db7Var = new db7(wnaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (zmaVar2.getTag() == null || anaVar3.a.length() <= 0) {
                                        anaVar2 = anaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        rga b3 = rga.b(charSequence3 == null ? null : charSequence3.toString(), j9, db7Var, db7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            anaVar2 = anaVar3;
                                            longValue = 0;
                                        } else {
                                            anaVar2 = anaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        tga.B(wnaVar.a).q0(b3);
                                    }
                                    db7 db7Var6 = db7Var;
                                    rga b4 = rga.b(strArr2[r12], j9, db7Var6, db7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    tga.B(wnaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    anaVar3 = anaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                wnaVar.G0(wo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            wnaVar.G0(wo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wo6Var2.n(i11)), !z2);
                        }
                        lna lnaVar = wnaVar.j2;
                        if (lnaVar != null) {
                            lnaVar.S();
                        }
                        wnaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, wo6Var.j(i3), zmaVar.getTag() != null && anaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // vy0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        zma zmaVar = this.i1;
        byte b = 1;
        if (z == (zmaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        zmaVar.setTag(z ? 1 : null);
        ana anaVar = this.j1;
        if (anaVar.getEditText().isFocused()) {
            bm.w1(anaVar.getEditText());
        }
        anaVar.m(true);
        FrameLayout frameLayout = this.T1;
        zma zmaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            zmaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            zmaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = vrc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = vrc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(zmaVar, (Property<zma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(zmaVar2, (Property<zma, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(zmaVar2, (Property<zma, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(zmaVar2, (Property<zma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = bm.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new fna(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? wlc.r(oj7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = oj7.s1(this.a).N3();
        cyb cybVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, cybVar).Q(R.raw.star_premium_2, 36, bm.V2(ki6.a0(null, null, 2131743318, r))) : new m41(frameLayout, cybVar).K(R.raw.star_premium_2, bm.V2(ki6.a0(null, null, 2131743318, r)), ki6.M0(2131743317, null), new rma(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        zma zmaVar = this.i1;
        if (zmaVar == null) {
            return;
        }
        ana anaVar = this.j1;
        if (anaVar == null || !anaVar.o()) {
            hna hnaVar = this.u2;
            if (hnaVar != null && (kbVar = hnaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            anaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + bm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        zmaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        wma wmaVar = this.w1;
        wma wmaVar2 = this.x1;
        wma wmaVar3 = z ? wmaVar2 : wmaVar;
        if (wmaVar3.getChildCount() > 0) {
            View childAt = wmaVar3.getChildAt(0);
            for (int i = 0; i < wmaVar3.getChildCount(); i++) {
                if (wmaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = wmaVar3.getChildAt(i);
                }
            }
            qf9 qf9Var = (qf9) wmaVar3.I(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || qf9Var == null || qf9Var.b() != 0) ? 0 : top;
            if (top < 0 || qf9Var == null || qf9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            gg9 gg9Var = this.v1;
            if (gg9Var.getVisibility() == 0) {
                if (gg9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = gg9Var.getChildAt(0);
                for (int i3 = 0; i3 < gg9Var.getChildCount(); i3++) {
                    if (gg9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = gg9Var.getChildAt(i3);
                    }
                }
                qf9 qf9Var2 = (qf9) gg9Var.I(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || qf9Var2 == null || qf9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || qf9Var2 == null || qf9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = bm.X1(gg9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                wmaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                wmaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                gg9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        yva yvaVar = this.q1;
        if (yvaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            yvaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        wo6 wo6Var = this.L1;
        if (wo6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        ana anaVar = this.j1;
        if (tag != null && anaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < wo6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) wo6Var.n(i2)).id;
            long M1 = oj7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = si3.j(oj7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, wo6Var.m());
        boolean z = i != 0;
        yk3 yk3Var = this.k1;
        yk3Var.g(max, z);
        yk3Var.i(size, j, i != 0);
        M0(true);
        anaVar.setPadding(0, 0, Math.max(bm.M(84.0f), yk3Var.l()), 0);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.r;
        if (i == i3) {
            ona onaVar = this.B1;
            if (onaVar != null) {
                onaVar.E();
            }
            uv7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        ana anaVar = this.j1;
        if (anaVar != null) {
            bm.w1(anaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        uv7.f(this.a).n(this, uv7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            l55 l55Var = this.G2;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.X5, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = bm.B(gyb.u0(gyb.b5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        ana anaVar = this.j1;
        if (anaVar == null || !anaVar.e) {
            super.onBackPressed();
        } else {
            anaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        pu4 pu4Var = this.p2;
        n7 n7Var = pu4Var.r;
        n7 n7Var2 = pu4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        wma wmaVar = this.w1;
        wma wmaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(wmaVar, false, 0.98f, true, true);
                bm.U3(wmaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.W3(wmaVar, true, 0.98f, true, true);
                bm.U3(wmaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            tna tnaVar = this.D1;
            tnaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((qb6) wmaVar2.getLayoutManager()).g1(0, -wmaVar2.getPaddingTop());
                } else {
                    ((qb6) wmaVar2.getLayoutManager()).g1(0, this.B2 - wmaVar2.getPaddingTop());
                }
                tnaVar.E(n7Var2.getText().toString());
                return;
            }
            dc5 dc5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                dc5Var.g1(0, 0);
            } else {
                dc5Var.g1(0, 0);
            }
        }
    }

    public final void z0() {
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            View view = null;
            this.t2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof zna) && ((zna) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            pza pzaVar = this.s2;
            if (pzaVar != null) {
                pzaVar.d();
            }
            E0().setVisibility(0);
            pu4 pu4Var = this.p2;
            pu4Var.setVisibility(0);
            n7 n7Var = pu4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            pza pzaVar2 = new pza(new vo4(1000.0f));
            qza qzaVar = new qza(0.0f);
            gw1 gw1Var = this.W1;
            qzaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            this.s2 = pzaVar2;
            pzaVar2.b(new oma(this, (zna) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public wna(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public wna(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, cyb cybVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, cybVar);
    }
}
