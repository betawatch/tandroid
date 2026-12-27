// default package

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w3b extends e implements a38 {
    public tj9 a;
    public TextView b;
    public TextView c;
    public z71 d;
    public z71 e;
    public z71 f;
    public boolean h;

    public static z71 h0(LinearLayout linearLayout, String str, Runnable runnable) {
        z71 z71Var = new z71(null, linearLayout.getContext(), false);
        z71Var.setRoundRadius(24);
        z71Var.i(str, false, true);
        z71Var.setOnClickListener(new jr3(runnable, (byte) 9));
        linearLayout.addView(z71Var, tzg.o(-1, 48));
        return z71Var;
    }

    public static Dialog k0(e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        c4b n = c4b.n(eVar.getCurrentAccount());
        TLRPC.User f = mfe.h(eVar.getCurrentAccount()).f();
        String k = (f == null || TextUtils.isEmpty(f.phone)) ? "" : ayb.k(new StringBuilder("+"), f.phone, wn8.g());
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = qo6.M0(2131744870, null);
        alertDialog$Builder.a.X = an.X2(qo6.a0(null, null, 2131744871, k));
        alertDialog$Builder.j(qo6.M0(2131744852, null), new i6(eVar, (byte) 6));
        alertDialog$Builder.g(qo6.M0(2131744872, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new y3b(n, (byte) 12));
        }
        return showDialog;
    }

    public static void m0(e eVar, Runnable runnable) {
        TL_account.inputSimStatus inputsimstatus;
        c4b n = c4b.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.D.f && h4b.b(a.b)) {
            g4b d = h4b.d(n.d, a.b, n.a());
            if (!d.b && (inputsimstatus = d.a) != null && inputsimstatus.status == w8c.a && !inputsimstatus.ambiguous) {
                if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                    n.getConnectionsManager().sendRequest(new asc((byte) 8), new x3b(n, new rx9(new pu9(runnable, eVar, (byte) 13), (byte) 9), (byte) 1), 2);
                    return;
                }
            }
        }
        n0(eVar, runnable, false);
    }

    public static void n0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final TLRPC.User f = mfe.h(currentAccount).f();
        if (f == null || TextUtils.isEmpty(f.phone)) {
            runnable.run();
            return;
        }
        final ntc ntcVar = new ntc();
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        ntcVar.settings = tL_codeSettings;
        tL_codeSettings.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (ntcVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z2 = a41.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences.edit().remove("sms_hash").apply();
        }
        SmsReceiver.a = -1;
        SmsReceiver.d = false;
        final Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + f.phone);
        bundle.putString("phoneFormated", f.phone);
        ConnectionsManager.getInstance(currentAccount).sendRequest(ntcVar, new RequestDelegate() { // from class: u3b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new js7(runnable, tLObject, f, bundle, eVar, z, tL_error, currentAccount, ntcVar));
            }
        }, 2);
    }

    public static void p0(e eVar) {
        c4b n = c4b.n(eVar.getCurrentAccount());
        if (!n.r()) {
            m0(eVar, new wd((byte) 10));
        } else {
            Utilities.d.b(new tja((Object) n, (Object) new f85(eVar, (byte) 2), (byte) 20));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        org.telegram.ui.ActionBar.a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        createActionBar.setCastShadows(false);
        return createActionBar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(ord.v0(null, ord.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(32.0f), an.M(32.0f) + an.m, an.M(32.0f), an.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, tzg.l(1.0f, -1, -2));
        LinearLayout j = de9.j(context, 1);
        linearLayout.addView(j, tzg.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        tj9 tj9Var = new tj9(context);
        this.a = tj9Var;
        tj9Var.setAutoRepeat(true);
        this.a.f(R.raw.utyan_change_number, e38.p2, e38.p2, null);
        this.a.d();
        linearLayout2.addView(this.a, tzg.t(e38.p2, e38.p2, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(ord.v0(null, ord.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(an.o());
        this.b.setGravity(17);
        TextView l = de9.l(linearLayout2, this.b, tzg.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = l;
        l.setTextColor(ord.v0(null, ord.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, tzg.t(-2, -2, 1, 0, 0, 0, 28));
        z71 g = ayb.g(24, null, context, true);
        this.d = g;
        g.i(qo6.M0(2131744852, null), false, true);
        this.d.setOnClickListener(new nta(this, (byte) 5));
        linearLayout2.addView(this.d, tzg.o(-1, 48));
        this.e = h0(j, qo6.M0(2131744873, null), new v3b(this, (byte) 0));
        h0(j, qo6.M0(2131751378, null), new v3b(this, (byte) 1));
        this.f = h0(j, qo6.M0(2131744855, null), new v3b(this, (byte) 2));
        h0(j, qo6.M0(2131748382, null), new v3b(this, (byte) 3)).setTextColor(ord.v0(null, ord.j7, false));
        this.fragmentView = frameLayout;
        o0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.h3) {
            o0();
        }
    }

    public final void i0() {
        if (this.h) {
            return;
        }
        c4b n = c4b.n(this.currentAccount);
        if (!n.r()) {
            l0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new tja((Object) n, (Object) new rx9(this, (byte) 8), (byte) 20));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final ArrayList j0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && mfe.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public final void l0() {
        TLRPC.User f;
        if (this.h || getParentActivity() == null || (f = getUserConfig().f()) == null || TextUtils.isEmpty(f.phone)) {
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        m0(this, new v3b(this, (byte) 4));
    }

    public final void o0() {
        if (this.fragmentView == null) {
            return;
        }
        c4b n = c4b.n(this.currentAccount);
        boolean z = f4b.e(a.b).b == 1;
        TLRPC.User f = getUserConfig().f();
        String k = (f == null || TextUtils.isEmpty(f.phone)) ? "" : ayb.k(new StringBuilder("+"), f.phone, wn8.g());
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(qo6.M0(2131744862, null));
            de9.q(null, null, 2131744863, new Object[]{k}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(z ? 0 : 8);
        } else if (z) {
            textView.setText(qo6.M0(2131744853, null));
            de9.q(null, null, 2131744854, new Object[]{k}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(qo6.M0(2131744853, null));
            de9.q(null, null, 2131744869, new Object[]{k}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        this.f.setVisibility(j0().isEmpty() ? 8 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, e38.h3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.h3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o0();
        Utilities.d.b(new y3b(c4b.n(this.currentAccount), (byte) 12));
    }
}
