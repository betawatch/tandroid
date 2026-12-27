// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wra extends c4 {
    public static final Parcelable.Creator<wra> CREATOR = new yzf((byte) 4);
    public final c67 a;
    public String b;
    public final JSONObject c;

    public wra(c67 c67Var, JSONObject jSONObject) {
        this.a = c67Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wra)) {
            return false;
        }
        wra wraVar = (wra) obj;
        if (r96.a(this.c, wraVar.c)) {
            return m1h.a(this.a, wraVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.c;
        this.b = jSONObject == null ? null : jSONObject.toString();
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.l(parcel, 3, this.b);
        s4h.s(parcel, r);
    }
}
