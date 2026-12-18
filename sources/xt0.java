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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ xt0(int i, TLRPC.TL_error tL_error, nu0 nu0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m00 m00Var, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = nu0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = m00Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a8, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [f6c, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        d51 Y;
        int i2;
        ?? r3;
        d51 b0;
        int i3;
        bp3 bp3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = lc5.a;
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
                ee eeVar = (ee) obj6;
                Context context = (Context) obj4;
                f6c f6cVar = (f6c) obj3;
                yv0 yv0Var = (yv0) obj2;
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
                            yt0 yt0Var = new yt0(eeVar, context, i5, j, tL_messages_preparedInlineMessage, f6cVar, yv0Var, oVar);
                            int[] iArr = new int[1];
                            r18[] r18VarArr = new r18[1];
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(getwebpagepreview, new tc((byte) 0), new e(iArr, yt0Var, r18VarArr, i5, (byte) 3));
                            eeVar.setOnCancelListener(new zt0(new ir7(iArr, i5, r18VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    au0 au0Var = new au0(eeVar, context, i5, j, tL_messages_preparedInlineMessage, fileArr, f6cVar, yv0Var, oVar);
                    TLRPC.WebDocument webDocument = tL_messages_preparedInlineMessage.result.content;
                    if (webDocument != null && !TextUtils.isEmpty(webDocument.url)) {
                        TLRPC.BotInlineResult botInlineResult = tL_messages_preparedInlineMessage.result;
                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                        if ((botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaAuto) || (botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaWebPage)) {
                            String str3 = botInlineResult.content.url;
                            String x = py5.x(str3, null);
                            String D = TextUtils.isEmpty(x) ? kj4.D(tL_messages_preparedInlineMessage.result.content.mime_type) : y40.i(".", x);
                            File file = new File(kj4.A(4), Utilities.a(str3) + D);
                            if (file.exists()) {
                                au0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, au0Var, (byte) 7), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                eeVar.setOnCancelListener(new zt0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    au0Var.run();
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
                nu0 nu0Var = (nu0) obj2;
                m00 m00Var = (m00) obj;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    lc5.b(eVar, this.c, twoStepVerificationActivity.l0(), twoStepVerificationActivity, nu0Var, m00Var);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.B0();
                    d51.e0(tL_error);
                    break;
                }
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                nu0 nu0Var2 = (nu0) obj6;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                m00 m00Var2 = (m00) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (tL_error2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error2.text) && !"FEATURE_DISABLED".equals(tL_error2.text)) || nu0Var2 == null)) {
                    twoStepVerificationActivity2.B0();
                    if (!lc5.h(tL_error2, twoStepVerificationActivity2)) {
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
                                            i = 2131749204;
                                            break;
                                        case 1:
                                        case 3:
                                            i = 2131749197;
                                            break;
                                        case 2:
                                            i = 2131749530;
                                            break;
                                        case 4:
                                            i = 2131749203;
                                            break;
                                        case 5:
                                            i = 2131749528;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (i != 0) {
                                        xv2.v(null, i, m00Var2 != null ? d51.Y() : d51.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        d51.e0(tL_error2);
                                        break;
                                    }
                                } else {
                                    Y = d51.Y();
                                    i2 = 2131749198;
                                }
                            } else {
                                Y = d51.Y();
                                i2 = 2131750641;
                                str = null;
                            }
                            xv2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (m00Var2 != null) {
                                m00Var2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                kc5 kc5Var = new kc5(currentAccount, this.c, eVar2);
                                lc5.b[currentAccount] = kc5Var;
                                v18.f(currentAccount).k(v18.C3, new Object[0]);
                                cm.g3(new gc5(kc5Var, (byte) 0), 1000L);
                                z = true;
                                if (nu0Var2 != null) {
                                    afb.v(i4, true).Q(true);
                                }
                            }
                            afb.v(i4, z).L();
                            hv0.g(i4).l(ztc.h(i4).e());
                            hv0.g(i4).j(ztc.h(i4).e(), z);
                            c.D(i4).M();
                            break;
                        }
                    }
                } else {
                    nu0Var2.a(tL_inputCheckPasswordSRP, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                zx5 zx5Var = (zx5) obj5;
                String str7 = (String) obj6;
                zx5Var.getClass();
                cm.f3(new mf(this.d, str7, (TLRPC.InputFile) obj4, (TLRPC.InputEncryptedFile) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                zx5Var.b.u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof TLRPC.TL_attachMenuBotsBot) {
                    TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject3;
                    int i6 = this.d;
                    ep7.s1(i6).k4(tL_attachMenuBotsBot.users, false);
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
                    if (str8 != null) {
                        LaunchActivity.G0(launchActivity, launchActivity.S, tL_attachMenuBot, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) y40.g(1, arrayList2);
                        if (cm.R1() && !(eVar3 instanceof zw1) && !arrayList.isEmpty()) {
                            eVar3 = (e) y40.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = l47.X1;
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
                            bp3Var = null;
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
                            bp3Var = new bp3(bundle);
                            bp3Var.H2 = new ob6(launchActivity, user, str10, i6);
                        }
                        if (tL_attachMenuBot.inactive) {
                            az azVar = new az(launchActivity);
                            azVar.setColor(j6c.v0(null, j6c.ca, false));
                            m7c.h(j6c.F5, null, azVar);
                            azVar.setAttachBot(tL_attachMenuBot);
                            qid.a(launchActivity, new gf(launchActivity, i6, this.c, bp3Var, eVar3, user, str10), null);
                            break;
                        } else if (bp3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.t0(bp3Var);
                            break;
                        } else {
                            i3 = 2131753127;
                            if (eVar3 instanceof zw1) {
                                zw1 zw1Var = (zw1) eVar3;
                                if (l47.v(tL_attachMenuBot, zw1Var.j() != null ? zw1Var.j() : zw1Var.e)) {
                                    zw1Var.pa(user.id, str10, false);
                                    break;
                                } else {
                                    b0 = d51.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = d51.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = d51.b0((e) y40.g(1, arrayList2));
                    i3 = 2131753096;
                }
                cyb.v(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ xt0(zx5 zx5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = zx5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ xt0(TLObject tLObject, int i, ee eeVar, Context context, long j, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.b = tLObject;
        this.d = i;
        this.e = eeVar;
        this.f = context;
        this.c = j;
        this.h = f6cVar;
        this.n = yv0Var;
        this.r = oVar;
    }

    public /* synthetic */ xt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nu0 nu0Var, m00 m00Var, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = nu0Var;
        this.r = m00Var;
        this.d = i;
    }

    public /* synthetic */ xt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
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
