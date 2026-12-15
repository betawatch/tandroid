// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class y74 extends g03 {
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
        as3 as3Var = (as3) (ktVar.isEmpty() ? null : ktVar.removeFirst());
        if (as3Var == null) {
            return false;
        }
        as3Var.run();
        return true;
    }

    public abstract void shutdown();
}
