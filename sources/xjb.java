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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class xjb extends FrameLayout implements View.OnClickListener, qv7 {
    public final yb5 E;
    public final r78 F;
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
    public final /* synthetic */ dkb a0;
    public final wo6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final gg9 f;
    public final qb6 h;
    public final tjb n;
    public final vjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final rjb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjb(dkb dkbVar, Context context) {
        super(context);
        this.a0 = dkbVar;
        this.b = new wo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = dkb.T1;
        yb5 yb5Var = new yb5(context, dkbVar.H0);
        this.E = yb5Var;
        rjb rjbVar = new rjb(this, context, dkbVar.H0, new ojb(this, (byte) 4));
        this.y = rjbVar;
        int i2 = gyb.b5;
        izb.h(i2, dkbVar.H0, rjbVar);
        rjbVar.setOnSearchTextChange(new pjb(this, (byte) 3));
        r78 r78Var = new r78(context, dkbVar.H0);
        this.F = r78Var;
        r78Var.h = new ojb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, l3f.e(-1, -1, uv7.D1));
        gg9 gg9Var = new gg9(context, dkbVar.H0);
        this.f = gg9Var;
        gg9Var.setClipToPadding(false);
        gg9Var.setTranslateSelector(true);
        byte b = 2;
        tjb tjbVar = new tjb(this, context, dkbVar.H0, rjbVar, new ve8(dkbVar, b));
        this.n = tjbVar;
        gg9Var.setAdapter(tjbVar);
        tjbVar.h = gg9Var;
        qb6 qb6Var = new qb6();
        this.h = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setOnScrollListener(new e72(this, b));
        gg9Var.setOnItemClickListener(new a1a(this, context, (byte) 9));
        frameLayout.addView(gg9Var, l3f.c(-1.0f, -1));
        sjb sjbVar = new sjb(this);
        sjbVar.n(350L);
        sjbVar.o(f73.h);
        sjbVar.C = false;
        sjbVar.m = false;
        gg9Var.setItemAnimator(sjbVar);
        frameLayout.addView(rjbVar, l3f.e(-1, -2, 55));
        frameLayout.addView(yb5Var, l3f.e(-1, 32, 55));
        addView(r78Var, l3f.e(-1, -2, 55));
        vjb vjbVar = new vjb(this, context);
        this.r = vjbVar;
        vjbVar.setClickable(true);
        vjbVar.setOrientation(1);
        vjbVar.setPadding(bm.M(10.0f) + dkbVar.s0, bm.M(10.0f), bm.M(10.0f) + dkbVar.s0, bm.M(10.0f));
        izb.h(i2, dkbVar.H0, vjbVar);
        o61 o61Var = new o61(dkbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new qjb(this, (byte) 1));
        o61Var.f();
        vjbVar.addView(o61Var, l3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(dkbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new qjb(this, b));
        o61Var2.f();
        vjbVar.addView(o61Var2, l3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        izb.h(i2, dkbVar.H0, view);
        addView(view, l3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(vjbVar, l3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.L3(wlc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || ss9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.L3(wlc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || ss9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && bm.L3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = bm.L3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || ss9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || ss9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && bm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = dkb.T1;
            arrayList.addAll(oj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                wo6 wo6Var = this.b;
                if (i2 >= wo6Var.m()) {
                    break;
                }
                long j = wo6Var.j(i2);
                if (!((Boolean) wo6Var.n(i2)).booleanValue()) {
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
        dkb dkbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(dkbVar.j1);
            hashMap.putAll(dkbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(dkbVar.z1);
        } else if (i == 1) {
            int i2 = dkb.T1;
            ArrayList C0 = dkbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = gaf.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(dkbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(dkbVar.n1);
            hashMap.putAll(dkbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        rjb rjbVar = this.y;
        rjbVar.setText("");
        rjbVar.setVisibility(i == 0 ? 8 : 0);
        rjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        gg9 gg9Var = this.f;
        if (i4 != 0) {
            gg9Var.A0(0);
        }
        gg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            gg9 gg9Var = this.f;
            if (i >= gg9Var.getChildCount()) {
                return f;
            }
            View childAt = gg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != uv7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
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
        dkb dkbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = dkb.T1;
                TLRPC.User X1 = oj7.s1(dkbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !wlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
                    if (!z || X1.contact) {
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
            int i5 = dkb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dkbVar.H0, context);
            alertDialog$Builder.a.U = ki6.M0(2131744095, null);
            ft8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = dkb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, dkbVar.H0, context2);
        alertDialog$Builder2.a.U = ki6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ki6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        ft8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        dkb dkbVar = this.a0;
        o61 o61Var = this.x;
        int i2 = 0;
        o61 o61Var2 = this.w;
        if (i == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (dkbVar.B1) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
            } else if (dkbVar.P1) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
            } else {
                int i3 = dkbVar.y1;
                if (i3 == 1) {
                    o61Var2.i(ki6.M0(dkbVar.A1 ? 2131744176 : 2131744115, null), z, true);
                } else {
                    o61Var2.i(ki6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ki6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        vjb vjbVar = this.r;
        if (i == 3) {
            int size = dkb.H0(arrayList, this.d).size();
            dkbVar.p1 = size;
            o61Var2.i(ki6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            vjbVar.a(size <= 0, z);
            o61Var2.c(size, z);
            o61Var2.setEnabled(size > 0);
            o61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(ki6.M0(2131744116, null), z, true);
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            o61Var2.setShowZero(true);
            o61Var2.setEnabled(!arrayList.isEmpty());
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = dkb.H0(dkbVar.j1, dkbVar.k1).size();
                dkbVar.l1 = size2;
                o61Var2.i(ki6.M0(2131744111, null), z, true);
                o61Var2.setShowZero(false);
                vjbVar.a(false, z);
                o61Var2.c(size2, z);
                o61Var2.setEnabled(true);
                o61Var.setVisibility(8);
                return;
            }
            return;
        }
        o61Var2.setShowZero(false);
        o61Var2.setEnabled(true);
        o61Var2.i(ki6.M0(2131744110, null), z, true);
        int i4 = dkb.T1;
        egb O1 = oj7.s1(dkbVar.a).O1();
        if (!O1.O) {
            while (true) {
                wo6 wo6Var = this.b;
                if (i2 >= wo6Var.m()) {
                    break;
                }
                long j = wo6Var.j(i2);
                ((Boolean) wo6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            o61Var2.c(arrayList.size(), z);
        }
        o61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        dkb dkbVar = this.a0;
        ArrayList arrayList2 = dkbVar.z1;
        HashMap hashMap = dkbVar.o1;
        ArrayList arrayList3 = dkbVar.n1;
        ArrayList arrayList4 = dkbVar.m1;
        HashMap hashMap2 = dkbVar.k1;
        ArrayList arrayList5 = dkbVar.j1;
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
        if (this.a == 3 && (dkbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    dkbVar.D1 = i2;
                }
            } else {
                this.S = dkbVar.D1;
                dkbVar.D1 = 3;
            }
        }
        HashSet H0 = dkb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            njb njbVar = (njb) arrayList.get(i3);
            if (njbVar != null) {
                byte b = njbVar.i;
                if (b > 0) {
                    njbVar.k = dkbVar.D1 == b;
                    njbVar.l = false;
                } else {
                    TLRPC.User user = njbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        njbVar.k = contains;
                        njbVar.l = !contains && H0.contains(Long.valueOf(njbVar.g.id));
                    } else {
                        TLRPC.Chat chat = njbVar.h;
                        if (chat != null) {
                            njbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            njbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            gg9 gg9Var = this.f;
            if (i4 >= gg9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = gg9Var.getChildAt(i4);
            if ((childAt instanceof ckb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                njb njbVar2 = (njb) arrayList.get(T);
                ckb ckbVar = (ckb) childAt;
                ckbVar.c(njbVar2.k || njbVar2.l, z);
                TLRPC.Chat chat2 = njbVar2.h;
                if (chat2 != null) {
                    ckbVar.b(z, dkbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (njbVar2.l && !njbVar2.k) {
                        r8 = 0.5f;
                    }
                    ckbVar.b(z, r8);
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
        tjb tjbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User X1;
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
        yb5 yb5Var = this.E;
        dkb dkbVar = this.a0;
        if (i3 != 0) {
            r78 r78Var = this.F;
            if (i3 == 1) {
                r78Var.e(ki6.M0(2131744130, null));
                r78Var.d(true);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744131, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                r78Var.e(ki6.M0(2131744125, null));
                r78Var.d(true);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744126, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                r78Var.e(ki6.M0(2131744123, null));
                r78Var.d(true);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744124, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                r78Var.e(ki6.M0(2131744134, null));
                r78Var.d(dkbVar.E1);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744135, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                r78Var.e(ki6.M0(2131744132, null));
                r78Var.d(true);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744133, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                r78Var.e(ki6.M0(2131744127, null));
                r78Var.d(true);
                ((pe0) r78Var.e).c(false, 0.0f);
                arrayList4.add(njb.d());
                arrayList4.add(njb.c());
                arrayList4.size();
                arrayList4.add(njb.e());
                arrayList4.add(njb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                yb5Var.setText(ki6.M0(2131744128, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = dkb.T1;
                        arrayList = new ArrayList();
                        oj7 s1 = oj7.s1(dkbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = si3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !wlc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (si3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !bf2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = dkbVar.O1 && (i4 == 3 || i4 == 6);
                        oj7 s12 = oj7.s1(dkbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = by2.r(dkbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (dkbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                by2.r(dkbVar.a).A(0L, false);
                            }
                            dkbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (si3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !wlc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && si3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !bf2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !wlc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = dkb.H0(arrayList8, hashMap2);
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
                                njb i13 = njb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    njb njbVar = new njb(3, true);
                                    njbVar.h = chat;
                                    njbVar.k = containsKey;
                                    int i17 = this.a;
                                    njbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(njbVar);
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
                                njb i19 = njb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                njb njbVar2 = new njb(3, true);
                                njbVar2.h = chat2;
                                njbVar2.k = containsKey2;
                                int i21 = this.a;
                                njbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(njbVar2);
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
                            arrayList4.add(new njb(5, false));
                            f += bm.M(150.0f);
                        }
                        gg9 gg9Var = this.f;
                        float measuredHeight = (gg9Var != null ? ((gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop()) - gg9Var.getPaddingBottom()) + (dkbVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            njb njbVar3 = new njb(-1, false);
                            njbVar3.p = (int) measuredHeight;
                            arrayList4.add(njbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                tjbVar = this.n;
                if (tjbVar != null) {
                    if (!z || dkbVar.D1 == 0) {
                        tjbVar.f();
                    } else {
                        tjbVar.E(arrayList3, arrayList4);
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
            tjbVar = this.n;
            if (tjbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        yb5Var.setVisibility(8);
        int i22 = dkb.T1;
        int i23 = dkbVar.a;
        ArrayList arrayList10 = dkbVar.n1;
        ArrayList arrayList11 = dkbVar.j1;
        HashSet hashSet = dkbVar.q1;
        ArrayList arrayList12 = dkbVar.m1;
        ArrayList arrayList13 = oj7.s1(i23).O1().T;
        njb njbVar4 = new njb(-1, false);
        njbVar4.o = 24;
        arrayList4.add(njbVar4);
        if (dkbVar.B1) {
            String M03 = ki6.M0(2131748507, null);
            njb njbVar5 = new njb(11, false);
            njbVar5.e = M03;
            arrayList4.add(njbVar5);
            njbVar4.o = bm.M(72.0f) + njbVar4.o;
        } else if (dkbVar.v1 && (dkbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = dkbVar.P1 ? ki6.M0(2131744129, null) : ki6.M0(dkbVar.A1 ? 2131744177 : 2131744118, null);
            if (dkbVar.A1) {
                G = ki6.M0(2131744178, null);
            } else {
                int i24 = dkbVar.G1;
                G = i24 != Integer.MAX_VALUE ? ki6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ki6.M0(2131744121, null);
            }
            njb njbVar6 = new njb(4, false);
            njbVar6.e = M04;
            njbVar6.f = G;
            arrayList4.add(njbVar6);
            njbVar4.o = bm.M(72.0f) + njbVar4.o;
        } else {
            String M05 = ki6.M0(dkbVar.A1 ? 2131744175 : 2131744075, null);
            njb njbVar7 = new njb(8, false);
            njbVar7.e = M05;
            arrayList4.add(njbVar7);
            njbVar4.o = bm.M(50.0f) + njbVar4.o;
            TLRPC.InputPeer inputPeer = dkbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                njb i25 = njb.i(ilc.h(dkbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                njbVar4.o = bm.M(62.0f) + njbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                njb i26 = njb.i(oj7.s1(dkbVar.a).X1(Long.valueOf(dkbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                njbVar4.o = bm.M(62.0f) + njbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = oj7.s1(dkbVar.a).M0(Long.valueOf(dkbVar.i1.channel_id));
                    njb njbVar8 = new njb(3, true);
                    njbVar8.h = M06;
                    njbVar8.k = false;
                    njbVar8.n = true;
                    arrayList4.add(njbVar8);
                    z5 = bf2.V(M06);
                    njbVar4.o = bm.M(104.0f) + njbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = oj7.s1(dkbVar.a).M0(Long.valueOf(dkbVar.i1.chat_id));
                    njb njbVar9 = new njb(3, true);
                    njbVar9.h = M07;
                    njbVar9.k = false;
                    njbVar9.n = true;
                    arrayList4.add(njbVar9);
                    njbVar4.o = bm.M(104.0f) + njbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                njb g = njb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                njbVar4.o = bm.M(12.0f) + njbVar4.o;
                if (z4) {
                    String M08 = ki6.M0(dkbVar.A1 ? 2131744174 : 2131744070, null);
                    njb njbVar10 = new njb(8, false);
                    njbVar10.e = M08;
                    arrayList4.add(njbVar10);
                    njbVar4.o = bm.M(40.0f) + njbVar4.o;
                }
                if (z4 || dkbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    njb h = njb.h(4, dkbVar.l1, dkbVar.D1 == 4);
                    arrayList4.add(h);
                    njbVar4.o = bm.M(56.0f) + njbVar4.o;
                    if (dkbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = dkbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = oj7.s1(dkbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = oj7.s1(dkbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    njb h2 = njb.h(2, arrayList12.size(), dkbVar.D1 == 2);
                    arrayList4.add(h2);
                    njbVar4.o = bm.M(56.0f) + njbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = oj7.s1(dkbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = dkbVar.C0();
                    njb h3 = njb.h(1, C0.size(), dkbVar.D1 == 1);
                    arrayList4.add(h3);
                    njbVar4.o = bm.M(56.0f) + njbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    njb h4 = njb.h(3, dkbVar.p1, dkbVar.D1 == 3);
                    arrayList4.add(h4);
                    njbVar4.o = bm.M(56.0f) + njbVar4.o;
                    if (dkbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = dkbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = oj7.s1(dkbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = oj7.s1(dkbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = oj7.s1(dkbVar.a).O1().N;
                    boolean z12 = dkbVar.A1;
                    arrayList4.add(njb.g(bm.Q2(i27 <= 0 ? ki6.M0(z12 ? 2131744185 : 2131744276, null) : ki6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), gyb.Rc, 0, new ojb(this, (byte) 3), dkbVar.H0)));
                    njbVar4.o = bm.M(80.0f) + njbVar4.o;
                }
                if (!dkbVar.P1) {
                    if (dkbVar.A1 && !dkbVar.B1) {
                        if (dkbVar.w1) {
                            arrayList4.add(njb.b(ki6.M0(2131748515, null), "", 5));
                            njbVar4.o = bm.M(50.0f) + njbVar4.o;
                            arrayList4.add(njb.b(ki6.M0(2131748521, null), "", 6));
                            njbVar4.o = bm.M(50.0f) + njbVar4.o;
                            arrayList4.add(njb.g(null));
                            njbVar4.o = bm.M(12.0f) + njbVar4.o;
                        } else {
                            arrayList4.add(njb.b(ki6.M0(2131748520, null), "", 5));
                            njbVar4.o = bm.M(50.0f) + njbVar4.o;
                            arrayList4.add(njb.g(ki6.M0(2131748519, null)));
                            njbVar4.o = bm.M(30.0f) + njbVar4.o;
                        }
                    }
                    if (dkbVar.A1) {
                        String M09 = ki6.M0(2131744187, null);
                        boolean z13 = dkbVar.r1;
                        njb njbVar11 = new njb(7, false);
                        njbVar11.c = (byte) 2;
                        njbVar11.e = M09;
                        njbVar11.k = z13;
                        arrayList4.add(njbVar11);
                        njbVar4.o = bm.M(50.0f) + njbVar4.o;
                    }
                    if (!dkbVar.B1) {
                        String M010 = ki6.M0(2131744289, null);
                        boolean z14 = dkbVar.s1;
                        njb njbVar12 = new njb(7, false);
                        njbVar12.c = (byte) 0;
                        njbVar12.e = M010;
                        njbVar12.k = z14;
                        arrayList4.add(njbVar12);
                        njbVar4.o = bm.M(50.0f) + njbVar4.o;
                    }
                    if (!dkbVar.A1 && !dkbVar.B1) {
                        String M011 = ki6.M0(z4 ? 2131744215 : z5 ? 2131744214 : 2131744209, null);
                        boolean z15 = dkbVar.t1;
                        njb njbVar13 = new njb(7, false);
                        njbVar13.c = (byte) 1;
                        njbVar13.e = M011;
                        njbVar13.k = z15;
                        arrayList4.add(njbVar13);
                        njbVar4.o = bm.M(50.0f) + njbVar4.o;
                    }
                }
                z6 = dkbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || dkbVar.B1) {
                    arrayList4.add(njb.g(null));
                    njbVar4.o = bm.M(12.0f) + njbVar4.o;
                } else if (!dkbVar.P1 && dkbVar.u1 && dkbVar.S1 != null) {
                    if (z6) {
                        G3 = ki6.M0(z4 ? 2131744180 : z5 ? 2131744182 : 2131744181, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = dkbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ki6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(njb.g(G3));
                    njbVar4.o = bm.M(f2) + njbVar4.o;
                }
                if (dkbVar.t1 || dkbVar.A1 || dkbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = dkbVar.i1;
                    long m = inputPeer2 != null ? si3.m(inputPeer2) : ilc.h(dkbVar.a).e();
                    oj7.s1(dkbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ki6.M0(2131744346, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                yfb b = oj7.s1(dkbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ki6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(njb.b(ki6.M0(2131744368, null), sb, 1));
                    njbVar4.o = bm.M(50.0f) + njbVar4.o;
                }
                if (!dkbVar.P1 && ((!dkbVar.u1 || dkbVar.S1 == null) && !(z8 = dkbVar.A1) && !dkbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = dkbVar.G1;
                        G2 = ki6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ki6.M0(z4 ? 2131744180 : z7 ? 2131744182 : 2131744181, null);
                    }
                    arrayList4.add(njb.g(G2));
                    njbVar4.o = bm.M(f2) + njbVar4.o;
                }
                if (dkbVar.t1 && dkbVar.u1 && dkbVar.S1 != null) {
                    String M012 = ki6.M0(2131744233, null);
                    BitmapDrawable bitmapDrawable = dkbVar.R1;
                    njb njbVar14 = new njb(9, false);
                    njbVar14.e = M012;
                    njbVar14.d = bitmapDrawable;
                    njbVar14.q = (byte) 0;
                    arrayList4.add(njbVar14);
                    njbVar4.o = bm.M(50.0f) + njbVar4.o;
                    arrayList4.add(njb.g(ki6.M0(2131744232, null)));
                    njbVar4.o = bm.M(72.0f) + njbVar4.o;
                }
                if (dkbVar.B1) {
                    arrayList4.add(njb.b(ki6.M0(2131748515, null), "", 5));
                    njbVar4.o = bm.M(50.0f) + njbVar4.o;
                    arrayList4.add(njb.g(null));
                    njbVar4.o = bm.M(52.0f) + njbVar4.o;
                }
                if (dkbVar.A1 && dkbVar.r1) {
                    String M013 = ki6.M0(2131748524, null);
                    njb njbVar15 = new njb(8, false);
                    njbVar15.e = M013;
                    arrayList4.add(njbVar15);
                    njbVar4.o = bm.M(40.0f) + njbVar4.o;
                    njb njbVar16 = new njb(10, false);
                    njbVar16.q = (byte) 8;
                    arrayList4.add(njbVar16);
                    njbVar4.o = bm.M(75.0f) + njbVar4.o;
                    arrayList4.add(njb.g(ki6.M0(2131748522, null)));
                    njbVar4.o = bm.M(50.0f) + njbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            njb g2 = njb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            njbVar4.o = bm.M(12.0f) + njbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!dkbVar.P1) {
            }
            z6 = dkbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(njb.g(null));
            njbVar4.o = bm.M(12.0f) + njbVar4.o;
            if (dkbVar.t1) {
            }
            z7 = z5;
            if (!dkbVar.P1) {
                if (z8) {
                }
                arrayList4.add(njb.g(G2));
                njbVar4.o = bm.M(f2) + njbVar4.o;
            }
            if (dkbVar.t1) {
                String M0122 = ki6.M0(2131744233, null);
                BitmapDrawable bitmapDrawable2 = dkbVar.R1;
                njb njbVar142 = new njb(9, false);
                njbVar142.e = M0122;
                njbVar142.d = bitmapDrawable2;
                njbVar142.q = (byte) 0;
                arrayList4.add(njbVar142);
                njbVar4.o = bm.M(50.0f) + njbVar4.o;
                arrayList4.add(njb.g(ki6.M0(2131744232, null)));
                njbVar4.o = bm.M(72.0f) + njbVar4.o;
            }
            if (dkbVar.B1) {
            }
            if (dkbVar.A1) {
                String M0132 = ki6.M0(2131748524, null);
                njb njbVar152 = new njb(8, false);
                njbVar152.e = M0132;
                arrayList4.add(njbVar152);
                njbVar4.o = bm.M(40.0f) + njbVar4.o;
                njb njbVar162 = new njb(10, false);
                njbVar162.q = (byte) 8;
                arrayList4.add(njbVar162);
                njbVar4.o = bm.M(75.0f) + njbVar4.o;
                arrayList4.add(njb.g(ki6.M0(2131748522, null)));
                njbVar4.o = bm.M(50.0f) + njbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!dkbVar.P1) {
        }
        z6 = dkbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(njb.g(null));
        njbVar4.o = bm.M(12.0f) + njbVar4.o;
        if (dkbVar.t1) {
        }
        z7 = z5;
        if (!dkbVar.P1) {
        }
        if (dkbVar.t1) {
        }
        if (dkbVar.B1) {
        }
        if (dkbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        tjbVar = this.n;
        if (tjbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        yb5 yb5Var = this.E;
        if (yb5Var == null) {
            return;
        }
        byte b = 0;
        if (dkb.H0(this.c, this.d).size() > 0) {
            yb5Var.a(ki6.M0(2131743188, null), new qjb(this, b));
            return;
        }
        if (z) {
            yb5Var.setRightText(null);
            return;
        }
        mj mjVar = yb5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        rjb rjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = dkb.H0(this.c, this.d);
        int i = this.a;
        dkb dkbVar = this.a0;
        if (i == 3) {
            dkbVar.p1 = H0.size();
        } else if (i == 4) {
            dkbVar.l1 = H0.size();
        }
        oj7 s1 = oj7.s1(dkbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            rjbVar = this.y;
            ArrayList arrayList4 = rjbVar.e;
            arrayList = rjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            lj5 lj5Var = (lj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(lj5Var.getUid()))) {
                arrayList2.add(lj5Var);
            }
            i2++;
        }
        Iterator it = H0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object X1 = longValue >= 0 ? s1.X1(l) : s1.M0(l);
                    if (X1 != null) {
                        lj5 lj5Var2 = new lj5(getContext(), X1, null, true, dkbVar.H0);
                        lj5Var2.setOnClickListener(this);
                        arrayList3.add(lj5Var2);
                    }
                } else if (((lj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        bca bcaVar = rjbVar.d;
        ArrayList arrayList5 = bcaVar.e;
        ArrayList arrayList6 = bcaVar.d;
        ArrayList arrayList7 = bcaVar.f;
        akb akbVar = (akb) bcaVar.n;
        akbVar.I = true;
        ArrayList arrayList8 = akbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = bcaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((lj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        bcaVar.c();
        if (z) {
            bcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            bcaVar.b = animatorSet;
            animatorSet.addListener(new zjb(bcaVar, arrayList2, objArr == true ? 1 : 0));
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
                lj5 lj5Var3 = (lj5) arrayList2.get(i5);
                arrayList5.add(lj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, (Property<lj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, (Property<lj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, (Property<lj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                lj5 lj5Var4 = (lj5) arrayList3.get(i6);
                arrayList6.add(lj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, (Property<lj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, (Property<lj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, (Property<lj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                bcaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            bcaVar.b = null;
            bcaVar.c = false;
            akbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            bcaVar.addView((View) arrayList3.get(i8));
        }
        bcaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        rjb rjbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            rjbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = rjbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new gaa(this, (byte) 29));
            this.Q.addListener(new kcb(this, (byte) 6));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        r78 r78Var = this.F;
        if (!z3) {
            r78Var.setVisibility(8);
            return;
        }
        r78Var.setVisibility(0);
        float f = -r78Var.getHeight();
        int i = 0;
        while (true) {
            gg9 gg9Var = this.f;
            if (i >= gg9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = gg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((pe0) r78Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        r78Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = dkb.T1;
        uv7.f(this.a0.a).b(this, uv7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rjb rjbVar = this.y;
        if (!rjbVar.e.contains(view)) {
            return;
        }
        lj5 lj5Var = (lj5) view;
        if (!lj5Var.E) {
            lj5 lj5Var2 = rjbVar.f;
            if (lj5Var2 != null) {
                lj5Var2.a();
                rjbVar.f = null;
            }
            rjbVar.f = lj5Var;
            lj5Var.b();
            return;
        }
        rjbVar.f = null;
        bca bcaVar = rjbVar.d;
        akb akbVar = (akb) bcaVar.n;
        akbVar.I = true;
        akbVar.e.remove(lj5Var);
        lj5Var.setOnClickListener(null);
        bcaVar.c();
        bcaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        bcaVar.b = animatorSet;
        animatorSet.addListener(new c98((Object) bcaVar, (Object) lj5Var, (byte) 20));
        ArrayList arrayList = bcaVar.h;
        arrayList.clear();
        arrayList.add(lj5Var);
        ArrayList arrayList2 = bcaVar.d;
        arrayList2.clear();
        bcaVar.e.clear();
        arrayList2.add(lj5Var);
        ArrayList arrayList3 = bcaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.ALPHA, 1.0f, 0.0f));
        bcaVar.requestLayout();
        long uid = lj5Var.getUid();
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
        int i = dkb.T1;
        uv7.f(this.a0.a).n(this, uv7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = dkb.T1;
        dkb dkbVar = this.a0;
        int i4 = dkbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = dkbVar.d;
        vjb vjbVar = this.r;
        gg9 gg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (dkbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > gg9Var.getPaddingTop()) {
                sb6 sb6Var = new sb6(getContext(), 2, 0.7f);
                sb6Var.a = 1;
                sb6Var.p = -bm.M(56.0f);
                this.h.v0(sb6Var);
            }
            int i5 = this.a;
            boolean z3 = dkbVar.d;
            View view = this.s;
            if (i5 == 0) {
                vjbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(dkbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = vjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                vjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ujb(vjbVar, (byte) 1));
                vjbVar.d.addListener(new kcb(vjbVar, (byte) 7));
                vjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = vjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                vjbVar.d.start();
                view.setTranslationY(dkbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new ojb(this, b)).start();
            }
            this.W = dkbVar.d;
        }
        gg9Var.setPadding(0, 0, 0, vjbVar.getMeasuredHeight());
    }
}
