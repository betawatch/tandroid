// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class za7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ za7(gg7 gg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                gg7Var.getMessagesStorage().Y1(j2, -j2, arrayList2, messagesStorage.U0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                gg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        z77 z77Var = (z77) gg7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (z77Var != null) {
                            z77Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) gg7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            z77 z77Var2 = (z77) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (z77Var2.j1() == ((Integer) arrayList.get(i3)).intValue()) {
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
                pm.h3(new za7(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    gg7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        fyb fybVar = (fyb) arrayList.get(i4);
                        gg7 messagesController = gg7Var.getMessagesController();
                        int i5 = fybVar.top_message;
                        fac facVar = fybVar.topMessage;
                        int i6 = facVar != null ? facVar.date : 0;
                        long j3 = this.d;
                        messagesController.u3(j3, i5, 0, i6, false, gg7Var.F2(j3) ? nth.n(fybVar.from_id) : fybVar.id, 0, true, 0);
                        gg7Var.getMessagesStorage().l2(fybVar.top_message, 0, -j3, gg7Var.F2(j3) ? nth.n(fybVar.from_id) : fybVar.id);
                    }
                }
                gg7Var.getMessagesStorage().a.b(new xa7(gg7Var, (byte) 28));
                break;
            case 4:
                gg7Var.E5(0, -j, arrayList);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                gg7Var.E5(0, j, arrayList);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ za7(gg7 gg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
