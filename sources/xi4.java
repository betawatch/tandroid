// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xi4 {
    public final hg3 a;
    public qi4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public xi4(bv3 bv3Var, hg3 hg3Var) {
        this.a = hg3Var;
    }

    public final void a(qi4 qi4Var, boolean z, boolean z2) {
        b();
        this.b = qi4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        qi4 qi4Var = this.b;
        if (qi4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (qi4Var == ni4.i) {
                ni4.i = null;
            }
            qi4Var.i = valueOf;
            if (str != null) {
                ni4.e.postRunnable(new hi4(str, qi4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        qi4 qi4Var = this.b;
        if (qi4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (qi4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (qi4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
            b();
        }
        this.f = z2;
    }

    public final void d(long j) {
        if (this.b != null) {
            if (!(this.d && this.e) && j >= this.c + 1000) {
                b();
            }
        }
    }
}
