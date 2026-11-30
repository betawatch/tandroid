// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yxb extends c4 {
    public static final Parcelable.Creator<yxb> CREATOR = new rid((byte) 9);
    public final wxb a;
    public final String b;

    static {
        new yxb("supported", null);
        new yxb("not-supported", null);
    }

    public yxb(String str, String str2) {
        r0f.h(str);
        try {
            this.a = wxb.a(str);
            this.b = str2;
        } catch (xxb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yxb)) {
            return false;
        }
        yxb yxbVar = (yxb) obj;
        return r9f.a(this.a, yxbVar.a) && r9f.a(this.b, yxbVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
