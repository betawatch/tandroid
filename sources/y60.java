// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y60 extends z60 {
    public static final Parcelable.Creator<y60> CREATOR = new tuh((byte) 25);
    public final f44 a;
    public final String b;
    public final int c;

    public y60(int i, int i2, String str) {
        try {
            this.a = f44.a(i);
            this.b = str;
            this.c = i2;
        } catch (e44 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        return y5i.a(this.a, y60Var.a) && y5i.a(this.b, y60Var.b) && y5i.a(Integer.valueOf(this.c), Integer.valueOf(y60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        mlf mlfVar = new mlf(getClass().getSimpleName(), (byte) 14);
        String valueOf = String.valueOf((int) this.a.a);
        aqg aqgVar = new aqg((byte) 13);
        ((mlf) mlfVar.d).d = aqgVar;
        mlfVar.d = aqgVar;
        aqgVar.c = valueOf;
        aqgVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            mlfVar.h(str, "errorMessage");
        }
        return mlfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        byte b = this.a.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(b);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
