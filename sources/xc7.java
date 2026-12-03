// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ xc7(ah7 ah7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = ah7Var.getMessagesController().j4.B(i, j2, j, true);
                    if (B >= 0) {
                        ah7Var.getMessagesStorage().k2(B, j2, j, true);
                        ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) ah7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        ah7Var.getMessagesStorage().k2(dialog.unread_poll_votes_count, j2, 0L, false);
                        ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        ah7Var.getMessagesStorage().T1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = ah7Var.getMessagesController().j4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        ah7Var.getMessagesStorage().l2(C, j4, j3, true);
                        if (ah7Var.v2(j4) || ah7Var.B2(j4) || j4 > 0) {
                            ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ah7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        ah7Var.getMessagesStorage().l2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (ah7Var.v2(j4) || ah7Var.B2(j4) || j4 > 0) {
                            ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        ah7Var.getMessagesStorage().T1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                q4c q4cVar = ah7Var.getMessagesController().j4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                q4cVar.C(i5, j5, j6, false);
                ah7Var.getMessagesStorage().l2(i5, j5, j6, false);
                ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                bm6 bm6Var = ah7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) bm6Var.f(j7);
                int i6 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i6;
                    pj7 messagesStorage = ah7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage.l2(i6, j7, j8, false);
                    ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    ah7Var.getMessagesStorage().T1(j7, i6, false, true);
                    break;
                }
            case 4:
                q4c q4cVar2 = ah7Var.getMessagesController().j4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                q4cVar2.B(i7, j9, j10, false);
                ah7Var.getMessagesStorage().k2(i7, j9, j10, false);
                ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                q4c q4cVar3 = ah7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                q4cVar3.C(i8, j11, j12, false);
                ah7Var.getMessagesStorage().l2(i8, j11, j12, false);
                ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                bm6 bm6Var2 = ah7Var.T;
                long j13 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) bm6Var2.f(j13);
                int i9 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i9;
                    pj7 messagesStorage2 = ah7Var.getMessagesStorage();
                    long j14 = this.d;
                    messagesStorage2.k2(i9, j13, j14, false);
                    ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                    break;
                } else {
                    ah7Var.getMessagesStorage().T1(j13, i9, false, false);
                    break;
                }
        }
    }

    public /* synthetic */ xc7(ah7 ah7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
