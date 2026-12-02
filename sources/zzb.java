// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zzb extends c4 {
    public static final Parcelable.Creator<zzb> CREATOR = new vkd(9);
    public final xzb a;
    public final String b;

    static {
        new zzb("supported", null);
        new zzb("not-supported", null);
    }

    public zzb(String str, String str2) {
        v2f.h(str);
        try {
            this.a = xzb.a(str);
            this.b = str2;
        } catch (yzb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzb)) {
            return false;
        }
        zzb zzbVar = (zzb) obj;
        return vbf.a(this.a, zzbVar.a) && vbf.a(this.b, zzbVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a.a);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
