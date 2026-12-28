// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum w74 implements Parcelable {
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

    public static final Parcelable.Creator<w74> CREATOR = new xhi(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    w74(int i) {
        this.a = i;
    }

    public static w74 a(int i) {
        for (w74 w74Var : values()) {
            if (i == w74Var.a) {
                return w74Var;
            }
        }
        Locale locale = Locale.US;
        throw new v74(rh4.p(i, "Error code ", " is not supported"));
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
