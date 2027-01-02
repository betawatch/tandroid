// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ze9 implements Parcelable {
    public static final Parcelable.Creator<ze9> CREATOR = new ty6(18);
    public nm5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            nm5 nm5Var = this.a;
            if (nm5Var == null) {
                nm5Var = new ye9(this);
                this.a = nm5Var;
            }
            parcel.writeStrongBinder(nm5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
