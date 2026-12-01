// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;

    public /* synthetic */ vc4(fd4 fd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                if (fd4Var.Y == 1 && !fd4Var.Z) {
                    fd4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (fd4Var.j) {
                    if (r11.a) {
                        ae4.b("debug_loading: " + fd4Var.L0.getName() + " pause operation, clear requests");
                    }
                    fd4Var.c(null, false, true);
                    break;
                } else {
                    while (i < fd4Var.G0.size()) {
                        ConnectionsManager.getInstance(fd4Var.R).failNotRunningRequest(((ed4) fd4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (fd4Var.Y == 5) {
                    fd4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                fd4Var.F0.clear();
                break;
            case 4:
                fd4Var.j();
                vd4.H(fd4Var.R).e(null, null, null, null, null, fd4Var.r);
                break;
            case 5:
                fd4Var.h(0, false);
                break;
            case 6:
                fd4Var.q(-1);
                break;
            default:
                if (fd4Var.Y != 3) {
                    byte b2 = 2;
                    if (fd4Var.Y != 2) {
                        fd4Var.Y = (byte) 5;
                        vc4 vc4Var = new vc4(fd4Var, b2);
                        ae4.b("cancelRequests with callback");
                        if (fd4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < fd4Var.G0.size(); i2++) {
                                ed4 ed4Var = (ed4) fd4Var.G0.get(i2);
                                if (ed4Var.a != 0) {
                                    ed4Var.j = true;
                                    ed4Var.l = new kw2(ed4Var, iArr, vc4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    ae4.b("cancelRequests cancel " + ed4Var.a + " with callback");
                                    ConnectionsManager.getInstance(fd4Var.R).cancelRequest(ed4Var.a, true, new zc4(ed4Var, (byte) 1));
                                    int i3 = ed4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + ed4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!fd4Var.j || xr3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(fd4Var.R).discardConnection(fd4Var.u0 ? fd4Var.y0 : fd4Var.T, i4);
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
