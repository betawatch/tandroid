// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ xk7(kq7 kq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                at7 messagesStorage = kq7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                kq7Var.getMessagesStorage().X1(j2, -j2, arrayList2, messagesStorage.T0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                kq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        vh7 vh7Var = (vh7) kq7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (vh7Var != null) {
                            vh7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) kq7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            vh7 vh7Var2 = (vh7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (vh7Var2.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    vh7Var2.Z = true;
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
                an.h3(new xk7(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    kq7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        kq7 messagesController = kq7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.w3(j3, i5, 0, i6, false, kq7Var.F2(j3) ? dm3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        kq7Var.getMessagesStorage().k2(tL_forumTopic.top_message, 0, -j3, kq7Var.F2(j3) ? dm3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                kq7Var.getMessagesStorage().a.b(new xn7(kq7Var, (byte) 4));
                break;
            case 4:
                kq7Var.G5(0, -j, arrayList);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                kq7Var.G5(0, j, arrayList);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ xk7(kq7 kq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
