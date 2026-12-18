// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ xj7(ep7 ep7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                ep7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                ep7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ug7 ug7Var = (ug7) ep7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (ug7Var != null) {
                            ug7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) ep7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            ug7 ug7Var2 = (ug7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (ug7Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    ug7Var2.Z = true;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                if (arrayList != null) {
                    ep7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        ep7 messagesController = ep7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, ep7Var.B2(j3) ? gl3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        ep7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, ep7Var.B2(j3) ? gl3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                ep7Var.getMessagesStorage().a.b(new pm7(ep7Var, (byte) 3));
                break;
            case 3:
                ep7Var.A5(0, -j, arrayList);
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                cm.f3(new xj7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                ep7Var.A5(0, j, arrayList);
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ xj7(ep7 ep7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = arrayList;
        this.d = j;
    }
}
