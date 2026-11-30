// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class w87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ w87(ce7 ce7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                rg7 messagesStorage = ce7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                ce7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                ce7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        y57 y57Var = (y57) ce7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (y57Var != null) {
                            y57Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) ce7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            y57 y57Var2 = (y57) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (y57Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    y57Var2.Z = true;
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
                    ce7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        ce7 messagesController = ce7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, ce7Var.B2(j3) ? fg3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        ce7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, ce7Var.B2(j3) ? fg3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                ce7Var.getMessagesStorage().a.c(new xb7(ce7Var, (byte) 2));
                break;
            case 3:
                ce7Var.z5(0, -j, arrayList);
                ce7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                gl.d3(new w87(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                ce7Var.z5(0, j, arrayList);
                ce7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ w87(ce7 ce7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = arrayList;
        this.d = j;
    }
}
