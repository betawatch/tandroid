// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;

    public /* synthetic */ yg7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.getNotificationCenter().k(2, 64);
                break;
            case 1:
                TLRPC.Dialog dialog = mj7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(-j));
                        if (bf2.r0(M0) || M0.restricted) {
                            mj7Var.r4(mj7Var.s2);
                        }
                    } else {
                        mj7Var.r4(dialog);
                    }
                    mj7Var.s2 = null;
                    mj7Var.i5(null);
                    mj7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                mj7Var.p3();
                break;
            case 3:
                mj7Var.getMessagesStorage().x1(false);
                bm.f3(new yg7(mj7Var, (byte) 11));
                break;
            case 4:
                mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                mj7Var.G(true);
                break;
            case 6:
                mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                mj7Var.Z1 = false;
                break;
            case 9:
                mj7Var.L(true);
                break;
            case 10:
                mj7Var.Z1 = false;
                break;
            case 11:
                mj7Var.getMessagesController().i5(null);
                mj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 12:
                mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 13:
                mj7Var.getNotificationCenter().k(2, 4);
                break;
            case 14:
                mj7Var.K1.clear();
                mj7Var.L1.b();
                mj7Var.M1.clear();
                mj7Var.N1.clear();
                mj7Var.X0.clear();
                mj7Var.Y0.clear();
                mj7Var.Z0.clear();
                mj7Var.U0.b();
                mj7Var.V0.b();
                mj7Var.a1 = 0L;
                mj7Var.b1 = 0L;
                mj7Var.c1 = 0L;
                mj7Var.n0.clear();
                mj7Var.o0.clear();
                mj7Var.a2 = false;
                mj7Var.h2 = null;
                mj7Var.i2 = null;
                break;
            case 15:
                cg4.b("cleanup: isUpdating = false");
                mj7Var.getConnectionsManager().setIsUpdating(false);
                mj7Var.P0.b();
                mj7Var.Q0.clear();
                mj7Var.S0.b();
                mj7Var.R0.clear();
                mj7Var.s0.clear();
                mj7Var.t0.b();
                mj7Var.u0.clear();
                mj7Var.v0.b();
                break;
            case 16:
                mj7Var.getNotificationCenter().k(sv7.T2, new Object[0]);
                mj7Var.getNotificationCenter().k(sv7.P2, new Object[0]);
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 17:
                mj7Var.v4();
                break;
            case 18:
                mj7Var.getNotificationCenter().k(2, 4);
                break;
            case 19:
                mj7Var.e2 = false;
                break;
            default:
                mj7Var.z4 = Math.max(0, mj7Var.z4 - 1);
                mj7Var.A4++;
                break;
        }
    }
}
