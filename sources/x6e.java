// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x6e extends c4 {
    public static final Parcelable.Creator<x6e> CREATOR = new q6e((byte) 12);
    public final qie a;
    public final qie b;

    public x6e(qie qieVar, qie qieVar2) {
        this.a = qieVar;
        this.b = qieVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x6e)) {
            return false;
        }
        x6e x6eVar = (x6e) obj;
        return fye.a(this.a, x6eVar.a) && fye.a(this.b, x6eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        qie qieVar = this.a;
        m1f.c(parcel, 1, qieVar == null ? null : qieVar.p());
        qie qieVar2 = this.b;
        m1f.c(parcel, 2, qieVar2 != null ? qieVar2.p() : null);
        m1f.s(parcel, r);
    }
}
