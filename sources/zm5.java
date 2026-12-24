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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zm5 implements cqc {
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

    public /* synthetic */ zm5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0577, code lost:
    
        if (r1.preview == false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f0  */
    /* JADX WARN: Type inference failed for: r11v10, types: [l3d] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19, types: [h61[], java.lang.String, uvb[]] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [vvb] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [h61[], java.lang.String, uvb[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [vvb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [k3d] */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        ct7 ct7Var;
        oz0 oz0Var;
        ct7 ct7Var2;
        oz0 oz0Var2;
        int i2;
        char c;
        ct7 ct7Var3;
        oz0 oz0Var3;
        int i3;
        l3d l3dVar;
        vvb vvbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        m38 c2;
        ?? r14;
        ct7 ct7Var4;
        oz0 oz0Var4;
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
                ug6 ug6Var = (ug6) obj7;
                kd kdVar = (kd) viewGroup;
                kd kdVar2 = (kd) obj5;
                kd kdVar3 = (kd) obj4;
                an5 an5Var = (an5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((l61) view).i(fbb.a1(false, wi6.a0(null, null, 2131744637, wi6.E(intValue, ',')), (gp2[]) obj8), true, true);
                ug6Var.g = jArr[0];
                ((pg6) obj6).set(ug6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = bn5.b(i4, intValue2, 0);
                int b3 = bn5.b(i4, num.intValue(), 1);
                int b4 = bn5.b(i4, num.intValue(), 2);
                ((jo) kdVar.b).c(b2 >= 60 ? wi6.a0(null, null, 2131744861, Integer.valueOf(b2 / 60)) : wi6.a0(null, null, 2131744859, Integer.valueOf(b2)), true, true);
                ((jo) kdVar2.b).c(wi6.E(b3, ','), true, true);
                ((jo) kdVar3.b).c(wi6.E(b4, ','), true, true);
                an5Var.f(bn5.b(i4, num.intValue(), 3), bn5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                v3d v3dVar = (v3d) view;
                TextView textView = (TextView) obj8;
                final ct7[] ct7VarArr = (ct7[]) obj7;
                final k0c k0cVar = (k0c) obj6;
                vvb vvbVar2 = (vvb) viewGroup;
                xpc xpcVar = (xpc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof owc) && ((owc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                v3dVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(wi6.M0(2131742398, null));
                    if (z6 && (ct7Var4 = ct7VarArr[0]) != null && (oz0Var4 = ct7Var4.k1) != null) {
                        oz0Var4.setTitle(wi6.M0(2131742412, null));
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
                    if (z6 && (ct7Var = ct7VarArr[0]) != null && (oz0Var = ct7Var.k1) != null) {
                        oz0Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749179));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        r1c.X(v3dVar, z5 ? p0c.t6 : p0c.xi, k0cVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(p0c.u0(z4 ? p0c.dk : p0c.A6, k0cVar)), 0, w.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.r("Grams", w, 2131749179));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
                        int length = w.length() + indexOf;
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
                        v3dVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? wi6.M0(2131742593, null) : rnc.a(textView, wi6.M0(2131742464, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(p0c.u0(wallettransaction.failed ? p0c.j7 : p0c.h6, k0cVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(wi6.V(null, null, 2131742375, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (ct7Var3 = ct7VarArr[c]) != null && (oz0Var3 = ct7Var3.k1) != null) {
                            oz0Var3.setTitle(c.r("Grams", w, 2131749179));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (ct7Var2 = ct7VarArr[0]) != null && (oz0Var2 = ct7Var2.k1) != null) {
                            oz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? wi6.M0(2131742647, null) : wallettransaction.nft.name);
                        }
                    }
                }
                vvbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                byte b7 = 9;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (Z1 != null && !moc.C(Z1.id)) {
                        vvbVar2.n(z ? wi6.M0(2131742465, null) : wi6.M0(2131742490, null), i, wallettransactionpeeruser.user_id, new ptc(xpcVar, ct7VarArr, wallettransactionpeeruser, b7), wi6.M0(2131742472, null), xpcVar != null ? null : new dtc(ct7VarArr, Z1, (byte) 27));
                    }
                    vvb vvbVar3 = vvbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        vvbVar3.j(wi6.M0(2131742600, null), wallettransactionpeeruser.domain, new ptc(ct7VarArr, Z1, wallettransactionpeeruser, b6));
                    }
                    i3 = i;
                    vvbVar = vvbVar3;
                } else {
                    vvb vvbVar4 = vvbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (pk7.u1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            vvbVar4.o(z ? wi6.M0(2131742465, null) : wi6.M0(2131742490, null), i, -walletTransactionPeer2.channel_id, new ptc(xpcVar, ct7VarArr, walletTransactionPeer2, (byte) 11));
                        }
                        i3 = i;
                        vvbVar = vvbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            vvbVar = vvbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                vvbVar4.j(wi6.M0(2131742600, null), walletTransactionPeer2.domain, new Runnable() { // from class: k3d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        ct7[] ct7VarArr2 = ct7VarArr;
                                        final byte b9 = 0;
                                        switch (b8) {
                                            case 0:
                                                final byte b10 = 1;
                                                ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b10;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                                    e8dVar.B0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(e8dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ct7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                                    e8dVar.B0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(e8dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ct7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                vvbVar = vvbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        vvbVar = vvbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            vvbVar = vvbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    vvbVar4.j(z ? wi6.M0(2131742465, null) : wi6.M0(2131742490, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    vvbVar = vvbVar4;
                                } else {
                                    String M0 = z ? wi6.M0(2131742465, null) : wi6.M0(2131742490, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b8 = 0;
                                    Runnable runnable = new Runnable() { // from class: l3d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            ct7[] ct7VarArr2 = ct7VarArr;
                                            final byte b10 = 0;
                                            switch (b9) {
                                                case 0:
                                                    ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: z2d
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b11 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b11) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        e8d e8dVar = new e8d(wallettransactionpeeraddress3.address);
                                                                        e8dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(e8dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        e8d e8dVar2 = new e8d(wallettransactionpeeraddress3.address);
                                                                        e8dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(e8dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ct7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b11 = 1;
                                                    ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: z2d
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b112 = b11;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b112) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        e8d e8dVar = new e8d(wallettransactionpeeraddress3.address);
                                                                        e8dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(e8dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        e8d e8dVar2 = new e8d(wallettransactionpeeraddress3.address);
                                                                        e8dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(e8dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ct7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = wi6.M0(2131742472, null);
                                    if (xpcVar != null) {
                                        l3dVar = null;
                                    } else {
                                        final byte b9 = 1;
                                        l3dVar = new Runnable() { // from class: l3d
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b92 = b9;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                ct7[] ct7VarArr2 = ct7VarArr;
                                                final byte b10 = 0;
                                                switch (b92) {
                                                    case 0:
                                                        ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: z2d
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b112 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b112) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            e8d e8dVar = new e8d(wallettransactionpeeraddress3.address);
                                                                            e8dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(e8dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            e8d e8dVar2 = new e8d(wallettransactionpeeraddress3.address);
                                                                            e8dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(e8dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ct7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b11 = 1;
                                                        ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: z2d
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b112 = b11;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b112) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            e8d e8dVar = new e8d(wallettransactionpeeraddress3.address);
                                                                            e8dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(e8dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            e8d e8dVar2 = new e8d(wallettransactionpeeraddress3.address);
                                                                            e8dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(e8dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ct7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    vvbVar4.i(M0, str, runnable, M02, l3dVar);
                                    vvbVar = vvbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = m38.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    vvbVar.g(wi6.M0(2131742521, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        vvbVar.g(wi6.M0(z8 ? 2131749428 : 2131749426, null), l38.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        vvbVar.g(wi6.M0(2131749427, r14), l38.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        vvbVar.g(wi6.M0(2131749430, r14), wi6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        vvbVar.g(wi6.M0(2131749432, r14), l38.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b10 = 0;
                        vvbVar.k(wi6.M0(c2.m, r14), s4d.p0(str2, new Runnable() { // from class: m3d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b11 = b10;
                                k0c k0cVar2 = k0cVar;
                                ct7[] ct7VarArr2 = ct7VarArr;
                                switch (b11) {
                                    case 0:
                                        new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                        break;
                                    default:
                                        new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    u95 e = u95.e(i3);
                    vvbVar.g(wi6.M0(2131742416, null), wi6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742425 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742423 : 2131742424, null), null, null);
                    if ((wallettransaction.peer instanceof t95) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        a4d a4dVar = new a4d(context2, e);
                        a4dVar.setGravity(16);
                        a4dVar.setIncludeFontPadding(false);
                        a4dVar.setTextSize(1, 14.0f);
                        r1c.X(a4dVar, p0c.A6, k0cVar);
                        vvbVar.d(a4dVar, wi6.M0(2131742413, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b11 = 1;
                            final byte b12 = 0;
                            vvbVar.k(wi6.M0(2131742675, null), s4d.p0(walletTransactionPeer.address, new Runnable() { // from class: m3d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    k0c k0cVar2 = k0cVar;
                                    ct7[] ct7VarArr2 = ct7VarArr;
                                    switch (b112) {
                                        case 0:
                                            new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                            break;
                                        default:
                                            new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(xpcVar != null && !(!z3 && pk7.u1(i3).Z1(Long.valueOf(walletTransactionPeer.user_id)) != null && !moc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? wi6.M0(2131742472, null) : null, new Runnable() { // from class: k3d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b12;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    ct7[] ct7VarArr2 = ct7VarArr;
                                    final byte b92 = 0;
                                    switch (b82) {
                                        case 0:
                                            final byte b102 = 1;
                                            ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b102;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                                e8dVar.B0(walletTransactionPeer4.domain);
                                                                T.presentFragment(e8dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ct7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                                e8dVar.B0(walletTransactionPeer4.domain);
                                                                T.presentFragment(e8dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ct7VarArr2[0].dismiss();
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
                            r1c.X(textViewArr[0], !z2 ? p0c.t6 : p0c.A6, k0cVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(s4d.q0(i3, j, k0cVar));
                            r11 = 0;
                            vvbVar.d(textViewArr[0], wi6.M0(2131742591, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            gp2 gp2Var = new gp2(R.drawable.wallet_gram_small, 2);
                            gp2Var.d = false;
                            gp2Var.c(bm.M(16.0f));
                            float M = bm.M(1.0f);
                            gp2Var.r = 0.0f;
                            gp2Var.s = M;
                            spannableStringBuilder3.setSpan(gp2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) wi6.M0(2131742588, null));
                            vvbVar.f(wi6.M0(2131742591, null), spannableStringBuilder3, "?", new kf7((Object) context2, (Object) k0cVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            r1c.X(textViewArr[0], !z2 ? p0c.t6 : p0c.A6, k0cVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(s4d.q0(i3, j, k0cVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(wi6.M0(2131748448, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new fi6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            vvbVar.d(textViewArr[0], wi6.M0(2131742591, null));
                        }
                        if (wallettransaction.date == 0) {
                            vvbVar.g(wi6.M0(2131742615, r11), wi6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b112 = 1;
                final byte b122 = 0;
                vvbVar.k(wi6.M0(2131742675, null), s4d.p0(walletTransactionPeer.address, new Runnable() { // from class: m3d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1122 = b112;
                        k0c k0cVar2 = k0cVar;
                        ct7[] ct7VarArr2 = ct7VarArr;
                        switch (b1122) {
                            case 0:
                                new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                break;
                            default:
                                new j41(ct7VarArr2[0].E, k0cVar2).Q(R.raw.copy, 36, wi6.M0(2131742673, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(xpcVar != null && !(!z3 && pk7.u1(i3).Z1(Long.valueOf(walletTransactionPeer.user_id)) != null && !moc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? wi6.M0(2131742472, null) : null, new Runnable() { // from class: k3d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b82 = b122;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        ct7[] ct7VarArr2 = ct7VarArr;
                        final byte b92 = 0;
                        switch (b82) {
                            case 0:
                                final byte b102 = 1;
                                ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b102;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                    e8dVar.B0(walletTransactionPeer4.domain);
                                                    T.presentFragment(e8dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ct7VarArr2[0].dismiss();
                                break;
                            default:
                                ct7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o3d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    e8d e8dVar = new e8d(walletTransactionPeer4.address);
                                                    e8dVar.B0(walletTransactionPeer4.domain);
                                                    T.presentFragment(e8dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new e8d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ct7VarArr2[0].dismiss();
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
