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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class vjc extends e {
    public za a;
    public za4 b;
    public int c;
    public int d;

    public vjc() {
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
    public void a0(ArrayList arrayList, tjc tjcVar) {
        List<y85> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                q95 q95Var = D.c;
                if (q95Var != null) {
                }
            }
            arrayList.add(iic.v(ii6.M0(2131742567, null)));
            iic e = iic.e(1, ii6.M0(2131742569, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(iic.E(ii6.M0(2131742564, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        q95 q95Var2 = D.c;
                        if (q95Var2 != null) {
                        }
                    }
                }
                iic e2 = iic.e(4, ii6.M0(2131742693, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.L;
                if (list.isEmpty()) {
                    for (y85 y85Var : list) {
                        if (y85Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(iic.E(null));
                                arrayList.add(iic.v(ii6.M0(2131742582, null)));
                                z = false;
                            }
                            String str = y85Var.a;
                            long j = y85Var.c;
                            int i = y85Var.b;
                            boolean z3 = y85Var.e;
                            int i2 = x3d.b;
                            iic M = iic.M(x3d.class);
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
                    arrayList.add(iic.E(ii6.M0(2131742581, null)));
                    return;
                }
                return;
            }
            arrayList.add(iic.v(ii6.M0(2131742679, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                iic e3 = iic.e(3, ii6.M0(2131742688, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(iic.E(ii6.M0(2131742740, null)));
            } else {
                iic e4 = iic.e(2, ii6.M0(2131742680, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(iic.E(ii6.M0(2131742743, null)));
            }
            iic e22 = iic.e(4, ii6.M0(2131742693, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence b0() {
        return ii6.M0(2131752700, null);
    }

    public void c0(iic iicVar, View view) {
        byte b = 1;
        if (iicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, b));
            return;
        }
        if (iicVar.a == 29) {
            Object obj = iicVar.H;
            if (obj instanceof v51) {
                Bundle j = e37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        pw8 pw8Var = new pw8(this, (byte) 24);
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(pw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(pw8Var);
        }
        this.b = new za4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            gzb.h(eyb.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (smc) new g9b(this, (byte) 11), (xmc) new ujc(this), (ymc) new ujc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, j3f.c(-1.0f, -1));
        za4 za4Var = this.b;
        this.fragmentView = za4Var;
        return za4Var;
    }

    public boolean d0(iic iicVar, View view) {
        return false;
    }
}
