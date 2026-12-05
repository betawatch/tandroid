// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x17 implements Parcelable {
    public static final Parcelable.Creator<x17> CREATOR = new u17(2);
    public final MediaSession.Token b;
    public qo5 c;
    public final Object a = new Object();
    public qlc d = null;

    public x17(MediaSession.Token token, n17 n17Var) {
        this.b = token;
        this.c = n17Var;
    }

    public final qo5 a() {
        qo5 qo5Var;
        synchronized (this.a) {
            qo5Var = this.c;
        }
        return qo5Var;
    }

    public final void b(qo5 qo5Var) {
        synchronized (this.a) {
            this.c = qo5Var;
        }
    }

    public final void c(qlc qlcVar) {
        synchronized (this.a) {
            this.d = qlcVar;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x17) {
            return this.b.equals(((x17) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
