// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ yg7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                yxb yxbVar = gj7Var.v2;
                if (yxbVar != null) {
                    long j = yxbVar.id;
                    if (j < 0) {
                        tub O0 = gj7Var.O0(Long.valueOf(-j));
                        if (pe2.r0(O0) || O0.restricted) {
                            gj7Var.x4(gj7Var.v2);
                        }
                    } else {
                        gj7Var.x4(yxbVar);
                    }
                    gj7Var.v2 = null;
                    gj7Var.o5(null);
                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 1:
                gj7Var.u3();
                break;
            case 2:
                gj7Var.getMessagesStorage().y1(false);
                nm.h3(new yg7(gj7Var, (byte) 10));
                break;
            case 3:
                gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 4:
                gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                gj7Var.G(true);
                break;
            case 6:
                gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                gj7Var.c2 = false;
                break;
            case 8:
                gj7Var.c2 = false;
                break;
            case 9:
                gj7Var.L(true);
                break;
            case 10:
                gj7Var.getMessagesController().o5(null);
                gj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 11:
                gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 12:
                gj7Var.getNotificationCenter().k(2, 4);
                break;
            case 13:
                gj7Var.u3();
                break;
            case 14:
                gj7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                gj7Var.N1.clear();
                gj7Var.O1.b();
                gj7Var.P1.clear();
                gj7Var.Q1.clear();
                gj7Var.a1.clear();
                gj7Var.b1.clear();
                gj7Var.c1.clear();
                gj7Var.X0.b();
                gj7Var.Y0.b();
                gj7Var.d1 = 0L;
                gj7Var.e1 = 0L;
                gj7Var.f1 = 0L;
                gj7Var.q0.clear();
                gj7Var.r0.clear();
                gj7Var.d2 = false;
                gj7Var.k2 = null;
                gj7Var.l2 = null;
                break;
            case 16:
                tg4.b("cleanup: isUpdating = false");
                gj7Var.getConnectionsManager().setIsUpdating(false);
                gj7Var.S0.b();
                gj7Var.T0.clear();
                gj7Var.V0.b();
                gj7Var.U0.clear();
                gj7Var.v0.clear();
                gj7Var.w0.b();
                gj7Var.x0.clear();
                gj7Var.y0.b();
                break;
            case 17:
                gj7Var.getNotificationCenter().k(yv7.T2, new Object[0]);
                gj7Var.getNotificationCenter().k(yv7.P2, new Object[0]);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                gj7 messagesController = gj7Var.getMessagesController();
                gj7Var.getNotificationCenter().a(messagesController, yv7.W1);
                gj7Var.getNotificationCenter().a(messagesController, yv7.X1);
                gj7Var.getNotificationCenter().a(messagesController, yv7.Y1);
                gj7Var.getNotificationCenter().a(messagesController, yv7.a2);
                gj7Var.getNotificationCenter().a(messagesController, yv7.b2);
                gj7Var.getNotificationCenter().a(messagesController, 21);
                gj7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 19:
                gj7Var.B4();
                break;
            default:
                gj7Var.D4 = Math.max(0, gj7Var.D4 - 1);
                gj7Var.E4++;
                break;
        }
    }
}
