// default package

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yjc extends wz0 implements nu7 {
    public final byte O1;
    public final zn7 P1;
    public final yn7 Q1;
    public final ly8 R1;
    public final xn7 S1;
    public final mi2 T1;
    public final ms0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public daa f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public si2 k2;
    public final osa l2;
    public int m2;
    public lb5 n2;
    public final HashSet o2;
    public qkc p2;

    public yjc(Activity activity, int i, d83 d83Var) {
        super(activity, null, true, false, d83Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = am.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        byte b2 = 10;
        this.l2 = new osa(this, (byte) 10);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = jwb.h5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        daa daaVar = this.f2;
        byte b3 = 1;
        if (daaVar != null) {
            daaVar.y = true;
        }
        xn7 xn7Var = new xn7(getContext(), d83Var, b3);
        this.S1 = xn7Var;
        xn7Var.setOnCloseClickListener(new sjc(this, b2));
        xn7Var.setText(E0());
        xn7Var.setCloseImageVisible(false);
        xn7Var.f.c(false, 0.0f);
        this.k2 = new si2(this, (byte) 4);
        yn7 yn7Var = new yn7(this, getContext(), d83Var, (byte) 1);
        this.Q1 = yn7Var;
        hxb.h(i2, d83Var, yn7Var);
        yn7Var.setOnSearchTextChange(new tjc(this, b3));
        hashSet.isEmpty();
        yn7Var.b.s(jh6.M0(2131745492, null), false);
        ly8 ly8Var = new ly8((byte) 16, getContext(), this);
        this.R1 = ly8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xn7Var, 0, b1f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yn7Var, b1f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(ly8Var, b1f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), d83Var, (ye9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(am.M(10.0f), am.M(10.0f), am.M(10.0f), am.M(10.0f));
        hxb.h(i2, d83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i6, this.H0), 6, 6);
        dxb M = hxb.M(i6);
        linearLayout.setBackground(Y);
        hxb.j(linearLayout, Y, null, M, d83Var);
        mi2 mi2Var = new mi2(24, d83Var, activity);
        this.T1 = mi2Var;
        mi2Var.b(jwb.Di, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        hxb.X(textView, jwb.j5, d83Var);
        ku2.q(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        n7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wjc
            public final /* synthetic */ yjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                yjc yjcVar = this.b;
                switch (b4) {
                    case 0:
                        yjcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = yjcVar.O1;
                        ArrayList arrayList3 = yjcVar.h2;
                        HashSet hashSet2 = yjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : yjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                am.w1(yjcVar.Q1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        qkc qkcVar = yjcVar.p2;
                                        if (qkcVar != null) {
                                            mi2 mi2Var2 = yjcVar.T1;
                                            qkcVar.a(Boolean.valueOf(mi2Var2 != null && mi2Var2.a.q), hashSet2);
                                            yjcVar.p2 = null;
                                        }
                                        yjcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (rjc.b(j)) {
                                                j10.v(jh6.a0(null, null, 2131743316, fi3.s(j)), new m41(yjcVar.c, yjcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a35 a35Var = new a35(yjcVar.getContext(), yjcVar.a, j, d, new tjc(yjcVar, b6));
                                                a35Var.V0(false);
                                                a35Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ms0Var.addView(linearLayout, b1f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b4 = 1;
        zn7 zn7Var = new zn7(this, getContext(), d83Var, (byte) 1);
        this.P1 = zn7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        zn7Var.setOnClickListener(new View.OnClickListener(this) { // from class: wjc
            public final /* synthetic */ yjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                yjc yjcVar = this.b;
                switch (b42) {
                    case 0:
                        yjcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = yjcVar.O1;
                        ArrayList arrayList3 = yjcVar.h2;
                        HashSet hashSet2 = yjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : yjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                am.w1(yjcVar.Q1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        qkc qkcVar = yjcVar.p2;
                                        if (qkcVar != null) {
                                            mi2 mi2Var2 = yjcVar.T1;
                                            qkcVar.a(Boolean.valueOf(mi2Var2 != null && mi2Var2.a.q), hashSet2);
                                            yjcVar.p2 = null;
                                        }
                                        yjcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (rjc.b(j)) {
                                                j10.v(jh6.a0(null, null, 2131743316, fi3.s(j)), new m41(yjcVar.c, yjcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a35 a35Var = new a35(yjcVar.getContext(), yjcVar.a, j, d, new tjc(yjcVar, b6));
                                                a35Var.V0(false);
                                                a35Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ms0Var.addView(zn7Var, b1f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, b1f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, b1f.f(300.0f, -1, 87, i8, 0, i8, am.M(68.0f)));
        daa daaVar2 = this.f2;
        ye9 ye9Var = this.j1;
        daaVar2.n = arrayList;
        daaVar2.f = ye9Var;
        int i9 = this.s0;
        ye9Var.setPadding(i9, 0, i9, am.M(60.0f));
        this.j1.j(new y6b(this, (byte) 9));
        this.j1.setOnItemClickListener(new xjc(this, d83Var, i));
        this.j1.setOnItemLongClickListener(new xjc(this));
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.j1.setItemAnimator(he3Var);
        this.j1.i(new js(this, (byte) 10));
        yn7Var.setText("");
        yn7Var.d.b(false);
        yn7Var.b(false, hashSet, new sjc(this, (byte) 11), null);
        xn7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(rx6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        daa daaVar = new daa(this.H0, getContext(), false);
        this.f2 = daaVar;
        daaVar.s = true;
        return daaVar;
    }

    @Override // vy0
    public final void E() {
        super.E();
        am.r(this.l2);
    }

    @Override // wz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return jh6.M0(2131749354, null);
            }
            if (b != 2) {
                return b != 4 ? jh6.M0(2131749347, null) : jh6.M0(2131742996, null);
            }
        }
        return jh6.M0(2131749348, null);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, am.m - am.M(8.0f)) + am.M(8.0f);
        xn7 xn7Var = this.S1;
        xn7Var.setTranslationY(max);
        float translationY = xn7Var.getTranslationY() + xn7Var.getMeasuredHeight();
        yn7 yn7Var = this.Q1;
        yn7Var.setTranslationY(translationY);
        float translationY2 = yn7Var.getTranslationY() + yn7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (yn7Var.getMeasuredHeight() + xn7Var.getMeasuredHeight())) - am.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            am.g3(new sjc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            am.g3(new sjc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        am.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ujc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ujc] */
    public final caa V0(caa caaVar) {
        TLRPC.User user = caaVar.c;
        if (this.O1 != 4) {
            caaVar.m = new tib(this, user, (byte) 14);
            return caaVar;
        }
        if (user == null) {
            return caaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ujc
            public final /* synthetic */ yjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                yjc yjcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = yjcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        qkc qkcVar = yjcVar.p2;
                        if (qkcVar != null) {
                            qkcVar.a(Boolean.FALSE, hashSet);
                            yjcVar.p2 = null;
                        }
                        yjcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = yjcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        qkc qkcVar2 = yjcVar.p2;
                        if (qkcVar2 != null) {
                            qkcVar2.a(Boolean.TRUE, hashSet2);
                            yjcVar.p2 = null;
                        }
                        yjcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ujc
            public final /* synthetic */ yjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                yjc yjcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = yjcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        qkc qkcVar = yjcVar.p2;
                        if (qkcVar != null) {
                            qkcVar.a(Boolean.FALSE, hashSet);
                            yjcVar.p2 = null;
                        }
                        yjcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = yjcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        qkc qkcVar2 = yjcVar.p2;
                        if (qkcVar2 != null) {
                            qkcVar2.a(Boolean.TRUE, hashSet2);
                            yjcVar.p2 = null;
                        }
                        yjcVar.dismiss();
                        break;
                }
            }
        };
        caaVar.n = r2;
        caaVar.o = r3;
        return caaVar;
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (li7.s1(this.a).n4.G3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(px2.r(this.a).f0);
            this.b2.putAll(px2.r(this.a).h0);
            this.c2.addAll(px2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? jh6.H(',', "UserSelectorLimit", W0()) : jh6.M0(2131753259, null);
        ewb ewbVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, ewbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zn7 zn7Var = this.P1;
        zn7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131752598, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131749426, "GiftPremiumProceedBtn"));
        } else if (jh6.a0) {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131749439, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131749439, "GiftPremiumChooseRecipientsBtn"));
        }
        zn7Var.c(hashSet.size(), true);
        zn7Var.i(spannableStringBuilder, z, false);
        zn7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z, boolean z2) {
        int M;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        caa caaVar;
        int size;
        int i;
        int i2;
        int i3;
        daa daaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = li7.s1(this.a).Y1(djc.h(this.a).e());
            if (Y1 == null) {
                li7.s1(this.a).f3(djc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = am.M(50.0f);
                String M0 = jh6.M0(2131749323, null);
                caa caaVar2 = new caa(9, false);
                caaVar2.h = (byte) 1;
                caaVar2.i = R.drawable.menu_birthday;
                caaVar2.f = M0;
                arrayList2.add(caaVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = jh6.M0(2131742991, null);
                caa caaVar3 = new caa(9, false);
                caaVar3.h = (byte) 3;
                caaVar3.i = R.drawable.msg2_link2;
                caaVar3.f = M02;
                arrayList2.add(caaVar3);
            }
            if ((b == 0 || b == 2) && (f = djc.h(this.a).f()) != null) {
                arrayList2.add(caa.b(jh6.M0(2131750052, null)));
                caa c = caa.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = jh6.M0(2131750053, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Z1;
            if (arrayList4.isEmpty()) {
                f2 = 56.0f;
                f3 = 32.0f;
                j = 0;
            } else {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                f2 = 56.0f;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    li7 s1 = li7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !rjc.C(j2) && !rjc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += am.M(56.0f);
                            caa c2 = caa.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += am.M(32.0f);
                    caaVar = caa.b(jh6.M0(2131749437, null));
                    arrayList2.add(caaVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.c2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (TLRPC.TL_contact tL_contact : (List) this.b2.get(str)) {
                            long e = djc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = li7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!rjc.C(X12.id)) {
                                        int M2 = am.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        caa c3 = caa.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
                                        V0(c3);
                                        arrayList8.add(c3);
                                        arrayList7 = arrayList9;
                                        M = M2;
                                        size = i5;
                                    }
                                }
                            }
                            arrayList7 = arrayList9;
                            M = i3;
                            size = i5;
                        }
                        int i6 = M;
                        ArrayList arrayList10 = arrayList7;
                        int i7 = size;
                        if (arrayList8.isEmpty()) {
                            M = i6;
                        } else {
                            M = am.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            caa caaVar4 = new caa(7, false);
                            caaVar4.f = upperCase;
                            arrayList2.add(caaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (caaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = jh6.M0(2131751416, null);
                        tib tibVar = new tib(this, arrayList3, (byte) 13);
                        caaVar.g = M03;
                        caaVar.l = tibVar;
                    }
                    i2 = M;
                }
            }
            caaVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (caaVar != null) {
                String M032 = jh6.M0(2131751416, null);
                tib tibVar2 = new tib(this, arrayList3, (byte) 13);
                caaVar.g = M032;
                caaVar.l = tibVar2;
            }
            i2 = M;
        } else {
            ArrayList arrayList11 = this.a2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (!user.bot && !rjc.C(user.id)) {
                        long j4 = user.id;
                        i2 += am.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            caa c4 = caa.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new caa(5, false));
            i2 += am.M(150.0f);
        }
        int max = Math.max(0, ((int) (am.q.y * 0.6f)) - i2);
        caa caaVar5 = new caa(-1, false);
        caaVar5.k = max;
        arrayList2.add(caaVar5);
        if (!z2 || (daaVar = this.f2) == null) {
            return;
        }
        if (z) {
            daaVar.E(arrayList, arrayList2);
        } else {
            daaVar.f();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v2 int, still in use, count: 2, list:
          (r5v2 int) from 0x003d: MOVE (r3v7 int) = (r5v2 int) (LINE:62)
          (r5v2 int) from 0x002a: MOVE (r2v4 int) = (r5v2 int) (LINE:43)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public final void b1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.a1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            ye9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof vaa
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.S(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.W1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            caa r3 = (caa) r3
            vaa r4 = (vaa) r4
            boolean r3 = r3.j
            r4.c(r3, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4.i(r10, r3)
            r3 = r5
        L3e:
            int r1 = r1 + 1
            goto L8
        L41:
            if (r10 == 0) goto L52
            daa r11 = r9.f2
            r11.m(r0, r2)
            daa r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yjc.b1(boolean, boolean):void");
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V2) {
            dismiss();
            return;
        }
        if (i == ru7.N) {
            am.f3(new sjc(this, (byte) 0));
        } else if (i == ru7.U0) {
            am.f3(new sjc(this, (byte) 7));
        } else if (i == ru7.G0) {
            am.f3(new sjc(this, (byte) 9));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        am.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        ye9 ye9Var = this.j1;
        if (ye9Var != null) {
            for (int i = 0; i < ye9Var.getChildCount(); i++) {
                try {
                    ye9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.V2);
        ru7.f(this.a).b(this, ru7.G0);
        ru7.f(this.a).b(this, ru7.N);
        ru7.f(this.a).b(this, ru7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.V2);
        ru7.f(this.a).n(this, ru7.G0);
        ru7.f(this.a).n(this, ru7.N);
        ru7.f(this.a).n(this, ru7.U0);
    }
}
