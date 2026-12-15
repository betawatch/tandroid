// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y69 extends c4 {
    public static final Parcelable.Creator<y69> CREATOR = new mkd(24);
    public final String a;
    public final String b;
    public final gqe c;
    public final k60 d;
    public final j60 e;
    public final l60 f;
    public final h60 h;
    public final String n;

    public y69(String str, String str2, byte[] bArr, k60 k60Var, j60 j60Var, l60 l60Var, h60 h60Var, String str3) {
        gqe o = bArr == null ? null : gqe.o(bArr.length, bArr);
        boolean z = false;
        j7f.a("Must provide a response object.", (k60Var != null && j60Var == null && l60Var == null) || (k60Var == null && j60Var != null && l60Var == null) || (k60Var == null && j60Var == null && l60Var != null));
        if (l60Var != null || (str != null && o != null)) {
            z = true;
        }
        j7f.a("Must provide id and rawId if not an error response.", z);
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
        if (!(obj instanceof y69)) {
            return false;
        }
        y69 y69Var = (y69) obj;
        return h6f.a(this.a, y69Var.a) && h6f.a(this.b, y69Var.b) && h6f.a(this.c, y69Var.c) && h6f.a(this.d, y69Var.d) && h6f.a(this.e, y69Var.e) && h6f.a(this.f, y69Var.f) && h6f.a(this.h, y69Var.h) && h6f.a(this.n, y69Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        gqe gqeVar = this.c;
        String b = s3e.b(gqeVar == null ? null : gqeVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = j4c.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        d37.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        d37.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        dye.a.e();
        throw null;
    }
}
