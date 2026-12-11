// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum z64 implements Parcelable {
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

    public static final Parcelable.Creator<z64> CREATOR = new ktf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    z64(int i) {
        this.a = i;
    }

    public static z64 a(int i) {
        for (z64 z64Var : values()) {
            if (i == z64Var.a) {
                return z64Var;
            }
        }
        Locale locale = Locale.US;
        throw new y64(ah4.n(i, "Error code ", " is not supported"));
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
