// default package

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt9 b;

    public /* synthetic */ vs9(kt9 kt9Var, byte b) {
        this.a = b;
        this.b = kt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kt9 kt9Var = this.b;
                ds9 ds9Var = kt9Var.c0;
                File file = kt9Var.d0;
                if (ds9Var != null) {
                    try {
                        synchronized (ds9Var) {
                            ds9Var.y = true;
                            try {
                                ds9Var.g();
                            } finally {
                                ds9Var.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    i8i.c(ds9Var.a);
                }
                if (file != null) {
                    i8i.c(file);
                    return;
                }
                return;
            case 1:
                kt9 kt9Var2 = this.b;
                if (kt9Var2.l0 == 3) {
                    kt9Var2.x();
                    return;
                }
                return;
            case 2:
                kt9 kt9Var3 = this.b;
                int i = kt9Var3.l0;
                if (i == 2 || i == 6) {
                    kt9Var3.O = SystemClock.elapsedRealtime();
                    kt9Var3.o.b("recording started: retainedDurationMs=" + kt9Var3.N);
                    kt9Var3.F(3);
                    long j = ((long) kt9Var3.t) - kt9Var3.N;
                    if (j > 0 && !kt9Var3.I) {
                        kt9Var3.i.postDelayed(kt9Var3.f0, j);
                        return;
                    } else {
                        kt9Var3.I = false;
                        kt9Var3.x();
                        return;
                    }
                }
                return;
            default:
                kt9 kt9Var4 = this.b;
                kt9Var4.J = false;
                kt9Var4.i0 = false;
                kt9Var4.o.b("recording segment stopped: state=" + dd8.B(kt9Var4.l0) + ", retainedDurationMs=" + kt9Var4.N);
                if (kt9Var4.H) {
                    kt9Var4.H = false;
                    kt9Var4.m();
                    return;
                } else if (!kt9Var4.F) {
                    if (kt9Var4.l0 == 4) {
                        kt9Var4.f();
                        return;
                    }
                    return;
                } else {
                    kt9Var4.F = false;
                    kt9Var4.j.execute(new jf7((Object) kt9Var4, (Object) kt9Var4.c0, kt9Var4.G, (Object) kt9Var4.b0, (byte) 13));
                    return;
                }
        }
    }
}
