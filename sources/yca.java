// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class yca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ yca(qh7 qh7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = qh7Var;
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
        ug0 ug0Var = this.b;
        switch (b) {
            case 0:
                vea veaVar = (vea) ug0Var;
                veaVar.getMessagesStorage().a.b(new yca(veaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (k97) obj, this.s, (byte) 1));
                break;
            case 1:
                vea veaVar2 = (vea) ug0Var;
                gk7 messagesStorage = veaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.l1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                ul.e3(new fda(veaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (k97) obj, this.s));
                break;
            default:
                qh7 qh7Var = (qh7) ug0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                qm6 qm6Var = qh7Var.d1;
                LongSparseIntArray longSparseIntArray = qh7Var.z0;
                if (System.currentTimeMillis() - qh7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    qh7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (qm6Var.f(user.id) == null) {
                        qm6Var.k(user.id, userFull);
                        qh7Var.l4.N(user.id);
                        x4b.v(qh7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                qh7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            qh7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    qh7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                qh7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yca(vea veaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, k97 k97Var, int i4, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = k97Var;
        this.s = i4;
    }
}
