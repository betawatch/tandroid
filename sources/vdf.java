// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vdf extends c4 {
    public static final Parcelable.Creator<vdf> CREATOR = new w8f((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public vdf(int i, int i2, float f, int i3) {
        if (i != 1) {
            to6.k("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(1);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
