// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_reorderQuickReplies;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xb9 extends e implements tw7 {
    public static de f;
    public pmc a;
    public final ArrayList b;
    public kxa c;
    public int d;
    public boolean e;

    public xb9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public static void h0(Activity activity, int i, String str, ac9 ac9Var, k0c k0cVar, cqc cqcVar) {
        ?? r11;
        e R = LaunchActivity.R();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof oya) && ((oya) R.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        AlertDialog$Builder ieVar = z2 ? new ie(0, k0cVar, activity) : new AlertDialog$Builder(0, k0cVar, activity);
        String M0 = wi6.M0((ac9Var == null && str == null) ? 2131752634 : 2131752648, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        final m52 m52Var = new m52(activity, k0cVar);
        uz6.e0(i).P(bm.H0(), true);
        m52Var.setTextSize(1, 18.0f);
        m52Var.setText(ac9Var == null ? str == null ? "" : str : ac9Var.b);
        int i2 = p0c.d5;
        r1c.X(m52Var, i2, k0cVar);
        r1c.l(m52Var, 34, p0c.Gi, k0cVar);
        m52Var.setHintText(wi6.M0(2131752636, null));
        m52Var.setSingleLine(true);
        m52Var.setFocusable(true);
        r1c.F(m52Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        m52Var.setImeOptions(6);
        m52Var.setBackgroundDrawable(null);
        m52Var.setPadding(0, 0, bm.M(42.0f), 0);
        m52Var.setFilters(new InputFilter[]{new rj6((byte) 1)});
        LinearLayout k = xu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        r1c.X(textView, i2, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0((ac9Var == null && str == null) ? 2131752635 : 2131752649, null));
        frameLayout.addView(textView, o6f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        r1c.X(textView2, p0c.k7, k0cVar);
        xu2.p(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, o6f.e(-1, -2, 83));
        Runnable[] runnableArr = {new j69(r15, r9)};
        pv0 pv0Var = new pv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        byte b = 4;
        m52Var.addTextChangedListener(new c00(textView2, runnableArr, z, (byte) 10));
        k.addView(frameLayout, o6f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(m52Var, o6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(k);
        deVar.a = bm.M(292.0f);
        m52Var.setOnEditorActionListener(new ub9(m52Var, i, ac9Var, textView2, pv0Var, cqcVar, deVarArr, currentFocus));
        ieVar.j(wi6.M0(2131751310, null), new t86(m52Var, pv0Var, i, ac9Var, textView2, cqcVar));
        ieVar.g(wi6.M0(2131752564, null), new ze8((byte) 20));
        if (z2) {
            f = deVar;
            r11 = 0;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o51(currentFocus, (byte) 2));
            de deVar2 = f;
            final boolean z3 = false ? 1 : 0;
            deVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tb9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = z3;
                    m52 m52Var2 = m52Var;
                    switch (b2) {
                        case 0:
                            m52Var2.requestFocus();
                            bm.I3(m52Var2);
                            break;
                        default:
                            m52Var2.requestFocus();
                            bm.I3(m52Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r11 = 0;
            deVar.P = new qc7(m52Var, (byte) 26);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new qk8(m52Var, b));
            final byte b2 = 1;
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: tb9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b22 = b2;
                    m52 m52Var2 = m52Var;
                    switch (b22) {
                        case 0:
                            m52Var2.requestFocus();
                            bm.I3(m52Var2);
                            break;
                        default:
                            m52Var2.requestFocus();
                            bm.I3(m52Var2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[r11].k0 = r11;
        m52Var.setSelection(m52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(wi6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 7));
        jxa A = this.simpleActionBar.A();
        kxa a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(wi6.M0(2131751291, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(wi6.M0(2131751554, null));
        wa4 wa4Var = new wa4(context, null, (byte) 2);
        pmc pmcVar = new pmc(this, new vpc(this) { // from class: rb9
            public final /* synthetic */ xb9 b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                xb9 xb9Var = this.b;
                switch (b3) {
                    case 0:
                        xb9Var.f0((ArrayList) obj, (jmc) obj2);
                        break;
                    default:
                        xb9Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new sb9(this), new sb9(this));
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.a;
        pmcVar2.g3.r = false;
        pmcVar2.M1(new vpc(this) { // from class: rb9
            public final /* synthetic */ xb9 b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                xb9 xb9Var = this.b;
                switch (b3) {
                    case 0:
                        xb9Var.f0((ArrayList) obj, (jmc) obj2);
                        break;
                    default:
                        xb9Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        wa4Var.addView(this.a, o6f.c(-1.0f, -1));
        this.fragmentView = wa4Var;
        return wa4Var;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pmc pmcVar;
        jmc jmcVar;
        if (i != xw7.H1 || (pmcVar = this.a) == null || (jmcVar = pmcVar.g3) == null) {
            return;
        }
        jmcVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        bm.e0(this.a, new hn0((byte) 22));
        this.simpleActionBar.K();
        this.a.H1(false);
    }

    public final void f0(ArrayList arrayList, jmc jmcVar) {
        String M0 = wi6.M0(2131752658, null);
        String M02 = wi6.M0(2131752645, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.n = "RestrictedEmoji";
        ykcVar.o = "📝";
        arrayList.add(ykcVar);
        jmcVar.V();
        bc9 f2 = bc9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((ac9) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((ac9) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < pk7.u1(f2.a).n4.p2.f()) {
            ykc c = ykc.c(1, R.drawable.msg_viewintopic, wi6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = jmcVar.M();
        ArrayList arrayList3 = bc9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ac9 ac9Var = (ac9) obj;
            ykc ykcVar2 = new ykc(16);
            ykcVar2.H = ac9Var;
            ykcVar2.N(this.b.contains(Integer.valueOf(ac9Var.a)));
            arrayList.add(ykcVar2);
        }
        jmcVar.L();
        jmcVar.U();
        arrayList.add(ykc.E(wi6.M0(2131752656, null)));
    }

    public final void g0(ykc ykcVar, View view) {
        if (ykcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new qc7(this, (byte) 25));
            return;
        }
        if (ykcVar.a == 16 && (ykcVar.H instanceof ac9)) {
            if (!this.b.isEmpty()) {
                i0(ykcVar, view);
                return;
            }
            ac9 ac9Var = (ac9) ykcVar.H;
            if (ac9Var.g) {
                return;
            }
            Bundle j = j47.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", ac9Var.b);
            zv1 zv1Var = new zv1(j);
            zv1Var.Nb(ac9Var.a);
            presentFragment(zv1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(ykc ykcVar, View view) {
        ac9 ac9Var = (ac9) ykcVar.H;
        wb9 wb9Var = (wb9) view;
        Integer valueOf = Integer.valueOf(ac9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ac9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.H1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ac9Var.a));
        ykcVar.e = contains2;
        wb9Var.d.a(contains2, true);
        if (this.simpleActionBar.L() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            dxa dxaVar = this.simpleActionBar;
            if (isEmpty) {
                dxaVar.K();
            } else {
                dxaVar.e0();
            }
        }
        this.simpleActionBar.X(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            ac9 c = bc9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !bc9.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ykc) arrayList.get(i2)).H instanceof ac9) {
                    ((ac9) ((ykc) arrayList.get(i2)).H).c = i2;
                }
            }
            bc9 f2 = bc9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ho4.g(((ac9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new wt7((byte) 17));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ac9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLMethod_messages_reorderQuickReplies tLMethod_messages_reorderQuickReplies = new TLMethod_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ho4.g(((ac9) arrayList2.get(i5)).a, i5, 1, tLMethod_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod_messages_reorderQuickReplies, new eh2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.H1);
        bc9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
