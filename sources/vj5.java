// default package

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj5 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ View d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ ViewGroup h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ vj5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.c = obj;
        this.d = view;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.b = i;
        this.h = viewGroup;
        this.i = obj5;
        this.j = obj6;
        this.k = obj7;
        this.l = obj8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x057a, code lost:
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f3  */
    /* JADX WARN: Type inference failed for: r10v10, types: [dpb] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [cpb[], java.lang.String, w51[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [dpb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [qvc] */
    /* JADX WARN: Type inference failed for: r7v13, types: [rvc] */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        lp7 lp7Var;
        hz0 hz0Var;
        lp7 lp7Var2;
        hz0 hz0Var2;
        int i2;
        char c;
        lp7 lp7Var3;
        hz0 hz0Var3;
        int i3;
        rvc rvcVar;
        dpb dpbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        gy7 c2;
        ?? r14;
        lp7 lp7Var4;
        hz0 hz0Var4;
        byte b = this.a;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        ViewGroup viewGroup = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        View view = this.d;
        Object obj9 = this.c;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj9;
                md6 md6Var = (md6) obj7;
                gd gdVar = (gd) viewGroup;
                gd gdVar2 = (gd) obj5;
                gd gdVar3 = (gd) obj4;
                wj5 wj5Var = (wj5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((a61) view).i(e5b.Z0(false, of6.a0(null, null, 2131744799, of6.E(intValue, ',')), (mo2[]) obj8), true, true);
                md6Var.g = jArr[0];
                ((hd6) obj6).set(md6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = xj5.b(i4, intValue2, 0);
                int b3 = xj5.b(i4, num.intValue(), 1);
                int b4 = xj5.b(i4, num.intValue(), 2);
                ((un) gdVar.b).c(b2 >= 60 ? of6.a0(null, null, 2131745021, Integer.valueOf(b2 / 60)) : of6.a0(null, null, 2131745019, Integer.valueOf(b2)), true, true);
                ((un) gdVar2.b).c(of6.E(b3, ','), true, true);
                ((un) gdVar3.b).c(of6.E(b4, ','), true, true);
                wj5Var.f(xj5.b(i4, num.intValue(), 3), xj5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                awc awcVar = (awc) view;
                TextView textView = (TextView) obj8;
                final lp7[] lp7VarArr = (lp7[]) obj7;
                final rtb rtbVar = (rtb) obj6;
                dpb dpbVar2 = (dpb) viewGroup;
                kic kicVar = (kic) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof voc) && ((voc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                awcVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(of6.M0(2131742568, null));
                    if (z6 && (lp7Var4 = lp7VarArr[0]) != null && (hz0Var4 = lp7Var4.k1) != null) {
                        hz0Var4.setTitle(of6.M0(2131742582, null));
                    }
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z4;
                    z2 = z5;
                } else if (wallettransaction.key_change) {
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z4;
                    z2 = z5;
                    if (z6 && (lp7Var = lp7VarArr[0]) != null && (hz0Var = lp7Var.k1) != null) {
                        hz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749253));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        uub.X(awcVar, z5 ? wtb.z6 : wtb.Fi, rtbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(wtb.v0(z4 ? wtb.lk : wtb.G6, rtbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749253));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, u);
                        int length = u.length() + indexOf;
                        if (indexOf > 0) {
                            z2 = z5;
                            context = context3;
                            i2 = 33;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                        } else {
                            context = context3;
                            z2 = z5;
                            i2 = 33;
                        }
                        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                        }
                        awcVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? of6.M0(2131742759, null) : pgc.a(textView, of6.M0(2131742631, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(wtb.v0(wallettransaction.failed ? wtb.p7 : wtb.n6, rtbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(of6.V(null, null, 2131742545, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (lp7Var3 = lp7VarArr[c]) != null && (hz0Var3 = lp7Var3.k1) != null) {
                            hz0Var3.setTitle(c.p("Grams", u, 2131749253));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (lp7Var2 = lp7VarArr[0]) != null && (hz0Var2 = lp7Var2.k1) != null) {
                            hz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? of6.M0(2131742813, null) : wallettransaction.nft.name);
                        }
                    }
                }
                dpbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !lhc.C(X1.id)) {
                        dpbVar2.n(z ? of6.M0(2131742632, null) : of6.M0(2131742657, null), i, wallettransactionpeeruser.user_id, new tyb((Object) kicVar, (Object) lp7VarArr, (Object) wallettransactionpeeruser, (byte) 24), of6.M0(2131742639, null), kicVar != null ? null : new imc(lp7VarArr, X1, (byte) 19));
                    }
                    dpb dpbVar3 = dpbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        dpbVar3.j(of6.M0(2131742766, null), wallettransactionpeeruser.domain, new tyb((Object) lp7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 25));
                    }
                    i3 = i;
                    dpbVar = dpbVar3;
                } else {
                    dpb dpbVar4 = dpbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (yg7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            dpbVar4.o(z ? of6.M0(2131742632, null) : of6.M0(2131742657, null), i, -walletTransactionPeer2.channel_id, new tyb((Object) kicVar, (Object) lp7VarArr, (Object) walletTransactionPeer2, (byte) 26));
                        }
                        i3 = i;
                        dpbVar = dpbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            dpbVar = dpbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                dpbVar4.j(of6.M0(2131742766, null), walletTransactionPeer2.domain, new Runnable() { // from class: qvc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        lp7[] lp7VarArr2 = lp7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                                    j0dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(j0dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lp7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                                    j0dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(j0dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lp7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                dpbVar = dpbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        dpbVar = dpbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            dpbVar = dpbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    dpbVar4.j(z ? of6.M0(2131742632, null) : of6.M0(2131742657, null), wallettransactionpeeraddress.domain, new rc((byte) 10));
                                    dpbVar = dpbVar4;
                                } else {
                                    String M0 = z ? of6.M0(2131742632, null) : of6.M0(2131742657, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: rvc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            lp7[] lp7VarArr2 = lp7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: evc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        j0d j0dVar = new j0d(wallettransactionpeeraddress3.address);
                                                                        j0dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(j0dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        j0d j0dVar2 = new j0d(wallettransactionpeeraddress3.address);
                                                                        j0dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(j0dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lp7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: evc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        j0d j0dVar = new j0d(wallettransactionpeeraddress3.address);
                                                                        j0dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(j0dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        j0d j0dVar2 = new j0d(wallettransactionpeeraddress3.address);
                                                                        j0dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(j0dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lp7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = of6.M0(2131742639, null);
                                    if (kicVar != null) {
                                        rvcVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        rvcVar = new Runnable() { // from class: rvc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                lp7[] lp7VarArr2 = lp7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: evc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            j0d j0dVar = new j0d(wallettransactionpeeraddress3.address);
                                                                            j0dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(j0dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            j0d j0dVar2 = new j0d(wallettransactionpeeraddress3.address);
                                                                            j0dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(j0dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lp7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: evc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            j0d j0dVar = new j0d(wallettransactionpeeraddress3.address);
                                                                            j0dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(j0dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            j0d j0dVar2 = new j0d(wallettransactionpeeraddress3.address);
                                                                            j0dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(j0dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lp7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    dpbVar4.i(M0, str, runnable, M02, rvcVar);
                                    dpbVar = dpbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = gy7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    dpbVar.g(of6.M0(2131742687, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        dpbVar.g(of6.M0(z8 ? 2131749490 : 2131749488, null), fy7.j(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        dpbVar.g(of6.M0(2131749489, r14), fy7.k(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        dpbVar.g(of6.M0(2131749492, r14), of6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        dpbVar.g(of6.M0(2131749494, r14), fy7.j(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        dpbVar.k(of6.M0(c2.m, r14), xwc.o0(str2, new Runnable() { // from class: svc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                rtb rtbVar2 = rtbVar;
                                lp7[] lp7VarArr2 = lp7VarArr;
                                switch (b9) {
                                    case 0:
                                        new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                        break;
                                    default:
                                        new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    y65 c3 = y65.c(i3);
                    dpbVar.g(of6.M0(2131742586, null), of6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742592 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742590 : 2131742591, null), null, null);
                    if ((wallettransaction.peer instanceof x65) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        fwc fwcVar = new fwc(context2, c3);
                        fwcVar.setGravity(16);
                        fwcVar.setIncludeFontPadding(false);
                        fwcVar.setTextSize(1, 14.0f);
                        uub.X(fwcVar, wtb.G6, rtbVar);
                        dpbVar.d(fwcVar, of6.M0(2131742583, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            dpbVar.k(of6.M0(2131742840, null), xwc.o0(walletTransactionPeer.address, new Runnable() { // from class: svc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    rtb rtbVar2 = rtbVar;
                                    lp7[] lp7VarArr2 = lp7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                            break;
                                        default:
                                            new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(kicVar != null && !(!z3 && yg7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !lhc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? of6.M0(2131742639, null) : null, new Runnable() { // from class: qvc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    lp7[] lp7VarArr2 = lp7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                                j0dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(j0dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lp7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                                j0dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(j0dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lp7VarArr2[0].dismiss();
                                            break;
                                    }
                                }
                            });
                        }
                        if (abs2 > 0) {
                            j = abs2;
                            if (wallettransaction.nft == null) {
                                break;
                            }
                            TextView textView2 = new TextView(context2);
                            textViewArr[0] = textView2;
                            textView2.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            uub.X(textViewArr[0], !z2 ? wtb.z6 : wtb.G6, rtbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(xwc.p0(i3, j, rtbVar));
                            r11 = 0;
                            dpbVar.d(textViewArr[0], of6.M0(2131742757, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            mo2 mo2Var = new mo2(R.drawable.wallet_gram_small, 2);
                            mo2Var.d = false;
                            mo2Var.c(ol.M(16.0f));
                            float M = ol.M(1.0f);
                            mo2Var.r = 0.0f;
                            mo2Var.s = M;
                            spannableStringBuilder3.setSpan(mo2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) of6.M0(2131742754, null));
                            dpbVar.f(of6.M0(2131742757, null), spannableStringBuilder3, "?", new tb7((Object) context2, (Object) rtbVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            uub.X(textViewArr[0], !z2 ? wtb.z6 : wtb.G6, rtbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(xwc.p0(i3, j, rtbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(of6.M0(2131748522, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new xe6(ol.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            dpbVar.d(textViewArr[0], of6.M0(2131742757, null));
                        }
                        if (wallettransaction.date == 0) {
                            dpbVar.g(of6.M0(2131742781, r11), of6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b92 = 1;
                final byte b102 = 0;
                dpbVar.k(of6.M0(2131742840, null), xwc.o0(walletTransactionPeer.address, new Runnable() { // from class: svc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        rtb rtbVar2 = rtbVar;
                        lp7[] lp7VarArr2 = lp7VarArr;
                        switch (b922) {
                            case 0:
                                new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                break;
                            default:
                                new b41(lp7VarArr2[0].E, rtbVar2).Q(R.raw.copy, 36, of6.M0(2131742838, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(kicVar != null && !(!z3 && yg7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !lhc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? of6.M0(2131742639, null) : null, new Runnable() { // from class: qvc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        lp7[] lp7VarArr2 = lp7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                    j0dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(j0dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lp7VarArr2[0].dismiss();
                                break;
                            default:
                                lp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tvc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    j0d j0dVar = new j0d(walletTransactionPeer4.address);
                                                    j0dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(j0dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new j0d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lp7VarArr2[0].dismiss();
                                break;
                        }
                    }
                });
                if (abs2 > 0) {
                }
                if (wallettransaction.date == 0) {
                }
                break;
        }
    }
}
