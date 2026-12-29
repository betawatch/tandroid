// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum x74 implements Parcelable {
    b(9),
    c(11),
    d(18),
    e(19),
    f(20),
    h(23),
    n(27),
    r(28),
    s(29),
    w(30),
    x(35),
    y(36);

    public static final Parcelable.Creator<x74> CREATOR = new rli(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    x74(int i) {
        this.a = i;
    }

    public static x74 a(int i) {
        for (x74 x74Var : values()) {
            if (i == x74Var.a) {
                return x74Var;
            }
        }
        Locale locale = Locale.US;
        throw new w74(sh4.p(i, "Error code ", " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
