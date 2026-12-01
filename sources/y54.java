// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum y54 implements Parcelable {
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

    public static final Parcelable.Creator<y54> CREATOR = new eqf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    y54(int i) {
        this.a = i;
    }

    public static y54 a(int i) {
        for (y54 y54Var : values()) {
            if (i == y54Var.a) {
                return y54Var;
            }
        }
        Locale locale = Locale.US;
        throw new x54(of4.o(i, "Error code ", " is not supported"));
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
