// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum w54 implements Parcelable {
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

    public static final Parcelable.Creator<w54> CREATOR = new cti(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    w54(int i) {
        this.a = i;
    }

    public static w54 a(int i) {
        for (w54 w54Var : values()) {
            if (i == w54Var.a) {
                return w54Var;
            }
        }
        Locale locale = Locale.US;
        throw new v54(of4.q(i, "Error code ", " is not supported"));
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
