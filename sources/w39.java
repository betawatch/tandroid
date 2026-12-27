// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w39 extends g7b {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public w39(long j, long j2, byte b) {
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

    public static long d(long j, td8 td8Var) {
        long A = td8Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | td8Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // g7b
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return cz6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return cz6.q(sb2, this.c, " }");
        }
    }
}
