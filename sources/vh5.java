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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh5 implements rfc {
    public final /* synthetic */ byte a = 1;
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

    public /* synthetic */ vh5(LinearLayout linearLayout, ctc ctcVar, wqb wqbVar, int i, TextView textView, pn7[] pn7VarArr, hmb hmbVar, mfc mfcVar, Context context, TextView[] textViewArr, SpannableString[] spannableStringArr) {
        this.c = linearLayout;
        this.d = ctcVar;
        this.e = wqbVar;
        this.b = i;
        this.f = textView;
        this.g = pn7VarArr;
        this.h = hmbVar;
        this.i = mfcVar;
        this.j = context;
        this.k = textViewArr;
        this.l = spannableStringArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04d1, code lost:
    
        if (r1.preview == false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04f4  */
    /* JADX WARN: Type inference failed for: r11v7, types: [ssc] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5, types: [hmb] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r3v18, types: [rsc] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [gmb[], java.lang.String, y51[]] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [hmb] */
    /* JADX WARN: Type inference failed for: r9v8, types: [hmb] */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Context context;
        SpannableString[] spannableStringArr;
        long j;
        boolean z;
        pn7 pn7Var;
        jz0 jz0Var;
        int i;
        ssc sscVar;
        ?? r9;
        ?? r16;
        long j2;
        Context context2;
        long j3;
        ?? r7;
        ov7 c;
        ?? r15;
        pn7 pn7Var2;
        jz0 jz0Var2;
        int i2;
        char c2;
        pn7 pn7Var3;
        jz0 jz0Var3;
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
                mb6 mb6Var = (mb6) obj7;
                zd zdVar = (zd) viewGroup;
                zd zdVar2 = (zd) obj5;
                zd zdVar3 = (zd) obj4;
                wh5 wh5Var = (wh5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((c61) view).i(h2b.Z0(false, nd6.a0(null, null, 2131744781, nd6.E(intValue, ',')), (do2[]) obj8), true, true);
                mb6Var.g = jArr[0];
                ((hb6) obj6).set(mb6Var);
                int intValue2 = num.intValue();
                int i3 = this.b;
                int b2 = xh5.b(i3, intValue2, 0);
                int b3 = xh5.b(i3, num.intValue(), 1);
                int b4 = xh5.b(i3, num.intValue(), 2);
                ((jo) zdVar.b).c(b2 >= 60 ? nd6.a0(null, null, 2131745002, Integer.valueOf(b2 / 60)) : nd6.a0(null, null, 2131745000, Integer.valueOf(b2)), true, true);
                ((jo) zdVar2.b).c(nd6.E(b3, ','), true, true);
                ((jo) zdVar3.b).c(nd6.E(b4, ','), true, true);
                wh5Var.f(xh5.b(i3, num.intValue(), 3), xh5.b(i3, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                ctc ctcVar = (ctc) view;
                final wqb wqbVar = (wqb) obj8;
                TextView textView = (TextView) obj7;
                final pn7[] pn7VarArr = (pn7[]) obj6;
                hmb hmbVar = (hmb) viewGroup;
                mfc mfcVar = (mfc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr = (TextView[]) obj3;
                SpannableString[] spannableStringArr2 = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                final byte b5 = 1;
                boolean z2 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z3 = wallettransaction.pending || wallettransaction.failed;
                boolean z4 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof xlc) && ((xlc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z5 = wallettransaction.key_change;
                int i4 = this.b;
                boolean z6 = z4;
                if (z5) {
                    context = context3;
                    spannableStringArr = spannableStringArr2;
                    j = abs2;
                    z = z2;
                    if (z6 && (pn7Var = pn7VarArr[0]) != null && (jz0Var = pn7Var.o1) != null) {
                        jz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749229));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        asb.X(ctcVar, z3 ? brb.z6 : brb.Fi, wqbVar);
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        context = context3;
                        u.insert(0, (CharSequence) (z2 ? "+" : "–"));
                        if (z3) {
                            spannableStringArr = spannableStringArr2;
                            j = abs2;
                        } else {
                            spannableStringArr = spannableStringArr2;
                            j = abs2;
                            u.setSpan(new ForegroundColorSpan(brb.v0(z2 ? brb.lk : brb.G6, wqbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749229));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, u);
                        int length = u.length() + indexOf;
                        if (indexOf > 0) {
                            z = z2;
                            i2 = 33;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                        } else {
                            z = z2;
                            i2 = 33;
                        }
                        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                        }
                        ctcVar.setText(spannableStringBuilder);
                        CharSequence q = c.C(i4).q(abs, false);
                        if (z3) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? nd6.M0(2131742741, null) : sdc.a(textView, nd6.M0(2131742613, null)));
                            c2 = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(brb.v0(wallettransaction.failed ? brb.p7 : brb.n6, wqbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(nd6.V(null, null, 2131742586, q, spannableStringBuilder2));
                        } else {
                            c2 = 0;
                            textView.setText(q);
                        }
                        if (z6 && (pn7Var3 = pn7VarArr[c2]) != null && (jz0Var3 = pn7Var3.o1) != null) {
                            jz0Var3.setTitle(c.p("Grams", u, 2131749229));
                        }
                    } else {
                        context = context3;
                        spannableStringArr = spannableStringArr2;
                        j = abs2;
                        z = z2;
                        if (z6 && (pn7Var2 = pn7VarArr[0]) != null && (jz0Var2 = pn7Var2.o1) != null) {
                            jz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? nd6.M0(2131742795, null) : wallettransaction.nft.name);
                        }
                    }
                }
                hmbVar.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer;
                    TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (Y1 != null && !nec.C(Y1.id)) {
                        hmbVar.n(z ? nd6.M0(2131742614, null) : nd6.M0(2131742639, null), i4, wallettransactionpeeruser.user_id, new c9c(mfcVar, pn7VarArr, wallettransactionpeeruser, (byte) 18), nd6.M0(2131742621, null), mfcVar != null ? null : new xmc((Object) pn7VarArr, (Object) Y1, (byte) 15));
                    }
                    hmb hmbVar2 = hmbVar;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        hmbVar2.j(nd6.M0(2131742748, null), wallettransactionpeeruser.domain, new c9c(pn7VarArr, Y1, wallettransactionpeeruser, (byte) 19));
                    }
                    i = i4;
                    r9 = hmbVar2;
                } else {
                    hmb hmbVar3 = hmbVar;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (ye7.t1(i4).N0(Long.valueOf(walletTransactionPeer.channel_id)) != null) {
                            hmbVar3.o(z ? nd6.M0(2131742614, null) : nd6.M0(2131742639, null), i4, -walletTransactionPeer.channel_id, new c9c(mfcVar, pn7VarArr, walletTransactionPeer, (byte) 20));
                        }
                        i = i4;
                        r9 = hmbVar3;
                        if (!TextUtils.isEmpty(walletTransactionPeer.domain)) {
                            r9 = hmbVar3;
                            if (!TextUtils.isEmpty(walletTransactionPeer.address)) {
                                hmbVar3.j(nd6.M0(2131742748, null), walletTransactionPeer.domain, new Runnable() { // from class: rsc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = walletTransactionPeer;
                                        pn7[] pn7VarArr2 = pn7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vsc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    jxc jxcVar = new jxc(walletTransactionPeer3.address);
                                                                    jxcVar.A0(walletTransactionPeer3.domain);
                                                                    S.presentFragment(jxcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new jxc(walletTransactionPeer3.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                pn7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vsc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    jxc jxcVar = new jxc(walletTransactionPeer3.address);
                                                                    jxcVar.A0(walletTransactionPeer3.domain);
                                                                    S.presentFragment(jxcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new jxc(walletTransactionPeer3.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                pn7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                r9 = hmbVar3;
                            }
                        }
                    } else {
                        i = i4;
                        r9 = hmbVar3;
                        if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer;
                            r9 = hmbVar3;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    hmbVar3.j(z ? nd6.M0(2131742614, null) : nd6.M0(2131742639, null), wallettransactionpeeraddress.domain, new kd((byte) 10));
                                    r9 = hmbVar3;
                                } else {
                                    String M0 = z ? nd6.M0(2131742614, null) : nd6.M0(2131742639, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: ssc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            pn7[] pn7VarArr2 = pn7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: usc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        jxc jxcVar = new jxc(wallettransactionpeeraddress3.address);
                                                                        jxcVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(jxcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        jxc jxcVar2 = new jxc(wallettransactionpeeraddress3.address);
                                                                        jxcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(jxcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    pn7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: usc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        jxc jxcVar = new jxc(wallettransactionpeeraddress3.address);
                                                                        jxcVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(jxcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        jxc jxcVar2 = new jxc(wallettransactionpeeraddress3.address);
                                                                        jxcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(jxcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    pn7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = nd6.M0(2131742621, null);
                                    if (mfcVar != null) {
                                        sscVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        sscVar = new Runnable() { // from class: ssc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                pn7[] pn7VarArr2 = pn7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: usc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            jxc jxcVar = new jxc(wallettransactionpeeraddress3.address);
                                                                            jxcVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(jxcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            jxc jxcVar2 = new jxc(wallettransactionpeeraddress3.address);
                                                                            jxcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(jxcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        pn7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: usc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            jxc jxcVar = new jxc(wallettransactionpeeraddress3.address);
                                                                            jxcVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(jxcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            jxc jxcVar2 = new jxc(wallettransactionpeeraddress3.address);
                                                                            jxcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(jxcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        pn7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    hmbVar3.i(M0, str, runnable, M02, sscVar);
                                    r9 = hmbVar3;
                                }
                            }
                        }
                    }
                }
                if (!(wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) || (c = ov7.c(wallettransaction)) == null) {
                    r16 = r9;
                    j2 = 0;
                } else {
                    String str2 = c.l;
                    int i5 = c.j;
                    long j4 = c.f;
                    j2 = 0;
                    r9.g(nd6.M0(2131742669, null), c.e(), null, null);
                    boolean z7 = c.a == 9;
                    if (j4 > 0) {
                        r15 = 0;
                        r9.g(nd6.M0(z7 ? 2131749466 : 2131749464, null), nv7.j(j4), null, null);
                    } else {
                        r15 = 0;
                    }
                    if (z7 && c.i > 0) {
                        r9.g(nd6.M0(2131749465, r15), nv7.k(c.i), r15, r15);
                    }
                    if (i5 > 0) {
                        r9.g(nd6.M0(2131749468, r15), nd6.Q(i5), r15, r15);
                    }
                    if (c.k) {
                        r9.g(nd6.M0(2131749470, r15), nv7.j(c.h), r15, r15);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        hmb hmbVar4 = r9;
                        hmbVar4.k(nd6.M0(c.m, r15), ytc.o0(str2, new Runnable() { // from class: tsc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                wqb wqbVar2 = wqbVar;
                                pn7[] pn7VarArr2 = pn7VarArr;
                                switch (b9) {
                                    case 0:
                                        new d41(pn7VarArr2[0].F, wqbVar2).Q(R.raw.copy, 36, nd6.M0(2131742820, null)).k(false);
                                        break;
                                    default:
                                        new d41(pn7VarArr2[0].F, wqbVar2).Q(R.raw.copy, 36, nd6.M0(2131742820, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                        r16 = hmbVar4;
                    } else {
                        r16 = r9;
                    }
                }
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                boolean z8 = walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser;
                if (z8 || (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress)) {
                    final byte b9 = 1;
                    final byte b10 = 0;
                    r16.k(nd6.M0(2131742822, null), ytc.o0(walletTransactionPeer2.address, new Runnable() { // from class: tsc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b92 = b9;
                            wqb wqbVar2 = wqbVar;
                            pn7[] pn7VarArr2 = pn7VarArr;
                            switch (b92) {
                                case 0:
                                    new d41(pn7VarArr2[0].F, wqbVar2).Q(R.raw.copy, 36, nd6.M0(2131742820, null)).k(false);
                                    break;
                                default:
                                    new d41(pn7VarArr2[0].F, wqbVar2).Q(R.raw.copy, 36, nd6.M0(2131742820, null)).k(false);
                                    break;
                            }
                        }
                    }), 14, null, mfcVar == null && !(z8 && ye7.t1(i).Y1(Long.valueOf(walletTransactionPeer2.user_id)) != null && !nec.C(walletTransactionPeer2.user_id)) && TextUtils.isEmpty(walletTransactionPeer2.domain) && !TextUtils.isEmpty(walletTransactionPeer2.address) ? nd6.M0(2131742621, null) : null, new Runnable() { // from class: rsc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b10;
                            final TL_wallet.WalletTransactionPeer walletTransactionPeer22 = walletTransactionPeer2;
                            pn7[] pn7VarArr2 = pn7VarArr;
                            final byte b72 = 0;
                            switch (b62) {
                                case 0:
                                    final byte b82 = 1;
                                    pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vsc
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b92 = b82;
                                            TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer22;
                                            switch (b92) {
                                                case 0:
                                                    e S = LaunchActivity.S();
                                                    if (S != null) {
                                                        jxc jxcVar = new jxc(walletTransactionPeer3.address);
                                                        jxcVar.A0(walletTransactionPeer3.domain);
                                                        S.presentFragment(jxcVar);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        S2.presentFragment(new jxc(walletTransactionPeer3.address));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    pn7VarArr2[0].dismiss();
                                    break;
                                default:
                                    pn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vsc
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b92 = b72;
                                            TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer22;
                                            switch (b92) {
                                                case 0:
                                                    e S = LaunchActivity.S();
                                                    if (S != null) {
                                                        jxc jxcVar = new jxc(walletTransactionPeer3.address);
                                                        jxcVar.A0(walletTransactionPeer3.domain);
                                                        S.presentFragment(jxcVar);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        S2.presentFragment(new jxc(walletTransactionPeer3.address));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    pn7VarArr2[0].dismiss();
                                    break;
                            }
                        }
                    });
                }
                ?? r92 = r16;
                if (j <= j2) {
                    context2 = context;
                    j3 = j;
                    if (wallettransaction.nft == null) {
                        break;
                    }
                    TextView textView2 = new TextView(context2);
                    textViewArr[0] = textView2;
                    textView2.setGravity(16);
                    textViewArr[0].setIncludeFontPadding(false);
                    textViewArr[0].setTextSize(1, 14.0f);
                    asb.X(textViewArr[0], !z3 ? brb.z6 : brb.G6, wqbVar);
                    if (wallettransaction.preview) {
                    }
                    textViewArr[0].setText(ytc.p0(i, j3, wqbVar));
                    r7 = 0;
                    r92.d(textViewArr[0], nd6.M0(2131742739, null));
                } else if (wallettransaction.gasless) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                    do2 do2Var = new do2(R.drawable.wallet_gram_small, 2);
                    do2Var.d = false;
                    do2Var.c(hm.L(16.0f));
                    float L = hm.L(1.0f);
                    do2Var.r = 0.0f;
                    do2Var.s = L;
                    spannableStringBuilder3.setSpan(do2Var, 0, 1, 33);
                    spannableStringBuilder3.append((CharSequence) nd6.M0(2131742736, null));
                    r92.f(nd6.M0(2131742739, null), spannableStringBuilder3, "?", new u97((Object) context, (Object) wqbVar, i, j, (byte) 21), null);
                    r7 = 0;
                } else {
                    context2 = context;
                    j3 = j;
                    TextView textView22 = new TextView(context2);
                    textViewArr[0] = textView22;
                    textView22.setGravity(16);
                    textViewArr[0].setIncludeFontPadding(false);
                    textViewArr[0].setTextSize(1, 14.0f);
                    asb.X(textViewArr[0], !z3 ? brb.z6 : brb.G6, wqbVar);
                    if (wallettransaction.preview || j > j2) {
                        textViewArr[0].setText(ytc.p0(i, j3, wqbVar));
                    } else {
                        if (spannableStringArr[0] == null) {
                            SpannableString spannableString = new SpannableString(nd6.M0(2131748501, null));
                            spannableStringArr[0] = spannableString;
                            spannableString.setSpan(new xc6(hm.L(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                        }
                        textViewArr[0].setText(spannableStringArr[0]);
                    }
                    r7 = 0;
                    r92.d(textViewArr[0], nd6.M0(2131742739, null));
                }
                if (wallettransaction.date != 0) {
                    r92.g(nd6.M0(2131742763, r7), nd6.Q(wallettransaction.date), r7, r7);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vh5(long[] jArr, c61 c61Var, do2[] do2VarArr, mb6 mb6Var, hb6 hb6Var, int i, zd zdVar, zd zdVar2, zd zdVar3, wh5 wh5Var, boolean[] zArr) {
        this.c = jArr;
        this.d = c61Var;
        this.e = do2VarArr;
        this.f = mb6Var;
        this.g = hb6Var;
        this.b = i;
        this.h = zdVar;
        this.i = zdVar2;
        this.j = zdVar3;
        this.k = wh5Var;
        this.l = zArr;
    }
}
