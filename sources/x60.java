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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x60 extends z60 {
    public static final Parcelable.Creator<x60> CREATOR = new tuh((byte) 18);
    public final tnh a;
    public final tnh b;
    public final tnh c;
    public final String[] d;

    public x60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        c7i.h(bArr);
        tnh o = tnh.o(bArr.length, bArr);
        c7i.h(bArr2);
        tnh o2 = tnh.o(bArr2.length, bArr2);
        c7i.h(bArr3);
        tnh o3 = tnh.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        c7i.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        ush ushVar;
        byte[] bArr;
        String[] strArr = this.d;
        tnh tnhVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", n2h.b(this.b.p()));
            jSONObject.put("attestationObject", n2h.b(tnhVar.p()));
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
                        ush ushVar2 = (ush) ((fsh) ush.d(tnhVar.p()).b(fsh.class)).b.get(new jsh("authData"));
                        if (ushVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (ksh e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        tnh tnhVar2 = ((frh) ushVar2.b(frh.class)).a;
                        byte[] bArr2 = tnhVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, tnhVar2.k()).asReadOnlyBuffer();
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
                                    int n = tnh.n(position, bArr2.length, tnhVar2.k());
                                    jth jthVar = new jth((n == 0 ? tnh.c : new cnh(bArr2, position, n)).m());
                                    try {
                                        ush a = omi.a(jthVar);
                                        try {
                                            jthVar.close();
                                        } catch (IOException unused) {
                                        }
                                        uwg uwgVar = ((fsh) a.b(fsh.class)).b;
                                        ush ushVar3 = (ush) uwgVar.get(new wrh(3L));
                                        ush ushVar4 = (ush) uwgVar.get(new wrh(1L));
                                        if (ushVar3 == null || ushVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((wrh) ushVar3.b(wrh.class)).a;
                                            j2 = ((wrh) ushVar4.b(wrh.class)).a;
                                        } catch (ksh e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", n2h.b(tnhVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (ushVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((wrh) ushVar.b(wrh.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                ush ushVar5 = (ush) uwgVar.get(new wrh(-2L));
                                                ush ushVar6 = (ush) uwgVar.get(new wrh(-3L));
                                                if (ushVar5 == null || ushVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                tnh tnhVar3 = ((frh) ushVar5.b(frh.class)).a;
                                                tnh tnhVar4 = ((frh) ushVar6.b(frh.class)).a;
                                                if (tnhVar3.b.length != 32 || tnhVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = wli.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), tnhVar3.p(), tnhVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                ush ushVar7 = (ush) uwgVar.get(new wrh(-2L));
                                                if (ushVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                tnh tnhVar5 = ((frh) ushVar7.b(frh.class)).a;
                                                if (tnhVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = wli.a(Base64.decode("MCowBQYDK2VwAyEA", 0), tnhVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", n2h.b(tnhVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (ksh e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        ushVar = (ush) uwgVar.get(new wrh(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                jthVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (rrh e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (ksh e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (ksh e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (rrh e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (ksh e10) {
                        e = e10;
                    }
                } catch (ksh e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (rrh e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                o7f.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x60)) {
            return false;
        }
        x60 x60Var = (x60) obj;
        return y5i.a(this.a, x60Var.a) && y5i.a(this.b, x60Var.b) && y5i.a(this.c, x60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        mlf mlfVar = new mlf(getClass().getSimpleName(), (byte) 14);
        yjh yjhVar = pkh.d;
        byte[] p = this.a.p();
        mlfVar.h(yjhVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        mlfVar.h(yjhVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        mlfVar.h(yjhVar.c(p3.length, p3), "attestationObject");
        mlfVar.h(Arrays.toString(this.d), "transports");
        return mlfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.c(parcel, 2, this.a.p());
        c9i.c(parcel, 3, this.b.p());
        c9i.c(parcel, 4, this.c.p());
        c9i.m(parcel, 5, this.d);
        c9i.s(parcel, r);
    }
}
