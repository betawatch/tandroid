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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class yja extends ky0 implements zr7 {
    public static final /* synthetic */ int P2 = 0;
    public final kg4 A1;
    public m8 A2;
    public final rja B1;
    public int B2;
    public final wja C1;
    public boolean C2;
    public final vja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final us3 F2;
    public final byte G1;
    public final x25 G2;
    public final s8b H1;
    public final im0 H2;
    public final Drawable I1;
    public final im0 I2;
    public final View[] J1;
    public final im0 J2;
    public final AnimatorSet[] K1;
    public final js0 K2;
    public final zl6 L1;
    public final gm0 L2;
    public final HashMap M1;
    public final om0 M2;
    public final mja N1;
    public final gm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final di2 V1;
    public final bw1 W1;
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
    public final bja i1;
    public boolean i2;
    public final dja j1;
    public oja j2;
    public final bk3 k1;
    public float k2;
    public final bja l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final xv8 o1;
    public final pb9 o2;
    public final FrameLayout p1;
    public final it4 p2;
    public final tra q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public mva s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final kja u2;
    public final lc9 v1;
    public ArrayList v2;
    public final yia w1;
    public TL_stories.StoryItem w2;
    public final yia x1;
    public eu5 x2;
    public final l95 y1;
    public int y2;
    public final l95 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yja(Context context, bw1 bw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, rtb rtbVar) {
        super(1, rtbVar, context, true);
        byte b;
        int i;
        float f;
        yia yiaVar;
        yia yiaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new zl6();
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
        this.x2 = eu5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        ol.T(getWindow());
        x25 d = this.V0.d(new sia(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !lka.f()) {
            this.F2 = null;
            im0 im0Var = new im0(d, d, d);
            im0Var.j = this.V0;
            this.I2 = im0Var;
            this.H2 = im0Var;
            this.J2 = im0Var;
        } else {
            us3 us3Var = new us3(false);
            this.F2 = us3Var;
            this.V0.a(us3Var);
            a35 a35Var = new a35(d);
            a35Var.f = d;
            a35Var.d = us3Var;
            a35Var.e = -2;
            a35 a35Var2 = new a35(d);
            a35Var2.f = d;
            a35Var2.d = us3Var;
            a35Var2.e = -3;
            im0 im0Var2 = new im0(a35Var, a35Var, a35Var);
            this.H2 = im0Var2;
            im0Var2.k = true;
            int M = fc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
            im0Var2.d = M;
            im0Var2.e = M;
            im0Var2.j = this.V0;
            im0 im0Var3 = new im0(a35Var2, a35Var2, a35Var2);
            this.I2 = im0Var3;
            im0Var3.k = true;
            int M2 = ol.M(48.0f);
            im0Var3.d = M2;
            im0Var3.e = M2;
            d25 d25Var = this.V0;
            im0Var3.j = d25Var;
            im0 im0Var4 = new im0(d, d, d);
            this.J2 = im0Var4;
            im0Var4.j = d25Var;
        }
        this.H0 = rtbVar;
        this.Q1 = z4;
        this.X1 = ol.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new v73(b6);
        }
        d.a(wtb.v0(wtb.d6, this.H0));
        this.W1 = bw1Var;
        Drawable e = z00.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = wtb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(wtb.v0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            s87 s87Var = (s87) arrayList.get(0);
            String q = uh3.q(yg7.s1(this.a).b2(s87.B0(s87Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                my6.u(sb, yg7.s1(this.a).N2, "/", q, "/");
                sb.append(s87Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && s87Var.z2()) {
                    strArr2[0] = z00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new vja(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new fu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                s87 s87Var2 = (s87) this.E1.get(i6);
                if (s87Var2.C4()) {
                    this.G1 = (byte) 3;
                } else if (s87Var2.S3()) {
                    byte b7 = s87Var2.Y3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((s87) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = yg7.s1(this.a).h1(((s87) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new qp7(this, context, (byte) 27));
        }
        kja kjaVar = new kja(this, context);
        this.u2 = kjaVar;
        this.b = kjaVar;
        kjaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new lja(this));
        if (this.Y1 && this.f2[1] != null) {
            mja mjaVar = new mja(this, context);
            this.N1 = mjaVar;
            frameLayout.addView(mjaVar, sye.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        it4 it4Var = new it4(context, this.H0);
        this.p2 = it4Var;
        eja ejaVar = new eja(this, b2);
        l7 l7Var = it4Var.r;
        l7Var.addTextChangedListener(ejaVar);
        l7Var.setHint(of6.M0(2131745155, null));
        byte b8 = 24;
        l7Var.setOnEditorActionListener(new j(this, b8));
        it4Var.setCloseButtonOnClickListener(new tia(this, b4));
        frameLayout.addView(it4Var, sye.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = wtb.j5;
        uub.l(aVar, 5, i8, this.H0);
        uub.l(aVar, 6, wtb.q5, this.H0);
        uub.l(aVar, 1, wtb.z6, null);
        uub.l(aVar, 3, wtb.u8, null);
        aVar.setActionBarMenuOnItemClick(new at8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, sye.e(-1, 58, 83));
        lc9 lc9Var = new lc9(context, this.H0);
        this.v1 = lc9Var;
        l95 l95Var = new l95(4);
        this.z1 = l95Var;
        lc9Var.setLayoutManager(l95Var);
        l95Var.O = new zia(this, b3);
        lc9Var.setOnScrollListener(new aja(this, b3));
        wja wjaVar = new wja(this, context);
        this.C1 = wjaVar;
        lc9Var.setAdapter(wjaVar);
        int i9 = wtb.A5;
        uub.l(lc9Var, 21, i9, this.H0);
        lc9Var.setVerticalScrollBarEnabled(false);
        lc9Var.setHorizontalScrollBarEnabled(false);
        lc9Var.setOverScrollMode(2);
        lc9Var.setSelectorDrawableColor(0);
        lc9Var.setItemSelectorColorProvider(new cx9(b8));
        lc9Var.setPadding(0, 0, 0, ol.M(48.0f));
        lc9Var.setClipToPadding(false);
        byte b9 = 11;
        lc9Var.i(new bs1(b9));
        lc9Var.setOnItemClickListener(new zb9(this) { // from class: uia
            public final /* synthetic */ yja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // zb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                yja yjaVar = this.b;
                switch (b10) {
                    case 0:
                        it4 it4Var2 = yjaVar.p2;
                        HashMap hashMap = yjaVar.M1;
                        zl6 zl6Var = yjaVar.L1;
                        rja rjaVar = yjaVar.B1;
                        wja wjaVar2 = yjaVar.C1;
                        if (wjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = yjaVar.t2;
                            if (dialog3 != null) {
                                zl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar.e.f(dialog3.id)) == null) {
                                        rjaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = rjaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    rjaVar.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < yjaVar.E0().getChildCount(); i11++) {
                                    View childAt = yjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof bka) {
                                        bka bkaVar = (bka) childAt;
                                        if (bkaVar.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar.d(null, false, true);
                                            bkaVar.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = wjaVar2.E(i10);
                            if (E != null && (dialog = yjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = yg7.s1(yjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = yjaVar.t2;
                                zl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar.e.f(dialog4.id)) == null) {
                                        rjaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = rjaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    rjaVar.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < yjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = yjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof bka) {
                                        bka bkaVar2 = (bka) childAt2;
                                        if (bkaVar2.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar2.d(E, A2, true);
                                            bkaVar2.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = yjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                yjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            vja vjaVar = yjaVar.D1;
                            yja yjaVar2 = vjaVar.L;
                            int i14 = vjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = vjaVar.d.size();
                                    ArrayList arrayList5 = vjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((nja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = vjaVar.e.d;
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
                                    yjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < yjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) yjaVar2.v2.get(i16)).a;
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
        lc9Var.setVisibility(8);
        this.b.addView(lc9Var, sye.e(-1, -1, 51));
        yia yiaVar3 = new yia(this, context, this.H0, b4);
        this.w1 = yiaVar3;
        yiaVar3.setSelectorDrawableColor(0);
        yiaVar3.setItemSelectorColorProvider(new cx9(b8));
        yiaVar3.setPadding(0, 0, 0, ol.M(48.0f));
        yiaVar3.setClipToPadding(false);
        getContext();
        l95 l95Var2 = new l95(4);
        this.y1 = l95Var2;
        yiaVar3.setLayoutManager(l95Var2);
        this.K2 = new js0(this, b9);
        l95Var2.O = new zia(this, b4);
        yiaVar3.setHorizontalScrollBarEnabled(false);
        yiaVar3.setVerticalScrollBarEnabled(false);
        yiaVar3.setOverScrollMode(2);
        yiaVar3.i(new bs1(b));
        this.b.addView(yiaVar3, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        rja rjaVar = new rja(this, context);
        this.B1 = rjaVar;
        yiaVar3.setAdapter(rjaVar);
        uub.l(yiaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        yiaVar3.setOnItemClickListener(new zb9(this) { // from class: uia
            public final /* synthetic */ yja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // zb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                yja yjaVar = this.b;
                switch (b102) {
                    case 0:
                        it4 it4Var2 = yjaVar.p2;
                        HashMap hashMap = yjaVar.M1;
                        zl6 zl6Var = yjaVar.L1;
                        rja rjaVar2 = yjaVar.B1;
                        wja wjaVar2 = yjaVar.C1;
                        if (wjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = yjaVar.t2;
                            if (dialog3 != null) {
                                zl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar2.e.f(dialog3.id)) == null) {
                                        rjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = rjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    rjaVar2.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < yjaVar.E0().getChildCount(); i11++) {
                                    View childAt = yjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof bka) {
                                        bka bkaVar = (bka) childAt;
                                        if (bkaVar.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar.d(null, false, true);
                                            bkaVar.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = wjaVar2.E(i10);
                            if (E != null && (dialog = yjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = yg7.s1(yjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = yjaVar.t2;
                                zl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar2.e.f(dialog4.id)) == null) {
                                        rjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = rjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    rjaVar2.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < yjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = yjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof bka) {
                                        bka bkaVar2 = (bka) childAt2;
                                        if (bkaVar2.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar2.d(E, A2, true);
                                            bkaVar2.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = yjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                yjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            vja vjaVar = yjaVar.D1;
                            yja yjaVar2 = vjaVar.L;
                            int i14 = vjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = vjaVar.d.size();
                                    ArrayList arrayList5 = vjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((nja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = vjaVar.e.d;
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
                                    yjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < yjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) yjaVar2.v2.get(i16)).a;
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
        yiaVar3.setOnScrollListener(new aja(this, b4));
        this.V0.b(yiaVar3);
        yia yiaVar4 = new yia(this, context, this.H0, b10);
        this.x1 = yiaVar4;
        yiaVar4.setItemSelectorColorProvider(new cx9(b8));
        yiaVar4.setSelectorDrawableColor(0);
        yiaVar4.setPadding(0, 0, 0, ol.M(48.0f));
        yiaVar4.setClipToPadding(false);
        getContext();
        kg4 kg4Var = new kg4(4, 0, yiaVar4);
        this.A1 = kg4Var;
        yiaVar4.setLayoutManager(kg4Var);
        byte b11 = 1;
        kg4Var.O = new zia(this, b11);
        yiaVar4.setOnItemClickListener(new zb9(this) { // from class: uia
            public final /* synthetic */ yja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // zb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                yja yjaVar = this.b;
                switch (b102) {
                    case 0:
                        it4 it4Var2 = yjaVar.p2;
                        HashMap hashMap = yjaVar.M1;
                        zl6 zl6Var = yjaVar.L1;
                        rja rjaVar2 = yjaVar.B1;
                        wja wjaVar2 = yjaVar.C1;
                        if (wjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = yjaVar.t2;
                            if (dialog3 != null) {
                                zl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar2.e.f(dialog3.id)) == null) {
                                        rjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = rjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    rjaVar2.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < yjaVar.E0().getChildCount(); i11++) {
                                    View childAt = yjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof bka) {
                                        bka bkaVar = (bka) childAt;
                                        if (bkaVar.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar.d(null, false, true);
                                            bkaVar.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = wjaVar2.E(i10);
                            if (E != null && (dialog = yjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = yg7.s1(yjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = yjaVar.t2;
                                zl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                yjaVar.R0(2);
                                if (yjaVar.C2 || yjaVar.D2) {
                                    if (((TLRPC.Dialog) rjaVar2.e.f(dialog4.id)) == null) {
                                        rjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = rjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    rjaVar2.f();
                                    yjaVar.r2 = false;
                                    it4Var2.r.setText("");
                                    yjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < yjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = yjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof bka) {
                                        bka bkaVar2 = (bka) childAt2;
                                        if (bkaVar2.getCurrentDialog() == yjaVar.t2.id) {
                                            bkaVar2.d(E, A2, true);
                                            bkaVar2.b(true, true);
                                        }
                                    }
                                }
                                yjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = yjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                yjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            vja vjaVar = yjaVar.D1;
                            yja yjaVar2 = vjaVar.L;
                            int i14 = vjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = vjaVar.d.size();
                                    ArrayList arrayList5 = vjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((nja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = vjaVar.e.d;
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
                                    yjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < yjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) yjaVar2.v2.get(i16)).a;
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
        yiaVar4.setHasFixedSize(true);
        yiaVar4.setItemAnimator(null);
        yiaVar4.setHorizontalScrollBarEnabled(false);
        yiaVar4.setVerticalScrollBarEnabled(false);
        yiaVar4.setOnScrollListener(new aja(this, b11));
        yiaVar4.i(new bs1((byte) 13));
        yiaVar4.setAdapter(this.D1);
        uub.l(yiaVar4, 21, i9, this.H0);
        this.o2 = new pb9(yiaVar4, true);
        kn4 kn4Var = new kn4(context, this.H0);
        kn4Var.setViewType(12);
        s8b s8bVar = new s8b(context, kn4Var, 1, this.H0);
        this.H1 = s8bVar;
        s8bVar.addView(kn4Var, 0);
        s8bVar.setAnimateLayoutChange(true);
        s8bVar.e(false, false);
        boolean z5 = this.Y1;
        kva kvaVar = s8bVar.d;
        if (z5) {
            uub.X(kvaVar, wtb.eh, this.H0);
        }
        kvaVar.setText(of6.M0(2131747885, null));
        yiaVar4.setEmptyView(s8bVar);
        yiaVar4.setHideIfEmpty(false);
        yiaVar4.X1 = true;
        yiaVar4.Y1 = false;
        this.b.addView(s8bVar, sye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(yiaVar4, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        xv8 xv8Var = new xv8((byte) 5, context, this);
        this.o1 = xv8Var;
        this.b.addView(xv8Var, sye.e(-1, ds7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = wtb.V5;
        uub.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, sye.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : ds7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ol.f1(), 83);
        layoutParams2.bottomMargin = ol.M(48.0f);
        this.J1[1] = new View(context);
        uub.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, sye.d(-1, -1.0f, ds7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, sye.e(-1, -1, ds7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                d5f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new ria(this, (byte) 4));
                tra traVar = new tra(context);
                this.q1 = traVar;
                traVar.setTextSize(15);
                uub.W(traVar, wtb.Kl, this.H0);
                traVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(traVar, sye.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.G6, this.H0);
                textView.setText(of6.M0(2131751724, null).toUpperCase());
                textView.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
                textView.setTypeface(ol.o());
                textView.setGravity(17);
                int i11 = wtb.i6;
                eg0 Y = wtb.Y(wtb.v0(i11, this.H0), 4, 4);
                qub M3 = uub.M(i11);
                rtb rtbVar2 = this.H0;
                textView.setBackground(Y);
                yiaVar2 = yiaVar4;
                uub.j(textView, Y, null, M3, rtbVar2);
                linearLayout3.addView(textView, sye.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new ria(this, (byte) 5));
                d5f.a(textView);
                this.b.addView(frameLayout2, sye.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((s87) this.E1.get(0)).k != null && ((s87) this.E1.get(0)).k.forwards > 0) {
                    final s87 s87Var3 = (s87) this.E1.get(0);
                    if (ne2.N(yg7.s1(this.a).M0(Long.valueOf(-s87.B0(s87Var3.k)))) && !s87.l3(s87Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = cn9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: xia
                            public final /* synthetic */ yja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                s87 s87Var4 = s87Var3;
                                yja yjaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = yjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            yjaVar.dismiss();
                                            eVar.presentFragment(new bb7(s87Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = yjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            yjaVar.dismiss();
                                            eVar2.presentFragment(new bb7(s87Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), ol.M(4.0f));
                        eg0 Y2 = wtb.Y(wtb.v0(i11, this.H0), 6, 6);
                        qub M4 = uub.M(i11);
                        rtb rtbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        uub.j(linearLayout, Y2, null, M4, rtbVar3);
                        d5f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = wtb.Ml;
                        uub.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        yiaVar = yiaVar3;
                        linearLayout.addView(imageView, sye.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        uub.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(of6.E(s87Var3.k.forwards, ','));
                        linearLayout.addView(textView2, sye.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, sye.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, sye.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                yiaVar = yiaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, sye.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                yiaVar = yiaVar3;
                yiaVar2 = yiaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, sye.d(-1, -1.0f, ds7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = wtb.i6;
                eg0 Y3 = wtb.Y(wtb.v0(i13, this.H0), 20, 20);
                qub M5 = uub.M(i13);
                rtb rtbVar4 = this.H0;
                textView3.setBackground(Y3);
                uub.j(textView3, Y3, null, M5, rtbVar4);
                uub.X(textView3, this.Y1 ? wtb.gh : wtb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                textView3.setTypeface(ol.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(of6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(of6.M0(2131743025, null).toUpperCase());
                }
                textView3.setOnClickListener(new ria(this, (byte) 6));
                frameLayout5.addView(textView3, sye.e(-1, -1, ds7.D1));
                this.b.addView(frameLayout4, sye.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((s87) this.E1.get(0)).k != null && ((s87) this.E1.get(0)).k.forwards > 0) {
                    final s87 s87Var4 = (s87) this.E1.get(0);
                    if (ne2.N(yg7.s1(this.a).M0(Long.valueOf(-s87.B0(s87Var4.k)))) && !s87.l3(s87Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        eg0 Y4 = wtb.Y(wtb.v0(this.Y1 ? wtb.Vg : i13, this.H0), 20, 20);
                        qub M6 = uub.M(this.Y1 ? wtb.Vg : i13);
                        rtb rtbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        uub.j(linearLayout4, Y4, null, M6, rtbVar5);
                        frameLayout5.addView(linearLayout4, sye.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: xia
                            public final /* synthetic */ yja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                s87 s87Var42 = s87Var4;
                                yja yjaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = yjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            yjaVar.dismiss();
                                            eVar.presentFragment(new bb7(s87Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = yjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            yjaVar.dismiss();
                                            eVar2.presentFragment(new bb7(s87Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        uub.s(imageView2, this.Y1 ? wtb.gh : wtb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, sye.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(s87Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        uub.X(textView4, this.Y1 ? wtb.gh : wtb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(ol.o());
                        linearLayout4.addView(textView4, sye.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            yiaVar = yiaVar3;
            yiaVar2 = yiaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, sye.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bja bjaVar = new bja(this, context, (byte) 0);
        this.i1 = bjaVar;
        bjaVar.setWillNotDraw(false);
        bjaVar.setAlpha(0.0f);
        bjaVar.setVisibility(4);
        this.b.addView(bjaVar, sye.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        bjaVar.setOnTouchListener(new d12((byte) 24));
        by0 by0Var = this.c;
        boolean z6 = ol.B(wtb.v0(wtb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        ol.k3(by0Var, z6);
        dja djaVar = new dja(this, context, kjaVar, this.H0);
        this.j1 = djaVar;
        djaVar.K = true;
        if (this.Y1) {
            zv3 editText = djaVar.getEditText();
            int i14 = wtb.eh;
            editText.setTextColor(wtb.v0(i14, this.H0));
            djaVar.getEditText().setCursorColor(wtb.v0(i14, this.H0));
        }
        djaVar.setHint(of6.M0(2131745177, null));
        djaVar.v();
        djaVar.setPadding(0, 0, ol.M(84.0f), 0);
        bjaVar.addView(djaVar, sye.e(-1, -2, 51));
        bjaVar.setClipChildren(false);
        bjaVar.setClipToPadding(false);
        djaVar.setClipChildren(false);
        djaVar.getEditText().addTextChangedListener(new eja(this, (byte) 0));
        bja bjaVar2 = new bja(this, context, (byte) 1);
        this.l1 = bjaVar2;
        bjaVar2.setFocusable(true);
        bjaVar2.setFocusableInTouchMode(true);
        bjaVar2.setVisibility(4);
        bjaVar2.setScaleX(0.2f);
        bjaVar2.setScaleY(0.2f);
        bjaVar2.setAlpha(0.0f);
        this.b.addView(bjaVar2, sye.e(ds7.u1, 50, 85));
        bk3 bk3Var = new bk3(this, context, this.H0);
        this.k1 = bk3Var;
        int M7 = ol.M(52.0f);
        int M8 = ol.M(38.0f);
        bk3Var.L = M7;
        bk3Var.M = M8;
        float M9 = ol.M(1.0f);
        float M10 = ol.M(6.0f);
        bk3Var.P = M9;
        bk3Var.Q = M10;
        bk3Var.t0 = true;
        bjaVar2.addView(bk3Var, sye.g());
        bk3Var.setOnClickListener(new ria(this, (byte) 0));
        bk3Var.setOnLongClickListener(new lt(this, (byte) 16));
        this.a2.setTextSize(ol.M(12.0f));
        this.a2.setTypeface(ol.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(ol.M(12.0f), ol.M(f), ol.M(12.0f), ol.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = wtb.i6;
            eg0 Y5 = wtb.Y(wtb.v0(i15, this.H0), 6, 6);
            qub M11 = uub.M(i15);
            rtb rtbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            uub.j(linearLayout5, Y5, null, M11, rtbVar6);
            di2 di2Var = new di2(24, this.H0, context);
            this.V1 = di2Var;
            di2Var.b(wtb.h7, wtb.j7, wtb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(false, false);
            di2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(di2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            uub.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(of6.Z(2131743219, ol.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, sye.t(-2, -2, 16, 9, 0, 0, 0));
            d5f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new ria(this, (byte) 1));
            frameLayout8.addView(linearLayout5, sye.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                uub.h(wtb.d7, this.H0, view2);
                frameLayout8.addView(view2, sye.a(-1.0f, this.Y1 ? 0.66f : 1.0f / ol.p, 55));
            }
            this.b.addView(frameLayout8, sye.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        om0 om0Var = new om0(this.J2.b(xv8Var, null));
        this.M2 = om0Var;
        if (lka.f()) {
            fc6.e(262144);
        }
        om0Var.b(ol.M(72.0f), true);
        gm0 b14 = this.I2.b(this.u2, h0e.f(this.H0));
        this.L2 = b14;
        b14.U = true;
        b14.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        b14.v(ol.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        gm0 b15 = this.H2.b(bjaVar, h0e.f(this.H0));
        this.N2 = b15;
        b15.s(ol.M(22.0f));
        b15.r(ol.M(9.0f));
        bjaVar.setPadding(ol.M(9.0f), ol.M(7.0f), ol.M(9.0f), ol.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            gm0 b16 = this.H2.b(frameLayout9, h0e.f(this.H0));
            b16.r(ol.M(9.0f));
            b16.s(ol.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            gm0 b17 = this.H2.b(frameLayout10, h0e.f(this.H0));
            b17.r(ol.M(9.0f));
            b17.s(ol.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        }
        R0(0);
        rl3.x4(k5.a(this.a));
        if (rjaVar.d.isEmpty()) {
            ds7.f(this.a).b(this, ds7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        oj7.a0(i16).a.c(new nt(i16, (int) b18, (Object) new fja(this), (byte) 6));
        gw6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new sia(this, b18);
        ol.R3(1.0f, yiaVar, true, false);
        ol.R3(1.0f, yiaVar2, false, false);
        by0 by0Var2 = this.c;
        sia siaVar = new sia(this, (byte) 1);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(by0Var2, siaVar);
    }

    public static yja B0(Context context, s87 s87Var, String str, boolean z, String str2) {
        return new yja(context, s87Var != null ? ig4.t(s87Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, rtb rtbVar) {
        int v0 = wtb.v0(i, rtbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            uub.R(childAt, wtb.Y(v0, i4, i3), null, uub.M(i), rtbVar);
            i2++;
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 == null && this.f2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            oja ojaVar = this.j2;
            if ((ojaVar == null || !ojaVar.D()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new l84((byte) 7, z));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final int C0() {
        yia yiaVar = this.w1;
        if (yiaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = yiaVar.getChildAt(0);
        vb9 vb9Var = (vb9) yiaVar.H(childAt);
        if (vb9Var == null) {
            return -1000;
        }
        int paddingTop = yiaVar.getPaddingTop();
        if (vb9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        mja mjaVar = this.N1;
        if (mjaVar != null) {
            str = strArr[mjaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        di2 di2Var = this.V1;
        if (di2Var != null && di2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", ol.o0(this.S1)).build().toString();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // ky0
    public void E() {
        super.E();
        dja djaVar = this.j1;
        if (djaVar != null) {
            djaVar.q();
        }
    }

    public final lc9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        lc9 lc9Var = this.v1;
        lc9Var.setPivotX(width);
        lc9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        lc9Var.setScaleX(f3);
        lc9Var.setScaleY(f3);
        lc9Var.setAlpha(f);
        lc9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        it4 it4Var = this.p2;
        it4Var.setPivotX(it4Var.getWidth() / 2.0f);
        it4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        it4Var.setScaleX(f6);
        it4Var.setScaleY(f6);
        it4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-ol.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.setAlpha(f);
        lc9Var.getLocationInWindow(iArr);
        float interpolation = j63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof bka) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < lc9Var.getChildCount(); i2++) {
            View childAt2 = lc9Var.getChildAt(i2);
            if (childAt2 instanceof hka) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((lc9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new ija(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        uja ujaVar;
        if (dialog instanceof qja) {
            H0(view);
            return;
        }
        if (((view instanceof bka) && ((bka) view).G) || ((view instanceof k09) && ((k09) view).p0)) {
            N0(dialog.id, view);
            return;
        }
        lc9 lc9Var = this.v1;
        if (lc9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = uh3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (ne2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!ne2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = of6.M0(2131745311, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M03;
                    if (b == 3) {
                        if (ne2.P(10, M0)) {
                            pdVar.U = of6.M0(2131751041, null);
                        } else {
                            pdVar.U = of6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        pdVar.U = of6.M0(2131752406, null);
                    } else if (this.e2) {
                        pdVar.U = of6.M0(2131746301, null);
                    } else if (ne2.P(10, M0)) {
                        pdVar.U = of6.M0(2131751049, null);
                    } else {
                        pdVar.U = of6.M0(2131751050, null);
                    }
                    np8.y(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (uh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = of6.M0(2131745311, null);
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.S = M04;
            if (b == 3) {
                pdVar2.U = of6.M0(2131743729, null);
            } else if (b != 0) {
                pdVar2.U = of6.M0(2131746890, null);
            } else {
                pdVar2.U = of6.M0(2131748850, null);
            }
            np8.y(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        zl6 zl6Var = this.L1;
        if (zl6Var.h(j) >= 0) {
            zl6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof k09) {
                ((k09) view).x(false, true);
            } else if (view instanceof bka) {
                ((bka) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((lhc.w(X1) && (((l = yg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !yg7.s1(this.a).h4.e(-X1.id))) || (uh3.y(dialog.id) && (ne2.c0(M05) || (ne2.p0(M05) && ne2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - lc9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                gja gjaVar = new gja(this, dialog, atomicReference, view);
                atomicReference.set(new uu8((Object) this, (Object) atomicReference, (Object) gjaVar, (Object) dialog, (byte) 25));
                ds7 f = ds7.f(this.a);
                int i = ds7.t5;
                f.a(gjaVar, i);
                ArrayList l2 = yg7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    gjaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    yg7.s1(i2).h4.o(-dialog.id);
                    ol.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            zl6Var.k(dialog.id, dialog);
            if (view instanceof k09) {
                ((k09) view).x(true, true);
            } else if (view instanceof bka) {
                ((bka) view).b(true, true);
            }
            R0(2);
            long j2 = xgc.h(this.a).n;
            if (this.C2) {
                rja rjaVar = this.B1;
                zl6 zl6Var2 = rjaVar.e;
                ArrayList arrayList = rjaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) zl6Var2.f(dialog.id);
                if (dialog2 == null) {
                    rjaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                rjaVar.f();
                this.r2 = false;
                it4 it4Var = this.p2;
                it4Var.r.setText("");
                y0(false);
                ol.u1(it4Var.r);
            }
        }
        vja vjaVar = this.D1;
        if (vjaVar == null || (ujaVar = vjaVar.I) == null) {
            return;
        }
        ujaVar.m(0, ujaVar.b());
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
            zl6 zl6Var = this.L1;
            int m = zl6Var.m();
            bja bjaVar = this.i1;
            dja djaVar = this.j1;
            if (i3 >= m) {
                Editable text = djaVar.getText();
                gw3 gw3Var = djaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = gw6.d0(this.a).Y(charSequenceArr, true, true);
                di2 di2Var = this.V1;
                int i4 = (di2Var == null || !di2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < zl6Var.m()) {
                        long j = zl6Var.j(i2);
                        long M1 = yg7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = uh3.j(yg7.s1(this.a).O2(j));
                        }
                        if (bjaVar.getTag() != null && gw3Var.length() > 0 && M1 > 0) {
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
                    mja mjaVar = this.N1;
                    ?? r9 = mjaVar != null ? mjaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < zl6Var.m()) {
                            long j2 = zl6Var.j(i5);
                            long M12 = yg7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = uh3.j(yg7.s1(this.a).O2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && bjaVar.getTag() != null && gw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < zl6Var.m(); i9++) {
                                long j3 = zl6Var.j(i9);
                                long M13 = yg7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = uh3.j(yg7.s1(this.a).O2(j3));
                                }
                                if (bjaVar.getTag() != null && gw3Var.length() > 0 && M13 > 0) {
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
                qj.Z(this.a, arrayList, i, new pic() { // from class: wia
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [rtb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // pic
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        s87 s87Var;
                        dja djaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        s87 s87Var2;
                        ada b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        s87 s87Var3;
                        s87 s87Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        yja yjaVar = yja.this;
                        String[] strArr2 = yjaVar.F1;
                        bja bjaVar2 = yjaVar.i1;
                        dja djaVar3 = yjaVar.j1;
                        HashMap hashMap3 = yjaVar.M1;
                        Long l3 = 0L;
                        zl6 zl6Var2 = yjaVar.L1;
                        ArrayList arrayList4 = yjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= zl6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = zl6Var2.j(i15);
                                boolean A2 = yg7.s1(yjaVar.a).A2(j7);
                                bja bjaVar3 = bjaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j7));
                                if (tL_forumTopic2 == null || !A2) {
                                    i14 = i15;
                                    z5 = A2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = A2;
                                    j6 = uh3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    s87Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    s87Var3 = new s87(yjaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (s87Var3 != null) {
                                    s87Var3.p = true;
                                }
                                if (bjaVar3.getTag() == null || djaVar3.a.length() <= 0) {
                                    s87Var4 = s87Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    s87Var4 = s87Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    ada b2 = ada.b(charSequence == null ? null : charSequence.toString(), j7, s87Var4, s87Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    cda.B(yjaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = cda.B(yjaVar.a).p0(yjaVar.E1, j7, !yjaVar.z2, false, z10, 0, 0, s87Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (zl6Var2.m() == 1) {
                                    qj.q0(p0, r11, yjaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                bjaVar2 = bjaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) zl6Var2.f(longValue2);
                                zl6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!zl6Var2.i()) {
                                yjaVar.G0(zl6Var2, arrayList2.size(), zl6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            mja mjaVar2 = yjaVar.N1;
                            ?? r12 = mjaVar2 != null ? mjaVar2.e : 0;
                            if (yjaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < zl6Var2.m()) {
                                    long j8 = zl6Var2.j(i17);
                                    boolean A22 = yg7.s1(yjaVar.a).A2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !A22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = uh3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || A22) {
                                        i13 = i17;
                                        l = l6;
                                        s87Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        s87Var2 = new s87(yjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (yjaVar.w2 != null) {
                                        if (bjaVar2.getTag() != null && djaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            s87 s87Var5 = s87Var2;
                                            s87Var2 = s87Var5;
                                            cda.B(yjaVar.a).q0(ada.b(charSequenceArr3[0].toString(), j8, null, s87Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = ada.b(null, j8, s87Var2, s87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = yjaVar.w2;
                                    } else if (bjaVar2.getTag() == null || djaVar3.a.length() <= 0) {
                                        b = ada.b(strArr[r12], j8, s87Var2, s87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = ada.b(charSequence2 == null ? null : charSequence2.toString(), j8, s87Var2, s87Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    cda.B(yjaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < zl6Var2.m()) {
                                    long j9 = zl6Var2.j(i18);
                                    boolean A23 = yg7.s1(yjaVar.a).A2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !A23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = uh3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || A23) {
                                        z3 = z14;
                                        c = 0;
                                        s87Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        s87Var = new s87(yjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (bjaVar2.getTag() == null || djaVar3.a.length() <= 0) {
                                        djaVar2 = djaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        ada b3 = ada.b(charSequence3 == null ? null : charSequence3.toString(), j9, s87Var, s87Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            djaVar2 = djaVar3;
                                            longValue = 0;
                                        } else {
                                            djaVar2 = djaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        cda.B(yjaVar.a).q0(b3);
                                    }
                                    s87 s87Var6 = s87Var;
                                    ada b4 = ada.b(strArr2[r12], j9, s87Var6, s87Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    cda.B(yjaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    djaVar3 = djaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                yjaVar.G0(zl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            yjaVar.G0(zl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(i11)), !z2);
                        }
                        oja ojaVar = yjaVar.j2;
                        if (ojaVar != null) {
                            ojaVar.u();
                        }
                        yjaVar.dismiss();
                    }
                });
                return;
            }
            if (qj.h(getContext(), this.a, zl6Var.j(i3), bjaVar.getTag() != null && djaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // ky0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        bja bjaVar = this.i1;
        byte b = 1;
        if (z == (bjaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        bjaVar.setTag(z ? 1 : null);
        dja djaVar = this.j1;
        if (djaVar.getEditText().isFocused()) {
            ol.u1(djaVar.getEditText());
        }
        djaVar.m(true);
        FrameLayout frameLayout = this.T1;
        bja bjaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            bjaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            bjaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = jnc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = jnc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bjaVar, (Property<bja, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, (Property<bja, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, (Property<bja, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, (Property<bja, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = ol.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new ija(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        ol.B3(i, view, null);
        vx0.E.a();
        String r = j >= 0 ? lhc.r(yg7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean L3 = yg7.s1(this.a).L3();
        rtb rtbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (L3 ? new b41(frameLayout, rtbVar).Q(R.raw.star_premium_2, 36, ol.T2(of6.a0(null, null, 2131743401, r))) : new b41(frameLayout, rtbVar).K(R.raw.star_premium_2, ol.T2(of6.a0(null, null, 2131743401, r)), of6.M0(2131743400, null), new tia(this, b))).j();
    }

    public final void O0() {
        hb hbVar;
        bja bjaVar = this.i1;
        if (bjaVar == null) {
            return;
        }
        dja djaVar = this.j1;
        if (djaVar == null || !djaVar.o()) {
            kja kjaVar = this.u2;
            if (kjaVar != null && (hbVar = kjaVar.I) != null && !hbVar.f) {
                Typeface typeface = ol.a;
            }
        } else {
            djaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + ol.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        bjaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        yia yiaVar = this.w1;
        yia yiaVar2 = this.x1;
        yia yiaVar3 = z ? yiaVar2 : yiaVar;
        if (yiaVar3.getChildCount() > 0) {
            View childAt = yiaVar3.getChildAt(0);
            for (int i = 0; i < yiaVar3.getChildCount(); i++) {
                if (yiaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = yiaVar3.getChildAt(i);
                }
            }
            vb9 vb9Var = (vb9) yiaVar3.H(childAt);
            int top = childAt.getTop() - ol.M(8.0f);
            int i2 = (top <= 0 || vb9Var == null || vb9Var.b() != 0) ? 0 : top;
            if (top < 0 || vb9Var == null || vb9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            lc9 lc9Var = this.v1;
            if (lc9Var.getVisibility() == 0) {
                if (lc9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = lc9Var.getChildAt(0);
                for (int i3 = 0; i3 < lc9Var.getChildCount(); i3++) {
                    if (lc9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = lc9Var.getChildAt(i3);
                    }
                }
                vb9 vb9Var2 = (vb9) lc9Var.H(childAt2);
                int top2 = childAt2.getTop() - ol.M(8.0f);
                int i4 = (top2 <= 0 || vb9Var2 == null || vb9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || vb9Var2 == null || vb9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = ol.V1(lc9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                yiaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                yiaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                lc9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        tra traVar = this.q1;
        if (traVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            traVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        zl6 zl6Var = this.L1;
        if (zl6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        dja djaVar = this.j1;
        if (tag != null && djaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < zl6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) zl6Var.n(i2)).id;
            long M1 = yg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = uh3.j(yg7.s1(this.a).O2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, zl6Var.m());
        boolean z = i != 0;
        bk3 bk3Var = this.k1;
        bk3Var.g(max, z);
        bk3Var.i(size, j, i != 0);
        M0(true);
        djaVar.setPadding(0, 0, Math.max(ol.M(84.0f), bk3Var.l()), 0);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.r;
        if (i == i3) {
            rja rjaVar = this.B1;
            if (rjaVar != null) {
                rjaVar.E();
            }
            ds7.f(this.a).n(this, i3);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        dja djaVar = this.j1;
        if (djaVar != null) {
            ol.u1(djaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        ds7.f(this.a).n(this, ds7.r);
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            x25 x25Var = this.G2;
            if (x25Var != null) {
                x25Var.a(wtb.v0(wtb.d6, this.H0));
            }
            by0 by0Var = this.c;
            if (by0Var != null) {
                boolean z = ol.B(wtb.v0(wtb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    ol.k3(by0Var, z);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        dja djaVar = this.j1;
        if (djaVar == null || !djaVar.e) {
            super.onBackPressed();
        } else {
            djaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        it4 it4Var = this.p2;
        l7 l7Var = it4Var.r;
        l7 l7Var2 = it4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        yia yiaVar = this.w1;
        yia yiaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                ol.U3(yiaVar, false, 0.98f, true, true);
                ol.S3(yiaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                ol.U3(yiaVar, true, 0.98f, true, true);
                ol.S3(yiaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            vja vjaVar = this.D1;
            vjaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((u86) yiaVar2.getLayoutManager()).g1(0, -yiaVar2.getPaddingTop());
                } else {
                    ((u86) yiaVar2.getLayoutManager()).g1(0, this.B2 - yiaVar2.getPaddingTop());
                }
                vjaVar.E(l7Var2.getText().toString());
                return;
            }
            l95 l95Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                l95Var.g1(0, 0);
            } else {
                l95Var.g1(0, 0);
            }
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            View view = null;
            this.t2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof bka) && ((bka) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            mva mvaVar = this.s2;
            if (mvaVar != null) {
                mvaVar.d();
            }
            E0().setVisibility(0);
            it4 it4Var = this.p2;
            it4Var.setVisibility(0);
            l7 l7Var = it4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                ol.F3(l7Var);
            }
            int[] iArr = new int[2];
            mva mvaVar2 = new mva(new on4(1000.0f));
            nva nvaVar = new nva(0.0f);
            bw1 bw1Var = this.W1;
            nvaVar.b((bw1Var == null || !bw1Var.b) ? 800.0f : 10.0f);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            this.s2 = mvaVar2;
            mvaVar2.b(new qia(this, (bka) view, iArr, b));
            this.s2.a(new fx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public yja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public yja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, rtb rtbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, rtbVar);
    }
}
