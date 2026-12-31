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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y60 extends a70 {
    public static final Parcelable.Creator<y60> CREATOR = new avh((byte) 18);
    public final znh a;
    public final znh b;
    public final znh c;
    public final String[] d;

    public y60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        z6i.h(bArr);
        znh o = znh.o(bArr.length, bArr);
        z6i.h(bArr2);
        znh o2 = znh.o(bArr2.length, bArr2);
        z6i.h(bArr3);
        znh o3 = znh.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        z6i.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        bth bthVar;
        byte[] bArr;
        String[] strArr = this.d;
        znh znhVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", u2h.b(this.b.p()));
            jSONObject.put("attestationObject", u2h.b(znhVar.p()));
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
                        bth bthVar2 = (bth) ((msh) bth.d(znhVar.p()).b(msh.class)).b.get(new qsh("authData"));
                        if (bthVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (rsh e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        znh znhVar2 = ((mrh) bthVar2.b(mrh.class)).a;
                        byte[] bArr2 = znhVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, znhVar2.k()).asReadOnlyBuffer();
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
                                    int n = znh.n(position, bArr2.length, znhVar2.k());
                                    qth qthVar = new qth((n == 0 ? znh.c : new jnh(bArr2, position, n)).m());
                                    try {
                                        bth a = gli.a(qthVar);
                                        try {
                                            qthVar.close();
                                        } catch (IOException unused) {
                                        }
                                        bxg bxgVar = ((msh) a.b(msh.class)).b;
                                        bth bthVar3 = (bth) bxgVar.get(new dsh(3L));
                                        bth bthVar4 = (bth) bxgVar.get(new dsh(1L));
                                        if (bthVar3 == null || bthVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((dsh) bthVar3.b(dsh.class)).a;
                                            long j2 = ((dsh) bthVar4.b(dsh.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", u2h.b(znhVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (bthVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((dsh) bthVar.b(dsh.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    bth bthVar5 = (bth) bxgVar.get(new dsh(-2L));
                                                    bth bthVar6 = (bth) bxgVar.get(new dsh(-3L));
                                                    if (bthVar5 == null || bthVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    znh znhVar3 = ((mrh) bthVar5.b(mrh.class)).a;
                                                    znh znhVar4 = ((mrh) bthVar6.b(mrh.class)).a;
                                                    if (znhVar3.b.length != 32 || znhVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = yki.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), znhVar3.p(), znhVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    bth bthVar7 = (bth) bxgVar.get(new dsh(-2L));
                                                    if (bthVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    znh znhVar5 = ((mrh) bthVar7.b(mrh.class)).a;
                                                    if (znhVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = yki.a(Base64.decode("MCowBQYDK2VwAyEA", 0), znhVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", u2h.b(znhVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (rsh e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            bthVar = (bth) bxgVar.get(new dsh(-1L));
                                        } catch (rsh e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                qthVar.close();
                                            } catch (rsh e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (yrh e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (yrh e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (rsh e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (rsh e10) {
                        e = e10;
                    }
                } catch (rsh e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (yrh e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                v8f.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        return t5i.a(this.a, y60Var.a) && t5i.a(this.b, y60Var.b) && t5i.a(this.c, y60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        qqf qqfVar = new qqf(getClass().getSimpleName(), (byte) 12);
        fkh fkhVar = wkh.d;
        byte[] p = this.a.p();
        qqfVar.f(fkhVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        qqfVar.f(fkhVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        qqfVar.f(fkhVar.c(p3.length, p3), "attestationObject");
        qqfVar.f(Arrays.toString(this.d), "transports");
        return qqfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a.p());
        o8i.c(parcel, 3, this.b.p());
        o8i.c(parcel, 4, this.c.p());
        o8i.m(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
