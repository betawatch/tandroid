// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yx6 extends c4 {
    public final MediaInfo a;
    public final ry6 b;
    public final Boolean c;
    public final long d;
    public final double e;
    public final long[] f;
    public String h;
    public final JSONObject n;
    public final String r;
    public final String s;
    public final String w;
    public final String x;
    public final long y;
    public static final zi6 E = new zi6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<yx6> CREATOR = new mtd(9);

    public yx6(MediaInfo mediaInfo, ry6 ry6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = ry6Var;
        this.c = bool;
        this.d = j;
        this.e = d;
        this.f = jArr;
        this.n = jSONObject;
        this.r = str;
        this.s = str2;
        this.w = str3;
        this.x = str4;
        this.y = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx6)) {
            return false;
        }
        yx6 yx6Var = (yx6) obj;
        return l16.a(this.n, yx6Var.n) && o3f.a(this.a, yx6Var.a) && o3f.a(this.b, yx6Var.b) && o3f.a(this.c, yx6Var.c) && this.d == yx6Var.d && this.e == yx6Var.e && Arrays.equals(this.f, yx6Var.f) && o3f.a(this.r, yx6Var.r) && o3f.a(this.s, yx6Var.s) && o3f.a(this.w, yx6Var.w) && o3f.a(this.x, yx6Var.x) && this.y == yx6Var.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.n), this.r, this.s, this.w, this.x, Long.valueOf(this.y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.n;
        this.h = jSONObject == null ? null : jSONObject.toString();
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.k(parcel, 3, this.b, i);
        u6f.a(parcel, 4, this.c);
        u6f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        u6f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        u6f.j(parcel, 7, this.f);
        u6f.l(parcel, 8, this.h);
        u6f.l(parcel, 9, this.r);
        u6f.l(parcel, 10, this.s);
        u6f.l(parcel, 11, this.w);
        u6f.l(parcel, 12, this.x);
        u6f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        u6f.s(parcel, r);
    }
}
