// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class z50 extends b60 {
    public static final Parcelable.Creator<z50> CREATOR = new yse((byte) 18);
    public final xle a;
    public final xle b;
    public final xle c;
    public final String[] d;

    public z50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        u2f.h(bArr);
        xle o = xle.o(bArr.length, bArr);
        u2f.h(bArr2);
        xle o2 = xle.o(bArr2.length, bArr2);
        u2f.h(bArr3);
        xle o3 = xle.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        u2f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        zqe zqeVar;
        byte[] bArr;
        String[] strArr = this.d;
        xle xleVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", kzd.b(this.b.p()));
            jSONObject.put("attestationObject", kzd.b(xleVar.p()));
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            try {
                jSONObject.put("transports", jSONArray);
                try {
                    try {
                        zqe zqeVar2 = (zqe) ((kqe) zqe.d(xleVar.p()).b(kqe.class)).b.get(new oqe("authData"));
                        if (zqeVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (pqe e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        xle xleVar2 = ((kpe) zqeVar2.b(kpe.class)).a;
                        byte[] bArr2 = xleVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, xleVar2.k()).asReadOnlyBuffer();
                        try {
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 32);
                            if ((asReadOnlyBuffer.get() & 64) == 0) {
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    throw new IllegalArgumentException("ill-formed authenticator data", e);
                                }
                            }
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 4);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 16);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + asReadOnlyBuffer.getShort());
                            try {
                                try {
                                    int position = asReadOnlyBuffer.position();
                                    int n = xle.n(position, bArr2.length, xleVar2.k());
                                    ore oreVar = new ore((n == 0 ? xle.c : new gle(bArr2, position, n)).m());
                                    try {
                                        zqe a = xdf.a(oreVar);
                                        try {
                                            oreVar.close();
                                        } catch (IOException unused) {
                                        }
                                        wud wudVar = ((kqe) a.b(kqe.class)).b;
                                        zqe zqeVar3 = (zqe) wudVar.get(new bqe(3L));
                                        zqe zqeVar4 = (zqe) wudVar.get(new bqe(1L));
                                        if (zqeVar3 == null || zqeVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((bqe) zqeVar3.b(bqe.class)).a;
                                            long j2 = ((bqe) zqeVar4.b(bqe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", kzd.b(xleVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (zqeVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((bqe) zqeVar.b(bqe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    zqe zqeVar5 = (zqe) wudVar.get(new bqe(-2L));
                                                    zqe zqeVar6 = (zqe) wudVar.get(new bqe(-3L));
                                                    if (zqeVar5 == null || zqeVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    xle xleVar3 = ((kpe) zqeVar5.b(kpe.class)).a;
                                                    xle xleVar4 = ((kpe) zqeVar6.b(kpe.class)).a;
                                                    if (xleVar3.b.length != 32 || xleVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rdf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), xleVar3.p(), xleVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    zqe zqeVar7 = (zqe) wudVar.get(new bqe(-2L));
                                                    if (zqeVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    xle xleVar5 = ((kpe) zqeVar7.b(kpe.class)).a;
                                                    if (xleVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rdf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), xleVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", kzd.b(xleVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (pqe e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            zqeVar = (zqe) wudVar.get(new bqe(-1L));
                                        } catch (pqe e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                oreVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (wpe e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (pqe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (wpe e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (pqe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (pqe e10) {
                        e = e10;
                    }
                } catch (pqe e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (wpe e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                rkc.f("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z50)) {
            return false;
        }
        z50 z50Var = (z50) obj;
        return p1f.a(this.a, z50Var.a) && p1f.a(this.b, z50Var.b) && p1f.a(this.c, z50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        cie cieVar = tie.d;
        byte[] p = this.a.p();
        ys9Var.B(cieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(cieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(cieVar.c(p3.length, p3), "attestationObject");
        ys9Var.B(Arrays.toString(this.d), "transports");
        return ys9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 2, this.a.p());
        v4f.c(parcel, 3, this.b.p());
        v4f.c(parcel, 4, this.c.p());
        v4f.m(parcel, 5, this.d);
        v4f.s(parcel, r);
    }
}
