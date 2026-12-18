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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v60 extends x60 {
    public static final Parcelable.Creator<v60> CREATOR = new s7f((byte) 18);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final String[] d;

    public v60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        mif.h(bArr);
        q0f o = q0f.o(bArr.length, bArr);
        mif.h(bArr2);
        q0f o2 = q0f.o(bArr2.length, bArr2);
        mif.h(bArr3);
        q0f o3 = q0f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        mif.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        t5f t5fVar;
        byte[] bArr;
        String[] strArr = this.d;
        q0f q0fVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", oee.b(this.b.p()));
            jSONObject.put("attestationObject", oee.b(q0fVar.p()));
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
                        t5f t5fVar2 = (t5f) ((e5f) t5f.d(q0fVar.p()).b(e5f.class)).b.get(new i5f("authData"));
                        if (t5fVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (j5f e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        q0f q0fVar2 = ((e4f) t5fVar2.b(e4f.class)).a;
                        byte[] bArr2 = q0fVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, q0fVar2.k()).asReadOnlyBuffer();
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
                                    int n = q0f.n(position, bArr2.length, q0fVar2.k());
                                    i6f i6fVar = new i6f((n == 0 ? q0f.c : new zze(bArr2, position, n)).m());
                                    try {
                                        t5f a = huf.a(i6fVar);
                                        try {
                                            i6fVar.close();
                                        } catch (IOException unused) {
                                        }
                                        p9e p9eVar = ((e5f) a.b(e5f.class)).b;
                                        t5f t5fVar3 = (t5f) p9eVar.get(new v4f(3L));
                                        t5f t5fVar4 = (t5f) p9eVar.get(new v4f(1L));
                                        if (t5fVar3 == null || t5fVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((v4f) t5fVar3.b(v4f.class)).a;
                                            long j2 = ((v4f) t5fVar4.b(v4f.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", oee.b(q0fVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (t5fVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((v4f) t5fVar.b(v4f.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    t5f t5fVar5 = (t5f) p9eVar.get(new v4f(-2L));
                                                    t5f t5fVar6 = (t5f) p9eVar.get(new v4f(-3L));
                                                    if (t5fVar5 == null || t5fVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    q0f q0fVar3 = ((e4f) t5fVar5.b(e4f.class)).a;
                                                    q0f q0fVar4 = ((e4f) t5fVar6.b(e4f.class)).a;
                                                    if (q0fVar3.b.length != 32 || q0fVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rtf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), q0fVar3.p(), q0fVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    t5f t5fVar7 = (t5f) p9eVar.get(new v4f(-2L));
                                                    if (t5fVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    q0f q0fVar5 = ((e4f) t5fVar7.b(e4f.class)).a;
                                                    if (q0fVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rtf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), q0fVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", oee.b(q0fVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (j5f e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            t5fVar = (t5f) p9eVar.get(new v4f(-1L));
                                        } catch (j5f e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                i6fVar.close();
                                            } catch (j5f e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (q4f e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (j5f e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (q4f e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (j5f e10) {
                        e = e10;
                    }
                } catch (j5f e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (q4f e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                nhc.k("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v60)) {
            return false;
        }
        v60 v60Var = (v60) obj;
        return ghf.a(this.a, v60Var.a) && ghf.a(this.b, v60Var.b) && ghf.a(this.c, v60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        r2e r2eVar = new r2e(getClass().getSimpleName(), (byte) 2);
        vwe vweVar = mxe.d;
        byte[] p = this.a.p();
        r2eVar.b(vweVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        r2eVar.b(vweVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        r2eVar.b(vweVar.c(p3.length, p3), "attestationObject");
        r2eVar.b(Arrays.toString(this.d), "transports");
        return r2eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a.p());
        hkf.c(parcel, 3, this.b.p());
        hkf.c(parcel, 4, this.c.p());
        hkf.m(parcel, 5, this.d);
        hkf.s(parcel, r);
    }
}
