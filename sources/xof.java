// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xof extends c4 {
    public static final Parcelable.Creator<xof> CREATOR = new uff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.m(parcel, 1, this.a);
        o9f.g(parcel, 2, this.b);
        o9f.k(parcel, 3, this.c, i);
        o9f.c(parcel, 4, this.d);
        o9f.s(parcel, r);
    }
}
