// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vc7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vc7(gg7 gg7Var, s8d s8dVar, long j, yjf yjfVar, int i) {
        this.d = gg7Var;
        this.e = s8dVar;
        this.b = j;
        this.f = yjfVar;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj3;
                s8d s8dVar = (s8d) obj2;
                yjf yjfVar = (yjf) obj;
                ConcurrentHashMap concurrentHashMap = gg7Var.o1;
                if (jxbVar != null) {
                    pm.h3(new nb7(gg7Var, s8dVar, (byte) 1));
                    break;
                } else {
                    kud kudVar = (kud) tLObject;
                    t8d t8dVar = kudVar.full_user;
                    int size = kudVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            s8d s8dVar2 = kudVar.users.get(i);
                            if (s8dVar2 != null) {
                                long j = s8dVar2.id;
                                if (j == s8dVar.id && s8dVar2.bot && !s8dVar2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || s8dVar2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(s8dVar2.id), Integer.valueOf(s8dVar2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    gg7Var.o4(kudVar.users, false);
                    gg7Var.h4(kudVar.chats, false);
                    t8d t8dVar2 = kudVar.full_user;
                    t8dVar2.user = gg7Var.b2(Long.valueOf(t8dVar2.id));
                    gg7Var.getMessagesStorage().r2(t8dVar, false);
                    gg7Var.S1().p0(this.b, t8dVar.stories);
                    gf2 e = gf2.e(gg7Var.currentAccount);
                    t8d t8dVar3 = kudVar.full_user;
                    e.p(t8dVar3.id, t8dVar3.wallpaper);
                    if (yjfVar != null) {
                        yjfVar.a(t8dVar);
                    }
                    pm.h3(new jt6(gg7Var, t8dVar, s8dVar, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                ux8 ux8Var = (ux8) obj3;
                ux8Var.getClass();
                pm.h3(new yi(ux8Var, tLObject, (wi7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ vc7(ux8 ux8Var, wi7 wi7Var, long j, int i, ArrayList arrayList) {
        this.d = ux8Var;
        this.e = wi7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
