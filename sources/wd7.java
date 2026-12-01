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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wd7(cw0 cw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, hd hdVar) {
        this.a = (byte) 8;
        this.b = cw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = hdVar;
    }

    private final void a() {
        dg2 dg2Var = (dg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        of2 of2Var = (of2) this.c;
        cg2 cg2Var = dg2Var.f;
        cg2Var.e = tl_chatThemes.next_offset;
        cg2Var.a = tl_chatThemes.hash;
        cg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) cg2Var.d;
        if (arrayList3 == null) {
            cg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            cg2Var.c = true;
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
            m04 m04Var = (m04) obj;
            HashMap hashMap = dg2Var.e;
            hub hubVar = m04Var.c;
            if (hubVar != null && (str = hubVar.b) == null) {
                str = hubVar.a;
            }
            hashMap.put(str, m04Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            dg2Var.r(bh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        of2Var.onComplete(null);
    }

    private final void b() {
        dh2 dh2Var = (dh2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        fl6 fl6Var = (fl6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        m0a m0aVar = dh2Var.h;
        eh2 eh2Var = dh2Var.E;
        if (eh2Var.o1) {
            dh2Var.s = false;
            dh2Var.d = arrayList;
            dh2Var.e = fl6Var;
            dh2Var.f = arrayList2;
            m0aVar.f(arrayList, null);
            if (!ae2.T(eh2Var.n)) {
                ArrayList arrayList4 = m0aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = dh2Var.r;
            dh2Var.f();
            if (dh2Var.r > i) {
                eh2Var.C0(i);
            }
            if (m0aVar.e() || dh2Var.r != 0) {
                return;
            }
            eh2Var.b.e(false, true);
        }
    }

    private final void c() {
        vx2 vx2Var = (vx2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = nv6.d0(vx2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) m00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(vx2Var.r).sendRequest(tL_messages_getMyStickers, new qn0((Object) vx2Var, (Object) arrayList, (Object) tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        w94 w94Var = (w94) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        HashMap hashMap = (HashMap) this.c;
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
            v94 v94Var = (v94) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            vhc vhcVar = (vhc) hashMap.get(v94Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && vhcVar != null) {
                vhcVar.a(tL_factCheck);
                i3++;
                w94Var.d.remove(v94Var);
            }
        }
        if (i3 > 0) {
            or7.f(w94Var.a).k(or7.C3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x078d  */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, hn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
        final byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        final byte b3 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                rf7 rf7Var = (rf7) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e Q = LaunchActivity.Q();
                if (Q != null && Q.getParentActivity() != null) {
                    o76 o76Var = new o76(11, fg7Var.currentAccount, null, Q.getParentActivity(), Q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    o76Var.o1(chat, arrayList, null, null, null);
                    o76Var.show();
                }
                rf7Var.b(tL_error);
                break;
            case 1:
                ij.c0(((fg7) obj5).currentAccount, (TLRPC.TL_error) obj, (e) obj4, (TLRPC.TL_channels_updateUsername) obj3, new Object[0]);
                ((Runnable) obj2).run();
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                y0 y0Var = (y0) obj4;
                TLObject tLObject = (TLObject) obj3;
                fg7 fg7Var2 = (fg7) obj5;
                et etVar = (et) obj2;
                if (tL_error2 != null) {
                    y0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) tLObject;
                    fg7Var2.j4(tL_premium_myBoosts.users, false);
                    fg7Var2.c4(tL_premium_myBoosts.chats, false);
                    etVar.a(tL_premium_myBoosts);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                vhc vhcVar = (vhc) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                fg7 fg7Var3 = (fg7) obj5;
                vhc vhcVar2 = (vhc) obj2;
                if (tL_error3 != null) {
                    vhcVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_premium_myBoosts) {
                    TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) tLObject2;
                    fg7Var3.j4(tL_premium_myBoosts2.users, false);
                    fg7Var3.c4(tL_premium_myBoosts2.chats, false);
                    vhcVar2.a(tL_premium_myBoosts2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj4;
                fg7 fg7Var4 = (fg7) obj5;
                wu0 wu0Var = (wu0) obj3;
                ym0 ym0Var = (ym0) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    fg7Var4.c4(tL_payments_checkedGiftCode.chats, false);
                    fg7Var4.j4(tL_payments_checkedGiftCode.users, false);
                    wu0Var.a(tL_payments_checkedGiftCode);
                }
                ym0Var.a(tL_error4);
                break;
            case 5:
                cw0 cw0Var = (cw0) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    cw0Var.D(str4, "failed", false);
                    break;
                } else {
                    cw0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                cw0 cw0Var2 = (cw0) obj5;
                aw0 aw0Var = (aw0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = cw0Var2.getContext();
                    String r = rgc.r(cw0Var2.V);
                    final wu0 wu0Var2 = new wu0((Object) cw0Var2, (Object) aw0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = xp0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = ue6.M0(2131753080, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(ue6.a0(null, null, 2131753081, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = gl.M(44.0f);
                    int i3 = etb.Fi;
                    ShapeDrawable K = etb.K(M, etb.w0(null, i3, false));
                    ytb M2 = cub.M(i3);
                    imageView.setBackground(K);
                    cub.j(imageView, K, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, vxe.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(gl.o());
                    textView.setText(str6);
                    cub.X(textView, etb.n5, null);
                    linearLayout2.addView(textView, vxe.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? hnVar = new hn(context, true, true, true);
                    hnVar.setTextSize(gl.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    de6 de6Var = new de6(gl.M(55.0f), hnVar);
                    int i4 = etb.ve;
                    de6Var.a(etb.p1(0.35f, etb.w0(null, i4, false)), etb.p1(0.075f, etb.w0(null, i4, false)));
                    spannableString.setSpan(de6Var, 0, 1, 33);
                    hnVar.setText(spannableString);
                    c cVar = new c(hnVar, (byte) 16);
                    HashMap hashMap2 = xp0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        cVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new rp0(str5, cVar).execute(str5);
                    }
                    cub.U(hnVar, i4, null);
                    linearLayout2.addView(hnVar, vxe.o(-1, 15));
                    linearLayout.addView(linearLayout2, vxe.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ed() { // from class: qp0
                        @Override // ed
                        public final void r(hd hdVar2, int i5) {
                            byte b4 = b3;
                            wu0 wu0Var3 = wu0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        wu0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        wu0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(ue6.M0(2131753082, null), new ed() { // from class: qp0
                        @Override // ed
                        public final void r(hd hdVar2, int i5) {
                            byte b4 = b2;
                            wu0 wu0Var3 = wu0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        wu0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        wu0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    hdVar.setOnDismissListener(new ff(zArr, wu0Var2, (byte) 5));
                    hdVar.show();
                    break;
                } else {
                    cw0Var2.u(aw0Var, "file_download_requested", cw0.x("cancelled", "status"));
                    break;
                }
            case 7:
                cw0 cw0Var3 = (cw0) obj5;
                aw0 aw0Var2 = (aw0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != cw0Var3.a || !cw0Var3.m(aw0Var2)) {
                    cw0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    cw0Var3.C(cw0Var3.s0, aw0Var2, str7, str8);
                    break;
                }
                break;
            case 8:
                cw0 cw0Var4 = (cw0) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                String[] strArr = (String[]) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj;
                hd hdVar2 = (hd) obj2;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        fg7.s1(cw0Var4.N).Y3((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    cw0Var4.Y(tL_error5.text);
                }
                hdVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                yv0 yv0Var = ((xv0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(ue6.M0(2131742476, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) yv0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    cw0 cw0Var5 = yv0Var.R;
                    if (cw0Var5 != null) {
                        new p31(cw0Var5, cw0Var5.e).Q(R.raw.ic_download, 36, gl.T2(ue6.a0(null, null, 2131742475, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                yv0 yv0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    cw0 cw0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - cw0Var6.Q > 10000) {
                        yv0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        cw0Var6.Q = 0L;
                        Context context2 = yv0Var2.getContext();
                        Activity X = gl.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.H1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !yv0Var2.isAttachedToWindow()) {
                            yv0Var2.c("window.navigator.__share__receive(\"security\")");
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
                                zd4.g(e, true);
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
                                launchActivity2.q1 = new wf2(botWebViewContainer$WebViewProxy, (byte) 9);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131745177, null)), 521);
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
                                File file = null;
                                while (true) {
                                    if (file == null || file.exists()) {
                                        File A = ud4.A(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(ud4.r(str14 == null ? "file" : str14));
                                        sb3.append(b3 > 0 ? nf4.o(b3, " (", ")") : "");
                                        file = new File(A, sb3.toString());
                                        b3++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            zd4.g(e5, true);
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
                                            zd4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.q1 = new wf2(botWebViewContainer$WebViewProxy, (byte) 9);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, ue6.M0(2131745177, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                i81 i81Var = (i81) obj5;
                o71 o71Var = (o71) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                o71Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                boc bocVar = i81Var.n;
                for (int i5 = 0; i5 < bocVar.getViewPages().length; i5++) {
                    ub9 a = i81Var.a(bocVar.getViewPages()[i5]);
                    if (a != null && ((u71) a.getAdapter()).d == 3) {
                        u71 u71Var = (u71) a.getAdapter();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= u71Var.e.size()) {
                                break;
                            } else if (((b81) u71Var.e.get(i6)).d == o71Var) {
                                u71Var.g(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 13:
                jf1 jf1Var = (jf1) obj5;
                String str16 = (String) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.checkUsername checkusername = (TL_account.checkUsername) obj2;
                jf1Var.e = 0;
                String str17 = jf1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (jf1Var.H != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && checkusername.username.length() == 4) {
                                jf1Var.H.setText(ue6.M0(2131743299, null));
                                hf1 hf1Var = jf1Var.H;
                                int i7 = etb.p7;
                                hf1Var.setTag(Integer.valueOf(i7));
                                cub.X(jf1Var.H, i7, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                jf1Var.H.setText(ue6.M0(2131743303, null));
                                hf1 hf1Var2 = jf1Var.H;
                                int i8 = etb.p7;
                                hf1Var2.setTag(Integer.valueOf(i8));
                                cub.X(jf1Var.H, i8, null);
                            } else {
                                int length = checkusername.username.length();
                                hf1 hf1Var3 = jf1Var.H;
                                if (length == 4) {
                                    hf1Var3.setText(ue6.M0(2131743298, null));
                                } else {
                                    hf1Var3.setText(ue6.M0(2131743302, null));
                                }
                                hf1 hf1Var4 = jf1Var.H;
                                int i9 = etb.F6;
                                hf1Var4.setTag(Integer.valueOf(i9));
                                cub.X(jf1Var.H, i9, null);
                            }
                            if1 if1Var = jf1Var.G;
                            if (if1Var != null) {
                                int i10 = if1.f;
                                if1Var.a();
                                break;
                            }
                        }
                    } else {
                        hf1 hf1Var5 = jf1Var.H;
                        if (hf1Var5 != null) {
                            hf1Var5.setText(ue6.a0("UsernameAvailable", null, 2131743312, str16));
                            hf1 hf1Var6 = jf1Var.H;
                            int i11 = etb.w6;
                            hf1Var6.setTag(Integer.valueOf(i11));
                            cub.X(jf1Var.H, i11, null);
                            if1 if1Var2 = jf1Var.G;
                            if (if1Var2 != null) {
                                int i12 = if1.f;
                                if1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                hd hdVar3 = (hd) obj;
                kg1 kg1Var = ((fg1) obj5).a.n;
                kg1Var.C0 = false;
                kg1Var.A0.put(((TLRPC.TL_chatInviteExported) obj4).link, tL_messages_exportedChatInvite == null ? 0 : tL_messages_exportedChatInvite);
                if (!zArr2[0]) {
                    hdVar3.dismiss();
                    if (tL_messages_exportedChatInvite != null) {
                        kg1Var.e1(tL_messages_exportedChatInvite, kg1Var.B0);
                        break;
                    } else {
                        et2.u(null, 2131748659, p31.b0(kg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                ki1 ki1Var = (ki1) obj5;
                boolean[] zArr3 = (boolean[]) obj4;
                int[] iArr = (int[]) obj3;
                int[] iArr2 = (int[]) obj2;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj;
                ki1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            ki1Var.getMessagesController().G0().b(ki1Var.a, ki1Var.c, new oh1(ki1Var, b2));
                            break;
                        } else {
                            ki1Var.Q.setLoading(false);
                            p31.b0(ki1Var).Q(R.raw.error, 36, ue6.a0(null, null, 2131743523, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i13 = i + 1;
                        iArr[0] = i13;
                        if (i13 == iArr2[0]) {
                            ki1Var.finishFragment();
                            e eVar = ki1Var.m0;
                            if (eVar != null) {
                                if (eVar instanceof ha2) {
                                    ((ha2) eVar).t0();
                                }
                                et2.u(null, ki1Var.d ? 2131749244 : 2131752426, p31.b0(ki1Var.m0), R.raw.contact_check, 36);
                                ki1Var.m0 = null;
                            }
                            ki1Var.Q.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ui1 ui1Var = (ui1) obj5;
                String str18 = (String) obj4;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj;
                TLObject tLObject7 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = (TLRPC.TL_channels_checkUsername) obj2;
                ui1Var.Y = 0;
                String str19 = ui1Var.Z;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            ui1Var.W.setText(ue6.a0("LinkAvailable", null, 2131748670, str18));
                            hf1 hf1Var7 = ui1Var.W;
                            int i14 = etb.w6;
                            hf1Var7.setTag(Integer.valueOf(i14));
                            cub.X(ui1Var.W, i14, null);
                            ui1Var.b0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && tL_channels_checkUsername.username.length() == 4) {
                        ui1Var.W.setText(ue6.M0(2131743299, null));
                        cub.X(ui1Var.W, etb.p7, null);
                        ui1Var.b0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = tL_channels_checkUsername.username.length();
                            hf1 hf1Var8 = ui1Var.W;
                            if (length2 == 4) {
                                hf1Var8.setText(ue6.M0(2131743298, null));
                            } else {
                                hf1Var8.setText(ue6.M0(2131743302, null));
                            }
                            cub.X(ui1Var.W, etb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            cub.X(ui1Var.W, etb.p7, null);
                            ui1Var.l0 = false;
                            ui1Var.l0();
                        }
                        ui1Var.b0 = false;
                    }
                    cub.X(ui1Var.W, etb.p7, null);
                    ui1Var.W.setText(ue6.M0(2131748658, null));
                    ui1Var.b0 = false;
                }
                break;
            case 17:
                ((ov1) obj5).f9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                ov1 ov1Var = (ov1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    po1 po1Var = new po1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    TLRPC.TL_messages_rateTranscribedAudio tL_messages_rateTranscribedAudio = new TLRPC.TL_messages_rateTranscribedAudio();
                    tL_messages_rateTranscribedAudio.msg_id = ov1Var.v5.e1();
                    tL_messages_rateTranscribedAudio.peer = ov1Var.getMessagesController().m1(ov1Var.v5.k.peer_id);
                    tL_messages_rateTranscribedAudio.transcription_id = ov1Var.v5.k.voiceTranscriptionId;
                    tL_messages_rateTranscribedAudio.good = zArr5[0];
                    ov1Var.getConnectionsManager().sendRequest(tL_messages_rateTranscribedAudio, new qn0((Object) ov1Var, (Object) po1Var, (Object) jArr, (byte) 17));
                    gl.e3(po1Var, 150L);
                    break;
                }
                break;
            case 19:
                yu1 yu1Var = (yu1) obj5;
                hd[] hdVarArr = (hd[]) obj3;
                z77 z77Var = (z77) obj2;
                o1 o1Var = (o1) obj;
                ov1 ov1Var2 = yu1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    hdVarArr[0].setOnDismissListener(null);
                    yx0 yx0Var = (yx0) ij.Q(ov1Var2.getParentActivity(), 0L, new t01((Object) yu1Var, (Object) z77Var, (byte) 18), ov1Var2.getResourceProvider(), 1).a;
                    yx0Var.show();
                    yx0Var.setOnDismissListener(o1Var);
                    break;
                } else {
                    ov1Var2.getMessagesController().t(z77Var.k.id, 0, bh3.n(z77Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar2 = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                ty1 ty1Var = (ty1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                int i15 = ChatActivityEnterView.X7;
                ho3 D0 = chatActivityEnterView.D0();
                py1 py1Var = new py1(cVar2, frameLayout, b2);
                wf2 wf2Var = new wf2((lm9) obj2, (byte) 16);
                xj1 xj1Var = new xj1((tsc) obj, frameLayout, (byte) 29);
                D0.n();
                Context context3 = D0.h;
                atb atbVar = D0.n;
                ny4 ny4Var = new ny4(context3, ty1Var, atbVar, py1Var);
                int[] iArr3 = new int[2];
                ty1Var.getLocationInWindow(iArr3);
                ny4Var.c0 = iArr3[1] > gl.q.y / 2;
                ny4Var.a0 = true;
                ny4Var.M = gl.M(220.0f);
                ny4Var.L = etb.p1(0.74f, etb.v0(etb.d6, atbVar));
                ny4Var.n = gl.M(292.0f);
                int v0 = etb.v0(etb.G6, atbVar);
                ArrayList N = D0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    gn3 gn3Var = (gn3) obj6;
                    ny4Var.a(new go3(D0.h, gn3Var, v0, D0.f.a.R, false), 44, new bi3(wf2Var, gn3Var, (byte) 18));
                }
                ny4Var.setFocusableInTouchMode(true);
                ny4Var.setOnKeyListener(new qy1(ny4Var, (byte) 3));
                ny4Var.R = xj1Var;
                frameLayout.addView(ny4Var, new FrameLayout.LayoutParams(-1, -1));
                ny4Var.requestFocus();
                ny4Var.g();
                break;
            case 21:
                c cVar3 = (c) obj5;
                ctc ctcVar = (ctc) obj4;
                vsc vscVar = (vsc) obj2;
                etc etcVar = (etc) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                oi8 a6 = chatActivityEnterView2.E3.a6(ctcVar, (vr9) obj3);
                if (a6 == null) {
                    gl.C2(ctcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView2.J0(etb.E8);
                    ArrayList N2 = chatActivityEnterView2.D0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        gn3 gn3Var2 = (gn3) obj7;
                        a6.f(new go3(chatActivityEnterView2.getContext(), gn3Var2, J0, chatActivityEnterView2.R, false), 48, new sy1(vscVar, gn3Var2, b3));
                    }
                    a6.J = new sy1(cVar3, ctcVar, b2);
                    chatActivityEnterView2.t1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.C2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(etcVar);
                    a6.K = new wf2(etcVar, (byte) 17);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    a6.F = iArr4[1];
                    a6.H = gl.M(316.0f);
                    a6.m();
                    break;
                }
            case 22:
                wa2 wa2Var = (wa2) obj5;
                String str20 = (String) obj4;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj;
                TLObject tLObject8 = (TLObject) obj3;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername2 = (TLRPC.TL_channels_checkUsername) obj2;
                wa2Var.i0 = 0;
                String str21 = wa2Var.j0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            wa2Var.h.setText(ue6.a0("LinkAvailable", null, 2131748670, str20));
                            wa2Var.h.setTextColorByKey(etb.w6);
                            wa2Var.l0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && tL_channels_checkUsername2.username.length() == 4) {
                        wa2Var.h.setText(ue6.M0(2131743299, null));
                        cub.X(wa2Var.h.getTextView(), etb.p7, null);
                        wa2Var.l0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = tL_channels_checkUsername2.username.length();
                            qa2 qa2Var = wa2Var.h;
                            if (length3 == 4) {
                                qa2Var.setText(ue6.M0(2131743298, null));
                            } else {
                                qa2Var.setText(ue6.M0(2131743302, null));
                            }
                            cub.X(wa2Var.h.getTextView(), etb.F6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            wa2Var.d0 = false;
                            wa2Var.f0();
                        }
                        wa2Var.l0 = false;
                    }
                    wa2Var.h.setText(ue6.M0(2131748658, null));
                    wa2Var.h.setTextColorByKey(etb.p7);
                    wa2Var.l0 = false;
                }
                break;
            case 23:
                ((te2) obj5).l0((TLRPC.TL_error) obj, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TwoStepVerificationActivity) obj3, (TLRPC.TL_channels_editCreator) obj2);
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
                ((yk3) obj5).p4((TLObject) obj4, (TLRPC.UserFull) obj3, (TL_account.TL_birthday) obj2, (TLRPC.TL_error) obj);
                break;
            case 28:
                d();
                break;
            default:
                cz4 cz4Var = (cz4) obj5;
                x01 x01Var = (x01) obj4;
                hd hdVar4 = (hd) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj;
                iwa iwaVar = cz4Var.z1;
                if (iwaVar != null) {
                    iwaVar.run();
                }
                x01Var.c(false);
                hdVar4.dismiss();
                cz4Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (updates != null) {
                        h31 I = p31.b0(S).I(R.raw.forward, ue6.M0(2131749637, null), gl.T2(ue6.a0(null, null, 2131749638, cz4Var.j1, bh3.s(cz4Var.k1))));
                        I.u = true;
                        I.j();
                        break;
                    } else {
                        p31.b0(S).g0(tL_error10, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public /* synthetic */ wd7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ wd7(TLObject tLObject, fg7 fg7Var, wu0 wu0Var, ym0 ym0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = fg7Var;
        this.e = wu0Var;
        this.f = ym0Var;
        this.c = tL_error;
    }

    public /* synthetic */ wd7(TLRPC.TL_error tL_error, vhc vhcVar, TLObject tLObject, fg7 fg7Var, vhc vhcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = vhcVar;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vhcVar2;
    }

    public /* synthetic */ wd7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
