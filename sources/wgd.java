// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wgd extends uuc implements f38 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, h8c h8cVar, int i, String str) {
        LinearLayout m = rl4.m(activity, 0);
        m.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = l8c.A6;
        n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, mgf.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, i2, h8cVar);
        textView.setText(cn.W2(str));
        m.addView(textView, mgf.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout q0(int i, int i2, h8c h8cVar, Context context, ArrayList arrayList) {
        LinearLayout j = dg9.j(context, 1);
        int i3 = i;
        while (i3 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            n9c.X(textView, l8c.t6, h8cVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = dg9.l(linearLayout, textView, mgf.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(cn.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            n9c.X(l, l8c.A6, h8cVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, mgf.o(-2, -2));
            j.addView(linearLayout, mgf.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void r0(Activity activity, ArrayList arrayList, h8c h8cVar, a9d a9dVar) {
        i01 i01Var;
        i01 j = j19.j(activity, false, 1, h8cVar);
        LinearLayout m = rl4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cn.M(24.0f), 0, 0);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        x57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(yg0Var, mgf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        j19.y(textView, l8c.A6, h8cVar, null, 2131742298);
        linearLayout.addView(textView, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        j19.y(textView2, l8c.t6, h8cVar, null, 2131742456);
        textView2.setMaxWidth(cn.M(330.0f));
        textView2.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, mgf.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout q0 = q0(0, size, h8cVar, activity, arrayList);
        LinearLayout q02 = q0(size, arrayList.size(), h8cVar, activity, arrayList);
        linearLayout3.addView(q0, mgf.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), mgf.o(10, 0));
        linearLayout3.addView(q02, mgf.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, mgf.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, mgf.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, mgf.o(-1, -2));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        m.addView(f81Var, mgf.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.E();
        if (a9dVar != null) {
            int i = l8c.k7;
            f81Var.setColor(l8c.u0(i, h8cVar));
            if (f81Var.getBackground() != null) {
                Drawable background = f81Var.getBackground();
                j9c M = n9c.M(i);
                f81Var.setBackground(background);
                n9c.j(f81Var, background, M, null, h8cVar);
            }
            f81Var.setText(xo6.M0(2131742582, null));
            i01Var = j;
            f81Var.setOnClickListener(new xh((Object) activity, (Object) h8cVar, (Object) a9dVar, (Object) i01Var, (byte) 19));
        } else {
            i01Var = j;
            f81Var.setText(xo6.M0(2131742568, null));
            f81Var.setOnClickListener(new mi(i01Var, (byte) 8));
        }
        i01Var.show();
    }

    public static void s0(Activity activity, h8c h8cVar, kyc kycVar) {
        i01 j = j19.j(activity, false, 1, h8cVar);
        LinearLayout m = rl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(8.0f));
        LinearLayout m2 = rl4.m(activity, 1);
        m2.setPadding(cn.M(36.0f), 0, cn.M(36.0f), 0);
        pic picVar = new pic(activity, h8cVar);
        picVar.setPadding(cn.M(0.0f), cn.M(24.0f), cn.M(0.0f), cn.M(4.0f));
        picVar.setEmojiSize(100);
        yg0 yg0Var = picVar.b;
        yg0Var.getImageReceiver().d = cn.u0();
        x57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(picVar, mgf.r(-1, -2, 7));
        String M0 = xo6.M0(2131742453, null);
        vj6 vj6Var = picVar.c;
        CharSequence m3 = u24.m(M0, vj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = xo6.M0(2131742454, null);
        vj6 vj6Var2 = picVar.d;
        picVar.a(m3, u24.m(M02, vj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        n9c.X(vj6Var, l8c.A6, h8cVar);
        n9c.X(vj6Var2, l8c.t6, h8cVar);
        j38.i(vj6Var);
        j38.i(vj6Var2);
        m2.addView(p0(activity, h8cVar, R.drawable.wallet_learn_hidden, xo6.M0(2131742452, null)));
        m2.addView(p0(activity, h8cVar, R.drawable.wallet_learn_warn, xo6.M0(2131742457, null)));
        m2.addView(p0(activity, h8cVar, R.drawable.wallet_learn_protected, xo6.M0(2131742451, null)));
        m.addView(m2, mgf.o(-1, -2));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        f81Var.i(xo6.M0(2131742455, null), false, true);
        m.addView(f81Var, mgf.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.E();
        f81Var.setOnClickListener(new xh((Object) f81Var, (Object) kycVar, (Object) j, (Object) h8cVar, (byte) 20));
        j.show();
    }

    @Override // uuc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != j38.i4 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r0.f(r10.public_key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0024, code lost:
    
        if (r8.f() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0.f(r10.public_key) == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // uuc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(ArrayList arrayList, suc sucVar) {
        List<xe5> list;
        c F = c.F(this.currentAccount);
        TL_wallet.WalletState walletState = F.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                pf5 pf5Var = F.c;
                if (pf5Var != null) {
                }
            }
            arrayList.add(htc.v(xo6.M0(2131742453, null)));
            htc e = htc.e(1, xo6.M0(2131742455, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(htc.E(xo6.M0(2131742450, null)));
            TL_wallet.WalletState walletState2 = F.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        pf5 pf5Var2 = F.c;
                        if (pf5Var2 != null) {
                        }
                    }
                }
                htc e2 = htc.e(4, xo6.M0(2131742580, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (xe5 xe5Var : list) {
                        if (xe5Var.e) {
                            boolean z2 = g41.a;
                        } else {
                            if (z) {
                                arrayList.add(htc.E(null));
                                arrayList.add(htc.v(xo6.M0(2131742469, null)));
                                z = false;
                            }
                            String str = xe5Var.a;
                            long j = xe5Var.c;
                            int i = xe5Var.b;
                            boolean z3 = xe5Var.e;
                            int i2 = ugd.b;
                            htc M = htc.M(ugd.class);
                            M.m = str;
                            M.C = j;
                            M.A = i;
                            M.r = z3;
                            arrayList.add(M);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(htc.E(xo6.M0(2131742468, null)));
                    return;
                }
                return;
            }
            arrayList.add(htc.v(xo6.M0(2131742566, null)));
            TL_wallet.WalletState walletState3 = F.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                htc e3 = htc.e(3, xo6.M0(2131742575, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(htc.E(xo6.M0(2131742628, null)));
            } else {
                htc e4 = htc.e(2, xo6.M0(2131742567, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(htc.E(xo6.M0(2131742631, null)));
            }
            htc e22 = htc.e(4, xo6.M0(2131742580, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // uuc
    public final CharSequence h0() {
        return xo6.M0(2131742519, null);
    }

    @Override // uuc
    public final void i0(htc htcVar, View view) {
        int i = htcVar.d;
        byte b = 1;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (!F.f()) {
                s0(getParentActivity(), getResourceProvider(), new qgd(this, (byte) 0));
                return;
            }
            pgd pgdVar = new pgd();
            pgdVar.s = F.G();
            presentFragment(pgdVar);
            return;
        }
        if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(500L);
            ddd dddVar = new ddd(this, efVar, F2);
            c.V("emulate disable backup: when ready");
            ln4 ln4Var = new ln4(F2, dddVar, (byte) 28);
            if (!F2.R() || F2.f == null) {
                F2.y.add(new WeakReference(ln4Var));
                return;
            } else {
                ln4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c F3 = c.F(this.currentAccount);
            qgd qgdVar = new qgd(this, b);
            c.V("enable backup: when ready...");
            F3.H0(new ln4(F3, qgdVar, (byte) 26));
            return;
        }
        if (i != 4) {
            if (htcVar.J(ugd.class)) {
                String charSequence = htcVar.m.toString();
                s0(getParentActivity(), getResourceProvider(), new gx0((Object) this, (Object) c.F(this.currentAccount), (Object) charSequence, (Object) new pf5(this.currentAccount, getParentActivity(), charSequence), (byte) 25));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = xo6.M0(2131742578, null);
        String M02 = xo6.M0(2131742579, null);
        boolean z = g41.a;
        ef f0 = el.f0(parentActivity, M0, M02, null, xo6.M0(2131742581, null), new qgd(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, f0.m1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // uuc
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final void k0() {
        ied.W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void l0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = g41.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = xo6.M0(2131742449, null);
        alertDialog$Builder.j(xo6.M0(2131742591, null), new kl8((Object) this, (Object) bool, (Object) F, (byte) 22));
        alertDialog$Builder.g(xo6.M0(2131742531, null), new l9a((Object) this, (Object) bool, (byte) 29));
        alertDialog$Builder.o();
    }

    public final void m0(kyc kycVar, pf5 pf5Var, ye5 ye5Var) {
        if (ye5Var == null) {
            kycVar.a("STORAGE_FAILED");
            return;
        }
        kycVar.a(null);
        ArrayList i = ye5Var.i();
        Activity parentActivity = getParentActivity();
        h8c h8cVar = this.resourceProvider;
        boolean z = g41.a;
        r0(parentActivity, i, h8cVar, new a9d(this, pf5Var, (byte) 22));
    }

    public final void n0(kyc kycVar, ye5 ye5Var, String str) {
        if (str != null) {
            kycVar.a(str);
        } else if (ye5Var == null) {
            kycVar.a("WORDS_NULL");
        } else {
            kycVar.a(null);
            r0(getParentActivity(), ye5Var.i(), this.resourceProvider, null);
        }
    }

    public final void o0(kyc kycVar) {
        c.F(this.currentAccount).H(true, false, false, new nn7(this, kycVar, (byte) 21));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ve5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
