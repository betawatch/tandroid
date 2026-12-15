// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z69 extends c4 {
    public static final Parcelable.Creator<z69> CREATOR = new okd(24);
    public final String a;
    public final String b;
    public final iqe c;
    public final k60 d;
    public final j60 e;
    public final l60 f;
    public final h60 h;
    public final String n;

    public z69(String str, String str2, byte[] bArr, k60 k60Var, j60 j60Var, l60 l60Var, h60 h60Var, String str3) {
        iqe o = bArr == null ? null : iqe.o(bArr.length, bArr);
        boolean z = false;
        l7f.a("Must provide a response object.", (k60Var != null && j60Var == null && l60Var == null) || (k60Var == null && j60Var != null && l60Var == null) || (k60Var == null && j60Var == null && l60Var != null));
        if (l60Var != null || (str != null && o != null)) {
            z = true;
        }
        l7f.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = k60Var;
        this.e = j60Var;
        this.f = l60Var;
        this.h = h60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z69)) {
            return false;
        }
        z69 z69Var = (z69) obj;
        return j6f.a(this.a, z69Var.a) && j6f.a(this.b, z69Var.b) && j6f.a(this.c, z69Var.c) && j6f.a(this.d, z69Var.d) && j6f.a(this.e, z69Var.e) && j6f.a(this.f, z69Var.f) && j6f.a(this.h, z69Var.h) && j6f.a(this.n, z69Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        iqe iqeVar = this.c;
        String b = u3e.b(iqeVar == null ? null : iqeVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = l4c.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        e37.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        e37.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        fye.a.e();
        throw null;
    }
}
