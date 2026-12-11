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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zhb extends FrameLayout implements View.OnClickListener, nu7 {
    public final ab5 E;
    public final l68 F;
    public boolean G;
    public ce H;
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
    public final /* synthetic */ eib a0;
    public final vn6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ye9 f;
    public final pa6 h;
    public final vhb n;
    public final xhb r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final thb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhb(eib eibVar, Context context) {
        super(context);
        this.a0 = eibVar;
        this.b = new vn6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = eib.T1;
        ab5 ab5Var = new ab5(context, eibVar.H0);
        this.E = ab5Var;
        thb thbVar = new thb(this, context, eibVar.H0, new qhb(this, (byte) 4));
        this.y = thbVar;
        int i2 = jwb.h5;
        hxb.h(i2, eibVar.H0, thbVar);
        thbVar.setOnSearchTextChange(new rhb(this, (byte) 3));
        l68 l68Var = new l68(context, eibVar.H0);
        this.F = l68Var;
        l68Var.h = new qhb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, am.M(56.0f) + am.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, b1f.e(-1, -1, ru7.D1));
        ye9 ye9Var = new ye9(context, eibVar.H0);
        this.f = ye9Var;
        ye9Var.setClipToPadding(false);
        ye9Var.setTranslateSelector(true);
        byte b = 2;
        vhb vhbVar = new vhb(this, context, eibVar.H0, thbVar, new nd8(eibVar, b));
        this.n = vhbVar;
        ye9Var.setAdapter(vhbVar);
        vhbVar.h = ye9Var;
        pa6 pa6Var = new pa6();
        this.h = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setOnScrollListener(new e72(this, b));
        ye9Var.setOnItemClickListener(new n4a(this, context, (byte) 8));
        frameLayout.addView(ye9Var, b1f.c(-1.0f, -1));
        uhb uhbVar = new uhb(this);
        uhbVar.n(350L);
        uhbVar.o(r63.h);
        uhbVar.C = false;
        uhbVar.m = false;
        ye9Var.setItemAnimator(uhbVar);
        frameLayout.addView(thbVar, b1f.e(-1, -2, 55));
        frameLayout.addView(ab5Var, b1f.e(-1, 32, 55));
        addView(l68Var, b1f.e(-1, -2, 55));
        xhb xhbVar = new xhb(this, context);
        this.r = xhbVar;
        xhbVar.setClickable(true);
        xhbVar.setOrientation(1);
        xhbVar.setPadding(am.M(10.0f) + eibVar.s0, am.M(10.0f), am.M(10.0f) + eibVar.s0, am.M(10.0f));
        hxb.h(i2, eibVar.H0, xhbVar);
        l61 l61Var = new l61(eibVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new shb(this, (byte) 1));
        l61Var.f();
        xhbVar.addView(l61Var, b1f.r(-1, 48, 87));
        l61 l61Var2 = new l61(eibVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new shb(this, b));
        l61Var2.f();
        xhbVar.addView(l61Var2, b1f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        hxb.h(i2, eibVar.H0, view);
        addView(view, b1f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(xhbVar, b1f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = am.L3(rjc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || gp9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = am.L3(rjc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || gp9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && am.L3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = am.L3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || gp9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = am.L3(ve2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || gp9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && am.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = eib.T1;
            arrayList.addAll(li7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                vn6 vn6Var = this.b;
                if (i2 >= vn6Var.m()) {
                    break;
                }
                long j = vn6Var.j(i2);
                if (!((Boolean) vn6Var.n(i2)).booleanValue()) {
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
        eib eibVar = this.a0;
        if (i == 4) {
            arrayList.addAll(eibVar.j1);
            hashMap.putAll(eibVar.k1);
        } else if (i == 5) {
            arrayList.addAll(eibVar.z1);
        } else if (i == 1) {
            int i2 = eib.T1;
            ArrayList C0 = eibVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = z7f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(eibVar.m1);
        } else if (i == 3) {
            arrayList.addAll(eibVar.n1);
            hashMap.putAll(eibVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        thb thbVar = this.y;
        thbVar.setText("");
        thbVar.setVisibility(i == 0 ? 8 : 0);
        thbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ye9 ye9Var = this.f;
        if (i4 != 0) {
            ye9Var.z0(0);
        }
        ye9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -j10.d(150.0f, Math.min(am.M(150.0f), this.y.L), 0);
        while (true) {
            ye9 ye9Var = this.f;
            if (i >= ye9Var.getChildCount()) {
                return f;
            }
            View childAt = ye9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        ce ceVar;
        if (i != ru7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (ceVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        ceVar.b(350L);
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
        eib eibVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = eib.T1;
                TLRPC.User X1 = li7.s1(eibVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rjc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = eib.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eibVar.H0, context);
            alertDialog$Builder.a.U = jh6.M0(2131744111, null);
            zr8.y(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = eib.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, eibVar.H0, context2);
        alertDialog$Builder2.a.U = jh6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(jh6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        zr8.y(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        eib eibVar = this.a0;
        l61 l61Var = this.x;
        int i2 = 0;
        l61 l61Var2 = this.w;
        if (i == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (eibVar.B1) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
            } else if (eibVar.P1) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
            } else {
                int i3 = eibVar.y1;
                if (i3 == 1) {
                    l61Var2.i(jh6.M0(eibVar.A1 ? 2131744192 : 2131744131, null), z, true);
                } else {
                    l61Var2.i(jh6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(jh6.M0(2131744126, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        xhb xhbVar = this.r;
        if (i == 3) {
            int size = eib.H0(arrayList, this.d).size();
            eibVar.p1 = size;
            l61Var2.i(jh6.M0(2131744127, null), z, true);
            l61Var2.setShowZero(false);
            xhbVar.a(size <= 0, z);
            l61Var2.c(size, z);
            l61Var2.setEnabled(size > 0);
            l61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(jh6.M0(2131744132, null), z, true);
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
                int size2 = eib.H0(eibVar.j1, eibVar.k1).size();
                eibVar.l1 = size2;
                l61Var2.i(jh6.M0(2131744127, null), z, true);
                l61Var2.setShowZero(false);
                xhbVar.a(false, z);
                l61Var2.c(size2, z);
                l61Var2.setEnabled(true);
                l61Var.setVisibility(8);
                return;
            }
            return;
        }
        l61Var2.setShowZero(false);
        l61Var2.setEnabled(true);
        l61Var2.i(jh6.M0(2131744126, null), z, true);
        int i4 = eib.T1;
        meb O1 = li7.s1(eibVar.a).O1();
        if (!O1.O) {
            while (true) {
                vn6 vn6Var = this.b;
                if (i2 >= vn6Var.m()) {
                    break;
                }
                long j = vn6Var.j(i2);
                ((Boolean) vn6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            l61Var2.c(arrayList.size(), z);
        }
        l61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        eib eibVar = this.a0;
        ArrayList arrayList2 = eibVar.z1;
        HashMap hashMap = eibVar.o1;
        ArrayList arrayList3 = eibVar.n1;
        ArrayList arrayList4 = eibVar.m1;
        HashMap hashMap2 = eibVar.k1;
        ArrayList arrayList5 = eibVar.j1;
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
        if (this.a == 3 && (eibVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    eibVar.D1 = i2;
                }
            } else {
                this.S = eibVar.D1;
                eibVar.D1 = 3;
            }
        }
        HashSet H0 = eib.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            phb phbVar = (phb) arrayList.get(i3);
            if (phbVar != null) {
                byte b = phbVar.i;
                if (b > 0) {
                    phbVar.k = eibVar.D1 == b;
                    phbVar.l = false;
                } else {
                    TLRPC.User user = phbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        phbVar.k = contains;
                        phbVar.l = !contains && H0.contains(Long.valueOf(phbVar.g.id));
                    } else {
                        TLRPC.Chat chat = phbVar.h;
                        if (chat != null) {
                            phbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            phbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ye9 ye9Var = this.f;
            if (i4 >= ye9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ye9Var.getChildAt(i4);
            if ((childAt instanceof dib) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                phb phbVar2 = (phb) arrayList.get(S);
                dib dibVar = (dib) childAt;
                dibVar.c(phbVar2.k || phbVar2.l, z);
                TLRPC.Chat chat2 = phbVar2.h;
                if (chat2 != null) {
                    dibVar.b(z, eibVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (phbVar2.l && !phbVar2.k) {
                        r8 = 0.5f;
                    }
                    dibVar.b(z, r8);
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
        vhb vhbVar;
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
        ab5 ab5Var = this.E;
        eib eibVar = this.a0;
        if (i3 != 0) {
            l68 l68Var = this.F;
            if (i3 == 1) {
                l68Var.e(jh6.M0(2131744146, null));
                l68Var.d(true);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M2 = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744147, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                l68Var.e(jh6.M0(2131744141, null));
                l68Var.d(true);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M2 = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744142, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                l68Var.e(jh6.M0(2131744139, null));
                l68Var.d(true);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M2 = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744140, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                l68Var.e(jh6.M0(2131744150, null));
                l68Var.d(eibVar.E1);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M2 = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744151, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                l68Var.e(jh6.M0(2131744148, null));
                l68Var.d(true);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M2 = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744149, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                l68Var.e(jh6.M0(2131744143, null));
                l68Var.d(true);
                ((oe0) l68Var.e).c(false, 0.0f);
                arrayList4.add(phb.d());
                arrayList4.add(phb.c());
                arrayList4.size();
                arrayList4.add(phb.e());
                arrayList4.add(phb.f());
                M = am.M(56.0f) + 0.0f + am.M(150.0f) + am.M(32.0f);
                ab5Var.setText(jh6.M0(2131744144, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = am.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = eib.T1;
                        arrayList = new ArrayList();
                        li7 s1 = li7.s1(eibVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = fi3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !rjc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (fi3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !ve2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = eibVar.O1 && (i4 == 3 || i4 == 6);
                        li7 s12 = li7.s1(eibVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = px2.r(eibVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (eibVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                px2.r(eibVar.a).A(0L, false);
                            }
                            eibVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (fi3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !rjc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && fi3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !ve2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !rjc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = eib.H0(arrayList8, hashMap2);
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
                                phb i13 = phb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += am.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    phb phbVar = new phb(3, true);
                                    phbVar.h = chat;
                                    phbVar.k = containsKey;
                                    int i17 = this.a;
                                    phbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(phbVar);
                                    f += am.M(56.0f);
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
                                phb i19 = phb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += am.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                phb phbVar2 = new phb(3, true);
                                phbVar2.h = chat2;
                                phbVar2.k = containsKey2;
                                int i21 = this.a;
                                phbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(phbVar2);
                                f += am.M(56.0f);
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
                            arrayList4.add(new phb(5, false));
                            f += am.M(150.0f);
                        }
                        ye9 ye9Var = this.f;
                        float measuredHeight = (ye9Var != null ? ((ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop()) - ye9Var.getPaddingBottom()) + (eibVar.d ? this.U : 0) : ((am.q.y - am.M(56.0f)) - am.n) - am.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            phb phbVar3 = new phb(-1, false);
                            phbVar3.p = (int) measuredHeight;
                            arrayList4.add(phbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                vhbVar = this.n;
                if (vhbVar != null) {
                    if (!z || eibVar.D1 == 0) {
                        vhbVar.f();
                    } else {
                        vhbVar.E(arrayList3, arrayList4);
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
            vhbVar = this.n;
            if (vhbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        ab5Var.setVisibility(8);
        int i22 = eib.T1;
        int i23 = eibVar.a;
        ArrayList arrayList10 = eibVar.n1;
        ArrayList arrayList11 = eibVar.j1;
        HashSet hashSet = eibVar.q1;
        ArrayList arrayList12 = eibVar.m1;
        ArrayList arrayList13 = li7.s1(i23).O1().T;
        phb phbVar4 = new phb(-1, false);
        phbVar4.o = 24;
        arrayList4.add(phbVar4);
        if (eibVar.B1) {
            String M03 = jh6.M0(2131748516, null);
            phb phbVar5 = new phb(11, false);
            phbVar5.e = M03;
            arrayList4.add(phbVar5);
            phbVar4.o = am.M(72.0f) + phbVar4.o;
        } else if (eibVar.v1 && (eibVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = eibVar.P1 ? jh6.M0(2131744145, null) : jh6.M0(eibVar.A1 ? 2131744193 : 2131744134, null);
            if (eibVar.A1) {
                G = jh6.M0(2131744194, null);
            } else {
                int i24 = eibVar.G1;
                G = i24 != Integer.MAX_VALUE ? jh6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : jh6.M0(2131744137, null);
            }
            phb phbVar6 = new phb(4, false);
            phbVar6.e = M04;
            phbVar6.f = G;
            arrayList4.add(phbVar6);
            phbVar4.o = am.M(72.0f) + phbVar4.o;
        } else {
            String M05 = jh6.M0(eibVar.A1 ? 2131744191 : 2131744091, null);
            phb phbVar7 = new phb(8, false);
            phbVar7.e = M05;
            arrayList4.add(phbVar7);
            phbVar4.o = am.M(50.0f) + phbVar4.o;
            TLRPC.InputPeer inputPeer = eibVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                phb i25 = phb.i(djc.h(eibVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                phbVar4.o = am.M(62.0f) + phbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                phb i26 = phb.i(li7.s1(eibVar.a).X1(Long.valueOf(eibVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                phbVar4.o = am.M(62.0f) + phbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = li7.s1(eibVar.a).M0(Long.valueOf(eibVar.i1.channel_id));
                    phb phbVar8 = new phb(3, true);
                    phbVar8.h = M06;
                    phbVar8.k = false;
                    phbVar8.n = true;
                    arrayList4.add(phbVar8);
                    z5 = ve2.V(M06);
                    phbVar4.o = am.M(104.0f) + phbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = li7.s1(eibVar.a).M0(Long.valueOf(eibVar.i1.chat_id));
                    phb phbVar9 = new phb(3, true);
                    phbVar9.h = M07;
                    phbVar9.k = false;
                    phbVar9.n = true;
                    arrayList4.add(phbVar9);
                    phbVar4.o = am.M(104.0f) + phbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                phb g = phb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                phbVar4.o = am.M(12.0f) + phbVar4.o;
                if (z4) {
                    String M08 = jh6.M0(eibVar.A1 ? 2131744190 : 2131744086, null);
                    phb phbVar10 = new phb(8, false);
                    phbVar10.e = M08;
                    arrayList4.add(phbVar10);
                    phbVar4.o = am.M(40.0f) + phbVar4.o;
                }
                if (z4 || eibVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    phb h = phb.h(4, eibVar.l1, eibVar.D1 == 4);
                    arrayList4.add(h);
                    phbVar4.o = am.M(56.0f) + phbVar4.o;
                    if (eibVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = eibVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = li7.s1(eibVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = li7.s1(eibVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    phb h2 = phb.h(2, arrayList12.size(), eibVar.D1 == 2);
                    arrayList4.add(h2);
                    phbVar4.o = am.M(56.0f) + phbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = li7.s1(eibVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = eibVar.C0();
                    phb h3 = phb.h(1, C0.size(), eibVar.D1 == 1);
                    arrayList4.add(h3);
                    phbVar4.o = am.M(56.0f) + phbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    phb h4 = phb.h(3, eibVar.p1, eibVar.D1 == 3);
                    arrayList4.add(h4);
                    phbVar4.o = am.M(56.0f) + phbVar4.o;
                    if (eibVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = eibVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = li7.s1(eibVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = li7.s1(eibVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = li7.s1(eibVar.a).O1().N;
                    boolean z12 = eibVar.A1;
                    arrayList4.add(phb.g(am.Q2(i27 <= 0 ? jh6.M0(z12 ? 2131744201 : 2131744292, null) : jh6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), jwb.Xc, 0, new qhb(this, (byte) 3), eibVar.H0)));
                    phbVar4.o = am.M(80.0f) + phbVar4.o;
                }
                if (!eibVar.P1) {
                    if (eibVar.A1 && !eibVar.B1) {
                        if (eibVar.w1) {
                            arrayList4.add(phb.b(jh6.M0(2131748524, null), "", 5));
                            phbVar4.o = am.M(50.0f) + phbVar4.o;
                            arrayList4.add(phb.b(jh6.M0(2131748530, null), "", 6));
                            phbVar4.o = am.M(50.0f) + phbVar4.o;
                            arrayList4.add(phb.g(null));
                            phbVar4.o = am.M(12.0f) + phbVar4.o;
                        } else {
                            arrayList4.add(phb.b(jh6.M0(2131748529, null), "", 5));
                            phbVar4.o = am.M(50.0f) + phbVar4.o;
                            arrayList4.add(phb.g(jh6.M0(2131748528, null)));
                            phbVar4.o = am.M(30.0f) + phbVar4.o;
                        }
                    }
                    if (eibVar.A1) {
                        String M09 = jh6.M0(2131744203, null);
                        boolean z13 = eibVar.r1;
                        phb phbVar11 = new phb(7, false);
                        phbVar11.c = (byte) 2;
                        phbVar11.e = M09;
                        phbVar11.k = z13;
                        arrayList4.add(phbVar11);
                        phbVar4.o = am.M(50.0f) + phbVar4.o;
                    }
                    if (!eibVar.B1) {
                        String M010 = jh6.M0(2131744305, null);
                        boolean z14 = eibVar.s1;
                        phb phbVar12 = new phb(7, false);
                        phbVar12.c = (byte) 0;
                        phbVar12.e = M010;
                        phbVar12.k = z14;
                        arrayList4.add(phbVar12);
                        phbVar4.o = am.M(50.0f) + phbVar4.o;
                    }
                    if (!eibVar.A1 && !eibVar.B1) {
                        String M011 = jh6.M0(z4 ? 2131744231 : z5 ? 2131744230 : 2131744225, null);
                        boolean z15 = eibVar.t1;
                        phb phbVar13 = new phb(7, false);
                        phbVar13.c = (byte) 1;
                        phbVar13.e = M011;
                        phbVar13.k = z15;
                        arrayList4.add(phbVar13);
                        phbVar4.o = am.M(50.0f) + phbVar4.o;
                    }
                }
                z6 = eibVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || eibVar.B1) {
                    arrayList4.add(phb.g(null));
                    phbVar4.o = am.M(12.0f) + phbVar4.o;
                } else if (!eibVar.P1 && eibVar.u1 && eibVar.S1 != null) {
                    if (z6) {
                        G3 = jh6.M0(z4 ? 2131744196 : z5 ? 2131744198 : 2131744197, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = eibVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = jh6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(phb.g(G3));
                    phbVar4.o = am.M(f2) + phbVar4.o;
                }
                if (eibVar.t1 || eibVar.A1 || eibVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = eibVar.i1;
                    long m = inputPeer2 != null ? fi3.m(inputPeer2) : djc.h(eibVar.a).e();
                    li7.s1(eibVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(jh6.M0(2131744362, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                geb b = li7.s1(eibVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(jh6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(phb.b(jh6.M0(2131744384, null), sb, 1));
                    phbVar4.o = am.M(50.0f) + phbVar4.o;
                }
                if (!eibVar.P1 && ((!eibVar.u1 || eibVar.S1 == null) && !(z8 = eibVar.A1) && !eibVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = eibVar.G1;
                        G2 = jh6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = jh6.M0(z4 ? 2131744196 : z7 ? 2131744198 : 2131744197, null);
                    }
                    arrayList4.add(phb.g(G2));
                    phbVar4.o = am.M(f2) + phbVar4.o;
                }
                if (eibVar.t1 && eibVar.u1 && eibVar.S1 != null) {
                    String M012 = jh6.M0(2131744249, null);
                    BitmapDrawable bitmapDrawable = eibVar.R1;
                    phb phbVar14 = new phb(9, false);
                    phbVar14.e = M012;
                    phbVar14.d = bitmapDrawable;
                    phbVar14.q = (byte) 0;
                    arrayList4.add(phbVar14);
                    phbVar4.o = am.M(50.0f) + phbVar4.o;
                    arrayList4.add(phb.g(jh6.M0(2131744248, null)));
                    phbVar4.o = am.M(72.0f) + phbVar4.o;
                }
                if (eibVar.B1) {
                    arrayList4.add(phb.b(jh6.M0(2131748524, null), "", 5));
                    phbVar4.o = am.M(50.0f) + phbVar4.o;
                    arrayList4.add(phb.g(null));
                    phbVar4.o = am.M(52.0f) + phbVar4.o;
                }
                if (eibVar.A1 && eibVar.r1) {
                    String M013 = jh6.M0(2131748533, null);
                    phb phbVar15 = new phb(8, false);
                    phbVar15.e = M013;
                    arrayList4.add(phbVar15);
                    phbVar4.o = am.M(40.0f) + phbVar4.o;
                    phb phbVar16 = new phb(10, false);
                    phbVar16.q = (byte) 8;
                    arrayList4.add(phbVar16);
                    phbVar4.o = am.M(75.0f) + phbVar4.o;
                    arrayList4.add(phb.g(jh6.M0(2131748531, null)));
                    phbVar4.o = am.M(50.0f) + phbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            phb g2 = phb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            phbVar4.o = am.M(12.0f) + phbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!eibVar.P1) {
            }
            z6 = eibVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(phb.g(null));
            phbVar4.o = am.M(12.0f) + phbVar4.o;
            if (eibVar.t1) {
            }
            z7 = z5;
            if (!eibVar.P1) {
                if (z8) {
                }
                arrayList4.add(phb.g(G2));
                phbVar4.o = am.M(f2) + phbVar4.o;
            }
            if (eibVar.t1) {
                String M0122 = jh6.M0(2131744249, null);
                BitmapDrawable bitmapDrawable2 = eibVar.R1;
                phb phbVar142 = new phb(9, false);
                phbVar142.e = M0122;
                phbVar142.d = bitmapDrawable2;
                phbVar142.q = (byte) 0;
                arrayList4.add(phbVar142);
                phbVar4.o = am.M(50.0f) + phbVar4.o;
                arrayList4.add(phb.g(jh6.M0(2131744248, null)));
                phbVar4.o = am.M(72.0f) + phbVar4.o;
            }
            if (eibVar.B1) {
            }
            if (eibVar.A1) {
                String M0132 = jh6.M0(2131748533, null);
                phb phbVar152 = new phb(8, false);
                phbVar152.e = M0132;
                arrayList4.add(phbVar152);
                phbVar4.o = am.M(40.0f) + phbVar4.o;
                phb phbVar162 = new phb(10, false);
                phbVar162.q = (byte) 8;
                arrayList4.add(phbVar162);
                phbVar4.o = am.M(75.0f) + phbVar4.o;
                arrayList4.add(phb.g(jh6.M0(2131748531, null)));
                phbVar4.o = am.M(50.0f) + phbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!eibVar.P1) {
        }
        z6 = eibVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(phb.g(null));
        phbVar4.o = am.M(12.0f) + phbVar4.o;
        if (eibVar.t1) {
        }
        z7 = z5;
        if (!eibVar.P1) {
        }
        if (eibVar.t1) {
        }
        if (eibVar.B1) {
        }
        if (eibVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        vhbVar = this.n;
        if (vhbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        ab5 ab5Var = this.E;
        if (ab5Var == null) {
            return;
        }
        byte b = 0;
        if (eib.H0(this.c, this.d).size() > 0) {
            ab5Var.a(jh6.M0(2131743204, null), new shb(this, b));
            return;
        }
        if (z) {
            ab5Var.setRightText(null);
            return;
        }
        lj ljVar = ab5Var.b;
        ljVar.c(null, false, true);
        ljVar.setOnClickListener(null);
        ljVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        thb thbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = eib.H0(this.c, this.d);
        int i = this.a;
        eib eibVar = this.a0;
        if (i == 3) {
            eibVar.p1 = H0.size();
        } else if (i == 4) {
            eibVar.l1 = H0.size();
        }
        li7 s1 = li7.s1(eibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            thbVar = this.y;
            ArrayList arrayList4 = thbVar.e;
            arrayList = thbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            li5 li5Var = (li5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(li5Var.getUid()))) {
                arrayList2.add(li5Var);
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
                        li5 li5Var2 = new li5(getContext(), X1, null, true, eibVar.H0);
                        li5Var2.setOnClickListener(this);
                        arrayList3.add(li5Var2);
                    }
                } else if (((li5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        raa raaVar = thbVar.d;
        ArrayList arrayList5 = raaVar.e;
        ArrayList arrayList6 = raaVar.d;
        ArrayList arrayList7 = raaVar.f;
        bib bibVar = (bib) raaVar.n;
        bibVar.I = true;
        ArrayList arrayList8 = bibVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = raaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((li5) arrayList2.get(i4)).setOnClickListener(null);
        }
        raaVar.c();
        if (z) {
            raaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            raaVar.b = animatorSet;
            animatorSet.addListener(new aib(raaVar, arrayList2, objArr == true ? 1 : 0));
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
                li5 li5Var3 = (li5) arrayList2.get(i5);
                arrayList5.add(li5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, (Property<li5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, (Property<li5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, (Property<li5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                li5 li5Var4 = (li5) arrayList3.get(i6);
                arrayList6.add(li5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, (Property<li5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, (Property<li5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, (Property<li5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                raaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            raaVar.b = null;
            raaVar.c = false;
            bibVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            raaVar.addView((View) arrayList3.get(i8));
        }
        raaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        thb thbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            thbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = thbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new oaa(this, (byte) 28));
            this.Q.addListener(new ocb(this, (byte) 5));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        l68 l68Var = this.F;
        if (!z3) {
            l68Var.setVisibility(8);
            return;
        }
        l68Var.setVisibility(0);
        float f = -l68Var.getHeight();
        int i = 0;
        while (true) {
            ye9 ye9Var = this.f;
            if (i >= ye9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ye9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((oe0) l68Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        l68Var.setTranslationY(Math.max(am.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = eib.T1;
        ru7.f(this.a0.a).b(this, ru7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        thb thbVar = this.y;
        if (!thbVar.e.contains(view)) {
            return;
        }
        li5 li5Var = (li5) view;
        if (!li5Var.E) {
            li5 li5Var2 = thbVar.f;
            if (li5Var2 != null) {
                li5Var2.a();
                thbVar.f = null;
            }
            thbVar.f = li5Var;
            li5Var.b();
            return;
        }
        thbVar.f = null;
        raa raaVar = thbVar.d;
        bib bibVar = (bib) raaVar.n;
        bibVar.I = true;
        bibVar.e.remove(li5Var);
        li5Var.setOnClickListener(null);
        raaVar.c();
        raaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        raaVar.b = animatorSet;
        animatorSet.addListener(new hj8((Object) raaVar, (Object) li5Var, (byte) 19));
        ArrayList arrayList = raaVar.h;
        arrayList.clear();
        arrayList.add(li5Var);
        ArrayList arrayList2 = raaVar.d;
        arrayList2.clear();
        raaVar.e.clear();
        arrayList2.add(li5Var);
        ArrayList arrayList3 = raaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.ALPHA, 1.0f, 0.0f));
        raaVar.requestLayout();
        long uid = li5Var.getUid();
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
        int i = eib.T1;
        ru7.f(this.a0.a).n(this, ru7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = eib.T1;
        eib eibVar = this.a0;
        int i4 = eibVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, am.m + (this.a == 0 ? 0 : am.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = eibVar.d;
        xhb xhbVar = this.r;
        ye9 ye9Var = this.f;
        if (z != z2) {
            float c = c();
            if (eibVar.d && c + Math.min(am.M(150.0f), this.y.L) > ye9Var.getPaddingTop()) {
                ra6 ra6Var = new ra6(getContext(), 2, 0.7f);
                ra6Var.a = 1;
                ra6Var.p = -am.M(56.0f);
                this.h.v0(ra6Var);
            }
            int i5 = this.a;
            boolean z3 = eibVar.d;
            View view = this.s;
            if (i5 == 0) {
                xhbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(eibVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = xhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                xhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new whb(xhbVar, (byte) 1));
                xhbVar.d.addListener(new ocb(xhbVar, (byte) 6));
                xhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = xhbVar.d;
                r63 r63Var = jb.w;
                valueAnimator2.setInterpolator(r63Var);
                xhbVar.d.start();
                view.setTranslationY(eibVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(r63Var).withEndAction(new qhb(this, b)).start();
            }
            this.W = eibVar.d;
        }
        ye9Var.setPadding(0, 0, 0, xhbVar.getMeasuredHeight());
    }
}
