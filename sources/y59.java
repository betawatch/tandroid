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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y59 extends e implements ss7 {
    public static bf f;
    public pgf a;
    public final ArrayList b;
    public woa c;
    public int d;
    public boolean e;

    public y59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void o0(Activity activity, int i, String str, b69 b69Var, wue wueVar, yjf yjfVar) {
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder gfVar = z2 ? new gf(0, wueVar, activity) : new AlertDialog$Builder(0, wueVar, activity);
        String M0 = rf6.M0((b69Var == null && str == null) ? 2131752602 : 2131752616, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        final q51 q51Var = new q51(activity, wueVar, (byte) 1);
        cw6.e0(i).P(pm.H0(), true);
        q51Var.setTextSize(1, 18.0f);
        q51Var.setText(b69Var == null ? str == null ? "" : str : b69Var.b);
        int i2 = ave.d5;
        bwe.X(q51Var, i2, wueVar);
        bwe.l(q51Var, 34, ave.Gi, wueVar);
        q51Var.setHintText(rf6.M0(2131752604, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        bwe.F(q51Var, ave.e6, ave.f6, ave.j7, wueVar);
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, pm.M(42.0f), 0);
        q51Var.setFilters(new InputFilter[]{new mg6((byte) 1)});
        LinearLayout n = of4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0((b69Var == null && str == null) ? 2131752603 : 2131752617, null));
        frameLayout.addView(textView, g2i.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        bwe.X(textView2, ave.k7, wueVar);
        os2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, g2i.e(-1, -2, 83));
        Runnable[] runnableArr = {new nv8(r15, (byte) 13)};
        qv0 qv0Var = new qv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        q51Var.addTextChangedListener(new m00(textView2, runnableArr, z, (byte) 10));
        n.addView(frameLayout, g2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        n.addView(q51Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(n);
        bfVar.a = pm.M(292.0f);
        q51Var.setOnEditorActionListener(new v59(q51Var, i, b69Var, textView2, qv0Var, yjfVar, bfVarArr, currentFocus));
        gfVar.j(rf6.M0(2131751277, null), new o36(q51Var, qv0Var, i, b69Var, textView2, yjfVar));
        gfVar.g(rf6.M0(2131752532, null), new h58((byte) 24));
        if (z2) {
            f = bfVar;
            r10 = 0;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(currentFocus, (byte) 2));
            bf bfVar2 = f;
            final boolean z3 = false ? 1 : 0;
            bfVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: u59
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    q51 q51Var2 = q51Var;
                    switch (b) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            bfVar.S = new i87(q51Var, (byte) 26);
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new of8(q51Var, (byte) 4));
            final byte b = 1;
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: u59
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    q51 q51Var2 = q51Var;
                    switch (b2) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[r10].n0 = r10;
        q51Var.setSelection(q51Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 11));
        voa B = this.simpleActionBar.B();
        woa a = B.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(rf6.M0(2131751258, null));
        B.a(2, R.drawable.msg_delete).setContentDescription(rf6.M0(2131751521, null));
        pt0 pt0Var = new pt0(context, null, (byte) 3);
        pgf pgfVar = new pgf(this, new rjf(this) { // from class: s59
            public final /* synthetic */ y59 b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                y59 y59Var = this.b;
                switch (b3) {
                    case 0:
                        y59Var.m0((ArrayList) obj, (kgf) obj2);
                        break;
                    default:
                        y59Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new t59(this), new t59(this));
        this.a = pgfVar;
        pgfVar.z1();
        this.a.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.a;
        pgfVar2.j3.r = false;
        pgfVar2.N1(new rjf(this) { // from class: s59
            public final /* synthetic */ y59 b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                y59 y59Var = this.b;
                switch (b3) {
                    case 0:
                        y59Var.m0((ArrayList) obj, (kgf) obj2);
                        break;
                    default:
                        y59Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        pt0Var.addView(this.a, g2i.c(-1.0f, -1));
        this.fragmentView = pt0Var;
        return pt0Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pgf pgfVar;
        kgf kgfVar;
        if (i != ws7.H1 || (pgfVar = this.a) == null || (kgfVar = pgfVar.j3) == null) {
            return;
        }
        kgfVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.b.clear();
        pm.e0(this.a, new un0((byte) 23));
        this.simpleActionBar.L();
        this.a.I1(false);
    }

    public final void m0(ArrayList arrayList, kgf kgfVar) {
        String M0 = rf6.M0(2131752626, null);
        String M02 = rf6.M0(2131752613, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.n = "RestrictedEmoji";
        affVar.o = "📝";
        arrayList.add(affVar);
        kgfVar.V();
        c69 f2 = c69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((b69) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((b69) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < gg7.w1(f2.a).r4.s2.f()) {
            aff c = aff.c(1, R.drawable.msg_viewintopic, rf6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kgfVar.M();
        ArrayList arrayList3 = c69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            b69 b69Var = (b69) obj;
            aff affVar2 = new aff(16);
            affVar2.H = b69Var;
            affVar2.N(this.b.contains(Integer.valueOf(b69Var.a)));
            arrayList.add(affVar2);
        }
        kgfVar.L();
        kgfVar.U();
        arrayList.add(aff.E(rf6.M0(2131752624, null)));
    }

    public final void n0(aff affVar, View view) {
        if (affVar.d == 1) {
            o0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new i87(this, (byte) 25));
            return;
        }
        if (affVar.a == 16 && (affVar.H instanceof b69)) {
            if (!this.b.isEmpty()) {
                p0(affVar, view);
                return;
            }
            b69 b69Var = (b69) affVar.H;
            if (b69Var.g) {
                return;
            }
            Bundle h = dd8.h(5, "chatMode");
            h.putLong("user_id", getUserConfig().e());
            h.putString("quick_reply", b69Var.b);
            wu1 wu1Var = new wu1(h);
            wu1Var.Zb(b69Var.a);
            presentFragment(wu1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.H1);
        c69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.H1);
        super.onFragmentDestroy();
    }

    public final void p0(aff affVar, View view) {
        b69 b69Var = (b69) affVar.H;
        x59 x59Var = (x59) view;
        Integer valueOf = Integer.valueOf(b69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = b69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(b69Var.a));
        affVar.e = contains2;
        x59Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            poa poaVar = this.simpleActionBar;
            if (isEmpty) {
                poaVar.L();
            } else {
                poaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            b69 c = c69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !c69.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Z(z2, true);
        }
    }

    public final void q0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((aff) arrayList.get(i2)).H instanceof b69) {
                    ((b69) ((aff) arrayList.get(i2)).H).c = i2;
                }
            }
            c69 f2 = c69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = zo6.h(((b69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new eh7((byte) 22));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((b69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    ode odeVar = new ode();
                    odeVar.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = zo6.h(((b69) arrayList2.get(i5)).a, i5, 1, odeVar.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(odeVar, new mf1((byte) 7));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
