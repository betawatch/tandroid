// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class zb4 extends l23 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public lu e;

    public final void i(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void j(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long l();

    public final boolean m() {
        lu luVar = this.e;
        if (luVar == null) {
            return false;
        }
        uv3 uv3Var = (uv3) (luVar.isEmpty() ? null : luVar.removeFirst());
        if (uv3Var == null) {
            return false;
        }
        uv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
