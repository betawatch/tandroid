// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gye b;

    public /* synthetic */ vxe(gye gyeVar, byte b) {
        this.a = b;
        this.b = gyeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        txe j;
        byte b = this.a;
        gye gyeVar = this.b;
        switch (b) {
            case 0:
                gyeVar.w0 = false;
                gyeVar.k0 = null;
                gyeVar.h0();
                break;
            case 1:
                gyeVar.R();
                break;
            case 2:
                fye fyeVar = gyeVar.k0;
                if (fyeVar != null && !gyeVar.q0) {
                    if (!gyeVar.y0) {
                        if (gyeVar.t0 && (j = gyeVar.j(fyeVar)) != null) {
                            gyeVar.T(j);
                            break;
                        }
                    } else {
                        gyeVar.r0 = true;
                        gyeVar.l0 = fyeVar;
                        gyeVar.F0 = Float.NaN;
                        gyeVar.I0 = Float.NaN;
                        gyeVar.G0 = 0.0f;
                        gyeVar.P0 = false;
                        gyeVar.H0 = fyeVar.i.b;
                        fyeVar.q.a(0.0f);
                        fye fyeVar2 = gyeVar.k0;
                        dye dyeVar = fyeVar2.l;
                        dyeVar.d = 260.0f;
                        dyeVar.e = 0.58f;
                        dyeVar.b = 1.0f;
                        long j2 = gyeVar.R0 + 1;
                        gyeVar.R0 = j2;
                        fyeVar2.I = j2;
                        gn gnVar = fyeVar2.c;
                        gnVar.y0 = true;
                        gnVar.v0(false);
                        gyeVar.performHapticFeedback(0);
                        gyeVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (gyeVar.u0 && gyeVar.k0 != null) {
                    gyeVar.u0 = false;
                    gyeVar.t0 = true;
                    gyeVar.removeCallbacks(gyeVar.F1);
                    ((xve) gyeVar.d.b).R();
                    gyeVar.getParent().requestDisallowInterceptTouchEvent(true);
                    gyeVar.performHapticFeedback(4);
                    txe j3 = gyeVar.j(gyeVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    gyeVar.h0();
                    break;
                }
                break;
        }
    }
}
