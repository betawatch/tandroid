// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ vb7(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.c2 = false;
                break;
            case 1:
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 2:
                rd7Var.G(true);
                break;
            case 3:
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 4:
                rd7Var.c2 = false;
                break;
            case 5:
                rd7Var.L(true);
                break;
            case 6:
                rd7Var.getMessagesController().m5(null);
                rd7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 7:
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                rd7Var.getNotificationCenter().k(2, 4);
                break;
            case 9:
                rd7Var.s3();
                break;
            case 10:
                rd7Var.getNotificationCenter().k(2, 4);
                break;
            case 11:
                rd7Var.N1.clear();
                rd7Var.O1.b();
                rd7Var.P1.clear();
                rd7Var.Q1.clear();
                rd7Var.a1.clear();
                rd7Var.b1.clear();
                rd7Var.c1.clear();
                rd7Var.X0.b();
                rd7Var.Y0.b();
                rd7Var.d1 = 0L;
                rd7Var.e1 = 0L;
                rd7Var.f1 = 0L;
                rd7Var.q0.clear();
                rd7Var.r0.clear();
                rd7Var.d2 = false;
                rd7Var.k2 = null;
                rd7Var.l2 = null;
                break;
            case 12:
                xc4.b("cleanup: isUpdating = false");
                rd7Var.getConnectionsManager().setIsUpdating(false);
                rd7Var.S0.b();
                rd7Var.T0.clear();
                rd7Var.V0.b();
                rd7Var.U0.clear();
                rd7Var.v0.clear();
                rd7Var.w0.b();
                rd7Var.x0.clear();
                rd7Var.y0.b();
                break;
            case 13:
                rd7Var.getNotificationCenter().k(jq7.T2, new Object[0]);
                rd7Var.getNotificationCenter().k(jq7.P2, new Object[0]);
                rd7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 14:
                rd7 messagesController = rd7Var.getMessagesController();
                rd7Var.getNotificationCenter().a(messagesController, jq7.W1);
                rd7Var.getNotificationCenter().a(messagesController, jq7.X1);
                rd7Var.getNotificationCenter().a(messagesController, jq7.Y1);
                rd7Var.getNotificationCenter().a(messagesController, jq7.a2);
                rd7Var.getNotificationCenter().a(messagesController, jq7.b2);
                rd7Var.getNotificationCenter().a(messagesController, 21);
                rd7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 15:
                rd7Var.z4();
                break;
            case 16:
                j71 j71Var = rd7Var.C4;
                if (j71Var != null) {
                    j71Var.a(Boolean.TRUE);
                    rd7Var.C4 = null;
                    break;
                }
                break;
            case 17:
                rd7Var.getNotificationCenter().k(jq7.P2, new Object[0]);
                break;
            case 18:
                j71 j71Var2 = rd7Var.C4;
                if (j71Var2 != null) {
                    j71Var2.a(Boolean.TRUE);
                    rd7Var.C4 = null;
                    break;
                }
                break;
            case 19:
                j71 j71Var3 = rd7Var.C4;
                if (j71Var3 != null) {
                    j71Var3.a(Boolean.FALSE);
                    rd7Var.C4 = null;
                    break;
                }
                break;
            default:
                rd7Var.D4 = Math.max(0, rd7Var.D4 - 1);
                rd7Var.E4++;
                break;
        }
    }
}
