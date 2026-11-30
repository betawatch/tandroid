// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ a77 d;

    public /* synthetic */ vq3(yq3 yq3Var, TLRPC.Document document, a77 a77Var, byte b) {
        this.a = b;
        this.b = yq3Var;
        this.c = document;
        this.d = a77Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document F0;
        TLRPC.Document F02;
        byte b2 = this.a;
        a77 a77Var = this.d;
        TLRPC.Document document = this.c;
        yq3 yq3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = yq3Var.I;
                ArrayList arrayList2 = yq3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        a77 a77Var2 = (a77) arrayList.get(i);
                        if (a77Var2 == null || (F02 = a77Var2.F0()) == null || F02.id != document.id) {
                            i++;
                        } else {
                            b = 1;
                        }
                    } else {
                        b = 0;
                    }
                }
                if (b == 0) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        a77 a77Var3 = (a77) arrayList2.get(i2);
                        if (a77Var3 != null && (F0 = a77Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, a77Var);
                                yq3Var.getMessagesStorage().a.c(new tq3(yq3Var, a77Var, (byte) 2));
                            }
                            yq3Var.getNotificationCenter().k(lq7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                yq3Var.getNotificationCenter().k(lq7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = yq3Var.I;
                ArrayList arrayList4 = yq3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((a77) arrayList4.get(i3)).F0() != null && ((a77) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, a77Var);
                                yq3Var.J.put(a77Var.e1(), a77Var);
                                p1 p1Var = yq3Var.T;
                                hl.r(p1Var);
                                hl.e3(p1Var, 60000L);
                            } else if (((a77) arrayList3.get(i4)).F0() == null || ((a77) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        yq3Var.getNotificationCenter().k(lq7.e5, new Object[0]);
                        yq3Var.getMessagesStorage().a.c(new tq3(yq3Var, a77Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
