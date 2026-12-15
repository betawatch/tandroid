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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vjb extends FrameLayout implements View.OnClickListener, ov7 {
    public final vb5 E;
    public final p78 F;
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
    public final /* synthetic */ bkb a0;
    public final uo6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final eg9 f;
    public final ob6 h;
    public final rjb n;
    public final tjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final pjb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjb(bkb bkbVar, Context context) {
        super(context);
        this.a0 = bkbVar;
        this.b = new uo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = bkb.T1;
        vb5 vb5Var = new vb5(context, bkbVar.H0);
        this.E = vb5Var;
        pjb pjbVar = new pjb(this, context, bkbVar.H0, new mjb(this, (byte) 4));
        this.y = pjbVar;
        int i2 = eyb.b5;
        gzb.h(i2, bkbVar.H0, pjbVar);
        pjbVar.setOnSearchTextChange(new njb(this, (byte) 3));
        p78 p78Var = new p78(context, bkbVar.H0);
        this.F = p78Var;
        p78Var.h = new mjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j3f.e(-1, -1, sv7.D1));
        eg9 eg9Var = new eg9(context, bkbVar.H0);
        this.f = eg9Var;
        eg9Var.setClipToPadding(false);
        eg9Var.setTranslateSelector(true);
        byte b = 2;
        rjb rjbVar = new rjb(this, context, bkbVar.H0, pjbVar, new te8(bkbVar, b));
        this.n = rjbVar;
        eg9Var.setAdapter(rjbVar);
        rjbVar.h = eg9Var;
        ob6 ob6Var = new ob6();
        this.h = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setOnScrollListener(new e72(this, b));
        eg9Var.setOnItemClickListener(new y0a(this, context, (byte) 9));
        frameLayout.addView(eg9Var, j3f.c(-1.0f, -1));
        qjb qjbVar = new qjb(this);
        qjbVar.n(350L);
        qjbVar.o(f73.h);
        qjbVar.C = false;
        qjbVar.m = false;
        eg9Var.setItemAnimator(qjbVar);
        frameLayout.addView(pjbVar, j3f.e(-1, -2, 55));
        frameLayout.addView(vb5Var, j3f.e(-1, 32, 55));
        addView(p78Var, j3f.e(-1, -2, 55));
        tjb tjbVar = new tjb(this, context);
        this.r = tjbVar;
        tjbVar.setClickable(true);
        tjbVar.setOrientation(1);
        tjbVar.setPadding(bm.M(10.0f) + bkbVar.s0, bm.M(10.0f), bm.M(10.0f) + bkbVar.s0, bm.M(10.0f));
        gzb.h(i2, bkbVar.H0, tjbVar);
        o61 o61Var = new o61(bkbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ojb(this, (byte) 1));
        o61Var.f();
        tjbVar.addView(o61Var, j3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(bkbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ojb(this, b));
        o61Var2.f();
        tjbVar.addView(o61Var2, j3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        gzb.h(i2, bkbVar.H0, view);
        addView(view, j3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(tjbVar, j3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.L3(tlc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || qs9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.L3(tlc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || qs9.s(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || qs9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || qs9.s(" ", str, lowerCase4)) {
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
            int i = bkb.T1;
            arrayList.addAll(mj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                uo6 uo6Var = this.b;
                if (i2 >= uo6Var.m()) {
                    break;
                }
                long j = uo6Var.j(i2);
                if (!((Boolean) uo6Var.n(i2)).booleanValue()) {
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
        bkb bkbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(bkbVar.j1);
            hashMap.putAll(bkbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(bkbVar.z1);
        } else if (i == 1) {
            int i2 = bkb.T1;
            ArrayList C0 = bkbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = eaf.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(bkbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(bkbVar.n1);
            hashMap.putAll(bkbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        pjb pjbVar = this.y;
        pjbVar.setText("");
        pjbVar.setVisibility(i == 0 ? 8 : 0);
        pjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        eg9 eg9Var = this.f;
        if (i4 != 0) {
            eg9Var.A0(0);
        }
        eg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            eg9 eg9Var = this.f;
            if (i >= eg9Var.getChildCount()) {
                return f;
            }
            View childAt = eg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != sv7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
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
        bkb bkbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = bkb.T1;
                TLRPC.User X1 = mj7.s1(bkbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !tlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = bkb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bkbVar.H0, context);
            alertDialog$Builder.a.U = ii6.M0(2131744095, null);
            dt8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = bkb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bkbVar.H0, context2);
        alertDialog$Builder2.a.U = ii6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ii6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        dt8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        bkb bkbVar = this.a0;
        o61 o61Var = this.x;
        int i2 = 0;
        o61 o61Var2 = this.w;
        if (i == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (bkbVar.B1) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
            } else if (bkbVar.P1) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
            } else {
                int i3 = bkbVar.y1;
                if (i3 == 1) {
                    o61Var2.i(ii6.M0(bkbVar.A1 ? 2131744176 : 2131744115, null), z, true);
                } else {
                    o61Var2.i(ii6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ii6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        tjb tjbVar = this.r;
        if (i == 3) {
            int size = bkb.H0(arrayList, this.d).size();
            bkbVar.p1 = size;
            o61Var2.i(ii6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            tjbVar.a(size <= 0, z);
            o61Var2.c(size, z);
            o61Var2.setEnabled(size > 0);
            o61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(ii6.M0(2131744116, null), z, true);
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
                int size2 = bkb.H0(bkbVar.j1, bkbVar.k1).size();
                bkbVar.l1 = size2;
                o61Var2.i(ii6.M0(2131744111, null), z, true);
                o61Var2.setShowZero(false);
                tjbVar.a(false, z);
                o61Var2.c(size2, z);
                o61Var2.setEnabled(true);
                o61Var.setVisibility(8);
                return;
            }
            return;
        }
        o61Var2.setShowZero(false);
        o61Var2.setEnabled(true);
        o61Var2.i(ii6.M0(2131744110, null), z, true);
        int i4 = bkb.T1;
        cgb O1 = mj7.s1(bkbVar.a).O1();
        if (!O1.O) {
            while (true) {
                uo6 uo6Var = this.b;
                if (i2 >= uo6Var.m()) {
                    break;
                }
                long j = uo6Var.j(i2);
                ((Boolean) uo6Var.n(i2)).getClass();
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
        bkb bkbVar = this.a0;
        ArrayList arrayList2 = bkbVar.z1;
        HashMap hashMap = bkbVar.o1;
        ArrayList arrayList3 = bkbVar.n1;
        ArrayList arrayList4 = bkbVar.m1;
        HashMap hashMap2 = bkbVar.k1;
        ArrayList arrayList5 = bkbVar.j1;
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
        if (this.a == 3 && (bkbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    bkbVar.D1 = i2;
                }
            } else {
                this.S = bkbVar.D1;
                bkbVar.D1 = 3;
            }
        }
        HashSet H0 = bkb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            ljb ljbVar = (ljb) arrayList.get(i3);
            if (ljbVar != null) {
                byte b = ljbVar.i;
                if (b > 0) {
                    ljbVar.k = bkbVar.D1 == b;
                    ljbVar.l = false;
                } else {
                    TLRPC.User user = ljbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        ljbVar.k = contains;
                        ljbVar.l = !contains && H0.contains(Long.valueOf(ljbVar.g.id));
                    } else {
                        TLRPC.Chat chat = ljbVar.h;
                        if (chat != null) {
                            ljbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            ljbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            eg9 eg9Var = this.f;
            if (i4 >= eg9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = eg9Var.getChildAt(i4);
            if ((childAt instanceof akb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                ljb ljbVar2 = (ljb) arrayList.get(T);
                akb akbVar = (akb) childAt;
                akbVar.c(ljbVar2.k || ljbVar2.l, z);
                TLRPC.Chat chat2 = ljbVar2.h;
                if (chat2 != null) {
                    akbVar.b(z, bkbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (ljbVar2.l && !ljbVar2.k) {
                        r8 = 0.5f;
                    }
                    akbVar.b(z, r8);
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
        rjb rjbVar;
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
        vb5 vb5Var = this.E;
        bkb bkbVar = this.a0;
        if (i3 != 0) {
            p78 p78Var = this.F;
            if (i3 == 1) {
                p78Var.e(ii6.M0(2131744130, null));
                p78Var.d(true);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744131, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                p78Var.e(ii6.M0(2131744125, null));
                p78Var.d(true);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744126, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                p78Var.e(ii6.M0(2131744123, null));
                p78Var.d(true);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744124, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                p78Var.e(ii6.M0(2131744134, null));
                p78Var.d(bkbVar.E1);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744135, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                p78Var.e(ii6.M0(2131744132, null));
                p78Var.d(true);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744133, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                p78Var.e(ii6.M0(2131744127, null));
                p78Var.d(true);
                ((pe0) p78Var.e).c(false, 0.0f);
                arrayList4.add(ljb.d());
                arrayList4.add(ljb.c());
                arrayList4.size();
                arrayList4.add(ljb.e());
                arrayList4.add(ljb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                vb5Var.setText(ii6.M0(2131744128, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = bkb.T1;
                        arrayList = new ArrayList();
                        mj7 s1 = mj7.s1(bkbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = si3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !tlc.D(X12)) {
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
                        boolean z10 = bkbVar.O1 && (i4 == 3 || i4 == 6);
                        mj7 s12 = mj7.s1(bkbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = by2.r(bkbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (bkbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                by2.r(bkbVar.a).A(0L, false);
                            }
                            bkbVar.Q1 = true;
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
                                if (X13 != null && !X13.bot && X13.id != 777000 && !tlc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !tlc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = bkb.H0(arrayList8, hashMap2);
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
                                ljb i13 = ljb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    ljb ljbVar = new ljb(3, true);
                                    ljbVar.h = chat;
                                    ljbVar.k = containsKey;
                                    int i17 = this.a;
                                    ljbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(ljbVar);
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
                                ljb i19 = ljb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                ljb ljbVar2 = new ljb(3, true);
                                ljbVar2.h = chat2;
                                ljbVar2.k = containsKey2;
                                int i21 = this.a;
                                ljbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(ljbVar2);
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
                            arrayList4.add(new ljb(5, false));
                            f += bm.M(150.0f);
                        }
                        eg9 eg9Var = this.f;
                        float measuredHeight = (eg9Var != null ? ((eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop()) - eg9Var.getPaddingBottom()) + (bkbVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            ljb ljbVar3 = new ljb(-1, false);
                            ljbVar3.p = (int) measuredHeight;
                            arrayList4.add(ljbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                rjbVar = this.n;
                if (rjbVar != null) {
                    if (!z || bkbVar.D1 == 0) {
                        rjbVar.f();
                    } else {
                        rjbVar.E(arrayList3, arrayList4);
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
            rjbVar = this.n;
            if (rjbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        vb5Var.setVisibility(8);
        int i22 = bkb.T1;
        int i23 = bkbVar.a;
        ArrayList arrayList10 = bkbVar.n1;
        ArrayList arrayList11 = bkbVar.j1;
        HashSet hashSet = bkbVar.q1;
        ArrayList arrayList12 = bkbVar.m1;
        ArrayList arrayList13 = mj7.s1(i23).O1().T;
        ljb ljbVar4 = new ljb(-1, false);
        ljbVar4.o = 24;
        arrayList4.add(ljbVar4);
        if (bkbVar.B1) {
            String M03 = ii6.M0(2131748507, null);
            ljb ljbVar5 = new ljb(11, false);
            ljbVar5.e = M03;
            arrayList4.add(ljbVar5);
            ljbVar4.o = bm.M(72.0f) + ljbVar4.o;
        } else if (bkbVar.v1 && (bkbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = bkbVar.P1 ? ii6.M0(2131744129, null) : ii6.M0(bkbVar.A1 ? 2131744177 : 2131744118, null);
            if (bkbVar.A1) {
                G = ii6.M0(2131744178, null);
            } else {
                int i24 = bkbVar.G1;
                G = i24 != Integer.MAX_VALUE ? ii6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ii6.M0(2131744121, null);
            }
            ljb ljbVar6 = new ljb(4, false);
            ljbVar6.e = M04;
            ljbVar6.f = G;
            arrayList4.add(ljbVar6);
            ljbVar4.o = bm.M(72.0f) + ljbVar4.o;
        } else {
            String M05 = ii6.M0(bkbVar.A1 ? 2131744175 : 2131744075, null);
            ljb ljbVar7 = new ljb(8, false);
            ljbVar7.e = M05;
            arrayList4.add(ljbVar7);
            ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
            TLRPC.InputPeer inputPeer = bkbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                ljb i25 = ljb.i(glc.h(bkbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                ljbVar4.o = bm.M(62.0f) + ljbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ljb i26 = ljb.i(mj7.s1(bkbVar.a).X1(Long.valueOf(bkbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                ljbVar4.o = bm.M(62.0f) + ljbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = mj7.s1(bkbVar.a).M0(Long.valueOf(bkbVar.i1.channel_id));
                    ljb ljbVar8 = new ljb(3, true);
                    ljbVar8.h = M06;
                    ljbVar8.k = false;
                    ljbVar8.n = true;
                    arrayList4.add(ljbVar8);
                    z5 = bf2.V(M06);
                    ljbVar4.o = bm.M(104.0f) + ljbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = mj7.s1(bkbVar.a).M0(Long.valueOf(bkbVar.i1.chat_id));
                    ljb ljbVar9 = new ljb(3, true);
                    ljbVar9.h = M07;
                    ljbVar9.k = false;
                    ljbVar9.n = true;
                    arrayList4.add(ljbVar9);
                    ljbVar4.o = bm.M(104.0f) + ljbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                ljb g = ljb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
                if (z4) {
                    String M08 = ii6.M0(bkbVar.A1 ? 2131744174 : 2131744070, null);
                    ljb ljbVar10 = new ljb(8, false);
                    ljbVar10.e = M08;
                    arrayList4.add(ljbVar10);
                    ljbVar4.o = bm.M(40.0f) + ljbVar4.o;
                }
                if (z4 || bkbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    ljb h = ljb.h(4, bkbVar.l1, bkbVar.D1 == 4);
                    arrayList4.add(h);
                    ljbVar4.o = bm.M(56.0f) + ljbVar4.o;
                    if (bkbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = bkbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = mj7.s1(bkbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = mj7.s1(bkbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    ljb h2 = ljb.h(2, arrayList12.size(), bkbVar.D1 == 2);
                    arrayList4.add(h2);
                    ljbVar4.o = bm.M(56.0f) + ljbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = mj7.s1(bkbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = bkbVar.C0();
                    ljb h3 = ljb.h(1, C0.size(), bkbVar.D1 == 1);
                    arrayList4.add(h3);
                    ljbVar4.o = bm.M(56.0f) + ljbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    ljb h4 = ljb.h(3, bkbVar.p1, bkbVar.D1 == 3);
                    arrayList4.add(h4);
                    ljbVar4.o = bm.M(56.0f) + ljbVar4.o;
                    if (bkbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = bkbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = mj7.s1(bkbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = mj7.s1(bkbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = mj7.s1(bkbVar.a).O1().N;
                    boolean z12 = bkbVar.A1;
                    arrayList4.add(ljb.g(bm.Q2(i27 <= 0 ? ii6.M0(z12 ? 2131744185 : 2131744276, null) : ii6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), eyb.Rc, 0, new mjb(this, (byte) 3), bkbVar.H0)));
                    ljbVar4.o = bm.M(80.0f) + ljbVar4.o;
                }
                if (!bkbVar.P1) {
                    if (bkbVar.A1 && !bkbVar.B1) {
                        if (bkbVar.w1) {
                            arrayList4.add(ljb.b(ii6.M0(2131748515, null), "", 5));
                            ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                            arrayList4.add(ljb.b(ii6.M0(2131748521, null), "", 6));
                            ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                            arrayList4.add(ljb.g(null));
                            ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
                        } else {
                            arrayList4.add(ljb.b(ii6.M0(2131748520, null), "", 5));
                            ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                            arrayList4.add(ljb.g(ii6.M0(2131748519, null)));
                            ljbVar4.o = bm.M(30.0f) + ljbVar4.o;
                        }
                    }
                    if (bkbVar.A1) {
                        String M09 = ii6.M0(2131744187, null);
                        boolean z13 = bkbVar.r1;
                        ljb ljbVar11 = new ljb(7, false);
                        ljbVar11.c = (byte) 2;
                        ljbVar11.e = M09;
                        ljbVar11.k = z13;
                        arrayList4.add(ljbVar11);
                        ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                    }
                    if (!bkbVar.B1) {
                        String M010 = ii6.M0(2131744289, null);
                        boolean z14 = bkbVar.s1;
                        ljb ljbVar12 = new ljb(7, false);
                        ljbVar12.c = (byte) 0;
                        ljbVar12.e = M010;
                        ljbVar12.k = z14;
                        arrayList4.add(ljbVar12);
                        ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                    }
                    if (!bkbVar.A1 && !bkbVar.B1) {
                        String M011 = ii6.M0(z4 ? 2131744215 : z5 ? 2131744214 : 2131744209, null);
                        boolean z15 = bkbVar.t1;
                        ljb ljbVar13 = new ljb(7, false);
                        ljbVar13.c = (byte) 1;
                        ljbVar13.e = M011;
                        ljbVar13.k = z15;
                        arrayList4.add(ljbVar13);
                        ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                    }
                }
                z6 = bkbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || bkbVar.B1) {
                    arrayList4.add(ljb.g(null));
                    ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
                } else if (!bkbVar.P1 && bkbVar.u1 && bkbVar.S1 != null) {
                    if (z6) {
                        G3 = ii6.M0(z4 ? 2131744180 : z5 ? 2131744182 : 2131744181, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = bkbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ii6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(ljb.g(G3));
                    ljbVar4.o = bm.M(f2) + ljbVar4.o;
                }
                if (bkbVar.t1 || bkbVar.A1 || bkbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = bkbVar.i1;
                    long m = inputPeer2 != null ? si3.m(inputPeer2) : glc.h(bkbVar.a).e();
                    mj7.s1(bkbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ii6.M0(2131744346, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                wfb b = mj7.s1(bkbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ii6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(ljb.b(ii6.M0(2131744368, null), sb, 1));
                    ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                }
                if (!bkbVar.P1 && ((!bkbVar.u1 || bkbVar.S1 == null) && !(z8 = bkbVar.A1) && !bkbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = bkbVar.G1;
                        G2 = ii6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ii6.M0(z4 ? 2131744180 : z7 ? 2131744182 : 2131744181, null);
                    }
                    arrayList4.add(ljb.g(G2));
                    ljbVar4.o = bm.M(f2) + ljbVar4.o;
                }
                if (bkbVar.t1 && bkbVar.u1 && bkbVar.S1 != null) {
                    String M012 = ii6.M0(2131744233, null);
                    BitmapDrawable bitmapDrawable = bkbVar.R1;
                    ljb ljbVar14 = new ljb(9, false);
                    ljbVar14.e = M012;
                    ljbVar14.d = bitmapDrawable;
                    ljbVar14.q = (byte) 0;
                    arrayList4.add(ljbVar14);
                    ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                    arrayList4.add(ljb.g(ii6.M0(2131744232, null)));
                    ljbVar4.o = bm.M(72.0f) + ljbVar4.o;
                }
                if (bkbVar.B1) {
                    arrayList4.add(ljb.b(ii6.M0(2131748515, null), "", 5));
                    ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                    arrayList4.add(ljb.g(null));
                    ljbVar4.o = bm.M(52.0f) + ljbVar4.o;
                }
                if (bkbVar.A1 && bkbVar.r1) {
                    String M013 = ii6.M0(2131748524, null);
                    ljb ljbVar15 = new ljb(8, false);
                    ljbVar15.e = M013;
                    arrayList4.add(ljbVar15);
                    ljbVar4.o = bm.M(40.0f) + ljbVar4.o;
                    ljb ljbVar16 = new ljb(10, false);
                    ljbVar16.q = (byte) 8;
                    arrayList4.add(ljbVar16);
                    ljbVar4.o = bm.M(75.0f) + ljbVar4.o;
                    arrayList4.add(ljb.g(ii6.M0(2131748522, null)));
                    ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            ljb g2 = ljb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!bkbVar.P1) {
            }
            z6 = bkbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(ljb.g(null));
            ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
            if (bkbVar.t1) {
            }
            z7 = z5;
            if (!bkbVar.P1) {
                if (z8) {
                }
                arrayList4.add(ljb.g(G2));
                ljbVar4.o = bm.M(f2) + ljbVar4.o;
            }
            if (bkbVar.t1) {
                String M0122 = ii6.M0(2131744233, null);
                BitmapDrawable bitmapDrawable2 = bkbVar.R1;
                ljb ljbVar142 = new ljb(9, false);
                ljbVar142.e = M0122;
                ljbVar142.d = bitmapDrawable2;
                ljbVar142.q = (byte) 0;
                arrayList4.add(ljbVar142);
                ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
                arrayList4.add(ljb.g(ii6.M0(2131744232, null)));
                ljbVar4.o = bm.M(72.0f) + ljbVar4.o;
            }
            if (bkbVar.B1) {
            }
            if (bkbVar.A1) {
                String M0132 = ii6.M0(2131748524, null);
                ljb ljbVar152 = new ljb(8, false);
                ljbVar152.e = M0132;
                arrayList4.add(ljbVar152);
                ljbVar4.o = bm.M(40.0f) + ljbVar4.o;
                ljb ljbVar162 = new ljb(10, false);
                ljbVar162.q = (byte) 8;
                arrayList4.add(ljbVar162);
                ljbVar4.o = bm.M(75.0f) + ljbVar4.o;
                arrayList4.add(ljb.g(ii6.M0(2131748522, null)));
                ljbVar4.o = bm.M(50.0f) + ljbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!bkbVar.P1) {
        }
        z6 = bkbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(ljb.g(null));
        ljbVar4.o = bm.M(12.0f) + ljbVar4.o;
        if (bkbVar.t1) {
        }
        z7 = z5;
        if (!bkbVar.P1) {
        }
        if (bkbVar.t1) {
        }
        if (bkbVar.B1) {
        }
        if (bkbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        rjbVar = this.n;
        if (rjbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        vb5 vb5Var = this.E;
        if (vb5Var == null) {
            return;
        }
        byte b = 0;
        if (bkb.H0(this.c, this.d).size() > 0) {
            vb5Var.a(ii6.M0(2131743188, null), new ojb(this, b));
            return;
        }
        if (z) {
            vb5Var.setRightText(null);
            return;
        }
        mj mjVar = vb5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        pjb pjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = bkb.H0(this.c, this.d);
        int i = this.a;
        bkb bkbVar = this.a0;
        if (i == 3) {
            bkbVar.p1 = H0.size();
        } else if (i == 4) {
            bkbVar.l1 = H0.size();
        }
        mj7 s1 = mj7.s1(bkbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            pjbVar = this.y;
            ArrayList arrayList4 = pjbVar.e;
            arrayList = pjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            jj5 jj5Var = (jj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(jj5Var.getUid()))) {
                arrayList2.add(jj5Var);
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
                        jj5 jj5Var2 = new jj5(getContext(), X1, null, true, bkbVar.H0);
                        jj5Var2.setOnClickListener(this);
                        arrayList3.add(jj5Var2);
                    }
                } else if (((jj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        zba zbaVar = pjbVar.d;
        ArrayList arrayList5 = zbaVar.e;
        ArrayList arrayList6 = zbaVar.d;
        ArrayList arrayList7 = zbaVar.f;
        yjb yjbVar = (yjb) zbaVar.n;
        yjbVar.I = true;
        ArrayList arrayList8 = yjbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = zbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((jj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        zbaVar.c();
        if (z) {
            zbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            zbaVar.b = animatorSet;
            animatorSet.addListener(new xjb(zbaVar, arrayList2, objArr == true ? 1 : 0));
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
                jj5 jj5Var3 = (jj5) arrayList2.get(i5);
                arrayList5.add(jj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                jj5 jj5Var4 = (jj5) arrayList3.get(i6);
                arrayList6.add(jj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                zbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            zbaVar.b = null;
            zbaVar.c = false;
            yjbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            zbaVar.addView((View) arrayList3.get(i8));
        }
        zbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        pjb pjbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            pjbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = pjbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new eaa(this, (byte) 29));
            this.Q.addListener(new icb(this, (byte) 6));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        p78 p78Var = this.F;
        if (!z3) {
            p78Var.setVisibility(8);
            return;
        }
        p78Var.setVisibility(0);
        float f = -p78Var.getHeight();
        int i = 0;
        while (true) {
            eg9 eg9Var = this.f;
            if (i >= eg9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = eg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((pe0) p78Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        p78Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bkb.T1;
        sv7.f(this.a0.a).b(this, sv7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pjb pjbVar = this.y;
        if (!pjbVar.e.contains(view)) {
            return;
        }
        jj5 jj5Var = (jj5) view;
        if (!jj5Var.E) {
            jj5 jj5Var2 = pjbVar.f;
            if (jj5Var2 != null) {
                jj5Var2.a();
                pjbVar.f = null;
            }
            pjbVar.f = jj5Var;
            jj5Var.b();
            return;
        }
        pjbVar.f = null;
        zba zbaVar = pjbVar.d;
        yjb yjbVar = (yjb) zbaVar.n;
        yjbVar.I = true;
        yjbVar.e.remove(jj5Var);
        jj5Var.setOnClickListener(null);
        zbaVar.c();
        zbaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        zbaVar.b = animatorSet;
        animatorSet.addListener(new a98((Object) zbaVar, (Object) jj5Var, (byte) 20));
        ArrayList arrayList = zbaVar.h;
        arrayList.clear();
        arrayList.add(jj5Var);
        ArrayList arrayList2 = zbaVar.d;
        arrayList2.clear();
        zbaVar.e.clear();
        arrayList2.add(jj5Var);
        ArrayList arrayList3 = zbaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.ALPHA, 1.0f, 0.0f));
        zbaVar.requestLayout();
        long uid = jj5Var.getUid();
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
        int i = bkb.T1;
        sv7.f(this.a0.a).n(this, sv7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = bkb.T1;
        bkb bkbVar = this.a0;
        int i4 = bkbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = bkbVar.d;
        tjb tjbVar = this.r;
        eg9 eg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (bkbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > eg9Var.getPaddingTop()) {
                qb6 qb6Var = new qb6(getContext(), 2, 0.7f);
                qb6Var.a = 1;
                qb6Var.p = -bm.M(56.0f);
                this.h.v0(qb6Var);
            }
            int i5 = this.a;
            boolean z3 = bkbVar.d;
            View view = this.s;
            if (i5 == 0) {
                tjbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(bkbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = tjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    tjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                tjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new sjb(tjbVar, (byte) 1));
                tjbVar.d.addListener(new icb(tjbVar, (byte) 7));
                tjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = tjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                tjbVar.d.start();
                view.setTranslationY(bkbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new mjb(this, b)).start();
            }
            this.W = bkbVar.d;
        }
        eg9Var.setPadding(0, 0, 0, tjbVar.getMeasuredHeight());
    }
}
