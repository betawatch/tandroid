// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z25 extends c4 {
    public static final Parcelable.Creator<z25> CREATOR = new bed((byte) 16);
    public final boolean a;

    public z25(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z25) && this.a == ((z25) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.s(parcel, r);
    }
}
