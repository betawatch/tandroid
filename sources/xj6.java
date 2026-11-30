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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xj6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0889 A[LOOP:4: B:414:0x081e->B:429:0x0889, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0869 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [ry2] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, wj6] */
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
        ry2 ry2Var;
        boolean z2;
        ry2 ry2Var2;
        String str3;
        ?? r6;
        ry2 ry2Var3;
        ry2 ry2Var4;
        ngc ngcVar;
        String obj;
        int indexOf;
        ngc ngcVar2;
        yz9 yz9Var;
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
                zj6 zj6Var = (zj6) this.b;
                HashMap hashMap = zj6Var.I;
                ArrayList arrayList = zj6Var.H;
                wj6 wj6Var = zj6Var.a;
                ?? r5 = zj6Var.b;
                if (!zj6Var.L) {
                    zj6Var.L = true;
                    String h = ka8.h(wj6Var.getText().toString(), false);
                    wj6Var.setText(h);
                    if (h.length() == 0) {
                        zj6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        zj6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = h.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = ef7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            ry2Var2 = (ry2) dp1.m(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i2 = 0;
                                                while (i2 < size) {
                                                    Object obj2 = arrayList.get(i2);
                                                    i2++;
                                                    r13 = (ry2) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            ry2Var2 = (ry2) list.get(0);
                                        }
                                        if (ry2Var2 == null) {
                                            String str5 = h.substring(i) + r5.getText().toString();
                                            wj6Var.setText(substring);
                                            str2 = str5;
                                            h = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    ry2Var2 = r13;
                                    if (ry2Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = h.substring(1) + r5.getText().toString();
                                h = h.substring(0, 1);
                                wj6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i3 = 0;
                        int i4 = 0;
                        ry2 ry2Var5 = null;
                        while (i4 < size2) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            ry2 ry2Var6 = (ry2) obj3;
                            if (ry2Var6.c.startsWith(h)) {
                                int i5 = i3 + 1;
                                if (ry2Var6.c.equals(h)) {
                                    if (ry2Var5 == null || !ry2Var5.c.equals(ry2Var6.c)) {
                                        i3 = i5;
                                    }
                                    ry2Var5 = ry2Var6;
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                        if (i3 == 1 && ry2Var5 != null && str2 == null) {
                            str2 = h.substring(ry2Var5.c.length()) + r5.getText().toString();
                            h = ry2Var5.c;
                            wj6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            ry2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ef7.e1().getString("phone_code_last_matched_" + h, null);
                            ry2 ry2Var7 = (ry2) dp1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj4 = arrayList.get(i6);
                                    i6++;
                                    ry2 ry2Var8 = (ry2) obj4;
                                    if (Objects.equals(ry2Var8.d, string2)) {
                                        ry2Var = ry2Var8;
                                        b = 0;
                                    }
                                }
                            }
                            ry2Var = ry2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            ry2Var = (ry2) list2.get(0);
                        }
                        if (ry2Var != null) {
                            zj6Var.K = true;
                            zj6Var.G = ry2Var;
                            zj6Var.u(h, ry2Var);
                            zj6Var.F = b;
                        } else {
                            zj6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            zj6Var.F = (byte) 2;
                        }
                        if (!z) {
                            wj6Var.setSelection(wj6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    zj6Var.L = z2;
                    break;
                }
                break;
            case 1:
                pj pjVar = pj.a;
                j97 j97Var = (j97) this.b;
                EditTextBoldCursor editTextBoldCursor = j97Var.p1;
                j97Var.H0((editable == null || editable.toString().isEmpty()) ? oj.j(0L, pjVar) : oj.i(editable.toString(), pjVar), false, false, true);
                j97Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 2:
                eo7 eo7Var = (eo7) this.b;
                HashMap hashMap2 = eo7Var.v1;
                ArrayList arrayList2 = eo7Var.u1;
                if (!eo7Var.x1) {
                    eo7Var.x1 = true;
                    String h2 = ka8.h(eo7Var.H1.getText().toString(), false);
                    eo7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        eo7Var.G0(null);
                        eo7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = h2.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        ry2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ef7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        ry2Var4 = (ry2) dp1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < size4) {
                                                    Object obj5 = arrayList2.get(i7);
                                                    i7++;
                                                    ry2 ry2Var9 = (ry2) obj5;
                                                    if (Objects.equals(ry2Var9.d, string3)) {
                                                        ry2Var4 = ry2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ry2Var4 = (ry2) list3.get(0);
                                    }
                                    if (ry2Var4 != null) {
                                        String str6 = h2.substring(i) + eo7Var.J1.getText().toString();
                                        eo7Var.H1.setText(substring2);
                                        str3 = str6;
                                        h2 = substring2;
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
                                str3 = h2.substring(1) + eo7Var.J1.getText().toString();
                                do7 do7Var = eo7Var.H1;
                                h2 = h2.substring(0, 1);
                                do7Var.setText(h2);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        ry2 ry2Var10 = null;
                        int i8 = 0;
                        int i9 = 0;
                        while (i9 < size5) {
                            Object obj6 = arrayList2.get(i9);
                            i9++;
                            ry2 ry2Var11 = (ry2) obj6;
                            if (ry2Var11.c.startsWith(h2)) {
                                i8++;
                                if (ry2Var11.c.equals(h2)) {
                                    ry2Var10 = ry2Var11;
                                }
                            }
                        }
                        if (i8 == 1 && ry2Var10 != null && str3 == null) {
                            str3 = h2.substring(ry2Var10.c.length()) + eo7Var.J1.getText().toString();
                            do7 do7Var2 = eo7Var.H1;
                            String str7 = ry2Var10.c;
                            do7Var2.setText(str7);
                            h2 = str7;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            ry2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ef7.e1().getString("phone_code_last_matched_" + h2, null);
                            ry2Var3 = (ry2) dp1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 < size6) {
                                        Object obj7 = arrayList2.get(i10);
                                        i10++;
                                        ry2 ry2Var12 = (ry2) obj7;
                                        if (Objects.equals(ry2Var12.d, string4)) {
                                            ry2Var3 = ry2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            ry2Var3 = (ry2) list4.get(0);
                        }
                        if (ry2Var3 != null) {
                            eo7Var.z1 = true;
                            eo7Var.H0(h2, ry2Var3);
                        } else {
                            eo7Var.G0(null);
                            eo7Var.J1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            do7 do7Var3 = eo7Var.H1;
                            do7Var3.setSelection(do7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            eo7Var.J1.requestFocus();
                            eo7Var.J1.setText(str3);
                            do7 do7Var4 = eo7Var.J1;
                            do7Var4.setSelection(do7Var4.length());
                        }
                    }
                    eo7Var.x1 = false;
                    eo7Var.M0();
                    break;
                }
                break;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                if (ep7Var.M) {
                    ep7Var.U0(editable.toString().trim());
                    break;
                }
                break;
            case 4:
                sw7 sw7Var = (sw7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!sw7Var.w1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    oj i11 = r15 == 0 ? oj.i(str, pj.b) : null;
                    if (r15 == 0) {
                        if (i11 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i11.b;
                        }
                    }
                    sw7Var.E0(j);
                    break;
                }
                break;
            case 5:
                k28 k28Var = (k28) this.b;
                if (k28Var.r.length() == 4 && qia.q == 0) {
                    k28Var.n(false);
                    break;
                }
                break;
            case 6:
                oc8 oc8Var = ((qc8) this.b).t0;
                if (oc8Var != null) {
                    oc8Var.l(editable);
                    break;
                }
                break;
            case 7:
                ik8 ik8Var = (ik8) this.b;
                int length = ik8Var.a.getText().length();
                fm0 fm0Var = ik8Var.I;
                int i12 = ik8Var.y;
                fm0Var.a(length > (i12 * 7) / 10, true);
                ik8Var.J.a(length > i12, true);
                ik8Var.f.l(Integer.toString(i12 - length), false);
                break;
            case 8:
                tz9 tz9Var = (tz9) this.b;
                ImageView imageView = tz9Var.b;
                xs0 xs0Var = tz9Var.d;
                byte b2 = xs0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                tz9Var.a(xs0Var.getText().toString());
                break;
            case 9:
                break;
            case 10:
                w3a w3aVar = (w3a) this.b;
                py pyVar = w3aVar.h;
                String obj8 = (pyVar.getText() == null || hl.K3(pyVar.getText(), null).length() == 0) ? null : pyVar.getText().toString();
                w3aVar.G.v(obj8, true, true);
                t4a t4aVar = w3aVar.n;
                if (t4aVar != null) {
                    t4aVar.L1(null);
                    w3aVar.n.M1(TextUtils.isEmpty(obj8), true);
                }
                if (pyVar != null) {
                    pyVar.clearAnimation();
                    pyVar.animate().translationX(0.0f).setInterpolator(v43.h).start();
                }
                w3aVar.b(false);
                break;
            case 11:
                ((j5a) this.b).l2 = editable.toString();
                j5a j5aVar = (j5a) this.b;
                if (!j5aVar.U1) {
                    String str8 = j5aVar.q2;
                    String str9 = j5aVar.l2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((j5a) this.b).b1();
                        j5a j5aVar2 = (j5a) this.b;
                        String str10 = j5aVar2.l2;
                        j5aVar2.p2 = str10 != null && str10.length() > 0;
                    }
                    j5a j5aVar3 = (j5a) this.b;
                    String str11 = j5aVar3.B2;
                    String str12 = j5aVar3.l2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((j5a) this.b).a1();
                        j5a j5aVar4 = (j5a) this.b;
                        String str13 = j5aVar4.l2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ef7.s1(((j5a) this.b).a).l4.Q.f)) {
                            z3 = true;
                        }
                        j5aVar4.w2 = z3;
                    }
                    h5a h5aVar = ((j5a) this.b).s2;
                    hl.r(h5aVar);
                    hl.e3(h5aVar, 400L);
                    h5a h5aVar2 = ((j5a) this.b).D2;
                    hl.r(h5aVar2);
                    hl.e3(h5aVar2, 400L);
                }
                ((j5a) this.b).j2.O(true);
                break;
            case 12:
                t6a t6aVar = (t6a) this.b;
                if (!t6aVar.h && (ngcVar = t6aVar.n) != null && editable != null) {
                    ngcVar.a(editable.toString());
                    break;
                }
                break;
            case 13:
                z7a z7aVar = (z7a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = z7aVar.m1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                z7aVar.F0(r3 == false ? oj.i(editable.toString(), z7aVar.y1.a) : oj.j(0L, z7aVar.y1.a), false, false, true);
                z7aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 14:
                break;
            case 15:
                rdb rdbVar = (rdb) this.b;
                if (!rdbVar.n && (ngcVar2 = rdbVar.r) != null && editable != null) {
                    ngcVar2.a(editable.toString());
                    break;
                }
                break;
            case 16:
                xib xibVar = (xib) this.b;
                vib vibVar = xibVar.c;
                if (vibVar != null && vibVar.getVisibility() == 0) {
                    xibVar.e();
                    break;
                }
                break;
            case 17:
                pnb pnbVar = (pnb) this.b;
                if (!pnbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    in inVar = pnbVar.n;
                    if (length2 > 16) {
                        inVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        inVar.setText("");
                    }
                    ngc ngcVar3 = pnbVar.x;
                    if (ngcVar3 != null) {
                        ngcVar3.a(trim);
                    }
                    a77 a77Var = pnbVar.r;
                    if (a77Var != null) {
                        a77Var.M1 = true;
                        pnbVar.d.z3(a77Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 18:
                vub vubVar = (vub) this.b;
                if (!vubVar.I) {
                    if (vubVar.a.length() <= 0) {
                        vubVar.d.setText(vubVar.H);
                        break;
                    } else {
                        String str14 = "https://" + vubVar.getMessagesController().N2 + "/addtheme/" + ((Object) vubVar.a.getText());
                        String a0 = xd6.a0("ThemeHelpLink", null, 2131743826, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) vubVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        vubVar.d.setText(TextUtils.concat(vubVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 19:
                String trim2 = editable.toString().trim();
                u1c u1cVar = (u1c) this.b;
                String str15 = u1cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    u1cVar.n = str;
                } else {
                    u1cVar.n = "";
                }
                if (!str15.equals(str)) {
                    x46 x46Var = new x46(1, null);
                    x46Var.a(u1cVar.n);
                    ne9 ne9Var = u1cVar.w;
                    if (ne9Var != null) {
                        ne9Var.b(x46Var, true);
                        break;
                    }
                }
                break;
            case 20:
                l4c l4cVar = (l4c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                l4cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    l4cVar.M = l4cVar.M.substring(1);
                }
                l4cVar.l(true);
                l4cVar.n();
                break;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                rac racVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    hl.r(racVar);
                    racVar.run();
                    break;
                }
                break;
            case 22:
                ufc ufcVar = (ufc) this.b;
                String obj9 = ufcVar.L.getText().toString();
                vfc vfcVar = ufcVar.M;
                int b3 = vfcVar.n1.getAdapter() == null ? 0 : vfcVar.n1.getAdapter().b();
                vfcVar.H0(obj9);
                if (TextUtils.isEmpty(obj9) && (yz9Var = vfcVar.n1) != null) {
                    xa9 adapter = yz9Var.getAdapter();
                    qa9 qa9Var = vfcVar.p1;
                    if (adapter != qa9Var) {
                        yz9 yz9Var2 = vfcVar.n1;
                        yz9Var2.X1 = false;
                        yz9Var2.Y1 = false;
                        yz9Var2.setAdapter(qa9Var);
                        yz9 yz9Var3 = vfcVar.n1;
                        yz9Var3.X1 = true;
                        yz9Var3.Y1 = false;
                        if (b3 == 0) {
                            vfcVar.K0(0);
                        }
                    }
                }
                vfcVar.u1.setVisibility(0);
                break;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    zfc zfcVar = usersSelectActivity.h;
                    if (zfcVar.n) {
                        zfcVar.n = false;
                        zfcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(xd6.M0(2131747946, null));
                    break;
                } else {
                    zfc zfcVar2 = usersSelectActivity.h;
                    boolean z4 = zfcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            zfcVar2.n = true;
                            zfcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(xd6.M0(2131747890, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 24:
                wrc wrcVar = (wrc) this.b;
                wrcVar.n = editable.toString();
                orc orcVar = wrcVar.L;
                if (orcVar != null) {
                    orcVar.invalidate();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                ((kyc) this.b).B0();
                break;
            case 27:
                final syc sycVar = (syc) this.b;
                ArrayList arrayList3 = sycVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = sycVar.L;
                if (runnable != null) {
                    hl.r(runnable);
                    sycVar.L = null;
                }
                if (sycVar.F != 0) {
                    sycVar.getConnectionsManager().cancelRequest(sycVar.F, true);
                    sycVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                sycVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                sycVar.E = str4;
                final int i13 = sycVar.K + 1;
                sycVar.K = i13;
                sycVar.M = !TextUtils.isEmpty(trim3) && sycVar.y == null;
                sycVar.x.g(null, true, false, false, false, 0L, false, 0, i13);
                d51 d51Var = sycVar.a0;
                if (d51Var != null) {
                    d51Var.setEnabled(sycVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && sycVar.y == null && sycVar.E == null) {
                    sycVar.i0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: ryc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            syc sycVar2 = sycVar;
                            switch (b4) {
                                case 0:
                                    sycVar2.f0(i13, trim3);
                                    break;
                                default:
                                    sycVar2.L = null;
                                    jz9 jz9Var = sycVar2.x;
                                    int i14 = i13;
                                    jz9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i14, 0L, new gxc(sycVar2, i14, (byte) 1));
                                    break;
                            }
                        }
                    };
                    sycVar.L = runnable2;
                    hl.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    sycVar.a.g3.O(true);
                    final String str17 = sycVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: ryc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                syc sycVar2 = sycVar;
                                switch (b4) {
                                    case 0:
                                        sycVar2.f0(i13, str17);
                                        break;
                                    default:
                                        sycVar2.L = null;
                                        jz9 jz9Var = sycVar2.x;
                                        int i14 = i13;
                                        jz9Var.h(str17, true, false, false, false, false, 0L, false, 0, i14, 0L, new gxc(sycVar2, i14, (byte) 1));
                                        break;
                                }
                            }
                        };
                        sycVar.L = runnable3;
                        hl.e3(runnable3, 300L);
                    }
                }
                sycVar.o0(true);
                break;
            case 28:
                azc azcVar = (azc) this.b;
                if (azcVar.K && !TextUtils.equals(editable, azcVar.L)) {
                    azcVar.K = false;
                }
                azcVar.p0();
                break;
            default:
                mzc mzcVar = (mzc) this.b;
                if (mzcVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && mzcVar.b()) {
                    mzcVar.setError(false);
                }
                mzcVar.e();
                mzcVar.d();
                if (mzcVar.a.hasFocus()) {
                    mzcVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = mzcVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        switch (this.a) {
            case 5:
                k28 k28Var = (k28) this.b;
                LinkedList linkedList = k28Var.W;
                LinkedList linkedList2 = k28Var.V;
                Drawable drawable = k28Var.a;
                if (drawable instanceof sj7) {
                    sj7 sj7Var = (sj7) drawable;
                    sj7Var.C = null;
                    sj7Var.x();
                    float f = sj7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        sj7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        sj7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            k28Var.a(sj7Var);
                            break;
                        } else {
                            linkedList2.offer(new bu6((Object) this, z, (Object) sj7Var, (byte) 7));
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
                                Object obj = arrayList.get(i6);
                                i6++;
                                linkedList2.remove((Runnable) obj);
                            }
                            int size2 = arrayList2.size();
                            while (i4 < size2) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                int intValue = ((Integer) obj2).intValue();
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
        n7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 9:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                break;
            case 14:
                cpa cpaVar = (cpa) obj;
                cpaVar.m();
                searchListener = cpaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(cpaVar.s);
                    break;
                }
                break;
            case 18:
                vub vubVar = (vub) obj;
                if (!vubVar.G) {
                    vubVar.Y(vubVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 25:
                ((ktc) obj).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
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
