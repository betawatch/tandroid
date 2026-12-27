// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class v49 extends f8b {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public v49(long j, long j2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long d(long j, te8 te8Var) {
        long A = te8Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | te8Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // f8b
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return qz6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return qz6.q(sb2, this.c, " }");
        }
    }
}
