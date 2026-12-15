// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gy9 b;
    public final /* synthetic */ cy9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ vx9(gy9 gy9Var, cy9 cy9Var, long j, File file, boolean z) {
        this.b = gy9Var;
        this.c = cy9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        gy9 gy9Var = this.b;
        cy9 cy9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (gy9Var.g) {
            if (gy9Var.I || cy9Var.d || cy9Var.e) {
                return;
            }
            cy9Var.e = true;
            ((nub) gy9Var.e).b(cy9Var.a, file.length(), file);
            gy9Var.i.post(new vx9(gy9Var, cy9Var, j, file, z));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        mub mubVar;
        mub mubVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                gy9 gy9Var = this.b;
                cy9 cy9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = gy9Var.b0;
                if (i == 10 || i == 9) {
                    return;
                }
                gy9Var.x(8);
                gy9Var.m.b("output completed: generation=" + cy9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                gy9Var.m("completed");
                xl4 xl4Var = gy9Var.d;
                long j2 = cy9Var.a;
                r rVar = (r) xl4Var.b;
                gx5 gx5Var = rVar.W;
                if (gx5Var != null) {
                    rVar.W = null;
                    rVar.m0 = true;
                    nub nubVar = rVar.U;
                    if (nubVar == null) {
                        mubVar2 = null;
                    } else {
                        synchronized (nubVar) {
                            lub lubVar = (lub) nubVar.c.get(Long.valueOf(j2));
                            if (lubVar == null || lubVar.e) {
                                mubVar = new mub(file.length(), null, null, null, null);
                            } else {
                                mubVar = new mub(Math.max(lubVar.c, file.length()), lubVar.f, lubVar.g, lubVar.h, lubVar.i);
                            }
                        }
                        mubVar2 = mubVar;
                    }
                    zoc i2 = rVar.i(file, j, mubVar2);
                    i2.t = !z;
                    uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                    uu6Var.x = gx5Var.c;
                    uu6Var.y = gx5Var.d;
                    rVar.f.I(uu6Var, i2, gx5Var.a, gx5Var.b, false, gx5Var.e);
                    nub nubVar2 = rVar.U;
                    if (nubVar2 != null) {
                        nubVar2.d(false);
                    }
                    rVar.U = null;
                    MediaController.y().W(false);
                    if (rVar.b0) {
                        rVar.b0 = false;
                        rVar.Q = null;
                    }
                }
                if (gy9Var.H) {
                    gy9Var.s();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vx9(gy9 gy9Var, cy9 cy9Var, File file, long j, boolean z) {
        this.b = gy9Var;
        this.c = cy9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
