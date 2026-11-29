// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ y0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                y0a y0aVar = d1aVar.a0;
                if (d1aVar.x != null) {
                    d1aVar.b0 = r1.S() / d1aVar.x.U();
                    c1a c1aVar = d1aVar.O;
                    if (c1aVar != null) {
                        c1aVar.Cc = (d1aVar.x.U() - d1aVar.x.S()) / 1000;
                        d1aVar.O.W3();
                        q1a seekBarWaveform = d1aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = d1aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            bd2 bd2Var = seekBarWaveform.n;
                            if (bd2Var != null) {
                                bd2Var.invalidate();
                            }
                        }
                    }
                    if (d1aVar.x.c0()) {
                        hm.r(y0aVar);
                        hm.d3(y0aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                d1aVar.c();
                break;
            case 2:
                d1aVar.b();
                break;
            default:
                if (d1aVar.d == null) {
                    hm.c3(new y0a(d1aVar, (byte) 2));
                    bd2 bd2Var2 = d1aVar.P;
                    if (bd2Var2 != null) {
                        bd2Var2.setVisibility(0);
                        d1aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                break;
        }
    }
}
