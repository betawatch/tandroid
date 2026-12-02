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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class z41 extends sec implements kr7 {
    public static hd e;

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
    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, atb atbVar) {
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof wra) && ((wra) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        ?? mdVar = z ? new md(0, atbVar, activity) : new AlertDialog$Builder(0, atbVar, activity);
        String M0 = ue6.M0(2131752672, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        w41 w41Var = new w41(activity, atbVar);
        nv6.d0(i).O(gl.G0(), true);
        w41Var.setInputType(49153);
        w41Var.setTextSize(1, 18.0f);
        w41Var.setText(tL_businessChatLink.title);
        int i2 = etb.j5;
        cub.X(w41Var, i2, atbVar);
        cub.l(w41Var, 34, etb.Oi, atbVar);
        cub.l(w41Var, 30, etb.Ne, null);
        w41Var.setHintText(ue6.M0(2131752674, null));
        w41Var.setSingleLine(true);
        w41Var.setFocusable(true);
        cub.F(w41Var, etb.k6, etb.l6, etb.p7, atbVar);
        w41Var.setImeOptions(6);
        w41Var.setBackgroundDrawable(null);
        w41Var.setPadding(0, 0, gl.M(42.0f), 0);
        LinearLayout l = nf4.l(activity, 1);
        TextView textView = new TextView(activity);
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131752673, null));
        l.addView(textView, vxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(w41Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(l);
        hdVar.a = gl.M(292.0f);
        w41Var.setOnEditorActionListener(new ze(w41Var, i, tL_businessChatLink, hdVarArr, currentFocus, (byte) 1));
        mdVar.j(ue6.M0(2131751311, null), new af(w41Var, i, tL_businessChatLink, b));
        mdVar.g(ue6.M0(2131752562, null), new cn0((byte) 14));
        if (z) {
            e = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(currentFocus, (byte) 0));
            e.setOnShowListener(new hg(w41Var, (byte) 2));
            e.q(250L);
        } else {
            hdVar.P = new y0(currentFocus, w41Var, (byte) 11);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new o1(w41Var, (byte) 9));
            hdVarArr[0].setOnShowListener(new v41(currentFocus, w41Var, b2));
            hdVarArr[0].show();
        }
        hdVarArr[0].k0 = false;
        w41Var.setSelection(w41Var.getText().length());
    }

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        wrb wrbVar = null;
        String M0 = ue6.M0(2131752683, null);
        String M02 = ue6.M0(2131752676, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.k = R.raw.biz_links;
        arrayList.add(hdcVar);
        qecVar.V();
        d51 d = d51.d(this.currentAccount);
        if (d.b.size() < fg7.s1(d.a).l4.v2.f()) {
            hdc c = hdc.c(1, R.drawable.menu_link_create, ue6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = d51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            y41 y41Var = new y41();
            y41Var.a = (TL_account.TL_businessChatLink) obj;
            hdc hdcVar2 = new hdc(29);
            hdcVar2.H = y41Var;
            arrayList.add(hdcVar2);
        }
        qecVar.U();
        TLRPC.User f = dgc.h(this.currentAccount).f();
        String k = m00.k(new StringBuilder(), fg7.s1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = rgc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = pw2.r(this.currentAccount).v(6);
        ArrayList v2 = pw2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = m00.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? ue6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1)) : ue6.a0(null, null, 2131752678, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                ui uiVar = new ui(m00.i("https://", str), wrbVar);
                uiVar.f = this;
                spannableString.setSpan(uiVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(hdc.D(spannableString));
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131752683, null);
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        final byte b = 0;
        if (hdcVar.a == 29) {
            Object obj = hdcVar.H;
            if (obj instanceof y41) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((y41) obj).a;
                hx5 K = hx5.K(this, view);
                K.b(R.drawable.msg_copy, ue6.M0(2131751724, null), new gs0(tL_businessChatLink, (byte) 12), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, ue6.M0(2131748668, null), new Runnable(this) { // from class: t41
                    public final /* synthetic */ z41 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        z41 z41Var = this.b;
                        switch (b3) {
                            case 0:
                                z41Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z41Var.getResourceProvider(), z41Var.getParentActivity());
                                String M0 = ue6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131752681, null);
                                alertDialog$Builder.j(ue6.M0(2131746035, null), new t01(z41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                z41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, z41Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(z41Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                z41Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, ue6.M0(2131745992, null), new Runnable(this) { // from class: t41
                    public final /* synthetic */ z41 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        z41 z41Var = this.b;
                        switch (b3) {
                            case 0:
                                z41Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z41Var.getResourceProvider(), z41Var.getParentActivity());
                                String M0 = ue6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131752681, null);
                                alertDialog$Builder.j(ue6.M0(2131746035, null), new t01(z41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                z41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, z41Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(z41Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                z41Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new Runnable(this) { // from class: t41
                    public final /* synthetic */ z41 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        z41 z41Var = this.b;
                        switch (b32) {
                            case 0:
                                z41Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z41Var.getResourceProvider(), z41Var.getParentActivity());
                                String M0 = ue6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131752681, null);
                                alertDialog$Builder.j(ue6.M0(2131746035, null), new t01(z41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                z41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, z41Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(z41Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                z41Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(ue6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i == or7.J1 || i == or7.k0) {
            va vaVar = this.a;
            if (vaVar == null || (qecVar = vaVar.g3) == null) {
                return;
            }
            qecVar.O(true);
            return;
        }
        if (i != or7.K1) {
            if (i == or7.L1) {
                d51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = rw6.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new ov1(j));
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        d51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        hd hdVar = e;
        if (hdVar == null || !hdVar.isShowing()) {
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
        getNotificationCenter().b(this, or7.J1);
        getNotificationCenter().b(this, or7.K1);
        getNotificationCenter().b(this, or7.L1);
        getNotificationCenter().b(this, or7.k0);
        d51 d = d51.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        pw2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.J1);
        getNotificationCenter().n(this, or7.K1);
        getNotificationCenter().n(this, or7.L1);
        getNotificationCenter().n(this, or7.k0);
        h31.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
