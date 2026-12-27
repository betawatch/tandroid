// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ xn7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.u3();
                break;
            case 1:
                kq7Var.getNotificationCenter().k(2, 64);
                break;
            case 2:
                kq7Var.u3();
                break;
            case 3:
                TLRPC.Dialog dialog = kq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(-j));
                        if (yg2.r0(O0) || O0.restricted) {
                            kq7Var.x4(kq7Var.v2);
                        }
                    } else {
                        kq7Var.x4(dialog);
                    }
                    kq7Var.v2 = null;
                    kq7Var.o5(null);
                    kq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 4:
                kq7Var.getMessagesStorage().y1(false);
                an.h3(new xn7(kq7Var, (byte) 12));
                break;
            case 5:
                kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                kq7Var.G(true);
                break;
            case 8:
                kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                kq7Var.c2 = false;
                break;
            case 10:
                kq7Var.L(true);
                break;
            case 11:
                kq7Var.c2 = false;
                break;
            case 12:
                kq7Var.getMessagesController().o5(null);
                kq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                kq7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                kq7Var.N1.clear();
                kq7Var.O1.b();
                kq7Var.P1.clear();
                kq7Var.Q1.clear();
                kq7Var.a1.clear();
                kq7Var.b1.clear();
                kq7Var.c1.clear();
                kq7Var.X0.b();
                kq7Var.Y0.b();
                kq7Var.d1 = 0L;
                kq7Var.e1 = 0L;
                kq7Var.f1 = 0L;
                kq7Var.q0.clear();
                kq7Var.r0.clear();
                kq7Var.d2 = false;
                kq7Var.k2 = null;
                kq7Var.l2 = null;
                break;
            case 16:
                mk4.b("cleanup: isUpdating = false");
                kq7Var.getConnectionsManager().setIsUpdating(false);
                kq7Var.S0.b();
                kq7Var.T0.clear();
                kq7Var.V0.b();
                kq7Var.U0.clear();
                kq7Var.v0.clear();
                kq7Var.w0.b();
                kq7Var.x0.clear();
                kq7Var.y0.b();
                break;
            case 17:
                kq7Var.getNotificationCenter().k(e38.T2, new Object[0]);
                kq7Var.getNotificationCenter().k(e38.P2, new Object[0]);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                kq7Var.B4();
                break;
            case 19:
                kq7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                kq7Var.D4 = Math.max(0, kq7Var.D4 - 1);
                kq7Var.E4++;
                break;
        }
    }
}
