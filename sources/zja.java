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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class zja extends ky0 implements as7 {
    public static final /* synthetic */ int P2 = 0;
    public final lg4 A1;
    public m8 A2;
    public final sja B1;
    public int B2;
    public final xja C1;
    public boolean C2;
    public final wja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final us3 F2;
    public final byte G1;
    public final y25 G2;
    public final t8b H1;
    public final im0 H2;
    public final Drawable I1;
    public final im0 I2;
    public final View[] J1;
    public final im0 J2;
    public final AnimatorSet[] K1;
    public final js0 K2;
    public final am6 L1;
    public final gm0 L2;
    public final HashMap M1;
    public final om0 M2;
    public final nja N1;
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
    public final cja i1;
    public boolean i2;
    public final eja j1;
    public pja j2;
    public final bk3 k1;
    public float k2;
    public final cja l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final yv8 o1;
    public final qb9 o2;
    public final FrameLayout p1;
    public final jt4 p2;
    public final ura q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public nva s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final lja u2;
    public final mc9 v1;
    public ArrayList v2;
    public final zia w1;
    public TL_stories.StoryItem w2;
    public final zia x1;
    public fu5 x2;
    public final m95 y1;
    public int y2;
    public final m95 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zja(Context context, bw1 bw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, stb stbVar) {
        super(1, stbVar, context, true);
        byte b;
        int i;
        float f;
        zia ziaVar;
        zia ziaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new am6();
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
        this.x2 = fu5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        ol.T(getWindow());
        y25 d = this.V0.d(new tia(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !mka.f()) {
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
            b35 b35Var = new b35(d);
            b35Var.f = d;
            b35Var.d = us3Var;
            b35Var.e = -2;
            b35 b35Var2 = new b35(d);
            b35Var2.f = d;
            b35Var2.d = us3Var;
            b35Var2.e = -3;
            im0 im0Var2 = new im0(b35Var, b35Var, b35Var);
            this.H2 = im0Var2;
            im0Var2.k = true;
            int M = gc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
            im0Var2.d = M;
            im0Var2.e = M;
            im0Var2.j = this.V0;
            im0 im0Var3 = new im0(b35Var2, b35Var2, b35Var2);
            this.I2 = im0Var3;
            im0Var3.k = true;
            int M2 = ol.M(48.0f);
            im0Var3.d = M2;
            im0Var3.e = M2;
            e25 e25Var = this.V0;
            im0Var3.j = e25Var;
            im0 im0Var4 = new im0(d, d, d);
            this.J2 = im0Var4;
            im0Var4.j = e25Var;
        }
        this.H0 = stbVar;
        this.Q1 = z4;
        this.X1 = ol.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new v73(b6);
        }
        d.a(xtb.v0(xtb.d6, this.H0));
        this.W1 = bw1Var;
        Drawable e = z00.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = xtb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(xtb.v0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            t87 t87Var = (t87) arrayList.get(0);
            String q = uh3.q(zg7.s1(this.a).b2(t87.B0(t87Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                ny6.u(sb, zg7.s1(this.a).N2, "/", q, "/");
                sb.append(t87Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && t87Var.z2()) {
                    strArr2[0] = z00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new wja(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new fu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                t87 t87Var2 = (t87) this.E1.get(i6);
                if (t87Var2.C4()) {
                    this.G1 = (byte) 3;
                } else if (t87Var2.S3()) {
                    byte b7 = t87Var2.Y3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((t87) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = zg7.s1(this.a).h1(((t87) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new rp7(this, context, (byte) 27));
        }
        lja ljaVar = new lja(this, context);
        this.u2 = ljaVar;
        this.b = ljaVar;
        ljaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new mja(this));
        if (this.Y1 && this.f2[1] != null) {
            nja njaVar = new nja(this, context);
            this.N1 = njaVar;
            frameLayout.addView(njaVar, tye.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        jt4 jt4Var = new jt4(context, this.H0);
        this.p2 = jt4Var;
        fja fjaVar = new fja(this, b2);
        l7 l7Var = jt4Var.r;
        l7Var.addTextChangedListener(fjaVar);
        l7Var.setHint(pf6.M0(2131745155, null));
        byte b8 = 24;
        l7Var.setOnEditorActionListener(new j(this, b8));
        jt4Var.setCloseButtonOnClickListener(new uia(this, b4));
        frameLayout.addView(jt4Var, tye.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = xtb.j5;
        vub.l(aVar, 5, i8, this.H0);
        vub.l(aVar, 6, xtb.q5, this.H0);
        vub.l(aVar, 1, xtb.z6, null);
        vub.l(aVar, 3, xtb.u8, null);
        aVar.setActionBarMenuOnItemClick(new bt8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, tye.e(-1, 58, 83));
        mc9 mc9Var = new mc9(context, this.H0);
        this.v1 = mc9Var;
        m95 m95Var = new m95(4);
        this.z1 = m95Var;
        mc9Var.setLayoutManager(m95Var);
        m95Var.O = new aja(this, b3);
        mc9Var.setOnScrollListener(new bja(this, b3));
        xja xjaVar = new xja(this, context);
        this.C1 = xjaVar;
        mc9Var.setAdapter(xjaVar);
        int i9 = xtb.A5;
        vub.l(mc9Var, 21, i9, this.H0);
        mc9Var.setVerticalScrollBarEnabled(false);
        mc9Var.setHorizontalScrollBarEnabled(false);
        mc9Var.setOverScrollMode(2);
        mc9Var.setSelectorDrawableColor(0);
        mc9Var.setItemSelectorColorProvider(new dx9(b8));
        mc9Var.setPadding(0, 0, 0, ol.M(48.0f));
        mc9Var.setClipToPadding(false);
        byte b9 = 11;
        mc9Var.i(new bs1(b9));
        mc9Var.setOnItemClickListener(new ac9(this) { // from class: via
            public final /* synthetic */ zja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ac9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                zja zjaVar = this.b;
                switch (b10) {
                    case 0:
                        jt4 jt4Var2 = zjaVar.p2;
                        HashMap hashMap = zjaVar.M1;
                        am6 am6Var = zjaVar.L1;
                        sja sjaVar = zjaVar.B1;
                        xja xjaVar2 = zjaVar.C1;
                        if (xjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = zjaVar.t2;
                            if (dialog3 != null) {
                                am6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar.e.f(dialog3.id)) == null) {
                                        sjaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = sjaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    sjaVar.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < zjaVar.E0().getChildCount(); i11++) {
                                    View childAt = zjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof cka) {
                                        cka ckaVar = (cka) childAt;
                                        if (ckaVar.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar.d(null, false, true);
                                            ckaVar.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = xjaVar2.E(i10);
                            if (E != null && (dialog = zjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = zg7.s1(zjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = zjaVar.t2;
                                am6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar.e.f(dialog4.id)) == null) {
                                        sjaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = sjaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    sjaVar.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < zjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = zjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof cka) {
                                        cka ckaVar2 = (cka) childAt2;
                                        if (ckaVar2.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar2.d(E, A2, true);
                                            ckaVar2.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = zjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                zjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            wja wjaVar = zjaVar.D1;
                            zja zjaVar2 = wjaVar.L;
                            int i14 = wjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = wjaVar.d.size();
                                    ArrayList arrayList5 = wjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((oja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = wjaVar.e.d;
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
                                    zjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < zjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) zjaVar2.v2.get(i16)).a;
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
        mc9Var.setVisibility(8);
        this.b.addView(mc9Var, tye.e(-1, -1, 51));
        zia ziaVar3 = new zia(this, context, this.H0, b4);
        this.w1 = ziaVar3;
        ziaVar3.setSelectorDrawableColor(0);
        ziaVar3.setItemSelectorColorProvider(new dx9(b8));
        ziaVar3.setPadding(0, 0, 0, ol.M(48.0f));
        ziaVar3.setClipToPadding(false);
        getContext();
        m95 m95Var2 = new m95(4);
        this.y1 = m95Var2;
        ziaVar3.setLayoutManager(m95Var2);
        this.K2 = new js0(this, b9);
        m95Var2.O = new aja(this, b4);
        ziaVar3.setHorizontalScrollBarEnabled(false);
        ziaVar3.setVerticalScrollBarEnabled(false);
        ziaVar3.setOverScrollMode(2);
        ziaVar3.i(new bs1(b));
        this.b.addView(ziaVar3, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        sja sjaVar = new sja(this, context);
        this.B1 = sjaVar;
        ziaVar3.setAdapter(sjaVar);
        vub.l(ziaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        ziaVar3.setOnItemClickListener(new ac9(this) { // from class: via
            public final /* synthetic */ zja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ac9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                zja zjaVar = this.b;
                switch (b102) {
                    case 0:
                        jt4 jt4Var2 = zjaVar.p2;
                        HashMap hashMap = zjaVar.M1;
                        am6 am6Var = zjaVar.L1;
                        sja sjaVar2 = zjaVar.B1;
                        xja xjaVar2 = zjaVar.C1;
                        if (xjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = zjaVar.t2;
                            if (dialog3 != null) {
                                am6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar2.e.f(dialog3.id)) == null) {
                                        sjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = sjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    sjaVar2.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < zjaVar.E0().getChildCount(); i11++) {
                                    View childAt = zjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof cka) {
                                        cka ckaVar = (cka) childAt;
                                        if (ckaVar.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar.d(null, false, true);
                                            ckaVar.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = xjaVar2.E(i10);
                            if (E != null && (dialog = zjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = zg7.s1(zjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = zjaVar.t2;
                                am6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar2.e.f(dialog4.id)) == null) {
                                        sjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = sjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    sjaVar2.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < zjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = zjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof cka) {
                                        cka ckaVar2 = (cka) childAt2;
                                        if (ckaVar2.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar2.d(E, A2, true);
                                            ckaVar2.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = zjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                zjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            wja wjaVar = zjaVar.D1;
                            zja zjaVar2 = wjaVar.L;
                            int i14 = wjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = wjaVar.d.size();
                                    ArrayList arrayList5 = wjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((oja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = wjaVar.e.d;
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
                                    zjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < zjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) zjaVar2.v2.get(i16)).a;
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
        ziaVar3.setOnScrollListener(new bja(this, b4));
        this.V0.b(ziaVar3);
        zia ziaVar4 = new zia(this, context, this.H0, b10);
        this.x1 = ziaVar4;
        ziaVar4.setItemSelectorColorProvider(new dx9(b8));
        ziaVar4.setSelectorDrawableColor(0);
        ziaVar4.setPadding(0, 0, 0, ol.M(48.0f));
        ziaVar4.setClipToPadding(false);
        getContext();
        lg4 lg4Var = new lg4(4, 0, ziaVar4);
        this.A1 = lg4Var;
        ziaVar4.setLayoutManager(lg4Var);
        byte b11 = 1;
        lg4Var.O = new aja(this, b11);
        ziaVar4.setOnItemClickListener(new ac9(this) { // from class: via
            public final /* synthetic */ zja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ac9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                zja zjaVar = this.b;
                switch (b102) {
                    case 0:
                        jt4 jt4Var2 = zjaVar.p2;
                        HashMap hashMap = zjaVar.M1;
                        am6 am6Var = zjaVar.L1;
                        sja sjaVar2 = zjaVar.B1;
                        xja xjaVar2 = zjaVar.C1;
                        if (xjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = zjaVar.t2;
                            if (dialog3 != null) {
                                am6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar2.e.f(dialog3.id)) == null) {
                                        sjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = sjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    sjaVar2.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < zjaVar.E0().getChildCount(); i11++) {
                                    View childAt = zjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof cka) {
                                        cka ckaVar = (cka) childAt;
                                        if (ckaVar.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar.d(null, false, true);
                                            ckaVar.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = xjaVar2.E(i10);
                            if (E != null && (dialog = zjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean A2 = zg7.s1(zjaVar.a).A2(j);
                                TLRPC.Dialog dialog4 = zjaVar.t2;
                                am6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                zjaVar.R0(2);
                                if (zjaVar.C2 || zjaVar.D2) {
                                    if (((TLRPC.Dialog) sjaVar2.e.f(dialog4.id)) == null) {
                                        sjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = sjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    sjaVar2.f();
                                    zjaVar.r2 = false;
                                    jt4Var2.r.setText("");
                                    zjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < zjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = zjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof cka) {
                                        cka ckaVar2 = (cka) childAt2;
                                        if (ckaVar2.getCurrentDialog() == zjaVar.t2.id) {
                                            ckaVar2.d(E, A2, true);
                                            ckaVar2.b(true, true);
                                        }
                                    }
                                }
                                zjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = zjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                zjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            wja wjaVar = zjaVar.D1;
                            zja zjaVar2 = wjaVar.L;
                            int i14 = wjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = wjaVar.d.size();
                                    ArrayList arrayList5 = wjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((oja) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = wjaVar.e.d;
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
                                    zjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < zjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) zjaVar2.v2.get(i16)).a;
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
        ziaVar4.setHasFixedSize(true);
        ziaVar4.setItemAnimator(null);
        ziaVar4.setHorizontalScrollBarEnabled(false);
        ziaVar4.setVerticalScrollBarEnabled(false);
        ziaVar4.setOnScrollListener(new bja(this, b11));
        ziaVar4.i(new bs1((byte) 13));
        ziaVar4.setAdapter(this.D1);
        vub.l(ziaVar4, 21, i9, this.H0);
        this.o2 = new qb9(ziaVar4, true);
        ln4 ln4Var = new ln4(context, this.H0);
        ln4Var.setViewType(12);
        t8b t8bVar = new t8b(context, ln4Var, 1, this.H0);
        this.H1 = t8bVar;
        t8bVar.addView(ln4Var, 0);
        t8bVar.setAnimateLayoutChange(true);
        t8bVar.e(false, false);
        boolean z5 = this.Y1;
        lva lvaVar = t8bVar.d;
        if (z5) {
            vub.X(lvaVar, xtb.eh, this.H0);
        }
        lvaVar.setText(pf6.M0(2131747885, null));
        ziaVar4.setEmptyView(t8bVar);
        ziaVar4.setHideIfEmpty(false);
        ziaVar4.X1 = true;
        ziaVar4.Y1 = false;
        this.b.addView(t8bVar, tye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(ziaVar4, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        yv8 yv8Var = new yv8((byte) 5, context, this);
        this.o1 = yv8Var;
        this.b.addView(yv8Var, tye.e(-1, es7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = xtb.V5;
        vub.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, tye.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : es7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ol.f1(), 83);
        layoutParams2.bottomMargin = ol.M(48.0f);
        this.J1[1] = new View(context);
        vub.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, tye.d(-1, -1.0f, es7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, tye.e(-1, -1, es7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                e5f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new sia(this, (byte) 4));
                ura uraVar = new ura(context);
                this.q1 = uraVar;
                uraVar.setTextSize(15);
                vub.W(uraVar, xtb.Kl, this.H0);
                uraVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(uraVar, tye.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                vub.X(textView, xtb.G6, this.H0);
                textView.setText(pf6.M0(2131751724, null).toUpperCase());
                textView.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
                textView.setTypeface(ol.o());
                textView.setGravity(17);
                int i11 = xtb.i6;
                eg0 Y = xtb.Y(xtb.v0(i11, this.H0), 4, 4);
                rub M3 = vub.M(i11);
                stb stbVar2 = this.H0;
                textView.setBackground(Y);
                ziaVar2 = ziaVar4;
                vub.j(textView, Y, null, M3, stbVar2);
                linearLayout3.addView(textView, tye.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new sia(this, (byte) 5));
                e5f.a(textView);
                this.b.addView(frameLayout2, tye.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((t87) this.E1.get(0)).k != null && ((t87) this.E1.get(0)).k.forwards > 0) {
                    final t87 t87Var3 = (t87) this.E1.get(0);
                    if (ne2.N(zg7.s1(this.a).M0(Long.valueOf(-t87.B0(t87Var3.k)))) && !t87.l3(t87Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = dn9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yia
                            public final /* synthetic */ zja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                t87 t87Var4 = t87Var3;
                                zja zjaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = zjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            zjaVar.dismiss();
                                            eVar.presentFragment(new cb7(t87Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = zjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            zjaVar.dismiss();
                                            eVar2.presentFragment(new cb7(t87Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), ol.M(4.0f));
                        eg0 Y2 = xtb.Y(xtb.v0(i11, this.H0), 6, 6);
                        rub M4 = vub.M(i11);
                        stb stbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        vub.j(linearLayout, Y2, null, M4, stbVar3);
                        e5f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = xtb.Ml;
                        vub.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        ziaVar = ziaVar3;
                        linearLayout.addView(imageView, tye.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        vub.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(pf6.E(t87Var3.k.forwards, ','));
                        linearLayout.addView(textView2, tye.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, tye.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, tye.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                ziaVar = ziaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, tye.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                ziaVar = ziaVar3;
                ziaVar2 = ziaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, tye.d(-1, -1.0f, es7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = xtb.i6;
                eg0 Y3 = xtb.Y(xtb.v0(i13, this.H0), 20, 20);
                rub M5 = vub.M(i13);
                stb stbVar4 = this.H0;
                textView3.setBackground(Y3);
                vub.j(textView3, Y3, null, M5, stbVar4);
                vub.X(textView3, this.Y1 ? xtb.gh : xtb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                textView3.setTypeface(ol.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(pf6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(pf6.M0(2131743025, null).toUpperCase());
                }
                textView3.setOnClickListener(new sia(this, (byte) 6));
                frameLayout5.addView(textView3, tye.e(-1, -1, es7.D1));
                this.b.addView(frameLayout4, tye.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((t87) this.E1.get(0)).k != null && ((t87) this.E1.get(0)).k.forwards > 0) {
                    final t87 t87Var4 = (t87) this.E1.get(0);
                    if (ne2.N(zg7.s1(this.a).M0(Long.valueOf(-t87.B0(t87Var4.k)))) && !t87.l3(t87Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        eg0 Y4 = xtb.Y(xtb.v0(this.Y1 ? xtb.Vg : i13, this.H0), 20, 20);
                        rub M6 = vub.M(this.Y1 ? xtb.Vg : i13);
                        stb stbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        vub.j(linearLayout4, Y4, null, M6, stbVar5);
                        frameLayout5.addView(linearLayout4, tye.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: yia
                            public final /* synthetic */ zja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                t87 t87Var42 = t87Var4;
                                zja zjaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = zjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            zjaVar.dismiss();
                                            eVar.presentFragment(new cb7(t87Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = zjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            zjaVar.dismiss();
                                            eVar2.presentFragment(new cb7(t87Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        vub.s(imageView2, this.Y1 ? xtb.gh : xtb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, tye.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(t87Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        vub.X(textView4, this.Y1 ? xtb.gh : xtb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(ol.o());
                        linearLayout4.addView(textView4, tye.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            ziaVar = ziaVar3;
            ziaVar2 = ziaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, tye.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        cja cjaVar = new cja(this, context, (byte) 0);
        this.i1 = cjaVar;
        cjaVar.setWillNotDraw(false);
        cjaVar.setAlpha(0.0f);
        cjaVar.setVisibility(4);
        this.b.addView(cjaVar, tye.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        cjaVar.setOnTouchListener(new d12((byte) 24));
        by0 by0Var = this.c;
        boolean z6 = ol.B(xtb.v0(xtb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        ol.k3(by0Var, z6);
        eja ejaVar = new eja(this, context, ljaVar, this.H0);
        this.j1 = ejaVar;
        ejaVar.K = true;
        if (this.Y1) {
            zv3 editText = ejaVar.getEditText();
            int i14 = xtb.eh;
            editText.setTextColor(xtb.v0(i14, this.H0));
            ejaVar.getEditText().setCursorColor(xtb.v0(i14, this.H0));
        }
        ejaVar.setHint(pf6.M0(2131745177, null));
        ejaVar.v();
        ejaVar.setPadding(0, 0, ol.M(84.0f), 0);
        cjaVar.addView(ejaVar, tye.e(-1, -2, 51));
        cjaVar.setClipChildren(false);
        cjaVar.setClipToPadding(false);
        ejaVar.setClipChildren(false);
        ejaVar.getEditText().addTextChangedListener(new fja(this, (byte) 0));
        cja cjaVar2 = new cja(this, context, (byte) 1);
        this.l1 = cjaVar2;
        cjaVar2.setFocusable(true);
        cjaVar2.setFocusableInTouchMode(true);
        cjaVar2.setVisibility(4);
        cjaVar2.setScaleX(0.2f);
        cjaVar2.setScaleY(0.2f);
        cjaVar2.setAlpha(0.0f);
        this.b.addView(cjaVar2, tye.e(es7.u1, 50, 85));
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
        cjaVar2.addView(bk3Var, tye.g());
        bk3Var.setOnClickListener(new sia(this, (byte) 0));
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
            int i15 = xtb.i6;
            eg0 Y5 = xtb.Y(xtb.v0(i15, this.H0), 6, 6);
            rub M11 = vub.M(i15);
            stb stbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            vub.j(linearLayout5, Y5, null, M11, stbVar6);
            di2 di2Var = new di2(24, this.H0, context);
            this.V1 = di2Var;
            di2Var.b(xtb.h7, xtb.j7, xtb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(false, false);
            di2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(di2Var, tye.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            vub.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(pf6.Z(2131743219, ol.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, tye.t(-2, -2, 16, 9, 0, 0, 0));
            e5f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new sia(this, (byte) 1));
            frameLayout8.addView(linearLayout5, tye.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                vub.h(xtb.d7, this.H0, view2);
                frameLayout8.addView(view2, tye.a(-1.0f, this.Y1 ? 0.66f : 1.0f / ol.p, 55));
            }
            this.b.addView(frameLayout8, tye.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        om0 om0Var = new om0(this.J2.b(yv8Var, null));
        this.M2 = om0Var;
        if (mka.f()) {
            gc6.e(262144);
        }
        om0Var.b(ol.M(72.0f), true);
        gm0 b14 = this.I2.b(this.u2, i0e.f(this.H0));
        this.L2 = b14;
        b14.U = true;
        b14.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        b14.v(ol.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        gm0 b15 = this.H2.b(cjaVar, i0e.f(this.H0));
        this.N2 = b15;
        b15.s(ol.M(22.0f));
        b15.r(ol.M(9.0f));
        cjaVar.setPadding(ol.M(9.0f), ol.M(7.0f), ol.M(9.0f), ol.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            gm0 b16 = this.H2.b(frameLayout9, i0e.f(this.H0));
            b16.r(ol.M(9.0f));
            b16.s(ol.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            gm0 b17 = this.H2.b(frameLayout10, i0e.f(this.H0));
            b17.r(ol.M(9.0f));
            b17.s(ol.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        }
        R0(0);
        rl3.x4(k5.a(this.a));
        if (sjaVar.d.isEmpty()) {
            es7.f(this.a).b(this, es7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        pj7.a0(i16).a.c(new nt(i16, (int) b18, (Object) new gja(this), (byte) 6));
        hw6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new tia(this, b18);
        ol.R3(1.0f, ziaVar, true, false);
        ol.R3(1.0f, ziaVar2, false, false);
        by0 by0Var2 = this.c;
        tia tiaVar = new tia(this, (byte) 1);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(by0Var2, tiaVar);
    }

    public static zja B0(Context context, t87 t87Var, String str, boolean z, String str2) {
        return new zja(context, t87Var != null ? jg4.t(t87Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, stb stbVar) {
        int v0 = xtb.v0(i, stbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            vub.R(childAt, xtb.Y(v0, i4, i3), null, vub.M(i), stbVar);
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
            pja pjaVar = this.j2;
            if ((pjaVar == null || !pjaVar.D()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new l84((byte) 7, z));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final int C0() {
        zia ziaVar = this.w1;
        if (ziaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ziaVar.getChildAt(0);
        wb9 wb9Var = (wb9) ziaVar.H(childAt);
        if (wb9Var == null) {
            return -1000;
        }
        int paddingTop = ziaVar.getPaddingTop();
        if (wb9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        nja njaVar = this.N1;
        if (njaVar != null) {
            str = strArr[njaVar.e ? 1 : 0];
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
                ve4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // ky0
    public void E() {
        super.E();
        eja ejaVar = this.j1;
        if (ejaVar != null) {
            ejaVar.q();
        }
    }

    public final mc9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        mc9 mc9Var = this.v1;
        mc9Var.setPivotX(width);
        mc9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        mc9Var.setScaleX(f3);
        mc9Var.setScaleY(f3);
        mc9Var.setAlpha(f);
        mc9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        jt4 jt4Var = this.p2;
        jt4Var.setPivotX(jt4Var.getWidth() / 2.0f);
        jt4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        jt4Var.setScaleX(f6);
        jt4Var.setScaleY(f6);
        jt4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-ol.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.setAlpha(f);
        mc9Var.getLocationInWindow(iArr);
        float interpolation = j63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof cka) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
            View childAt2 = mc9Var.getChildAt(i2);
            if (childAt2 instanceof ika) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((mc9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new jja(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        vja vjaVar;
        if (dialog instanceof rja) {
            H0(view);
            return;
        }
        if (((view instanceof cka) && ((cka) view).G) || ((view instanceof l09) && ((l09) view).p0)) {
            N0(dialog.id, view);
            return;
        }
        mc9 mc9Var = this.v1;
        if (mc9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = uh3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (ne2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = zg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!ne2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = pf6.M0(2131745311, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M03;
                    if (b == 3) {
                        if (ne2.P(10, M0)) {
                            pdVar.U = pf6.M0(2131751041, null);
                        } else {
                            pdVar.U = pf6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        pdVar.U = pf6.M0(2131752406, null);
                    } else if (this.e2) {
                        pdVar.U = pf6.M0(2131746301, null);
                    } else if (ne2.P(10, M0)) {
                        pdVar.U = pf6.M0(2131751049, null);
                    } else {
                        pdVar.U = pf6.M0(2131751050, null);
                    }
                    op8.y(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (uh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = pf6.M0(2131745311, null);
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.S = M04;
            if (b == 3) {
                pdVar2.U = pf6.M0(2131743729, null);
            } else if (b != 0) {
                pdVar2.U = pf6.M0(2131746890, null);
            } else {
                pdVar2.U = pf6.M0(2131748850, null);
            }
            op8.y(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        am6 am6Var = this.L1;
        if (am6Var.h(j) >= 0) {
            am6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof l09) {
                ((l09) view).x(false, true);
            } else if (view instanceof cka) {
                ((cka) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = zg7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = zg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((mhc.w(X1) && (((l = zg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !zg7.s1(this.a).h4.e(-X1.id))) || (uh3.y(dialog.id) && (ne2.c0(M05) || (ne2.p0(M05) && ne2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - mc9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                hja hjaVar = new hja(this, dialog, atomicReference, view);
                atomicReference.set(new vu8((Object) this, (Object) atomicReference, (Object) hjaVar, (Object) dialog, (byte) 25));
                es7 f = es7.f(this.a);
                int i = es7.t5;
                f.a(hjaVar, i);
                ArrayList l2 = zg7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    hjaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    zg7.s1(i2).h4.o(-dialog.id);
                    ol.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            am6Var.k(dialog.id, dialog);
            if (view instanceof l09) {
                ((l09) view).x(true, true);
            } else if (view instanceof cka) {
                ((cka) view).b(true, true);
            }
            R0(2);
            long j2 = ygc.h(this.a).n;
            if (this.C2) {
                sja sjaVar = this.B1;
                am6 am6Var2 = sjaVar.e;
                ArrayList arrayList = sjaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) am6Var2.f(dialog.id);
                if (dialog2 == null) {
                    sjaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                sjaVar.f();
                this.r2 = false;
                jt4 jt4Var = this.p2;
                jt4Var.r.setText("");
                y0(false);
                ol.u1(jt4Var.r);
            }
        }
        wja wjaVar = this.D1;
        if (wjaVar == null || (vjaVar = wjaVar.I) == null) {
            return;
        }
        vjaVar.m(0, vjaVar.b());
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
            am6 am6Var = this.L1;
            int m = am6Var.m();
            cja cjaVar = this.i1;
            eja ejaVar = this.j1;
            if (i3 >= m) {
                Editable text = ejaVar.getText();
                gw3 gw3Var = ejaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = hw6.d0(this.a).Y(charSequenceArr, true, true);
                di2 di2Var = this.V1;
                int i4 = (di2Var == null || !di2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < am6Var.m()) {
                        long j = am6Var.j(i2);
                        long M1 = zg7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = uh3.j(zg7.s1(this.a).O2(j));
                        }
                        if (cjaVar.getTag() != null && gw3Var.length() > 0 && M1 > 0) {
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
                    nja njaVar = this.N1;
                    ?? r9 = njaVar != null ? njaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < am6Var.m()) {
                            long j2 = am6Var.j(i5);
                            long M12 = zg7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = uh3.j(zg7.s1(this.a).O2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && cjaVar.getTag() != null && gw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < am6Var.m(); i9++) {
                                long j3 = am6Var.j(i9);
                                long M13 = zg7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = uh3.j(zg7.s1(this.a).O2(j3));
                                }
                                if (cjaVar.getTag() != null && gw3Var.length() > 0 && M13 > 0) {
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
                qj.Z(this.a, arrayList, i, new qic() { // from class: xia
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [stb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // qic
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        t87 t87Var;
                        eja ejaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        t87 t87Var2;
                        bda b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        t87 t87Var3;
                        t87 t87Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        zja zjaVar = zja.this;
                        String[] strArr2 = zjaVar.F1;
                        cja cjaVar2 = zjaVar.i1;
                        eja ejaVar3 = zjaVar.j1;
                        HashMap hashMap3 = zjaVar.M1;
                        Long l3 = 0L;
                        am6 am6Var2 = zjaVar.L1;
                        ArrayList arrayList4 = zjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= am6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = am6Var2.j(i15);
                                boolean A2 = zg7.s1(zjaVar.a).A2(j7);
                                cja cjaVar3 = cjaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.f(j7));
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
                                    t87Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    t87Var3 = new t87(zjaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (t87Var3 != null) {
                                    t87Var3.p = true;
                                }
                                if (cjaVar3.getTag() == null || ejaVar3.a.length() <= 0) {
                                    t87Var4 = t87Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    t87Var4 = t87Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    bda b2 = bda.b(charSequence == null ? null : charSequence.toString(), j7, t87Var4, t87Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    dda.B(zjaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = dda.B(zjaVar.a).p0(zjaVar.E1, j7, !zjaVar.z2, false, z10, 0, 0, t87Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (am6Var2.m() == 1) {
                                    qj.q0(p0, r11, zjaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                cjaVar2 = cjaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) am6Var2.f(longValue2);
                                am6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!am6Var2.i()) {
                                zjaVar.G0(am6Var2, arrayList2.size(), am6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            nja njaVar2 = zjaVar.N1;
                            ?? r12 = njaVar2 != null ? njaVar2.e : 0;
                            if (zjaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < am6Var2.m()) {
                                    long j8 = am6Var2.j(i17);
                                    boolean A22 = zg7.s1(zjaVar.a).A2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.f(j8));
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
                                        t87Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        t87Var2 = new t87(zjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (zjaVar.w2 != null) {
                                        if (cjaVar2.getTag() != null && ejaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            t87 t87Var5 = t87Var2;
                                            t87Var2 = t87Var5;
                                            dda.B(zjaVar.a).q0(bda.b(charSequenceArr3[0].toString(), j8, null, t87Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = bda.b(null, j8, t87Var2, t87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = zjaVar.w2;
                                    } else if (cjaVar2.getTag() == null || ejaVar3.a.length() <= 0) {
                                        b = bda.b(strArr[r12], j8, t87Var2, t87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = bda.b(charSequence2 == null ? null : charSequence2.toString(), j8, t87Var2, t87Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    dda.B(zjaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < am6Var2.m()) {
                                    long j9 = am6Var2.j(i18);
                                    boolean A23 = zg7.s1(zjaVar.a).A2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.f(j9));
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
                                        t87Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        t87Var = new t87(zjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (cjaVar2.getTag() == null || ejaVar3.a.length() <= 0) {
                                        ejaVar2 = ejaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        bda b3 = bda.b(charSequence3 == null ? null : charSequence3.toString(), j9, t87Var, t87Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            ejaVar2 = ejaVar3;
                                            longValue = 0;
                                        } else {
                                            ejaVar2 = ejaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        dda.B(zjaVar.a).q0(b3);
                                    }
                                    t87 t87Var6 = t87Var;
                                    bda b4 = bda.b(strArr2[r12], j9, t87Var6, t87Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    dda.B(zjaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    ejaVar3 = ejaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                zjaVar.G0(am6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            zjaVar.G0(am6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(am6Var2.n(i11)), !z2);
                        }
                        pja pjaVar = zjaVar.j2;
                        if (pjaVar != null) {
                            pjaVar.u();
                        }
                        zjaVar.dismiss();
                    }
                });
                return;
            }
            if (qj.h(getContext(), this.a, am6Var.j(i3), cjaVar.getTag() != null && ejaVar.a.length() > 0)) {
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
        cja cjaVar = this.i1;
        byte b = 1;
        if (z == (cjaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cjaVar.setTag(z ? 1 : null);
        eja ejaVar = this.j1;
        if (ejaVar.getEditText().isFocused()) {
            ol.u1(ejaVar.getEditText());
        }
        ejaVar.m(true);
        FrameLayout frameLayout = this.T1;
        cja cjaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            cjaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            cjaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = knc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = knc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(cjaVar, (Property<cja, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, (Property<cja, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, (Property<cja, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, (Property<cja, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new jja(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        ol.B3(i, view, null);
        vx0.E.a();
        String r = j >= 0 ? mhc.r(zg7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean L3 = zg7.s1(this.a).L3();
        stb stbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (L3 ? new b41(frameLayout, stbVar).Q(R.raw.star_premium_2, 36, ol.T2(pf6.a0(null, null, 2131743401, r))) : new b41(frameLayout, stbVar).K(R.raw.star_premium_2, ol.T2(pf6.a0(null, null, 2131743401, r)), pf6.M0(2131743400, null), new uia(this, b))).j();
    }

    public final void O0() {
        hb hbVar;
        cja cjaVar = this.i1;
        if (cjaVar == null) {
            return;
        }
        eja ejaVar = this.j1;
        if (ejaVar == null || !ejaVar.o()) {
            lja ljaVar = this.u2;
            if (ljaVar != null && (hbVar = ljaVar.I) != null && !hbVar.f) {
                Typeface typeface = ol.a;
            }
        } else {
            ejaVar.getEmojiPaddingShown();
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
        cjaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        zia ziaVar = this.w1;
        zia ziaVar2 = this.x1;
        zia ziaVar3 = z ? ziaVar2 : ziaVar;
        if (ziaVar3.getChildCount() > 0) {
            View childAt = ziaVar3.getChildAt(0);
            for (int i = 0; i < ziaVar3.getChildCount(); i++) {
                if (ziaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = ziaVar3.getChildAt(i);
                }
            }
            wb9 wb9Var = (wb9) ziaVar3.H(childAt);
            int top = childAt.getTop() - ol.M(8.0f);
            int i2 = (top <= 0 || wb9Var == null || wb9Var.b() != 0) ? 0 : top;
            if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            mc9 mc9Var = this.v1;
            if (mc9Var.getVisibility() == 0) {
                if (mc9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = mc9Var.getChildAt(0);
                for (int i3 = 0; i3 < mc9Var.getChildCount(); i3++) {
                    if (mc9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = mc9Var.getChildAt(i3);
                    }
                }
                wb9 wb9Var2 = (wb9) mc9Var.H(childAt2);
                int top2 = childAt2.getTop() - ol.M(8.0f);
                int i4 = (top2 <= 0 || wb9Var2 == null || wb9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || wb9Var2 == null || wb9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = ol.V1(mc9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                ziaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                ziaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                mc9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        ura uraVar = this.q1;
        if (uraVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            uraVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        am6 am6Var = this.L1;
        if (am6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        eja ejaVar = this.j1;
        if (tag != null && ejaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < am6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) am6Var.n(i2)).id;
            long M1 = zg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = uh3.j(zg7.s1(this.a).O2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, am6Var.m());
        boolean z = i != 0;
        bk3 bk3Var = this.k1;
        bk3Var.g(max, z);
        bk3Var.i(size, j, i != 0);
        M0(true);
        ejaVar.setPadding(0, 0, Math.max(ol.M(84.0f), bk3Var.l()), 0);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.r;
        if (i == i3) {
            sja sjaVar = this.B1;
            if (sjaVar != null) {
                sjaVar.E();
            }
            es7.f(this.a).n(this, i3);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        eja ejaVar = this.j1;
        if (ejaVar != null) {
            ol.u1(ejaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        es7.f(this.a).n(this, es7.r);
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            y25 y25Var = this.G2;
            if (y25Var != null) {
                y25Var.a(xtb.v0(xtb.d6, this.H0));
            }
            by0 by0Var = this.c;
            if (by0Var != null) {
                boolean z = ol.B(xtb.v0(xtb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    ol.k3(by0Var, z);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        eja ejaVar = this.j1;
        if (ejaVar == null || !ejaVar.e) {
            super.onBackPressed();
        } else {
            ejaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        jt4 jt4Var = this.p2;
        l7 l7Var = jt4Var.r;
        l7 l7Var2 = jt4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        zia ziaVar = this.w1;
        zia ziaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                ol.U3(ziaVar, false, 0.98f, true, true);
                ol.S3(ziaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                ol.U3(ziaVar, true, 0.98f, true, true);
                ol.S3(ziaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            wja wjaVar = this.D1;
            wjaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((v86) ziaVar2.getLayoutManager()).g1(0, -ziaVar2.getPaddingTop());
                } else {
                    ((v86) ziaVar2.getLayoutManager()).g1(0, this.B2 - ziaVar2.getPaddingTop());
                }
                wjaVar.E(l7Var2.getText().toString());
                return;
            }
            m95 m95Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                m95Var.g1(0, 0);
            } else {
                m95Var.g1(0, 0);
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
                if ((childAt instanceof cka) && ((cka) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            nva nvaVar = this.s2;
            if (nvaVar != null) {
                nvaVar.d();
            }
            E0().setVisibility(0);
            jt4 jt4Var = this.p2;
            jt4Var.setVisibility(0);
            l7 l7Var = jt4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                ol.F3(l7Var);
            }
            int[] iArr = new int[2];
            nva nvaVar2 = new nva(new pn4(1000.0f));
            ova ovaVar = new ova(0.0f);
            bw1 bw1Var = this.W1;
            ovaVar.b((bw1Var == null || !bw1Var.b) ? 800.0f : 10.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            this.s2 = nvaVar2;
            nvaVar2.b(new ria(this, (cka) view, iArr, b));
            this.s2.a(new fx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public zja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public zja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, stb stbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, stbVar);
    }
}
