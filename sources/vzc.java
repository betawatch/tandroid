// default package

import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vzc(c cVar, boolean[] zArr, c8 c8Var, vzc vzcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = vzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x5d g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((i1d) this.c).H0((LinearLayout) this.d, (c) this.b, (s06) this.e);
                return;
            case 1:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                vzc vzcVar = (vzc) this.e;
                n73 n73Var = cVar.h;
                if (n73Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(n73Var.i());
                vzcVar.run();
                zArr[0] = true;
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((qmc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (qmc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (umc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (qmc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                j6d j6dVar = (j6d) this.c;
                String str = (String) this.d;
                yo5 yo5Var = (yo5) this.b;
                i6d i6dVar = (i6d) this.e;
                ConcurrentHashMap concurrentHashMap = l6d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = l6d.c();
                } else {
                    String a = yo5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = l6d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = l6d.g(l6d.b(yo5Var));
                    }
                }
                bm.f3(new h6d(j6dVar, g, i6dVar));
                return;
            case 7:
                j6d j6dVar2 = (j6d) this.c;
                TLObject tLObject = (TLObject) this.d;
                i6d i6dVar2 = (i6d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    i6dVar2.e = document;
                    i6dVar2.f = tL_wallPaper;
                    j6dVar2.c(i6dVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = i6dVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(j6dVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(o40.j("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    j6dVar2.a(i6dVar2, null);
                    return;
                }
            default:
                o9d o9dVar = (o9d) this.c;
                ((ArrayDeque) o9dVar.a).addLast(new n9d((ff1) this.d, (o69) this.b, (RequestTimeDelegate) this.e));
                o9dVar.r();
                return;
        }
    }

    public /* synthetic */ vzc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
