// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w60 extends z60 {
    public static final Parcelable.Creator<w60> CREATOR = new tuh((byte) 12);
    public final tnh a;
    public final tnh b;
    public final tnh c;
    public final tnh d;
    public final tnh e;

    public w60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        c7i.h(bArr);
        tnh o = tnh.o(bArr.length, bArr);
        c7i.h(bArr2);
        tnh o2 = tnh.o(bArr2.length, bArr2);
        c7i.h(bArr3);
        tnh o3 = tnh.o(bArr3.length, bArr3);
        c7i.h(bArr4);
        tnh o4 = tnh.o(bArr4.length, bArr4);
        tnh o5 = bArr5 == null ? null : tnh.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", n2h.b(this.b.p()));
            jSONObject.put("authenticatorData", n2h.b(this.c.p()));
            jSONObject.put("signature", n2h.b(this.d.p()));
            tnh tnhVar = this.e;
            if (tnhVar != null) {
                jSONObject.put("userHandle", n2h.b(tnhVar == null ? null : tnhVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            o7f.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w60)) {
            return false;
        }
        w60 w60Var = (w60) obj;
        return y5i.a(this.a, w60Var.a) && y5i.a(this.b, w60Var.b) && y5i.a(this.c, w60Var.c) && y5i.a(this.d, w60Var.d) && y5i.a(this.e, w60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        mlf mlfVar = new mlf(getClass().getSimpleName(), (byte) 14);
        yjh yjhVar = pkh.d;
        byte[] p = this.a.p();
        mlfVar.h(yjhVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        mlfVar.h(yjhVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        mlfVar.h(yjhVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        mlfVar.h(yjhVar.c(p4.length, p4), "signature");
        tnh tnhVar = this.e;
        byte[] p5 = tnhVar == null ? null : tnhVar.p();
        if (p5 != null) {
            mlfVar.h(yjhVar.c(p5.length, p5), "userHandle");
        }
        return mlfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.c(parcel, 2, this.a.p());
        c9i.c(parcel, 3, this.b.p());
        c9i.c(parcel, 4, this.c.p());
        c9i.c(parcel, 5, this.d.p());
        tnh tnhVar = this.e;
        c9i.c(parcel, 6, tnhVar == null ? null : tnhVar.p());
        c9i.s(parcel, r);
    }
}
