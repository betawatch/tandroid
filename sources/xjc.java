// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class xjc extends e {
    public za a;
    public za4 b;
    public int c;
    public int d;

    public xjc() {
        super(null);
        this.c = -1;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(ArrayList arrayList, vjc vjcVar) {
        List<a95> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                s95 s95Var = D.c;
                if (s95Var != null) {
                }
            }
            arrayList.add(kic.v(ki6.M0(2131742567, null)));
            kic e = kic.e(1, ki6.M0(2131742569, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(kic.E(ki6.M0(2131742564, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        s95 s95Var2 = D.c;
                        if (s95Var2 != null) {
                        }
                    }
                }
                kic e2 = kic.e(4, ki6.M0(2131742693, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.L;
                if (list.isEmpty()) {
                    for (a95 a95Var : list) {
                        if (a95Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(kic.E(null));
                                arrayList.add(kic.v(ki6.M0(2131742582, null)));
                                z = false;
                            }
                            String str = a95Var.a;
                            long j = a95Var.c;
                            int i = a95Var.b;
                            boolean z3 = a95Var.e;
                            int i2 = z3d.b;
                            kic M = kic.M(z3d.class);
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
                    arrayList.add(kic.E(ki6.M0(2131742581, null)));
                    return;
                }
                return;
            }
            arrayList.add(kic.v(ki6.M0(2131742679, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                kic e3 = kic.e(3, ki6.M0(2131742688, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(kic.E(ki6.M0(2131742740, null)));
            } else {
                kic e4 = kic.e(2, ki6.M0(2131742680, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(kic.E(ki6.M0(2131742743, null)));
            }
            kic e22 = kic.e(4, ki6.M0(2131742693, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence b0() {
        return ki6.M0(2131752700, null);
    }

    public void c0(kic kicVar, View view) {
        byte b = 1;
        if (kicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, b));
            return;
        }
        if (kicVar.a == 29) {
            Object obj = kicVar.H;
            if (obj instanceof v51) {
                Bundle j = g37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        rw8 rw8Var = new rw8(this, (byte) 24);
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(rw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(rw8Var);
        }
        this.b = new za4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            izb.h(gyb.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (vmc) new i9b(this, (byte) 11), (anc) new wjc(this), (bnc) new wjc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, l3f.c(-1.0f, -1));
        za4 za4Var = this.b;
        this.fragmentView = za4Var;
        return za4Var;
    }

    public boolean d0(kic kicVar, View view) {
        return false;
    }
}
