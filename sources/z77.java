// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z77 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ z77(rd7 rd7Var, long j, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        long j = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof mhd) {
                    rd7Var.X3(j, (mhd) tLObject);
                    break;
                }
                break;
            case 1:
                if (bvbVar == null) {
                    pm.h3(new t97(rd7Var, tLObject, j));
                    break;
                }
                break;
            case 2:
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 3:
                if (bvbVar == null) {
                    bld bldVar = (bld) tLObject;
                    rd7Var.b4(bldVar.pts, -1, bldVar.pts_count);
                }
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 4:
                if (j == 0) {
                    rd7Var.getClass();
                    break;
                } else {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 5:
                if (j == 0) {
                    rd7Var.getClass();
                    break;
                } else {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 6:
                rd7Var.getMessagesStorage().w1(j);
                break;
            case 7:
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 8:
                if (tLObject != null) {
                    pnb pnbVar = (pnb) tLObject;
                    rd7 rd7Var2 = this.b;
                    hg7 messagesStorage = rd7Var2.getMessagesStorage();
                    int i = pnbVar.onlines;
                    kp3 kp3Var = messagesStorage.a;
                    long j2 = this.c;
                    kp3Var.b(new ie7(messagesStorage, i, j2, (byte) 7));
                    pm.h3(new vd6((Object) rd7Var2, j2, (Object) pnbVar, (byte) 9));
                    break;
                }
                break;
            case 9:
                if (bvbVar == null) {
                    rd7Var.d4((k8d) tLObject, false);
                }
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 10:
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                }
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 11:
                if (bvbVar == null) {
                    rd7Var.getMessagesController().d4((k8d) tLObject, false);
                    pm.i3(new u77(rd7Var, j, (byte) 20), 1000L);
                    break;
                }
                break;
            case 12:
                if (bvbVar != null) {
                    rd7Var.getClass();
                    break;
                } else {
                    rd7Var.getMessagesController().d4((k8d) tLObject, false);
                    pm.i3(new u77(rd7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 13:
                if (!dja.b(xfb.b, tLObject)) {
                    if (bvbVar != null && bvbVar.code == 400) {
                        rd7Var.h3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (rd7Var.P0(j3) == null) {
                        rd7Var.h3(0, j3, true);
                        break;
                    }
                }
                break;
            case 14:
                if (bvbVar == null) {
                    rd7Var.d4((k8d) tLObject, false);
                }
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 15:
                if (bvbVar == null) {
                    rd7Var.d4((k8d) tLObject, false);
                }
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 16:
                if (bvbVar == null) {
                    bld bldVar2 = (bld) tLObject;
                    rd7Var.b4(bldVar2.pts, -1, bldVar2.pts_count);
                }
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            default:
                pm.h3(new t97(rd7Var, j, tLObject));
                break;
        }
    }
}
