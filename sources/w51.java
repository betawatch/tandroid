// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w51 extends dic implements zu7 {
    public static de e;

    public static int d0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) arrayList.get(i);
            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants)) {
                if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants)) {
                    if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowUsers)) {
                        if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers)) {
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) && c == 65535) {
                                c = privacyRule instanceof TLRPC.TL_privacyValueAllowAll ? (char) 0 : privacyRule instanceof TLRPC.TL_privacyValueDisallowAll ? (char) 1 : (char) 2;
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (c == 0 || (c == 65535 && z)) {
            return 0;
        }
        return c == 2 ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, iwb iwbVar) {
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof hva) && ((hva) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        ?? ieVar = z ? new ie(0, iwbVar, activity) : new AlertDialog$Builder(0, iwbVar, activity);
        String M0 = kh6.M0(2131752673, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        t51 t51Var = new t51(activity, iwbVar);
        dy6.d0(i).O(bm.G0(), true);
        t51Var.setInputType(49153);
        t51Var.setTextSize(1, 18.0f);
        t51Var.setText(tL_businessChatLink.title);
        int i2 = nwb.j5;
        lxb.X(t51Var, i2, iwbVar);
        lxb.l(t51Var, 34, nwb.Mi, iwbVar);
        lxb.l(t51Var, 30, nwb.Ne, null);
        t51Var.setHintText(kh6.M0(2131752675, null));
        t51Var.setSingleLine(true);
        t51Var.setFocusable(true);
        lxb.F(t51Var, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        t51Var.setImeOptions(6);
        t51Var.setBackgroundDrawable(null);
        t51Var.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout l = lu2.l(activity, 1);
        TextView textView = new TextView(activity);
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131752674, null));
        l.addView(textView, k1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(t51Var, k1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(l);
        deVar.a = bm.M(292.0f);
        t51Var.setOnEditorActionListener(new vf(t51Var, i, tL_businessChatLink, deVarArr, currentFocus, (byte) 1));
        ieVar.j(kh6.M0(2131751312, null), new wf(t51Var, i, tL_businessChatLink, b));
        ieVar.g(kh6.M0(2131752563, null), new zn0((byte) 14));
        if (z) {
            e = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, b2));
            e.setOnShowListener(new ch(t51Var, (byte) 2));
            e.r(250L);
        } else {
            deVar.P = new y0(currentFocus, t51Var, (byte) 12);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(t51Var, (byte) 9));
            deVarArr[0].setOnShowListener(new s51(currentFocus, t51Var, b2));
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        t51Var.setSelection(t51Var.getText().length());
    }

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        fvb fvbVar = null;
        String M0 = kh6.M0(2131752684, null);
        String M02 = kh6.M0(2131752677, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.k = R.raw.biz_links;
        arrayList.add(sgcVar);
        bicVar.V();
        a61 d = a61.d(this.currentAccount);
        if (d.b.size() < xi7.s1(d.a).n4.x2.f()) {
            sgc c = sgc.c(1, R.drawable.menu_link_create, kh6.M0(2131752683, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = a61.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            v51 v51Var = new v51();
            v51Var.a = (TL_account.TL_businessChatLink) obj;
            sgc sgcVar2 = new sgc(29);
            sgcVar2.H = v51Var;
            arrayList.add(sgcVar2);
        }
        bicVar.U();
        TLRPC.User f = njc.h(this.currentAccount).f();
        String k = k10.k(new StringBuilder(), xi7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = bkc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = sx2.r(this.currentAccount).v(6);
        ArrayList v2 = sx2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = k10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? kh6.a0(null, null, 2131752678, arrayList3.get(0), arrayList3.get(1)) : kh6.a0(null, null, 2131752679, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                pj pjVar = new pj(k10.i("https://", str), fvbVar);
                pjVar.f = this;
                spannableString.setSpan(pjVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(sgc.D(spannableString));
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131752684, null);
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        final byte b = 0;
        if (sgcVar.a == 29) {
            Object obj = sgcVar.H;
            if (obj instanceof v51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj).a;
                wz5 K = wz5.K(this, view);
                K.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new ct0(tL_businessChatLink, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, kh6.M0(2131748660, null), new Runnable(this) { // from class: q51
                    public final /* synthetic */ w51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b3) {
                            case 0:
                                w51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = kh6.M0(2131752681, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = kh6.M0(2131752682, null);
                                alertDialog$Builder.j(kh6.M0(2131745987, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, w51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, kh6.M0(2131745944, null), new Runnable(this) { // from class: q51
                    public final /* synthetic */ w51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b3) {
                            case 0:
                                w51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = kh6.M0(2131752681, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = kh6.M0(2131752682, null);
                                alertDialog$Builder.j(kh6.M0(2131745987, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, w51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, kh6.M0(2131751556, null), new Runnable(this) { // from class: q51
                    public final /* synthetic */ w51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        w51 w51Var = this.b;
                        switch (b32) {
                            case 0:
                                w51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = kh6.M0(2131752681, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = kh6.M0(2131752682, null);
                                alertDialog$Builder.j(kh6.M0(2131745987, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, w51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(w51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                w51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(kh6.M0(2131752684, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i == dv7.L1 || i == dv7.m0) {
            za zaVar = this.a;
            if (zaVar == null || (bicVar = zaVar.h3) == null) {
                return;
            }
            bicVar.O(true);
            return;
        }
        if (i != dv7.M1) {
            if (i == dv7.N1) {
                a61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = j07.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new kw1(j));
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        a61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        de deVar = e;
        if (deVar == null || !deVar.isShowing()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e.dismiss();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.L1);
        getNotificationCenter().b(this, dv7.M1);
        getNotificationCenter().b(this, dv7.N1);
        getNotificationCenter().b(this, dv7.m0);
        a61 d = a61.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        sx2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.L1);
        getNotificationCenter().n(this, dv7.M1);
        getNotificationCenter().n(this, dv7.N1);
        getNotificationCenter().n(this, dv7.m0);
        e41.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
