// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x50 extends a60 {
    public static final Parcelable.Creator<x50> CREATOR = new yse((byte) 12);
    public final xle a;
    public final xle b;
    public final xle c;
    public final xle d;
    public final xle e;

    public x50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        u2f.h(bArr);
        xle o = xle.o(bArr.length, bArr);
        u2f.h(bArr2);
        xle o2 = xle.o(bArr2.length, bArr2);
        u2f.h(bArr3);
        xle o3 = xle.o(bArr3.length, bArr3);
        u2f.h(bArr4);
        xle o4 = xle.o(bArr4.length, bArr4);
        xle o5 = bArr5 == null ? null : xle.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", kzd.b(this.b.p()));
            jSONObject.put("authenticatorData", kzd.b(this.c.p()));
            jSONObject.put("signature", kzd.b(this.d.p()));
            xle xleVar = this.e;
            if (xleVar != null) {
                jSONObject.put("userHandle", kzd.b(xleVar == null ? null : xleVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            qkc.f("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x50)) {
            return false;
        }
        x50 x50Var = (x50) obj;
        return p1f.a(this.a, x50Var.a) && p1f.a(this.b, x50Var.b) && p1f.a(this.c, x50Var.c) && p1f.a(this.d, x50Var.d) && p1f.a(this.e, x50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        xs9 xs9Var = new xs9(getClass().getSimpleName(), (byte) 26);
        cie cieVar = tie.d;
        byte[] p = this.a.p();
        xs9Var.B(cieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        xs9Var.B(cieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        xs9Var.B(cieVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        xs9Var.B(cieVar.c(p4.length, p4), "signature");
        xle xleVar = this.e;
        byte[] p5 = xleVar == null ? null : xleVar.p();
        if (p5 != null) {
            xs9Var.B(cieVar.c(p5.length, p5), "userHandle");
        }
        return xs9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 2, this.a.p());
        v4f.c(parcel, 3, this.b.p());
        v4f.c(parcel, 4, this.c.p());
        v4f.c(parcel, 5, this.d.p());
        xle xleVar = this.e;
        v4f.c(parcel, 6, xleVar == null ? null : xleVar.p());
        v4f.s(parcel, r);
    }
}
