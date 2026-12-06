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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z79 extends e implements ut7 {
    public static wd f;
    public mhc a;
    public final ArrayList b;
    public hta c;
    public int d;
    public boolean e;

    public z79() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static void h0(Activity activity, int i, String str, c89 c89Var, nvb nvbVar, mkc mkcVar) {
        ?? r9;
        e Q = LaunchActivity.Q();
        Activity X = ul.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = Q != null && (Q.getFragmentView() instanceof kua) && ((kua) Q.getFragmentView()).J() > ul.M(20.0f);
        wd[] wdVarArr = new wd[1];
        AlertDialog$Builder beVar = z ? new be(0, nvbVar, activity) : new AlertDialog$Builder(0, nvbVar, activity);
        String M0 = fg6.M0((c89Var == null && str == null) ? 2131752633 : 2131752647, null);
        wd wdVar = beVar.a;
        wdVar.S = M0;
        final s52 s52Var = new s52(activity, nvbVar);
        yw6.d0(i).O(ul.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        s52Var.setText(c89Var == null ? str == null ? "" : str : c89Var.b);
        int i2 = svb.j5;
        qwb.X(s52Var, i2, nvbVar);
        qwb.l(s52Var, 34, svb.Mi, nvbVar);
        s52Var.setHintText(fg6.M0(2131752635, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        qwb.F(s52Var, svb.k6, svb.l6, svb.p7, nvbVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, ul.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new ah6((byte) 1)});
        LinearLayout l = gu2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0((c89Var == null && str == null) ? 2131752634 : 2131752648, null));
        frameLayout.addView(textView, n0f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        qwb.X(textView2, svb.q7, nvbVar);
        gu2.q(16.0f, 1, 2131752636, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, n0f.e(-1, -2, 83));
        Runnable[] runnableArr = {new u79(r15, (byte) 0)};
        ov0 ov0Var = new ov0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        s52Var.addTextChangedListener(new vz(textView2, runnableArr, false ? 1 : 0, (byte) 10));
        l.addView(frameLayout, n0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(s52Var, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        beVar.n(l);
        wdVar.a = ul.M(292.0f);
        s52Var.setOnEditorActionListener(new w79(s52Var, i, c89Var, textView2, ov0Var, mkcVar, wdVarArr, currentFocus));
        beVar.j(fg6.M0(2131751312, null), new l46(s52Var, ov0Var, i, c89Var, textView2, mkcVar));
        beVar.g(fg6.M0(2131752563, null), new hb8((byte) 19));
        if (z) {
            f = wdVar;
            r9 = 0;
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new m51(currentFocus, (byte) 2));
            wd wdVar2 = f;
            final boolean z2 = false ? 1 : 0;
            wdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v79
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z2;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            ul.G3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            ul.G3(s52Var2);
                            break;
                    }
                }
            });
            f.t(250L);
        } else {
            r9 = 0;
            wdVar.P = new cn7(s52Var, (byte) 24);
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new yg8(s52Var, (byte) 4));
            final byte b = 1;
            wdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: v79
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    s52 s52Var2 = s52Var;
                    switch (b2) {
                        case 0:
                            s52Var2.requestFocus();
                            ul.G3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            ul.G3(s52Var2);
                            break;
                    }
                }
            });
            wdVarArr[0].show();
        }
        wdVarArr[r9].k0 = r9;
        s52Var.setSelection(s52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setTitle(fg6.M0(2131752657, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 6));
        gta A = this.simpleActionBar.A();
        hta a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(fg6.M0(2131751293, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(fg6.M0(2131751556, null));
        fa4 fa4Var = new fa4(context, null, (byte) 2);
        mhc mhcVar = new mhc(this, new fkc(this) { // from class: s79
            public final /* synthetic */ z79 b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                z79 z79Var = this.b;
                switch (b3) {
                    case 0:
                        z79Var.f0((ArrayList) obj, (hhc) obj2);
                        break;
                    default:
                        z79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new t79(this), new t79(this));
        this.a = mhcVar;
        mhcVar.y1();
        this.a.setSectionsDrawBackground(true);
        mhc mhcVar2 = this.a;
        mhcVar2.h3.r = false;
        mhcVar2.L1(new fkc(this) { // from class: s79
            public final /* synthetic */ z79 b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                z79 z79Var = this.b;
                switch (b3) {
                    case 0:
                        z79Var.f0((ArrayList) obj, (hhc) obj2);
                        break;
                    default:
                        z79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        fa4Var.addView(this.a, n0f.c(-1.0f, -1));
        this.fragmentView = fa4Var;
        return fa4Var;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mhc mhcVar;
        hhc hhcVar;
        if (i != yt7.H1 || (mhcVar = this.a) == null || (hhcVar = mhcVar.h3) == null) {
            return;
        }
        hhcVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        ul.e0(this.a, new en0((byte) 23));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, hhc hhcVar) {
        String M0 = fg6.M0(2131752657, null);
        String M02 = fg6.M0(2131752644, null);
        yfc yfcVar = new yfc(2);
        yfcVar.m = M0;
        yfcVar.p = M02;
        yfcVar.n = "RestrictedEmoji";
        yfcVar.o = "📝";
        arrayList.add(yfcVar);
        hhcVar.V();
        d89 f2 = d89.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((c89) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((c89) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < qh7.s1(f2.a).n4.l2.f()) {
            yfc c = yfc.c(1, R.drawable.msg_viewintopic, fg6.M0(2131752656, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = hhcVar.M();
        ArrayList arrayList3 = d89.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            c89 c89Var = (c89) obj;
            yfc yfcVar2 = new yfc(16);
            yfcVar2.H = c89Var;
            yfcVar2.M(this.b.contains(Integer.valueOf(c89Var.a)));
            arrayList.add(yfcVar2);
        }
        hhcVar.L();
        hhcVar.U();
        arrayList.add(yfc.D(fg6.M0(2131752655, null)));
    }

    public final void g0(yfc yfcVar, View view) {
        if (yfcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new cn7(this, (byte) 23));
            return;
        }
        if (yfcVar.a == 16 && (yfcVar.H instanceof c89)) {
            if (!this.b.isEmpty()) {
                i0(yfcVar, view);
                return;
            }
            c89 c89Var = (c89) yfcVar.H;
            if (c89Var.g) {
                return;
            }
            Bundle j = ez6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", c89Var.b);
            gw1 gw1Var = new gw1(j);
            gw1Var.Nb(c89Var.a);
            presentFragment(gw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(yfc yfcVar, View view) {
        c89 c89Var = (c89) yfcVar.H;
        y79 y79Var = (y79) view;
        Integer valueOf = Integer.valueOf(c89Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = c89Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(c89Var.a));
        yfcVar.e = contains2;
        y79Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            ata ataVar = this.simpleActionBar;
            if (isEmpty) {
                ataVar.L();
            } else {
                ataVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            c89 c = d89.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !d89.g(c.b)) {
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
                if (((yfc) arrayList.get(i2)).H instanceof c89) {
                    ((c89) ((yfc) arrayList.get(i2)).H).c = i2;
                }
            }
            d89 f2 = d89.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = xg4.g(((c89) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new ir7((byte) 14));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((c89) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = xg4.g(((c89) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new sg2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.H1);
        d89.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
