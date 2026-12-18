// default package

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xr6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xr6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0829 A[LOOP:4: B:392:0x07be->B:407:0x0829, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0809 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [c23] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, rt6] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v33 */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        String str;
        boolean z;
        String str2;
        byte b;
        c23 c23Var;
        boolean z2;
        c23 c23Var2;
        String str3;
        ?? r6;
        c23 c23Var3;
        c23 c23Var4;
        yvc yvcVar;
        String obj;
        int indexOf;
        yvc yvcVar2;
        mca mcaVar;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str4 = null;
        r15 = false;
        r15 = false;
        boolean z3 = false;
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                tt6 tt6Var = (tt6) this.b;
                HashMap hashMap = tt6Var.L;
                ArrayList arrayList = tt6Var.K;
                rt6 rt6Var = tt6Var.a;
                ?? r5 = tt6Var.b;
                if (!tt6Var.O) {
                    tt6Var.O = true;
                    String i2 = om8.i(rt6Var.getText().toString(), false);
                    rt6Var.setText(i2);
                    if (i2.length() == 0) {
                        tt6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        tt6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = ep7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            c23Var2 = (c23) fr1.n(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (c23) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            c23Var2 = (c23) list.get(0);
                                        }
                                        if (c23Var2 == null) {
                                            String str5 = i2.substring(i) + r5.getText().toString();
                                            rt6Var.setText(substring);
                                            str2 = str5;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    c23Var2 = r13;
                                    if (c23Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                rt6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        c23 c23Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            c23 c23Var6 = (c23) obj3;
                            if (c23Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (c23Var6.c.equals(i2)) {
                                    if (c23Var5 == null || !c23Var5.c.equals(c23Var6.c)) {
                                        i4 = i6;
                                    }
                                    c23Var5 = c23Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && c23Var5 != null && str2 == null) {
                            str2 = i2.substring(c23Var5.c.length()) + r5.getText().toString();
                            i2 = c23Var5.c;
                            rt6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            c23Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ep7.e1().getString("phone_code_last_matched_" + i2, null);
                            c23 c23Var7 = (c23) fr1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    c23 c23Var8 = (c23) obj4;
                                    if (Objects.equals(c23Var8.d, string2)) {
                                        c23Var = c23Var8;
                                        b = 0;
                                    }
                                }
                            }
                            c23Var = c23Var7;
                            b = 0;
                        } else {
                            b = 0;
                            c23Var = (c23) list2.get(0);
                        }
                        if (c23Var != null) {
                            tt6Var.N = true;
                            tt6Var.J = c23Var;
                            tt6Var.u(i2, c23Var);
                            tt6Var.I = b;
                        } else {
                            tt6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            tt6Var.I = (byte) 2;
                        }
                        if (!z) {
                            rt6Var.setSelection(rt6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    tt6Var.O = z2;
                    break;
                }
                break;
            case 3:
                kk kkVar = kk.a;
                hj7 hj7Var = (hj7) this.b;
                EditTextBoldCursor editTextBoldCursor = hj7Var.o1;
                hj7Var.B0((editable == null || editable.toString().isEmpty()) ? jk.j(0L, kkVar) : jk.i(editable.toString(), kkVar), false, false, true);
                hj7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                jy7 jy7Var = (jy7) this.b;
                HashMap hashMap2 = jy7Var.u1;
                ArrayList arrayList2 = jy7Var.t1;
                if (!jy7Var.w1) {
                    jy7Var.w1 = true;
                    String i8 = om8.i(jy7Var.G1.getText().toString(), false);
                    jy7Var.G1.setText(i8);
                    if (i8.length() == 0) {
                        jy7Var.A0(null);
                        jy7Var.I1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        c23Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ep7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        c23Var4 = (c23) fr1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    c23 c23Var9 = (c23) obj5;
                                                    if (Objects.equals(c23Var9.d, string3)) {
                                                        c23Var4 = c23Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c23Var4 = (c23) list3.get(0);
                                    }
                                    if (c23Var4 != null) {
                                        String str6 = i8.substring(i) + jy7Var.I1.getText().toString();
                                        jy7Var.G1.setText(substring2);
                                        str3 = str6;
                                        i8 = substring2;
                                        r6 = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    str3 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str3 = i8.substring(1) + jy7Var.I1.getText().toString();
                                iy7 iy7Var = jy7Var.G1;
                                i8 = i8.substring(0, 1);
                                iy7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        c23 c23Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            c23 c23Var11 = (c23) obj6;
                            if (c23Var11.c.startsWith(i8)) {
                                i10++;
                                if (c23Var11.c.equals(i8)) {
                                    c23Var10 = c23Var11;
                                }
                            }
                        }
                        if (i10 == 1 && c23Var10 != null && str3 == null) {
                            str3 = i8.substring(c23Var10.c.length()) + jy7Var.I1.getText().toString();
                            iy7 iy7Var2 = jy7Var.G1;
                            String str7 = c23Var10.c;
                            iy7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            c23Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ep7.e1().getString("phone_code_last_matched_" + i8, null);
                            c23Var3 = (c23) fr1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        c23 c23Var12 = (c23) obj7;
                                        if (Objects.equals(c23Var12.d, string4)) {
                                            c23Var3 = c23Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            c23Var3 = (c23) list4.get(0);
                        }
                        if (c23Var3 != null) {
                            jy7Var.y1 = true;
                            jy7Var.B0(i8, c23Var3);
                        } else {
                            jy7Var.A0(null);
                            jy7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            iy7 iy7Var3 = jy7Var.G1;
                            iy7Var3.setSelection(iy7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            jy7Var.I1.requestFocus();
                            jy7Var.I1.setText(str3);
                            iy7 iy7Var4 = jy7Var.I1;
                            iy7Var4.setSelection(iy7Var4.length());
                        }
                    }
                    jy7Var.w1 = false;
                    jy7Var.G0();
                    break;
                }
                break;
            case 5:
                pz7 pz7Var = (pz7) this.b;
                if (pz7Var.Q) {
                    pz7Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                q88 q88Var = (q88) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!q88Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    jk i13 = r15 == 0 ? jk.i(str, kk.b) : null;
                    if (r15 == 0) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    q88Var.x0(j);
                    break;
                }
                break;
            case 7:
                me8 me8Var = (me8) this.b;
                if (me8Var.r.length() == 4 && hwa.q == 0) {
                    me8Var.n(false);
                    break;
                }
                break;
            case 8:
                qo8 qo8Var = ((so8) this.b).w0;
                if (qo8Var != null) {
                    qo8Var.t(editable);
                    break;
                }
                break;
            case 9:
                lw8 lw8Var = (lw8) this.b;
                int length = lw8Var.a.getText().length();
                fo0 fo0Var = lw8Var.L;
                int i14 = lw8Var.y;
                fo0Var.a(length > (i14 * 7) / 10, true);
                lw8Var.M.a(length > i14, true);
                lw8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                tca tcaVar = (tca) this.b;
                ImageView imageView = tcaVar.b;
                uu0 uu0Var = tcaVar.d;
                byte b2 = uu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                tcaVar.a(uu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                zga zgaVar = (zga) this.b;
                g00 g00Var = zgaVar.h;
                String obj8 = (g00Var.getText() == null || cm.M3(g00Var.getText(), null).length() == 0) ? null : g00Var.getText().toString();
                zgaVar.J.u(obj8, true, true);
                xha xhaVar = zgaVar.n;
                if (xhaVar != null) {
                    xhaVar.P1(null);
                    zgaVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (g00Var != null) {
                    g00Var.clearAnimation();
                    g00Var.animate().translationX(0.0f).setInterpolator(i83.h).start();
                }
                zgaVar.b(false);
                break;
            case 13:
                ((mia) this.b).k2 = editable.toString();
                mia miaVar = (mia) this.b;
                if (!miaVar.T1) {
                    String str8 = miaVar.p2;
                    String str9 = miaVar.k2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((mia) this.b).V0();
                        mia miaVar2 = (mia) this.b;
                        String str10 = miaVar2.k2;
                        miaVar2.o2 = str10 != null && str10.length() > 0;
                    }
                    mia miaVar3 = (mia) this.b;
                    String str11 = miaVar3.A2;
                    String str12 = miaVar3.k2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((mia) this.b).U0();
                        mia miaVar4 = (mia) this.b;
                        String str13 = miaVar4.k2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ep7.s1(((mia) this.b).a).q4.T.f)) {
                            z3 = true;
                        }
                        miaVar4.v2 = z3;
                    }
                    kia kiaVar = ((mia) this.b).r2;
                    cm.r(kiaVar);
                    cm.g3(kiaVar, 400L);
                    kia kiaVar2 = ((mia) this.b).C2;
                    cm.r(kiaVar2);
                    cm.g3(kiaVar2, 400L);
                }
                ((mia) this.b).i2.O(true);
                break;
            case 14:
                vja vjaVar = (vja) this.b;
                if (!vjaVar.h && (yvcVar = vjaVar.n) != null && editable != null) {
                    yvcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                dla dlaVar = (dla) this.b;
                EditTextBoldCursor editTextBoldCursor2 = dlaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                dlaVar.y0(r3 == false ? jk.i(editable.toString(), dlaVar.x1.a) : jk.j(0L, dlaVar.x1.a), false, false, true);
                dlaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                rrb rrbVar = (rrb) this.b;
                if (!rrbVar.n && (yvcVar2 = rrbVar.r) != null && editable != null) {
                    yvcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                gxb gxbVar = (gxb) this.b;
                exb exbVar = gxbVar.c;
                if (exbVar != null && exbVar.getVisibility() == 0) {
                    gxbVar.e();
                    break;
                }
                break;
            case 19:
                a2c a2cVar = (a2c) this.b;
                if (!a2cVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    ko koVar = a2cVar.h;
                    if (length2 > 16) {
                        koVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        koVar.setText("");
                    }
                    yvc yvcVar3 = a2cVar.w;
                    if (yvcVar3 != null) {
                        yvcVar3.a(trim);
                    }
                    ug7 ug7Var = a2cVar.n;
                    if (ug7Var != null) {
                        ug7Var.M1 = true;
                        a2cVar.c.D3(ug7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                o9c o9cVar = (o9c) this.b;
                if (!o9cVar.L) {
                    if (o9cVar.a.length() <= 0) {
                        o9cVar.d.setText(o9cVar.K);
                        break;
                    } else {
                        String str14 = "https://" + o9cVar.getMessagesController().S2 + "/addtheme/" + ((Object) o9cVar.a.getText());
                        String a0 = on6.a0("ThemeHelpLink", null, 2131743701, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str14, (e) o9cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        o9cVar.d.setText(TextUtils.concat(o9cVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                qgc qgcVar = (qgc) this.b;
                String str15 = qgcVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    qgcVar.n = str;
                } else {
                    qgcVar.n = "";
                }
                if (!str15.equals(str)) {
                    oe6 oe6Var = new oe6(1, null);
                    oe6Var.a(qgcVar.n);
                    xq9 xq9Var = qgcVar.w;
                    if (xq9Var != null) {
                        xq9Var.b(oe6Var, true);
                        break;
                    }
                }
                break;
            case 22:
                fjc fjcVar = (fjc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                fjcVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    fjcVar.P = fjcVar.P.substring(1);
                }
                fjcVar.l(true);
                fjcVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                evc evcVar = (evc) this.b;
                String obj9 = evcVar.O.getText().toString();
                fvc fvcVar = evcVar.P;
                int b3 = fvcVar.m1.getAdapter() == null ? 0 : fvcVar.m1.getAdapter().b();
                fvcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (mcaVar = fvcVar.m1) != null) {
                    gn9 adapter = mcaVar.getAdapter();
                    an9 an9Var = fvcVar.o1;
                    if (adapter != an9Var) {
                        mca mcaVar2 = fvcVar.m1;
                        mcaVar2.a2 = false;
                        mcaVar2.b2 = false;
                        mcaVar2.setAdapter(an9Var);
                        mca mcaVar3 = fvcVar.m1;
                        mcaVar3.a2 = true;
                        mcaVar3.b2 = false;
                        if (b3 == 0) {
                            fvcVar.E0(0);
                        }
                    }
                }
                fvcVar.t1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    jvc jvcVar = usersSelectActivity.h;
                    if (jvcVar.n) {
                        jvcVar.n = false;
                        jvcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(on6.M0(2131747833, null));
                    break;
                } else {
                    jvc jvcVar2 = usersSelectActivity.h;
                    boolean z4 = jvcVar2.n;
                    if (!z4) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z4) {
                            jvcVar2.n = true;
                            jvcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(on6.M0(2131747777, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                s8d s8dVar = (s8d) this.b;
                s8dVar.n = editable.toString();
                j8d j8dVar = s8dVar.R;
                if (j8dVar != null) {
                    j8dVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((ffd) this.b).K0();
                break;
            default:
                final nfd nfdVar = (nfd) this.b;
                ArrayList arrayList3 = nfdVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = nfdVar.O;
                if (runnable != null) {
                    cm.r(runnable);
                    nfdVar.O = null;
                }
                if (nfdVar.I != 0) {
                    nfdVar.getConnectionsManager().cancelRequest(nfdVar.I, true);
                    nfdVar.I = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                nfdVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                nfdVar.H = str4;
                final int i15 = nfdVar.N + 1;
                nfdVar.N = i15;
                nfdVar.P = !TextUtils.isEmpty(trim3) && nfdVar.y == null;
                nfdVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                f71 f71Var = nfdVar.d0;
                if (f71Var != null) {
                    f71Var.setEnabled(nfdVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && nfdVar.y == null && nfdVar.H == null) {
                    nfdVar.q0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: mfd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            nfd nfdVar2 = nfdVar;
                            switch (b4) {
                                case 0:
                                    nfdVar2.n0(i15, trim3);
                                    break;
                                default:
                                    nfdVar2.O = null;
                                    ica icaVar = nfdVar2.x;
                                    int i16 = i15;
                                    icaVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new pvc(nfdVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    nfdVar.O = runnable2;
                    cm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    nfdVar.a.k3.O(true);
                    final String str17 = nfdVar.H;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: mfd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                nfd nfdVar2 = nfdVar;
                                switch (b4) {
                                    case 0:
                                        nfdVar2.n0(i15, str17);
                                        break;
                                    default:
                                        nfdVar2.O = null;
                                        ica icaVar = nfdVar2.x;
                                        int i16 = i15;
                                        icaVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new pvc(nfdVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        nfdVar.O = runnable3;
                        cm.g3(runnable3, 300L);
                    }
                }
                nfdVar.w0(true);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yr6 yr6Var = (yr6) obj;
                vr6 vr6Var = yr6Var.y;
                if (yr6Var.x) {
                    yr6Var.removeCallbacks(vr6Var);
                    vr6Var.run();
                    break;
                }
                break;
            case 1:
                ys6 ys6Var = (ys6) obj;
                js6 js6Var = ys6Var.x0;
                if (ys6Var.w0) {
                    ys6Var.removeCallbacks(js6Var);
                    js6Var.run();
                    break;
                }
                break;
            case 7:
                me8 me8Var = (me8) obj;
                LinkedList linkedList = me8Var.c0;
                LinkedList linkedList2 = me8Var.b0;
                Drawable drawable = me8Var.a;
                if (drawable instanceof rt7) {
                    rt7 rt7Var = (rt7) drawable;
                    rt7Var.A = null;
                    rt7Var.A();
                    float f = rt7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        rt7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        rt7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            me8Var.a(rt7Var);
                            break;
                        } else {
                            linkedList2.offer(new w37((Object) this, z, (Object) rt7Var, (byte) 8));
                            linkedList.offer(Boolean.valueOf(z));
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                                Runnable runnable = (Runnable) linkedList2.get(i5);
                                if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                    arrayList.add(runnable);
                                    arrayList2.add(Integer.valueOf(i5));
                                }
                            }
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj2 = arrayList.get(i6);
                                i6++;
                                linkedList2.remove((Runnable) obj2);
                            }
                            int size2 = arrayList2.size();
                            while (i4 < size2) {
                                Object obj3 = arrayList2.get(i4);
                                i4++;
                                int intValue = ((Integer) obj3).intValue();
                                if (intValue < linkedList.size()) {
                                    linkedList.remove(intValue);
                                }
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        p7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 11:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                break;
            case 16:
                z2b z2bVar = (z2b) obj;
                z2bVar.s();
                searchListener = z2bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(z2bVar.s);
                    break;
                }
                break;
            case 20:
                o9c o9cVar = (o9c) obj;
                if (!o9cVar.J) {
                    o9cVar.g0(o9cVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((had) obj).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
