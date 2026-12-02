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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class y50 extends a60 {
    public static final Parcelable.Creator<y50> CREATOR = new zse((byte) 18);
    public final yle a;
    public final yle b;
    public final yle c;
    public final String[] d;

    public y50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        v2f.h(bArr);
        yle o = yle.o(bArr.length, bArr);
        v2f.h(bArr2);
        yle o2 = yle.o(bArr2.length, bArr2);
        v2f.h(bArr3);
        yle o3 = yle.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        v2f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #8 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        are areVar;
        byte[] bArr;
        String[] strArr = this.d;
        yle yleVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", lzd.b(this.b.p()));
            jSONObject.put("attestationObject", lzd.b(yleVar.p()));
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
                        are areVar2 = (are) ((lqe) are.d(yleVar.p()).b(lqe.class)).b.get(new pqe("authData"));
                        if (areVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (qqe e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        yle yleVar2 = ((lpe) areVar2.b(lpe.class)).a;
                        byte[] bArr2 = yleVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, yleVar2.k()).asReadOnlyBuffer();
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
                                    int n = yle.n(position, bArr2.length, yleVar2.k());
                                    pre preVar = new pre((n == 0 ? yle.c : new hle(bArr2, position, n)).m());
                                    try {
                                        are a = ydf.a(preVar);
                                        try {
                                            preVar.close();
                                        } catch (IOException unused) {
                                        }
                                        xud xudVar = ((lqe) a.b(lqe.class)).b;
                                        are areVar3 = (are) xudVar.get(new cqe(3L));
                                        are areVar4 = (are) xudVar.get(new cqe(1L));
                                        if (areVar3 == null || areVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((cqe) areVar3.b(cqe.class)).a;
                                            long j2 = ((cqe) areVar4.b(cqe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", lzd.b(yleVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (areVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((cqe) areVar.b(cqe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    are areVar5 = (are) xudVar.get(new cqe(-2L));
                                                    are areVar6 = (are) xudVar.get(new cqe(-3L));
                                                    if (areVar5 == null || areVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    yle yleVar3 = ((lpe) areVar5.b(lpe.class)).a;
                                                    yle yleVar4 = ((lpe) areVar6.b(lpe.class)).a;
                                                    if (yleVar3.b.length != 32 || yleVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = sdf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), yleVar3.p(), yleVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    are areVar7 = (are) xudVar.get(new cqe(-2L));
                                                    if (areVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    yle yleVar5 = ((lpe) areVar7.b(lpe.class)).a;
                                                    if (yleVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = sdf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), yleVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", lzd.b(yleVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (qqe e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            areVar = (are) xudVar.get(new cqe(-1L));
                                        } catch (qqe e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                preVar.close();
                                            } catch (qqe e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (xpe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (qqe e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (xpe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (qqe e10) {
                        e = e10;
                    }
                } catch (qqe e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (xpe e12) {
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
        if (!(obj instanceof y50)) {
            return false;
        }
        y50 y50Var = (y50) obj;
        return q1f.a(this.a, y50Var.a) && q1f.a(this.b, y50Var.b) && q1f.a(this.c, y50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        die dieVar = uie.d;
        byte[] p = this.a.p();
        ys9Var.B(dieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(dieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(dieVar.c(p3.length, p3), "attestationObject");
        ys9Var.B(Arrays.toString(this.d), "transports");
        return ys9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a.p());
        w4f.c(parcel, 3, this.b.p());
        w4f.c(parcel, 4, this.c.p());
        w4f.m(parcel, 5, this.d);
        w4f.s(parcel, r);
    }
}
