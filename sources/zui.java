// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zui extends e4 {
    public static final Parcelable.Creator<zui> CREATOR = new jig((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public zui(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zui)) {
            return false;
        }
        zui zuiVar = (zui) obj;
        return this.a == zuiVar.a && this.b == zuiVar.b && this.c == zuiVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.s(parcel, r);
    }
}
