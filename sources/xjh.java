// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xjh extends nlh {
    public final boolean a;

    public xjh(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c((byte) -32);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((xjh) nlhVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xjh.class == obj.getClass() && this.a == ((xjh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // nlh
    public final int zza() {
        return nlh.c((byte) -32);
    }
}
