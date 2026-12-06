// default package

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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // mkc
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        boolean z = true;
        byte b2 = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    ul.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i3 = 0;
                    for (int i4 = 0; i4 < uRLSpanArr.length; i4++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i4]), length);
                        i3 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i4]), i3);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        hb.b(activity, str);
                        qw0 webView = mVar.getWebView();
                        String str2 = d3a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = q11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 1:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                qh7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    qh7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new qt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 2:
                yz yzVar = (yz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(yzVar.getContext(), (nvb) this.d, yzVar.c2, (List) obj).show();
                break;
            case 3:
                j00 j00Var = (j00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                nvb nvbVar = (nvb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (j00Var.d2 != null) {
                    new p5(j00Var.getContext(), nvbVar, j00Var.d2, list).show();
                    j00Var.dismiss();
                    break;
                }
                break;
            case 4:
                l30 l30Var = (l30) this.b;
                wd wdVar = (wd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    wdVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = qh7.s1(l30Var.a).j1(uic.h(l30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_messages_uploadMedia, new dm(l30Var, wdVar, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 5:
                uw0 uw0Var = (uw0) this.b;
                String str5 = (String) this.c;
                sw0 sw0Var = (sw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    uw0Var.u(sw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                di1 di1Var = (di1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                mkc mkcVar = (mkc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                di1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                di1Var.a(tL_premium_myBoosts);
                mkcVar.a(di1Var);
                break;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                f97 f97Var = (f97) this.c;
                k97 k97Var = (k97) this.d;
                Long l = (Long) obj;
                if (f97Var != null) {
                    ArrayList arrayList2 = f97Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!gw1Var.getSendMessagesHelper().j0(l.longValue(), (k97) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && gw1Var.g4 == 0) {
                        gw1Var.da(false);
                        break;
                    }
                } else if (gw1Var.getSendMessagesHelper().j0(l.longValue(), k97Var, false)) {
                    gw1Var.Id(false);
                    if (gw1Var.g4 == 0) {
                        gw1Var.da(false);
                        break;
                    }
                }
                break;
            case 8:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", nx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f = gw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            if4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                i03 i03Var = new i03();
                                i03Var.a = split[2];
                                String str7 = split[0];
                                i03Var.c = str7;
                                i03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(i03Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f.phone;
                                int i6 = 4;
                                while (true) {
                                    if (i6 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i6));
                                        if (list3 == null || list3.size() <= 0) {
                                            i6--;
                                        } else {
                                            String str10 = ((i03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = xg4.y("+", str10, str6);
                                            b2 = 1;
                                        }
                                    }
                                }
                                if (b2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = xg4.y("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    gw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 9:
                ((gw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                qv1 qv1Var = (qv1) this.b;
                wd wdVar2 = (wd) this.c;
                qd2 qd2Var = (qd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                wdVar2.d(200L);
                boolean z2 = qv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(qv1Var.a.getMessagesController().n4.a3.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(qv1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ni2 ni2Var = new ni2(1, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                    ni2Var.setBackground(svb.M0(false));
                    ni2Var.e(fg6.M0(2131748226, null), "", zArr2[0], false, false);
                    ni2Var.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                    frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ni2Var.setOnClickListener(new re(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131748217, null);
                alertDialog$Builder.a.U = fg6.M0(z3 ? 2131748219 : 2131748220, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(fg6.M0(z3 ? 2131748218 : 2131752563, null), null);
                if (!z3) {
                    alertDialog$Builder.j(fg6.M0(2131748225, null), new gg(qv1Var, qd2Var, zArr2, z2, contentsettings));
                }
                qv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                qv1 qv1Var2 = (qv1) this.b;
                k97 k97Var2 = (k97) this.c;
                av1 av1Var = (av1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    gw1 gw1Var3 = qv1Var2.a;
                    int D0 = k97Var2.D0();
                    TLRPC.MessageMedia o1 = k97.o1(k97Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(qv1Var2, k97Var2, (byte) 25);
                    int i7 = gya.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = qh7.s1(gw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        g31 g31Var = new g31(gw1Var3.getContext(), gw1Var3.getResourceProvider());
                        g31Var.a.setScaleX(1.25f);
                        g31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            g31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            g31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            g99 g99Var = g31Var.a;
                            if (D0 == 3) {
                                g99Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                g99Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                g99Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                g99Var.setImageResource(R.drawable.dice6);
                            } else {
                                g99Var.setScaleX(0.8f);
                                g31Var.a.setScaleY(0.8f);
                                g31Var.a.setImageDrawable(yx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131744835, null));
                        spannableStringBuilder2.append((CharSequence) c7b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) d61.b(fg6.M0(2131744833, null), new b4a((Object) gw1Var3, (Object) y0Var, (byte) 27), gw1Var3.getResourceProvider(), null));
                        ul.D2(g31Var.b);
                        c61 c61Var = new c61(gw1Var3.getContext());
                        g31Var.b = c61Var;
                        c61Var.setSingleLine();
                        g31Var.b.setTypeface(Typeface.SANS_SERIF);
                        g31Var.b.setTextSize(1, 15.0f);
                        g31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        g31Var.b.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                        g31Var.addView(g31Var.b, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        g31Var.b.setText(c7b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        qwb.G(g31Var.b, svb.vj, gw1Var3.getResourceProvider());
                        g31Var.setTextColor(svb.w0(svb.wj, gw1Var3.getResourceProvider()));
                        g31Var.b.setSingleLine(false);
                        g31Var.b.setMaxLines(2);
                        x31 x31Var = new x31(gw1Var3.getResourceProvider(), gw1Var3.getContext(), true);
                        x31Var.e(fg6.M0(2131744834, null));
                        x31Var.b = new dya(y0Var, j, b2);
                        g31Var.setButton(x31Var);
                        h41.b0(gw1Var3).b(g31Var, 2750).j();
                        break;
                    }
                } else {
                    av1Var.run();
                    break;
                }
                break;
            case 12:
                t82 t82Var = (t82) this.b;
                gw1 gw1Var4 = (gw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (gw1Var4.W7()) {
                    xj.J(gw1Var4.getParentActivity(), gw1Var4.a(), new we((Object) t82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    t82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    t82Var.d.W(true);
                    break;
                }
            case 13:
                ((xl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                xl3 xl3Var = (xl3) this.b;
                wd wdVar3 = (wd) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                wdVar3.t(150L);
                Boolean bool4 = xl3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    xl3Var.getMessagesController().k(l3.longValue(), xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I)), null, xl3Var, false, runnable, new he(runnable, (byte) 11));
                    break;
                }
            case 15:
                v34 v34Var = (v34) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj2 = arrayList6.get(i2);
                    i2++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = yw6.d0(v34Var.a.G.d1).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new p34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                ua4 ua4Var = (ua4) this.b;
                ta4 ta4Var = (ta4) this.c;
                k97 k97Var3 = (k97) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ua4Var.b.put(ta4Var.b, tL_factCheck);
                k97Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.b(new jp1((eg4) this.b, (String) this.c, (String) this.d, (hdb) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                fkc fkcVar = (fkc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    fkcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    fkcVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                mkc mkcVar2 = (mkc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, mkcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                o75 o75Var = (o75) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    o75Var.h(walletstakinginfo);
                } else {
                    o75Var.m();
                    o75Var.g(true);
                }
                cVar3.M();
                break;
            case 21:
                h95 h95Var = (h95) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                f82 f82Var = (f82) this.d;
                h95Var.getClass();
                ul.e3(new jp1(h95Var, tonconnectsession, (String) obj, f82Var, (byte) 27));
                break;
            case 22:
                h95 h95Var2 = (h95) this.b;
                d95 d95Var = (d95) this.c;
                d92 d92Var = (d92) this.d;
                String str12 = (String) obj;
                h95Var2.getClass();
                d95Var.p = !d95Var.n && !h95Var2.i(d95Var) && h95Var2.A(d95Var) && str12 == null;
                d92Var.a(null, str12);
                break;
            case 23:
                h95 h95Var3 = (h95) this.b;
                d95 d95Var2 = (d95) this.c;
                mkc mkcVar3 = (mkc) this.d;
                String str13 = (String) obj;
                d95Var2.m = false;
                if (d95Var2.r == null && h95Var3.g == d95Var2) {
                    h95Var3.g = null;
                }
                mkcVar3.a(str13);
                break;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                p11 p11Var = (p11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (p11Var != null) {
                    p11Var.b();
                }
                if ((l4 != null ? qh7.s1(launchActivity.P).b2(l4.longValue()) : null) != null) {
                    new w15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Rb();
                        break;
                    }
                }
                break;
            case 25:
                z86 z86Var = (z86) this.b;
                af6 af6Var = (af6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                af6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    z86Var.S1.boosts++;
                    if (z86Var.Y1 == 32 && (N0 = qh7.s1(z86Var.a).N0(-z86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    z86Var.f1();
                    z86Var.l1(tL_premium_boostsStatus2, z86Var.V1);
                    di1 di1Var2 = z86Var.T1;
                    di1Var2.m = z86Var.S1.next_level_boosts <= 0;
                    di1Var2.l = true;
                    di1Var2.a(tL_premium_myBoosts2);
                    z86Var.h1();
                    break;
                }
                break;
            case 26:
                sa6 sa6Var = (sa6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                oa5 oa5Var = (oa5) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : qh7.s1(sa6Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    sa6Var.c();
                    pvb.x(null, 2131747813, sa6.d(), null);
                    break;
                } else {
                    oa5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                sv6 sv6Var = (sv6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    sv6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str15 = (String) this.b;
                gf0 gf0Var = (gf0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = yx3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((wx3) j2.get(i8)).c = yx3.c(((wx3) j2.get(i8)).c.toString());
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i9);
                            int size2 = j2.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj3 = j2.get(i10);
                                i10++;
                                wx3 wx3Var = (wx3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(yx3.c(tL_messages_stickerSet.packs.get(i).emoticon), wx3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        gf0Var.q(sr5.b(document), str16, sr3.f(document, svb.m6, 0.2f, null), document);
                        gf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ud7 ud7Var = (ud7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    ul.e3(ud7Var);
                    break;
                }
                break;
        }
    }
}
