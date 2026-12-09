// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xd4 {
    public final id4 a;
    public rd4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public xd4(hu3 hu3Var, id4 id4Var) {
        this.a = id4Var;
    }

    public final void a(rd4 rd4Var, boolean z, boolean z2) {
        b();
        this.b = rd4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        rd4 rd4Var = this.b;
        if (rd4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (rd4Var == od4.h) {
                od4.h = null;
            }
            rd4Var.i = valueOf;
            if (str != null) {
                od4.e.postRunnable(new hd4(str, rd4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        rd4 rd4Var = this.b;
        if (rd4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (rd4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (rd4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
