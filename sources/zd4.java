// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;

    public /* synthetic */ zd4(je4 je4Var, byte b) {
        this.a = b;
        this.b = je4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                if (je4Var.Y == 1 && !je4Var.Z) {
                    je4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (je4Var.j) {
                    if (e21.a) {
                        ef4.b("debug_loading: " + je4Var.L0.getName() + " pause operation, clear requests");
                    }
                    je4Var.c(null, false, true);
                    break;
                } else {
                    while (i < je4Var.G0.size()) {
                        ConnectionsManager.getInstance(je4Var.R).failNotRunningRequest(((ie4) je4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (je4Var.Y == 5) {
                    je4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                je4Var.F0.clear();
                break;
            case 4:
                je4Var.j();
                ze4.H(je4Var.R).e(null, null, null, null, null, je4Var.r);
                break;
            case 5:
                je4Var.h(0, false);
                break;
            case 6:
                je4Var.q(-1);
                break;
            default:
                if (je4Var.Y != 3) {
                    byte b2 = 2;
                    if (je4Var.Y != 2) {
                        je4Var.Y = (byte) 5;
                        zd4 zd4Var = new zd4(je4Var, b2);
                        ef4.b("cancelRequests with callback");
                        if (je4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < je4Var.G0.size(); i2++) {
                                ie4 ie4Var = (ie4) je4Var.G0.get(i2);
                                if (ie4Var.a != 0) {
                                    ie4Var.j = true;
                                    ie4Var.l = new dx2(ie4Var, iArr, zd4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    ef4.b("cancelRequests cancel " + ie4Var.a + " with callback");
                                    ConnectionsManager.getInstance(je4Var.R).cancelRequest(ie4Var.a, true, new de4(ie4Var, (byte) 1));
                                    int i3 = ie4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + ie4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!je4Var.j || ss3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(je4Var.R).discardConnection(je4Var.u0 ? je4Var.y0 : je4Var.T, i4);
                                }
                                i++;
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
