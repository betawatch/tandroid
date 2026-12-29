// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vcg extends c4 {
    public static final Parcelable.Creator<vcg> CREATOR = new zag((byte) 18);
    public final String a;

    public vcg(String str) {
        ryh.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vcg) {
            return this.a.equals(((vcg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
