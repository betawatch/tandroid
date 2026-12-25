// default package

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av6 b;

    public /* synthetic */ vu6(av6 av6Var, byte b) {
        this.a = b;
        this.b = av6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final av6 av6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: xu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        c33 c33Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        av6 av6Var2 = av6Var;
                        switch (b3) {
                            case 0:
                                yu6 yu6Var = av6Var2.a;
                                HashMap hashMap = av6Var2.M;
                                ArrayList arrayList = av6Var2.K;
                                HashMap hashMap2 = av6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                c33 c33Var2 = new c33();
                                                String str = tL_help_country.name;
                                                c33Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                c33Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    c33Var2.a = str2;
                                                }
                                                c33Var2.c = tL_help_countryCode.country_code;
                                                c33Var2.d = tL_help_country.iso2;
                                                arrayList.add(c33Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(c33Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    bv6 bv6Var = av6Var2.m0;
                                    if (bv6Var.J == 2) {
                                        i = ((e) bv6Var).currentAccount;
                                        String i4 = an8.i(yuc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        c33Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = cq7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = bs1.n(1, list2);
                                                        if (string != null) {
                                                            c33Var = (c33) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    c33 c33Var3 = (c33) obj;
                                                                    if (Objects.equals(c33Var3.d, string)) {
                                                                        c33Var = c33Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c33Var = (c33) n;
                                                        }
                                                    } else {
                                                        c33Var = (c33) list2.get(0);
                                                    }
                                                    if (c33Var != null) {
                                                        yu6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                yu6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                av6Var2.Q = false;
                                bv6 bv6Var2 = av6Var2.m0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.i0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bv6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: xu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        c33 c33Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        av6 av6Var2 = av6Var;
                        switch (b32) {
                            case 0:
                                yu6 yu6Var = av6Var2.a;
                                HashMap hashMap = av6Var2.M;
                                ArrayList arrayList = av6Var2.K;
                                HashMap hashMap2 = av6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                c33 c33Var2 = new c33();
                                                String str = tL_help_country.name;
                                                c33Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                c33Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    c33Var2.a = str2;
                                                }
                                                c33Var2.c = tL_help_countryCode.country_code;
                                                c33Var2.d = tL_help_country.iso2;
                                                arrayList.add(c33Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(c33Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    bv6 bv6Var = av6Var2.m0;
                                    if (bv6Var.J == 2) {
                                        i = ((e) bv6Var).currentAccount;
                                        String i4 = an8.i(yuc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        c33Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = cq7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = bs1.n(1, list2);
                                                        if (string != null) {
                                                            c33Var = (c33) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    c33 c33Var3 = (c33) obj;
                                                                    if (Objects.equals(c33Var3.d, string)) {
                                                                        c33Var = c33Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c33Var = (c33) n;
                                                        }
                                                    } else {
                                                        c33Var = (c33) list2.get(0);
                                                    }
                                                    if (c33Var != null) {
                                                        yu6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                yu6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                av6Var2.Q = false;
                                bv6 bv6Var2 = av6Var2.m0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.i0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bv6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
