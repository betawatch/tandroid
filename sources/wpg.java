// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wpg extends mrg {
    public final boolean a;

    public wpg(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) -32);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((wpg) mrgVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wpg.class == obj.getClass() && this.a == ((wpg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // mrg
    public final int zza() {
        return mrg.c((byte) -32);
    }
}
