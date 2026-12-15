// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zpd extends c4 {
    public static final Parcelable.Creator<zpd> CREATOR = new hpd(6);
    public final kpd a;
    public final kpd b;

    public zpd(kpd kpdVar, kpd kpdVar2) {
        this.a = kpdVar;
        this.b = kpdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zpd)) {
            return false;
        }
        zpd zpdVar = (zpd) obj;
        return ef1.d(this.a, zpdVar.a) && ef1.d(this.b, zpdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
