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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v89 extends e implements nu7 {
    public static ce f;
    public whc a;
    public final ArrayList b;
    public xta c;
    public int d;
    public boolean e;

    public v89() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void i0(Activity activity, int i, String str, y89 y89Var, ewb ewbVar, xkc xkcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = am.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof bva) && ((bva) Q.getFragmentView()).J() > am.M(20.0f);
        ce[] ceVarArr = new ce[1];
        AlertDialog$Builder heVar = z2 ? new he(0, ewbVar, activity) : new AlertDialog$Builder(0, ewbVar, activity);
        String M0 = jh6.M0((y89Var == null && str == null) ? 2131752634 : 2131752648, null);
        ce ceVar = heVar.a;
        ceVar.S = M0;
        final s52 s52Var = new s52(activity, ewbVar);
        rx6.d0(i).O(am.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        s52Var.setText(y89Var == null ? str == null ? "" : str : y89Var.b);
        int i2 = jwb.j5;
        hxb.X(s52Var, i2, ewbVar);
        hxb.l(s52Var, 34, jwb.Mi, ewbVar);
        s52Var.setHintText(jh6.M0(2131752636, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        hxb.F(s52Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, am.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new ei6((byte) 1)});
        LinearLayout l = ku2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0((y89Var == null && str == null) ? 2131752635 : 2131752649, null));
        frameLayout.addView(textView, b1f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        hxb.X(textView2, jwb.q7, ewbVar);
        ku2.q(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, b1f.e(-1, -2, 83));
        Runnable[] runnableArr = {new b59(r15, (byte) 3)};
        tv0 tv0Var = new tv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        s52Var.addTextChangedListener(new a00(textView2, runnableArr, z, (byte) 10));
        l.addView(frameLayout, b1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(s52Var, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        heVar.n(l);
        ceVar.a = am.M(292.0f);
        s52Var.setOnEditorActionListener(new s89(s52Var, i, y89Var, textView2, tv0Var, xkcVar, ceVarArr, currentFocus));
        heVar.j(jh6.M0(2131751313, null), new j56(s52Var, tv0Var, i, y89Var, textView2, xkcVar));
        heVar.g(jh6.M0(2131752564, null), new dc8((byte) 19));
        if (z2) {
            f = ceVar;
            r10 = 0;
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new r51(currentFocus, (byte) 2));
            ce ceVar2 = f;
            final boolean z3 = false ? 1 : 0;
            ceVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: r89
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            am.H3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            am.H3(s52Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            ceVar.P = new vn7(s52Var, (byte) 24);
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new uh8(s52Var, (byte) 4));
            final byte b = 1;
            ceVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: r89
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    s52 s52Var2 = s52Var;
                    switch (b2) {
                        case 0:
                            s52Var2.requestFocus();
                            am.H3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            am.H3(s52Var2);
                            break;
                    }
                }
            });
            ceVarArr[0].show();
        }
        ceVarArr[r10].k0 = r10;
        s52Var.setSelection(s52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(jh6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 6));
        wta A = this.simpleActionBar.A();
        xta a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(jh6.M0(2131751294, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(jh6.M0(2131751557, null));
        ia4 ia4Var = new ia4(context, null, (byte) 2);
        whc whcVar = new whc(this, new qkc(this) { // from class: p89
            public final /* synthetic */ v89 b;

            {
                this.b = this;
            }

            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                v89 v89Var = this.b;
                switch (b3) {
                    case 0:
                        v89Var.g0((ArrayList) obj, (rhc) obj2);
                        break;
                    default:
                        v89Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new q89(this), new q89(this));
        this.a = whcVar;
        whcVar.y1();
        this.a.setSectionsDrawBackground(true);
        whc whcVar2 = this.a;
        whcVar2.h3.r = false;
        whcVar2.L1(new qkc(this) { // from class: p89
            public final /* synthetic */ v89 b;

            {
                this.b = this;
            }

            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                v89 v89Var = this.b;
                switch (b3) {
                    case 0:
                        v89Var.g0((ArrayList) obj, (rhc) obj2);
                        break;
                    default:
                        v89Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ia4Var.addView(this.a, b1f.c(-1.0f, -1));
        this.fragmentView = ia4Var;
        return ia4Var;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        whc whcVar;
        rhc rhcVar;
        if (i != ru7.H1 || (whcVar = this.a) == null || (rhcVar = whcVar.h3) == null) {
            return;
        }
        rhcVar.O(true);
    }

    public final void f0() {
        this.b.clear();
        am.e0(this.a, new jn0((byte) 22));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void g0(ArrayList arrayList, rhc rhcVar) {
        String M0 = jh6.M0(2131752658, null);
        String M02 = jh6.M0(2131752645, null);
        ggc ggcVar = new ggc(2);
        ggcVar.m = M0;
        ggcVar.p = M02;
        ggcVar.n = "RestrictedEmoji";
        ggcVar.o = "📝";
        arrayList.add(ggcVar);
        rhcVar.V();
        z89 f2 = z89.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((y89) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((y89) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < li7.s1(f2.a).n4.k2.f()) {
            ggc c = ggc.c(1, R.drawable.msg_viewintopic, jh6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = rhcVar.M();
        ArrayList arrayList3 = z89.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            y89 y89Var = (y89) obj;
            ggc ggcVar2 = new ggc(16);
            ggcVar2.H = y89Var;
            ggcVar2.M(this.b.contains(Integer.valueOf(y89Var.a)));
            arrayList.add(ggcVar2);
        }
        rhcVar.L();
        rhcVar.U();
        arrayList.add(ggc.D(jh6.M0(2131752656, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ggc ggcVar, View view) {
        if (ggcVar.d == 1) {
            i0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new vn7(this, (byte) 23));
            return;
        }
        if (ggcVar.a == 16 && (ggcVar.H instanceof y89)) {
            if (!this.b.isEmpty()) {
                j0(ggcVar, view);
                return;
            }
            y89 y89Var = (y89) ggcVar.H;
            if (y89Var.g) {
                return;
            }
            Bundle j = xz6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", y89Var.b);
            hw1 hw1Var = new hw1(j);
            hw1Var.Ob(y89Var.a);
            presentFragment(hw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ggc ggcVar, View view) {
        y89 y89Var = (y89) ggcVar.H;
        u89 u89Var = (u89) view;
        Integer valueOf = Integer.valueOf(y89Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = y89Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(y89Var.a));
        ggcVar.e = contains2;
        u89Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            qta qtaVar = this.simpleActionBar;
            if (isEmpty) {
                qtaVar.L();
            } else {
                qtaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            y89 c = z89.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !z89.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    public final void k0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ggc) arrayList.get(i2)).H instanceof y89) {
                    ((y89) ((ggc) arrayList.get(i2)).H).c = i2;
                }
            }
            z89 f2 = z89.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ah4.g(((y89) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new or7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((y89) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ah4.g(((y89) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new vg2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.H1);
        z89.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
