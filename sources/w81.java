// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w81 implements Parcelable {
    public static final Parcelable.Creator<w81> CREATOR = new psf((byte) 15);
    public final fl a;

    public w81(fl flVar) {
        this.a = flVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static w81 a(int i) {
        zj9 zj9Var;
        if (i == -262) {
            zj9Var = zj9.b;
        } else {
            zj9[] values = zj9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (sz3 sz3Var : sz3.values()) {
                        if (sz3Var.a == i) {
                            zj9Var = sz3Var;
                        }
                    }
                    throw new v81(rl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                zj9 zj9Var2 = values[i2];
                if (zj9Var2.a == i) {
                    zj9Var = zj9Var2;
                    break;
                }
                i2++;
            }
        }
        return new w81(zj9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w81) && this.a.a() == ((w81) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return yz6.m("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
