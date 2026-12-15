// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zof extends c4 {
    public static final Parcelable.Creator<zof> CREATOR = new wff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.m(parcel, 1, this.a);
        q9f.g(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.c(parcel, 4, this.d);
        q9f.s(parcel, r);
    }
}
