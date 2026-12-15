// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7a b;

    public /* synthetic */ y6a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 0:
                y6a y6aVar = d7aVar.a0;
                if (d7aVar.x != null) {
                    d7aVar.b0 = r1.S() / d7aVar.x.U();
                    c7a c7aVar = d7aVar.O;
                    if (c7aVar != null) {
                        c7aVar.Jc = (d7aVar.x.U() - d7aVar.x.S()) / 1000;
                        d7aVar.O.a4();
                        s7a seekBarWaveform = d7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = d7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (d7aVar.x.c0()) {
                        bm.r(y6aVar);
                        bm.g3(y6aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                d7aVar.c();
                break;
            case 2:
                d7aVar.b();
                break;
            default:
                if (d7aVar.d == null) {
                    bm.f3(new y6a(d7aVar, (byte) 2));
                    yd2 yd2Var2 = d7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        d7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                break;
        }
    }
}
