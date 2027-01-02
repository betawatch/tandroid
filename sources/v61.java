// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v61 implements Parcelable {
    public static final Parcelable.Creator<v61> CREATOR = new edi((byte) 15);
    public final tk a;

    public v61(tk tkVar) {
        this.a = tkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v61 a(int i) {
        q39 q39Var;
        if (i == -262) {
            q39Var = q39.b;
        } else {
            q39[] values = q39.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (mt3 mt3Var : mt3.values()) {
                        if (mt3Var.a == i) {
                            q39Var = mt3Var;
                        }
                    }
                    throw new u61(vd4.q(i, "Algorithm with COSE value ", " not supported"));
                }
                q39 q39Var2 = values[i2];
                if (q39Var2.a == i) {
                    q39Var = q39Var2;
                    break;
                }
                i2++;
            }
        }
        return new v61(q39Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v61) && this.a.a() == ((v61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return tm6.p("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
