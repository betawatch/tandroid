// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wrh extends ush {
    public final long a;

    public wrh(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ush ushVar = (ush) obj;
        if (zza() != ushVar.zza()) {
            return zza() - ushVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((wrh) ushVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wrh.class == obj.getClass() && this.a == ((wrh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // ush
    public final int zza() {
        return ush.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
