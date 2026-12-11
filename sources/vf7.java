// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vf7(zw0 zw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ce ceVar) {
        this.a = (byte) 8;
        this.b = zw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = ceVar;
    }

    private final void a() {
        yg2 yg2Var = (yg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        jg2 jg2Var = (jg2) this.f;
        xg2 xg2Var = yg2Var.f;
        xg2Var.e = tl_chatThemes.next_offset;
        xg2Var.a = tl_chatThemes.hash;
        xg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) xg2Var.d;
        if (arrayList3 == null) {
            xg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            xg2Var.c = true;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            p14 p14Var = (p14) obj;
            HashMap hashMap = yg2Var.e;
            mxb mxbVar = p14Var.c;
            if (mxbVar != null && (str = mxbVar.b) == null) {
                str = mxbVar.a;
            }
            hashMap.put(str, p14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            yg2Var.r(fi3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        jg2Var.onComplete(null);
    }

    private final void b() {
        yh2 yh2Var = (yh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        vn6 vn6Var = (vn6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        g3a g3aVar = yh2Var.h;
        zh2 zh2Var = yh2Var.E;
        if (zh2Var.o1) {
            yh2Var.s = false;
            yh2Var.d = arrayList;
            yh2Var.e = vn6Var;
            yh2Var.f = arrayList2;
            g3aVar.f(arrayList, null);
            if (!ve2.T(zh2Var.n)) {
                ArrayList arrayList4 = g3aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = yh2Var.r;
            yh2Var.f();
            if (yh2Var.r > i) {
                zh2Var.D0(i);
            }
            if (g3aVar.e() || yh2Var.r != 0) {
                return;
            }
            zh2Var.b.e(false, true);
        }
    }

    private final void c() {
        vy2 vy2Var = (vy2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = (TLRPC.TL_messages_getMyStickers) this.f;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_myStickers)) {
            TLRPC.TL_messages_myStickers tL_messages_myStickers = (TLRPC.TL_messages_myStickers) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = tL_messages_myStickers.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i);
                i++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSetCovered2.set.id;
                    TLRPC.TL_messages_stickerSet n0 = rx6.d0(vy2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) j10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(vy2Var.r).sendRequest(tL_messages_getMyStickers, new oo0((Object) vy2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        xa4 xa4Var = (xa4) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        HashMap hashMap = (HashMap) this.f;
        ArrayList arrayList2 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
            for (int i = 0; i < arrayList3.size(); i++) {
                if (arrayList3.get(i) instanceof TLRPC.TL_factCheck) {
                    arrayList2.add((TLRPC.TL_factCheck) arrayList3.get(i));
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < Math.min(tL_getFactCheck.msg_id.size(), arrayList2.size()); i2++) {
            Integer num = tL_getFactCheck.msg_id.get(i2);
            num.getClass();
            hashMap2.put(num, (TLRPC.TL_factCheck) arrayList2.get(i2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < tL_getFactCheck.msg_id.size(); i4++) {
            wa4 wa4Var = (wa4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            xkc xkcVar = (xkc) hashMap.get(wa4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && xkcVar != null) {
                xkcVar.a(tL_factCheck);
                i3++;
                xa4Var.d.remove(wa4Var);
            }
        }
        if (i3 > 0) {
            ru7.f(xa4Var.a).k(ru7.E3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078d  */
    /* JADX WARN: Type inference failed for: r13v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.view.View, io, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject;
        LaunchActivity launchActivity;
        int i;
        byte b = this.a;
        byte b2 = 2;
        final byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        byte b4 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                ck.c0(((li7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 1:
                li7 li7Var = (li7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                wh7 wh7Var = (wh7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    da6 da6Var = new da6(11, li7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    da6Var.o1(chat, arrayList, null, null, null);
                    da6Var.show();
                }
                wh7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                li7 li7Var2 = (li7) obj5;
                qd qdVar = (qd) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    li7Var2.k4(tL_premium_myBoosts.users, false);
                    li7Var2.d4(tL_premium_myBoosts.chats, false);
                    qdVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                xkc xkcVar = (xkc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                li7 li7Var3 = (li7) obj5;
                xkc xkcVar2 = (xkc) obj2;
                if (tL_error3 != null) {
                    xkcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    li7Var3.k4(tL_premium_myBoosts2.users, false);
                    li7Var3.d4(tL_premium_myBoosts2.chats, false);
                    xkcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                li7 li7Var4 = (li7) obj5;
                tv0 tv0Var = (tv0) obj3;
                wn0 wn0Var = (wn0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    li7Var4.d4(tL_payments_checkedGiftCode.chats, false);
                    li7Var4.k4(tL_payments_checkedGiftCode.users, false);
                    tv0Var.a(tL_payments_checkedGiftCode);
                }
                wn0Var.a(tL_error4);
                break;
            case 5:
                zw0 zw0Var = (zw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    zw0Var.D(str4, "failed", false);
                    break;
                } else {
                    zw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                zw0 zw0Var2 = (zw0) obj5;
                ww0 ww0Var = (ww0) obj4;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                if (((TLObject) obj) instanceof TLRPC.TL_boolTrue) {
                    Context context = zw0Var2.getContext();
                    String r = rjc.r(zw0Var2.V);
                    final tv0 tv0Var2 = new tv0((Object) zw0Var2, (Object) ww0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = vq0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = jh6.M0(2131753082, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = am.V2(jh6.a0(null, null, 2131753083, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = am.M(44.0f);
                    int i3 = jwb.Di;
                    ShapeDrawable K = jwb.K(M, jwb.x0(null, i3, false));
                    dxb M2 = hxb.M(i3);
                    imageView.setBackground(K);
                    hxb.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, b1f.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(am.o());
                    textView.setText(str6);
                    hxb.X(textView, jwb.n5, null);
                    linearLayout2.addView(textView, b1f.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? ioVar = new io(context, true, true, true);
                    ioVar.setTextSize(am.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    sg6 sg6Var = new sg6(am.M(55.0f), ioVar);
                    int i4 = jwb.ve;
                    sg6Var.a(jwb.r1(0.35f, jwb.x0(null, i4, false)), jwb.r1(0.075f, jwb.x0(null, i4, false)));
                    spannableString.setSpan(sg6Var, 0, 1, 33);
                    ioVar.setText(spannableString);
                    c cVar = new c(ioVar, (byte) 16);
                    HashMap hashMap2 = vq0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new pq0(str5, cVar).execute(str5);
                    }
                    hxb.U(ioVar, i4, null);
                    linearLayout2.addView(ioVar, b1f.o(-1, 15));
                    linearLayout.addView(linearLayout2, b1f.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b5 = 0;
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new ud() { // from class: oq0
                        @Override // ud
                        public final void p(ce ceVar2, int i5) {
                            byte b6 = b5;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(jh6.M0(2131753084, null), new ud() { // from class: oq0
                        @Override // ud
                        public final void p(ce ceVar2, int i5) {
                            byte b6 = b3;
                            tv0 tv0Var3 = tv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b6) {
                                case 0:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        tv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ceVar.setOnDismissListener(new ag(zArr, tv0Var2, (byte) 5));
                    ceVar.show();
                    break;
                } else {
                    zw0Var2.u(ww0Var, "file_download_requested", zw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                zw0 zw0Var3 = (zw0) obj5;
                ww0 ww0Var2 = (ww0) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                if (((WebView) obj) != zw0Var3.a || !zw0Var3.m(ww0Var2)) {
                    zw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    zw0Var3.C(zw0Var3.s0, ww0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                zw0 zw0Var4 = (zw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                ce ceVar2 = (ce) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        li7.s1(zw0Var4.N).Z3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    zw0Var4.Y(tL_error5.text);
                }
                ceVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                uw0 uw0Var = ((tw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(jh6.M0(2131742405, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) uw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    zw0 zw0Var5 = uw0Var.R;
                    if (zw0Var5 != null) {
                        new m41(zw0Var5, zw0Var5.e).Q(R.raw.ic_download, 36, am.V2(jh6.a0(null, null, 2131742404, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj;
                byte[] bArr = (byte[]) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                uw0 uw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    zw0 zw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - zw0Var6.Q > 10000) {
                        uw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        zw0Var6.Q = 0L;
                        Context context2 = uw0Var2.getContext();
                        Activity X = am.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.I1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !uw0Var2.isAttachedToWindow()) {
                            uw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                jSONObject = new JSONObject(str13);
                                str = jSONObject.optString("url", null);
                                try {
                                    str2 = jSONObject.optString("text", null);
                                } catch (Exception e2) {
                                    e = e2;
                                    str2 = null;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str = null;
                                str2 = null;
                            }
                            try {
                                str3 = jSONObject.optString("title", null);
                            } catch (Exception e4) {
                                e = e4;
                                lf4.g(e, true);
                                str3 = null;
                                StringBuilder sb = new StringBuilder();
                                if (str3 != null) {
                                }
                                if (str2 != null) {
                                }
                                if (str != null) {
                                }
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.putExtra("android.intent.extra.TEXT", sb.toString());
                                if (bArr == null) {
                                }
                                launchActivity2.q1 = new rg2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, jh6.M0(2131745109, null)), 521);
                                return;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            if (str3 != null) {
                                sb2.append(str3);
                            }
                            if (str2 != null) {
                                if (sb2.length() > 0) {
                                    sb2.append("\n");
                                }
                                sb2.append(str2);
                            }
                            if (str != null) {
                                if (sb2.length() > 0) {
                                    sb2.append("\n");
                                }
                                sb2.append(str);
                            }
                            Intent intent2 = new Intent("android.intent.action.SEND");
                            intent2.putExtra("android.intent.extra.TEXT", sb2.toString());
                            if (bArr == null) {
                                int i5 = 0;
                                File file = null;
                                while (true) {
                                    if (file == null || file.exists()) {
                                        File A = gf4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(gf4.r(str14 == null ? "file" : str14));
                                        sb3.append(i5 > 0 ? ah4.n(i5, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            lf4.g(e5, true);
                                        }
                                        try {
                                            if (str15 == null) {
                                                intent2.setType("text/plain");
                                            } else {
                                                intent2.setType(str15);
                                            }
                                            if (str14 != null) {
                                                intent2.putExtra("android.intent.extra.TITLE", str14);
                                            }
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                try {
                                                    StringBuilder sb4 = new StringBuilder();
                                                    a.d();
                                                    sb4.append("org.telegram.messenger.beta");
                                                    sb4.append(".provider");
                                                    intent2.putExtra("android.intent.extra.STREAM", FileProvider.c(launchActivity2, sb4.toString(), file));
                                                    intent2.setFlags(1);
                                                } catch (Exception unused) {
                                                    intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                                                }
                                            } else {
                                                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                                            }
                                        } catch (Exception e6) {
                                            lf4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new rg2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, jh6.M0(2131745109, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                g91 g91Var = (g91) obj5;
                l81 l81Var = (l81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj4;
                l81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj3;
                tL_documentAttributeAudio.performer = (String) obj2;
                crc crcVar = g91Var.n;
                for (int i6 = 0; i6 < crcVar.getViewPages().length; i6++) {
                    ye9 a = g91Var.a(crcVar.getViewPages()[i6]);
                    if (a != null && ((r81) a.getAdapter()).d == 3) {
                        r81 r81Var = (r81) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= r81Var.e.size()) {
                                break;
                            } else if (((z81) r81Var.e.get(i7)).d == l81Var) {
                                r81Var.g(i7);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj, (Runnable) obj2, (SurfaceTexture) obj4, (Runnable) obj3);
                break;
            case 13:
                eg1 eg1Var = (eg1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                eg1Var.e = 0;
                String str17 = eg1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (eg1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                eg1Var.H.setText(jh6.M0(2131743228, null));
                                cg1 cg1Var = eg1Var.H;
                                int i8 = jwb.p7;
                                cg1Var.setTag(Integer.valueOf(i8));
                                hxb.X(eg1Var.H, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                eg1Var.H.setText(jh6.M0(2131743232, null));
                                cg1 cg1Var2 = eg1Var.H;
                                int i9 = jwb.p7;
                                cg1Var2.setTag(Integer.valueOf(i9));
                                hxb.X(eg1Var.H, i9, null);
                            } else {
                                int length = checkusername.username.length();
                                cg1 cg1Var3 = eg1Var.H;
                                if (length == 4) {
                                    cg1Var3.setText(jh6.M0(2131743227, null));
                                } else {
                                    cg1Var3.setText(jh6.M0(2131743231, null));
                                }
                                cg1 cg1Var4 = eg1Var.H;
                                int i10 = jwb.F6;
                                cg1Var4.setTag(Integer.valueOf(i10));
                                hxb.X(eg1Var.H, i10, null);
                            }
                            dg1 dg1Var = eg1Var.G;
                            if (dg1Var != null) {
                                int i11 = dg1.f;
                                dg1Var.a();
                                break;
                            }
                        }
                    } else {
                        cg1 cg1Var5 = eg1Var.H;
                        if (cg1Var5 != null) {
                            cg1Var5.setText(jh6.a0("UsernameAvailable", null, 2131743241, str16));
                            cg1 cg1Var6 = eg1Var.H;
                            int i12 = jwb.w6;
                            cg1Var6.setTag(Integer.valueOf(i12));
                            hxb.X(eg1Var.H, i12, null);
                            dg1 dg1Var2 = eg1Var.G;
                            if (dg1Var2 != null) {
                                int i13 = dg1.f;
                                dg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj4;
                boolean[] zArr2 = (boolean[]) obj3;
                ce ceVar3 = (ce) obj2;
                fh1 fh1Var = ((ah1) obj5).a.n;
                fh1Var.C0 = false;
                fh1Var.A0.put(((TLRPC.TL_chatInviteExported) obj).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    ceVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        fh1Var.f1(tL_messages_exportedChatInvite, fh1Var.B0);
                        break;
                    } else {
                        ku2.u(null, 2131748640, m41.b0(fh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                fj1 fj1Var = (fj1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                fj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            fj1Var.getMessagesController().G0().b(fj1Var.a, fj1Var.c, new ji1(fj1Var, b3));
                            break;
                        } else {
                            fj1Var.Q.setLoading(false);
                            m41.b0(fj1Var).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            fj1Var.finishFragment();
                            e eVar = fj1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof cb2) {
                                    ((cb2) eVar).u0();
                                }
                                ku2.u(null, fj1Var.d ? 2131749228 : 2131752428, m41.b0(fj1Var.m0), R.raw.contact_check, 36);
                                fj1Var.m0 = null;
                            }
                            fj1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                pj1 pj1Var = (pj1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                pj1Var.X = 0;
                String str19 = pj1Var.Y;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            pj1Var.V.setText(jh6.a0("LinkAvailable", null, 2131748651, str18));
                            cg1 cg1Var7 = pj1Var.V;
                            int i15 = jwb.w6;
                            cg1Var7.setTag(Integer.valueOf(i15));
                            hxb.X(pj1Var.V, i15, null);
                            pj1Var.a0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        pj1Var.V.setText(jh6.M0(2131743228, null));
                        hxb.X(pj1Var.V, jwb.p7, null);
                        pj1Var.a0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            cg1 cg1Var8 = pj1Var.V;
                            if (length2 == 4) {
                                cg1Var8.setText(jh6.M0(2131743227, null));
                            } else {
                                cg1Var8.setText(jh6.M0(2131743231, null));
                            }
                            hxb.X(pj1Var.V, jwb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            hxb.X(pj1Var.V, jwb.p7, null);
                            pj1Var.k0 = false;
                            pj1Var.l0();
                        }
                        pj1Var.a0 = false;
                    }
                    hxb.X(pj1Var.V, jwb.p7, null);
                    pj1Var.V.setText(jh6.M0(2131748639, null));
                    pj1Var.a0 = false;
                }
                break;
            case 17:
                ((hw1) obj5).g9((View) obj, (boolean[]) obj4, (o8) obj3, (View) obj2);
                break;
            case 18:
                hw1 hw1Var = (hw1) obj5;
                boolean[] zArr4 = (boolean[]) obj;
                boolean[] zArr5 = (boolean[]) obj4;
                ImageView imageView2 = (ImageView) obj3;
                ImageView imageView3 = (ImageView) obj2;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    lp1 lp1Var = new lp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = hw1Var.v5.f1();
                    tL_messages_rateTranscribedAudio.peer = hw1Var.getMessagesController().m1(hw1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = hw1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    hw1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new oo0((Object) hw1Var, (Object) lp1Var, (Object) jArr, (byte) 17));
                    am.g3(lp1Var, 150L);
                    break;
                }
                break;
            case 19:
                rv1 rv1Var = (rv1) obj5;
                ce[] ceVarArr = (ce[]) obj4;
                ca7 ca7Var = (ca7) obj3;
                o1 o1Var = (o1) obj2;
                hw1 hw1Var2 = rv1Var.a;
                if (((TLRPC.Message) obj).suggested_post.schedule_date == 0) {
                    ceVarArr[0].setOnDismissListener(null);
                    vy0 vy0Var = (vy0) ck.Q(hw1Var2.getParentActivity(), 0L, new q11((Object) rv1Var, (Object) ca7Var, (byte) 18), hw1Var2.getResourceProvider(), 1).a;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    hw1Var2.getMessagesController().t(ca7Var.k.id, 0, fi3.n(ca7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj;
                lz1 lz1Var = (lz1) obj4;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i16 = ChatActivityEnterView.W7;
                kp3 C0 = chatActivityEnterView.C0();
                iz1 iz1Var = new iz1(cVar2, frameLayout, b3);
                rg2 rg2Var = new rg2((ox9) obj3, (byte) 16);
                gz1 gz1Var = new gz1((uvc) obj2, frameLayout, b4);
                C0.n();
                Context context3 = C0.h;
                ewb ewbVar = C0.n;
                w05 w05Var = new w05(context3, lz1Var, ewbVar, iz1Var);
                int[] iArr3 = new int[2];
                lz1Var.getLocationInWindow(iArr3);
                w05Var.c0 = iArr3[1] > am.q.y / 2;
                w05Var.a0 = true;
                w05Var.M = am.M(220.0f);
                w05Var.L = jwb.r1(0.74f, jwb.w0(jwb.d6, ewbVar));
                w05Var.n = am.M(292.0f);
                int w0 = jwb.w0(jwb.G6, ewbVar);
                ArrayList N = C0.N();
                int size = N.size();
                while (b4 < size) {
                    ho3 ho3Var = (ho3) N.get(b4);
                    w05Var.a(new jp3(C0.h, ho3Var, w0, C0.f.a.R, false), 44, new fg3(rg2Var, ho3Var, (byte) 19));
                    b4++;
                }
                w05Var.setFocusableInTouchMode(true);
                w05Var.setOnKeyListener(new jz1(w05Var, (byte) 3));
                w05Var.R = gz1Var;
                frameLayout.addView(w05Var, new FrameLayout.LayoutParams(-1, -1));
                w05Var.requestFocus();
                w05Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                ewc ewcVar = (ewc) obj;
                wvc wvcVar = (wvc) obj3;
                gwc gwcVar = (gwc) obj2;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                ql8 b6 = chatActivityEnterView2.E3.b6(ewcVar, (ou9) obj4);
                if (b6 == null) {
                    am.E2(ewcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView2.I0(jwb.E8);
                    ArrayList N2 = chatActivityEnterView2.C0().N();
                    int size2 = N2.size();
                    while (i2 < size2) {
                        Object obj6 = N2.get(i2);
                        i2++;
                        ho3 ho3Var2 = (ho3) obj6;
                        b6.d(new jp3(chatActivityEnterView2.getContext(), ho3Var2, I0, chatActivityEnterView2.R, false), 48, new gz1(wvcVar, ho3Var2, b3));
                    }
                    b6.J = new gz1(cVar3, ewcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(gwcVar);
                    b6.K = new rg2(gwcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    b6.F = iArr4[1];
                    b6.H = am.M(316.0f);
                    b6.m();
                    break;
                }
            case 22:
                rb2 rb2Var = (rb2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                rb2Var.i0 = 0;
                String str21 = rb2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            rb2Var.h.setText(jh6.a0("LinkAvailable", null, 2131748651, str20));
                            rb2Var.h.setTextColorByKey(jwb.w6);
                            rb2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        rb2Var.h.setText(jh6.M0(2131743228, null));
                        hxb.X(rb2Var.h.getTextView(), jwb.p7, null);
                        rb2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            lb2 lb2Var = rb2Var.h;
                            if (length3 == 4) {
                                lb2Var.setText(jh6.M0(2131743227, null));
                            } else {
                                lb2Var.setText(jh6.M0(2131743231, null));
                            }
                            hxb.X(rb2Var.h.getTextView(), jwb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            rb2Var.d0 = false;
                            rb2Var.g0();
                        }
                        rb2Var.l0 = false;
                    }
                    rb2Var.h.setText(jh6.M0(2131748639, null));
                    rb2Var.h.setTextColorByKey(jwb.p7);
                    rb2Var.l0 = false;
                }
                break;
            case 23:
                ((of2) obj5).m0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
                break;
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((am3) obj5).q4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                q15 q15Var = (q15) obj5;
                u11 u11Var = (u11) obj4;
                ce ceVar4 = (ce) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                nza nzaVar = q15Var.z1;
                if (nzaVar != null) {
                    nzaVar.run();
                }
                u11Var.c(false);
                ceVar4.dismiss();
                q15Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        e41 I = m41.b0(S).I(R.raw.forward, jh6.M0(2131749624, null), am.V2(jh6.a0(null, null, 2131749625, q15Var.j1, fi3.s(q15Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        m41.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vf7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public /* synthetic */ vf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ vf7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ vf7(TLObject tLObject, li7 li7Var, tv0 tv0Var, wn0 wn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = li7Var;
        this.e = tv0Var;
        this.f = wn0Var;
        this.c = tL_error;
    }

    public /* synthetic */ vf7(TLRPC.TL_error tL_error, xkc xkcVar, TLObject tLObject, li7 li7Var, xkc xkcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = xkcVar;
        this.e = tLObject;
        this.b = li7Var;
        this.f = xkcVar2;
    }

    public /* synthetic */ vf7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
