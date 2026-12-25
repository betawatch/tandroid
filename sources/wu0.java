// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wu0(int i, TLRPC.TL_error tL_error, mv0 mv0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m10 m10Var, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = mv0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = m10Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a8, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String, z6c] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v22 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        b61 Y;
        int i2;
        ?? r3;
        b61 b0;
        int i3;
        eq3 eq3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = qd5.a;
        int i4 = this.d;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                ef efVar = (ef) obj6;
                Context context = (Context) obj4;
                z6c z6cVar = (z6c) obj3;
                ww0 ww0Var = (ww0) obj2;
                o oVar = (o) obj;
                if (tLObject instanceof TLRPC.TL_messages_preparedInlineMessage) {
                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) tLObject;
                    TLRPC.BotInlineMessage botInlineMessage = tL_messages_preparedInlineMessage.result.send_message;
                    boolean z2 = botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage;
                    int i5 = this.d;
                    long j = this.c;
                    if (z2) {
                        TLRPC.TL_botInlineMessageMediaWebPage tL_botInlineMessageMediaWebPage = (TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage;
                        if (!TextUtils.isEmpty(tL_botInlineMessageMediaWebPage.url)) {
                            String str2 = tL_botInlineMessageMediaWebPage.url;
                            xu0 xu0Var = new xu0(efVar, context, i5, j, tL_messages_preparedInlineMessage, z6cVar, ww0Var, oVar);
                            int[] iArr = new int[1];
                            r28[] r28VarArr = new r28[1];
                            TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                            tLMethod_messages_getWebPagePreview.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(tLMethod_messages_getWebPagePreview, new oc((byte) 0), new e(iArr, xu0Var, r28VarArr, i5, (byte) 3));
                            efVar.setOnCancelListener(new yu0(new gs7(iArr, i5, r28VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    zu0 zu0Var = new zu0(efVar, context, i5, j, tL_messages_preparedInlineMessage, fileArr, z6cVar, ww0Var, oVar);
                    TLRPC.WebDocument webDocument = tL_messages_preparedInlineMessage.result.content;
                    if (webDocument != null && !TextUtils.isEmpty(webDocument.url)) {
                        TLRPC.BotInlineResult botInlineResult = tL_messages_preparedInlineMessage.result;
                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                        if ((botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaAuto) || (botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaWebPage)) {
                            String str3 = botInlineResult.content.url;
                            String x = sz5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? mk4.E(tL_messages_preparedInlineMessage.result.content.mime_type) : y50.i(".", x);
                            File file = new File(mk4.B(4), Utilities.a(str3) + E);
                            if (file.exists()) {
                                zu0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, zu0Var, (byte) 8), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                efVar.setOnCancelListener(new yu0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    zu0Var.run();
                    break;
                } else {
                    oVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj4;
                e eVar = (e) obj3;
                mv0 mv0Var = (mv0) obj2;
                m10 m10Var = (m10) obj;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    qd5.b(eVar, this.c, twoStepVerificationActivity.l0(), twoStepVerificationActivity, mv0Var, m10Var);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.B0();
                    b61.e0(tL_error);
                    break;
                }
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                mv0 mv0Var2 = (mv0) obj6;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                m10 m10Var2 = (m10) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (tL_error2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error2.text) && !"FEATURE_DISABLED".equals(tL_error2.text)) || mv0Var2 == null)) {
                    twoStepVerificationActivity2.B0();
                    if (!qd5.h(tL_error2, twoStepVerificationActivity2)) {
                        twoStepVerificationActivity2.finishFragment();
                        if (tL_error2 != null) {
                            String str4 = tL_error2.text;
                            if (str4 == null || !str4.startsWith("FLOOD_WAIT")) {
                                str = null;
                                String str5 = tL_error2.text;
                                if (str5 == null || !str5.startsWith("TMP_PASSWORD")) {
                                    String str6 = tL_error2.text;
                                    str6.getClass();
                                    switch (str6.hashCode()) {
                                        case -1154072843:
                                            if (str6.equals("AMOUNT_TOO_SMALL")) {
                                                c = 0;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -577854011:
                                            if (str6.equals("FEATURE_DISABLED")) {
                                                c = 1;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -456249281:
                                            if (str6.equals("WALLET_CREATING")) {
                                                c = 2;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 54255434:
                                            if (str6.equals("API_WITHDRAWAL_FEATURE_DISABLED")) {
                                                c = 3;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 367129409:
                                            break;
                                        case 1149363434:
                                            if (str6.equals("WALLET_UNAVAILABLE")) {
                                                c = 5;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1810617411:
                                            if (str6.equals("AVAILABLE_BALANCE_TOO_SMALL")) {
                                                c = 6;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        default:
                                            c = 65535;
                                            break;
                                    }
                                    switch (c) {
                                        case 0:
                                        case 6:
                                            i = 2131749161;
                                            break;
                                        case 1:
                                        case 3:
                                            i = 2131749154;
                                            break;
                                        case 2:
                                            i = 2131749487;
                                            break;
                                        case 4:
                                            i = 2131749160;
                                            break;
                                        case 5:
                                            i = 2131749485;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (i != 0) {
                                        yw2.v(null, i, m10Var2 != null ? b61.Y() : b61.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        b61.e0(tL_error2);
                                        break;
                                    }
                                } else {
                                    Y = b61.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = b61.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            yw2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (m10Var2 != null) {
                                m10Var2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                pd5 pd5Var = new pd5(currentAccount, this.c, eVar2);
                                qd5.b[currentAccount] = pd5Var;
                                v28.f(currentAccount).k(v28.F3, new Object[0]);
                                cn.h3(new nd5(pd5Var, (byte) 0), 1000L);
                                z = true;
                                if (mv0Var2 != null) {
                                    zfb.v(i4, true).Q(true);
                                }
                            }
                            zfb.v(i4, z).L();
                            fw0.g(i4).l(yuc.h(i4).e());
                            fw0.g(i4).j(yuc.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    mv0Var2.a(tL_inputCheckPasswordSRP, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                cz5 cz5Var = (cz5) obj5;
                String str7 = (String) obj6;
                cz5Var.getClass();
                cn.g3(new mg(this.d, str7, (TLRPC.InputFile) obj4, (TLRPC.InputEncryptedFile) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                cz5Var.b.u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof TLRPC.TL_attachMenuBotsBot) {
                    TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject3;
                    int i6 = this.d;
                    cq7.w1(i6).p4(tL_attachMenuBotsBot.users, false);
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, tL_attachMenuBot, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) y50.g(1, arrayList2);
                        if (cn.S1() && !(eVar3 instanceof wx1) && !arrayList.isEmpty()) {
                            eVar3 = (e) y50.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = i57.X1;
                                String[] strArr = split;
                                ArrayList<TLRPC.AttachMenuPeerType> arrayList5 = tL_attachMenuBot.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    TLRPC.AttachMenuPeerType attachMenuPeerType = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    TLRPC.AttachMenuPeerType attachMenuPeerType2 = attachMenuPeerType;
                                    ArrayList<TLRPC.AttachMenuPeerType> arrayList6 = arrayList5;
                                    if ((((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeSameBotPM) || (attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBotPM)) && str12.equals("bots")) || (((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && str12.equals("channels")) || (((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) && str12.equals("groups")) || ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypePM) && str12.equals("users"))))) {
                                        arrayList4.add(str12);
                                        i7 = i8 + 1;
                                        split = strArr;
                                        length = i9;
                                    } else {
                                        arrayList5 = arrayList6;
                                        i10 = i11;
                                    }
                                }
                                i7 = i8 + 1;
                                split = strArr;
                                length = i9;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            eq3Var = null;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putInt("dialogsType", 14);
                            bundle.putBoolean("onlySelect", true);
                            bundle.putBoolean("allowGroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowMegagroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowLegacyGroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowUsers", arrayList4.contains("users"));
                            bundle.putBoolean("allowChannels", arrayList4.contains("channels"));
                            bundle.putBoolean("allowBots", arrayList4.contains("bots"));
                            eq3Var = new eq3(bundle);
                            eq3Var.H2 = new vc6(launchActivity, user, str10, i6);
                        }
                        if (tL_attachMenuBot.inactive) {
                            b00 b00Var = new b00(launchActivity);
                            b00Var.setColor(d7c.v0(null, d7c.ca, false));
                            f8c.h(d7c.F5, null, b00Var);
                            b00Var.setAttachBot(tL_attachMenuBot);
                            vjd.a(launchActivity, new hg(launchActivity, i6, this.c, eq3Var, eVar3, user, str10), null);
                            break;
                        } else if (eq3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(eq3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof wx1) {
                                wx1 wx1Var = (wx1) eVar3;
                                if (i57.w(tL_attachMenuBot, wx1Var.j() != null ? wx1Var.j() : wx1Var.e)) {
                                    wx1Var.ta(user.id, str10, false);
                                    break;
                                } else {
                                    b0 = b61.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = b61.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = b61.b0((e) y50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                bxb.v(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ wu0(cz5 cz5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = cz5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ wu0(TLObject tLObject, int i, ef efVar, Context context, long j, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.b = tLObject;
        this.d = i;
        this.e = efVar;
        this.f = context;
        this.c = j;
        this.h = z6cVar;
        this.n = ww0Var;
        this.r = oVar;
    }

    public /* synthetic */ wu0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, mv0 mv0Var, m10 m10Var, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = mv0Var;
        this.r = m10Var;
        this.d = i;
    }

    public /* synthetic */ wu0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
