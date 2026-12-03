// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yic extends c4 {
    public static final Parcelable.Creator<yic> CREATOR = new vkd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public yic(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yic)) {
            return false;
        }
        yic yicVar = (yic) obj;
        return this.a == yicVar.a && this.b == yicVar.b && this.c == yicVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
