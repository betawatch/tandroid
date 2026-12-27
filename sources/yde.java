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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class yde extends e {
    public za a;
    public gf4 b;
    public int c;
    public int d;

    public yde() {
        super(null);
        this.c = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        q49 q49Var = new q49(this, (byte) 25);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setBackButtonDrawable(new yf0(false));
            this.simpleActionBar.setTitle(i0());
            this.simpleActionBar.setActionBarMenuOnItemClick(q49Var);
        } else {
            this.actionBar.setBackButtonDrawable(new yf0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(i0());
            this.actionBar.setActionBarMenuOnItemClick(q49Var);
        }
        this.b = new gf4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            qsd.h(ord.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (jhe) new sib(this, (byte) 11), (ohe) new xde(this), (phe) new xde(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, tzg.c(-1.0f, -1));
        gf4 gf4Var = this.b;
        this.fragmentView = gf4Var;
        return gf4Var;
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
    public void h0(ArrayList arrayList, wde wdeVar) {
        List<qe5> list;
        c F = c.F(this.currentAccount);
        TL_wallet.WalletState walletState = F.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                hf5 hf5Var = F.c;
                if (hf5Var != null) {
                }
            }
            arrayList.add(lce.v(qo6.M0(2131742456, null)));
            lce e = lce.e(1, qo6.M0(2131742458, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(lce.E(qo6.M0(2131742453, null)));
            TL_wallet.WalletState walletState2 = F.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        hf5 hf5Var2 = F.c;
                        if (hf5Var2 != null) {
                        }
                    }
                }
                lce e2 = lce.e(4, qo6.M0(2131742583, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (qe5 qe5Var : list) {
                        if (qe5Var.e) {
                            boolean z2 = a41.a;
                        } else {
                            if (z) {
                                arrayList.add(lce.E(null));
                                arrayList.add(lce.v(qo6.M0(2131742472, null)));
                                z = false;
                            }
                            String str = qe5Var.a;
                            long j = qe5Var.c;
                            int i = qe5Var.b;
                            boolean z3 = qe5Var.e;
                            int i2 = d0f.b;
                            lce M = lce.M(d0f.class);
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
                    arrayList.add(lce.E(qo6.M0(2131742471, null)));
                    return;
                }
                return;
            }
            arrayList.add(lce.v(qo6.M0(2131742569, null)));
            TL_wallet.WalletState walletState3 = F.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                lce e3 = lce.e(3, qo6.M0(2131742578, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(lce.E(qo6.M0(2131742631, null)));
            } else {
                lce e4 = lce.e(2, qo6.M0(2131742570, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(lce.E(qo6.M0(2131742634, null)));
            }
            lce e22 = lce.e(4, qo6.M0(2131742583, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence i0() {
        return qo6.M0(2131752668, null);
    }

    public void j0(lce lceVar, View view) {
        byte b = 1;
        if (lceVar.d == 1) {
            l71 d = l71.d(this.currentAccount);
            qrc qrcVar = new qrc();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            qrcVar.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(qrcVar, new j71(d, b));
            return;
        }
        if (lceVar.a == 29) {
            Object obj = lceVar.H;
            if (obj instanceof g71) {
                Bundle i = de9.i(6, "chatMode");
                i.putString("business_link", ((g71) obj).a.link);
                presentFragment(new rx1(i));
            }
        }
    }

    public boolean k0(lce lceVar, View view) {
        return false;
    }
}
