// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vgh extends thh {
    public final long a;

    public vgh(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        thh thhVar = (thh) obj;
        if (zza() != thhVar.zza()) {
            return zza() - thhVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((vgh) thhVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vgh.class == obj.getClass() && this.a == ((vgh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // thh
    public final int zza() {
        return thh.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
