// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ykh extends c4 {
    public static final Parcelable.Creator<ykh> CREATOR = new vbh((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.m(parcel, 1, this.a);
        g6h.g(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.c(parcel, 4, this.d);
        g6h.s(parcel, r);
    }
}
