// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zh7(lj7 lj7Var, TLRPC.User user, long j, xmc xmcVar, int i) {
        this.d = lj7Var;
        this.e = user;
        this.b = j;
        this.f = xmcVar;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                xmc xmcVar = (xmc) obj;
                ConcurrentHashMap concurrentHashMap = lj7Var.l1;
                if (tL_error != null) {
                    bm.f3(new ud7(lj7Var, user, (byte) 1));
                    break;
                } else {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject;
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    int size = tL_users_userFull.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = tL_users_userFull.users.get(i);
                            if (user2 != null) {
                                long j = user2.id;
                                if (j == user.id && user2.bot && !user2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || user2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(user2.id), Integer.valueOf(user2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    lj7Var.k4(tL_users_userFull.users, false);
                    lj7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = lj7Var.X1(Long.valueOf(userFull2.id));
                    lj7Var.getMessagesStorage().p2(userFull, false);
                    lj7Var.O1().p0(this.b, userFull.stories);
                    hh2 e = hh2.e(lj7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (xmcVar != null) {
                        xmcVar.a(userFull);
                    }
                    bm.f3(new mv6(lj7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                y19 y19Var = (y19) obj3;
                y19Var.getClass();
                bm.f3(new bf(y19Var, tLObject, (zl7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ zh7(y19 y19Var, zl7 zl7Var, long j, int i, ArrayList arrayList) {
        this.d = y19Var;
        this.e = zl7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
