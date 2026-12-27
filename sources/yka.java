// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yka extends e11 {
    public final z71 R1;
    public final xka S1;
    public final mh5 T1;
    public final bla U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final go g2;
    public String h2;
    public ska i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public up0 m2;
    public int n2;
    public xp0 o2;
    public final ak7 p2;

    public yka(e eVar, long j) {
        super(eVar, false);
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = an.M(134.0f);
        this.p2 = new ak7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = kq7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        d93 d93Var = d93.h;
        this.g2 = new go(viewGroup, 0L, 350L, d93Var);
        bla blaVar = new bla(getContext(), this.K0);
        this.U1 = blaVar;
        blaVar.setOnCloseClickListener(new tka(this, (byte) 7));
        blaVar.setText(F0());
        blaVar.setCloseImageVisible(true);
        blaVar.f.c(false, 0.0f);
        xka xkaVar = new xka(this, getContext(), this.K0);
        this.S1 = xkaVar;
        int i = ord.b5;
        qsd.h(i, this.K0, xkaVar);
        xkaVar.setOnSearchTextChange(new vka(this, (byte) 0));
        this.T1 = new mh5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(blaVar, tzg.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(xkaVar, tzg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        vt0 vt0Var = new vt0(getContext(), this.K0, (oo9) null);
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        qsd.h(i, this.K0, vt0Var);
        z71 z71Var = new z71(this.K0, getContext(), true);
        this.R1 = z71Var;
        z71Var.setOnClickListener(new uka(this, (byte) 1));
        vt0Var.addView(z71Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(vt0Var, tzg.f(-2.0f, -1, 87, i4, 0, i4, 0));
        ska skaVar = this.i2;
        oo9 oo9Var = this.m1;
        skaVar.n = arrayList;
        skaVar.f = oo9Var;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(60.0f));
        this.m1.l(new bk7(this, (byte) 23));
        this.m1.setOnItemClickListener(new qha(this, (byte) 2));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93Var);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        this.m1.i(new kt(this, (byte) 13));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!g19.B(tL_help_country)) {
            return false;
        }
        String lowerCase = an.N3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || de9.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = an.N3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || de9.s(" ", str, lowerCase2);
    }

    @Override // d01
    public final void C() {
        super.C();
        an.r(this.p2);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        ska skaVar = new ska(this.K0, getContext(), true);
        this.i2 = skaVar;
        return skaVar;
    }

    @Override // e11
    public final CharSequence F0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : qo6.M0(2131753243, null) : qo6.M0(2131753558, null) : qo6.M0(2131749369, null);
    }

    @Override // e11
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = an.m;
        bla blaVar = this.U1;
        blaVar.setTranslationY(Math.max(i, (((blaVar.getMeasuredHeight() - an.m) - an.M(40.0f)) / 2.0f) + f));
        float translationY = blaVar.getTranslationY() + blaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + blaVar.getMeasuredHeight()) - an.M(16.0f));
        int u0 = ord.u0(ord.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < an.m;
        go goVar = this.g2;
        int Y1 = an.Y1(goVar.e(z), max, 0);
        RectF rectF = an.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, an.M(14.0f) + this.b.getHeight());
        float M = (1.0f - goVar.c) * an.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.S1.setText("");
        an.r(this.p2);
        ArrayList arrayList = this.a2;
        arrayList.clear();
        arrayList.addAll(jq0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new d33(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override // d01
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        TLRPC.Chat chat = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = chat.id;
            wka wkaVar = new wka(this, z, (byte) 0);
            kq7 w1 = kq7.w1(mfe.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
            wyc wycVar = new wyc();
            wycVar.channel = w1.j1(j);
            TLRPC.ChannelParticipantsFilter tL_channelParticipantsRecent = str == null ? new TLRPC.TL_channelParticipantsRecent() : new TLRPC.TL_channelParticipantsSearch();
            wycVar.filter = tL_channelParticipantsRecent;
            if (str == null) {
                str = "";
            }
            tL_channelParticipantsRecent.q = str;
            wycVar.offset = 0;
            wycVar.limit = 50;
            connectionsManager.sendRequest(wycVar, new jn(w1, wkaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            wka wkaVar2 = new wka(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(mfe.w0);
            t2d t2dVar = new t2d();
            t2dVar.lang_code = qo6.D0().B != null ? qo6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(t2dVar, new sg(wkaVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        vka vkaVar = new vka(this, b2);
        kq7 w12 = kq7.w1(mfe.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(mfe.w0);
        o1d o1dVar = new o1d();
        o1dVar.q = str;
        o1dVar.limit = 50;
        connectionsManager3.sendRequest(o1dVar, new zl7((Object) w12, j2, (Object) vkaVar, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(int i, ArrayList arrayList) {
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i == 1) {
            arrayList2.addAll(this.b2);
        } else if (i == 2) {
            arrayList2.addAll(jq0.f(this.k2.id));
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                long j = tLObject instanceof TLRPC.TL_inputPeerChat ? -((TLRPC.TL_inputPeerChat) tLObject).chat_id : 0L;
                if (tLObject instanceof TLRPC.TL_inputPeerChannel) {
                    j = -((TLRPC.TL_inputPeerChannel) tLObject).channel_id;
                }
                if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                }
                if (tLObject instanceof TLRPC.TL_help_country) {
                    j = ((TLRPC.TL_help_country) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        xka xkaVar = this.S1;
        xkaVar.setText("");
        xkaVar.d.b(false);
        xkaVar.b(false, hashSet2, new tka(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b == 1) {
                ArrayList arrayList = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(user);
                        }
                    }
                }
                xp0 xp0Var = this.o2;
                if (xp0Var != null) {
                    xp0Var.c.k1.E(0);
                    vq0 vq0Var = xp0Var.a;
                    ArrayList arrayList2 = vq0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = kq0.w;
                        vq0Var.c2 = 0;
                    } else {
                        int i2 = kq0.w;
                        vq0Var.c2 = 1;
                    }
                    vq0Var.h2 = 0;
                    vq0Var.b1(false, true);
                    vq0Var.a1(true);
                    vq0Var.S0();
                    return;
                }
                return;
            }
            if (b == 2) {
                ArrayList arrayList3 = new ArrayList();
                for (TLObject tLObject2 : linkedHashMap.values()) {
                    if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                        if (hashSet.contains(Long.valueOf(-chat.id))) {
                            arrayList3.add(chat);
                        }
                    }
                }
                xp0 xp0Var2 = this.o2;
                if (xp0Var2 != null) {
                    yp0 yp0Var = xp0Var2.c;
                    yp0Var.k1.E(0);
                    vq0 vq0Var2 = xp0Var2.a;
                    boolean z2 = !yp0Var.d;
                    ArrayList arrayList4 = vq0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    vq0Var2.b1(z2, true);
                    return;
                }
                return;
            }
            if (b == 3) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = this.e2;
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList6.get(i3);
                    i3++;
                    TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                    if (hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()))) {
                        arrayList5.add(tL_help_country);
                    }
                }
                xp0 xp0Var3 = this.o2;
                if (xp0Var3 != null) {
                    xp0Var3.c.k1.E(0);
                    vq0 vq0Var3 = xp0Var3.a;
                    ArrayList arrayList7 = vq0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    vq0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        oo9 oo9Var = this.m1;
        if (!z) {
            oo9Var.B0(0);
            return;
        }
        zh6 zh6Var = new zh6(getContext(), 2, 0.6f);
        zh6Var.a = 1;
        zh6Var.p = an.M(38.0f);
        oo9Var.getLayoutManager().v0(zh6Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : qo6.G((int) jq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : qo6.G((int) jq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : qo6.M0(2131753227, null);
        xp0 xp0Var = this.o2;
        if (xp0Var != null) {
            new x51(xp0Var.c.c, xp0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        z71 z71Var = this.R1;
        z71Var.setShowZero(false);
        byte b = this.l2;
        z71Var.i(b != 1 ? (b == 2 || b == 3) ? qo6.M0(2131745508, null) : "" : qo6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        z71Var.c(hashSet.size(), z);
        z71Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        ska skaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = qo6.M0(2131749211, null);
            rka rkaVar = new rka(9, false);
            rkaVar.h = (byte) 1;
            rkaVar.i = R.drawable.menu_random;
            rkaVar.f = M0;
            arrayList2.add(rkaVar);
        }
        rka rkaVar2 = new rka(10, false);
        mh5 mh5Var = this.T1;
        rkaVar2.p = mh5Var;
        arrayList2.add(rkaVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(tL_help_country, an.N3(this.h2).toLowerCase())) {
                        i += an.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        rka rkaVar3 = new rka(6, true);
                        rkaVar3.e = tL_help_country;
                        rkaVar3.j = contains;
                        arrayList4.add(rkaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = an.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    rka rkaVar4 = new rka(7, false);
                    rkaVar4.f = upperCase;
                    arrayList2.add(rkaVar4);
                    arrayList2.addAll(arrayList4);
                    i = M;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += an.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(dm3.m(inputPeer)));
            rka rkaVar5 = new rka(3, true);
            rkaVar5.d = inputPeer;
            rkaVar5.c = null;
            rkaVar5.j = contains2;
            arrayList2.add(rkaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new rka(5, false));
            i += an.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (an.q.y * 0.6f)) - i);
        rka rkaVar6 = new rka(-1, false);
        rkaVar6.k = max;
        arrayList2.add(rkaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            mh5Var.a(qo6.M0(2131743079, null), new uka(this, b2));
        } else if (z) {
            mh5Var.setRightText(null);
        } else {
            mk mkVar = mh5Var.b;
            mkVar.c(null, false, true);
            mkVar.setOnClickListener(null);
            mkVar.setVisibility(0);
        }
        if (!z2 || (skaVar = this.i2) == null) {
            return;
        }
        if (z) {
            skaVar.E(arrayList, arrayList2);
        } else {
            skaVar.f();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        up0 up0Var = this.m2;
        if (up0Var != null) {
            up0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = oo9Var.getChildAt(i);
            if (childAt instanceof jla) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        rka rkaVar = (rka) arrayList.get(U);
                        jla jlaVar = (jla) childAt;
                        jlaVar.c(rkaVar.j, z);
                        jlaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof ala) {
                ((ala) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        mh5 mh5Var = this.T1;
        if (b == 1) {
            TLRPC.Chat chat = this.k2;
            H = qo6.H(',', yg2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.i2.F(chat) - 1));
            mh5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = qo6.G((int) jq0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            mh5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = qo6.G((int) jq0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            mh5Var.setLayerHeight(1);
        }
        mh5Var.setText(H);
    }
}
