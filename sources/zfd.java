// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new ffd((byte) 11);
    public final long a;

    public zfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zfd) && this.a == ((zfd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        y3f.s(parcel, r);
    }
}
