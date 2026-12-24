// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xg8 extends c4 {
    public static final Parcelable.Creator<xg8> CREATOR = new w47((byte) 8);
    public final PendingIntent a;

    public xg8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.s(parcel, r);
    }
}
