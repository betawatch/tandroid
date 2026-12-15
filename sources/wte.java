// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wte extends mve {
    public final boolean a;

    public wte(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) -32);
        if (c != zza) {
            return c - mveVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((wte) mveVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wte.class == obj.getClass() && this.a == ((wte) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // mve
    public final int zza() {
        return mve.c((byte) -32);
    }
}
