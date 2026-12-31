// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x68 extends e implements ss7 {
    public TextView A0;
    public HashMap A1;
    public pte B0;
    public HashMap B1;
    public pte C0;
    public final HashMap C1;
    public iga D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public a01 F1;
    public TextView G0;
    public boolean G1;
    public tdd H;
    public TextView H0;
    public final e68 H1;
    public final duc I;
    public TextView I0;
    public String I1;
    public duc J;
    public j44 J0;
    public sr7 J1;
    public ArrayList K;
    public hse K0;
    public nw3 K1;
    public final guc L;
    public hse L0;
    public a01 L1;
    public final guc M;
    public ImageView M0;
    public byte M1;
    public led N;
    public TextView N0;
    public final iqa[] N1;
    public ahd O;
    public TextView O0;
    public bf O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ex2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ex2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public pte V;
    public s12 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public cse Y;
    public final ArrayList Y0;
    public cse Z;
    public final HashMap Z0;
    public String a;
    public cse a0;
    public final HashMap a1;
    public final int b;
    public pte b0;
    public final HashMap b1;
    public long c;
    public EditTextBoldCursor[] c0;
    public HashMap c1;
    public final String d;
    public ViewGroup[] d0;
    public boolean d1;
    public final String e;
    public EditTextBoldCursor[] e0;
    public boolean e1;
    public boolean f;
    public ScrollView f0;
    public long f1;
    public LinearLayout g0;
    public byte[] g1;
    public final String h;
    public LinearLayout h0;
    public String h1;
    public LinearLayout i0;
    public byte[] i1;
    public LinearLayout j0;
    public boolean j1;
    public LinearLayout k0;
    public boolean k1;
    public LinearLayout l0;
    public x68 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public xi5 n0;
    public m2a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public iga p0;
    public m2a p1;
    public iga q0;
    public m2a q1;
    public final String r;
    public hse r0;
    public final HashMap r1;
    public String s;
    public hse s0;
    public final HashMap s1;
    public hse t0;
    public final HashMap t1;
    public hse u0;
    public final HashMap u1;
    public pte v0;
    public final HashMap v1;
    public String w;
    public int w0;
    public final HashMap w1;
    public String x;
    public final boolean[] x0;
    public final HashMap x1;
    public final int[] y;
    public boolean y0;
    public final HashMap y1;
    public boolean z0;
    public final HashMap z1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public x68(int i, long j, String str, String str2, String str3, String str4, String str5, tdd tddVar, led ledVar) {
        this(i, tddVar, ledVar, (duc) null, (guc) null, (duc) null, (guc) null, (HashMap) null, (HashMap) null);
        int i2;
        String q1;
        String str6;
        String str7;
        String str8;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.h = str;
        this.r = str2;
        this.n = str5;
        if (i != 0 || tddVar.errors.isEmpty()) {
            return;
        }
        try {
            Collections.sort(tddVar.errors, new ey6(this));
            int size = tddVar.errors.size();
            int i3 = 0;
            while (i3 < size) {
                huc hucVar = tddVar.errors.get(i3);
                byte[] bArr = null;
                if (hucVar instanceof muc) {
                    muc mucVar = (muc) hucVar;
                    q1 = q1(mucVar.type);
                    str6 = mucVar.text;
                    bArr = mucVar.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (hucVar instanceof nuc) {
                    nuc nucVar = (nuc) hucVar;
                    q1 = q1(nucVar.type);
                    str6 = nucVar.text;
                    bArr = nucVar.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (hucVar instanceof ouc) {
                    ouc oucVar = (ouc) hucVar;
                    q1 = q1(oucVar.type);
                    str6 = oucVar.text;
                    bArr = oucVar.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (hucVar instanceof puc) {
                        puc pucVar = (puc) hucVar;
                        q1 = q1(pucVar.type);
                        str6 = pucVar.text;
                        bArr = pucVar.file_hash;
                        str7 = null;
                    } else if (hucVar instanceof quc) {
                        quc qucVar = (quc) hucVar;
                        q1 = q1(qucVar.type);
                        str6 = qucVar.text;
                        str7 = null;
                    } else {
                        if (hucVar instanceof kuc) {
                            kuc kucVar = (kuc) hucVar;
                            q1 = q1(kucVar.type);
                            str6 = kucVar.text;
                            bArr = kucVar.file_hash;
                            str7 = null;
                        } else if (hucVar instanceof luc) {
                            luc lucVar = (luc) hucVar;
                            q1 = q1(lucVar.type);
                            str6 = lucVar.text;
                            str7 = null;
                        } else if (hucVar instanceof iuc) {
                            iuc iucVar = (iuc) hucVar;
                            q1 = q1(iucVar.type);
                            str6 = iucVar.text;
                            bArr = iucVar.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (hucVar instanceof juc) {
                                juc jucVar = (juc) hucVar;
                                int i4 = 0;
                                while (i4 < tddVar.values.size()) {
                                    qtc qtcVar = tddVar.values.get(i4).data;
                                    if (qtcVar == null || !Arrays.equals(qtcVar.data_hash, jucVar.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        q1 = q1(jucVar.type);
                                        str6 = jucVar.text;
                                        String str9 = jucVar.field;
                                        bArr = jucVar.data_hash;
                                        str7 = str9;
                                        str8 = "data";
                                    }
                                }
                            }
                            i2 = size;
                            i3++;
                            size = i2;
                        }
                        str8 = "files";
                    }
                    str8 = "translation";
                }
                HashMap hashMap = (HashMap) this.y1.get(q1);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    i2 = size;
                    this.y1.put(q1, hashMap);
                    this.z1.put(q1, str6);
                } else {
                    i2 = size;
                }
                String encodeToString = bArr != null ? Base64.encodeToString(bArr, 2) : "";
                switch (str8.hashCode()) {
                    case -1840647503:
                        if (!str8.equals("translation")) {
                            break;
                        } else if (bArr == null) {
                            hashMap.put("translation_all", str6);
                            break;
                        } else {
                            hashMap.put("translation" + encodeToString, str6);
                            break;
                        }
                    case -906020504:
                        if (!str8.equals("selfie")) {
                            break;
                        } else {
                            hashMap.put("selfie" + encodeToString, str6);
                            break;
                        }
                    case 3076010:
                        if (str8.equals("data") && str7 != null) {
                            hashMap.put(str7, str6);
                            break;
                        }
                        break;
                    case 97434231:
                        if (!str8.equals("files")) {
                            break;
                        } else if (bArr == null) {
                            hashMap.put("files_all", str6);
                            break;
                        } else {
                            hashMap.put("files" + encodeToString, str6);
                            break;
                        }
                    case 97705513:
                        if (!str8.equals("front")) {
                            break;
                        } else {
                            hashMap.put("front" + encodeToString, str6);
                            break;
                        }
                    case 329856746:
                        if (!str8.equals("error_all")) {
                            break;
                        } else {
                            hashMap.put("error_all", str6);
                            break;
                        }
                    case 1099846370:
                        if (!str8.equals("reverse")) {
                            break;
                        } else {
                            hashMap.put("reverse" + encodeToString, str6);
                            break;
                        }
                }
                i3++;
                size = i2;
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a1(byte[] bArr, Long l) {
        if (bArr == null || bArr.length != 32) {
            return false;
        }
        int i = 0;
        for (byte b : bArr) {
            i += b & 255;
        }
        if (i % ws7.d4 != 239) {
            return false;
        }
        return l == null || Utilities.g(Utilities.o((long) bArr.length, bArr, 0)) == l.longValue();
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    bwe.l(editTextBoldCursor, 30, ave.A6, null);
                    if (z) {
                        bwe.l(editTextBoldCursor, 34, ave.B6, null);
                        bwe.l(editTextBoldCursor, 35, ave.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            bwe.F(editTextBoldCursor, ave.e6, ave.f6, ave.j7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String i1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr2 == null || bArr2.length != 32 || bArr3 == null || bArr3.length != 32) {
            return null;
        }
        byte[] s = Utilities.s(bArr2, bArr3);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        int length = bArr.length;
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
        if (!Arrays.equals(Utilities.o(length, bArr6, 0), bArr3)) {
            return null;
        }
        int i = bArr6[0] & 255;
        return new String(bArr6, i, length - i);
    }

    public static String o1(m2a m2aVar) {
        byte[] bArr;
        if (m2aVar == null) {
            return "";
        }
        stc stcVar = m2aVar.b;
        if (stcVar != null && (bArr = stcVar.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = m2aVar.f;
        return bArr2 != null ? Base64.encodeToString(bArr2, 2) : "";
    }

    public static int p1(String str) {
        str.getClass();
        switch (str) {
            case "residence_country_code":
                return 26;
            case "last_name_native":
            case "last_name":
                return 22;
            case "gender":
                return 24;
            case "street_line1":
                return 29;
            case "street_line2":
                return 30;
            case "first_name":
            case "first_name_native":
                return 20;
            case "city":
                return 32;
            case "state":
                return 33;
            case "middle_name":
            case "middle_name_native":
                return 21;
            case "expiry_date":
                return 28;
            case "document_no":
                return 27;
            case "birth_date":
                return 23;
            case "country_code":
                return 25;
            case "post_code":
                return 31;
            default:
                return 100;
        }
    }

    public static String q1(suc sucVar) {
        return sucVar == suc.r ? "personal_details" : sucVar == suc.h ? "passport" : sucVar == suc.f ? "internal_passport" : sucVar == suc.c ? "driver_license" : sucVar == suc.e ? "identity_card" : sucVar == suc.y ? "utility_bill" : sucVar == suc.a ? "address" : sucVar == suc.b ? "bank_statement" : sucVar == suc.w ? "rental_agreement" : sucVar == suc.x ? "temporary_registration" : sucVar == suc.n ? "passport_registration" : sucVar == suc.d ? "email" : sucVar == suc.s ? "phone" : "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % ws7.d4;
        if (i3 != 239) {
            int i4 = ws7.O3 - i3;
            int nextInt = Utilities.b.nextInt(32);
            int i5 = (bArr[nextInt] & 255) + i4;
            if (i5 < 255) {
                i5 += ws7.d4;
            }
            bArr[nextInt] = (byte) (i5 % ws7.d4);
        }
        return bArr;
    }

    public static String s1(suc sucVar) {
        return sucVar == suc.h ? rf6.M0(2131754671, null) : sucVar == suc.c ? rf6.M0(2131754676, null) : sucVar == suc.e ? rf6.M0(2131754673, null) : sucVar == suc.y ? rf6.M0(2131754666, null) : sucVar == suc.b ? rf6.M0(2131754677, null) : sucVar == suc.w ? rf6.M0(2131754668, null) : sucVar == suc.f ? rf6.M0(2131754672, null) : sucVar == suc.n ? rf6.M0(2131754670, null) : sucVar == suc.x ? rf6.M0(2131754667, null) : sucVar == suc.s ? rf6.M0(2131754669, null) : sucVar == suc.d ? rf6.M0(2131754675, null) : "";
    }

    public static boolean v1(suc sucVar) {
        return sucVar == suc.y || sucVar == suc.b || sucVar == suc.n || sucVar == suc.x || sucVar == suc.w;
    }

    public static boolean w1(suc sucVar) {
        return sucVar == suc.c || sucVar == suc.h || sucVar == suc.f || sucVar == suc.e;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 17), new v58(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        alertDialog$Builder.g(rf6.M0(2131745598, null), new u58(this, (byte) 4));
        String M0 = rf6.M0(2131745599, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131745601, null);
        showDialog(bfVar);
    }

    public final void B1() {
        nef nefVar = new nef(this.currentAccount, 0, this.N);
        nefVar.b0 = true;
        presentFragment(nefVar);
    }

    public final /* synthetic */ void C1(mgd mgdVar) {
        led ledVar = this.N;
        ledVar.email_unconfirmed_pattern = mgdVar.email_pattern;
        presentFragment(new nef(this.currentAccount, 4, ledVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        duc ducVar;
        duc ducVar2;
        duc ducVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            cuc cucVar = this.H.required_types.get(i3);
            if (cucVar instanceof duc) {
                ducVar = (duc) cucVar;
            } else {
                if (cucVar instanceof euc) {
                    euc eucVar = (euc) cucVar;
                    if (eucVar.types.isEmpty()) {
                        continue;
                    } else {
                        cuc cucVar2 = eucVar.types.get(0);
                        if (cucVar2 instanceof duc) {
                            duc ducVar4 = (duc) cucVar2;
                            int size2 = eucVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    ducVar = ducVar4;
                                    break;
                                }
                                cuc cucVar3 = eucVar.types.get(i4);
                                if (cucVar3 instanceof duc) {
                                    duc ducVar5 = (duc) cucVar3;
                                    if (t1(ducVar5, true) != null) {
                                        ducVar = ducVar5;
                                        break;
                                    }
                                }
                                i4++;
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    continue;
                }
            }
            guc t1 = t1(ducVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                w68 w68Var = (w68) hashMap2.get(ducVar);
                if (w68Var == null && (ducVar2 = (duc) hashMap.get(ducVar)) != null) {
                    w68Var = (w68) hashMap2.get(ducVar2);
                }
                pm.E3(w68Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(ducVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                w68 w68Var2 = (w68) hashMap2.get(ducVar);
                if (w68Var2 == null && (ducVar3 = (duc) hashMap.get(ducVar)) != null) {
                    w68Var2 = (w68) hashMap2.get(ducVar3);
                }
                pm.E3(w68Var2);
                return;
            }
            boolean z = ducVar.selfie_required;
            boolean z2 = ducVar.translation_required;
            f68 f68Var = new f68();
            f68Var.a = t1;
            f68Var.b = z;
            f68Var.c = z2;
            arrayList2.add(f68Var);
        }
        Y1(false, true);
        mvd mvdVar = new mvd();
        mvdVar.value_hashes = new ArrayList<>();
        mvdVar.bot_id = this.c;
        mvdVar.scope = this.h;
        String str = this.r;
        mvdVar.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            f68 f68Var2 = (f68) arrayList2.get(i5);
            guc gucVar = f68Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            ztc ztcVar = gucVar.plain_data;
            if (ztcVar == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    qtc qtcVar = gucVar.data;
                    if (qtcVar != null) {
                        byte[] j1 = j1(qtcVar.secret, qtcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(gucVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (gucVar.files.isEmpty()) {
                        i = size3;
                        i2 = i5;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = gucVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            stc stcVar = (stc) gucVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(stcVar.secret, stcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(stcVar.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(j12, 2));
                                    jSONArray.put(jSONObject4);
                                    i6++;
                                    size4 = i7;
                                    size3 = i;
                                    i5 = i2;
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i = size3;
                        i2 = i5;
                        jSONObject3.put("files", jSONArray);
                    }
                    rtc rtcVar = gucVar.front_side;
                    if (rtcVar instanceof stc) {
                        stc stcVar2 = (stc) rtcVar;
                        byte[] j13 = j1(stcVar2.secret, stcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(stcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    rtc rtcVar2 = gucVar.reverse_side;
                    if (rtcVar2 instanceof stc) {
                        stc stcVar3 = (stc) rtcVar2;
                        byte[] j14 = j1(stcVar3.secret, stcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(stcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (f68Var2.b) {
                        rtc rtcVar3 = gucVar.selfie;
                        if (rtcVar3 instanceof stc) {
                            stc stcVar4 = (stc) rtcVar3;
                            byte[] j15 = j1(stcVar4.secret, stcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(stcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (f68Var2.c && !gucVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = gucVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            stc stcVar5 = (stc) gucVar.translation.get(i8);
                            byte[] j16 = j1(stcVar5.secret, stcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(stcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(gucVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                ruc rucVar = new ruc();
                rucVar.type = gucVar.type;
                rucVar.hash = gucVar.hash;
                mvdVar.value_hashes.add(rucVar);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (ztcVar instanceof auc) {
            } else if (ztcVar instanceof buc) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            ruc rucVar2 = new ruc();
            rucVar2.type = gucVar.type;
            rucVar2.hash = gucVar.hash;
            mvdVar.value_hashes.add(rucVar2);
            i5 = i2 + 1;
            arrayList2 = arrayList;
            size3 = i;
        }
        JSONObject jSONObject9 = new JSONObject();
        try {
            jSONObject9.put("secure_data", jSONObject);
        } catch (Exception unused5) {
        }
        Object obj = this.d;
        if (obj != null) {
            try {
                jSONObject9.put("payload", obj);
            } catch (Exception unused6) {
            }
        }
        Object obj2 = this.e;
        if (obj2 != null) {
            try {
                jSONObject9.put("nonce", obj2);
            } catch (Exception unused7) {
            }
        }
        hm2 l1 = l1(pm.k1(jSONObject9.toString()));
        ptc ptcVar = new ptc();
        mvdVar.credentials = ptcVar;
        ptcVar.hash = (byte[]) l1.e;
        ptcVar.data = (byte[]) l1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            mvdVar.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            qe4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(mvdVar, new v58(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        umc umcVar;
        uwd uwdVar = new uwd();
        if (z) {
            c = this.S0;
        } else {
            if (!(this.N.current_algo instanceof vmc)) {
                bArr = null;
                o68 o68Var = new o68(this, z, bArr, uwdVar, str);
                led ledVar = this.N;
                umcVar = ledVar.current_algo;
                if (umcVar instanceof vmc) {
                    jxb jxbVar = new jxb();
                    jxbVar.text = "PASSWORD_HASH_INVALID";
                    o68Var.run(null, jxbVar);
                    return;
                }
                t0c d = k8i.d(bArr, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
                uwdVar.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(uwdVar, o68Var, 10), this.classGuid);
                    return;
                } else {
                    jxb jxbVar2 = new jxb();
                    jxbVar2.text = "ALGO_INVALID";
                    o68Var.run(null, jxbVar2);
                    return;
                }
            }
            c = k8i.c(pm.k1(str), (vmc) this.N.current_algo);
        }
        bArr = c;
        o68 o68Var2 = new o68(this, z, bArr, uwdVar, str);
        led ledVar2 = this.N;
        umcVar = ledVar2.current_algo;
        if (umcVar instanceof vmc) {
        }
    }

    public final /* synthetic */ void F1(m2a m2aVar, int i) {
        String str = m2aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            m2a m2aVar2 = this.n1;
            if (m2aVar2 != null) {
                v68 v68Var = (v68) hashMap.remove(m2aVar2);
                if (v68Var != null) {
                    this.k0.removeView(v68Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            m2a m2aVar3 = this.p1;
            if (m2aVar3 != null) {
                v68 v68Var2 = (v68) hashMap.remove(m2aVar3);
                if (v68Var2 != null) {
                    this.i0.removeView(v68Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            m2a m2aVar4 = this.q1;
            if (m2aVar4 != null) {
                v68 v68Var3 = (v68) hashMap.remove(m2aVar4);
                if (v68Var3 != null) {
                    this.j0.removeView(v68Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, m2aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        le4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(m2aVar, i);
        e2(i);
    }

    public final /* synthetic */ void G1(jxb jxbVar, String str, a01 a01Var, TLObject tLObject, gyd gydVar) {
        if (jxbVar != null) {
            sk.c0(this.currentAccount, jxbVar, this, gydVar, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        x68 x68Var = new x68(7, this.H, this.N, this.I, (guc) null, (duc) null, (guc) null, hashMap, (HashMap) null);
        x68Var.currentAccount = this.currentAccount;
        x68Var.i1 = this.i1;
        x68Var.g1 = this.g1;
        x68Var.F1 = a01Var;
        x68Var.O = (ahd) tLObject;
        presentFragment(x68Var, true);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new twd(), new v58(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        bf bfVar = this.O1;
        if (bfVar == null) {
            return;
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.O1 != null) {
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.O1 = bfVar;
        bfVar.m0 = false;
        bfVar.show();
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        pm.E3(view);
        T1(view);
    }

    public final void L1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.c0[0].setText("");
        }
        pm.E3(this.c0[0]);
    }

    public final void M1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.c0[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                L1(false);
                return;
            }
            Y1(true, true);
        }
        Utilities.e.b(new pv6((Object) this, z, (Object) obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        suc sucVar = suc.s;
        if (u1(sucVar)) {
            arrayList.add(rf6.M0(2131754669, null));
            arrayList2.add(sucVar);
        }
        suc sucVar2 = suc.d;
        if (u1(sucVar2)) {
            arrayList.add(rf6.M0(2131754675, null));
            arrayList2.add(sucVar2);
        }
        suc sucVar3 = suc.r;
        if (u1(sucVar3)) {
            arrayList.add(rf6.M0(2131754674, null));
            arrayList2.add(sucVar3);
        }
        suc sucVar4 = suc.h;
        if (u1(sucVar4)) {
            arrayList.add(rf6.M0(2131754671, null));
            arrayList2.add(sucVar4);
        }
        suc sucVar5 = suc.f;
        if (u1(sucVar5)) {
            arrayList.add(rf6.M0(2131754672, null));
            arrayList2.add(sucVar5);
        }
        suc sucVar6 = suc.n;
        if (u1(sucVar6)) {
            arrayList.add(rf6.M0(2131754670, null));
            arrayList2.add(sucVar6);
        }
        suc sucVar7 = suc.x;
        if (u1(sucVar7)) {
            arrayList.add(rf6.M0(2131754667, null));
            arrayList2.add(sucVar7);
        }
        suc sucVar8 = suc.e;
        if (u1(sucVar8)) {
            arrayList.add(rf6.M0(2131754673, null));
            arrayList2.add(sucVar8);
        }
        suc sucVar9 = suc.c;
        if (u1(sucVar9)) {
            arrayList.add(rf6.M0(2131754676, null));
            arrayList2.add(sucVar9);
        }
        suc sucVar10 = suc.a;
        if (u1(sucVar10)) {
            arrayList.add(rf6.M0(2131754678, null));
            arrayList2.add(sucVar10);
        }
        suc sucVar11 = suc.y;
        if (u1(sucVar11)) {
            arrayList.add(rf6.M0(2131754666, null));
            arrayList2.add(sucVar11);
        }
        suc sucVar12 = suc.b;
        if (u1(sucVar12)) {
            arrayList.add(rf6.M0(2131754677, null));
            arrayList2.add(sucVar12);
        }
        suc sucVar13 = suc.w;
        if (u1(sucVar13)) {
            arrayList.add(rf6.M0(2131754668, null));
            arrayList2.add(sucVar13);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131747028, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new cj((Object) this, arrayList2, (byte) 7));
        showDialog(bfVar);
    }

    public final void O1() {
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.W0;
        ArrayList arrayList = this.m1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            X1(rf6.M0(R.string.AppName, null), rf6.a0("PassportUploadMaxReached", null, 2131746983, rf6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        s12 s12Var = this.V0;
        byte b2 = this.W0;
        s12Var.b3 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.o1.size();
            }
            s12Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.C0();
            this.V0.u0();
            showDialog(this.V0);
        }
        size = arrayList.size();
        i = 20 - size;
        s12Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        this.V0.u0();
        showDialog(this.V0);
    }

    public final void P1(duc ducVar, duc ducVar2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        suc sucVar = ducVar.type;
        suc sucVar2 = ducVar2 != null ? ducVar2.type : null;
        int i = sucVar == suc.r ? 1 : sucVar == suc.a ? 2 : sucVar == suc.s ? 3 : sucVar == suc.d ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.y1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(q1(sucVar)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(q1(sucVar2));
            guc t1 = t1(ducVar, false);
            guc t12 = t1(ducVar2, false);
            HashMap hashMap6 = hashMap4;
            tdd tddVar = this.H;
            int i2 = i;
            led ledVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(ducVar);
            if (ducVar2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(ducVar2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            x68 x68Var = new x68(i2, tddVar, ledVar, ducVar, t1, ducVar2, t12, hashMap8, hashMap2);
            x68Var.F1 = new a01(this, sucVar, z, size);
            x68Var.currentAccount = this.currentAccount;
            x68Var.i1 = this.i1;
            x68Var.g1 = this.g1;
            x68Var.c = this.c;
            x68Var.A1 = hashMap6;
            x68Var.z0 = z;
            x68Var.B1 = hashMap;
            x68Var.K = arrayList;
            if (i2 == 4) {
                x68Var.h1 = this.h1;
            }
            presentFragment(x68Var);
        }
    }

    public final void Q0(final m2a m2aVar, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.n1 = m2aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(m2aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = m2aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = m2aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(m2aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final v68 v68Var = new v68(this, getParentActivity());
        v68Var.setTag(m2aVar);
        rq9 L0 = ave.L0(true);
        xve M = bwe.M(ave.X5);
        xve M2 = bwe.M(ave.c6);
        v68Var.setBackground(L0);
        bwe.j(v68Var, L0, M, M2, null);
        this.r1.put(m2aVar, v68Var);
        String o1 = o1(m2aVar);
        if (i == 1) {
            M0 = rf6.M0(2131746995, null);
            this.k0.addView(v68Var, g2i.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = rf6.M0(2131753901, null);
            this.l0.addView(v68Var, g2i.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            suc sucVar = this.J.type;
            M0 = (sucVar == suc.h || sucVar == suc.f) ? rf6.M0(2131747042, null) : rf6.M0(2131747100, null);
            this.i0.addView(v68Var, g2i.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = rf6.M0(2131747004, null);
            this.j0.addView(v68Var, g2i.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = rf6.M0(2131753901, null);
            this.h0.addView(v68Var, g2i.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = v68Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = rf6.v(m2aVar.b.date);
        } else {
            bwe.X(textView, ave.j7, null);
            this.C1.put(str, "");
        }
        v68Var.a.setText(M0);
        textView.setText(v);
        wf0 wf0Var = v68Var.c;
        wf0Var.getClass();
        tq5 tq5Var = new tq5();
        tq5Var.h = m2aVar;
        wf0Var.l(tq5Var, "48_48", null, null, null, null, 0, null);
        v68Var.f = m2aVar;
        v68Var.a(false);
        v68Var.setOnClickListener(new lb(this, i, b));
        final String str2 = str;
        v68Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: w58
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final x68 x68Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                final byte b2 = i;
                bf bfVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    bfVar.X = rf6.M0(2131747114, null);
                } else {
                    bfVar.X = rf6.M0(2131747116, null);
                }
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.V = rf6.M0(R.string.AppName, null);
                String M02 = rf6.M0(2131747363, null);
                final v68 v68Var2 = v68Var;
                final m2a m2aVar2 = m2aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new te() { // from class: y58
                    @Override // te
                    public final void q(bf bfVar2, int i2) {
                        x68Var.x1(m2aVar2, b2, v68Var2, str3);
                    }
                });
                x68Var.showDialog(bfVar);
                return true;
            }
        });
    }

    public final void Q1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = pm.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.U0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void R0(stc stcVar, int i) {
        byte[] bArr = stcVar.secret;
        byte[] bArr2 = stcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new m2a(new n2a(bArr3, bArr4), stcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == suc.r) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i < editTextBoldCursorArr.length) {
                    if (i != 5 && i != 8 && i != 4 && i != 6 && editTextBoldCursorArr[i].length() > 0) {
                        z = false;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            z2 = z;
        }
        Utilities.e.b(new vv6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rtc rtcVar = (rtc) arrayList.get(i);
            if (rtcVar instanceof stc) {
                R0((stc) rtcVar, 0);
            }
        }
    }

    public final void S1(duc ducVar) {
        if (ducVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (ducVar.type == this.H.values.get(i).type) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w68 T0(Context context, duc ducVar, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        duc ducVar2;
        String str4;
        duc ducVar3;
        String str5;
        guc t1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        w68 w68Var = new w68(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        w68Var.a = textView;
        duc ducVar4 = null;
        bwe.X(textView, ave.A6, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        boolean z3 = rf6.a0;
        w68Var.addView(textView, g2i.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        w68Var.b = textView2;
        bwe.X(textView2, ave.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = rf6.a0;
        w68Var.addView(textView2, g2i.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        w68Var.c = imageView;
        bwe.s(imageView, ave.vi, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        w68Var.addView(imageView, g2i.d(-2, -2.0f, (rf6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        rq9 L0 = ave.L0(true);
        xve M = bwe.M(ave.X5);
        xve M2 = bwe.M(ave.c6);
        w68Var.setBackground(L0);
        bwe.j(w68Var, L0, M, M2, null);
        suc sucVar = ducVar.type;
        if (sucVar == suc.r) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = rf6.M0(2131747023, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = s1(((duc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = rf6.a0("PassportTwoDocuments", null, 2131746986, s1(((duc) arrayList.get(0)).type), s1(((duc) arrayList.get(1)).type));
                    }
                }
                M02 = rf6.M0(2131747097, null);
            }
            w68Var.a(M02, !z2);
        } else if (sucVar == suc.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = rf6.M0(2131747134, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = s1(((duc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = rf6.a0("PassportTwoDocuments", null, 2131746986, s1(((duc) arrayList.get(0)).type), s1(((duc) arrayList.get(1)).type));
                    }
                }
                M0 = rf6.M0(2131747005, null);
            }
            w68Var.a(M0, !z2);
        } else if (sucVar == suc.s) {
            w68Var.a(rf6.M0(2131747020, null), !z2);
        } else if (sucVar == suc.d) {
            w68Var.a(rf6.M0(2131747107, null), !z2);
        }
        LinearLayout linearLayout = this.g0;
        if (i == 8) {
            linearLayout.addView(w68Var, linearLayout.getChildCount() - 5, g2i.o(-1, -2));
        } else {
            linearLayout.addView(w68Var, g2i.o(-1, -2));
        }
        w68Var.setOnClickListener(new q73(this, ducVar, arrayList, z));
        this.u1.put(ducVar, w68Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.t1;
        hashMap2.put(ducVar, hashMap);
        guc t12 = t1(ducVar, false);
        if (t12 != null) {
            ztc ztcVar = t12.plain_data;
            if (ztcVar instanceof auc) {
                str = ((auc) ztcVar).email;
            } else if (ztcVar instanceof buc) {
                str = ((buc) ztcVar).phone;
            } else {
                qtc qtcVar = t12.data;
                if (qtcVar != null) {
                    str2 = i1(qtcVar.data, j1(qtcVar.secret, qtcVar.data_hash), t12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        ducVar2 = ducVar;
                        str4 = str2;
                        ducVar3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            duc ducVar5 = (duc) arrayList.get(i3);
                            hashMap2.put(ducVar5, new HashMap());
                            this.v1.put(ducVar5, ducVar);
                            String str7 = str;
                            if (!z5 && (t1 = t1(ducVar5, false)) != null) {
                                qtc qtcVar2 = t1.data;
                                if (qtcVar2 != null) {
                                    str6 = i1(qtcVar2.data, j1(qtcVar2.secret, qtcVar2.data_hash), t1.data.data_hash);
                                }
                                ducVar4 = ducVar5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (ducVar4 == null) {
                            ducVar4 = (duc) arrayList.get(0);
                        }
                        ducVar2 = ducVar;
                        str4 = str2;
                        str5 = str6;
                        ducVar3 = ducVar4;
                    }
                    W1(ducVar2, str3, str4, ducVar3, str5, z, size);
                    return w68Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            ducVar2 = ducVar;
            str4 = str2;
            ducVar3 = null;
            str5 = null;
            W1(ducVar2, str3, str4, ducVar3, str5, z, size);
            return w68Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        ducVar2 = ducVar;
        str4 = str2;
        ducVar3 = null;
        str5 = null;
        W1(ducVar2, str3, str4, ducVar3, str5, z, size);
        return w68Var;
    }

    public final void T1(View view) {
        while (view != null) {
            if (this.g0.indexOfChild(view) >= 0) {
                this.f0.smoothScrollTo(0, view.getTop() - ((this.f0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
            view = (View) view.getParent();
        }
    }

    public final void U0(ArrayList arrayList) {
        this.o1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rtc rtcVar = (rtc) arrayList.get(i);
            if (rtcVar instanceof stc) {
                R0((stc) rtcVar, 4);
            }
        }
    }

    public final void U1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            switch (str) {
                case "residence_country_code":
                    this.w = str2;
                    CharSequence charSequence3 = (String) this.c1.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case "gender":
                    if (!"male".equals(str2)) {
                        if ("female".equals(str2)) {
                            this.x = str2;
                            editTextBoldCursor.setText(rf6.M0(2131747101, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(rf6.M0(2131747040, null));
                        break;
                    }
                    break;
                case "expiry_date":
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.A(split[2]).intValue();
                            iArr[1] = Utilities.A(split[1]).intValue();
                            iArr[2] = Utilities.A(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(rf6.M0(2131747026, null));
                    break;
                case "country_code":
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.c1.get(str2);
                    if (charSequence4 != null) {
                        editTextBoldCursor.setText(charSequence4);
                        break;
                    }
                    break;
                default:
                    editTextBoldCursor.setText(str2);
                    break;
            }
        }
        HashMap hashMap2 = this.A1;
        HashMap hashMap3 = this.C1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.B1;
        if (hashMap4 == null || (charSequence = (String) hashMap4.get(str)) == null) {
            return;
        }
        editTextBoldCursor.setErrorText(charSequence);
        hashMap3.put(str, editTextBoldCursor.getText().toString());
    }

    public final void V0(boolean z) {
        if (this.k1) {
            return;
        }
        String str = this.n;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = this.b;
        if (isEmpty) {
            if (this.G1) {
                if (z || (!this.j1 && (i == 5 || i == 0))) {
                    getParentActivity().setResult(z ? -1 : 0);
                }
                this.k1 = true;
                return;
            }
            return;
        }
        if (z) {
            j4h.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.j1 && (i == 5 || i == 0)) {
            j4h.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.k1 = true;
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        iqa[] iqaVarArr = this.N1;
        iqa iqaVar = iqaVarArr[b];
        iqa iqaVar2 = iqaVarArr[i];
        this.M1 = i;
        byte b2 = 0;
        iqaVar2.m(bundle, false);
        iqaVar2.j();
        if (!z) {
            iqaVar2.setTranslationX(0.0f);
            iqaVar2.setVisibility(0);
            if (iqaVar != iqaVar2) {
                iqaVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = pm.q;
        iqaVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(iqaVar, "translationX", -point.x), ObjectAnimator.ofFloat(iqaVar2, "translationX", 0.0f));
        animatorSet.addListener(new j68((Object) iqaVar2, (View) iqaVar, b2));
        animatorSet.start();
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str == null || str.equals(n1())) {
            return false;
        }
        byte b = 1;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(rf6.M0(2131747112, null), new u58(this, b));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            String M0 = rf6.M0(2131751328, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131747111, null);
            showDialog(bfVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x032c, code lost:
    
        if (r4.equals("residence_country_code") != false) goto L180;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0244 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:188:0x023a, B:189:0x023e, B:191:0x0244, B:193:0x0250, B:196:0x0258), top: B:187:0x023a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026c A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:275:0x020e, B:200:0x0269, B:202:0x026c, B:205:0x0276, B:268:0x0264, B:281:0x0225, B:188:0x023a, B:189:0x023e, B:191:0x0244, B:193:0x0250, B:196:0x0258), top: B:274:0x020e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(duc ducVar, String str, String str2, duc ducVar2, String str3, boolean z, int i) {
        boolean z2;
        w68 w68Var;
        int i2;
        boolean z3;
        StringBuilder sb;
        suc sucVar;
        suc sucVar2;
        suc sucVar3;
        String[] strArr;
        String[] strArr2;
        int i3;
        int i4;
        int i5;
        String[] strArr3;
        String str4;
        HashMap hashMap;
        JSONObject jSONObject;
        int i6;
        int i7;
        String str5;
        HashMap hashMap2;
        JSONObject jSONObject2;
        Iterator<String> keys;
        String sb2;
        duc ducVar3;
        HashMap hashMap3;
        duc ducVar4;
        HashMap hashMap4;
        suc sucVar4;
        boolean z4;
        boolean z5;
        w68 w68Var2;
        String str6 = str2;
        suc sucVar5 = suc.a;
        suc sucVar6 = suc.r;
        suc sucVar7 = suc.d;
        suc sucVar8 = suc.s;
        w68 w68Var3 = (w68) this.u1.get(ducVar);
        if (w68Var3 != null) {
            z2 = true;
        } else {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (ducVar2 != null) {
                arrayList.add(ducVar2);
            }
            View childAt = this.g0.getChildAt(r0.getChildCount() - 6);
            if (childAt instanceof w68) {
                ((w68) childAt).setNeedDivider(true);
            }
            z2 = true;
            w68Var3 = T0(getParentActivity(), ducVar, arrayList, true, true);
            c2();
        }
        w68 w68Var4 = w68Var3;
        HashMap hashMap5 = (HashMap) this.t1.get(ducVar);
        HashMap hashMap6 = ducVar2 != null ? (HashMap) this.t1.get(ducVar2) : null;
        guc t1 = t1(ducVar, z2);
        guc t12 = t1(ducVar2, z2);
        if (str6 == null || this.c1 != null) {
            w68Var = w68Var4;
            i2 = 2;
            this.c1 = null;
        } else {
            this.c1 = new HashMap();
            try {
                i2 = 2;
                try {
                    boolean z6 = z2;
                    try {
                        w68Var = w68Var4;
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                String[] split = readLine.split(";");
                                this.c1.put(split[z6 ? 1 : 0], split[2]);
                            }
                            bufferedReader.close();
                        } catch (Exception e) {
                            e = e;
                            z2 = z6 ? 1 : 0;
                            qe4.g(e, z2);
                            if (str == null) {
                            }
                            if (z) {
                            }
                            if (ducVar2 == null) {
                            }
                            if (hashMap3 != null) {
                            }
                            sucVar4 = ducVar3.type;
                            if (sucVar4 != sucVar3) {
                            }
                            w68Var2.setValue(sb2);
                            bwe.X(w68Var2.b, z5 ? ave.j7 : ave.t6, null);
                            w68Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : ducVar4 != null) || (ducVar4 != null && t12 == null)) ? z3 : z4);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        w68Var = w68Var4;
                    }
                } catch (Exception e3) {
                    e = e3;
                    w68Var = w68Var4;
                }
            } catch (Exception e4) {
                e = e4;
                w68Var = w68Var4;
                i2 = 2;
            }
        }
        if (str == null) {
            suc sucVar9 = ducVar.type;
            if (sucVar9 == sucVar8) {
                sb2 = oc8.g().f("+".concat(str));
            } else if (sucVar9 == sucVar7) {
                sb2 = str;
            } else {
                sucVar3 = sucVar6;
                sucVar = sucVar7;
                sucVar2 = sucVar8;
                z3 = false;
                sb2 = null;
            }
            sucVar3 = sucVar6;
            sucVar = sucVar7;
            sucVar2 = sucVar8;
            z3 = false;
        } else {
            if (this.b == 8 || ducVar2 == null || (TextUtils.isEmpty(str3) && t12 == null)) {
                z3 = false;
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(s1(ducVar2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    z3 = false;
                    sb.append(rf6.M0(2131747108, null));
                }
                z3 = false;
            }
            if (str6 == null && str3 == null) {
                sucVar3 = sucVar6;
                sucVar = sucVar7;
                sucVar2 = sucVar8;
            } else {
                if (hashMap5 == null) {
                    return;
                }
                hashMap5.clear();
                suc sucVar10 = ducVar.type;
                sucVar = sucVar7;
                sucVar2 = sucVar8;
                String str7 = "middle_name_native";
                if (sucVar10 == sucVar6) {
                    int i8 = this.b;
                    if (i8 != 0 || z) {
                        sucVar3 = sucVar6;
                        int i9 = i8 == 8 ? ducVar2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i8 != 0 || (i8 == i9 && ducVar2 != null)) {
                            strArr = new String[i2];
                            strArr[z3 ? 1 : 0] = "document_no";
                            strArr[1] = "expiry_date";
                            if (strArr2 == null || strArr != null) {
                                StringBuilder sb3 = sb;
                                String[] strArr4 = strArr;
                                i4 = z3 ? 1 : 0;
                                JSONObject jSONObject3 = null;
                                String[] strArr5 = null;
                                while (i4 < 2) {
                                    if (i4 == 0) {
                                        if (str6 != null) {
                                            try {
                                                jSONObject3 = new JSONObject(str6);
                                                i5 = i4;
                                                strArr3 = strArr2;
                                                jSONObject = jSONObject3;
                                                if (strArr3 != null && jSONObject != null) {
                                                    try {
                                                        keys = jSONObject.keys();
                                                        while (keys.hasNext()) {
                                                            Iterator<String> it = keys;
                                                            String next = keys.next();
                                                            if (i5 == 0) {
                                                                hashMap5.put(next, jSONObject.getString(next));
                                                            } else {
                                                                hashMap6.put(next, jSONObject.getString(next));
                                                            }
                                                            keys = it;
                                                        }
                                                    } catch (Throwable th) {
                                                        qe4.g(th, true);
                                                    }
                                                    i6 = z3 ? 1 : 0;
                                                    while (i6 < strArr3.length) {
                                                        if (jSONObject.has(strArr3[i6])) {
                                                            StringBuilder sb4 = sb3 == null ? new StringBuilder() : sb3;
                                                            i7 = i6;
                                                            try {
                                                                String string = jSONObject.getString(strArr3[i7]);
                                                                if (string == null || TextUtils.isEmpty(string)) {
                                                                    str5 = str7;
                                                                    hashMap2 = hashMap5;
                                                                } else {
                                                                    hashMap2 = hashMap5;
                                                                    if ("first_name_native".equals(strArr3[i7]) || str7.equals(strArr3[i7]) || "last_name_native".equals(strArr3[i7])) {
                                                                        str5 = str7;
                                                                    } else {
                                                                        if (sb4.length() > 0) {
                                                                            if ("last_name".equals(strArr3[i7]) || "last_name_native".equals(strArr3[i7]) || "middle_name".equals(strArr3[i7]) || str7.equals(strArr3[i7])) {
                                                                                sb4.append(" ");
                                                                            } else {
                                                                                sb4.append(", ");
                                                                            }
                                                                        }
                                                                        String str8 = strArr3[i7];
                                                                        str5 = str7;
                                                                        int hashCode = str8.hashCode();
                                                                        jSONObject2 = jSONObject;
                                                                        if (hashCode != -2006252145) {
                                                                            if (hashCode != -1249512767) {
                                                                                if (hashCode == 1481071862 && str8.equals("country_code")) {
                                                                                    String str9 = (String) this.c1.get(string);
                                                                                    if (str9 != null) {
                                                                                        sb4.append(str9);
                                                                                    }
                                                                                }
                                                                            } else if (str8.equals("gender")) {
                                                                                if ("male".equals(string)) {
                                                                                    sb4.append(rf6.M0(2131747040, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb4.append(rf6.M0(2131747101, null));
                                                                                }
                                                                            }
                                                                            sb4.append(string);
                                                                        }
                                                                        sb3 = sb4;
                                                                    }
                                                                }
                                                                jSONObject2 = jSONObject;
                                                                sb3 = sb4;
                                                            } catch (Exception unused) {
                                                                sb = sb4;
                                                            }
                                                        } else {
                                                            i7 = i6;
                                                            str5 = str7;
                                                            hashMap2 = hashMap5;
                                                            jSONObject2 = jSONObject;
                                                        }
                                                        i6 = i7 + 1;
                                                        hashMap5 = hashMap2;
                                                        str7 = str5;
                                                        jSONObject = jSONObject2;
                                                    }
                                                }
                                                str4 = str7;
                                                hashMap = hashMap5;
                                                strArr5 = strArr3;
                                                jSONObject3 = jSONObject;
                                                i4 = i5 + 1;
                                                str6 = str2;
                                                hashMap5 = hashMap;
                                                str7 = str4;
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        i5 = i4;
                                        strArr3 = strArr5;
                                        jSONObject = jSONObject3;
                                        if (strArr3 != null) {
                                            keys = jSONObject.keys();
                                            while (keys.hasNext()) {
                                            }
                                            i6 = z3 ? 1 : 0;
                                            while (i6 < strArr3.length) {
                                            }
                                        }
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        strArr5 = strArr3;
                                        jSONObject3 = jSONObject;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    } else if (hashMap6 == null) {
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        i5 = i4;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    } else {
                                        if (str3 != null) {
                                            jSONObject3 = new JSONObject(str3);
                                            i5 = i4;
                                            strArr3 = strArr4;
                                            jSONObject = jSONObject3;
                                            if (strArr3 != null) {
                                            }
                                            str4 = str7;
                                            hashMap = hashMap5;
                                            strArr5 = strArr3;
                                            jSONObject3 = jSONObject;
                                            i4 = i5 + 1;
                                            str6 = str2;
                                            hashMap5 = hashMap;
                                            str7 = str4;
                                        }
                                        i5 = i4;
                                        strArr3 = strArr5;
                                        jSONObject = jSONObject3;
                                        if (strArr3 != null) {
                                        }
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        strArr5 = strArr3;
                                        jSONObject3 = jSONObject;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    }
                                }
                                sb = sb3;
                            }
                        }
                        strArr = null;
                        if (strArr2 == null) {
                        }
                        StringBuilder sb32 = sb;
                        String[] strArr42 = strArr;
                        i4 = z3 ? 1 : 0;
                        JSONObject jSONObject32 = null;
                        String[] strArr52 = null;
                        while (i4 < 2) {
                        }
                        sb = sb32;
                    } else {
                        sucVar3 = sucVar6;
                    }
                    String[] strArr6 = new String[10];
                    strArr6[z3 ? 1 : 0] = "first_name";
                    strArr6[1] = "middle_name";
                    strArr6[i2] = "last_name";
                    strArr6[3] = "first_name_native";
                    strArr6[4] = "middle_name_native";
                    strArr6[5] = "last_name_native";
                    strArr2 = strArr6;
                    strArr2[6] = "birth_date";
                    strArr2[7] = "gender";
                    strArr2[8] = "country_code";
                    strArr2[9] = "residence_country_code";
                    if (i8 != 0) {
                    }
                    strArr = new String[i2];
                    strArr[z3 ? 1 : 0] = "document_no";
                    strArr[1] = "expiry_date";
                    if (strArr2 == null) {
                    }
                    StringBuilder sb322 = sb;
                    String[] strArr422 = strArr;
                    i4 = z3 ? 1 : 0;
                    JSONObject jSONObject322 = null;
                    String[] strArr522 = null;
                    while (i4 < 2) {
                    }
                    sb = sb322;
                } else {
                    sucVar3 = sucVar6;
                    if (sucVar10 == sucVar5) {
                        int i10 = this.b;
                        if (i10 != 0 || z) {
                            i3 = (i10 == 8 && ducVar2 == null) ? 6 : 6;
                        }
                        String[] strArr7 = new String[i3];
                        strArr7[z3 ? 1 : 0] = "street_line1";
                        strArr7[1] = "street_line2";
                        strArr7[2] = "post_code";
                        strArr7[3] = "city";
                        strArr7[4] = "state";
                        strArr7[5] = "country_code";
                        strArr2 = strArr7;
                        strArr = null;
                        if (strArr2 == null) {
                        }
                        StringBuilder sb3222 = sb;
                        String[] strArr4222 = strArr;
                        i4 = z3 ? 1 : 0;
                        JSONObject jSONObject3222 = null;
                        String[] strArr5222 = null;
                        while (i4 < 2) {
                        }
                        sb = sb3222;
                    }
                    strArr = null;
                    strArr2 = null;
                    if (strArr2 == null) {
                    }
                    StringBuilder sb32222 = sb;
                    String[] strArr42222 = strArr;
                    i4 = z3 ? 1 : 0;
                    JSONObject jSONObject32222 = null;
                    String[] strArr52222 = null;
                    while (i4 < 2) {
                    }
                    sb = sb32222;
                }
            }
            if (sb != null) {
                sb2 = sb.toString();
            }
            sb2 = null;
        }
        if (z) {
            ducVar3 = ducVar;
            hashMap3 = (HashMap) this.y1.get(q1(ducVar3.type));
        } else {
            ducVar3 = ducVar;
            hashMap3 = null;
        }
        if (ducVar2 == null) {
            ducVar4 = ducVar2;
            hashMap4 = (HashMap) this.y1.get(q1(ducVar4.type));
        } else {
            ducVar4 = ducVar2;
            hashMap4 = null;
        }
        if ((hashMap3 != null || hashMap3.size() <= 0) && (hashMap4 == null || hashMap4.size() <= 0)) {
            sucVar4 = ducVar3.type;
            if (sucVar4 != sucVar3) {
                if (TextUtils.isEmpty(sb2)) {
                    if (ducVar4 == null) {
                        sb2 = rf6.M0(2131747022, null);
                    } else if (this.b == 8) {
                        sb2 = rf6.M0(2131747108, null);
                    } else if (i == 1) {
                        suc sucVar11 = ducVar4.type;
                        if (sucVar11 == suc.h) {
                            sb2 = rf6.M0(2131747092, null);
                        } else if (sucVar11 == suc.f) {
                            sb2 = rf6.M0(2131747093, null);
                        } else if (sucVar11 == suc.c) {
                            sb2 = rf6.M0(2131747095, null);
                        } else if (sucVar11 == suc.e) {
                            sb2 = rf6.M0(2131747094, null);
                        }
                    } else {
                        sb2 = rf6.M0(2131747096, null);
                    }
                    z5 = z3;
                    w68Var2 = w68Var;
                }
                z4 = true;
                z5 = z3;
                w68Var2 = w68Var;
            } else {
                if (sucVar4 == sucVar5) {
                    if (TextUtils.isEmpty(sb2)) {
                        if (ducVar4 == null) {
                            sb2 = rf6.M0(2131747131, null);
                        } else if (this.b == 8) {
                            sb2 = rf6.M0(2131747108, null);
                        } else {
                            z4 = true;
                            if (i == 1) {
                                suc sucVar12 = ducVar4.type;
                                if (sucVar12 == suc.w) {
                                    sb2 = rf6.M0(2131747157, null);
                                } else if (sucVar12 == suc.y) {
                                    sb2 = rf6.M0(2131747153, null);
                                } else if (sucVar12 == suc.n) {
                                    sb2 = rf6.M0(2131747143, null);
                                } else if (sucVar12 == suc.x) {
                                    sb2 = rf6.M0(2131747141, null);
                                } else if (sucVar12 == suc.b) {
                                    sb2 = rf6.M0(2131747155, null);
                                }
                            } else {
                                sb2 = rf6.M0(2131747132, null);
                            }
                        }
                        z5 = z3;
                        w68Var2 = w68Var;
                    }
                    z4 = true;
                } else {
                    z4 = true;
                    if (sucVar4 == sucVar2) {
                        if (TextUtils.isEmpty(sb2)) {
                            sb2 = rf6.M0(2131747019, null);
                        }
                    } else if (sucVar4 == sucVar && TextUtils.isEmpty(sb2)) {
                        sb2 = rf6.M0(2131747105, null);
                    }
                }
                z5 = z3;
                w68Var2 = w68Var;
            }
            w68Var2.setValue(sb2);
            bwe.X(w68Var2.b, z5 ? ave.j7 : ave.t6, null);
            w68Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : ducVar4 != null) || (ducVar4 != null && t12 == null)) ? z3 : z4);
        }
        sb2 = !z ? (String) this.z1.get(q1(ducVar3.type)) : null;
        if (sb2 == null) {
            sb2 = (String) this.z1.get(q1(ducVar4.type));
        }
        w68Var2 = w68Var;
        z5 = true;
        z4 = true;
        w68Var2.setValue(sb2);
        bwe.X(w68Var2.b, z5 ? ave.j7 : ave.t6, null);
        w68Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : ducVar4 != null) || (ducVar4 != null && t12 == null)) ? z3 : z4);
    }

    public final void X0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        HashMap hashMap = this.C1;
        if (hashMap == null || (str2 = (String) hashMap.get(str)) == null) {
            editTextBoldCursor.setErrorText(null);
        } else if (TextUtils.equals(str2, editable)) {
            HashMap hashMap2 = this.A1;
            if (hashMap2 == null || (str4 = (String) hashMap2.get(str)) == null) {
                HashMap hashMap3 = this.B1;
                if (hashMap3 != null && (str3 = (String) hashMap3.get(str)) != null) {
                    editTextBoldCursor.setErrorText(str3);
                }
            } else {
                editTextBoldCursor.setErrorText(str4);
            }
        } else {
            editTextBoldCursor.setErrorText(null);
        }
        String str5 = z ? "error_document_all" : "error_all";
        if (hashMap == null || !hashMap.containsKey(str5)) {
            return;
        }
        hashMap.remove(str5);
        b1(false);
    }

    public final void X1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e3, code lost:
    
        if (r7 != 5) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0253, code lost:
    
        if (r9 > 24) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x025c, code lost:
    
        if (r9 < 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x026b, code lost:
    
        if (r9 < 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0274, code lost:
    
        if (r9 > 10) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y0() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        boolean z;
        View view;
        duc ducVar = this.J;
        HashMap hashMap = this.C1;
        if (ducVar != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                K1(this.t0);
                return true;
            }
            pte pteVar = this.V;
            HashMap hashMap2 = this.r1;
            if (pteVar != null) {
                ArrayList arrayList = this.m1;
                if (arrayList.isEmpty()) {
                    K1(this.V);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    m2a m2aVar = (m2a) arrayList.get(i);
                    if (hashMap.containsKey("files" + o1(m2aVar))) {
                        K1((View) hashMap2.get(m2aVar));
                        return true;
                    }
                }
            }
            if (hashMap.containsKey("files_all") || hashMap.containsKey("translation_all")) {
                K1(this.r0);
                return true;
            }
            View view2 = this.Y;
            if (view2 != null) {
                if (this.p1 == null) {
                    K1(view2);
                    return true;
                }
                if (hashMap.containsKey("front" + o1(this.p1))) {
                    K1((View) hashMap2.get(this.p1));
                    return true;
                }
            }
            suc sucVar = this.J.type;
            if ((sucVar == suc.e || sucVar == suc.c) && (view = this.Z) != null) {
                if (this.q1 == null) {
                    K1(view);
                    return true;
                }
                if (hashMap.containsKey("reverse" + o1(this.q1))) {
                    K1((View) hashMap2.get(this.q1));
                    return true;
                }
            }
            View view3 = this.a0;
            if (view3 != null && this.c != 0) {
                if (this.n1 == null) {
                    K1(view3);
                    return true;
                }
                if (hashMap.containsKey("selfie" + o1(this.n1))) {
                    K1((View) hashMap2.get(this.n1));
                    return true;
                }
            }
            if (this.b0 != null && this.c != 0) {
                ArrayList arrayList2 = this.o1;
                if (arrayList2.isEmpty()) {
                    K1(this.b0);
                    return true;
                }
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    m2a m2aVar2 = (m2a) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + o1(m2aVar2))) {
                        K1((View) hashMap2.get(m2aVar2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.c0;
            } else {
                hse hseVar = this.u0;
                editTextBoldCursorArr = (hseVar == null || hseVar.getVisibility() != 0) ? null : this.e0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].A0);
                    if (!hashMap.isEmpty()) {
                        suc sucVar2 = this.I.type;
                        String str = "country_code";
                        if (sucVar2 != suc.r) {
                            if (sucVar2 == suc.a) {
                                if (i4 == 0) {
                                    str = "street_line1";
                                } else if (i4 == 1) {
                                    str = "street_line2";
                                } else if (i4 == 2) {
                                    str = "post_code";
                                } else if (i4 == 3) {
                                    str = "city";
                                } else if (i4 == 4) {
                                    str = "state";
                                }
                                if (str != null) {
                                }
                            }
                            str = null;
                            if (str != null) {
                            }
                        } else if (i3 == 0) {
                            switch (i4) {
                                case 0:
                                    str = "first_name";
                                    break;
                                case 1:
                                    str = "middle_name";
                                    break;
                                case 2:
                                    str = "last_name";
                                    break;
                                case 3:
                                    str = "birth_date";
                                    break;
                                case 4:
                                    str = "gender";
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    str = "residence_country_code";
                                    break;
                                case 7:
                                    str = "document_no";
                                    break;
                                case 8:
                                    str = "expiry_date";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                String str2 = (String) hashMap.get(str);
                                if (!TextUtils.isEmpty(str2) && str2.equals(editTextBoldCursorArr[i4].getText().toString())) {
                                    z2 = true;
                                }
                            }
                        } else {
                            if (i4 == 0) {
                                str = "first_name_native";
                            } else if (i4 != 1) {
                                if (i4 == 2) {
                                    str = "last_name_native";
                                }
                                str = null;
                            } else {
                                str = "middle_name_native";
                            }
                            if (str != null) {
                            }
                        }
                    }
                    if (!this.z0 || this.J == null || i4 >= 7) {
                        if (!z2) {
                            int length = editTextBoldCursorArr[i4].length();
                            int i5 = this.b;
                            if (i5 != 1) {
                                if (i5 == 2) {
                                    if (i4 == 1) {
                                        continue;
                                    } else if (i4 != 3) {
                                        if (i4 == 4) {
                                            if (!"US".equals(this.s)) {
                                                continue;
                                            }
                                        } else if (i4 == 2) {
                                            if (length >= 2) {
                                            }
                                            z = false;
                                            z2 = true;
                                        }
                                    }
                                }
                                z = false;
                            } else if (i4 == 8) {
                                continue;
                            } else {
                                if ((i3 == 0 && (i4 == 0 || i4 == 2 || i4 == 1)) || (i3 == 1 && (i4 == 0 || i4 == 1 || i4 == 2))) {
                                    if (length > 255) {
                                        z2 = true;
                                    }
                                    if ((i3 == 0 && i4 == 1) || (i3 == 1 && i4 == 1)) {
                                        z = true;
                                    }
                                } else if (i4 == 7) {
                                }
                                z = false;
                            }
                            if (!z2 && !z && length == 0) {
                                z2 = true;
                            }
                        }
                        if (z2) {
                            K1(editTextBoldCursorArr[i4]);
                            return true;
                        }
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    public final void Y1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        byte b = 1;
        byte b2 = 0;
        if (z && this.P != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.R.setVisibility(0);
                this.P.setEnabled(false);
                AnimatorSet animatorSet2 = this.Q;
                View contentView = this.P.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, (Property<View, Float>) property, 0.1f);
                View contentView2 = this.P.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, (Property<View, Float>) property2, 0.1f);
                View contentView3 = this.P.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<ex2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ex2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ex2, Float>) property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                ex2 ex2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ex2Var, (Property<ex2, Float>) property4, 0.1f);
                ex2 ex2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ex2Var2, (Property<ex2, Float>) property5, 0.1f);
                ex2 ex2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ex2Var3, (Property<ex2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.Q.addListener(new i68(this, z2, b2));
            this.Q.setDuration(150L);
            this.Q.start();
            return;
        }
        if (this.S != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.T.setVisibility(0);
                this.U.setEnabled(false);
                AnimatorSet animatorSet4 = this.Q;
                TextView textView = this.S;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property7, 0.1f);
                TextView textView2 = this.S;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property8, 0.1f);
                TextView textView3 = this.S;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<ex2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ex2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ex2, Float>) property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                ex2 ex2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ex2Var4, (Property<ex2, Float>) property10, 0.1f);
                ex2 ex2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ex2Var5, (Property<ex2, Float>) property11, 0.1f);
                ex2 ex2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ex2Var6, (Property<ex2, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property12, 1.0f));
            }
            this.Q.addListener(new i68(this, z2, b));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str = (String) this.c1.get(this.w);
            String str2 = (String) oia.n().get(this.w);
            int i = 0;
            if (!this.I.native_names || TextUtils.isEmpty(this.w) || "EN".equals(str2)) {
                if (this.u0.getVisibility() != 8) {
                    this.u0.setVisibility(8);
                    this.n0.setVisibility(8);
                    this.X.setVisibility(8);
                    while (true) {
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                        if (i >= editTextBoldCursorArr2.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr2[i].getParent()).setVisibility(8);
                        i++;
                    }
                    if (((this.c == 0 && this.J != null) || this.L == null || this.z0) && this.M == null) {
                        bwe.Z(this.q0, getParentActivity(), R.drawable.greydivider_bottom, ave.V6);
                        return;
                    } else {
                        bwe.Z(this.q0, getParentActivity(), R.drawable.greydivider, ave.V6);
                        return;
                    }
                }
                return;
            }
            byte b = 2;
            if (this.u0.getVisibility() != 0) {
                this.u0.setVisibility(0);
                this.n0.setVisibility(0);
                this.X.setVisibility(0);
                int i2 = 0;
                while (true) {
                    editTextBoldCursorArr = this.e0;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                    i2++;
                }
                if (editTextBoldCursorArr[0].length() == 0 && this.e0[1].length() == 0 && this.e0[2].length() == 0) {
                    int i3 = 0;
                    while (true) {
                        boolean[] zArr = this.x0;
                        if (i3 >= zArr.length) {
                            break;
                        }
                        if (zArr[i3]) {
                            this.e0[0].setText(this.c0[0].getText());
                            this.e0[1].setText(this.c0[1].getText());
                            this.e0[2].setText(this.c0[2].getText());
                            break;
                        }
                        i3++;
                    }
                }
                bwe.Z(this.q0, getParentActivity(), R.drawable.greydivider, ave.V6);
            }
            this.u0.setText(rf6.a0("PassportNativeInfo", null, 2131747030, str));
            String K0 = str2 != null ? rf6.K0("PassportLanguage_".concat(str2)) : null;
            xi5 xi5Var = this.n0;
            if (K0 != null) {
                xi5Var.setText(rf6.a0("PassportNativeHeaderLang", null, 2131747031, K0));
            } else {
                xi5Var.setText(rf6.M0(2131747032, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(rf6.M0(2131747036, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(rf6.a0("PassportNameCountry", null, 2131747034, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(rf6.M0(2131747039, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(rf6.a0("PassportMidnameCountry", null, 2131747038, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(rf6.M0(2131746990, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(rf6.a0("PassportSurnameCountry", null, 2131746989, str));
                    }
                }
            }
            if (z) {
                pm.h3(new r58(this, b));
            }
        }
    }

    public final void Z1(boolean z, String str, sr7 sr7Var, nw3 nw3Var, a01 a01Var) {
        boolean z2;
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z3 = (telephonyManager.getSimState() == 1 || telephonyManager.getPhoneType() == 0) ? false : true;
        if (getParentActivity() == null || !z3) {
            z2 = true;
        } else {
            z2 = getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            if (z) {
                this.Q1.clear();
                if (!z2) {
                    this.Q1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.Q1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        String M0 = rf6.M0(2131754228, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        this.P1 = showDialog(bfVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = nw3Var;
                    this.J1 = sr7Var;
                    this.L1 = a01Var;
                    return;
                }
            }
        }
        gyd gydVar = new gyd();
        gydVar.phone_number = str;
        dub dubVar = new dub();
        gydVar.settings = dubVar;
        dubVar.allow_flashcall = z3 && z2;
        dubVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (gydVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = n21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (gydVar.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                dub dubVar2 = gydVar.settings;
                if (isEmpty) {
                    dubVar2.unknown_number = true;
                    dubVar2.current_number = false;
                } else {
                    dubVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    dub dubVar3 = gydVar.settings;
                    if (!dubVar3.current_number) {
                        dubVar3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                gydVar.settings.allow_flashcall = false;
                qe4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gydVar, new gv0((Object) this, str, (Object) a01Var, (Object) gydVar, (byte) 13), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.y7));
        hashSet.add(Integer.valueOf(ave.x7));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    public final void b1(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.t0 != null) {
            HashMap hashMap = this.A1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (!(z || hashMap2.containsKey("error_all")) || (str2 = (String) this.A1.get("error_all")) == null)) {
                spannableStringBuilder = null;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            }
            if (this.B1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.B1.get("error_all")) != null)) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(str);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) str);
                }
                if (z) {
                    hashMap2.put("error_document_all", "");
                }
            }
            if (spannableStringBuilder != null) {
                spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        duc ducVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (ducVar != null) {
            aVar.setTitle(s1(ducVar.type));
        } else {
            aVar.setTitle(rf6.M0(2131747024, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String, wue] */
    /* JADX WARN: Type inference failed for: r9v42 */
    public final void c1(Context context) {
        long j;
        ?? r9;
        byte b;
        String str;
        byte b2;
        String str2;
        CharSequence charSequence;
        suc sucVar;
        String str3;
        String str4;
        String str5;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        hse hseVar = new hse(context);
        this.t0 = hseVar;
        int i = ave.V6;
        bwe.Z(hseVar, context, R.drawable.greydivider_top, i);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, g2i.o(-1, -2));
        b1(true);
        duc ducVar = this.J;
        if (ducVar != null) {
            suc sucVar2 = ducVar.type;
            suc sucVar3 = suc.x;
            suc sucVar4 = suc.n;
            j = 0;
            suc sucVar5 = suc.y;
            suc sucVar6 = suc.b;
            suc sucVar7 = suc.w;
            if (sucVar2 == sucVar7) {
                this.actionBar.setTitle(rf6.M0(2131754668, null));
            } else if (sucVar2 == sucVar6) {
                this.actionBar.setTitle(rf6.M0(2131754677, null));
            } else if (sucVar2 == sucVar5) {
                this.actionBar.setTitle(rf6.M0(2131754666, null));
            } else if (sucVar2 == sucVar4) {
                this.actionBar.setTitle(rf6.M0(2131754670, null));
            } else if (sucVar2 == sucVar3) {
                this.actionBar.setTitle(rf6.M0(2131754667, null));
            }
            xi5 xi5Var = new xi5(context);
            this.n0 = xi5Var;
            xi5Var.setText(rf6.M0(2131747108, null));
            xi5 xi5Var2 = this.n0;
            int i2 = ave.X5;
            bwe.h(i2, null, xi5Var2);
            this.g0.addView(this.n0, g2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, g2i.o(-1, -2));
            pte pteVar = new pte(context);
            this.V = pteVar;
            rq9 L0 = ave.L0(true);
            xve M = bwe.M(i2);
            int i3 = ave.c6;
            xve M2 = bwe.M(i3);
            pteVar.setBackground(L0);
            bwe.j(pteVar, L0, M, M2, null);
            this.g0.addView(this.V, g2i.o(-1, -2));
            this.V.setOnClickListener(new q58(this, (byte) 7));
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = rf6.M0(2131747159, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                suc sucVar8 = this.J.type;
                if (sucVar8 == sucVar7) {
                    String M02 = rf6.M0(2131747157, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (sucVar8 == sucVar5) {
                    String M03 = rf6.M0(2131747153, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (sucVar8 == sucVar4) {
                    String M04 = rf6.M0(2131747143, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (sucVar8 == sucVar3) {
                    String M05 = rf6.M0(2131747141, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (sucVar8 == sucVar6) {
                    String M06 = rf6.M0(2131747155, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (str5 = (String) hashMap.get("files_all")) == null) {
                charSequence = "\n\n";
                sucVar = sucVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                sucVar = sucVar6;
                spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, g2i.o(-1, -2));
            if (this.J.translation_required) {
                xi5 xi5Var3 = new xi5(context);
                this.n0 = xi5Var3;
                xi5Var3.setText(rf6.M0(2131746987, null));
                bwe.h(i2, null, this.n0);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, g2i.o(-1, -2));
                pte pteVar2 = new pte(context);
                this.b0 = pteVar2;
                rq9 L02 = ave.L0(true);
                xve M3 = bwe.M(i2);
                xve M4 = bwe.M(i3);
                pteVar2.setBackground(L02);
                bwe.j(pteVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, g2i.o(-1, -2));
                this.b0.setOnClickListener(new q58(this, (byte) 8));
                hse hseVar3 = new hse(context);
                this.s0 = hseVar3;
                bwe.Z(hseVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = rf6.M0(2131747135, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    suc sucVar9 = this.J.type;
                    if (sucVar9 == sucVar7) {
                        String M08 = rf6.M0(2131747140, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (sucVar9 == sucVar5) {
                        String M09 = rf6.M0(2131747138, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (sucVar9 == sucVar4) {
                        String M010 = rf6.M0(2131747137, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (sucVar9 == sucVar3) {
                        String M011 = rf6.M0(2131747136, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (sucVar9 == sucVar) {
                        String M012 = rf6.M0(2131747139, null);
                        this.E1 = M012;
                        str4 = M012;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str4;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str4;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append(charSequence);
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new nq4(ave.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, g2i.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(rf6.M0(2131747134, null));
        }
        xi5 xi5Var4 = new xi5(context);
        this.n0 = xi5Var4;
        xi5Var4.setText(rf6.M0(2131747133, r9));
        bwe.h(ave.X5, r9, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            b = 10;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            a68 a68Var = new a68(context, editTextBoldCursor, (byte) 0);
            a68Var.setWillNotDraw(false);
            this.g0.addView(a68Var, g2i.o(-1, -2));
            int i5 = ave.X5;
            bwe.h(i5, null, a68Var);
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                bwe.h(i5, null, view);
                this.g0.addView(this.W, g2i.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                a68Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            bwe.A(this.c0[i4], ave.B6, null);
            bwe.z(this.c0[i4], ave.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i6 = ave.A6;
            bwe.X(editTextBoldCursor2, i6, null);
            this.c0[i4].setBackgroundDrawable(null);
            bwe.v(this.c0[i4], i6, null);
            this.c0[i4].setCursorSize(pm.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            bwe.F(this.c0[i4], ave.e6, ave.f6, ave.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new s58(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            byte b3 = 3;
            if (i4 == 0) {
                this.c0[i4].setHintText(rf6.M0(2131746992, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.c0[i4].setHintText(rf6.M0(2131746991, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.c0[i4].setHintText(rf6.M0(2131747012, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.c0[i4].setHintText(rf6.M0(2131747127, null));
                str = "city";
            } else if (i4 == 4) {
                this.c0[i4].setHintText(rf6.M0(2131746993, null));
                str = "state";
            } else if (i4 == 5) {
                this.c0[i4].setHintText(rf6.M0(2131747126, null));
                str = "country_code";
            } else {
                i4++;
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new b68(this, editTextBoldCursor, str));
                b2 = 0;
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                b2 = 0;
                editTextBoldCursorArr2[i4].addTextChangedListener(new c68(this, editTextBoldCursor, str, b2));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(b2, b2, b2, b2);
            this.c0[i4].setGravity((rf6.a0 ? 5 : 3) | 16);
            a68Var.addView(this.c0[i4], g2i.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new t58(this, b3));
            i4++;
        }
        iga igaVar = new iga(context, (dd8) null);
        this.p0 = igaVar;
        this.g0.addView(igaVar, g2i.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        long j2 = this.c;
        guc gucVar = this.M;
        if (((j2 == j && this.J != null) || this.L == null || this.z0) && gucVar == null) {
            iga igaVar2 = this.p0;
            int i7 = ave.V6;
            bwe.Z(igaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.z0 && this.J != null) {
                bwe.Z(this.r0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (gucVar != null) {
                S0(gucVar.files);
                U0(gucVar.translation);
            }
            iga igaVar3 = this.p0;
            int i8 = ave.V6;
            bwe.Z(igaVar3, context, R.drawable.greydivider, i8);
            pte pteVar3 = new pte(context);
            bwe.X(pteVar3.getTextView(), ave.j7, null);
            rq9 L03 = ave.L0(true);
            xve M5 = bwe.M(ave.X5);
            xve M6 = bwe.M(ave.c6);
            pteVar3.setBackground(L03);
            bwe.j(pteVar3, L03, M5, M6, null);
            if (this.J == null) {
                pteVar3.b(rf6.M0(2131747119, null), false);
            } else {
                pteVar3.b(rf6.M0(2131747124, null), false);
            }
            this.g0.addView(pteVar3, g2i.o(-1, -2));
            pteVar3.setOnClickListener(new q58(this, b));
            iga igaVar4 = new iga(context, (dd8) null);
            this.p0 = igaVar4;
            bwe.Z(igaVar4, context, R.drawable.greydivider_bottom, i8);
            this.g0.addView(this.p0, g2i.o(-1, -2));
        }
        e2(0);
        e2(4);
    }

    public final void c2() {
        boolean isEmpty = this.H.values.isEmpty();
        LinearLayout linearLayout = this.E0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.p0.setVisibility(8);
            this.n0.setVisibility(8);
            this.B0.setVisibility(8);
            this.C0.setVisibility(8);
            this.D0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.p0.setVisibility(0);
        this.n0.setVisibility(0);
        this.C0.setVisibility(0);
        this.D0.setVisibility(0);
        if (u1(suc.s) || u1(suc.d) || u1(suc.r) || u1(suc.h) || u1(suc.f) || u1(suc.e) || u1(suc.c) || u1(suc.a) || u1(suc.y) || u1(suc.n) || u1(suc.x) || u1(suc.b) || u1(suc.w)) {
            this.B0.setVisibility(0);
        } else {
            this.B0.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a3a  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        byte b;
        s8d s8dVar;
        wue wueVar;
        suc sucVar;
        suc sucVar2;
        ArrayList arrayList;
        duc ducVar;
        duc ducVar2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        s8d f;
        s12 s12Var;
        x68 x68Var = this;
        Context context2 = context;
        x68Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        x68Var.actionBar.setAllowOverlayTitle(true);
        x68Var.actionBar.setActionBarMenuOnItemClick(new uv5(x68Var, (byte) 20));
        byte b2 = 5;
        int i2 = x68Var.b;
        if (i2 == 7) {
            je jeVar = new je(x68Var, context2, b2);
            x68Var.f0 = jeVar;
            x68Var.fragmentView = jeVar;
            jeVar.setFillViewport(true);
            pm.z3(x68Var.f0, ave.v0(null, ave.m8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context2);
            x68Var.fragmentView = frameLayout;
            bwe.h(ave.U6, null, frameLayout);
            mk3 mk3Var = new mk3(context2, b2);
            x68Var.f0 = mk3Var;
            mk3Var.setFillViewport(true);
            pm.z3(x68Var.f0, ave.v0(null, ave.m8, false));
            frameLayout.addView(x68Var.f0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i2 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context2);
            x68Var.g0 = linearLayout;
            linearLayout.setOrientation(1);
            x68Var.f0.addView(x68Var.g0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i2 != 0 && i2 != 8) {
            x68Var.P = x68Var.actionBar.y().g(2, R.drawable.ic_ab_done, pm.M(56.0f), rf6.M0(2131751277, null));
            ex2 ex2Var = new ex2(context2, 1);
            x68Var.R = ex2Var;
            ex2Var.setAlpha(0.0f);
            x68Var.R.setScaleX(0.1f);
            x68Var.R.setScaleY(0.1f);
            x68Var.R.setVisibility(4);
            x68Var.P.addView(x68Var.R, g2i.c(-1.0f, -1));
            if ((i2 == 1 || i2 == 2) && (s12Var = x68Var.V0) != null) {
                try {
                    if (s12Var.isShowing()) {
                        x68Var.V0.dismiss();
                    }
                } catch (Exception unused) {
                }
                x68Var.V0.B0();
                x68Var.V0 = null;
            }
        }
        if (i2 == 5) {
            if (x68Var.H != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= x68Var.H.users.size()) {
                        f = null;
                        break;
                    }
                    s8d s8dVar2 = x68Var.H.users.get(i3);
                    if (s8dVar2.id == x68Var.c) {
                        f = s8dVar2;
                        break;
                    }
                    i3++;
                }
            } else {
                f = zhf.h(x68Var.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) x68Var.fragmentView;
            x68Var.actionBar.setTitle(rf6.M0(2131743650, null));
            j44 j44Var = new j44(context2, null);
            x68Var.J0 = j44Var;
            j44Var.b();
            frameLayout2.addView(x68Var.J0, g2i.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context2);
            x68Var.P0 = frameLayout3;
            x68Var.g0.addView(frameLayout3, g2i.o(-1, 100));
            wf0 wf0Var = new wf0(context2);
            wf0Var.setRoundRadius(pm.M(32.0f));
            x68Var.P0.addView(wf0Var, g2i.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            wf0Var.g(f, new nd0(0, f));
            hse hseVar = new hse(context2);
            x68Var.K0 = hseVar;
            hseVar.getTextView().setGravity(1);
            long j = x68Var.c;
            hse hseVar2 = x68Var.K0;
            if (j == 0) {
                hseVar2.setText(rf6.M0(2131746996, null));
            } else {
                hseVar2.setText(pm.X2(rf6.a0("PassportRequest", null, 2131747010, iif.k(f, true))));
            }
            ((FrameLayout.LayoutParams) x68Var.K0.getTextView().getLayoutParams()).gravity = 1;
            x68Var.g0.addView(x68Var.K0, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context2);
            x68Var.M0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            bwe.s(x68Var.M0, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
            x68Var.g0.addView(x68Var.M0, g2i.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context2);
            x68Var.N0 = textView;
            textView.setTextSize(1, 14.0f);
            x68Var.N0.setGravity(1);
            x68Var.N0.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), pm.M(17.0f));
            bwe.X(x68Var.N0, ave.v6, null);
            x68Var.N0.setText(rf6.M0(2131743648, null));
            x68Var.g0.addView(x68Var.N0, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context2);
            x68Var.O0 = textView2;
            bwe.X(textView2, ave.l6, null);
            x68Var.O0.setGravity(17);
            x68Var.O0.setTextSize(1, 16.0f);
            x68Var.O0.setTypeface(pm.o());
            x68Var.O0.setText(rf6.M0(2131743649, null));
            x68Var.g0.addView(x68Var.O0, g2i.d(-1, 24.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            x68Var.O0.setOnClickListener(new q58(x68Var, (byte) 11));
            x68Var.c0 = new EditTextBoldCursor[1];
            x68Var.d0 = new ViewGroup[]{new FrameLayout(context2)};
            x68Var.g0.addView(x68Var.d0[0], g2i.o(-1, 50));
            bwe.h(ave.X5, null, x68Var.d0[0]);
            x68Var.c0[0] = new EditTextBoldCursor(context2);
            x68Var.c0[0].setTag(0);
            x68Var.c0[0].setTextSize(1, 16.0f);
            bwe.D(x68Var.c0[0], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor = x68Var.c0[0];
            int i4 = ave.A6;
            bwe.X(editTextBoldCursor, i4, null);
            x68Var.c0[0].setBackgroundDrawable(null);
            bwe.v(x68Var.c0[0], i4, null);
            x68Var.c0[0].setCursorSize(pm.M(20.0f));
            x68Var.c0[0].setCursorWidth(1.5f);
            x68Var.c0[0].setInputType(ws7.M1);
            x68Var.c0[0].setMaxLines(1);
            x68Var.c0[0].setLines(1);
            x68Var.c0[0].setSingleLine(true);
            x68Var.c0[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            x68Var.c0[0].setTypeface(Typeface.DEFAULT);
            x68Var.c0[0].setImeOptions(268435462);
            x68Var.c0[0].setPadding(0, 0, 0, pm.M(6.0f));
            x68Var.c0[0].setGravity(rf6.a0 ? 5 : 3);
            x68Var.d0[0].addView(x68Var.c0[0], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            x68Var.c0[0].setOnEditorActionListener(new t58(x68Var, (byte) 4));
            x68Var.c0[0].setCustomSelectionActionModeCallback(new s48((byte) 2));
            hse hseVar3 = new hse(context2);
            x68Var.L0 = hseVar3;
            bwe.Z(hseVar3, context2, R.drawable.greydivider_bottom, ave.V6);
            x68Var.L0.setText(rf6.a0("PassportRequestPasswordInfo", null, 2131747009, new Object[0]));
            x68Var.g0.addView(x68Var.L0, g2i.o(-1, -2));
            TextView textView3 = new TextView(context2);
            x68Var.Q0 = textView3;
            bwe.X(textView3, ave.k6, null);
            x68Var.Q0.setTextSize(1, 14.0f);
            x68Var.Q0.setText(rf6.M0(2131750509, null));
            x68Var.Q0.setPadding(0, 0, 0, 0);
            x68Var.g0.addView(x68Var.Q0, g2i.t(-2, 30, (rf6.a0 ? 5 : 3) | 48, 21, 0, 21, 0));
            x68Var.Q0.setOnClickListener(new q58(x68Var, (byte) 12));
            x68Var.d2();
        } else if (i2 == 0) {
            if (x68Var.H != null) {
                for (int i5 = 0; i5 < x68Var.H.users.size(); i5++) {
                    s8d s8dVar3 = x68Var.H.users.get(i5);
                    if (s8dVar3.id == x68Var.c) {
                        s8dVar = s8dVar3;
                        break;
                    }
                }
            }
            s8dVar = null;
            FrameLayout frameLayout4 = (FrameLayout) x68Var.fragmentView;
            x68Var.actionBar.setTitle(rf6.M0(2131743650, null));
            x68Var.actionBar.y().a(1, R.drawable.msg_info);
            if (s8dVar != null) {
                FrameLayout frameLayout5 = new FrameLayout(context2);
                x68Var.g0.addView(frameLayout5, g2i.o(-1, 100));
                wf0 wf0Var2 = new wf0(context2);
                wf0Var2.setRoundRadius(pm.M(32.0f));
                frameLayout5.addView(wf0Var2, g2i.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                wf0Var2.g(s8dVar, new nd0(0, s8dVar));
                hse hseVar4 = new hse(context2);
                x68Var.r0 = hseVar4;
                bwe.Z(hseVar4, context2, R.drawable.greydivider_top, ave.V6);
                x68Var.r0.setText(pm.X2(rf6.a0("PassportRequest", null, 2131747010, iif.k(s8dVar, true))));
                x68Var.r0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) x68Var.r0.getTextView().getLayoutParams()).gravity = 1;
                x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
            }
            xi5 xi5Var = new xi5(context2);
            x68Var.n0 = xi5Var;
            xi5Var.setText(rf6.M0(2131747008, null));
            bwe.h(ave.X5, null, x68Var.n0);
            x68Var.g0.addView(x68Var.n0, g2i.o(-1, -2));
            tdd tddVar = x68Var.H;
            if (tddVar != null) {
                int size = tddVar.required_types.size();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                boolean z2 = false;
                int i7 = 0;
                boolean z3 = false;
                int i8 = 0;
                while (true) {
                    sucVar = suc.a;
                    sucVar2 = suc.r;
                    if (i6 >= size) {
                        break;
                    }
                    cuc cucVar = x68Var.H.required_types.get(i6);
                    if (cucVar instanceof duc) {
                        duc ducVar3 = (duc) cucVar;
                        if (w1(ducVar3.type)) {
                            arrayList4.add(ducVar3);
                            i7++;
                        } else if (v1(ducVar3.type)) {
                            arrayList5.add(ducVar3);
                            i8++;
                        } else {
                            suc sucVar3 = ducVar3.type;
                            if (sucVar3 == sucVar2) {
                                z2 = true;
                            } else if (sucVar3 == sucVar) {
                                z3 = true;
                            }
                        }
                    } else if (cucVar instanceof euc) {
                        euc eucVar = (euc) cucVar;
                        if (!eucVar.types.isEmpty()) {
                            cuc cucVar2 = eucVar.types.get(0);
                            if (cucVar2 instanceof duc) {
                                duc ducVar4 = (duc) cucVar2;
                                if (w1(ducVar4.type)) {
                                    int size2 = eucVar.types.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        cuc cucVar3 = eucVar.types.get(i9);
                                        if (cucVar3 instanceof duc) {
                                            arrayList4.add((duc) cucVar3);
                                        }
                                    }
                                    i7++;
                                } else if (v1(ducVar4.type)) {
                                    int size3 = eucVar.types.size();
                                    for (int i10 = 0; i10 < size3; i10++) {
                                        cuc cucVar4 = eucVar.types.get(i10);
                                        if (cucVar4 instanceof duc) {
                                            arrayList5.add((duc) cucVar4);
                                        }
                                    }
                                    i8++;
                                }
                            }
                        }
                    }
                    i6++;
                }
                boolean z4 = !z2 || i7 > 1;
                boolean z5 = !z3 || i8 > 1;
                int i11 = 0;
                while (i11 < size) {
                    cuc cucVar5 = x68Var.H.required_types.get(i11);
                    if (cucVar5 instanceof duc) {
                        duc ducVar5 = (duc) cucVar5;
                        suc sucVar4 = ducVar5.type;
                        if (sucVar4 == suc.s || sucVar4 == suc.d) {
                            ducVar2 = ducVar5;
                            arrayList = null;
                            z = false;
                        } else if (sucVar4 == sucVar2) {
                            if (!z4) {
                                arrayList3 = arrayList4;
                                arrayList = arrayList3;
                                z = false;
                                ducVar2 = ducVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            ducVar2 = ducVar5;
                        } else if (sucVar4 == sucVar) {
                            if (!z5) {
                                arrayList3 = arrayList5;
                                arrayList = arrayList3;
                                z = false;
                                ducVar2 = ducVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            ducVar2 = ducVar5;
                        } else {
                            if (z4 && w1(sucVar4)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(ducVar5);
                                ducVar5 = new duc();
                                ducVar5.type = sucVar2;
                            } else {
                                if (z5 && v1(ducVar5.type)) {
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(ducVar5);
                                    ducVar5 = new duc();
                                    ducVar5.type = sucVar;
                                }
                                i11++;
                            }
                            arrayList = arrayList2;
                            z = true;
                            ducVar2 = ducVar5;
                        }
                        x68Var = this;
                        x68Var.T0(context, ducVar2, arrayList, z, i11 != size + (-1));
                        i11++;
                    } else {
                        if (cucVar5 instanceof euc) {
                            euc eucVar2 = (euc) cucVar5;
                            if (!eucVar2.types.isEmpty()) {
                                cuc cucVar6 = eucVar2.types.get(0);
                                if (cucVar6 instanceof duc) {
                                    duc ducVar6 = (duc) cucVar6;
                                    if ((z4 && w1(ducVar6.type)) || (z5 && v1(ducVar6.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = eucVar2.types.size();
                                        int i12 = 0;
                                        while (i12 < size4) {
                                            cuc cucVar7 = eucVar2.types.get(i12);
                                            euc eucVar3 = eucVar2;
                                            if (cucVar7 instanceof duc) {
                                                arrayList.add((duc) cucVar7);
                                            }
                                            i12++;
                                            eucVar2 = eucVar3;
                                        }
                                        if (w1(ducVar6.type)) {
                                            ducVar = new duc();
                                            ducVar.type = sucVar2;
                                        } else {
                                            ducVar = new duc();
                                            ducVar.type = sucVar;
                                        }
                                        ducVar2 = ducVar;
                                        z = true;
                                        x68Var = this;
                                        x68Var.T0(context, ducVar2, arrayList, z, i11 != size + (-1));
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                }
                context2 = context;
            }
            if (s8dVar != null) {
                hse hseVar5 = new hse(context2);
                x68Var.r0 = hseVar5;
                bwe.Z(hseVar5, context2, R.drawable.greydivider_bottom, ave.V6);
                hse hseVar6 = x68Var.r0;
                int i13 = ave.v6;
                hseVar6.setLinkTextColorKey(i13);
                if (TextUtils.isEmpty(x68Var.H.privacy_policy_url)) {
                    wueVar = null;
                    x68Var.r0.setText(pm.X2(rf6.a0("PassportNoPolicy", null, 2131747025, iif.k(s8dVar, true), s8dVar.username)));
                } else {
                    String a0 = rf6.a0("PassportPolicy", null, 2131747013, iif.k(s8dVar, true), s8dVar.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        x68Var.r0.getTextView().setMovementMethod(new lm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new g41(x68Var, (byte) 10), indexOf, lastIndexOf - 1, 33);
                    }
                    x68Var.r0.setText(spannableStringBuilder);
                    wueVar = null;
                }
                bwe.C(x68Var.r0.getTextView(), i13, wueVar);
                x68Var.r0.getTextView().setGravity(1);
                x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context2);
            x68Var.U = frameLayout6;
            int i14 = ave.ai;
            int v0 = ave.v0(null, i14, false);
            int i15 = ave.bi;
            rq9 e0 = ave.e0(v0, ave.v0(null, i15, false));
            xve M = bwe.M(i14);
            xve M2 = bwe.M(i15);
            frameLayout6.setBackground(e0);
            bwe.j(frameLayout6, e0, M, M2, null);
            frameLayout4.addView(x68Var.U, g2i.e(-1, 48, 80));
            x68Var.U.setOnClickListener(new q58(x68Var, (byte) 15));
            TextView textView4 = new TextView(context2);
            x68Var.S = textView4;
            textView4.setCompoundDrawablePadding(pm.M(8.0f));
            x68Var.S.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            bwe.X(x68Var.S, ave.ci, null);
            x68Var.S.setText(rf6.M0(2131747130, null));
            x68Var.S.setTextSize(1, 14.0f);
            x68Var.S.setGravity(17);
            x68Var.S.setTypeface(pm.o());
            x68Var.U.addView(x68Var.S, g2i.e(-2, -1, 17));
            ex2 ex2Var2 = new ex2(context2, 0);
            x68Var.T = ex2Var2;
            ex2Var2.setVisibility(4);
            x68Var.U.addView(x68Var.T, g2i.c(-1.0f, -1));
            View view = new View(context2);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, g2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i2 == 1) {
            f1(context);
            if (x68Var.a == null) {
                x68Var.a = x68Var.n1();
            }
        } else if (i2 == 2) {
            c1(context);
            if (x68Var.a == null) {
                x68Var.a = x68Var.n1();
            }
        } else if (i2 == 3) {
            h1(context);
        } else if (i2 == 4) {
            x68Var.actionBar.setTitle(rf6.M0(2131747107, null));
            if (TextUtils.isEmpty(x68Var.h1)) {
                i = -1;
            } else {
                pte pteVar = new pte(context2);
                bwe.X(pteVar.getTextView(), ave.k6, null);
                rq9 L0 = ave.L0(true);
                xve M3 = bwe.M(ave.X5);
                xve M4 = bwe.M(ave.c6);
                pteVar.setBackground(L0);
                bwe.j(pteVar, L0, M3, M4, null);
                pteVar.b(rf6.a0("PassportPhoneUseSame", null, 2131747016, x68Var.h1), false);
                x68Var.g0.addView(pteVar, g2i.o(-1, -2));
                pteVar.setOnClickListener(new q58(x68Var, (byte) 0));
                hse hseVar7 = new hse(context2);
                x68Var.r0 = hseVar7;
                bwe.Z(hseVar7, context2, R.drawable.greydivider_bottom, ave.V6);
                x68Var.r0.setText(rf6.M0(2131747015, null));
                i = -1;
                x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
            }
            x68Var.c0 = new EditTextBoldCursor[1];
            FrameLayout frameLayout7 = new FrameLayout(context2);
            x68Var.g0.addView(frameLayout7, g2i.o(i, 50));
            bwe.h(ave.X5, null, frameLayout7);
            x68Var.c0[0] = new EditTextBoldCursor(context2);
            x68Var.c0[0].setTag(0);
            x68Var.c0[0].setTextSize(1, 16.0f);
            bwe.D(x68Var.c0[0], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = x68Var.c0[0];
            int i16 = ave.A6;
            bwe.X(editTextBoldCursor2, i16, null);
            x68Var.c0[0].setBackgroundDrawable(null);
            bwe.v(x68Var.c0[0], i16, null);
            x68Var.c0[0].setCursorSize(pm.M(20.0f));
            x68Var.c0[0].setCursorWidth(1.5f);
            x68Var.c0[0].setInputType(33);
            x68Var.c0[0].setImeOptions(268435462);
            x68Var.c0[0].setHint(rf6.M0(2131746908, null));
            guc gucVar = x68Var.L;
            if (gucVar != null) {
                ztc ztcVar = gucVar.plain_data;
                if (ztcVar instanceof auc) {
                    auc aucVar = (auc) ztcVar;
                    if (!TextUtils.isEmpty(aucVar.email)) {
                        b = 0;
                        x68Var.c0[0].setText(aucVar.email);
                        EditTextBoldCursor editTextBoldCursor3 = x68Var.c0[b];
                        editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                        x68Var.c0[b].setPadding(b, b, b, pm.M(6.0f));
                        x68Var.c0[b].setGravity(!rf6.a0 ? 5 : 3);
                        frameLayout7.addView(x68Var.c0[b], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        x68Var.c0[b].setOnEditorActionListener(new t58(x68Var, b));
                        hse hseVar8 = new hse(context2);
                        x68Var.r0 = hseVar8;
                        bwe.Z(hseVar8, context2, R.drawable.greydivider_bottom, ave.V6);
                        x68Var.r0.setText(rf6.M0(2131747104, null));
                        x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
                    }
                }
            }
            b = 0;
            EditTextBoldCursor editTextBoldCursor32 = x68Var.c0[b];
            editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
            x68Var.c0[b].setPadding(b, b, b, pm.M(6.0f));
            x68Var.c0[b].setGravity(!rf6.a0 ? 5 : 3);
            frameLayout7.addView(x68Var.c0[b], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            x68Var.c0[b].setOnEditorActionListener(new t58(x68Var, b));
            hse hseVar82 = new hse(context2);
            x68Var.r0 = hseVar82;
            bwe.Z(hseVar82, context2, R.drawable.greydivider_bottom, ave.V6);
            x68Var.r0.setText(rf6.M0(2131747104, null));
            x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
        } else {
            HashMap hashMap = x68Var.w1;
            if (i2 == 6) {
                x68Var.actionBar.setTitle(rf6.M0(2131747107, null));
                x68Var.c0 = new EditTextBoldCursor[1];
                FrameLayout frameLayout8 = new FrameLayout(context2);
                x68Var.g0.addView(frameLayout8, g2i.o(-1, 50));
                bwe.h(ave.X5, null, frameLayout8);
                byte b3 = 0;
                x68Var.c0[0] = new EditTextBoldCursor(context2);
                x68Var.c0[0].setTag(0);
                x68Var.c0[0].setTextSize(1, 16.0f);
                bwe.D(x68Var.c0[0], ave.B6, null);
                EditTextBoldCursor editTextBoldCursor4 = x68Var.c0[0];
                int i17 = ave.A6;
                bwe.X(editTextBoldCursor4, i17, null);
                x68Var.c0[0].setBackgroundDrawable(null);
                bwe.v(x68Var.c0[0], i17, null);
                x68Var.c0[0].setCursorSize(pm.M(20.0f));
                x68Var.c0[0].setCursorWidth(1.5f);
                x68Var.c0[0].setInputType(3);
                x68Var.c0[0].setImeOptions(268435462);
                x68Var.c0[0].setHint(rf6.M0(2131747106, null));
                EditTextBoldCursor editTextBoldCursor5 = x68Var.c0[0];
                editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                x68Var.c0[0].setPadding(0, 0, 0, pm.M(6.0f));
                x68Var.c0[0].setGravity(rf6.a0 ? 5 : 3);
                frameLayout8.addView(x68Var.c0[0], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                x68Var.c0[0].setOnEditorActionListener(new t58(x68Var, (byte) 5));
                x68Var.c0[0].addTextChangedListener(new k68(x68Var, b3));
                hse hseVar9 = new hse(context2);
                x68Var.r0 = hseVar9;
                bwe.Z(hseVar9, context2, R.drawable.greydivider_bottom, ave.V6);
                x68Var.r0.setText(rf6.a0("PassportEmailVerifyInfo", null, 2131747103, hashMap.get("email")));
                x68Var.g0.addView(x68Var.r0, g2i.o(-1, -2));
            } else if (i2 == 7) {
                x68Var.actionBar.setTitle(rf6.M0(2131747020, null));
                FrameLayout frameLayout9 = new FrameLayout(context2);
                x68Var.f0.addView(frameLayout9, g2i.x(-1, -2, 51));
                for (int i18 = 0; i18 < 3; i18++) {
                    t68 t68Var = new t68(x68Var, context2, i18 + 2);
                    iqa[] iqaVarArr = x68Var.N1;
                    iqaVarArr[i18] = t68Var;
                    t68Var.setVisibility(8);
                    frameLayout9.addView(iqaVarArr[i18], g2i.d(-1, -1.0f, 51, pm.S1() ? 26.0f : 18.0f, 30.0f, pm.S1() ? 26.0f : 18.0f, 0.0f));
                }
                Bundle bundle = new Bundle();
                bundle.putString("phone", (String) hashMap.get("phone"));
                x68Var.m1(bundle, x68Var.O, false);
            } else if (i2 == 8) {
                g1(context);
            }
        }
        return x68Var.fragmentView;
    }

    public final void d1() {
        if (getParentActivity() == null || this.V0 != null) {
            return;
        }
        s12 s12Var = new s12(getParentActivity(), this, false, false);
        this.V0 = s12Var;
        s12Var.g3 = new fx6((Object) this, (byte) 7);
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            led ledVar = this.N;
            if (ledVar == null || this.R0 != 0) {
                imageView.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setVisibility(8);
                this.J0.setVisibility(0);
                return;
            }
            boolean z = ledVar.has_password;
            hse hseVar = this.K0;
            if (!z) {
                hseVar.setVisibility(0);
                this.M0.setVisibility(0);
                this.N0.setVisibility(0);
                this.O0.setVisibility(0);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setLayoutParams(g2i.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.J0.setVisibility(8);
                return;
            }
            hseVar.setVisibility(0);
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.J0.setVisibility(8);
            this.P0.setVisibility(0);
            this.d0[0].setVisibility(0);
            this.P.setVisibility(0);
            this.Q0.setVisibility(0);
            this.L0.setVisibility(0);
            this.K0.setLayoutParams(g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.c0 != null) {
                led ledVar2 = this.N;
                if (ledVar2 == null || TextUtils.isEmpty(ledVar2.hint)) {
                    this.c0[0].setHint(rf6.M0(2131748332, null));
                } else {
                    this.c0[0].setHint(this.N.hint);
                }
            }
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        v68 v68Var;
        t7 t7Var;
        if (i != ws7.W1) {
            if (i == ws7.X1 || i != ws7.r0) {
                return;
            }
            if (objArr == null || objArr.length <= 0) {
                this.N = null;
                H1();
            } else {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    oed oedVar = new oed();
                    this.N = oedVar;
                    oedVar.current_algo = (umc) objArr[1];
                    oedVar.new_secure_algo = (vtc) objArr[2];
                    oedVar.secure_random = (byte[]) objArr[3];
                    oedVar.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    led ledVar = this.N;
                    ledVar.hint = (String) objArr[5];
                    ledVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    ledVar.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.c0[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.R0 = (byte) 2;
                    }
                }
            }
            d2();
            return;
        }
        String str = (String) objArr[0];
        HashMap hashMap = this.s1;
        m2a m2aVar = (m2a) hashMap.get(str);
        if (m2aVar != null) {
            m2aVar.d = (t1c) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                t7Var.setEnabled(true);
                this.P.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.r1;
            if (hashMap2 != null && (v68Var = (v68) hashMap2.get(m2aVar)) != null) {
                v68Var.a(true);
            }
            HashMap hashMap3 = this.C1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                b1(false);
            }
            byte b = m2aVar.i;
            if (b == 0) {
                if (this.r0 != null && !TextUtils.isEmpty(this.D1)) {
                    this.r0.setText(this.D1);
                }
                hashMap3.remove("files_all");
                return;
            }
            if (b == 4) {
                if (this.s0 != null && !TextUtils.isEmpty(this.E1)) {
                    this.s0.setText(this.E1);
                }
                hashMap3.remove("translation_all");
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        s12 s12Var = this.V0;
        if (s12Var == null || this.visibleDialog != s12Var) {
            super.dismissCurrentDialog();
            return;
        }
        s12Var.s1.q0(false);
        this.V0.d();
        this.V0.s1.z0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.V0 && super.dismissDialogOnPause(dialog);
    }

    public final void e1() {
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), new jk6(this, zArr, (byte) 17));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        String M0 = rf6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = this.z0;
        suc sucVar = suc.r;
        suc sucVar2 = suc.a;
        duc ducVar = this.I;
        if (z && this.J == null && ducVar.type == sucVar2) {
            bfVar.X = rf6.M0(2131747125, null);
        } else if (z && this.J == null && ducVar.type == sucVar) {
            bfVar.X = rf6.M0(2131747118, null);
        } else {
            bfVar.X = rf6.M0(2131747122, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            bh2 bh2Var = new bh2(getParentActivity(), 1);
            rq9 L0 = ave.L0(false);
            xve M = bwe.M(ave.c6);
            bh2Var.setBackground(L0);
            bwe.j(bh2Var, L0, null, M, null);
            suc sucVar3 = ducVar.type;
            if (sucVar3 == sucVar2) {
                bh2Var.e(rf6.M0(2131747123, null), "", true, false, false);
            } else if (sucVar3 == sucVar) {
                bh2Var.e(rf6.M0(2131747121, null), "", true, false, false);
            }
            bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
            frameLayout.addView(bh2Var, g2i.e(-1, 48, 51));
            bh2Var.setOnClickListener(new nf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(bfVar);
    }

    public final void e2(int i) {
        suc sucVar;
        boolean z = true;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                pte pteVar = this.V;
                if (size >= 1) {
                    pteVar.b(rf6.M0(2131746985, null), false);
                    return;
                } else {
                    pteVar.b(rf6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            cse cseVar = this.a0;
            if (cseVar != null) {
                cseVar.setVisibility(this.n1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                pte pteVar2 = this.b0;
                if (size2 >= 1) {
                    pteVar2.b(rf6.M0(2131746985, null), false);
                    return;
                } else {
                    pteVar2.b(rf6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        suc sucVar2 = suc.c;
        suc sucVar3 = suc.e;
        if (i != 2) {
            if (i != 3 || this.Z == null) {
                return;
            }
            suc sucVar4 = this.J.type;
            if (sucVar4 == sucVar3 || sucVar4 == sucVar2) {
                this.j0.setVisibility(0);
                this.Z.setVisibility(this.q1 != null ? 8 : 0);
                return;
            } else {
                this.j0.setVisibility(8);
                this.Z.setVisibility(8);
                return;
            }
        }
        cse cseVar2 = this.Y;
        if (cseVar2 != null) {
            duc ducVar = this.J;
            if (ducVar == null || (!ducVar.selfie_required && (sucVar = ducVar.type) != sucVar3 && sucVar != sucVar2)) {
                z = false;
            }
            suc sucVar5 = ducVar.type;
            if (sucVar5 == suc.h || sucVar5 == suc.f) {
                cseVar2.a(rf6.M0(2131747042, null), rf6.M0(2131747041, null), z);
            } else {
                cseVar2.a(rf6.M0(2131747100, null), rf6.M0(2131747099, null), z);
            }
            this.Y.setVisibility(this.p1 != null ? 8 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(Context context) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        this.c1 = new HashMap();
        byte b = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        hse hseVar = new hse(context);
        this.t0 = hseVar;
        int i2 = ave.V6;
        bwe.Z(hseVar, context, R.drawable.greydivider_top, i2);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, g2i.o(-1, -2));
        b1(true);
        duc ducVar = this.J;
        byte b2 = 4;
        duc ducVar2 = this.I;
        byte b3 = 3;
        wue wueVar = null;
        if (ducVar != null) {
            xi5 xi5Var = new xi5(context);
            this.n0 = xi5Var;
            if (this.z0) {
                xi5Var.setText(rf6.M0(2131747108, null));
            } else {
                xi5Var.setText(rf6.M0(2131747007, null));
            }
            xi5 xi5Var2 = this.n0;
            i = ave.X5;
            bwe.h(i, null, xi5Var2);
            this.g0.addView(this.n0, g2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, g2i.o(-1, -2));
            cse cseVar = new cse(context);
            this.Y = cseVar;
            rq9 L0 = ave.L0(true);
            xve M = bwe.M(i);
            int i3 = ave.c6;
            xve M2 = bwe.M(i3);
            cseVar.setBackground(L0);
            bwe.j(cseVar, L0, M, M2, null);
            this.g0.addView(this.Y, g2i.o(-1, -2));
            this.Y.setOnClickListener(new q58(this, b));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, g2i.o(-1, -2));
            boolean z = this.J.selfie_required;
            cse cseVar2 = new cse(context);
            this.Z = cseVar2;
            rq9 L02 = ave.L0(true);
            xve M3 = bwe.M(i);
            xve M4 = bwe.M(i3);
            cseVar2.setBackground(L02);
            bwe.j(cseVar2, L02, M3, M4, null);
            this.Z.a(rf6.M0(2131747004, null), rf6.M0(2131747003, null), z);
            this.g0.addView(this.Z, g2i.o(-1, -2));
            this.Z.setOnClickListener(new q58(this, b3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, g2i.o(-1, -2));
                cse cseVar3 = new cse(context);
                this.a0 = cseVar3;
                rq9 L03 = ave.L0(true);
                xve M5 = bwe.M(i);
                xve M6 = bwe.M(i3);
                cseVar3.setBackground(L03);
                bwe.j(cseVar3, L03, M5, M6, null);
                this.a0.a(rf6.M0(2131746995, null), rf6.M0(2131746994, null), ducVar2.translation_required);
                this.g0.addView(this.a0, g2i.o(-1, -2));
                this.a0.setOnClickListener(new q58(this, b2));
            }
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, R.drawable.greydivider, i2);
            this.r0.setText(rf6.M0(2131747021, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
            if (this.J.translation_required) {
                xi5 xi5Var3 = new xi5(context);
                this.n0 = xi5Var3;
                xi5Var3.setText(rf6.M0(2131746987, null));
                bwe.h(i, null, this.n0);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, g2i.o(-1, -2));
                pte pteVar = new pte(context);
                this.b0 = pteVar;
                rq9 L04 = ave.L0(true);
                xve M7 = bwe.M(i);
                xve M8 = bwe.M(i3);
                pteVar.setBackground(L04);
                bwe.j(pteVar, L04, M7, M8, null);
                this.g0.addView(this.b0, g2i.o(-1, -2));
                this.b0.setOnClickListener(new q58(this, (byte) 5));
                hse hseVar3 = new hse(context);
                this.s0 = hseVar3;
                bwe.Z(hseVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = rf6.M0(2131747135, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    suc sucVar = this.J.type;
                    if (sucVar == suc.h) {
                        String M02 = rf6.M0(2131747145, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (sucVar == suc.f) {
                        String M03 = rf6.M0(2131747148, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (sucVar == suc.e) {
                        String M04 = rf6.M0(2131747150, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (sucVar == suc.c) {
                        String M05 = rf6.M0(2131747151, null);
                        this.E1 = M05;
                        str4 = M05;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.B1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.E1);
                        spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, g2i.o(-1, -2));
            }
        } else {
            pte pteVar2 = new pte(context);
            this.v0 = pteVar2;
            rq9 L05 = ave.L0(true);
            int i4 = ave.X5;
            xve M9 = bwe.M(i4);
            xve M10 = bwe.M(ave.c6);
            pteVar2.setBackground(L05);
            bwe.j(pteVar2, L05, M9, M10, null);
            this.v0.b(rf6.M0(2131747002, null), false);
            this.g0.addView(this.v0, g2i.o(-1, -2));
            this.v0.setOnClickListener(new q58(this, (byte) 6));
            hse hseVar4 = new hse(context);
            this.r0 = hseVar4;
            bwe.Z(hseVar4, context, R.drawable.greydivider, i2);
            this.r0.setText(rf6.M0(2131747001, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
            i = i4;
        }
        xi5 xi5Var4 = new xi5(context);
        this.n0 = xi5Var4;
        if (this.z0) {
            xi5Var4.setText(rf6.M0(2131747110, null));
        } else {
            xi5Var4.setText(rf6.M0(2131747024, null));
        }
        bwe.h(i, null, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
        int i5 = 7;
        int i6 = this.J != null ? 9 : 7;
        this.c0 = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i7 >= i6) {
                iga igaVar = new iga(context, (dd8) null);
                this.q0 = igaVar;
                this.g0.addView(igaVar, g2i.o(-1, -2));
                xi5 xi5Var5 = new xi5(context);
                this.n0 = xi5Var5;
                bwe.h(ave.X5, null, xi5Var5);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.e0[i8] = editTextBoldCursor;
                    a68 a68Var = new a68(context, editTextBoldCursor, (byte) 2);
                    a68Var.setWillNotDraw(false);
                    this.g0.addView(a68Var, g2i.o(-1, 64));
                    int i10 = ave.X5;
                    bwe.h(i10, null, a68Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.X = view;
                        bwe.h(i10, null, view);
                        this.g0.addView(this.X, g2i.o(-1, 6));
                    }
                    this.e0[i8].setTag(Integer.valueOf(i8));
                    this.e0[i8].setSupportRtlHint(true);
                    this.e0[i8].setTextSize(1, 16.0f);
                    bwe.A(this.e0[i8], ave.B6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.e0[i8];
                    int i11 = ave.A6;
                    bwe.X(editTextBoldCursor2, i11, null);
                    bwe.z(this.e0[i8], ave.F6, null);
                    this.e0[i8].setTransformHintToHeader(true);
                    this.e0[i8].setBackgroundDrawable(null);
                    bwe.v(this.e0[i8], i11, null);
                    this.e0[i8].setCursorSize(pm.M(20.0f));
                    this.e0[i8].setCursorWidth(1.5f);
                    bwe.F(this.e0[i8], ave.e6, ave.f6, ave.j7, null);
                    this.e0[i8].setInputType(16385);
                    this.e0[i8].setImeOptions(268435461);
                    if (i8 == 0) {
                        str = "first_name_native";
                    } else if (i8 == 1) {
                        str = "middle_name_native";
                    } else if (i8 == 2) {
                        str = "last_name_native";
                    } else {
                        i8++;
                    }
                    U1(hashMap2, this.e0[i8], str);
                    EditTextBoldCursor editTextBoldCursor3 = this.e0[i8];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    byte b4 = 2;
                    if (i8 == 0 || i8 == 2 || i8 == 1) {
                        this.e0[i8].addTextChangedListener(new c68(this, editTextBoldCursor, str, b4));
                    }
                    this.e0[i8].setPadding(0, 0, 0, 0);
                    this.e0[i8].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var.addView(this.e0[i8], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i8].setOnEditorActionListener(new t58(this, (byte) 2));
                    i8++;
                }
                hse hseVar5 = new hse(context);
                this.u0 = hseVar5;
                this.g0.addView(hseVar5, g2i.o(-1, -2));
                long j = this.c;
                guc gucVar = this.M;
                if (((j == 0 && this.J != null) || this.L == null || this.z0) && gucVar == null) {
                    bwe.Z(this.u0, context, R.drawable.greydivider_bottom, ave.V6);
                } else {
                    if (gucVar != null) {
                        S0(gucVar.files);
                        rtc rtcVar = gucVar.front_side;
                        if (rtcVar instanceof stc) {
                            R0((stc) rtcVar, 2);
                        }
                        rtc rtcVar2 = gucVar.reverse_side;
                        if (rtcVar2 instanceof stc) {
                            R0((stc) rtcVar2, 3);
                        }
                        rtc rtcVar3 = gucVar.selfie;
                        if (rtcVar3 instanceof stc) {
                            R0((stc) rtcVar3, 1);
                        }
                        U0(gucVar.translation);
                    }
                    pte pteVar3 = new pte(context);
                    bwe.X(pteVar3.getTextView(), ave.j7, null);
                    rq9 L06 = ave.L0(true);
                    xve M11 = bwe.M(ave.X5);
                    xve M12 = bwe.M(ave.c6);
                    pteVar3.setBackground(L06);
                    bwe.j(pteVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        pteVar3.b(rf6.M0(2131747119, null), false);
                    } else {
                        pteVar3.b(rf6.M0(2131747124, null), false);
                    }
                    this.g0.addView(pteVar3, g2i.o(-1, -2));
                    pteVar3.setOnClickListener(new q58(this, (byte) 2));
                    hse hseVar6 = this.u0;
                    int i12 = ave.V6;
                    bwe.Z(hseVar6, context, R.drawable.greydivider, i12);
                    iga igaVar2 = new iga(context, (dd8) null);
                    this.p0 = igaVar2;
                    bwe.Z(igaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.g0.addView(this.p0, g2i.o(-1, -2));
                }
                b2();
                Z0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.c0[i7] = editTextBoldCursor4;
            a68 a68Var2 = new a68(context, editTextBoldCursor4, b);
            a68Var2.setWillNotDraw(false);
            this.g0.addView(a68Var2, g2i.o(-1, 64));
            int i13 = ave.X5;
            bwe.h(i13, wueVar, a68Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.W = view2;
                bwe.h(i13, wueVar, view2);
                this.g0.addView(this.W, g2i.o(-1, 6));
            }
            if (this.z0 && this.J != null && i7 < i5) {
                a68Var2.setVisibility(8);
                View view3 = this.W;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.c0[i7].setTag(Integer.valueOf(i7));
            this.c0[i7].setSupportRtlHint(true);
            this.c0[i7].setTextSize(1, 16.0f);
            bwe.A(this.c0[i7], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.c0[i7];
            int i14 = ave.A6;
            bwe.X(editTextBoldCursor5, i14, null);
            bwe.z(this.c0[i7], ave.F6, null);
            this.c0[i7].setTransformHintToHeader(true);
            this.c0[i7].setBackgroundDrawable(null);
            bwe.v(this.c0[i7], i14, null);
            this.c0[i7].setCursorSize(pm.M(20.0f));
            this.c0[i7].setCursorWidth(1.5f);
            bwe.F(this.c0[i7], ave.e6, ave.f6, ave.j7, null);
            if (i7 == 5 || i7 == 6) {
                this.c0[i7].setOnTouchListener(new s58(this, (byte) 0));
                this.c0[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.c0[i7].setOnTouchListener(new h8(this, context, (byte) 6));
                this.c0[i7].setInputType(0);
                this.c0[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new s58(this, b));
                    this.c0[i7].setInputType(0);
                    this.c0[i7].setFocusable(false);
                } else {
                    editTextBoldCursorArr[i7].setInputType(16385);
                    this.c0[i7].setImeOptions(268435461);
                }
            }
            HashMap hashMap3 = this.x1;
            switch (i7) {
                case 0:
                    boolean z2 = ducVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(rf6.M0(2131747033, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(rf6.M0(2131747036, null));
                    }
                    str2 = "first_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.c0[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    } else {
                        this.c0[i7].addTextChangedListener(new d68(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 1:
                    boolean z3 = ducVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(rf6.M0(2131747037, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(rf6.M0(2131747039, null));
                    }
                    str2 = "middle_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.c0[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 2:
                    boolean z4 = ducVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(rf6.M0(2131746988, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(rf6.M0(2131746990, null));
                    }
                    str2 = "last_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.c0[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 3:
                    this.c0[i7].setHintText(rf6.M0(2131747129, null));
                    str2 = "birth_date";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.c0[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 4:
                    this.c0[i7].setHintText(rf6.M0(2131747098, null));
                    str2 = "gender";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.c0[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 5:
                    this.c0[i7].setHintText(rf6.M0(2131747128, null));
                    str2 = "country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.c0[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 6:
                    this.c0[i7].setHintText(rf6.M0(2131747006, null));
                    str2 = "residence_country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.c0[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 7:
                    this.c0[i7].setHintText(rf6.M0(2131747109, null));
                    str3 = "document_no";
                    String str7 = str3;
                    hashMap2 = hashMap3;
                    str2 = str7;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.c0[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
                case 8:
                    this.c0[i7].setHintText(rf6.M0(2131747102, null));
                    str3 = "expiry_date";
                    String str72 = str3;
                    hashMap2 = hashMap3;
                    str2 = str72;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.c0[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new c68(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((rf6.a0 ? 5 : 3) | 16);
                    a68Var2.addView(this.c0[i7], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new t58(this, b));
                    break;
            }
            i7++;
            i5 = 7;
            wueVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(Context context) {
        duc ducVar;
        ArrayList arrayList;
        boolean z;
        x68 x68Var = this;
        Context context2 = context;
        x68Var.actionBar.setTitle(rf6.M0(2131743650, null));
        x68Var.actionBar.y().a(1, R.drawable.msg_info);
        xi5 xi5Var = new xi5(context2);
        x68Var.n0 = xi5Var;
        xi5Var.setText(rf6.M0(2131747011, null));
        xi5 xi5Var2 = x68Var.n0;
        int i = ave.X5;
        bwe.h(i, null, xi5Var2);
        x68Var.g0.addView(x68Var.n0, g2i.o(-1, -2));
        iga igaVar = new iga(context2, (dd8) null);
        x68Var.p0 = igaVar;
        int i2 = ave.V6;
        bwe.Z(igaVar, context2, R.drawable.greydivider, i2);
        x68Var.g0.addView(x68Var.p0, g2i.o(-1, -2));
        pte pteVar = new pte(context2);
        x68Var.B0 = pteVar;
        rq9 L0 = ave.L0(true);
        xve M = bwe.M(i);
        int i3 = ave.c6;
        xve M2 = bwe.M(i3);
        pteVar.setBackground(L0);
        bwe.j(pteVar, L0, M, M2, null);
        x68Var.B0.b(rf6.M0(2131747028, null), true);
        x68Var.g0.addView(x68Var.B0, g2i.o(-1, -2));
        x68Var.B0.setOnClickListener(new q58(x68Var, (byte) 9));
        pte pteVar2 = new pte(context2);
        x68Var.C0 = pteVar2;
        bwe.X(pteVar2.getTextView(), ave.j7, null);
        bwe.R(x68Var.C0, ave.L0(true), bwe.M(i), bwe.M(i3), null);
        x68Var.C0.b(rf6.M0(2131743647, null), false);
        x68Var.g0.addView(x68Var.C0, g2i.o(-1, -2));
        x68Var.C0.setOnClickListener(new q58(x68Var, (byte) 13));
        iga igaVar2 = new iga(context2, (dd8) null);
        x68Var.D0 = igaVar2;
        bwe.Z(igaVar2, context2, R.drawable.greydivider_bottom, i2);
        x68Var.g0.addView(x68Var.D0, g2i.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        x68Var.E0 = linearLayout;
        linearLayout.setOrientation(1);
        x68Var.E0.setGravity(17);
        bwe.Z(x68Var.E0, context2, R.drawable.greydivider_bottom, i2);
        boolean S1 = pm.S1();
        LinearLayout linearLayout2 = x68Var.g0;
        LinearLayout linearLayout3 = x68Var.E0;
        if (S1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, pm.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, pm.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        x68Var.F0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        bwe.s(x68Var.F0, ave.lj, null, PorterDuff.Mode.MULTIPLY);
        x68Var.E0.addView(x68Var.F0, g2i.o(-2, -2));
        TextView textView = new TextView(context2);
        x68Var.G0 = textView;
        int i4 = ave.t6;
        bwe.X(textView, i4, null);
        x68Var.G0.setGravity(17);
        x68Var.G0.setTextSize(1, 15.0f);
        x68Var.G0.setTypeface(pm.o());
        x68Var.G0.setText(rf6.M0(2131747029, null));
        TextView l = dd8.l(x68Var.E0, x68Var.G0, g2i.t(-2, -2, 17, 0, 16, 0, 0), context2);
        x68Var.H0 = l;
        bwe.X(l, i4, null);
        x68Var.H0.setGravity(17);
        x68Var.H0.setTextSize(1, 14.0f);
        x68Var.H0.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        x68Var.H0.setText(rf6.M0(2131747027, null));
        TextView l2 = dd8.l(x68Var.E0, x68Var.H0, g2i.t(-2, -2, 17, 0, 14, 0, 0), context2);
        x68Var.I0 = l2;
        int i5 = ave.k6;
        bwe.X(l2, i5, null);
        x68Var.I0.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        bwe.R(x68Var.I0, ave.d0(en2.p(ave.v0(null, i5, false), 32), 7, -1), null, bwe.g(i5, 32), null);
        x68Var.I0.setGravity(17);
        x68Var.I0.setTextSize(1, 15.0f);
        x68Var.I0.setTypeface(pm.o());
        x68Var.I0.setGravity(17);
        x68Var.I0.setText(rf6.M0(2131747028, null).toUpperCase());
        x68Var.E0.addView(x68Var.I0, g2i.t(-2, 30, 17, 0, 12, 0, 0));
        x68Var.I0.setOnClickListener(new q58(x68Var, (byte) 14));
        int size = x68Var.H.values.size();
        int i6 = 0;
        while (i6 < size) {
            guc gucVar = x68Var.H.values.get(i6);
            if (w1(gucVar.type)) {
                arrayList = new ArrayList();
                duc ducVar2 = new duc();
                ducVar2.type = gucVar.type;
                ducVar2.selfie_required = true;
                ducVar2.translation_required = true;
                arrayList.add(ducVar2);
                ducVar = new duc();
                ducVar.type = suc.r;
            } else if (v1(gucVar.type)) {
                arrayList = new ArrayList();
                duc ducVar3 = new duc();
                ducVar3.type = gucVar.type;
                ducVar3.translation_required = true;
                arrayList.add(ducVar3);
                ducVar = new duc();
                ducVar.type = suc.a;
            } else {
                duc ducVar4 = new duc();
                ducVar4.type = gucVar.type;
                ducVar = ducVar4;
                arrayList = null;
                z = false;
                x68Var.T0(context2, ducVar, arrayList, z, i6 != size + (-1));
                i6++;
                x68Var = this;
                context2 = context;
            }
            z = true;
            x68Var.T0(context2, ducVar, arrayList, z, i6 != size + (-1));
            i6++;
            x68Var = this;
            context2 = context;
        }
        c2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new dwe((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X6));
            i2++;
        }
        Iterator it = this.r1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new dwe((v68) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{v68.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        }
        int i3 = ave.X5;
        arrayList.add(new dwe(this.g0, TLObject.FLAG_28, new Class[]{cse.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.g0, TLObject.FLAG_28, new Class[]{pte.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.g0, TLObject.FLAG_28, new Class[]{w68.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new dwe((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                arrayList.add(new dwe(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
                arrayList.add(new dwe(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
                i4++;
            }
        } else {
            arrayList.add(new dwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
            arrayList.add(new dwe((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
            arrayList.add(new dwe((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
            arrayList.add(new dwe((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
            arrayList.add(new dwe((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new dwe((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                arrayList.add(new dwe(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
                arrayList.add(new dwe(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
                i++;
            }
        }
        arrayList.add(new dwe(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.ai));
        arrayList.add(new dwe(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(rf6.M0(2131747020, null));
        this.c1 = new HashMap();
        byte b = 3;
        byte b2 = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Y0.add(0, split[2]);
                this.Z0.put(split[2], split[0]);
                this.a1.put(split[0], split[2]);
                if (split.length > 3) {
                    this.b1.put(split[0], split[3]);
                }
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = zhf.h(this.currentAccount).f().phone;
        pte pteVar = new pte(context);
        bwe.X(pteVar.getTextView(), ave.k6, null);
        rq9 L0 = ave.L0(true);
        int i = ave.X5;
        xve M = bwe.M(i);
        xve M2 = bwe.M(ave.c6);
        pteVar.setBackground(L0);
        bwe.j(pteVar, L0, M, M2, null);
        pteVar.b(rf6.a0("PassportPhoneUseSame", null, 2131747016, oc8.g().f("+" + str3)), false);
        this.g0.addView(pteVar, g2i.o(-1, -2));
        pteVar.setOnClickListener(new q58(this, (byte) 16));
        hse hseVar = new hse(context);
        this.r0 = hseVar;
        bwe.Z(hseVar, context, R.drawable.greydivider_bottom, ave.V6);
        this.r0.setText(rf6.M0(2131747014, null));
        this.g0.addView(this.r0, g2i.o(-1, -2));
        xi5 xi5Var = new xi5(context);
        this.n0 = xi5Var;
        xi5Var.setText(rf6.M0(2131747017, null));
        bwe.h(i, null, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new rj5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = dd8.j(context, 0);
                this.g0.addView(frameLayout, g2i.o(-1, 50));
                bwe.h(ave.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, g2i.o(-1, 50));
                bwe.h(ave.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            bwe.D(this.c0[i2], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = ave.A6;
            bwe.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            bwe.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(pm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new s58(this, b));
                this.c0[i2].setText(rf6.M0(2131752057, null));
                this.c0[i2].setInputType(0);
                this.c0[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.A0 = textView;
                textView.setText("+");
                bwe.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, g2i.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(pm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], g2i.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new k68(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(rf6.M0(2131746904, null));
                    frameLayout.addView(this.c0[i2], g2i.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new hk2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, pm.M(6.0f));
                    this.c0[i2].setGravity(rf6.a0 ? 5 : 3);
                    frameLayout.addView(this.c0[i2], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new t58(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new z6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                bwe.h(ave.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, R.drawable.greydivider_bottom, ave.V6);
            this.r0.setText(rf6.M0(2131747018, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        hse hseVar22 = new hse(context);
        this.r0 = hseVar22;
        bwe.Z(hseVar22, context, R.drawable.greydivider_bottom, ave.V6);
        this.r0.setText(rf6.M0(2131747018, null));
        this.g0.addView(this.r0, g2i.o(-1, -2));
    }

    public final byte[] j1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.i1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.i1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.g1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!a1(bArr5, null)) {
            return null;
        }
        byte[] s = Utilities.s(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(s, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(s, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final duc ducVar, final duc ducVar2, final ArrayList arrayList, final boolean z, final r58 r58Var, final u58 u58Var, final boolean z2) {
        if (ducVar == null) {
            return;
        }
        dwd dwdVar = new dwd();
        if (!z2 || ducVar2 == null) {
            if (z) {
                dwdVar.types.add(ducVar.type);
            }
            if (ducVar2 != null) {
                dwdVar.types.add(ducVar2.type);
            }
        } else {
            dwdVar.types.add(ducVar2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dwdVar, new RequestDelegate() { // from class: z58
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new cc7(x68.this, jxbVar, u58Var, z2, ducVar2, ducVar, z, arrayList, r58Var));
            }
        });
    }

    public final hm2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(ws7.l3) + 32;
        while ((bArr.length + nextInt) % 16 != 0) {
            nextInt++;
        }
        byte[] bArr2 = new byte[nextInt];
        Utilities.b.nextBytes(bArr2);
        bArr2[0] = (byte) nextInt;
        int length = nextInt + bArr.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, 0, bArr3, 0, nextInt);
        System.arraycopy(bArr, 0, bArr3, nextInt, bArr.length);
        byte[] o = Utilities.o(length, bArr3, 0);
        byte[] s = Utilities.s(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] s2 = Utilities.s(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(s2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(s2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        hm2 hm2Var = new hm2((byte) 12, false);
        hm2Var.d = bArr3;
        hm2Var.b = bArr11;
        hm2Var.e = o;
        hm2Var.c = r1;
        hm2Var.f = new n2a(bArr4, bArr5);
        return hm2Var;
    }

    public final void m1(Bundle bundle, ahd ahdVar, boolean z) {
        bundle.putString("phoneHash", ahdVar.phone_code_hash);
        igd igdVar = ahdVar.next_type;
        if (igdVar == igd.a) {
            bundle.putInt("nextType", 4);
        } else if (igdVar == igd.b) {
            bundle.putInt("nextType", 3);
        } else if (igdVar == igd.e) {
            bundle.putInt("nextType", 2);
        }
        int i = ahdVar.timeout;
        if (i == 0) {
            i = 60;
            ahdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        ogd ogdVar = ahdVar.type;
        if (ogdVar instanceof qgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", ahdVar.type.length);
            V1(bundle, 2, z);
        } else if (ogdVar instanceof tgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", ahdVar.type.pattern);
            V1(bundle, 1, z);
        } else if (ogdVar instanceof xgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", ahdVar.type.length);
            V1(bundle, 0, z);
        }
    }

    public final String n1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.e0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.m1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((m2a) arrayList.get(i3)).b.id);
        }
        m2a m2aVar = this.p1;
        if (m2aVar != null) {
            sb.append(m2aVar.b.id);
        }
        m2a m2aVar2 = this.q1;
        if (m2aVar2 != null) {
            sb.append(m2aVar2.b.id);
        }
        m2a m2aVar3 = this.n1;
        if (m2aVar3 != null) {
            sb.append(m2aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((m2a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d1();
                s12 s12Var = this.V0;
                if (s12Var != null) {
                    s12Var.s1.E0(i, intent, this.U0);
                }
                this.U0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), rf6.M0(2131743246, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    gba gbaVar = new gba();
                    gbaVar.a = intent.getData();
                    arrayList.add(gbaVar);
                    R1(arrayList);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.M1;
                iqa[] iqaVarArr = this.N1;
                iqaVarArr[b].c(true);
                for (iqa iqaVar : iqaVarArr) {
                    if (iqaVar != null) {
                        iqaVar.f();
                    }
                }
            }
        } else if (i == 0 || i == 5) {
            if (z) {
                V0(false);
            }
        } else if (i == 1 || i == 2) {
            return !W0(z);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.P1) {
            ArrayList arrayList = this.Q1;
            if (arrayList.isEmpty()) {
                return;
            }
            getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.W1);
        ws7.f(this.currentAccount).b(this, ws7.X1);
        ws7.f(this.currentAccount).b(this, ws7.r0);
        ws7.f(this.currentAccount).b(this, ws7.t0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.W1);
        ws7.f(this.currentAccount).n(this, ws7.X1);
        ws7.f(this.currentAccount).n(this, ws7.r0);
        ws7.f(this.currentAccount).n(this, ws7.t0);
        int i = 0;
        V0(false);
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.d();
            this.V0.B0();
        }
        if (this.b == 7) {
            while (true) {
                iqa[] iqaVarArr = this.N1;
                if (i >= iqaVarArr.length) {
                    break;
                }
                iqa iqaVar = iqaVarArr[i];
                if (iqaVar != null) {
                    iqaVar.f();
                }
                i++;
            }
            bf bfVar = this.O1;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.E0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        s12 s12Var;
        pte pteVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (s12Var = this.V0) == null) {
            if (i2 == 3 && i == 6) {
                Z1(false, this.I1, this.J1, this.K1, this.L1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            s12Var.s1.k0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131746844, null);
            alertDialog$Builder.g(rf6.M0(2131746832, null), new u58(this, b));
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Q1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (pteVar = this.v0) == null) {
            return;
        }
        pteVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.F0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                pm.i3(new r58(this, b), 200L);
            }
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.f0;
            boolean z = false;
            if (scrollView != null) {
                pm.z3(scrollView, ave.v0(null, ave.m8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int v0 = ave.v0(null, ave.e6, false);
            int v02 = ave.v0(null, ave.f6, false);
            int v03 = ave.v0(null, ave.j7, false);
            if (z2 && (v0 != this.R1 || v02 != this.S1 || v03 != this.T1)) {
                z = true;
            }
            a2(this.c0, z2, z);
            a2(this.e0, z2, z);
            if (z) {
                this.R1 = v0;
                this.S1 = v02;
                this.T1 = v03;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            pm.h3(new r58(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    pm.J3(this.c0[0]);
                }
                if (this.R0 == 2) {
                    M1(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 7) {
            if (z) {
                this.N1[this.M1].j();
                return;
            }
            return;
        }
        if (i == 4) {
            if (z) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 2 || i == 1) {
            d1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        this.U0 = bundle.getString("path");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.U0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final guc t1(duc ducVar, boolean z) {
        String[] strArr;
        if (ducVar == null) {
            return null;
        }
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            guc gucVar = this.H.values.get(i);
            if (ducVar.type == gucVar.type) {
                if (z) {
                    if (ducVar.selfie_required && !(gucVar.selfie instanceof stc)) {
                        return null;
                    }
                    if (ducVar.translation_required && gucVar.translation.isEmpty()) {
                        return null;
                    }
                    if (v1(ducVar.type) && gucVar.files.isEmpty()) {
                        return null;
                    }
                    if (w1(ducVar.type) && !(gucVar.front_side instanceof stc)) {
                        return null;
                    }
                    suc sucVar = ducVar.type;
                    if ((sucVar == suc.c || sucVar == suc.e) && !(gucVar.reverse_side instanceof stc)) {
                        return null;
                    }
                    if (sucVar == suc.r) {
                        strArr = ducVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (sucVar == suc.a) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        qtc qtcVar = gucVar.data;
                        JSONObject jSONObject = new JSONObject(i1(qtcVar.data, j1(qtcVar.secret, qtcVar.data_hash), gucVar.data.data_hash));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                return null;
                            }
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                return gucVar;
            }
        }
        return null;
    }

    public final boolean u1(suc sucVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == sucVar) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void x1(m2a m2aVar, int i, v68 v68Var, String str) {
        String str2 = m2aVar.c;
        this.r1.remove(m2aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(v68Var);
        } else if (i == 4) {
            this.o1.remove(m2aVar);
            this.l0.removeView(v68Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(v68Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(v68Var);
        } else {
            this.m1.remove(m2aVar);
            this.h0.removeView(v68Var);
        }
        HashMap hashMap = this.B1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.C1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        e2(i);
        if (str2 != null) {
            HashMap hashMap3 = this.s1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.P.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                le4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final /* synthetic */ void y1() {
        dwd dwdVar = new dwd();
        for (int i = 0; i < this.H.values.size(); i++) {
            dwdVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dwdVar, new v58(this, (byte) 2));
    }

    public final /* synthetic */ void z1() {
        j4h.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(zhf.h(this.currentAccount).d()));
    }

    public x68(int i, tdd tddVar, led ledVar, duc ducVar, guc gucVar, duc ducVar2, guc gucVar2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        this.y = new int[3];
        this.o0 = new ArrayList();
        this.x0 = new boolean[3];
        this.y0 = true;
        this.Y0 = new ArrayList();
        this.Z0 = new HashMap();
        this.a1 = new HashMap();
        this.b1 = new HashMap();
        this.m1 = new ArrayList();
        this.o1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.t1 = new HashMap();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.y1 = new HashMap();
        this.z1 = new HashMap();
        this.C1 = new HashMap();
        this.H1 = new e68(this);
        this.b = i;
        this.H = tddVar;
        this.I = ducVar;
        if (ducVar != null) {
            this.y0 = ducVar.native_names;
        }
        this.L = gucVar;
        this.J = ducVar2;
        this.M = gucVar2;
        this.N = ledVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new iqa[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        byte b = 5;
        if (i == 5) {
            if (zhf.h(this.currentAccount).n0 != null && zhf.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = zhf.h(this.currentAccount).n0;
                this.T0 = zhf.h(this.currentAccount).o0;
            }
            led ledVar2 = this.N;
            if (ledVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.m0(ledVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (oia.e0 == null) {
                v6e v6eVar = new v6e();
                v6eVar.hash = oia.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(v6eVar, new mf1(b));
            }
        }
    }
}
