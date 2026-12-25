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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v70 extends x70 {
    public static final Parcelable.Creator<v70> CREATOR = new w8f((byte) 18);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final String[] d;

    public v70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        rjf.h(bArr);
        v1f o = v1f.o(bArr.length, bArr);
        rjf.h(bArr2);
        v1f o2 = v1f.o(bArr2.length, bArr2);
        rjf.h(bArr3);
        v1f o3 = v1f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        rjf.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #10 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        x6f x6fVar;
        byte[] bArr;
        String[] strArr = this.d;
        v1f v1fVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", zfe.b(this.b.p()));
            jSONObject.put("attestationObject", zfe.b(v1fVar.p()));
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
                        x6f x6fVar2 = (x6f) ((i6f) x6f.d(v1fVar.p()).b(i6f.class)).b.get(new m6f("authData"));
                        if (x6fVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (n6f e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        v1f v1fVar2 = ((i5f) x6fVar2.b(i5f.class)).a;
                        byte[] bArr2 = v1fVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, v1fVar2.k()).asReadOnlyBuffer();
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
                                    int n = v1f.n(position, bArr2.length, v1fVar2.k());
                                    m7f m7fVar = new m7f((n == 0 ? v1f.c : new e1f(bArr2, position, n)).m());
                                    try {
                                        x6f a = nvf.a(m7fVar);
                                        try {
                                            m7fVar.close();
                                        } catch (IOException unused) {
                                        }
                                        wae waeVar = ((i6f) a.b(i6f.class)).b;
                                        x6f x6fVar3 = (x6f) waeVar.get(new z5f(3L));
                                        x6f x6fVar4 = (x6f) waeVar.get(new z5f(1L));
                                        if (x6fVar3 == null || x6fVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((z5f) x6fVar3.b(z5f.class)).a;
                                            j2 = ((z5f) x6fVar4.b(z5f.class)).a;
                                        } catch (n6f e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", zfe.b(v1fVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (x6fVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((z5f) x6fVar.b(z5f.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                x6f x6fVar5 = (x6f) waeVar.get(new z5f(-2L));
                                                x6f x6fVar6 = (x6f) waeVar.get(new z5f(-3L));
                                                if (x6fVar5 == null || x6fVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                v1f v1fVar3 = ((i5f) x6fVar5.b(i5f.class)).a;
                                                v1f v1fVar4 = ((i5f) x6fVar6.b(i5f.class)).a;
                                                if (v1fVar3.b.length != 32 || v1fVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = xuf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), v1fVar3.p(), v1fVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                x6f x6fVar7 = (x6f) waeVar.get(new z5f(-2L));
                                                if (x6fVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                v1f v1fVar5 = ((i5f) x6fVar7.b(i5f.class)).a;
                                                if (v1fVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = xuf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), v1fVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", zfe.b(v1fVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (n6f e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        x6fVar = (x6f) waeVar.get(new z5f(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                m7fVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (u5f e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (n6f e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (n6f e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (u5f e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (n6f e10) {
                        e = e10;
                    }
                } catch (n6f e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (u5f e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                qac.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v70)) {
            return false;
        }
        v70 v70Var = (v70) obj;
        return lif.a(this.a, v70Var.a) && lif.a(this.b, v70Var.b) && lif.a(this.c, v70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        aye ayeVar = rye.d;
        byte[] p = this.a.p();
        x3eVar.b(ayeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        x3eVar.b(ayeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        x3eVar.b(ayeVar.c(p3.length, p3), "attestationObject");
        x3eVar.b(Arrays.toString(this.d), "transports");
        return x3eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a.p());
        nlf.c(parcel, 3, this.b.p());
        nlf.c(parcel, 4, this.c.p());
        nlf.m(parcel, 5, this.d);
        nlf.s(parcel, r);
    }
}
