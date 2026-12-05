// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;

    public /* synthetic */ ye7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getNotificationCenter().k(2, 64);
                break;
            case 1:
                TLRPC.Dialog dialog = kh7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = kh7Var.M0(Long.valueOf(-j));
                        if (ne2.r0(M0) || M0.restricted) {
                            kh7Var.r4(kh7Var.s2);
                        }
                    } else {
                        kh7Var.r4(dialog);
                    }
                    kh7Var.s2 = null;
                    kh7Var.i5(null);
                    kh7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                kh7Var.p3();
                break;
            case 3:
                kh7Var.p3();
                break;
            case 4:
                kh7Var.getMessagesStorage().v1(false);
                pl.e3(new ye7(kh7Var, (byte) 12));
                break;
            case 5:
                kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                kh7Var.Z1 = false;
                break;
            case 8:
                kh7Var.G(true);
                break;
            case 9:
                kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 10:
                kh7Var.Z1 = false;
                break;
            case 11:
                kh7Var.L(true);
                break;
            case 12:
                kh7Var.getMessagesController().i5(null);
                kh7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                kh7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                kh7Var.K1.clear();
                kh7Var.L1.b();
                kh7Var.M1.clear();
                kh7Var.N1.clear();
                kh7Var.X0.clear();
                kh7Var.Y0.clear();
                kh7Var.Z0.clear();
                kh7Var.U0.b();
                kh7Var.V0.b();
                kh7Var.a1 = 0L;
                kh7Var.b1 = 0L;
                kh7Var.c1 = 0L;
                kh7Var.n0.clear();
                kh7Var.o0.clear();
                kh7Var.a2 = false;
                kh7Var.h2 = null;
                kh7Var.i2 = null;
                break;
            case 16:
                ef4.b("cleanup: isUpdating = false");
                kh7Var.getConnectionsManager().setIsUpdating(false);
                kh7Var.P0.b();
                kh7Var.Q0.clear();
                kh7Var.S0.b();
                kh7Var.R0.clear();
                kh7Var.s0.clear();
                kh7Var.t0.b();
                kh7Var.u0.clear();
                kh7Var.v0.b();
                break;
            case 17:
                kh7Var.getNotificationCenter().k(rt7.T2, new Object[0]);
                kh7Var.getNotificationCenter().k(rt7.P2, new Object[0]);
                kh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                kh7Var.v4();
                break;
            default:
                kh7Var.getNotificationCenter().k(2, 4);
                break;
        }
    }
}
