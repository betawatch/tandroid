// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z88 extends d6 {
    public final /* synthetic */ o98 a;

    public z88(o98 o98Var) {
        this.a = o98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020d  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject;
        HashMap hashMap;
        HashMap hashMap2;
        String str;
        int i5;
        String obj;
        o98 o98Var = this.a;
        int i6 = o98Var.b;
        if (i == -1) {
            if (o98Var.P0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                o98Var.O0(false);
            }
            o98Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (o98Var.getParentActivity() != null) {
                dd6 dd6Var = new dd6(o98Var.getParentActivity(), null);
                String M0 = fi6.M0(2131747201, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pj(this, fi6.M0(2131747199, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                dd6Var.setText(spannableStringBuilder);
                dd6Var.setTextSize(1, 16.0f);
                xyb.G(dd6Var, vxb.e5, null);
                xyb.C(dd6Var, vxb.f5, null);
                dd6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                dd6Var.setMovementMethod(new xl((byte) 0));
                xyb.X(dd6Var, vxb.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
                alertDialog$Builder.n(dd6Var);
                String M02 = fi6.M0(2131747200, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                alertDialog$Builder.g(fi6.M0(2131752000, null), null);
                o98Var.showDialog(deVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                o98Var.F1(false);
                return;
            }
            if (i6 == 7) {
                o98Var.K1[o98Var.J1].h(null);
                return;
            }
            e38 e38Var = new e38(this, (byte) 6);
            vt4 vt4Var = new vt4(this, e38Var, false, (byte) 15);
            if (i6 == 4) {
                if (o98Var.f) {
                    obj = o98Var.e1;
                } else if (o98Var.R0()) {
                    return;
                } else {
                    obj = o98Var.Z[0].getText().toString();
                }
                o98Var.C1.c(o98Var.F, obj, null, null, null, null, null, null, null, null, e38Var, vt4Var);
            } else if (i6 == 3) {
                if (o98Var.f) {
                    i5 = ((e) o98Var).currentAccount;
                    str = wkc.h(i5).f().phone;
                } else {
                    if (o98Var.R0()) {
                        return;
                    }
                    str = o98Var.Z[1].getText().toString() + o98Var.Z[2].getText().toString();
                }
                o98Var.C1.c(o98Var.F, str, null, null, null, null, null, null, null, null, e38Var, vt4Var);
            } else if (i6 == 2) {
                if (!o98Var.p1.isEmpty() || o98Var.R0()) {
                    return;
                }
                String str2 = o98Var.a;
                if (str2 == null || str2.equals(o98Var.g1())) {
                    o98Var.finishFragment();
                    return;
                }
                if (!o98Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", o98Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", o98Var.Z[1].getText().toString());
                        jSONObject.put("post_code", o98Var.Z[2].getText().toString());
                        jSONObject.put("city", o98Var.Z[3].getText().toString());
                        jSONObject.put("state", o98Var.Z[4].getText().toString());
                        jSONObject.put("country_code", o98Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = o98Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = o98Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    o98Var.C1.c(o98Var.F, null, jSONObject != null ? jSONObject.toString() : null, o98Var.G, null, o98Var.j1, o98Var.k1, o98Var.l1, null, null, e38Var, vt4Var);
                }
                jSONObject = null;
                hashMap = o98Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = o98Var.y1;
                if (hashMap2 != null) {
                }
                o98Var.C1.c(o98Var.F, null, jSONObject != null ? jSONObject.toString() : null, o98Var.G, null, o98Var.j1, o98Var.k1, o98Var.l1, null, null, e38Var, vt4Var);
            } else if (i6 == 1) {
                if (!c(e38Var, vt4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = o98Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) o98Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new jv0(this, e38Var, vt4Var, verifyemail, (byte) 14));
                i3 = ((e) o98Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) o98Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            o98Var.R1(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0304  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(e38 e38Var, vt4 vt4Var) {
        ?? r16;
        int i;
        char c;
        ?? r17;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        HashMap hashMap;
        HashMap hashMap2;
        LinearLayout linearLayout;
        char c2;
        int i2;
        char c3;
        boolean z;
        int i3;
        o98 o98Var = this.a;
        int[] iArr = o98Var.y;
        boolean[] zArr = o98Var.u0;
        char c4 = 0;
        if (!o98Var.p1.isEmpty() || o98Var.R0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        h7a h7aVar = null;
        ?? r15 = 1;
        if (o98Var.v0) {
            o98Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    o98Var.Z[i5].setErrorText(fi6.M0(2131747091, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? fi6.D0().S0(o98Var.b0[c4].getText().toString(), r15, r15) : o98Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? fi6.D0().S0(o98Var.b0[r15].getText().toString(), r15, r15) : o98Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? fi6.D0().S0(o98Var.b0[c5].getText().toString(), r15, r15) : o98Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            o98Var.D1(o98Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = fi6.a0("PassportNameCheckAlert", null, 2131747145, objArr);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = a0;
                            deVar.S = fi6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(fi6.M0(2131751313, null), new ei(this, S0, S02, S03, e38Var, vt4Var, (byte) 4));
                            alertDialog$Builder.g(fi6.M0(2131751294, null), new qh(this, i3, (byte) 16));
                            o98Var.showDialog(deVar);
                        }
                        z2 = z;
                        i5 = i3 + 1;
                        c4 = c2;
                        r15 = z;
                        c5 = c3;
                        i4 = i2;
                    }
                }
                c2 = c4;
                i2 = i4;
                c3 = c5;
                z = r15;
                i3 = i5;
                i5 = i3 + 1;
                c4 = c2;
                r15 = z;
                c5 = c3;
                i4 = i2;
            }
            boolean z3 = c4;
            i = i4;
            c = c5;
            r17 = r15;
            r16 = z3;
            if (z2) {
                return z3;
            }
        } else {
            r16 = 0;
            i = 3;
            c = 2;
            r17 = 1;
        }
        String str = o98Var.a;
        if (str == null || str.equals(o98Var.g1())) {
            o98Var.finishFragment();
            return r16;
        }
        try {
            if (o98Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(o98Var.t1);
                if (o98Var.F.native_names) {
                    if (o98Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", o98Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", o98Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", o98Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", o98Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", o98Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", o98Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", o98Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", o98Var.Z[r17].getText().toString());
                hashMap3.put("last_name", o98Var.Z[c].getText().toString());
                hashMap3.put("birth_date", o98Var.Z[i].getText().toString());
                hashMap3.put("gender", o98Var.x);
                hashMap3.put("country_code", o98Var.s);
                hashMap3.put("residence_country_code", o98Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new ks7(this, (byte) 5));
                    int size = arrayList.size();
                    for (int i6 = r16; i6 < size; i6++) {
                        String str2 = (String) arrayList.get(i6);
                        jSONObject.put(str2, hashMap3.get(str2));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            jSONObject = null;
            jSONObject2 = null;
        }
        if (o98Var.G != null) {
            HashMap hashMap4 = new HashMap(o98Var.u1);
            hashMap4.put("document_no", o98Var.Z[7].getText().toString());
            if (iArr[r16] != 0) {
                Locale locale = Locale.US;
                Integer valueOf = Integer.valueOf(iArr[c]);
                Integer valueOf2 = Integer.valueOf(iArr[r17]);
                Integer valueOf3 = Integer.valueOf(iArr[r16]);
                Object[] objArr2 = new Object[i];
                objArr2[r16] = valueOf;
                objArr2[r17] = valueOf2;
                objArr2[c] = valueOf3;
                hashMap4.put("expiry_date", String.format(locale, "%02d.%02d.%d", objArr2));
            } else {
                hashMap4.put("expiry_date", "");
            }
            jSONObject2 = new JSONObject();
            try {
                ArrayList arrayList2 = new ArrayList(hashMap4.keySet());
                Collections.sort(arrayList2, new ks7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = o98Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = o98Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            u88 u88Var = o98Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = o98Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = o98Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            h7a h7aVar2 = o98Var.k1;
            ArrayList arrayList3 = o98Var.l1;
            h7a h7aVar3 = o98Var.m1;
            linearLayout = o98Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                h7aVar = o98Var.n1;
            }
            u88Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, h7aVar2, arrayList3, h7aVar3, h7aVar, e38Var, vt4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = o98Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = o98Var.y1;
        if (hashMap2 != null) {
        }
        u88 u88Var2 = o98Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = o98Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = o98Var.G;
        if (jSONObject2 == null) {
        }
        h7a h7aVar22 = o98Var.k1;
        ArrayList arrayList32 = o98Var.l1;
        h7a h7aVar32 = o98Var.m1;
        linearLayout = o98Var.g0;
        if (linearLayout != null) {
            h7aVar = o98Var.n1;
        }
        u88Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, h7aVar22, arrayList32, h7aVar32, h7aVar, e38Var, vt4Var);
        return r17;
    }
}
