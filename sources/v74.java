// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class v74 extends d03 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public kt e;

    public final void g(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void h(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long i();

    public final boolean j() {
        kt ktVar = this.e;
        if (ktVar == null) {
            return false;
        }
        ds3 ds3Var = (ds3) (ktVar.isEmpty() ? null : ktVar.removeFirst());
        if (ds3Var == null) {
            return false;
        }
        ds3Var.run();
        return true;
    }

    public abstract void shutdown();
}
