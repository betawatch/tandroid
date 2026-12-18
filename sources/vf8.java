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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vf8 extends d6 {
    public final /* synthetic */ lg8 a;

    public vf8(lg8 lg8Var) {
        this.a = lg8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020e  */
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
        lg8 lg8Var = this.a;
        int i6 = lg8Var.b;
        if (i == -1) {
            if (lg8Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                lg8Var.V0(false);
            }
            lg8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (lg8Var.getParentActivity() != null) {
                mi6 mi6Var = new mi6(lg8Var.getParentActivity(), null);
                String M0 = on6.M0(2131747165, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new qj((byte) 2, this, on6.M0(2131747163, null)), indexOf, lastIndexOf - 1, 33);
                }
                mi6Var.setText(spannableStringBuilder);
                mi6Var.setTextSize(1, 16.0f);
                m7c.G(mi6Var, j6c.e5, null);
                m7c.C(mi6Var, j6c.f5, null);
                mi6Var.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
                mi6Var.setMovementMethod(new yl((byte) 0));
                m7c.X(mi6Var, j6c.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                alertDialog$Builder.n(mi6Var);
                String M02 = on6.M0(2131747164, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M02;
                alertDialog$Builder.g(on6.M0(2131752000, null), null);
                lg8Var.showDialog(eeVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                lg8Var.M1(false);
                return;
            }
            if (i6 == 7) {
                lg8Var.N1[lg8Var.M1].h(null);
                return;
            }
            p88 p88Var = new p88(this, (byte) 8);
            lu4 lu4Var = new lu4(this, p88Var, false, (byte) 18);
            if (i6 == 4) {
                if (lg8Var.f) {
                    obj = lg8Var.h1;
                } else if (lg8Var.Y0()) {
                    return;
                } else {
                    obj = lg8Var.c0[0].getText().toString();
                }
                lg8Var.F1.c(lg8Var.I, obj, null, null, null, null, null, null, null, null, p88Var, lu4Var);
            } else if (i6 == 3) {
                if (lg8Var.f) {
                    i5 = ((e) lg8Var).currentAccount;
                    str = ztc.h(i5).f().phone;
                } else {
                    if (lg8Var.Y0()) {
                        return;
                    }
                    str = lg8Var.c0[1].getText().toString() + lg8Var.c0[2].getText().toString();
                }
                lg8Var.F1.c(lg8Var.I, str, null, null, null, null, null, null, null, null, p88Var, lu4Var);
            } else if (i6 == 2) {
                if (!lg8Var.s1.isEmpty() || lg8Var.Y0()) {
                    return;
                }
                String str2 = lg8Var.a;
                if (str2 == null || str2.equals(lg8Var.n1())) {
                    lg8Var.finishFragment();
                    return;
                }
                if (!lg8Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", lg8Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", lg8Var.c0[1].getText().toString());
                        jSONObject.put("post_code", lg8Var.c0[2].getText().toString());
                        jSONObject.put("city", lg8Var.c0[3].getText().toString());
                        jSONObject.put("state", lg8Var.c0[4].getText().toString());
                        jSONObject.put("country_code", lg8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = lg8Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = lg8Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    lg8Var.F1.c(lg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, lg8Var.J, null, lg8Var.m1, lg8Var.n1, lg8Var.o1, null, null, p88Var, lu4Var);
                }
                jSONObject = null;
                hashMap = lg8Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = lg8Var.B1;
                if (hashMap2 != null) {
                }
                lg8Var.F1.c(lg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, lg8Var.J, null, lg8Var.m1, lg8Var.n1, lg8Var.o1, null, null, p88Var, lu4Var);
            } else if (i6 == 1) {
                if (!c(p88Var, lu4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = lg8Var.c0[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) lg8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new xv0(this, p88Var, lu4Var, verifyemail, (byte) 14));
                i3 = ((e) lg8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) lg8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            lg8Var.Y1(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0303  */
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
    public final boolean c(p88 p88Var, lu4 lu4Var) {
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
        lg8 lg8Var = this.a;
        int[] iArr = lg8Var.y;
        boolean[] zArr = lg8Var.x0;
        char c4 = 0;
        if (!lg8Var.s1.isEmpty() || lg8Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        dfa dfaVar = null;
        ?? r15 = 1;
        if (lg8Var.y0) {
            lg8Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    lg8Var.c0[i5].setErrorText(on6.M0(2131747055, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? on6.D0().S0(lg8Var.e0[c4].getText().toString(), r15, r15) : lg8Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? on6.D0().S0(lg8Var.e0[r15].getText().toString(), r15, r15) : lg8Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? on6.D0().S0(lg8Var.e0[c5].getText().toString(), r15, r15) : lg8Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            lg8Var.K1(lg8Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = on6.a0("PassportNameCheckAlert", null, 2131747109, objArr);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.X = a0;
                            eeVar.V = on6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(on6.M0(2131751313, null), new fi(this, S0, S02, S03, p88Var, lu4Var, (byte) 4));
                            alertDialog$Builder.g(on6.M0(2131751294, null), new rh(this, i3, (byte) 19));
                            lg8Var.showDialog(eeVar);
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
        String str = lg8Var.a;
        if (str == null || str.equals(lg8Var.n1())) {
            lg8Var.finishFragment();
            return r16;
        }
        try {
            if (lg8Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(lg8Var.w1);
                if (lg8Var.I.native_names) {
                    if (lg8Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", lg8Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", lg8Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", lg8Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", lg8Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", lg8Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", lg8Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", lg8Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", lg8Var.c0[r17].getText().toString());
                hashMap3.put("last_name", lg8Var.c0[c].getText().toString());
                hashMap3.put("birth_date", lg8Var.c0[i].getText().toString());
                hashMap3.put("gender", lg8Var.x);
                hashMap3.put("country_code", lg8Var.s);
                hashMap3.put("residence_country_code", lg8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new ku7(this, (byte) 6));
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
        if (lg8Var.J != null) {
            HashMap hashMap4 = new HashMap(lg8Var.x1);
            hashMap4.put("document_no", lg8Var.c0[7].getText().toString());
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
                Collections.sort(arrayList2, new ku7(this, (byte) 7));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = lg8Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = lg8Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            qf8 qf8Var = lg8Var.F1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = lg8Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = lg8Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            dfa dfaVar2 = lg8Var.n1;
            ArrayList arrayList3 = lg8Var.o1;
            dfa dfaVar3 = lg8Var.p1;
            linearLayout = lg8Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                dfaVar = lg8Var.q1;
            }
            qf8Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, dfaVar2, arrayList3, dfaVar3, dfaVar, p88Var, lu4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = lg8Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = lg8Var.B1;
        if (hashMap2 != null) {
        }
        qf8 qf8Var2 = lg8Var.F1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = lg8Var.I;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = lg8Var.J;
        if (jSONObject2 == null) {
        }
        dfa dfaVar22 = lg8Var.n1;
        ArrayList arrayList32 = lg8Var.o1;
        dfa dfaVar32 = lg8Var.p1;
        linearLayout = lg8Var.j0;
        if (linearLayout != null) {
            dfaVar = lg8Var.q1;
        }
        qf8Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, dfaVar22, arrayList32, dfaVar32, dfaVar, p88Var, lu4Var);
        return r17;
    }
}
