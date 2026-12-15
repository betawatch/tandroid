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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w51 extends xjc implements qv7 {
    public static de e;

    public static int e0(ArrayList arrayList) {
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
    public static void h0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, cyb cybVar) {
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof pwa) && ((pwa) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        ?? ieVar = z ? new ie(0, cybVar, activity) : new AlertDialog$Builder(0, cybVar, activity);
        String M0 = ki6.M0(2131752674, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        t51 t51Var = new t51(activity, cybVar);
        sy6.d0(i).O(bm.G0(), true);
        t51Var.setInputType(49153);
        t51Var.setTextSize(1, 18.0f);
        t51Var.setText(tL_businessChatLink.title);
        int i2 = gyb.d5;
        izb.X(t51Var, i2, cybVar);
        izb.l(t51Var, 34, gyb.Gi, cybVar);
        izb.l(t51Var, 30, gyb.He, null);
        t51Var.setHintText(ki6.M0(2131752676, null));
        t51Var.setSingleLine(true);
        t51Var.setFocusable(true);
        izb.F(t51Var, gyb.e6, gyb.f6, gyb.j7, cybVar);
        t51Var.setImeOptions(6);
        t51Var.setBackgroundDrawable(null);
        t51Var.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout k = zu2.k(activity, 1);
        TextView textView = new TextView(activity);
        izb.X(textView, i2, cybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131752675, null));
        k.addView(textView, l3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(t51Var, l3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(k);
        deVar.a = bm.M(292.0f);
        t51Var.setOnEditorActionListener(new vf(t51Var, i, tL_businessChatLink, deVarArr, currentFocus, (byte) 1));
        ieVar.j(ki6.M0(2131751313, null), new wf(t51Var, i, tL_businessChatLink, b));
        ieVar.g(ki6.M0(2131752564, null), new ao0((byte) 14));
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

    @Override // xjc
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        zwb zwbVar = null;
        String M0 = ki6.M0(2131752685, null);
        String M02 = ki6.M0(2131752678, null);
        kic kicVar = new kic(2);
        kicVar.m = M0;
        kicVar.p = M02;
        kicVar.k = R.raw.biz_links;
        arrayList.add(kicVar);
        vjcVar.V();
        a61 d = a61.d(this.currentAccount);
        if (d.b.size() < oj7.s1(d.a).n4.v2.f()) {
            kic c = kic.c(1, R.drawable.menu_link_create, ki6.M0(2131752684, null));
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
            kic kicVar2 = new kic(29);
            kicVar2.H = v51Var;
            arrayList.add(kicVar2);
        }
        vjcVar.U();
        TLRPC.User f = ilc.h(this.currentAccount).f();
        String l = o40.l(new StringBuilder(), oj7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = wlc.p(f);
        if (p != null) {
            arrayList3.add(l.concat(p));
        }
        ArrayList v = by2.r(this.currentAccount).v(6);
        ArrayList v2 = by2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (e0(v) != 1 || e0(v2) != 2)) {
            StringBuilder m = o40.m(l, "+");
            m.append(f.phone);
            arrayList3.add(m.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? ki6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1)) : ki6.a0(null, null, 2131752680, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                pj pjVar = new pj(o40.j("https://", str), zwbVar);
                pjVar.f = this;
                spannableString.setSpan(pjVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(kic.E(spannableString));
    }

    @Override // xjc
    public final CharSequence b0() {
        return ki6.M0(2131752685, null);
    }

    @Override // xjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(ki6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        return this.fragmentView;
    }

    @Override // xjc
    public final boolean d0(kic kicVar, View view) {
        final byte b = 0;
        if (kicVar.a == 29) {
            Object obj = kicVar.H;
            if (obj instanceof v51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj).a;
                v06 K = v06.K(this, view);
                K.b(R.drawable.msg_copy, ki6.M0(2131751726, null), new ct0(tL_businessChatLink, (byte) 13), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, ki6.M0(2131748643, null), new Runnable(this) { // from class: q51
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
                                w51Var.f0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = ki6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ki6.M0(2131752683, null);
                                alertDialog$Builder.j(ki6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, w51Var.getResourceProvider());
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
                K.b(R.drawable.msg_edit, ki6.M0(2131745920, null), new Runnable(this) { // from class: q51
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
                                w51Var.f0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = ki6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ki6.M0(2131752683, null);
                                alertDialog$Builder.j(ki6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, w51Var.getResourceProvider());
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
                K.b(R.drawable.msg_delete, ki6.M0(2131751557, null), new Runnable(this) { // from class: q51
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
                                w51Var.f0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w51Var.getResourceProvider(), w51Var.getParentActivity());
                                String M0 = ki6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ki6.M0(2131752683, null);
                                alertDialog$Builder.j(ki6.M0(2131745963, null), new q11(w51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                w51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, w51Var.getResourceProvider());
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
                K.Z(this.a.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if (i == uv7.L1 || i == uv7.m0) {
            za zaVar = this.a;
            if (zaVar == null || (vjcVar = zaVar.h3) == null) {
                return;
            }
            vjcVar.O(true);
            return;
        }
        if (i != uv7.M1) {
            if (i == uv7.N1) {
                a61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = g37.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new gw1(j));
        }
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        h0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void g0(TL_account.TL_businessChatLink tL_businessChatLink) {
        a61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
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
        getNotificationCenter().b(this, uv7.L1);
        getNotificationCenter().b(this, uv7.M1);
        getNotificationCenter().b(this, uv7.N1);
        getNotificationCenter().b(this, uv7.m0);
        a61 d = a61.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        by2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.L1);
        getNotificationCenter().n(this, uv7.M1);
        getNotificationCenter().n(this, uv7.N1);
        getNotificationCenter().n(this, uv7.m0);
        e41.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
