// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wy6 implements Parcelable {
    public static final Parcelable.Creator<wy6> CREATOR = new ty6(2);
    public final MediaSession.Token b;
    public yl5 c;
    public final Object a = new Object();
    public klf d = null;

    public wy6(MediaSession.Token token, my6 my6Var) {
        this.b = token;
        this.c = my6Var;
    }

    public final yl5 a() {
        yl5 yl5Var;
        synchronized (this.a) {
            yl5Var = this.c;
        }
        return yl5Var;
    }

    public final void b(yl5 yl5Var) {
        synchronized (this.a) {
            this.c = yl5Var;
        }
    }

    public final void c(klf klfVar) {
        synchronized (this.a) {
            this.d = klfVar;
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
        if (obj instanceof wy6) {
            return this.b.equals(((wy6) obj).b);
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
