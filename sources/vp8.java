// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vp8 extends kna {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public vp8(long j, long j2, byte b) {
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

    public static long d(long j, r18 r18Var) {
        long A = r18Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | r18Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // kna
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return tm6.s(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return tm6.s(sb2, this.c, " }");
        }
    }
}
