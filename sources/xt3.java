// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ xa7 d;

    public /* synthetic */ xt3(au3 au3Var, TLRPC.Document document, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = au3Var;
        this.c = document;
        this.d = xa7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document I0;
        TLRPC.Document I02;
        byte b2 = this.a;
        xa7 xa7Var = this.d;
        TLRPC.Document document = this.c;
        au3 au3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = au3Var.L;
                ArrayList arrayList2 = au3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        xa7 xa7Var2 = (xa7) arrayList.get(i);
                        if (xa7Var2 == null || (I02 = xa7Var2.I0()) == null || I02.id != document.id) {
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
                        xa7 xa7Var3 = (xa7) arrayList2.get(i2);
                        if (xa7Var3 != null && (I0 = xa7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, xa7Var);
                                au3Var.getMessagesStorage().a.b(new vt3(au3Var, xa7Var, (byte) 2));
                            }
                            au3Var.getNotificationCenter().k(yv7.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                au3Var.getNotificationCenter().k(yv7.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = au3Var.L;
                ArrayList arrayList4 = au3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((xa7) arrayList4.get(i3)).I0() != null && ((xa7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, xa7Var);
                                au3Var.M.put(xa7Var.j1(), xa7Var);
                                o1 o1Var = au3Var.W;
                                nm.r(o1Var);
                                nm.i3(o1Var, 60000L);
                            } else if (((xa7) arrayList3.get(i4)).I0() == null || ((xa7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        au3Var.getNotificationCenter().k(yv7.k5, new Object[0]);
                        au3Var.getMessagesStorage().a.b(new vt3(au3Var, xa7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
