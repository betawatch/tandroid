// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z29 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    z29 EF5;
    public static final /* synthetic */ z29[] a = {new z29("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<z29> CREATOR = new bng((byte) 1);

    public static z29 a(String str) {
        for (z29 z29Var : values()) {
            z29Var.getClass();
            if (str.equals("public-key")) {
                return z29Var;
            }
        }
        throw new y29(zo6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static z29 valueOf(String str) {
        return (z29) Enum.valueOf(z29.class, str);
    }

    public static z29[] values() {
        return (z29[]) a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
