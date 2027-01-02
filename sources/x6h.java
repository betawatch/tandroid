// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x6h extends e4 {
    public static final Parcelable.Creator<x6h> CREATOR = new w2h((byte) 12);
    public final int a;
    public final boolean b;

    public x6h(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.s(parcel, r);
    }
}
