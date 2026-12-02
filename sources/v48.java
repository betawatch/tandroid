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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v48 extends d6 {
    public final /* synthetic */ l58 a;

    public v48(l58 l58Var) {
        this.a = l58Var;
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
        l58 l58Var = this.a;
        int i6 = l58Var.b;
        if (i == -1) {
            if (l58Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                l58Var.N0(false);
            }
            l58Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (l58Var.getParentActivity() != null) {
                t96 t96Var = new t96(l58Var.getParentActivity(), null);
                String M0 = ue6.M0(2131747273, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new ui(this, ue6.M0(2131747271, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                t96Var.setText(spannableStringBuilder);
                t96Var.setTextSize(1, 16.0f);
                cub.G(t96Var, etb.k5, null);
                cub.C(t96Var, etb.l5, null);
                t96Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                t96Var.setMovementMethod(new cl((byte) 0));
                cub.X(t96Var, etb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l58Var.getParentActivity());
                alertDialog$Builder.n(t96Var);
                String M02 = ue6.M0(2131747272, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                alertDialog$Builder.g(ue6.M0(2131751998, null), null);
                l58Var.showDialog(hdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                l58Var.E1(false);
                return;
            }
            if (i6 == 7) {
                l58Var.K1[l58Var.J1].h(null);
                return;
            }
            ja7 ja7Var = new ja7(this, (byte) 28);
            zo4 zo4Var = new zo4(this, ja7Var, false, (byte) 16);
            if (i6 == 4) {
                if (l58Var.f) {
                    obj = l58Var.e1;
                } else if (l58Var.Q0()) {
                    return;
                } else {
                    obj = l58Var.Z[0].getText().toString();
                }
                l58Var.C1.c(l58Var.F, obj, null, null, null, null, null, null, null, null, ja7Var, zo4Var);
            } else if (i6 == 3) {
                if (l58Var.f) {
                    i5 = ((e) l58Var).currentAccount;
                    str = dgc.h(i5).f().phone;
                } else {
                    if (l58Var.Q0()) {
                        return;
                    }
                    str = l58Var.Z[1].getText().toString() + l58Var.Z[2].getText().toString();
                }
                l58Var.C1.c(l58Var.F, str, null, null, null, null, null, null, null, null, ja7Var, zo4Var);
            } else if (i6 == 2) {
                if (!l58Var.p1.isEmpty() || l58Var.Q0()) {
                    return;
                }
                String str2 = l58Var.a;
                if (str2 == null || str2.equals(l58Var.f1())) {
                    l58Var.finishFragment();
                    return;
                }
                if (!l58Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", l58Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", l58Var.Z[1].getText().toString());
                        jSONObject.put("post_code", l58Var.Z[2].getText().toString());
                        jSONObject.put("city", l58Var.Z[3].getText().toString());
                        jSONObject.put("state", l58Var.Z[4].getText().toString());
                        jSONObject.put("country_code", l58Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = l58Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = l58Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    l58Var.C1.c(l58Var.F, null, jSONObject != null ? jSONObject.toString() : null, l58Var.G, null, l58Var.j1, l58Var.k1, l58Var.l1, null, null, ja7Var, zo4Var);
                }
                jSONObject = null;
                hashMap = l58Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = l58Var.y1;
                if (hashMap2 != null) {
                }
                l58Var.C1.c(l58Var.F, null, jSONObject != null ? jSONObject.toString() : null, l58Var.G, null, l58Var.j1, l58Var.k1, l58Var.l1, null, null, ja7Var, zo4Var);
            } else if (i6 == 1) {
                if (!c(ja7Var, zo4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = l58Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) l58Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new mu0(this, ja7Var, zo4Var, verifyemail, (byte) 13));
                i3 = ((e) l58Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) l58Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            l58Var.Q1(true, true);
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
    public final boolean c(ja7 ja7Var, zo4 zo4Var) {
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
        l58 l58Var = this.a;
        int[] iArr = l58Var.y;
        boolean[] zArr = l58Var.u0;
        char c4 = 0;
        if (!l58Var.p1.isEmpty() || l58Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        j3a j3aVar = null;
        ?? r15 = 1;
        if (l58Var.v0) {
            l58Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    l58Var.Z[i5].setErrorText(ue6.M0(2131747163, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? ue6.D0().S0(l58Var.b0[c4].getText().toString(), r15, r15) : l58Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? ue6.D0().S0(l58Var.b0[r15].getText().toString(), r15, r15) : l58Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? ue6.D0().S0(l58Var.b0[c5].getText().toString(), r15, r15) : l58Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            l58Var.C1(l58Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l58Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = ue6.a0("PassportNameCheckAlert", null, 2131747217, objArr);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.U = a0;
                            hdVar.S = ue6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(ue6.M0(2131751311, null), new jh(this, S0, S02, S03, ja7Var, zo4Var, (byte) 4));
                            alertDialog$Builder.g(ue6.M0(2131751292, null), new vg(this, i3, (byte) 17));
                            l58Var.showDialog(hdVar);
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
        String str = l58Var.a;
        if (str == null || str.equals(l58Var.f1())) {
            l58Var.finishFragment();
            return r16;
        }
        try {
            if (l58Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(l58Var.t1);
                if (l58Var.F.native_names) {
                    if (l58Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", l58Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", l58Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", l58Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", l58Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", l58Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", l58Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", l58Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", l58Var.Z[r17].getText().toString());
                hashMap3.put("last_name", l58Var.Z[c].getText().toString());
                hashMap3.put("birth_date", l58Var.Z[i].getText().toString());
                hashMap3.put("gender", l58Var.x);
                hashMap3.put("country_code", l58Var.s);
                hashMap3.put("residence_country_code", l58Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new zp7(this, (byte) 4));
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
        if (l58Var.G != null) {
            HashMap hashMap4 = new HashMap(l58Var.u1);
            hashMap4.put("document_no", l58Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new zp7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = l58Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = l58Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            s48 s48Var = l58Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = l58Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = l58Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            j3a j3aVar2 = l58Var.k1;
            ArrayList arrayList3 = l58Var.l1;
            j3a j3aVar3 = l58Var.m1;
            linearLayout = l58Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                j3aVar = l58Var.n1;
            }
            s48Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, j3aVar2, arrayList3, j3aVar3, j3aVar, ja7Var, zo4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = l58Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = l58Var.y1;
        if (hashMap2 != null) {
        }
        s48 s48Var2 = l58Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = l58Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = l58Var.G;
        if (jSONObject2 == null) {
        }
        j3a j3aVar22 = l58Var.k1;
        ArrayList arrayList32 = l58Var.l1;
        j3a j3aVar32 = l58Var.m1;
        linearLayout = l58Var.g0;
        if (linearLayout != null) {
            j3aVar = l58Var.n1;
        }
        s48Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, j3aVar22, arrayList32, j3aVar32, j3aVar, ja7Var, zo4Var);
        return r17;
    }
}
