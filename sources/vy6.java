// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vy6 implements Parcelable {
    public static final Parcelable.Creator<vy6> CREATOR = new ty6((byte) 0);
    public final xt6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public vy6(xt6 xt6Var, long j) {
        if (j == -1) {
            ld6.l("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = xt6Var;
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
        return tm6.s(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public vy6(Parcel parcel) {
        this.a = xt6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
