// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class x50 extends a60 {
    public static final Parcelable.Creator<x50> CREATOR = new zse((byte) 12);
    public final yle a;
    public final yle b;
    public final yle c;
    public final yle d;
    public final yle e;

    public x50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        v2f.h(bArr);
        yle o = yle.o(bArr.length, bArr);
        v2f.h(bArr2);
        yle o2 = yle.o(bArr2.length, bArr2);
        v2f.h(bArr3);
        yle o3 = yle.o(bArr3.length, bArr3);
        v2f.h(bArr4);
        yle o4 = yle.o(bArr4.length, bArr4);
        yle o5 = bArr5 == null ? null : yle.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", lzd.b(this.b.p()));
            jSONObject.put("authenticatorData", lzd.b(this.c.p()));
            jSONObject.put("signature", lzd.b(this.d.p()));
            yle yleVar = this.e;
            if (yleVar != null) {
                jSONObject.put("userHandle", lzd.b(yleVar == null ? null : yleVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            rkc.f("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x50)) {
            return false;
        }
        x50 x50Var = (x50) obj;
        return q1f.a(this.a, x50Var.a) && q1f.a(this.b, x50Var.b) && q1f.a(this.c, x50Var.c) && q1f.a(this.d, x50Var.d) && q1f.a(this.e, x50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        die dieVar = uie.d;
        byte[] p = this.a.p();
        ys9Var.B(dieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(dieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(dieVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        ys9Var.B(dieVar.c(p4.length, p4), "signature");
        yle yleVar = this.e;
        byte[] p5 = yleVar == null ? null : yleVar.p();
        if (p5 != null) {
            ys9Var.B(dieVar.c(p5.length, p5), "userHandle");
        }
        return ys9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a.p());
        w4f.c(parcel, 3, this.b.p());
        w4f.c(parcel, 4, this.c.p());
        w4f.c(parcel, 5, this.d.p());
        yle yleVar = this.e;
        w4f.c(parcel, 6, yleVar == null ? null : yleVar.p());
        w4f.s(parcel, r);
    }
}
