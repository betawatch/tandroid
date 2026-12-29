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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ya8 extends c6 {
    public final /* synthetic */ mb8 a;

    public ya8(mb8 mb8Var) {
        this.a = mb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e  */
    @Override // c6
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
        mb8 mb8Var = this.a;
        int i6 = mb8Var.b;
        if (i == -1) {
            if (mb8Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                mb8Var.V0(false);
            }
            mb8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (mb8Var.getParentActivity() != null) {
                od6 od6Var = new od6(mb8Var.getParentActivity(), null);
                String M0 = fj6.M0(2131747091, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new jj(this, fj6.M0(2131747089, null), (byte) 3), indexOf, lastIndexOf - 1, 33);
                }
                od6Var.setText(spannableStringBuilder);
                od6Var.setTextSize(1, 16.0f);
                ane.G(od6Var, yle.e5, null);
                ane.C(od6Var, yle.f5, null);
                od6Var.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                od6Var.setMovementMethod(new jm((byte) 0));
                ane.X(od6Var, yle.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                alertDialog$Builder.n(od6Var);
                String M02 = fj6.M0(2131747090, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                alertDialog$Builder.g(fj6.M0(2131751964, null), null);
                mb8Var.showDialog(zeVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                mb8Var.M1(false);
                return;
            }
            if (i6 == 7) {
                mb8Var.N1[mb8Var.M1].h(null);
                return;
            }
            kv7 kv7Var = new kv7(this, (byte) 18);
            kf4 kf4Var = new kf4(this, kv7Var, false, (byte) 22);
            if (i6 == 4) {
                if (mb8Var.f) {
                    obj = mb8Var.h1;
                } else if (mb8Var.Y0()) {
                    return;
                } else {
                    obj = mb8Var.c0[0].getText().toString();
                }
                mb8Var.F1.p(mb8Var.I, obj, null, null, null, null, null, null, null, null, kv7Var, kf4Var);
            } else if (i6 == 3) {
                if (mb8Var.f) {
                    i5 = ((e) mb8Var).currentAccount;
                    str = t9f.h(i5).f().phone;
                } else {
                    if (mb8Var.Y0()) {
                        return;
                    }
                    str = mb8Var.c0[1].getText().toString() + mb8Var.c0[2].getText().toString();
                }
                mb8Var.F1.p(mb8Var.I, str, null, null, null, null, null, null, null, null, kv7Var, kf4Var);
            } else if (i6 == 2) {
                if (!mb8Var.s1.isEmpty() || mb8Var.Y0()) {
                    return;
                }
                String str2 = mb8Var.a;
                if (str2 == null || str2.equals(mb8Var.n1())) {
                    mb8Var.finishFragment();
                    return;
                }
                if (!mb8Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", mb8Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", mb8Var.c0[1].getText().toString());
                        jSONObject.put("post_code", mb8Var.c0[2].getText().toString());
                        jSONObject.put("city", mb8Var.c0[3].getText().toString());
                        jSONObject.put("state", mb8Var.c0[4].getText().toString());
                        jSONObject.put("country_code", mb8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = mb8Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = mb8Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    mb8Var.F1.p(mb8Var.I, null, jSONObject != null ? jSONObject.toString() : null, mb8Var.J, null, mb8Var.m1, mb8Var.n1, mb8Var.o1, null, null, kv7Var, kf4Var);
                }
                jSONObject = null;
                hashMap = mb8Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = mb8Var.B1;
                if (hashMap2 != null) {
                }
                mb8Var.F1.p(mb8Var.I, null, jSONObject != null ? jSONObject.toString() : null, mb8Var.J, null, mb8Var.m1, mb8Var.n1, mb8Var.o1, null, null, kv7Var, kf4Var);
            } else if (i6 == 1) {
                if (!c(kv7Var, kf4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                nqd nqdVar = new nqd();
                nqdVar.purpose = new p1c((byte) 1);
                m1c m1cVar = new m1c();
                m1cVar.code = mb8Var.c0[0].getText().toString();
                nqdVar.verification = m1cVar;
                i2 = ((e) mb8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(nqdVar, new rv0(this, kv7Var, kf4Var, nqdVar, (byte) 14));
                i3 = ((e) mb8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) mb8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            mb8Var.Y1(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0306  */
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
    public final boolean c(kv7 kv7Var, kf4 kf4Var) {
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
        mb8 mb8Var = this.a;
        int[] iArr = mb8Var.y;
        boolean[] zArr = mb8Var.x0;
        char c4 = 0;
        if (!mb8Var.s1.isEmpty() || mb8Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        n8a n8aVar = null;
        ?? r15 = 1;
        if (mb8Var.y0) {
            mb8Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    mb8Var.c0[i5].setErrorText(fj6.M0(2131746981, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? fj6.D0().S0(mb8Var.e0[c4].getText().toString(), r15, r15) : mb8Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? fj6.D0().S0(mb8Var.e0[r15].getText().toString(), r15, r15) : mb8Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? fj6.D0().S0(mb8Var.e0[c5].getText().toString(), r15, r15) : mb8Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            mb8Var.K1(mb8Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = fj6.a0("PassportNameCheckAlert", null, 2131747035, objArr);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = a0;
                            zeVar.V = fj6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(fj6.M0(2131751277, null), new ui(this, S0, S02, S03, kv7Var, kf4Var, (byte) 4));
                            alertDialog$Builder.g(fj6.M0(2131751258, null), new oi(this, i3, (byte) 18));
                            mb8Var.showDialog(zeVar);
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
        String str = mb8Var.a;
        if (str == null || str.equals(mb8Var.n1())) {
            mb8Var.finishFragment();
            return r16;
        }
        try {
            if (mb8Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(mb8Var.w1);
                if (mb8Var.I.native_names) {
                    if (mb8Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", mb8Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", mb8Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", mb8Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", mb8Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", mb8Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", mb8Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", mb8Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", mb8Var.c0[r17].getText().toString());
                hashMap3.put("last_name", mb8Var.c0[c].getText().toString());
                hashMap3.put("birth_date", mb8Var.c0[i].getText().toString());
                hashMap3.put("gender", mb8Var.x);
                hashMap3.put("country_code", mb8Var.s);
                hashMap3.put("residence_country_code", mb8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new il7(this, (byte) 10));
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
        if (mb8Var.J != null) {
            HashMap hashMap4 = new HashMap(mb8Var.x1);
            hashMap4.put("document_no", mb8Var.c0[7].getText().toString());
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
                Collections.sort(arrayList2, new il7(this, (byte) 11));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = mb8Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = mb8Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            l01 l01Var = mb8Var.F1;
            upc upcVar = mb8Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            upc upcVar2 = mb8Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            n8a n8aVar2 = mb8Var.n1;
            ArrayList arrayList3 = mb8Var.o1;
            n8a n8aVar3 = mb8Var.p1;
            linearLayout = mb8Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                n8aVar = mb8Var.q1;
            }
            l01Var.p(upcVar, null, jSONObject3, upcVar2, jSONObject4, null, n8aVar2, arrayList3, n8aVar3, n8aVar, kv7Var, kf4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = mb8Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = mb8Var.B1;
        if (hashMap2 != null) {
        }
        l01 l01Var2 = mb8Var.F1;
        upc upcVar3 = mb8Var.I;
        if (jSONObject == null) {
        }
        upc upcVar22 = mb8Var.J;
        if (jSONObject2 == null) {
        }
        n8a n8aVar22 = mb8Var.n1;
        ArrayList arrayList32 = mb8Var.o1;
        n8a n8aVar32 = mb8Var.p1;
        linearLayout = mb8Var.j0;
        if (linearLayout != null) {
            n8aVar = mb8Var.q1;
        }
        l01Var2.p(upcVar3, null, jSONObject3, upcVar22, jSONObject4, null, n8aVar22, arrayList32, n8aVar32, n8aVar, kv7Var, kf4Var);
        return r17;
    }
}
