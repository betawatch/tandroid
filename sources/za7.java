// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class za7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ za7(fg7 fg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                fg7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                fg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        z77 z77Var = (z77) fg7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (z77Var != null) {
                            z77Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) fg7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            z77 z77Var2 = (z77) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (z77Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    z77Var2.Z = true;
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
                    fg7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        fg7 messagesController = fg7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, fg7Var.B2(j3) ? bh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        fg7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, fg7Var.B2(j3) ? bh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                fg7Var.getMessagesStorage().a.c(new ae7(fg7Var, (byte) 2));
                break;
            case 3:
                fg7Var.z5(0, -j, arrayList);
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                gl.d3(new za7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                fg7Var.z5(0, j, arrayList);
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ za7(fg7 fg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
