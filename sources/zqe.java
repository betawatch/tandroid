// default package

import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zqe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zqe(ded dedVar, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.d = tL_error;
        this.c = tLObject;
        this.e = dedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0f g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (ped) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.d, (TLObject) this.c, (ded) this.e);
                return;
            case 2:
                ((bwe) this.b).O0((LinearLayout) this.c, (c) this.d, (w66) this.e);
                return;
            case 3:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                zqe zqeVar = (zqe) this.e;
                k93 k93Var = cVar.h;
                if (k93Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(k93Var.i());
                zqeVar.run();
                zArr[0] = true;
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$signMessage$13((xfe) this.c, (String) this.d, (String) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (xfe) this.e);
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (bge) this.e);
                return;
            case 7:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (xfe) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 8:
                c1f c1fVar = (c1f) this.b;
                String str = (String) this.c;
                pu5 pu5Var = (pu5) this.d;
                b1f b1fVar = (b1f) this.e;
                ConcurrentHashMap concurrentHashMap = e1f.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = e1f.c();
                } else {
                    String a = pu5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = e1f.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = e1f.g(e1f.b(pu5Var));
                    }
                }
                an.h3(new a1f(c1fVar, g, b1fVar));
                return;
            case 9:
                c1f c1fVar2 = (c1f) this.b;
                TLObject tLObject = (TLObject) this.c;
                b1f b1fVar2 = (b1f) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    b1fVar2.e = document;
                    b1fVar2.f = tL_wallPaper;
                    c1fVar2.c(b1fVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = b1fVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(c1fVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(w50.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    c1fVar2.a(b1fVar2, null);
                    return;
                }
            default:
                e4f e4fVar = (e4f) this.b;
                ((ArrayDeque) e4fVar.b).addLast(new d4f((nq2) this.c, (yd9) this.d, (RequestTimeDelegate) this.e));
                e4fVar.L();
                return;
        }
    }

    public /* synthetic */ zqe(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
