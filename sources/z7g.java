// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z7g extends c4 {
    public static final Parcelable.Creator<z7g> CREATOR = new f7g((byte) 11);
    public final long a;

    public z7g(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z7g) && this.a == ((z7g) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        wwh.s(parcel, r);
    }
}
