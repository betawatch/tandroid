// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;

    public /* synthetic */ zb4(jc4 jc4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                if (jc4Var.Y == 1 && !jc4Var.Z) {
                    jc4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (jc4Var.j) {
                    if (g11.a) {
                        ed4.b("debug_loading: " + jc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    jc4Var.c(null, false, true);
                    break;
                } else {
                    while (i < jc4Var.G0.size()) {
                        ConnectionsManager.getInstance(jc4Var.R).failNotRunningRequest(((ic4) jc4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (jc4Var.Y == 5) {
                    jc4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                jc4Var.F0.clear();
                break;
            case 4:
                jc4Var.j();
                zc4.H(jc4Var.R).e(null, null, null, null, null, jc4Var.r);
                break;
            case 5:
                jc4Var.h(0, false);
                break;
            case 6:
                jc4Var.q(-1);
                break;
            default:
                if (jc4Var.Y != 3) {
                    byte b2 = 2;
                    if (jc4Var.Y != 2) {
                        jc4Var.Y = (byte) 5;
                        zb4 zb4Var = new zb4(jc4Var, b2);
                        ed4.b("cancelRequests with callback");
                        if (jc4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < jc4Var.G0.size(); i2++) {
                                ic4 ic4Var = (ic4) jc4Var.G0.get(i2);
                                if (ic4Var.a != 0) {
                                    ic4Var.j = true;
                                    ic4Var.l = new nv2(ic4Var, iArr, zb4Var, (byte) 25);
                                    iArr[0] = iArr[0] + 1;
                                    ed4.b("cancelRequests cancel " + ic4Var.a + " with callback");
                                    ConnectionsManager.getInstance(jc4Var.R).cancelRequest(ic4Var.a, true, new dc4(ic4Var, (byte) 1));
                                    int i3 = ic4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + ic4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!jc4Var.j || cr3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(jc4Var.R).discardConnection(jc4Var.u0 ? jc4Var.y0 : jc4Var.T, i4);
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
