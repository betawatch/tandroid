// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class v74 extends g03 {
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
        xr3 xr3Var = (xr3) (ktVar.isEmpty() ? null : ktVar.removeFirst());
        if (xr3Var == null) {
            return false;
        }
        xr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
