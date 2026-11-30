// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ y97(ef7 ef7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                uh7 messagesStorage = ef7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                ef7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                ef7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        a77 a77Var = (a77) ef7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (a77Var != null) {
                            a77Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) ef7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            a77 a77Var2 = (a77) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (a77Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    a77Var2.Z = true;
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
                    ef7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        ef7 messagesController = ef7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, ef7Var.B2(j3) ? ig3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        ef7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, ef7Var.B2(j3) ? ig3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                ef7Var.getMessagesStorage().a.c(new zc7(ef7Var, (byte) 2));
                break;
            case 3:
                ef7Var.z5(0, -j, arrayList);
                ef7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                hl.d3(new y97(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                ef7Var.z5(0, j, arrayList);
                ef7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ y97(ef7 ef7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = arrayList;
        this.d = j;
    }
}
