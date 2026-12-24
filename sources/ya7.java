// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ya7 implements Parcelable {
    public static final Parcelable.Creator<ya7> CREATOR = new wa7((byte) 0);
    public final a67 a;
    public final long b;
    public MediaSession.QueueItem c;

    public ya7(a67 a67Var, long j) {
        if (j == -1) {
            wo6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = a67Var;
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
        return yz6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public ya7(Parcel parcel) {
        this.a = a67.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
