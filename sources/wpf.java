// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqf b;

    public /* synthetic */ wpf(hqf hqfVar, byte b) {
        this.a = b;
        this.b = hqfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        upf j;
        byte b = this.a;
        hqf hqfVar = this.b;
        switch (b) {
            case 0:
                hqfVar.w0 = false;
                hqfVar.k0 = null;
                hqfVar.h0();
                break;
            case 1:
                hqfVar.R();
                break;
            case 2:
                gqf gqfVar = hqfVar.k0;
                if (gqfVar != null && !hqfVar.q0) {
                    if (!hqfVar.y0) {
                        if (hqfVar.t0 && (j = hqfVar.j(gqfVar)) != null) {
                            hqfVar.T(j);
                            break;
                        }
                    } else {
                        hqfVar.r0 = true;
                        hqfVar.l0 = gqfVar;
                        hqfVar.F0 = Float.NaN;
                        hqfVar.I0 = Float.NaN;
                        hqfVar.G0 = 0.0f;
                        hqfVar.P0 = false;
                        hqfVar.H0 = gqfVar.i.b;
                        gqfVar.q.a(0.0f);
                        gqf gqfVar2 = hqfVar.k0;
                        eqf eqfVar = gqfVar2.l;
                        eqfVar.d = 260.0f;
                        eqfVar.e = 0.58f;
                        eqfVar.b = 1.0f;
                        long j2 = hqfVar.R0 + 1;
                        hqfVar.R0 = j2;
                        gqfVar2.I = j2;
                        tm tmVar = gqfVar2.c;
                        tmVar.y0 = true;
                        tmVar.u0(false);
                        hqfVar.performHapticFeedback(0);
                        hqfVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (hqfVar.u0 && hqfVar.k0 != null) {
                    hqfVar.u0 = false;
                    hqfVar.t0 = true;
                    hqfVar.removeCallbacks(hqfVar.F1);
                    ((ynf) hqfVar.d.b).Q();
                    hqfVar.getParent().requestDisallowInterceptTouchEvent(true);
                    hqfVar.performHapticFeedback(4);
                    upf j3 = hqfVar.j(hqfVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    hqfVar.h0();
                    break;
                }
                break;
        }
    }
}
