// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xjd extends c4 {
    public static final Parcelable.Creator<xjd> CREATOR = new yhd((byte) 18);
    public final String a;

    public xjd(String str) {
        r4f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xjd) {
            return this.a.equals(((xjd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
