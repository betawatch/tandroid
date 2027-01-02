// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ z97(rd7 rd7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = rd7Var.getMessagesController().m4.C(i, j2, j, true);
                    if (C >= 0) {
                        rd7Var.getMessagesStorage().p2(C, j2, j, true);
                        rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    krb krbVar = (krb) rd7Var.W.f(j2);
                    if (krbVar != null) {
                        int i2 = krbVar.unread_poll_votes_count + i;
                        krbVar.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            krbVar.unread_poll_votes_count = 0;
                        }
                        rd7Var.getMessagesStorage().p2(krbVar.unread_poll_votes_count, j2, 0L, false);
                        rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(krbVar.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        rd7Var.getMessagesStorage().X1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = rd7Var.getMessagesController().m4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        rd7Var.getMessagesStorage().q2(D, j4, j3, true);
                        if (rd7Var.z2(j4) || rd7Var.F2(j4) || j4 > 0) {
                            rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    krb krbVar2 = (krb) rd7Var.W.f(j4);
                    if (krbVar2 != null) {
                        int i4 = krbVar2.unread_reactions_count + i3;
                        krbVar2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            krbVar2.unread_reactions_count = 0;
                        }
                        rd7Var.getMessagesStorage().q2(krbVar2.unread_reactions_count, j4, 0L, false);
                        if (rd7Var.z2(j4) || rd7Var.F2(j4) || j4 > 0) {
                            rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(krbVar2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        rd7Var.getMessagesStorage().X1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                t5f t5fVar = rd7Var.getMessagesController().m4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                t5fVar.D(i5, j5, j6, false);
                rd7Var.getMessagesStorage().q2(i5, j5, j6, false);
                rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                t5f t5fVar2 = rd7Var.getMessagesController().m4;
                int i6 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                t5fVar2.D(i6, j7, j8, false);
                rd7Var.getMessagesStorage().q2(i6, j7, j8, false);
                rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                break;
            case 4:
                t5f t5fVar3 = rd7Var.getMessagesController().m4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                t5fVar3.C(i7, j9, j10, false);
                rd7Var.getMessagesStorage().p2(i7, j9, j10, false);
                rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                xj6 xj6Var = rd7Var.W;
                long j11 = this.c;
                krb krbVar3 = (krb) xj6Var.f(j11);
                int i8 = this.e;
                if (krbVar3 != null) {
                    krbVar3.unread_reactions_count = i8;
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    long j12 = this.d;
                    messagesStorage.q2(i8, j11, j12, false);
                    rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                    break;
                } else {
                    rd7Var.getMessagesStorage().X1(j11, i8, false, true);
                    break;
                }
            default:
                xj6 xj6Var2 = rd7Var.W;
                long j13 = this.c;
                krb krbVar4 = (krb) xj6Var2.f(j13);
                int i9 = this.e;
                if (krbVar4 != null) {
                    krbVar4.unread_poll_votes_count = i9;
                    hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                    long j14 = this.d;
                    messagesStorage2.p2(i9, j13, j14, false);
                    rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                    break;
                } else {
                    rd7Var.getMessagesStorage().X1(j13, i9, false, false);
                    break;
                }
        }
    }

    public /* synthetic */ z97(rd7 rd7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
