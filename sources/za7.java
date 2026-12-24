// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class za7 implements Parcelable {
    public static final Parcelable.Creator<za7> CREATOR = new wa7(2);
    public final MediaSession.Token b;
    public yw5 c;
    public final Object a = new Object();
    public yzc d = null;

    public za7(MediaSession.Token token, pa7 pa7Var) {
        this.b = token;
        this.c = pa7Var;
    }

    public final yw5 a() {
        yw5 yw5Var;
        synchronized (this.a) {
            yw5Var = this.c;
        }
        return yw5Var;
    }

    public final void b(yw5 yw5Var) {
        synchronized (this.a) {
            this.c = yw5Var;
        }
    }

    public final void c(yzc yzcVar) {
        synchronized (this.a) {
            this.d = yzcVar;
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
        if (obj instanceof za7) {
            return this.b.equals(((za7) obj).b);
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
