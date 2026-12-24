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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v70 extends x70 {
    public static final Parcelable.Creator<v70> CREATOR = new faf((byte) 18);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final String[] d;

    public v70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        zkf.h(bArr);
        e3f o = e3f.o(bArr.length, bArr);
        zkf.h(bArr2);
        e3f o2 = e3f.o(bArr2.length, bArr2);
        zkf.h(bArr3);
        e3f o3 = e3f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        zkf.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:143:0x028e, B:144:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        g8f g8fVar;
        byte[] bArr;
        String[] strArr = this.d;
        e3f e3fVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ehe.b(this.b.p()));
            jSONObject.put("attestationObject", ehe.b(e3fVar.p()));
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
                        g8f g8fVar2 = (g8f) ((r7f) g8f.d(e3fVar.p()).b(r7f.class)).b.get(new v7f("authData"));
                        if (g8fVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (w7f e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        e3f e3fVar2 = ((r6f) g8fVar2.b(r6f.class)).a;
                        byte[] bArr2 = e3fVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, e3fVar2.k()).asReadOnlyBuffer();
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
                                    int n = e3f.n(position, bArr2.length, e3fVar2.k());
                                    v8f v8fVar = new v8f((n == 0 ? e3f.c : new n2f(bArr2, position, n)).m());
                                    try {
                                        g8f a = uwf.a(v8fVar);
                                        try {
                                            v8fVar.close();
                                        } catch (IOException unused) {
                                        }
                                        ece eceVar = ((r7f) a.b(r7f.class)).b;
                                        g8f g8fVar3 = (g8f) eceVar.get(new i7f(3L));
                                        g8f g8fVar4 = (g8f) eceVar.get(new i7f(1L));
                                        if (g8fVar3 == null || g8fVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((i7f) g8fVar3.b(i7f.class)).a;
                                            long j2 = ((i7f) g8fVar4.b(i7f.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", ehe.b(e3fVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (g8fVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((i7f) g8fVar.b(i7f.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    g8f g8fVar5 = (g8f) eceVar.get(new i7f(-2L));
                                                    g8f g8fVar6 = (g8f) eceVar.get(new i7f(-3L));
                                                    if (g8fVar5 == null || g8fVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    e3f e3fVar3 = ((r6f) g8fVar5.b(r6f.class)).a;
                                                    e3f e3fVar4 = ((r6f) g8fVar6.b(r6f.class)).a;
                                                    if (e3fVar3.b.length != 32 || e3fVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = ewf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), e3fVar3.p(), e3fVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    g8f g8fVar7 = (g8f) eceVar.get(new i7f(-2L));
                                                    if (g8fVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    e3f e3fVar5 = ((r6f) g8fVar7.b(r6f.class)).a;
                                                    if (e3fVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = ewf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), e3fVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", ehe.b(e3fVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (w7f e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            g8fVar = (g8f) eceVar.get(new i7f(-1L));
                                        } catch (w7f e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                v8fVar.close();
                                            } catch (w7f e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (d7f e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (d7f e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (w7f e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (w7f e10) {
                        e = e10;
                    }
                } catch (d7f e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (w7f e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                w5c.i("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return tjf.a(this.a, v70Var.a) && tjf.a(this.b, v70Var.b) && tjf.a(this.c, v70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        g5e g5eVar = new g5e(getClass().getSimpleName(), (byte) 2);
        jze jzeVar = a0f.d;
        byte[] p = this.a.p();
        g5eVar.b(jzeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        g5eVar.b(jzeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        g5eVar.b(jzeVar.c(p3.length, p3), "attestationObject");
        g5eVar.b(Arrays.toString(this.d), "transports");
        return g5eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a.p());
        umf.c(parcel, 3, this.b.p());
        umf.c(parcel, 4, this.c.p());
        umf.m(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
