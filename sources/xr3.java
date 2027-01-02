// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xr3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<xr3> CREATOR = new g41(15);
    public final wr3[] a;
    public int b;
    public final String c;
    public final int d;

    public xr3(Parcel parcel) {
        this.c = parcel.readString();
        wr3[] wr3VarArr = (wr3[]) parcel.createTypedArray(wr3.CREATOR);
        String str = ojf.a;
        this.a = wr3VarArr;
        this.d = wr3VarArr.length;
    }

    public final xr3 a(String str) {
        return Objects.equals(this.c, str) ? this : new xr3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        wr3 wr3Var = (wr3) obj;
        wr3 wr3Var2 = (wr3) obj2;
        UUID uuid = q61.b;
        return uuid.equals(wr3Var.b) ? uuid.equals(wr3Var2.b) ? 0 : 1 : wr3Var.b.compareTo(wr3Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xr3.class == obj.getClass()) {
            xr3 xr3Var = (xr3) obj;
            if (Objects.equals(this.c, xr3Var.c) && Arrays.equals(this.a, xr3Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        String str = this.c;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        this.b = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public xr3(String str, boolean z, wr3... wr3VarArr) {
        this.c = str;
        wr3VarArr = z ? (wr3[]) wr3VarArr.clone() : wr3VarArr;
        this.a = wr3VarArr;
        this.d = wr3VarArr.length;
        Arrays.sort(wr3VarArr, this);
    }

    public xr3(String str, ArrayList arrayList) {
        this(str, false, (wr3[]) arrayList.toArray(new wr3[0]));
    }
}
