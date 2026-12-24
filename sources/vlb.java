// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class vlb extends FrameLayout implements View.OnClickListener, tw7 {
    public final ec5 E;
    public final i98 F;
    public boolean G;
    public de H;
    public long I;
    public String J;
    public final ArrayList K;
    public final ArrayList L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public boolean R;
    public int S;
    public boolean T;
    public int U;
    public boolean V;
    public boolean W;
    public int a;
    public final /* synthetic */ bmb a0;
    public final kp6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final bi9 f;
    public final cc6 h;
    public final rlb n;
    public final tlb r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final plb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vlb(bmb bmbVar, Context context) {
        super(context);
        this.a0 = bmbVar;
        this.b = new kp6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = bmb.T1;
        ec5 ec5Var = new ec5(context, bmbVar.H0);
        this.E = ec5Var;
        plb plbVar = new plb(this, context, bmbVar.H0, new mlb(this, (byte) 4));
        this.y = plbVar;
        int i2 = p0c.b5;
        r1c.h(i2, bmbVar.H0, plbVar);
        plbVar.setOnSearchTextChange(new nlb(this, (byte) 3));
        i98 i98Var = new i98(context, bmbVar.H0);
        this.F = i98Var;
        i98Var.h = new mlb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, o6f.e(-1, -1, xw7.D1));
        bi9 bi9Var = new bi9(context, bmbVar.H0);
        this.f = bi9Var;
        bi9Var.setClipToPadding(false);
        bi9Var.setTranslateSelector(true);
        byte b = 2;
        rlb rlbVar = new rlb(this, context, bmbVar.H0, plbVar, new jg8(bmbVar, b));
        this.n = rlbVar;
        bi9Var.setAdapter(rlbVar);
        rlbVar.h = bi9Var;
        cc6 cc6Var = new cc6();
        this.h = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setOnScrollListener(new z62(this, b));
        bi9Var.setOnItemClickListener(new n2a(this, context, (byte) 9));
        frameLayout.addView(bi9Var, o6f.c(-1.0f, -1));
        qlb qlbVar = new qlb(this);
        qlbVar.n(350L);
        qlbVar.o(a73.h);
        qlbVar.C = false;
        qlbVar.m = false;
        bi9Var.setItemAnimator(qlbVar);
        frameLayout.addView(plbVar, o6f.e(-1, -2, 55));
        frameLayout.addView(ec5Var, o6f.e(-1, 32, 55));
        addView(i98Var, o6f.e(-1, -2, 55));
        tlb tlbVar = new tlb(this, context);
        this.r = tlbVar;
        tlbVar.setClickable(true);
        tlbVar.setOrientation(1);
        tlbVar.setPadding(bm.M(10.0f) + bmbVar.s0, bm.M(10.0f), bm.M(10.0f) + bmbVar.s0, bm.M(10.0f));
        r1c.h(i2, bmbVar.H0, tlbVar);
        l61 l61Var = new l61(bmbVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new olb(this, (byte) 1));
        l61Var.f();
        tlbVar.addView(l61Var, o6f.r(-1, 48, 87));
        l61 l61Var2 = new l61(bmbVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new olb(this, b));
        l61Var2.f();
        tlbVar.addView(l61Var2, o6f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        r1c.h(i2, bmbVar.H0, view);
        addView(view, o6f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(tlbVar, o6f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.M3(moc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || nu9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.M3(moc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || nu9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && bm.M3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = bm.M3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || nu9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.M3(bf2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || nu9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && bm.M3(tL_username2.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = bmb.T1;
            arrayList.addAll(pk7.u1(this.a0.a).Q1().L);
            int i2 = 0;
            while (true) {
                kp6 kp6Var = this.b;
                if (i2 >= kp6Var.m()) {
                    break;
                }
                long j = kp6Var.j(i2);
                if (!((Boolean) kp6Var.n(i2)).booleanValue()) {
                    arrayList.remove(Long.valueOf(j));
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        bmb bmbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(bmbVar.j1);
            hashMap.putAll(bmbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(bmbVar.z1);
        } else if (i == 1) {
            int i2 = bmb.T1;
            ArrayList D0 = bmbVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = pdf.c(i3, 1, ((TLRPC.User) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(bmbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(bmbVar.n1);
            hashMap.putAll(bmbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        plb plbVar = this.y;
        plbVar.setText("");
        plbVar.setVisibility(i == 0 ? 8 : 0);
        plbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        bi9 bi9Var = this.f;
        if (i4 != 0) {
            bi9Var.B0(0);
        }
        bi9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            bi9 bi9Var = this.f;
            if (i >= bi9Var.getChildCount()) {
                return f;
            }
            View childAt = bi9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != xw7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        deVar.b(350L);
        this.H = null;
        this.I = -1L;
        e(chatFull.id, chatFull.participants);
    }

    public final void e(long j, TLRPC.ChatParticipants chatParticipants) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        bmb bmbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = bmb.T1;
                TLRPC.User Z1 = pk7.u1(bmbVar.a).Z1(Long.valueOf(j2));
                if (Z1 != null && !moc.D(Z1) && !Z1.bot && Z1.id != 777000 && j2 != 0) {
                    if (!z || Z1.contact) {
                        arrayList.add(Long.valueOf(j2));
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            this.d.put(Long.valueOf(j), arrayList);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                this.b.k(((Long) obj).longValue(), Boolean.TRUE);
            }
            j(true);
            f(true);
            g(true);
            this.y.M = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = bmb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bmbVar.H0, context);
            alertDialog$Builder.a.U = wi6.M0(2131744016, null);
            vu8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = bmb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bmbVar.H0, context2);
        alertDialog$Builder2.a.U = wi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(wi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ut0((Object) this, j, (Object) arrayList, (byte) 10));
        vu8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        bmb bmbVar = this.a0;
        l61 l61Var = this.x;
        int i2 = 0;
        l61 l61Var2 = this.w;
        if (i == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (bmbVar.B1) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
            } else if (bmbVar.P1) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
            } else {
                int i3 = bmbVar.y1;
                if (i3 == 1) {
                    l61Var2.i(wi6.M0(bmbVar.A1 ? 2131744097 : 2131744036, null), z, true);
                } else {
                    l61Var2.i(wi6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(wi6.M0(2131744031, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        tlb tlbVar = this.r;
        if (i == 3) {
            int size = bmb.I0(arrayList, this.d).size();
            bmbVar.p1 = size;
            l61Var2.i(wi6.M0(2131744032, null), z, true);
            l61Var2.setShowZero(false);
            tlbVar.a(size <= 0, z);
            l61Var2.c(size, z);
            l61Var2.setEnabled(size > 0);
            l61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(wi6.M0(2131744037, null), z, true);
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            l61Var2.setShowZero(true);
            l61Var2.setEnabled(!arrayList.isEmpty());
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = bmb.I0(bmbVar.j1, bmbVar.k1).size();
                bmbVar.l1 = size2;
                l61Var2.i(wi6.M0(2131744032, null), z, true);
                l61Var2.setShowZero(false);
                tlbVar.a(false, z);
                l61Var2.c(size2, z);
                l61Var2.setEnabled(true);
                l61Var.setVisibility(8);
                return;
            }
            return;
        }
        l61Var2.setShowZero(false);
        l61Var2.setEnabled(true);
        l61Var2.i(wi6.M0(2131744031, null), z, true);
        int i4 = bmb.T1;
        yhb Q1 = pk7.u1(bmbVar.a).Q1();
        if (!Q1.O) {
            while (true) {
                kp6 kp6Var = this.b;
                if (i2 >= kp6Var.m()) {
                    break;
                }
                long j = kp6Var.j(i2);
                ((Boolean) kp6Var.n(i2)).getClass();
                Q1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            l61Var2.c(arrayList.size(), z);
        }
        l61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        bmb bmbVar = this.a0;
        ArrayList arrayList2 = bmbVar.z1;
        HashMap hashMap = bmbVar.o1;
        ArrayList arrayList3 = bmbVar.n1;
        ArrayList arrayList4 = bmbVar.m1;
        HashMap hashMap2 = bmbVar.k1;
        ArrayList arrayList5 = bmbVar.j1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (bmbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    bmbVar.D1 = i2;
                }
            } else {
                this.S = bmbVar.D1;
                bmbVar.D1 = 3;
            }
        }
        HashSet I0 = bmb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            llb llbVar = (llb) arrayList.get(i3);
            if (llbVar != null) {
                byte b = llbVar.i;
                if (b > 0) {
                    llbVar.k = bmbVar.D1 == b;
                    llbVar.l = false;
                } else {
                    TLRPC.User user = llbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        llbVar.k = contains;
                        llbVar.l = !contains && I0.contains(Long.valueOf(llbVar.g.id));
                    } else {
                        TLRPC.Chat chat = llbVar.h;
                        if (chat != null) {
                            llbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            llbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            bi9 bi9Var = this.f;
            if (i4 >= bi9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = bi9Var.getChildAt(i4);
            if ((childAt instanceof amb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                llb llbVar2 = (llb) arrayList.get(U);
                amb ambVar = (amb) childAt;
                ambVar.c(llbVar2.k || llbVar2.l, z);
                TLRPC.Chat chat2 = llbVar2.h;
                if (chat2 != null) {
                    ambVar.b(z, bmbVar.F0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (llbVar2.l && !llbVar2.k) {
                        r8 = 0.5f;
                    }
                    ambVar.b(z, r8);
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        float M;
        float M2;
        rlb rlbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User Z1;
        TLRPC.Chat M0;
        int i;
        ArrayList arrayList2;
        int i2;
        TLRPC.Chat M02;
        boolean z4;
        boolean z5;
        String G;
        float f2;
        boolean z6;
        boolean z7;
        boolean z8;
        String G2;
        String G3;
        ArrayList arrayList3 = this.L;
        arrayList3.clear();
        ArrayList arrayList4 = this.M;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        ec5 ec5Var = this.E;
        bmb bmbVar = this.a0;
        if (i3 != 0) {
            i98 i98Var = this.F;
            if (i3 == 1) {
                i98Var.e(wi6.M0(2131744051, null));
                i98Var.d(true);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744052, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                i98Var.e(wi6.M0(2131744046, null));
                i98Var.d(true);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744047, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                i98Var.e(wi6.M0(2131744044, null));
                i98Var.d(true);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744045, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                i98Var.e(wi6.M0(2131744055, null));
                i98Var.d(bmbVar.E1);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744056, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                i98Var.e(wi6.M0(2131744053, null));
                i98Var.d(true);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744054, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                i98Var.e(wi6.M0(2131744048, null));
                i98Var.d(true);
                ((pe0) i98Var.e).c(false, 0.0f);
                arrayList4.add(llb.d());
                arrayList4.add(llb.c());
                arrayList4.size();
                arrayList4.add(llb.e());
                arrayList4.add(llb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ec5Var.setText(wi6.M0(2131744049, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.M3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = bmb.T1;
                        arrayList = new ArrayList();
                        pk7 u1 = pk7.u1(bmbVar.a);
                        ArrayList arrayList5 = u1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (u1.x(dialog)) {
                                boolean D = qi3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User Z12 = u1.Z1(Long.valueOf(j));
                                    if (Z12 != null && !Z12.bot && Z12.id != 777000 && !moc.D(Z12)) {
                                        arrayList.add(Z12);
                                    }
                                } else if (qi3.y(j) && (M02 = u1.M0(Long.valueOf(-dialog.id))) != null && !bf2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = bmbVar.O1 && (i4 == 3 || i4 == 6);
                        pk7 u12 = pk7.u1(bmbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = u12.y;
                        ConcurrentHashMap concurrentHashMap = yx2.r(bmbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (bmbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                yx2.r(bmbVar.a).A(0L, false);
                            }
                            bmbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (qi3.D(dialog2.id)) {
                                TLRPC.User Z13 = u12.Z1(Long.valueOf(dialog2.id));
                                if (Z13 != null && !Z13.bot && Z13.id != 777000 && !moc.D(Z13) && !Z13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(Z13.id)) != null))) {
                                    hashMap.put(Long.valueOf(Z13.id), Boolean.TRUE);
                                    arrayList6.add(Z13);
                                }
                            } else if (z3 && qi3.y(dialog2.id) && (M0 = u12.M0(Long.valueOf(-dialog2.id))) != null && !bf2.V(M0)) {
                                hashMap.put(Long.valueOf(-M0.id), Boolean.TRUE);
                                arrayList6.add(M0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (Z1 = u12.Z1(l)) != null && !Z1.bot && Z1.id != 777000 && !moc.D(Z1)) {
                                    arrayList6.add(Z1);
                                    hashMap.put(Long.valueOf(Z1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = bmb.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.K;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof TLRPC.User ? arrayList8.contains(Long.valueOf(((TLRPC.User) tLObject).id)) : tLObject instanceof TLRPC.Chat ? hashMap2.containsKey(Long.valueOf(((TLRPC.Chat) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(user.id));
                                int i11 = i9;
                                int i12 = i10;
                                llb i13 = llb.i(user, contains, !contains && I0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += bm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    llb llbVar = new llb(3, true);
                                    llbVar.h = chat;
                                    llbVar.k = containsKey;
                                    int i17 = this.a;
                                    llbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(llbVar);
                                    f += bm.M(56.0f);
                                    i10 = i16 + 1;
                                } else {
                                    i2 = i15;
                                    i10 = i16;
                                }
                            }
                            i9 = i2 + 1;
                        }
                        i = i10;
                    } else {
                        i = 0;
                    }
                    int i18 = 0;
                    while (i18 < arrayList.size()) {
                        TLObject tLObject3 = (TLObject) arrayList.get(i18);
                        if ((!z2 || !arrayList9.contains(tLObject3)) && d(lowerCase, tLObject3)) {
                            if (tLObject3 instanceof TLRPC.User) {
                                TLRPC.User user2 = (TLRPC.User) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(user2.id));
                                llb i19 = llb.i(user2, contains2, !contains2 && I0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                llb llbVar2 = new llb(3, true);
                                llbVar2.h = chat2;
                                llbVar2.k = containsKey2;
                                int i21 = this.a;
                                llbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(llbVar2);
                                f += bm.M(56.0f);
                                i++;
                                i18++;
                                arrayList8 = arrayList2;
                            }
                        }
                        arrayList2 = arrayList8;
                        i18++;
                        arrayList8 = arrayList2;
                    }
                    if (!z2) {
                        if (i == 0) {
                            arrayList4.add(new llb(5, false));
                            f += bm.M(150.0f);
                        }
                        bi9 bi9Var = this.f;
                        float measuredHeight = (bi9Var != null ? ((bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop()) - bi9Var.getPaddingBottom()) + (bmbVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            llb llbVar3 = new llb(-1, false);
                            llbVar3.p = (int) measuredHeight;
                            arrayList4.add(llbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                rlbVar = this.n;
                if (rlbVar != null) {
                    if (!z || bmbVar.D1 == 0) {
                        rlbVar.f();
                    } else {
                        rlbVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            M = M2;
            boolean isEmpty2 = TextUtils.isEmpty(this.J);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            rlbVar = this.n;
            if (rlbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        ec5Var.setVisibility(8);
        int i22 = bmb.T1;
        int i23 = bmbVar.a;
        ArrayList arrayList10 = bmbVar.n1;
        ArrayList arrayList11 = bmbVar.j1;
        HashSet hashSet = bmbVar.q1;
        ArrayList arrayList12 = bmbVar.m1;
        ArrayList arrayList13 = pk7.u1(i23).Q1().T;
        llb llbVar4 = new llb(-1, false);
        llbVar4.o = 24;
        arrayList4.add(llbVar4);
        if (bmbVar.B1) {
            String M03 = wi6.M0(2131748458, null);
            llb llbVar5 = new llb(11, false);
            llbVar5.e = M03;
            arrayList4.add(llbVar5);
            llbVar4.o = bm.M(72.0f) + llbVar4.o;
        } else if (bmbVar.v1 && (bmbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = bmbVar.P1 ? wi6.M0(2131744050, null) : wi6.M0(bmbVar.A1 ? 2131744098 : 2131744039, null);
            if (bmbVar.A1) {
                G = wi6.M0(2131744099, null);
            } else {
                int i24 = bmbVar.G1;
                G = i24 != Integer.MAX_VALUE ? wi6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : wi6.M0(2131744042, null);
            }
            llb llbVar6 = new llb(4, false);
            llbVar6.e = M04;
            llbVar6.f = G;
            arrayList4.add(llbVar6);
            llbVar4.o = bm.M(72.0f) + llbVar4.o;
        } else {
            String M05 = wi6.M0(bmbVar.A1 ? 2131744096 : 2131743996, null);
            llb llbVar7 = new llb(8, false);
            llbVar7.e = M05;
            arrayList4.add(llbVar7);
            llbVar4.o = bm.M(50.0f) + llbVar4.o;
            TLRPC.InputPeer inputPeer = bmbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                llb i25 = llb.i(znc.h(bmbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                llbVar4.o = bm.M(62.0f) + llbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                llb i26 = llb.i(pk7.u1(bmbVar.a).Z1(Long.valueOf(bmbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                llbVar4.o = bm.M(62.0f) + llbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = pk7.u1(bmbVar.a).M0(Long.valueOf(bmbVar.i1.channel_id));
                    llb llbVar8 = new llb(3, true);
                    llbVar8.h = M06;
                    llbVar8.k = false;
                    llbVar8.n = true;
                    arrayList4.add(llbVar8);
                    z5 = bf2.V(M06);
                    llbVar4.o = bm.M(104.0f) + llbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = pk7.u1(bmbVar.a).M0(Long.valueOf(bmbVar.i1.chat_id));
                    llb llbVar9 = new llb(3, true);
                    llbVar9.h = M07;
                    llbVar9.k = false;
                    llbVar9.n = true;
                    arrayList4.add(llbVar9);
                    llbVar4.o = bm.M(104.0f) + llbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                llb g = llb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                llbVar4.o = bm.M(12.0f) + llbVar4.o;
                if (z4) {
                    String M08 = wi6.M0(bmbVar.A1 ? 2131744095 : 2131743991, null);
                    llb llbVar10 = new llb(8, false);
                    llbVar10.e = M08;
                    arrayList4.add(llbVar10);
                    llbVar4.o = bm.M(40.0f) + llbVar4.o;
                }
                if (z4 || bmbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    llb h = llb.h(4, bmbVar.l1, bmbVar.D1 == 4);
                    arrayList4.add(h);
                    llbVar4.o = bm.M(56.0f) + llbVar4.o;
                    if (bmbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = bmbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = pk7.u1(bmbVar.a).Z1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = pk7.u1(bmbVar.a).Z1((Long) arrayList11.get(0));
                        }
                    }
                    llb h2 = llb.h(2, arrayList12.size(), bmbVar.D1 == 2);
                    arrayList4.add(h2);
                    llbVar4.o = bm.M(56.0f) + llbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = pk7.u1(bmbVar.a).Z1((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = bmbVar.D0();
                    llb h3 = llb.h(1, D0.size(), bmbVar.D1 == 1);
                    arrayList4.add(h3);
                    llbVar4.o = bm.M(56.0f) + llbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) D0.get(0);
                    }
                    llb h4 = llb.h(3, bmbVar.p1, bmbVar.D1 == 3);
                    arrayList4.add(h4);
                    llbVar4.o = bm.M(56.0f) + llbVar4.o;
                    if (bmbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = bmbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = pk7.u1(bmbVar.a).Z1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = pk7.u1(bmbVar.a).Z1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = pk7.u1(bmbVar.a).Q1().N;
                    boolean z12 = bmbVar.A1;
                    arrayList4.add(llb.g(bm.R2(i27 <= 0 ? wi6.M0(z12 ? 2131744106 : 2131744197, null) : wi6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), p0c.Rc, 0, new mlb(this, (byte) 3), bmbVar.H0)));
                    llbVar4.o = bm.M(80.0f) + llbVar4.o;
                }
                if (!bmbVar.P1) {
                    if (bmbVar.A1 && !bmbVar.B1) {
                        if (bmbVar.w1) {
                            arrayList4.add(llb.b(wi6.M0(2131748466, null), "", 5));
                            llbVar4.o = bm.M(50.0f) + llbVar4.o;
                            arrayList4.add(llb.b(wi6.M0(2131748472, null), "", 6));
                            llbVar4.o = bm.M(50.0f) + llbVar4.o;
                            arrayList4.add(llb.g(null));
                            llbVar4.o = bm.M(12.0f) + llbVar4.o;
                        } else {
                            arrayList4.add(llb.b(wi6.M0(2131748471, null), "", 5));
                            llbVar4.o = bm.M(50.0f) + llbVar4.o;
                            arrayList4.add(llb.g(wi6.M0(2131748470, null)));
                            llbVar4.o = bm.M(30.0f) + llbVar4.o;
                        }
                    }
                    if (bmbVar.A1) {
                        String M09 = wi6.M0(2131744108, null);
                        boolean z13 = bmbVar.r1;
                        llb llbVar11 = new llb(7, false);
                        llbVar11.c = (byte) 2;
                        llbVar11.e = M09;
                        llbVar11.k = z13;
                        arrayList4.add(llbVar11);
                        llbVar4.o = bm.M(50.0f) + llbVar4.o;
                    }
                    if (!bmbVar.B1) {
                        String M010 = wi6.M0(2131744210, null);
                        boolean z14 = bmbVar.s1;
                        llb llbVar12 = new llb(7, false);
                        llbVar12.c = (byte) 0;
                        llbVar12.e = M010;
                        llbVar12.k = z14;
                        arrayList4.add(llbVar12);
                        llbVar4.o = bm.M(50.0f) + llbVar4.o;
                    }
                    if (!bmbVar.A1 && !bmbVar.B1) {
                        String M011 = wi6.M0(z4 ? 2131744136 : z5 ? 2131744135 : 2131744130, null);
                        boolean z15 = bmbVar.t1;
                        llb llbVar13 = new llb(7, false);
                        llbVar13.c = (byte) 1;
                        llbVar13.e = M011;
                        llbVar13.k = z15;
                        arrayList4.add(llbVar13);
                        llbVar4.o = bm.M(50.0f) + llbVar4.o;
                    }
                }
                z6 = bmbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || bmbVar.B1) {
                    arrayList4.add(llb.g(null));
                    llbVar4.o = bm.M(12.0f) + llbVar4.o;
                } else if (!bmbVar.P1 && bmbVar.u1 && bmbVar.S1 != null) {
                    if (z6) {
                        G3 = wi6.M0(z4 ? 2131744101 : z5 ? 2131744103 : 2131744102, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = bmbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = wi6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(llb.g(G3));
                    llbVar4.o = bm.M(f2) + llbVar4.o;
                }
                if (bmbVar.t1 || bmbVar.A1 || bmbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = bmbVar.i1;
                    long m = inputPeer2 != null ? qi3.m(inputPeer2) : znc.h(bmbVar.a).e();
                    pk7.u1(bmbVar.a).Q1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(wi6.M0(2131744267, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                shb b = pk7.u1(bmbVar.a).Q1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(wi6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(llb.b(wi6.M0(2131744289, null), sb, 1));
                    llbVar4.o = bm.M(50.0f) + llbVar4.o;
                }
                if (!bmbVar.P1 && ((!bmbVar.u1 || bmbVar.S1 == null) && !(z8 = bmbVar.A1) && !bmbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = bmbVar.G1;
                        G2 = wi6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = wi6.M0(z4 ? 2131744101 : z7 ? 2131744103 : 2131744102, null);
                    }
                    arrayList4.add(llb.g(G2));
                    llbVar4.o = bm.M(f2) + llbVar4.o;
                }
                if (bmbVar.t1 && bmbVar.u1 && bmbVar.S1 != null) {
                    String M012 = wi6.M0(2131744154, null);
                    BitmapDrawable bitmapDrawable = bmbVar.R1;
                    llb llbVar14 = new llb(9, false);
                    llbVar14.e = M012;
                    llbVar14.d = bitmapDrawable;
                    llbVar14.q = (byte) 0;
                    arrayList4.add(llbVar14);
                    llbVar4.o = bm.M(50.0f) + llbVar4.o;
                    arrayList4.add(llb.g(wi6.M0(2131744153, null)));
                    llbVar4.o = bm.M(72.0f) + llbVar4.o;
                }
                if (bmbVar.B1) {
                    arrayList4.add(llb.b(wi6.M0(2131748466, null), "", 5));
                    llbVar4.o = bm.M(50.0f) + llbVar4.o;
                    arrayList4.add(llb.g(null));
                    llbVar4.o = bm.M(52.0f) + llbVar4.o;
                }
                if (bmbVar.A1 && bmbVar.r1) {
                    String M013 = wi6.M0(2131748475, null);
                    llb llbVar15 = new llb(8, false);
                    llbVar15.e = M013;
                    arrayList4.add(llbVar15);
                    llbVar4.o = bm.M(40.0f) + llbVar4.o;
                    llb llbVar16 = new llb(10, false);
                    llbVar16.q = (byte) 8;
                    arrayList4.add(llbVar16);
                    llbVar4.o = bm.M(75.0f) + llbVar4.o;
                    arrayList4.add(llb.g(wi6.M0(2131748473, null)));
                    llbVar4.o = bm.M(50.0f) + llbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            llb g2 = llb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            llbVar4.o = bm.M(12.0f) + llbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!bmbVar.P1) {
            }
            z6 = bmbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(llb.g(null));
            llbVar4.o = bm.M(12.0f) + llbVar4.o;
            if (bmbVar.t1) {
            }
            z7 = z5;
            if (!bmbVar.P1) {
                if (z8) {
                }
                arrayList4.add(llb.g(G2));
                llbVar4.o = bm.M(f2) + llbVar4.o;
            }
            if (bmbVar.t1) {
                String M0122 = wi6.M0(2131744154, null);
                BitmapDrawable bitmapDrawable2 = bmbVar.R1;
                llb llbVar142 = new llb(9, false);
                llbVar142.e = M0122;
                llbVar142.d = bitmapDrawable2;
                llbVar142.q = (byte) 0;
                arrayList4.add(llbVar142);
                llbVar4.o = bm.M(50.0f) + llbVar4.o;
                arrayList4.add(llb.g(wi6.M0(2131744153, null)));
                llbVar4.o = bm.M(72.0f) + llbVar4.o;
            }
            if (bmbVar.B1) {
            }
            if (bmbVar.A1) {
                String M0132 = wi6.M0(2131748475, null);
                llb llbVar152 = new llb(8, false);
                llbVar152.e = M0132;
                arrayList4.add(llbVar152);
                llbVar4.o = bm.M(40.0f) + llbVar4.o;
                llb llbVar162 = new llb(10, false);
                llbVar162.q = (byte) 8;
                arrayList4.add(llbVar162);
                llbVar4.o = bm.M(75.0f) + llbVar4.o;
                arrayList4.add(llb.g(wi6.M0(2131748473, null)));
                llbVar4.o = bm.M(50.0f) + llbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!bmbVar.P1) {
        }
        z6 = bmbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(llb.g(null));
        llbVar4.o = bm.M(12.0f) + llbVar4.o;
        if (bmbVar.t1) {
        }
        z7 = z5;
        if (!bmbVar.P1) {
        }
        if (bmbVar.t1) {
        }
        if (bmbVar.B1) {
        }
        if (bmbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        rlbVar = this.n;
        if (rlbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        ec5 ec5Var = this.E;
        if (ec5Var == null) {
            return;
        }
        byte b = 0;
        if (bmb.I0(this.c, this.d).size() > 0) {
            ec5Var.a(wi6.M0(2131743107, null), new olb(this, b));
            return;
        }
        if (z) {
            ec5Var.setRightText(null);
            return;
        }
        mj mjVar = ec5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        plb plbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = bmb.I0(this.c, this.d);
        int i = this.a;
        bmb bmbVar = this.a0;
        if (i == 3) {
            bmbVar.p1 = I0.size();
        } else if (i == 4) {
            bmbVar.l1 = I0.size();
        }
        pk7 u1 = pk7.u1(bmbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            plbVar = this.y;
            ArrayList arrayList4 = plbVar.e;
            arrayList = plbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            wj5 wj5Var = (wj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(wj5Var.getUid()))) {
                arrayList2.add(wj5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object Z1 = longValue >= 0 ? u1.Z1(l) : u1.M0(l);
                    if (Z1 != null) {
                        wj5 wj5Var2 = new wj5(getContext(), Z1, null, true, bmbVar.H0);
                        wj5Var2.setOnClickListener(this);
                        arrayList3.add(wj5Var2);
                    }
                } else if (((wj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        wda wdaVar = plbVar.d;
        ArrayList arrayList5 = wdaVar.e;
        ArrayList arrayList6 = wdaVar.d;
        ArrayList arrayList7 = wdaVar.f;
        ylb ylbVar = (ylb) wdaVar.n;
        ylbVar.I = true;
        ArrayList arrayList8 = ylbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = wdaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((wj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        wdaVar.c();
        if (z) {
            wdaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            wdaVar.b = animatorSet;
            animatorSet.addListener(new xlb(wdaVar, arrayList2, objArr == true ? 1 : 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                wj5 wj5Var3 = (wj5) arrayList2.get(i5);
                arrayList5.add(wj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                wj5 wj5Var4 = (wj5) arrayList3.get(i6);
                arrayList6.add(wj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                wdaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            wdaVar.b = null;
            wdaVar.c = false;
            ylbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            wdaVar.addView((View) arrayList3.get(i8));
        }
        wdaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        plb plbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            plbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = plbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new bca(this, (byte) 29));
            this.Q.addListener(new eeb(this, (byte) 6));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        i98 i98Var = this.F;
        if (!z3) {
            i98Var.setVisibility(8);
            return;
        }
        i98Var.setVisibility(0);
        float f = -i98Var.getHeight();
        int i = 0;
        while (true) {
            bi9 bi9Var = this.f;
            if (i >= bi9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = bi9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((pe0) i98Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        i98Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bmb.T1;
        xw7.f(this.a0.a).b(this, xw7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        plb plbVar = this.y;
        if (!plbVar.e.contains(view)) {
            return;
        }
        wj5 wj5Var = (wj5) view;
        if (!wj5Var.E) {
            wj5 wj5Var2 = plbVar.f;
            if (wj5Var2 != null) {
                wj5Var2.a();
                plbVar.f = null;
            }
            plbVar.f = wj5Var;
            wj5Var.b();
            return;
        }
        plbVar.f = null;
        wda wdaVar = plbVar.d;
        ylb ylbVar = (ylb) wdaVar.n;
        ylbVar.I = true;
        ylbVar.e.remove(wj5Var);
        wj5Var.setOnClickListener(null);
        wdaVar.c();
        wdaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        wdaVar.b = animatorSet;
        animatorSet.addListener(new sa8((Object) wdaVar, (Object) wj5Var, (byte) 20));
        ArrayList arrayList = wdaVar.h;
        arrayList.clear();
        arrayList.add(wj5Var);
        ArrayList arrayList2 = wdaVar.d;
        arrayList2.clear();
        wdaVar.e.clear();
        arrayList2.add(wj5Var);
        ArrayList arrayList3 = wdaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.ALPHA, 1.0f, 0.0f));
        wdaVar.requestLayout();
        long uid = wj5Var.getUid();
        Iterator it = this.d.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList arrayList4 = this.c;
            if (!hasNext) {
                arrayList4.remove(Long.valueOf(uid));
                g(true);
                f(true);
                return;
            } else {
                Map.Entry entry = (Map.Entry) it.next();
                if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                    it.remove();
                    arrayList4.addAll((Collection) entry.getValue());
                    arrayList4.remove(Long.valueOf(uid));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = bmb.T1;
        xw7.f(this.a0.a).n(this, xw7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = bmb.T1;
        bmb bmbVar = this.a0;
        int i4 = bmbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = bmbVar.d;
        tlb tlbVar = this.r;
        bi9 bi9Var = this.f;
        if (z != z2) {
            float c = c();
            if (bmbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > bi9Var.getPaddingTop()) {
                ec6 ec6Var = new ec6(getContext(), 2, 0.7f);
                ec6Var.a = 1;
                ec6Var.p = -bm.M(56.0f);
                this.h.v0(ec6Var);
            }
            int i5 = this.a;
            boolean z3 = bmbVar.d;
            View view = this.s;
            if (i5 == 0) {
                tlbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(bmbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = tlbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    tlbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                tlbVar.d = ofFloat;
                ofFloat.addUpdateListener(new slb(tlbVar, (byte) 1));
                tlbVar.d.addListener(new eeb(tlbVar, (byte) 7));
                tlbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = tlbVar.d;
                a73 a73Var = kb.w;
                valueAnimator2.setInterpolator(a73Var);
                tlbVar.d.start();
                view.setTranslationY(bmbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(a73Var).withEndAction(new mlb(this, b)).start();
            }
            this.W = bmbVar.d;
        }
        bi9Var.setPadding(0, 0, 0, tlbVar.getMeasuredHeight());
    }
}
