// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class v87 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ v87(rd7 rd7Var, int i, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e4, code lost:
    
        if (r3.left != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f9, code lost:
    
        r17 = r1;
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f7, code lost:
    
        if (r3.migrated_to != null) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        boolean z;
        int size;
        int i2;
        jlb jlbVar;
        xj6 xj6Var;
        ConcurrentHashMap concurrentHashMap;
        Integer num;
        ArrayList arrayList;
        a9c a9cVar;
        int i3;
        jlb jlbVar2;
        xj6 xj6Var2;
        xj6 xj6Var3;
        ArrayList arrayList2;
        byte b = this.a;
        int i4 = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap2 = rd7Var2.V;
                ConcurrentHashMap concurrentHashMap3 = rd7Var2.U;
                Integer num2 = 0;
                if (tLObject != null) {
                    dod dodVar = (dod) tLObject;
                    ArrayList arrayList3 = new ArrayList(dodVar.dialogs);
                    rd7Var2.o(dodVar.dialogs);
                    rd7Var2.v0(dodVar);
                    lmd lmdVar = new lmd();
                    lmdVar.users.addAll(dodVar.users);
                    lmdVar.chats.addAll(dodVar.chats);
                    lmdVar.dialogs.addAll(dodVar.dialogs);
                    lmdVar.messages.addAll(dodVar.messages);
                    xj6 xj6Var4 = new xj6();
                    xj6 xj6Var5 = new xj6();
                    xj6 xj6Var6 = new xj6();
                    for (int i5 = 0; i5 < dodVar.users.size(); i5++) {
                        w8d w8dVar = dodVar.users.get(i5);
                        xj6Var5.k(w8dVar.id, w8dVar);
                    }
                    for (int i6 = 0; i6 < dodVar.chats.size(); i6++) {
                        jlb jlbVar3 = dodVar.chats.get(i6);
                        xj6Var6.k(jlbVar3.id, jlbVar3);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i7 = 0;
                    while (i7 < dodVar.messages.size()) {
                        a9c a9cVar2 = dodVar.messages.get(i7);
                        ylc ylcVar = a9cVar2.peer_id;
                        ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                        long j = ylcVar.channel_id;
                        if (j != 0) {
                            jlb jlbVar4 = (jlb) xj6Var6.f(j);
                            if (jlbVar4 != null) {
                                break;
                            }
                            xj6Var2 = xj6Var5;
                            xj6 xj6Var7 = xj6Var6;
                            n57 n57Var = new n57(rd7Var2.currentAccount, a9cVar2, xj6Var2, xj6Var7, false, false);
                            xj6Var3 = xj6Var7;
                            arrayList4.add(n57Var);
                            long E0 = n57.E0(n57Var.k);
                            arrayList2 = (ArrayList) xj6Var4.f(E0);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(n57Var);
                            xj6Var4.k(E0, arrayList2);
                        } else {
                            long j2 = ylcVar.chat_id;
                            if (j2 != 0) {
                                jlb jlbVar5 = (jlb) xj6Var6.f(j2);
                                if (jlbVar5 != null) {
                                    break;
                                }
                            }
                            xj6Var2 = xj6Var5;
                            xj6 xj6Var72 = xj6Var6;
                            n57 n57Var2 = new n57(rd7Var2.currentAccount, a9cVar2, xj6Var2, xj6Var72, false, false);
                            xj6Var3 = xj6Var72;
                            arrayList4.add(n57Var2);
                            long E02 = n57.E0(n57Var2.k);
                            arrayList2 = (ArrayList) xj6Var4.f(E02);
                            if (arrayList2 == null) {
                            }
                            arrayList2.add(n57Var2);
                            xj6Var4.k(E02, arrayList2);
                        }
                        i7++;
                        concurrentHashMap3 = concurrentHashMap4;
                        xj6Var6 = xj6Var3;
                        xj6Var5 = xj6Var2;
                    }
                    ConcurrentHashMap concurrentHashMap5 = concurrentHashMap3;
                    xj6 xj6Var8 = xj6Var6;
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        i = 0;
                        if (arrayList3.get(0) instanceof asb) {
                            z = 1;
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                                krb krbVar = (krb) arrayList3.get(i2);
                                krbVar.pinned = z2;
                                pth.w(krbVar);
                                boolean x = pth.x(krbVar);
                                long j3 = krbVar.id;
                                if (!x ? !pth.y(j3) || (jlbVar = (jlb) xj6Var8.f(-krbVar.id)) == null || jlbVar.migrated_to == null : (jlbVar2 = (jlb) xj6Var8.f(-j3)) == null || !jlbVar2.left) {
                                    if (krbVar.last_message_date != 0 || (arrayList = (ArrayList) xj6Var4.f(krbVar.id)) == null) {
                                        xj6Var = xj6Var8;
                                    } else {
                                        xj6Var = xj6Var8;
                                        int i8 = TLObject.FLAG_31;
                                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                                            n57 n57Var3 = (n57) arrayList.get(i9);
                                            if (n57Var3 != null && (a9cVar = n57Var3.k) != null && (i3 = a9cVar.date) > i8) {
                                                i8 = i3;
                                            }
                                        }
                                        if (i8 > Integer.MIN_VALUE) {
                                            krbVar.last_message_date = i8;
                                        }
                                    }
                                    concurrentHashMap = concurrentHashMap5;
                                    Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                                    num = num2;
                                    if (num3 == null) {
                                        num3 = num;
                                    }
                                    concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num3.intValue(), krbVar.read_inbox_max_id)));
                                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                                    if (num4 == null) {
                                        num4 = num;
                                    }
                                    concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num4.intValue(), krbVar.read_outbox_max_id)));
                                } else {
                                    concurrentHashMap = concurrentHashMap5;
                                    xj6Var = xj6Var8;
                                    num = num2;
                                }
                                i2++;
                                num2 = num;
                                concurrentHashMap5 = concurrentHashMap;
                                xj6Var8 = xj6Var;
                                z2 = true;
                            }
                            rd7Var2.getMessagesStorage().a.b(new l97(rd7Var2, this.c, arrayList3, z, dodVar, xj6Var4, lmdVar, (byte) 0));
                            break;
                        }
                    } else {
                        i = 0;
                    }
                    z = i;
                    size = arrayList3.size();
                    i2 = i;
                    while (i2 < size) {
                    }
                    rd7Var2.getMessagesStorage().a.b(new l97(rd7Var2, this.c, arrayList3, z, dodVar, xj6Var4, lmdVar, (byte) 0));
                }
                break;
            case 1:
                pm.h3(new x65((Object) rd7Var, (Object) tLObject, i4, (byte) 12));
                break;
            default:
                if (bvbVar == null) {
                    rd7Var.getMessagesStorage().a.b(new x65((Object) rd7Var, tLObject, i4, (byte) 13));
                    break;
                } else {
                    pm.h3(new vb7(rd7Var, (byte) 0));
                    break;
                }
        }
    }
}
