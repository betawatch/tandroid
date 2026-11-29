// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum v54 implements Parcelable {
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

    public static final Parcelable.Creator<v54> CREATOR = new wnf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    v54(int i) {
        this.a = i;
    }

    public static v54 a(int i) {
        for (v54 v54Var : values()) {
            if (i == v54Var.a) {
                return v54Var;
            }
        }
        Locale locale = Locale.US;
        throw new u54(te4.n(i, "Error code ", " is not supported"));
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
