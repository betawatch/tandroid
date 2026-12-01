// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3a b;

    public /* synthetic */ z2a(e3a e3aVar, byte b) {
        this.a = b;
        this.b = e3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e3a e3aVar = this.b;
        switch (b) {
            case 0:
                z2a z2aVar = e3aVar.a0;
                if (e3aVar.x != null) {
                    e3aVar.b0 = r1.S() / e3aVar.x.U();
                    d3a d3aVar = e3aVar.O;
                    if (d3aVar != null) {
                        d3aVar.Cc = (e3aVar.x.U() - e3aVar.x.S()) / 1000;
                        e3aVar.O.W3();
                        r3a seekBarWaveform = e3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = e3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yc2 yc2Var = seekBarWaveform.n;
                            if (yc2Var != null) {
                                yc2Var.invalidate();
                            }
                        }
                    }
                    if (e3aVar.x.c0()) {
                        gl.r(z2aVar);
                        gl.e3(z2aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                e3aVar.c();
                break;
            case 2:
                e3aVar.b();
                break;
            default:
                if (e3aVar.d == null) {
                    gl.d3(new z2a(e3aVar, (byte) 2));
                    yc2 yc2Var2 = e3aVar.P;
                    if (yc2Var2 != null) {
                        yc2Var2.setVisibility(0);
                        e3aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                break;
        }
    }
}
