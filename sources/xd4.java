// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xd4 extends c4 {
    public static final Parcelable.Creator<xd4> CREATOR = new zsf((byte) 11);
    public final String a;

    public xd4(String str) {
        r4f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xd4) {
            return this.a.equals(((xd4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return f10.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
