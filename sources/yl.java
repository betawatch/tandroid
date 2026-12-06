// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yl {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final n63 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public yl(View view, long j, n63 n63Var) {
        this.f = (short) 200;
        n63 n63Var2 = n63.f;
        this.a = view;
        this.f = (int) j;
        this.g = n63Var;
        this.e = true;
    }

    public final int a(int i, boolean z) {
        long j = this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z || j <= 0 || this.e) {
            this.d = i;
            this.c = i;
            this.h = false;
            this.e = false;
        } else if (this.d != i) {
            this.h = true;
            this.d = i;
            this.j = this.c;
            this.i = elapsedRealtime;
        }
        if (this.h) {
            float a = t1f.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                n63 n63Var = this.g;
                if (n63Var == null) {
                    this.c = qo2.f(a, i2, i3);
                } else {
                    this.c = qo2.f(n63Var.getInterpolation(a), i2, i3);
                }
            }
            if (a >= 1.0f) {
                this.h = false;
            } else {
                View view = this.a;
                if (view != null) {
                    view.invalidate();
                }
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return this.c;
    }

    public yl(View view) {
        this.f = (short) 200;
        this.g = n63.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public yl(View view, long j, n63 n63Var, int i) {
        this.f = (short) 200;
        n63 n63Var2 = n63.f;
        this.a = view;
        this.f = (int) j;
        this.g = n63Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public yl(Runnable runnable, long j, n63 n63Var) {
        this.f = (short) 200;
        n63 n63Var2 = n63.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = n63Var;
        this.e = true;
    }
}
