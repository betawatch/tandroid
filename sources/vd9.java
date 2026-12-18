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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vd9 extends c4 {
    public static final Parcelable.Creator<vd9> CREATOR = new evd((byte) 23);
    public final yd9 a;
    public final be9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final y60 h;
    public final Integer n;
    public final ucc r;
    public final sz s;
    public final r60 w;
    public final String x;
    public final ResultReceiver y;

    public vd9(yd9 yd9Var, be9 be9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, y60 y60Var, Integer num, ucc uccVar, String str, r60 r60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                vd9 b = b(new JSONObject(str2));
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
        mif.h(yd9Var);
        this.a = yd9Var;
        mif.h(be9Var);
        this.b = be9Var;
        mif.h(bArr);
        this.c = bArr;
        mif.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = y60Var;
        this.n = num;
        this.r = uccVar;
        if (str != null) {
            try {
                this.s = sz.a(str);
            } catch (rz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = r60Var;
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
    public static vd9 b(JSONObject jSONObject) {
        ArrayList arrayList;
        y60 y60Var;
        r60 r60Var;
        sz szVar;
        int i;
        dyd dydVar;
        dyd b;
        y2g y2gVar;
        h5g h5gVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        t3e t3eVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        yd9 yd9Var = new yd9(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        be9 be9Var = new be9(jSONObject3.getString("name"), oee.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = oee.a(jSONObject.getString("challenge"));
        mif.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                t3eVar = new b4e(new xd9(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                t3eVar = d1e.a;
            }
            if (t3eVar.b()) {
                arrayList3.add(t3eVar.a());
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
                Parcelable.Creator<wd9> creator = wd9.CREATOR;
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
                            } catch (coc unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new wd9(string, decode, arrayList2));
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
            y60Var = new y60(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            y60Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            ei4 ei4Var = jSONObject7.has("fidoAppIdExtension") ? new ei4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                ei4Var = new ei4(jSONObject7.getString("appid"));
            }
            ei4 ei4Var2 = ei4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = dyd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    dydVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        y2gVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new mzf(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        y2gVar = new y2g(arrayList5);
                    }
                    uuc uucVar = !jSONObject7.has("userVerificationMethodExtension") ? new uuc(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    w7g w7gVar = !jSONObject7.has("google_multiAssertionExtension") ? new w7g(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    xvd xvdVar = !jSONObject7.has("google_sessionIdExtension") ? new xvd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    iwd iwdVar = !jSONObject7.has("google_silentVerificationExtension") ? new iwd(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        h5gVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        h5gVar = new h5g();
                    }
                    r60Var = new r60(ei4Var2, y2gVar, uucVar, w7gVar, xvdVar, iwdVar, h5gVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new zwd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new tb5(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, dydVar, !jSONObject7.has("txAuthSimple") ? new n0e(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = dyd.b(jSONObject7.getJSONObject("prf"), false);
            }
            dydVar = b;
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
            r60Var = new r60(ei4Var2, y2gVar, uucVar, w7gVar, xvdVar, iwdVar, h5gVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new zwd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new tb5(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, dydVar, !jSONObject7.has("txAuthSimple") ? new n0e(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            r60Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                szVar = sz.a(jSONObject.getString("attestation"));
            } catch (rz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                szVar = sz.b;
            }
        } else {
            szVar = null;
        }
        return new vd9(yd9Var, be9Var, a, arrayList3, valueOf, arrayList, y60Var, null, null, szVar == null ? null : szVar.a, r60Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vd9)) {
            return false;
        }
        vd9 vd9Var = (vd9) obj;
        ArrayList arrayList = vd9Var.f;
        ArrayList arrayList2 = vd9Var.d;
        if (!ghf.a(this.a, vd9Var.a) || !ghf.a(this.b, vd9Var.b) || !Arrays.equals(this.c, vd9Var.c) || !ghf.a(this.e, vd9Var.e)) {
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
        return ghf.a(this.h, vd9Var.h) && ghf.a(this.n, vd9Var.n) && ghf.a(this.r, vd9Var.r) && ghf.a(this.s, vd9Var.s) && ghf.a(this.w, vd9Var.w) && ghf.a(this.x, vd9Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = oee.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder j = cyb.j("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ny6.v(j, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        j.append(this.e);
        j.append(", \n excludeList=");
        j.append(valueOf4);
        j.append(", \n authenticatorSelection=");
        j.append(valueOf5);
        j.append(", \n requestId=");
        j.append(this.n);
        j.append(", \n tokenBinding=");
        j.append(valueOf6);
        j.append(", \n attestationConveyancePreference=");
        j.append(valueOf7);
        j.append(", \n authenticationExtensions=");
        j.append(valueOf8);
        j.append("}");
        return j.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.k(parcel, 3, this.b, i);
        hkf.c(parcel, 4, this.c);
        hkf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            hkf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        hkf.p(parcel, 7, this.f);
        hkf.k(parcel, 8, this.h, i);
        hkf.i(parcel, 9, this.n);
        hkf.k(parcel, 10, this.r, i);
        sz szVar = this.s;
        hkf.l(parcel, 11, szVar == null ? null : szVar.a);
        hkf.k(parcel, 12, this.w, i);
        hkf.l(parcel, 13, this.x);
        hkf.k(parcel, 14, this.y, i);
        hkf.s(parcel, r);
    }

    public vd9(String str) {
        try {
            vd9 b = b(new JSONObject(str));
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
