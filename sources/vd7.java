// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ vd7(gj7 gj7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                gj7Var.getMessagesStorage().X1(j2, -j2, arrayList2, messagesStorage.T0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                gj7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        xa7 xa7Var = (xa7) gj7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (xa7Var != null) {
                            xa7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) gj7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            xa7 xa7Var2 = (xa7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (xa7Var2.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    xa7Var2.Z = true;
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
                nm.h3(new vd7(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    gj7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        gj7 messagesController = gj7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.w3(j3, i5, 0, i6, false, gj7Var.F2(j3) ? fj3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        gj7Var.getMessagesStorage().k2(tL_forumTopic.top_message, 0, -j3, gj7Var.F2(j3) ? fj3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                gj7Var.getMessagesStorage().a.b(new yg7(gj7Var, (byte) 2));
                break;
            case 4:
                gj7Var.G5(0, -j, arrayList);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                gj7Var.G5(0, j, arrayList);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ vd7(gj7 gj7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = arrayList;
        this.d = j;
    }
}
