// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class yv9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ fw9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ yv9(jw9 jw9Var, fw9 fw9Var, long j, File file, boolean z) {
        this.b = jw9Var;
        this.c = fw9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        jw9 jw9Var = this.b;
        fw9 fw9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (jw9Var.g) {
            if (jw9Var.I || fw9Var.d || fw9Var.e) {
                return;
            }
            fw9Var.e = true;
            ((zrb) jw9Var.e).b(fw9Var.a, file.length(), file);
            jw9Var.i.post(new yv9(jw9Var, fw9Var, j, file, z));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        yrb yrbVar;
        yrb yrbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                jw9 jw9Var = this.b;
                fw9 fw9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = jw9Var.b0;
                if (i == 10 || i == 9) {
                    return;
                }
                jw9Var.x(8);
                jw9Var.m.b("output completed: generation=" + fw9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                jw9Var.m("completed");
                kt4 kt4Var = jw9Var.d;
                long j2 = fw9Var.a;
                r rVar = (r) kt4Var.b;
                fv5 fv5Var = rVar.W;
                if (fv5Var != null) {
                    rVar.W = null;
                    rVar.m0 = true;
                    zrb zrbVar = rVar.U;
                    if (zrbVar == null) {
                        yrbVar2 = null;
                    } else {
                        synchronized (zrbVar) {
                            xrb xrbVar = (xrb) zrbVar.c.get(Long.valueOf(j2));
                            if (xrbVar == null || xrbVar.e) {
                                yrbVar = new yrb(file.length(), null, null, null, null);
                            } else {
                                yrbVar = new yrb(Math.max(xrbVar.c, file.length()), xrbVar.f, xrbVar.g, xrbVar.h, xrbVar.i);
                            }
                        }
                        yrbVar2 = yrbVar;
                    }
                    lmc i2 = rVar.i(file, j, yrbVar2);
                    i2.t = !z;
                    ct6 ct6Var = new ct6(0, file.getAbsolutePath(), 0, true, 0, 0);
                    ct6Var.x = fv5Var.c;
                    ct6Var.y = fv5Var.d;
                    rVar.f.H(ct6Var, i2, fv5Var.a, fv5Var.b, false, fv5Var.e);
                    zrb zrbVar2 = rVar.U;
                    if (zrbVar2 != null) {
                        zrbVar2.d(false);
                    }
                    rVar.U = null;
                    MediaController.z().b0(false);
                    if (rVar.b0) {
                        rVar.b0 = false;
                        rVar.Q = null;
                    }
                }
                if (jw9Var.H) {
                    jw9Var.s();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ yv9(jw9 jw9Var, fw9 fw9Var, File file, long j, boolean z) {
        this.b = jw9Var;
        this.c = fw9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
