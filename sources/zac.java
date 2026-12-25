// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zac extends c4 {
    public static final Parcelable.Creator<zac> CREATOR = new w8f(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        long j = this.a;
        nlf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        nlf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        nlf.s(parcel, r);
    }
}
