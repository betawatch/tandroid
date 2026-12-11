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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x78 extends d6 {
    public final /* synthetic */ m88 a;

    public x78(m88 m88Var) {
        this.a = m88Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020c  */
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
        m88 m88Var = this.a;
        int i6 = m88Var.b;
        if (i == -1) {
            if (m88Var.P0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                m88Var.O0(false);
            }
            m88Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (m88Var.getParentActivity() != null) {
                hc6 hc6Var = new hc6(m88Var.getParentActivity(), null);
                String M0 = jh6.M0(2131747217, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new oj(this, jh6.M0(2131747215, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                hc6Var.setText(spannableStringBuilder);
                hc6Var.setTextSize(1, 16.0f);
                hxb.G(hc6Var, jwb.k5, null);
                hxb.C(hc6Var, jwb.l5, null);
                hc6Var.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
                hc6Var.setMovementMethod(new wl((byte) 0));
                hxb.X(hc6Var, jwb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
                alertDialog$Builder.n(hc6Var);
                String M02 = jh6.M0(2131747216, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M02;
                alertDialog$Builder.g(jh6.M0(2131752000, null), null);
                m88Var.showDialog(ceVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                m88Var.F1(false);
                return;
            }
            if (i6 == 7) {
                m88Var.K1[m88Var.J1].h(null);
                return;
            }
            w48 w48Var = new w48(this, (byte) 4);
            it4 it4Var = new it4(this, w48Var, false, (byte) 15);
            if (i6 == 4) {
                if (m88Var.f) {
                    obj = m88Var.e1;
                } else if (m88Var.R0()) {
                    return;
                } else {
                    obj = m88Var.Z[0].getText().toString();
                }
                m88Var.C1.c(m88Var.F, obj, null, null, null, null, null, null, null, null, w48Var, it4Var);
            } else if (i6 == 3) {
                if (m88Var.f) {
                    i5 = ((e) m88Var).currentAccount;
                    str = djc.h(i5).f().phone;
                } else {
                    if (m88Var.R0()) {
                        return;
                    }
                    str = m88Var.Z[1].getText().toString() + m88Var.Z[2].getText().toString();
                }
                m88Var.C1.c(m88Var.F, str, null, null, null, null, null, null, null, null, w48Var, it4Var);
            } else if (i6 == 2) {
                if (!m88Var.p1.isEmpty() || m88Var.R0()) {
                    return;
                }
                String str2 = m88Var.a;
                if (str2 == null || str2.equals(m88Var.g1())) {
                    m88Var.finishFragment();
                    return;
                }
                if (!m88Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", m88Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", m88Var.Z[1].getText().toString());
                        jSONObject.put("post_code", m88Var.Z[2].getText().toString());
                        jSONObject.put("city", m88Var.Z[3].getText().toString());
                        jSONObject.put("state", m88Var.Z[4].getText().toString());
                        jSONObject.put("country_code", m88Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = m88Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = m88Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    m88Var.C1.c(m88Var.F, null, jSONObject != null ? jSONObject.toString() : null, m88Var.G, null, m88Var.j1, m88Var.k1, m88Var.l1, null, null, w48Var, it4Var);
                }
                jSONObject = null;
                hashMap = m88Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = m88Var.y1;
                if (hashMap2 != null) {
                }
                m88Var.C1.c(m88Var.F, null, jSONObject != null ? jSONObject.toString() : null, m88Var.G, null, m88Var.j1, m88Var.k1, m88Var.l1, null, null, w48Var, it4Var);
            } else if (i6 == 1) {
                if (!c(w48Var, it4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = m88Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) m88Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new jv0(this, w48Var, it4Var, verifyemail, (byte) 14));
                i3 = ((e) m88Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) m88Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            m88Var.R1(true, true);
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
    public final boolean c(w48 w48Var, it4 it4Var) {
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
        m88 m88Var = this.a;
        int[] iArr = m88Var.y;
        boolean[] zArr = m88Var.u0;
        char c4 = 0;
        if (!m88Var.p1.isEmpty() || m88Var.R0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        d6a d6aVar = null;
        ?? r15 = 1;
        if (m88Var.v0) {
            m88Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    m88Var.Z[i5].setErrorText(jh6.M0(2131747107, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? jh6.D0().S0(m88Var.b0[c4].getText().toString(), r15, r15) : m88Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? jh6.D0().S0(m88Var.b0[r15].getText().toString(), r15, r15) : m88Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? jh6.D0().S0(m88Var.b0[c5].getText().toString(), r15, r15) : m88Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            m88Var.D1(m88Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = jh6.a0("PassportNameCheckAlert", null, 2131747161, objArr);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.U = a0;
                            ceVar.S = jh6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(jh6.M0(2131751313, null), new di(this, S0, S02, S03, w48Var, it4Var, (byte) 4));
                            alertDialog$Builder.g(jh6.M0(2131751294, null), new ph(this, i3, (byte) 17));
                            m88Var.showDialog(ceVar);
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
        String str = m88Var.a;
        if (str == null || str.equals(m88Var.g1())) {
            m88Var.finishFragment();
            return r16;
        }
        try {
            if (m88Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(m88Var.t1);
                if (m88Var.F.native_names) {
                    if (m88Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", m88Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", m88Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", m88Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", m88Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", m88Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", m88Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", m88Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", m88Var.Z[r17].getText().toString());
                hashMap3.put("last_name", m88Var.Z[c].getText().toString());
                hashMap3.put("birth_date", m88Var.Z[i].getText().toString());
                hashMap3.put("gender", m88Var.x);
                hashMap3.put("country_code", m88Var.s);
                hashMap3.put("residence_country_code", m88Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new or7(this, (byte) 5));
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
        if (m88Var.G != null) {
            HashMap hashMap4 = new HashMap(m88Var.u1);
            hashMap4.put("document_no", m88Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new or7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = m88Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = m88Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            t78 t78Var = m88Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = m88Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = m88Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            d6a d6aVar2 = m88Var.k1;
            ArrayList arrayList3 = m88Var.l1;
            d6a d6aVar3 = m88Var.m1;
            linearLayout = m88Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                d6aVar = m88Var.n1;
            }
            t78Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, d6aVar2, arrayList3, d6aVar3, d6aVar, w48Var, it4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = m88Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = m88Var.y1;
        if (hashMap2 != null) {
        }
        t78 t78Var2 = m88Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = m88Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = m88Var.G;
        if (jSONObject2 == null) {
        }
        d6a d6aVar22 = m88Var.k1;
        ArrayList arrayList32 = m88Var.l1;
        d6a d6aVar32 = m88Var.m1;
        linearLayout = m88Var.g0;
        if (linearLayout != null) {
            d6aVar = m88Var.n1;
        }
        t78Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, d6aVar22, arrayList32, d6aVar32, d6aVar, w48Var, it4Var);
        return r17;
    }
}
