// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ygd extends c4 {
    public static final Parcelable.Creator<ygd> CREATOR = new egd((byte) 11);
    public final long a;

    public ygd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ygd) && this.a == ((ygd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        w4f.s(parcel, r);
    }
}
