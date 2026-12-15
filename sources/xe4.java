// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;

    public /* synthetic */ xe4(hf4 hf4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                if (hf4Var.Y == 1 && !hf4Var.Z) {
                    hf4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (hf4Var.j) {
                    if (o21.a) {
                        cg4.b("debug_loading: " + hf4Var.L0.getName() + " pause operation, clear requests");
                    }
                    hf4Var.c(null, false, true);
                    break;
                } else {
                    while (i < hf4Var.G0.size()) {
                        ConnectionsManager.getInstance(hf4Var.R).failNotRunningRequest(((gf4) hf4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (hf4Var.Y == 5) {
                    hf4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                hf4Var.F0.clear();
                break;
            case 4:
                hf4Var.j();
                xf4.H(hf4Var.R).e(null, null, null, null, null, hf4Var.r);
                break;
            case 5:
                hf4Var.h(0, false);
                break;
            case 6:
                hf4Var.q(-1);
                break;
            default:
                if (hf4Var.Y != 3) {
                    byte b2 = 2;
                    if (hf4Var.Y != 2) {
                        hf4Var.Y = (byte) 5;
                        xe4 xe4Var = new xe4(hf4Var, b2);
                        cg4.b("cancelRequests with callback");
                        if (hf4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < hf4Var.G0.size(); i2++) {
                                gf4 gf4Var = (gf4) hf4Var.G0.get(i2);
                                if (gf4Var.a != 0) {
                                    gf4Var.j = true;
                                    gf4Var.l = new g33(gf4Var, iArr, xe4Var, (byte) 22);
                                    iArr[0] = iArr[0] + 1;
                                    cg4.b("cancelRequests cancel " + gf4Var.a + " with callback");
                                    ConnectionsManager.getInstance(hf4Var.R).cancelRequest(gf4Var.a, true, new bf4(gf4Var, (byte) 1));
                                    int i3 = gf4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + gf4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!hf4Var.j || pt3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(hf4Var.R).discardConnection(hf4Var.u0 ? hf4Var.y0 : hf4Var.T, i4);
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
