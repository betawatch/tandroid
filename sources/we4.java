// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class we4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;

    public /* synthetic */ we4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                if (gf4Var.Y == 1 && !gf4Var.Z) {
                    gf4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (gf4Var.j) {
                    if (o21.a) {
                        bg4.b("debug_loading: " + gf4Var.L0.getName() + " pause operation, clear requests");
                    }
                    gf4Var.c(null, false, true);
                    break;
                } else {
                    while (i < gf4Var.G0.size()) {
                        ConnectionsManager.getInstance(gf4Var.R).failNotRunningRequest(((ff4) gf4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (gf4Var.Y == 5) {
                    gf4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                gf4Var.F0.clear();
                break;
            case 4:
                gf4Var.j();
                wf4.H(gf4Var.R).e(null, null, null, null, null, gf4Var.r);
                break;
            case 5:
                gf4Var.h(0, false);
                break;
            case 6:
                gf4Var.q(-1);
                break;
            default:
                if (gf4Var.Y != 3) {
                    byte b2 = 2;
                    if (gf4Var.Y != 2) {
                        gf4Var.Y = (byte) 5;
                        we4 we4Var = new we4(gf4Var, b2);
                        bg4.b("cancelRequests with callback");
                        if (gf4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < gf4Var.G0.size(); i2++) {
                                ff4 ff4Var = (ff4) gf4Var.G0.get(i2);
                                if (ff4Var.a != 0) {
                                    ff4Var.j = true;
                                    ff4Var.l = new g33(ff4Var, iArr, we4Var, (byte) 22);
                                    iArr[0] = iArr[0] + 1;
                                    bg4.b("cancelRequests cancel " + ff4Var.a + " with callback");
                                    ConnectionsManager.getInstance(gf4Var.R).cancelRequest(ff4Var.a, true, new af4(ff4Var, (byte) 1));
                                    int i3 = ff4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + ff4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!gf4Var.j || ot3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(gf4Var.R).discardConnection(gf4Var.u0 ? gf4Var.y0 : gf4Var.T, i4);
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
