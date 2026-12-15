// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ vea(oj7 oj7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = oj7Var;
        this.f = user;
        this.e = i;
        this.d = z;
        this.n = userFull;
        this.c = arrayList;
        this.r = hashMap;
        this.s = i2;
        this.h = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.f;
        zg0 zg0Var = this.b;
        switch (b) {
            case 0:
                tga tgaVar = (tga) zg0Var;
                tgaVar.getMessagesStorage().a.b(new vea(tgaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (db7) obj, this.s, (byte) 1));
                break;
            case 1:
                tga tgaVar2 = (tga) zg0Var;
                cm7 messagesStorage = tgaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                bm.f3(new dfa(tgaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (db7) obj, this.s));
                break;
            default:
                oj7 oj7Var = (oj7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                wo6 wo6Var = oj7Var.d1;
                LongSparseIntArray longSparseIntArray = oj7Var.z0;
                if (System.currentTimeMillis() - oj7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    oj7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (wo6Var.f(user.id) == null) {
                        wo6Var.k(user.id, userFull);
                        oj7Var.l4.N(user.id);
                        g7b.v(oj7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                oj7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            oj7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    oj7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                oj7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vea(tga tgaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, db7 db7Var, int i4, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = db7Var;
        this.s = i4;
    }
}
