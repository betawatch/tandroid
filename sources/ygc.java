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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ygc extends zy0 implements kr7 {
    public final byte O1;
    public final zl7 P1;
    public final yl7 Q1;
    public final iv8 R1;
    public final xl7 S1;
    public final qh2 T1;
    public final or0 U1;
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
    public j7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public wh2 k2;
    public final apa l2;
    public int m2;
    public w85 n2;
    public final HashSet o2;
    public ohc p2;

    public ygc(Activity activity, int i, c73 c73Var) {
        super(activity, null, true, false, c73Var);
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
        this.g2 = gl.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        this.l2 = new apa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = etb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        j7a j7aVar = this.f2;
        byte b2 = 1;
        if (j7aVar != null) {
            j7aVar.y = true;
        }
        xl7 xl7Var = new xl7(getContext(), c73Var, b2);
        this.S1 = xl7Var;
        xl7Var.setOnCloseClickListener(new sgc(this, (byte) 10));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.k2 = new wh2(this, (byte) 4);
        yl7 yl7Var = new yl7(this, getContext(), c73Var, (byte) 1);
        this.Q1 = yl7Var;
        cub.h(i2, c73Var, yl7Var);
        yl7Var.setOnSearchTextChange(new tgc(this, b2));
        hashSet.isEmpty();
        yl7Var.b.r(ue6.M0(2131745554, null), false);
        iv8 iv8Var = new iv8((byte) 16, getContext(), this);
        this.R1 = iv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xl7Var, 0, vxe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yl7Var, vxe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(iv8Var, vxe.f(1.0f, -1, 55, i5, 0, i5, 0));
        or0 or0Var = new or0(getContext(), c73Var, (ub9) null);
        this.U1 = or0Var;
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        cub.h(i2, c73Var, or0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = etb.i6;
        rf0 Y = etb.Y(etb.v0(i6, this.H0), 6, 6);
        ytb M = cub.M(i6);
        linearLayout.setBackground(Y);
        cub.j(linearLayout, Y, null, M, c73Var);
        qh2 qh2Var = new qh2(24, c73Var, activity);
        this.T1 = qh2Var;
        qh2Var.b(etb.Fi, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, vxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        cub.X(textView, etb.j5, c73Var);
        et2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 9, 0, 0, 0));
        g4f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wgc
            public final /* synthetic */ ygc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ygc ygcVar = this.b;
                switch (b3) {
                    case 0:
                        ygcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ygcVar.O1;
                        ArrayList arrayList3 = ygcVar.h2;
                        HashSet hashSet2 = ygcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ygcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(ygcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        ohc ohcVar = ygcVar.p2;
                                        if (ohcVar != null) {
                                            qh2 qh2Var2 = ygcVar.T1;
                                            ohcVar.a(Boolean.valueOf(qh2Var2 != null && qh2Var2.a.q), hashSet2);
                                            ygcVar.p2 = null;
                                        }
                                        ygcVar.dismiss();
                                        break;
                                    } else {
                                        List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (rgc.b(j)) {
                                                m00.v(ue6.a0(null, null, 2131743387, bh3.s(j)), new p31(ygcVar.c, ygcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                m05 m05Var = new m05(ygcVar.getContext(), ygcVar.a, j, d, new tgc(ygcVar, b5));
                                                m05Var.V0(false);
                                                m05Var.show();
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
        or0Var.addView(linearLayout, vxe.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        zl7 zl7Var = new zl7(this, getContext(), c73Var, (byte) 1);
        this.P1 = zl7Var;
        or0Var.setAlpha(0.0f);
        or0Var.setVisibility(8);
        zl7Var.setOnClickListener(new View.OnClickListener(this) { // from class: wgc
            public final /* synthetic */ ygc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ygc ygcVar = this.b;
                switch (b32) {
                    case 0:
                        ygcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ygcVar.O1;
                        ArrayList arrayList3 = ygcVar.h2;
                        HashSet hashSet2 = ygcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ygcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(ygcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        ohc ohcVar = ygcVar.p2;
                                        if (ohcVar != null) {
                                            qh2 qh2Var2 = ygcVar.T1;
                                            ohcVar.a(Boolean.valueOf(qh2Var2 != null && qh2Var2.a.q), hashSet2);
                                            ygcVar.p2 = null;
                                        }
                                        ygcVar.dismiss();
                                        break;
                                    } else {
                                        List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (rgc.b(j)) {
                                                m00.v(ue6.a0(null, null, 2131743387, bh3.s(j)), new p31(ygcVar.c, ygcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                m05 m05Var = new m05(ygcVar.getContext(), ygcVar.a, j, d, new tgc(ygcVar, b5));
                                                m05Var.V0(false);
                                                m05Var.show();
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
        or0Var.addView(zl7Var, vxe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(or0Var, vxe.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, vxe.f(300.0f, -1, 87, i8, 0, i8, gl.M(68.0f)));
        j7a j7aVar2 = this.f2;
        ub9 ub9Var = this.j1;
        j7aVar2.n = arrayList;
        j7aVar2.f = ub9Var;
        int i9 = this.s0;
        ub9Var.setPadding(i9, 0, i9, gl.M(60.0f));
        this.j1.j(new x5b(this, (byte) 7));
        this.j1.setOnItemClickListener(new xgc(this, c73Var, i));
        this.j1.setOnItemLongClickListener(new xgc(this));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new jr(this, (byte) 10));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new sgc(this, (byte) 11), null);
        xl7Var.setText(E0());
        vy0 vy0Var = this.k1;
        if (vy0Var != null) {
            vy0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(nv6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        j7a j7aVar = new j7a(this.H0, getContext(), false);
        this.f2 = j7aVar;
        j7aVar.s = true;
        return j7aVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return ue6.M0(2131749370, null);
            }
            if (b != 2) {
                return b != 4 ? ue6.M0(2131749363, null) : ue6.M0(2131743067, null);
            }
        }
        return ue6.M0(2131749364, null);
    }

    @Override // yx0
    public final void F() {
        super.F();
        gl.r(this.l2);
    }

    @Override // zy0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, gl.m - gl.M(8.0f)) + gl.M(8.0f);
        xl7 xl7Var = this.S1;
        xl7Var.setTranslationY(max);
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.Q1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight())) - gl.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            gl.e3(new sgc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            gl.e3(new sgc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        gl.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ugc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ugc] */
    public final i7a V0(i7a i7aVar) {
        TLRPC.User user = i7aVar.c;
        if (this.O1 != 4) {
            i7aVar.m = new hnb(this, user, (byte) 12);
            return i7aVar;
        }
        if (user == null) {
            return i7aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ugc
            public final /* synthetic */ ygc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                ygc ygcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = ygcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        ohc ohcVar = ygcVar.p2;
                        if (ohcVar != null) {
                            ohcVar.a(Boolean.FALSE, hashSet);
                            ygcVar.p2 = null;
                        }
                        ygcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ygcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        ohc ohcVar2 = ygcVar.p2;
                        if (ohcVar2 != null) {
                            ohcVar2.a(Boolean.TRUE, hashSet2);
                            ygcVar.p2 = null;
                        }
                        ygcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ugc
            public final /* synthetic */ ygc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                ygc ygcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = ygcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        ohc ohcVar = ygcVar.p2;
                        if (ohcVar != null) {
                            ohcVar.a(Boolean.FALSE, hashSet);
                            ygcVar.p2 = null;
                        }
                        ygcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ygcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        ohc ohcVar2 = ygcVar.p2;
                        if (ohcVar2 != null) {
                            ohcVar2.a(Boolean.TRUE, hashSet2);
                            ygcVar.p2 = null;
                        }
                        ygcVar.dismiss();
                        break;
                }
            }
        };
        i7aVar.n = r2;
        i7aVar.o = r3;
        return i7aVar;
    }

    @Override // yx0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (fg7.s1(this.a).l4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pw2.r(this.a).f0);
            this.b2.putAll(pw2.r(this.a).h0);
            this.c2.addAll(pw2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? ue6.H(',', "UserSelectorLimit", W0()) : ue6.M0(2131753257, null);
        atb atbVar = this.H0;
        px0 px0Var = this.c;
        new p31(px0Var, atbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            px0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zl7 zl7Var = this.P1;
        zl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131752596, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749442, "GiftPremiumProceedBtn"));
        } else if (ue6.a0) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        zl7Var.setEnabled(hashSet.size() > 0);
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
        i7a i7aVar;
        int size;
        int i;
        int i2;
        int i3;
        j7a j7aVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = fg7.s1(this.a).Y1(dgc.h(this.a).e());
            if (Y1 == null) {
                fg7.s1(this.a).f3(dgc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = gl.M(50.0f);
                String M0 = ue6.M0(2131749339, null);
                i7a i7aVar2 = new i7a(9, false);
                i7aVar2.h = (byte) 1;
                i7aVar2.i = R.drawable.menu_birthday;
                i7aVar2.f = M0;
                arrayList2.add(i7aVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = ue6.M0(2131743062, null);
                i7a i7aVar3 = new i7a(9, false);
                i7aVar3.h = (byte) 3;
                i7aVar3.i = R.drawable.msg2_link2;
                i7aVar3.f = M02;
                arrayList2.add(i7aVar3);
            }
            if ((b == 0 || b == 2) && (f = dgc.h(this.a).f()) != null) {
                arrayList2.add(i7a.b(ue6.M0(2131750050, null)));
                i7a c = i7a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = ue6.M0(2131750051, null);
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
                    fg7 s1 = fg7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !rgc.C(j2) && !rgc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += gl.M(56.0f);
                            i7a c2 = i7a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += gl.M(32.0f);
                    i7aVar = i7a.b(ue6.M0(2131749453, null));
                    arrayList2.add(i7aVar);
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
                            long e = dgc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = fg7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!rgc.C(X12.id)) {
                                        int M2 = gl.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        i7a c3 = i7a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            M = gl.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            i7a i7aVar4 = new i7a(7, false);
                            i7aVar4.f = upperCase;
                            arrayList2.add(i7aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (i7aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = ue6.M0(2131751414, null);
                        hnb hnbVar = new hnb(this, arrayList3, (byte) 11);
                        i7aVar.g = M03;
                        i7aVar.l = hnbVar;
                    }
                    i2 = M;
                }
            }
            i7aVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (i7aVar != null) {
                String M032 = ue6.M0(2131751414, null);
                hnb hnbVar2 = new hnb(this, arrayList3, (byte) 11);
                i7aVar.g = M032;
                i7aVar.l = hnbVar2;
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
                    if (!user.bot && !rgc.C(user.id)) {
                        long j4 = user.id;
                        i2 += gl.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            i7a c4 = i7a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new i7a(5, false));
            i2 += gl.M(150.0f);
        }
        int max = Math.max(0, ((int) (gl.q.y * 0.6f)) - i2);
        i7a i7aVar5 = new i7a(-1, false);
        i7aVar5.k = max;
        arrayList2.add(i7aVar5);
        if (!z2 || (j7aVar = this.f2) == null) {
            return;
        }
        if (z) {
            j7aVar.E(arrayList, arrayList2);
        } else {
            j7aVar.f();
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
            ub9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof a8a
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
            i7a r3 = (i7a) r3
            a8a r4 = (a8a) r4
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
            j7a r11 = r9.f2
            r11.l(r0, r2)
            j7a r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.l(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ygc.b1(boolean, boolean):void");
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T2) {
            dismiss();
            return;
        }
        if (i == or7.N) {
            gl.d3(new sgc(this, (byte) 0));
        } else if (i == or7.S0) {
            gl.d3(new sgc(this, (byte) 7));
        } else if (i == or7.E0) {
            gl.d3(new sgc(this, (byte) 9));
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        gl.u1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        ub9 ub9Var = this.j1;
        if (ub9Var != null) {
            for (int i = 0; i < ub9Var.getChildCount(); i++) {
                try {
                    ub9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.T2);
        or7.f(this.a).b(this, or7.E0);
        or7.f(this.a).b(this, or7.N);
        or7.f(this.a).b(this, or7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.T2);
        or7.f(this.a).n(this, or7.E0);
        or7.f(this.a).n(this, or7.N);
        or7.f(this.a).n(this, or7.S0);
    }
}
