// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y50 extends b60 {
    public static final Parcelable.Creator<y50> CREATOR = new yse((byte) 12);
    public final xle a;
    public final xle b;
    public final xle c;
    public final xle d;
    public final xle e;

    public y50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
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
            rkc.f("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y50)) {
            return false;
        }
        y50 y50Var = (y50) obj;
        return p1f.a(this.a, y50Var.a) && p1f.a(this.b, y50Var.b) && p1f.a(this.c, y50Var.c) && p1f.a(this.d, y50Var.d) && p1f.a(this.e, y50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        cie cieVar = tie.d;
        byte[] p = this.a.p();
        ys9Var.B(cieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(cieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(cieVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        ys9Var.B(cieVar.c(p4.length, p4), "signature");
        xle xleVar = this.e;
        byte[] p5 = xleVar == null ? null : xleVar.p();
        if (p5 != null) {
            ys9Var.B(cieVar.c(p5.length, p5), "userHandle");
        }
        return ys9Var.toString();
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
