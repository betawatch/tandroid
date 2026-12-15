// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x69 extends c4 {
    public static final Parcelable.Creator<x69> CREATOR = new dkd((byte) 23);
    public final a79 a;
    public final d79 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final n60 h;
    public final Integer n;
    public final b4c r;
    public final nz s;
    public final g60 w;
    public final String x;
    public final ResultReceiver y;

    public x69(a79 a79Var, d79 d79Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, n60 n60Var, Integer num, b4c b4cVar, String str, g60 g60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                x69 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        z6f.h(a79Var);
        this.a = a79Var;
        z6f.h(d79Var);
        this.b = d79Var;
        z6f.h(bArr);
        this.c = bArr;
        z6f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = n60Var;
        this.n = num;
        this.r = b4cVar;
        if (str != null) {
            try {
                this.s = nz.a(str);
            } catch (mz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = g60Var;
        this.x = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static x69 b(JSONObject jSONObject) {
        ArrayList arrayList;
        n60 n60Var;
        g60 g60Var;
        nz nzVar;
        int i;
        gnd gndVar;
        gnd b;
        esf esfVar;
        nuf nufVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        zsd zsdVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        a79 a79Var = new a79(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        d79 d79Var = new d79(jSONObject3.getString("name"), i3e.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = i3e.a(jSONObject.getString("challenge"));
        z6f.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                zsdVar = new htd(new z69(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                zsdVar = hqd.a;
            }
            if (zsdVar.b()) {
                arrayList3.add(zsdVar.a());
            }
        }
        Double valueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
        int i3 = 11;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList4 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArray4.length()) {
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i4);
                Parcelable.Creator<y69> creator = y69.CREATOR;
                String string = jSONObject5.getString(TeXSymbolParser.TYPE_ATTR);
                byte[] decode = Base64.decode(jSONObject5.getString(str3), i3);
                if (!jSONObject5.has("transports") || (jSONArray2 = jSONObject5.getJSONArray("transports")) == null) {
                    jSONArray = jSONArray4;
                    str = str3;
                    arrayList2 = null;
                } else {
                    HashSet hashSet = new HashSet(jSONArray2.length());
                    jSONArray = jSONArray4;
                    int i5 = 0;
                    while (i5 < jSONArray2.length()) {
                        String string2 = jSONArray2.getString(i5);
                        if (string2 == null || string2.isEmpty()) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            try {
                                hashSet.add(Transport.a(string2));
                            } catch (bfc unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new y69(string, decode, arrayList2));
                i4++;
                jSONArray4 = jSONArray;
                str3 = str;
                i3 = 11;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            n60Var = new n60(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            n60Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            oe4 oe4Var = jSONObject7.has("fidoAppIdExtension") ? new oe4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                oe4Var = new oe4(jSONObject7.getString("appid"));
            }
            oe4 oe4Var2 = oe4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = gnd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    gndVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        esfVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new rof(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        esfVar = new esf(arrayList5);
                    }
                    slc slcVar = !jSONObject7.has("userVerificationMethodExtension") ? new slc(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    cxf cxfVar = !jSONObject7.has("google_multiAssertionExtension") ? new cxf(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    xkd xkdVar = !jSONObject7.has("google_sessionIdExtension") ? new xkd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    jld jldVar = !jSONObject7.has("google_silentVerificationExtension") ? new jld(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        nufVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        nufVar = new nuf();
                    }
                    g60Var = new g60(oe4Var2, esfVar, slcVar, cxfVar, xkdVar, jldVar, nufVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new cmd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new a75(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, gndVar, !jSONObject7.has("txAuthSimple") ? new rpd(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = gnd.b(jSONObject7.getJSONObject("prf"), false);
            }
            gndVar = b;
            if (jSONObject7.has("cableAuthenticationExtension")) {
            }
            if (!jSONObject7.has("userVerificationMethodExtension")) {
            }
            if (!jSONObject7.has("google_multiAssertionExtension")) {
            }
            if (!jSONObject7.has("google_sessionIdExtension")) {
            }
            if (!jSONObject7.has("google_silentVerificationExtension")) {
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
            }
            g60Var = new g60(oe4Var2, esfVar, slcVar, cxfVar, xkdVar, jldVar, nufVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new cmd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new a75(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, gndVar, !jSONObject7.has("txAuthSimple") ? new rpd(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            g60Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                nzVar = nz.a(jSONObject.getString("attestation"));
            } catch (mz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                nzVar = nz.b;
            }
        } else {
            nzVar = null;
        }
        return new x69(a79Var, d79Var, a, arrayList3, valueOf, arrayList, n60Var, null, null, nzVar == null ? null : nzVar.a, g60Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x69)) {
            return false;
        }
        x69 x69Var = (x69) obj;
        ArrayList arrayList = x69Var.f;
        ArrayList arrayList2 = x69Var.d;
        if (!x5f.a(this.a, x69Var.a) || !x5f.a(this.b, x69Var.b) || !Arrays.equals(this.c, x69Var.c) || !x5f.a(this.e, x69Var.e)) {
            return false;
        }
        ArrayList arrayList3 = this.d;
        if (!arrayList3.containsAll(arrayList2) || !arrayList2.containsAll(arrayList3)) {
            return false;
        }
        ArrayList arrayList4 = this.f;
        if (arrayList4 == null) {
            if (arrayList != null) {
                return false;
            }
        } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
            return false;
        }
        return x5f.a(this.h, x69Var.h) && x5f.a(this.n, x69Var.n) && x5f.a(this.r, x69Var.r) && x5f.a(this.s, x69Var.s) && x5f.a(this.w, x69Var.w) && x5f.a(this.x, x69Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = i3e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = c4c.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        a37.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.k(parcel, 3, this.b, i);
        c9f.c(parcel, 4, this.c);
        c9f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            c9f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        c9f.p(parcel, 7, this.f);
        c9f.k(parcel, 8, this.h, i);
        c9f.i(parcel, 9, this.n);
        c9f.k(parcel, 10, this.r, i);
        nz nzVar = this.s;
        c9f.l(parcel, 11, nzVar == null ? null : nzVar.a);
        c9f.k(parcel, 12, this.w, i);
        c9f.l(parcel, 13, this.x);
        c9f.k(parcel, 14, this.y, i);
        c9f.s(parcel, r);
    }

    public x69(String str) {
        try {
            x69 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
