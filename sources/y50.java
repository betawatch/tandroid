// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y50 extends b60 {
    public static final Parcelable.Creator<y50> CREATOR = new oue((byte) 12);
    public final mne a;
    public final mne b;
    public final mne c;
    public final mne d;
    public final mne e;

    public y50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        n4f.h(bArr);
        mne o = mne.o(bArr.length, bArr);
        n4f.h(bArr2);
        mne o2 = mne.o(bArr2.length, bArr2);
        n4f.h(bArr3);
        mne o3 = mne.o(bArr3.length, bArr3);
        n4f.h(bArr4);
        mne o4 = mne.o(bArr4.length, bArr4);
        mne o5 = bArr5 == null ? null : mne.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", a1e.b(this.b.p()));
            jSONObject.put("authenticatorData", a1e.b(this.c.p()));
            jSONObject.put("signature", a1e.b(this.d.p()));
            mne mneVar = this.e;
            if (mneVar != null) {
                jSONObject.put("userHandle", a1e.b(mneVar == null ? null : mneVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            ucc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y50)) {
            return false;
        }
        y50 y50Var = (y50) obj;
        return k3f.a(this.a, y50Var.a) && k3f.a(this.b, y50Var.b) && k3f.a(this.c, y50Var.c) && k3f.a(this.d, y50Var.d) && k3f.a(this.e, y50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        du9 du9Var = new du9(getClass().getSimpleName(), (byte) 26);
        rje rjeVar = ike.d;
        byte[] p = this.a.p();
        du9Var.B(rjeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        du9Var.B(rjeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        du9Var.B(rjeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        du9Var.B(rjeVar.c(p4.length, p4), "signature");
        mne mneVar = this.e;
        byte[] p5 = mneVar == null ? null : mneVar.p();
        if (p5 != null) {
            du9Var.B(rjeVar.c(p5.length, p5), "userHandle");
        }
        return du9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 2, this.a.p());
        q6f.c(parcel, 3, this.b.p());
        q6f.c(parcel, 4, this.c.p());
        q6f.c(parcel, 5, this.d.p());
        mne mneVar = this.e;
        q6f.c(parcel, 6, mneVar == null ? null : mneVar.p());
        q6f.s(parcel, r);
    }
}
