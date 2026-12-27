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
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo7 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vo7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0748 A[SYNTHETIC] */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull P0;
        TLRPC.Document document;
        int i2;
        byte b = 5;
        int i3 = 2;
        int i4 = 4;
        char c = 4;
        r9 = false;
        r9 = false;
        r9 = false;
        boolean z = false;
        int i5 = 0;
        Object[] objArr = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                kq7 kq7Var = (kq7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                qo7 qo7Var = (qo7) this.d;
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!tL_messages_messages.messages.isEmpty()) {
                    fv6 fv6Var = new fv6();
                    fv6 fv6Var2 = new fv6();
                    for (int i6 = 0; i6 < tL_messages_messages.users.size(); i6++) {
                        fv6Var.k(tL_messages_messages.users.get(i6).id, tL_messages_messages.users.get(i6));
                    }
                    for (int i7 = 0; i7 < tL_messages_messages.chats.size(); i7++) {
                        fv6Var2.k(tL_messages_messages.chats.get(i7).id, tL_messages_messages.chats.get(i7));
                    }
                    for (int i8 = 0; i8 < tL_messages_messages.messages.size(); i8++) {
                        vh7 vh7Var = new vh7(kq7Var.currentAccount, tL_messages_messages.messages.get(i8), fv6Var, fv6Var2, true, false);
                        vh7Var.R();
                        arrayList3.add(vh7Var);
                    }
                    kq7Var.getFileLoader().m(arrayList3);
                }
                an.h3(new j75((Object) kq7Var, (Object) tL_messages_messages, (Object) arrayList2, (Object) arrayList3, (Object) qo7Var, (byte) 26));
                break;
            case 1:
                se seVar = (se) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (seVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    df dfVar = seVar.o;
                    eo0 eo0Var = dfVar.H0;
                    if (eo0Var != null) {
                        eo0Var.updateColors();
                        dfVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    an.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i9 = 0;
                    for (int i10 = 0; i10 < uRLSpanArr.length; i10++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i10]), length);
                        i9 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i10]), i9);
                    }
                    oVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i9 <= 0) && (uri == null || uri.getScheme() == null)) {
                        ib.b(activity, str);
                        cy0 webView = mVar.getWebView();
                        String str2 = zda.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = g31.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 3:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                kq7.w1(oVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    kq7.w1(oVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new xu(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
            case 4:
                i10 i10Var = (i10) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(i10Var.getContext(), (krd) this.d, i10Var.f2, (List) obj).show();
                break;
            case 5:
                t10 t10Var = (t10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                krd krdVar = (krd) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (t10Var.g2 != null) {
                    new p5(t10Var.getContext(), krdVar, t10Var.g2, list).show();
                    t10Var.dismiss();
                    break;
                }
                break;
            case 6:
                y40 y40Var = (y40) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    dfVar2.dismiss();
                    break;
                } else {
                    ncd ncdVar = new ncd();
                    ncdVar.peer = kq7.w1(y40Var.a).n1(mfe.h(y40Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    ncdVar.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(y40Var.a).sendRequest(ncdVar, new jn(y40Var, dfVar2, b2));
                    break;
                }
            case 7:
                hy0 hy0Var = (hy0) this.b;
                String str5 = (String) this.c;
                ey0 ey0Var = (ey0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    hy0Var.u(ey0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 8:
                uj1 uj1Var = (uj1) this.b;
                opc opcVar = (opc) this.c;
                qhe qheVar = (qhe) this.d;
                ppc ppcVar = (ppc) obj;
                uj1Var.m = opcVar.next_level_boosts <= 0;
                uj1Var.a(ppcVar);
                qheVar.a(uj1Var);
                break;
            case 9:
                rx1 rx1Var = (rx1) this.b;
                qh7 qh7Var = (qh7) this.c;
                vh7 vh7Var2 = (vh7) this.d;
                Long l = (Long) obj;
                if (qh7Var != null) {
                    ArrayList arrayList4 = qh7Var.d;
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        if (!rx1Var.getSendMessagesHelper().j0(l.longValue(), (vh7) arrayList4.get(i11), false)) {
                            b2 = 0;
                        }
                    }
                    if (b2 != 0 && rx1Var.k4 == 0) {
                        rx1Var.oa(false);
                        break;
                    }
                } else if (rx1Var.getSendMessagesHelper().j0(l.longValue(), vh7Var2, false)) {
                    rx1Var.Zd(false);
                    if (rx1Var.k4 == 0) {
                        rx1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                rx1 rx1Var2 = (rx1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (rx1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", b03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str6.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f2 = rx1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            e = e2;
                            i = i3;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                w23 w23Var = new w23();
                                w23Var.a = split[i3];
                                String str7 = split[0];
                                w23Var.c = str7;
                                i = i3;
                                try {
                                    w23Var.d = split[1];
                                    List list2 = (List) hashMap.get(str7);
                                    if (list2 == null) {
                                        String str8 = split[0];
                                        ArrayList arrayList6 = new ArrayList();
                                        hashMap.put(str8, arrayList6);
                                        list2 = arrayList6;
                                    }
                                    list2.add(w23Var);
                                    i3 = i;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                i = i3;
                                bufferedReader.close();
                                String str9 = f2.phone;
                                while (true) {
                                    if (i4 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i4));
                                        if (list3 == null || list3.size() <= 0) {
                                            i4--;
                                        } else {
                                            String str10 = ((w23) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = qz6.n("+", str10, str6);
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
                                    str6 = qz6.n("+", upperCase, str6);
                                }
                            }
                            e = e3;
                            mk4.g(e, true);
                            String str92 = f2.phone;
                            while (true) {
                                if (i4 >= 1) {
                                }
                                i4--;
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
                    rx1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((rx1) this.b).u9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 12:
                bx1 bx1Var = (bx1) this.b;
                df dfVar3 = (df) this.c;
                wf2 wf2Var = (wf2) this.d;
                ahc ahcVar = (ahc) obj;
                dfVar3.b(200L);
                boolean z2 = bx1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty(bx1Var.a.getMessagesController().r4.g3.f);
                Object[] objArr2 = (ahcVar == null || !ahcVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(bx1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (ahcVar != null && ahcVar.sensitive_can_change) {
                    al2 al2Var = new al2(1, bx1Var.a.getResourceProvider(), bx1Var.a.getParentActivity());
                    al2Var.setBackground(ord.L0(false));
                    al2Var.e(qo6.M0(2131748121, null), "", zArr2[0], false, false);
                    al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                    frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    al2Var.setOnClickListener(new yf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bx1Var.a.getResourceProvider(), bx1Var.a.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131748112, null);
                alertDialog$Builder.a.X = qo6.M0(objArr2 != false ? 2131748114 : 2131748115, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(qo6.M0(objArr2 != false ? 2131748113 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(qo6.M0(2131748120, null), new mh(bx1Var, wf2Var, zArr2, z2, ahcVar));
                }
                bx1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 13:
                bx1 bx1Var2 = (bx1) this.b;
                vh7 vh7Var3 = (vh7) this.c;
                lw1 lw1Var = (lw1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    rx1 rx1Var3 = bx1Var2.a;
                    int G0 = vh7Var3.G0();
                    TLRPC.MessageMedia r1 = vh7.r1(vh7Var3.k);
                    if (r1 instanceof TLRPC.TL_messageMediaDice) {
                        qlc qlcVar = ((TLRPC.TL_messageMediaDice) r1).game_outcome;
                    }
                    byte b3 = 27;
                    x0 x0Var = new x0(bx1Var2, vh7Var3, b3);
                    int i12 = u9b.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = kq7.w1(rx1Var3.getCurrentAccount()).u5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        x41 x41Var = new x41(rx1Var3.getContext(), rx1Var3.getResourceProvider());
                        x41Var.a.setScaleX(1.25f);
                        x41Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            x41Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            x41Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            tj9 tj9Var = x41Var.a;
                            if (G0 == 3) {
                                tj9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                tj9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                tj9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                tj9Var.setImageResource(R.drawable.dice6);
                            } else {
                                tj9Var.setScaleX(0.8f);
                                x41Var.a.setScaleY(0.8f);
                                x41Var.a.setImageDrawable(p24.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131744689, null));
                        spannableStringBuilder2.append((CharSequence) wib.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) w71.b(qo6.M0(2131744687, null), new tja(rx1Var3, x0Var, b3), rx1Var3.getResourceProvider(), null));
                        an.F2(x41Var.b);
                        v71 v71Var = new v71(rx1Var3.getContext());
                        x41Var.b = v71Var;
                        v71Var.setSingleLine();
                        x41Var.b.setTypeface(Typeface.SANS_SERIF);
                        x41Var.b.setTextSize(1, 15.0f);
                        x41Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        x41Var.b.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
                        x41Var.addView(x41Var.b, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        x41Var.b.setText(wib.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        qsd.G(x41Var.b, ord.pj, rx1Var3.getResourceProvider());
                        x41Var.setTextColor(ord.u0(ord.qj, rx1Var3.getResourceProvider()));
                        x41Var.b.setSingleLine(false);
                        x41Var.b.setMaxLines(2);
                        o51 o51Var = new o51(rx1Var3.getResourceProvider(), rx1Var3.getContext(), true);
                        o51Var.e(qo6.M0(2131744688, null));
                        o51Var.b = new l6a(x0Var, j, c);
                        x41Var.setButton(o51Var);
                        x51.b0(rx1Var3).b(x41Var, 2750).j();
                        break;
                    }
                } else {
                    lw1Var.run();
                    break;
                }
                break;
            case 14:
                oa2 oa2Var = (oa2) this.b;
                rx1 rx1Var4 = (rx1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (rx1Var4.f8()) {
                    dl.J(rx1Var4.getParentActivity(), rx1Var4.a(), new dg((Object) oa2Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    oa2Var.y0.h(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    oa2Var.d.V(true);
                    break;
                }
            case 15:
                ((zp3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 16:
                zp3 zp3Var = (zp3) this.b;
                df dfVar4 = (df) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                dfVar4.r(150L);
                Boolean bool4 = zp3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    zp3Var.getMessagesController().k(l3.longValue(), zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L)), null, zp3Var, false, runnable, new pf(runnable, (byte) 11));
                    break;
                }
                break;
            case 17:
                i84 i84Var = (i84) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i5 < size) {
                    Object obj2 = arrayList8.get(i5);
                    i5++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = q57.e0(i84Var.a.J.g1).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new c84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 18:
                yf4 yf4Var = (yf4) this.b;
                xf4 xf4Var = (xf4) this.c;
                vh7 vh7Var4 = (vh7) this.d;
                c3c c3cVar = (c3c) obj;
                yf4Var.b.put(xf4Var.b, c3cVar);
                vh7Var4.k.factcheck = c3cVar;
                break;
            case 19:
                Utilities.d.b(new xq1((jl4) this.b, (String) this.c, (String) this.d, (xob) obj, (byte) 17));
                break;
            case 20:
                c cVar = (c) this.b;
                jhe jheVar = (jhe) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    jheVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    jheVar.a(walletuseraddress, null);
                    break;
                }
            case 21:
                c cVar2 = (c) this.b;
                qhe qheVar2 = (qhe) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, qheVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 22:
                df5 df5Var = (df5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    df5Var.l(walletstakinginfo);
                } else {
                    df5Var.q(0L);
                    df5Var.k(true);
                }
                cVar3.O();
                break;
            case 23:
                wg5 wg5Var = (wg5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                z92 z92Var = (z92) this.d;
                wg5Var.getClass();
                an.h3(new xq1(wg5Var, tonconnectsession, (String) obj, z92Var, (byte) 26));
                break;
            case 24:
                wg5 wg5Var2 = (wg5) this.b;
                tg5 tg5Var = (tg5) this.c;
                ya2 ya2Var = (ya2) this.d;
                String str12 = (String) obj;
                wg5Var2.getClass();
                if (!tg5Var.n && !wg5Var2.i(tg5Var) && wg5Var2.A(tg5Var) && str12 == null) {
                    z = true;
                }
                tg5Var.p = z;
                ya2Var.a(null, str12);
                break;
            case 25:
                wg5 wg5Var3 = (wg5) this.b;
                tg5 tg5Var2 = (tg5) this.c;
                qhe qheVar3 = (qhe) this.d;
                String str13 = (String) obj;
                tg5Var2.m = false;
                if (tg5Var2.r == null && wg5Var3.g == tg5Var2) {
                    wg5Var3.g = null;
                }
                qheVar3.a(str13);
                break;
            case 26:
                kh6 kh6Var = (kh6) this.b;
                ln6 ln6Var = (ln6) this.c;
                ppc ppcVar2 = (ppc) this.d;
                opc opcVar2 = (opc) obj;
                ln6Var.setLoading(false);
                if (opcVar2 != null) {
                    kh6Var.V1.boosts++;
                    if (kh6Var.b2 == 32 && (P0 = kq7.w1(kh6Var.a).P0(-kh6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    kh6Var.g1();
                    kh6Var.m1(opcVar2, kh6Var.Y1);
                    uj1 uj1Var2 = kh6Var.W1;
                    uj1Var2.m = kh6Var.V1.next_level_boosts <= 0;
                    uj1Var2.l = true;
                    uj1Var2.a(ppcVar2);
                    kh6Var.i1();
                    break;
                }
                break;
            case 27:
                ej6 ej6Var = (ej6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                oi5 oi5Var = (oi5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User b22 = l4 == null ? null : kq7.w1(ej6Var.b).b2(l4);
                userArr[0] = b22;
                if (b22 == null) {
                    ej6Var.c();
                    ayb.v(null, 2131747703, ej6.d(), null);
                    break;
                } else {
                    oi5Var.run();
                    break;
                }
            case 28:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                g47 g47Var = (g47) this.d;
                ArrayList arrayList9 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList9;
                    g47Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            default:
                String str14 = (String) this.b;
                vg0 vg0Var = (vg0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = p24.j(str14, null);
                    for (int i13 = 0; i13 < j2.size(); i13++) {
                        ((n24) j2.get(i13)).c = p24.c(((n24) j2.get(i13)).c.toString());
                    }
                    int i14 = 0;
                    while (true) {
                        if (i14 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i14);
                            int size2 = j2.size();
                            int i15 = 0;
                            while (i15 < size2) {
                                Object obj3 = j2.get(i15);
                                i15++;
                                n24 n24Var = (n24) obj3;
                                for (0; i2 < tL_messages_stickerSet.packs.size(); i2 + 1) {
                                    i2 = (tL_messages_stickerSet.packs.get(i2).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(p24.c(tL_messages_stickerSet.packs.get(i2).emoticon), n24Var.c)) ? 0 : i2 + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i14++;
                    }
                    if (document != null) {
                        vg0Var.q(oz5.b(document), str15, bw3.f(document, ord.g6, 0.2f, null), document);
                        vg0Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }
}
