// default package

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wbd extends c4 {
    public static final Parcelable.Creator<wbd> CREATOR = new fkd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wbd(JSONObject jSONObject) {
        this(r0, jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof wbd)) {
            wbd wbdVar = (wbd) obj;
            if (o9f.a(this.b, wbdVar.b) && this.c == wbdVar.c && this.d == wbdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder n = xu2.n("Image ", this.c, "x", this.d, " ");
        n.append(uri);
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 2, this.b, i);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }

    public wbd(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            vi6.i("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            vi6.i("width and height must not be negative");
            throw null;
        }
    }

    public wbd(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
