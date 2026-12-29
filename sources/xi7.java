// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.Window;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xi7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06c6 A[SYNTHETIC] */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        dxb P0;
        byte b = 5;
        int i2 = 2;
        int i3 = 4;
        char c = 4;
        r9 = false;
        r9 = false;
        r9 = false;
        boolean z = false;
        int i4 = 0;
        Object[] objArr = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ui7 ui7Var = (ui7) this.d;
                kfd kfdVar = (kfd) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!kfdVar.messages.isEmpty()) {
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    for (int i5 = 0; i5 < kfdVar.users.size(); i5++) {
                        sp6Var.k(kfdVar.users.get(i5).id, kfdVar.users.get(i5));
                    }
                    for (int i6 = 0; i6 < kfdVar.chats.size(); i6++) {
                        sp6Var2.k(kfdVar.chats.get(i6).id, kfdVar.chats.get(i6));
                    }
                    for (int i7 = 0; i7 < kfdVar.messages.size(); i7++) {
                        dc7 dc7Var = new dc7(mk7Var.currentAccount, kfdVar.messages.get(i7), sp6Var, sp6Var2, true, false);
                        dc7Var.R();
                        arrayList3.add(dc7Var);
                    }
                    mk7Var.getFileLoader().m(arrayList3);
                }
                nm.h3(new j35((Object) mk7Var, (Object) kfdVar, (Object) arrayList2, (Object) arrayList3, (Object) ui7Var, (byte) 26));
                break;
            case 1:
                oe oeVar = (oe) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (oeVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ze zeVar = oeVar.o;
                    in0 in0Var = zeVar.H0;
                    if (in0Var != null) {
                        in0Var.updateColors();
                        zeVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                l lVar = (l) this.b;
                k kVar = (k) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && kVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    nm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i8 = 0;
                    for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i9]), length);
                        i8 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i9]), i8);
                    }
                    lVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i8 <= 0) && (uri == null || uri.getScheme() == null)) {
                        gb.b(activity, str);
                        dx0 webView = kVar.getWebView();
                        String str2 = a6a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = f21.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        kVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 3:
                l lVar2 = (l) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                mk7.w1(lVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    mk7.w1(lVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new ju(lVar2, b);
                    break;
                } else {
                    lVar2.a0();
                    break;
                }
                break;
            case 4:
                t00 t00Var = (t00) this.b;
                ((boolean[]) this.c)[0] = false;
                new o5(t00Var.getContext(), (ule) this.d, t00Var.f2, (List) obj).show();
                break;
            case 5:
                e10 e10Var = (e10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ule uleVar = (ule) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (e10Var.g2 != null) {
                    new o5(e10Var.getContext(), uleVar, e10Var.g2, list).show();
                    e10Var.dismiss();
                    break;
                }
                break;
            case 6:
                j40 j40Var = (j40) this.b;
                ze zeVar2 = (ze) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                g6c g6cVar = (g6c) obj;
                if (g6cVar == null) {
                    zeVar2.dismiss();
                    break;
                } else {
                    i7e i7eVar = new i7e();
                    i7eVar.peer = mk7.w1(j40Var.a).n1(t9f.h(j40Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    i7eVar.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = g6cVar;
                    tL_inputMediaUploadedDocument.mime_type = document.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document.attributes);
                    ConnectionsManager.getInstance(j40Var.a).sendRequest(i7eVar, new wm(j40Var, zeVar2, b2));
                    break;
                }
            case 7:
                hx0 hx0Var = (hx0) this.b;
                String str5 = (String) this.c;
                fx0 fx0Var = (fx0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    hx0Var.u(fx0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 8:
                ki1 ki1Var = (ki1) this.b;
                ujd ujdVar = (ujd) this.c;
                ubf ubfVar = (ubf) this.d;
                vjd vjdVar = (vjd) obj;
                ki1Var.m = ujdVar.next_level_boosts <= 0;
                ki1Var.a(vjdVar);
                ubfVar.a(ki1Var);
                break;
            case 9:
                yv1 yv1Var = (yv1) this.b;
                xb7 xb7Var = (xb7) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                Long l = (Long) obj;
                if (xb7Var != null) {
                    ArrayList arrayList4 = xb7Var.d;
                    for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                        if (!yv1Var.getSendMessagesHelper().j0(l.longValue(), (dc7) arrayList4.get(i10), false)) {
                            b2 = 0;
                        }
                    }
                    if (b2 != 0 && yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        break;
                    }
                } else if (yv1Var.getSendMessagesHelper().j0(l.longValue(), dc7Var2, false)) {
                    yv1Var.be(false);
                    if (yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                yv1 yv1Var2 = (yv1) this.b;
                k2d k2dVar = (k2d) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (yv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (k2dVar != null) {
                        intent2.putExtra("name", jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str6.startsWith("+")) {
                        i = 2;
                    } else {
                        k2d f2 = yv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            e = e2;
                            i = i2;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                d03 d03Var = new d03();
                                d03Var.a = split[i2];
                                String str7 = split[0];
                                d03Var.c = str7;
                                i = i2;
                                try {
                                    d03Var.d = split[1];
                                    List list2 = (List) hashMap.get(str7);
                                    if (list2 == null) {
                                        String str8 = split[0];
                                        ArrayList arrayList6 = new ArrayList();
                                        hashMap.put(str8, arrayList6);
                                        list2 = arrayList6;
                                    }
                                    list2.add(d03Var);
                                    i2 = i;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                i = i2;
                                bufferedReader.close();
                                String str9 = f2.phone;
                                while (true) {
                                    if (i3 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i3));
                                        if (list3 == null || list3.size() <= 0) {
                                            i3--;
                                        } else {
                                            String str10 = ((d03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = zt6.o("+", str10, str6);
                                            objArr = 1;
                                        }
                                    }
                                }
                                if (objArr == null) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = zt6.o("+", upperCase, str6);
                                }
                            }
                            e = e3;
                            ug4.g(e, true);
                            String str92 = f2.phone;
                            while (true) {
                                if (i3 >= 1) {
                                }
                                i3--;
                            }
                            if (objArr == null) {
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList5.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList5);
                    yv1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((yv1) this.b).u9((wrb) this.d, (k2d) this.c);
                break;
            case 12:
                ((yv1) this.b).ec((a8) this.c, (String) obj, (String) this.d);
                break;
            case 13:
                kv1 kv1Var = (kv1) this.b;
                ze zeVar3 = (ze) this.c;
                pd2 pd2Var = (pd2) this.d;
                z5d z5dVar = (z5d) obj;
                zeVar3.b(200L);
                boolean z2 = kv1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty((String) kv1Var.a.getMessagesController().r4.h3.g);
                Object[] objArr2 = (z5dVar == null || !z5dVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(kv1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (z5dVar != null && z5dVar.sensitive_can_change) {
                    oi2 oi2Var = new oi2(1, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                    oi2Var.setBackground(yle.L0(false));
                    oi2Var.e(fj6.M0(2131748088, null), "", zArr2[0], false, false);
                    oi2Var.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                    frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    oi2Var.setOnClickListener(new kf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131748079, null);
                alertDialog$Builder.a.X = fj6.M0(objArr2 != false ? 2131748081 : 2131748082, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(fj6.M0(objArr2 != false ? 2131748080 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(fj6.M0(2131748087, null), new kh(kv1Var, pd2Var, zArr2, z2, z5dVar));
                }
                kv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 14:
                kv1 kv1Var2 = (kv1) this.b;
                dc7 dc7Var3 = (dc7) this.c;
                yu1 yu1Var = (yu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    yv1 yv1Var3 = kv1Var2.a;
                    int G0 = dc7Var3.G0();
                    TLRPC.MessageMedia s1 = dc7.s1(dc7Var3.k);
                    if (s1 instanceof TLRPC.TL_messageMediaDice) {
                        ged gedVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome;
                    }
                    x0 x0Var = new x0(kv1Var2, dc7Var3, (byte) 26);
                    int i11 = n0b.X1;
                    ded dedVar = mk7.w1(yv1Var3.getCurrentAccount()).u5;
                    if (dedVar instanceof eed) {
                        long j = ((eed) dedVar).prev_stake;
                        v31 v31Var = new v31(yv1Var3.getContext(), yv1Var3.getResourceProvider());
                        v31Var.a.setScaleX(1.25f);
                        v31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            v31Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            v31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            lc9 lc9Var = v31Var.a;
                            if (G0 == 3) {
                                lc9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                lc9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                lc9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                lc9Var.setImageResource(R.drawable.dice6);
                            } else {
                                lc9Var.setScaleX(0.8f);
                                v31Var.a.setScaleY(0.8f);
                                v31Var.a.setImageDrawable(oz3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131744656, null));
                        spannableStringBuilder2.append((CharSequence) l9b.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) t61.b(fj6.M0(2131744654, null), new t8a((Object) yv1Var3, (Object) x0Var, (byte) 29), yv1Var3.getResourceProvider(), null));
                        nm.F2(v31Var.b);
                        s61 s61Var = new s61(yv1Var3.getContext());
                        v31Var.b = s61Var;
                        s61Var.setSingleLine();
                        v31Var.b.setTypeface(Typeface.SANS_SERIF);
                        v31Var.b.setTextSize(1, 15.0f);
                        v31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        v31Var.b.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                        v31Var.addView(v31Var.b, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        v31Var.b.setText(l9b.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        ane.G(v31Var.b, yle.pj, yv1Var3.getResourceProvider());
                        v31Var.setTextColor(yle.u0(yle.qj, yv1Var3.getResourceProvider()));
                        v31Var.b.setSingleLine(false);
                        v31Var.b.setMaxLines(2);
                        m41 m41Var = new m41(yv1Var3.getResourceProvider(), yv1Var3.getContext(), true);
                        m41Var.e(fj6.M0(2131744655, null));
                        m41Var.b = new xy9(x0Var, j, c);
                        v31Var.setButton(m41Var);
                        v41.b0(yv1Var3).b(v31Var, 2750).j();
                        break;
                    }
                } else {
                    yu1Var.run();
                    break;
                }
                break;
            case 15:
                p82 p82Var = (p82) this.b;
                yv1 yv1Var4 = (yv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (yv1Var4.f8()) {
                    qk.J(yv1Var4.getParentActivity(), yv1Var4.a(), new ag((Object) p82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    p82Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    p82Var.d.W(true);
                    break;
                }
            case 16:
                ((an3) this.b).k4((wrb) this.c, (LaunchActivity) this.d);
                break;
            case 17:
                an3 an3Var = (an3) this.b;
                ze zeVar4 = (ze) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                zeVar4.r(150L);
                Boolean bool4 = an3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    an3Var.getMessagesController().k(l3.longValue(), an3Var.getMessagesController().b2(Long.valueOf(an3Var.L)), null, an3Var, false, runnable, new cg(runnable, (byte) 11));
                    break;
                }
            case 18:
                u44 u44Var = (u44) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i4 < size) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    juc jucVar = (juc) obj2;
                    if (jucVar instanceof luc) {
                        arrayList = ((luc) jucVar).documents;
                    } else if (jucVar instanceof nuc) {
                        TLRPC.TL_messages_stickerSet n0 = zz6.e0(u44Var.a.J.g1).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = jucVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new o44(jucVar, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 19:
                jc4 jc4Var = (jc4) this.b;
                ic4 ic4Var = (ic4) this.c;
                dc7 dc7Var4 = (dc7) this.d;
                x2c x2cVar = (x2c) obj;
                jc4Var.b.put(ic4Var.b, x2cVar);
                dc7Var4.k.factcheck = x2cVar;
                break;
            case 20:
                Utilities.d.b(new qp1((rh4) this.b, (String) this.c, (String) this.d, (ifb) obj, (byte) 17));
                break;
            case 21:
                c cVar = (c) this.b;
                nbf nbfVar = (nbf) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    nbfVar.a(null, null);
                    break;
                } else {
                    x4d x4dVar = new x4d();
                    x4dVar.user_id = 0L;
                    x4dVar.address = str11;
                    x4dVar.public_key = bArr;
                    cVar.Q.put(str11, x4dVar);
                    nbfVar.a(x4dVar, null);
                    break;
                }
            case 22:
                c cVar2 = (c) this.b;
                ubf ubfVar2 = (ubf) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, ubfVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 23:
                bb5 bb5Var = (bb5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    bb5Var.l(walletstakinginfo);
                } else {
                    bb5Var.q(0L);
                    bb5Var.k(true);
                }
                cVar3.O();
                break;
            case 24:
                uc5 uc5Var = (uc5) this.b;
                lvc lvcVar = (lvc) this.c;
                a82 a82Var = (a82) this.d;
                uc5Var.getClass();
                nm.h3(new qp1(uc5Var, lvcVar, (String) obj, a82Var, (byte) 26));
                break;
            case 25:
                uc5 uc5Var2 = (uc5) this.b;
                rc5 rc5Var = (rc5) this.c;
                z82 z82Var = (z82) this.d;
                String str12 = (String) obj;
                uc5Var2.getClass();
                if (!rc5Var.n && !uc5Var2.i(rc5Var) && uc5Var2.A(rc5Var) && str12 == null) {
                    z = true;
                }
                rc5Var.p = z;
                z82Var.a(null, str12);
                break;
            case 26:
                uc5 uc5Var3 = (uc5) this.b;
                rc5 rc5Var2 = (rc5) this.c;
                ubf ubfVar3 = (ubf) this.d;
                String str13 = (String) obj;
                rc5Var2.m = false;
                if (rc5Var2.r == null && uc5Var3.g == rc5Var2) {
                    uc5Var3.g = null;
                }
                ubfVar3.a(str13);
                break;
            case 27:
                kb6 kb6Var = (kb6) this.b;
                jh6 jh6Var = (jh6) this.c;
                vjd vjdVar2 = (vjd) this.d;
                ujd ujdVar2 = (ujd) obj;
                jh6Var.setLoading(false);
                if (ujdVar2 != null) {
                    kb6Var.V1.boosts++;
                    if (kb6Var.b2 == 32 && (P0 = mk7.w1(kb6Var.a).P0(-kb6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    kb6Var.g1();
                    kb6Var.m1(ujdVar2, kb6Var.Y1);
                    ki1 ki1Var2 = kb6Var.W1;
                    ki1Var2.m = kb6Var.V1.next_level_boosts <= 0;
                    ki1Var2.l = true;
                    ki1Var2.a(vjdVar2);
                    kb6Var.i1();
                    break;
                }
                break;
            case 28:
                dd6 dd6Var = (dd6) this.b;
                k2d[] k2dVarArr = (k2d[]) this.c;
                me5 me5Var = (me5) this.d;
                Long l4 = (Long) obj;
                k2d b22 = l4 == null ? null : mk7.w1(dd6Var.b).b2(l4);
                k2dVarArr[0] = b22;
                if (b22 == null) {
                    dd6Var.c();
                    mob.w(null, 2131747670, dd6.d(), null);
                    break;
                } else {
                    me5Var.run();
                    break;
                }
            default:
                boolean[] zArr3 = (boolean[]) this.b;
                int[] iArr = (int[]) this.c;
                ubf ubfVar4 = (ubf) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    zArr3[0] = true;
                }
                int i12 = iArr[0] - 1;
                iArr[0] = i12;
                if (i12 == 0 && ubfVar4 != null) {
                    ubfVar4.a(Boolean.valueOf(!zArr3[0]));
                    break;
                }
                break;
        }
    }
}
