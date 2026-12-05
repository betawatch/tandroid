// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w17 implements Parcelable {
    public static final Parcelable.Creator<w17> CREATOR = new u17((byte) 0);
    public final vw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public w17(vw6 vw6Var, long j) {
        if (j == -1) {
            zf6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = vw6Var;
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
        return wx6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public w17(Parcel parcel) {
        this.a = vw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
