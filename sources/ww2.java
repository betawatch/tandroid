// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ww2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx2 b;

    public /* synthetic */ ww2(sx2 sx2Var, byte b) {
        this.a = b;
        this.b = sx2Var;
    }

    private final void a() {
        sx2 sx2Var = this.b;
        if (sx2Var.f0.isEmpty() && !sx2Var.h) {
            sx2Var.A(0L, true);
            return;
        }
        synchronized (sx2Var.c) {
            sx2Var.b = false;
        }
    }

    private final void b() {
        sx2 sx2Var = this.b;
        synchronized (sx2Var.c) {
            sx2Var.b = false;
        }
        sx2Var.getNotificationCenter().k(dv7.N, new Object[0]);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        byte b = 0;
        switch (this.a) {
            case 0:
                sx2 sx2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                TLRPC.User f = njc.h(i2).f();
                                if (f != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == sx2Var.currentAccount) {
                                            sx2Var.a = account;
                                        }
                                    }
                                }
                                i2++;
                            } else {
                                try {
                                    accountManager.removeAccount(accountsByType[i], null, null);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (sx2Var.getUserConfig().o()) {
                    synchronized (sx2Var.c) {
                        if (!sx2Var.b) {
                            sx2Var.b = true;
                            Utilities.d.b(new ww2(sx2Var, (byte) 5));
                        }
                    }
                    if (sx2Var.a == null) {
                        try {
                            Account account2 = new Account("" + sx2Var.getUserConfig().e(), "org.telegram.messenger");
                            sx2Var.a = account2;
                            accountManager.addAccountExplicitly(account2, "", null);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                sx2 sx2Var2 = this.b;
                if (o21.a) {
                    mf4.b("force import contacts");
                }
                sx2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                sx2 sx2Var3 = this.b;
                if (sx2Var3.e()) {
                    if (o21.a) {
                        mf4.b("detected contacts change");
                    }
                    sx2Var3.F(sx2.q(sx2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                sx2 sx2Var4 = this.b;
                sx2Var4.s = false;
                sx2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                sx2 sx2Var5 = this.b;
                try {
                    if (sx2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new qx2(sx2Var5));
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                ml7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new lk7(messagesStorage, z, b));
                return;
            default:
                sx2 sx2Var6 = this.b;
                sx2Var6.n = true;
                sx2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
