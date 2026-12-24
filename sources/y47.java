// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class y47 implements Parcelable {
    public static final Parcelable.Creator<y47> CREATOR = new w47((byte) 0);
    public final xz6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public y47(xz6 xz6Var, long j) {
        if (j == -1) {
            vi6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = xz6Var;
        this.b = j;
        this.c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.a);
        sb.append(", Id=");
        return j47.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public y47(Parcel parcel) {
        this.a = xz6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
