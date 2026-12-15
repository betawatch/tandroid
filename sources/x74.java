// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class x74 extends g03 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public kt e;

    public final void f(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void g(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long h();

    public final boolean i() {
        kt ktVar = this.e;
        if (ktVar == null) {
            return false;
        }
        zr3 zr3Var = (zr3) (ktVar.isEmpty() ? null : ktVar.removeFirst());
        if (zr3Var == null) {
            return false;
        }
        zr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
