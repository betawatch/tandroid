// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wi4 {
    public final gg3 a;
    public pi4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public wi4(av3 av3Var, gg3 gg3Var) {
        this.a = gg3Var;
    }

    public final void a(pi4 pi4Var, boolean z, boolean z2) {
        b();
        this.b = pi4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        pi4 pi4Var = this.b;
        if (pi4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (pi4Var == mi4.i) {
                mi4.i = null;
            }
            pi4Var.i = valueOf;
            if (str != null) {
                mi4.e.postRunnable(new gi4(str, pi4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        pi4 pi4Var = this.b;
        if (pi4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (pi4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (pi4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
