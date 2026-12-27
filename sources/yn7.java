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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yn7(hy0 hy0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, df dfVar) {
        this.a = (byte) 8;
        this.b = hy0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = dfVar;
    }

    private final void a() {
        ((uh2) this.b).t0((TLRPC.TL_error) this.c, (d4c) this.d, (TwoStepVerificationActivity) this.e, (jyc) this.f);
    }

    private final void b() {
        fj2 fj2Var = (fj2) this.b;
        xgc xgcVar = (xgc) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        pi2 pi2Var = (pi2) this.f;
        ej2 ej2Var = fj2Var.f;
        ej2Var.e = xgcVar.next_offset;
        ej2Var.a = xgcVar.hash;
        ej2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ej2Var.d;
        if (arrayList3 == null) {
            ej2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(xgcVar.next_offset)) {
            ej2Var.c = true;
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
            b64 b64Var = (b64) obj;
            HashMap hashMap = fj2Var.e;
            vsd vsdVar = b64Var.c;
            if (vsdVar != null && (str = vsdVar.b) == null) {
                str = vsdVar.a;
            }
            hashMap.put(str, b64Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            fj2Var.r(dm3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        pi2Var.onComplete(null);
    }

    private final void c() {
        gk2 gk2Var = (gk2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        fv6 fv6Var = (fv6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        oda odaVar = gk2Var.h;
        hk2 hk2Var = gk2Var.H;
        if (hk2Var.r1) {
            gk2Var.s = false;
            gk2Var.d = arrayList;
            gk2Var.e = fv6Var;
            gk2Var.f = arrayList2;
            odaVar.f(arrayList, null);
            if (!yg2.T(hk2Var.n)) {
                ArrayList arrayList4 = odaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = gk2Var.r;
            gk2Var.f();
            if (gk2Var.r > i) {
                hk2Var.K0(i);
            }
            if (odaVar.e() || gk2Var.r != 0) {
                return;
            }
            hk2Var.b.e(false, true);
        }
    }

    private final void d() {
        h13 h13Var = (h13) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        f7d f7dVar = (f7d) this.f;
        if (tL_error == null && (tLObject instanceof nmc)) {
            nmc nmcVar = (nmc) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = nmcVar.sets;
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
                    TLRPC.TL_messages_stickerSet o0 = q57.e0(h13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (nmcVar.sets.size() == f7dVar.limit) {
                f7dVar.offset_id = ((TLRPC.StickerSetCovered) w50.g(1, nmcVar.sets)).set.id;
                ConnectionsManager.getInstance(h13Var.r).sendRequest(f7dVar, new aq0((Object) h13Var, (Object) arrayList, (Object) f7dVar, (byte) 20));
            }
        }
    }

    private final void e() {
        ((zp3) this.b).x4((TLObject) this.d, (TLRPC.UserFull) this.e, (TL_account.TL_birthday) this.f, (TLRPC.TL_error) this.c);
    }

    private final void f() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (t6e) this.d, (t63) this.e, (ws3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07b4  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.view.View, ip, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        JSONObject c;
        LaunchActivity launchActivity;
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        int i2 = 0;
        switch (b) {
            case 0:
                dl.c0(((kq7) obj5).currentAccount, (TLRPC.TL_error) obj4, (e) obj3, (b0d) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                kq7 kq7Var = (kq7) obj5;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                wp7 wp7Var = (wp7) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    kh6 kh6Var = new kh6(11, kq7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    kh6Var.p1(chat, arrayList, null, null, null);
                    kh6Var.show();
                }
                wp7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject = (TLObject) obj2;
                kq7 kq7Var2 = (kq7) obj5;
                vo7 vo7Var = (vo7) obj;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof ppc) {
                    ppc ppcVar = (ppc) tLObject;
                    kq7Var2.q4(ppcVar.users, false);
                    kq7Var2.j4(ppcVar.chats, false);
                    vo7Var.a(ppcVar);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                qhe qheVar = (qhe) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                kq7 kq7Var3 = (kq7) obj5;
                qhe qheVar2 = (qhe) obj;
                if (tL_error3 != null) {
                    qheVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof ppc) {
                    ppc ppcVar2 = (ppc) tLObject2;
                    kq7Var3.q4(ppcVar2.users, false);
                    kq7Var3.j4(ppcVar2.chats, false);
                    qheVar2.a(ppcVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                kq7 kq7Var4 = (kq7) obj5;
                bx0 bx0Var = (bx0) obj2;
                jp0 jp0Var = (jp0) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    kq7Var4.j4(tL_payments_checkedGiftCode.chats, false);
                    kq7Var4.q4(tL_payments_checkedGiftCode.users, false);
                    bx0Var.a(tL_payments_checkedGiftCode);
                }
                jp0Var.a(tL_error4);
                break;
            case 5:
                hy0 hy0Var = (hy0) obj5;
                String str4 = (String) obj3;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((TLRPC.TL_error) obj4) != null) {
                    hy0Var.D(str4, "failed", false);
                    break;
                } else {
                    hy0Var.c.n(tL_inputInvoiceSlug, str4, tLObject4);
                    break;
                }
            case 6:
                hy0 hy0Var2 = (hy0) obj5;
                ey0 ey0Var = (ey0) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    Context context = hy0Var2.getContext();
                    String r = zfe.r(hy0Var2.b0);
                    final bx0 bx0Var2 = new bx0((Object) hy0Var2, (Object) ey0Var, (Object) str5, (Object) str6, (byte) 1);
                    HashMap hashMap = gs0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = qo6.M0(2131753050, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(qo6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = an.M(44.0f);
                    int i3 = ord.xi;
                    ShapeDrawable I = ord.I(M, ord.v0(null, i3, false));
                    msd M2 = qsd.M(i3);
                    imageView.setBackground(I);
                    qsd.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, tzg.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = de9.k(context, 1, 15.0f);
                    k.setTypeface(an.o());
                    k.setText(str6);
                    qsd.X(k, ord.h5, null);
                    linearLayout2.addView(k, tzg.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? ipVar = new ip(context, true, true, true);
                    ipVar.setTextSize(an.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    zn6 zn6Var = new zn6(an.M(55.0f), ipVar);
                    int i4 = ord.pe;
                    zn6Var.a(ord.q1(0.35f, ord.v0(null, i4, false)), ord.q1(0.075f, ord.v0(null, i4, false)));
                    spannableString.setSpan(zn6Var, 0, 1, 33);
                    ipVar.setText(spannableString);
                    d dVar = new d(ipVar, (byte) 16);
                    HashMap hashMap2 = gs0.h;
                    if (hashMap2.containsKey(str5)) {
                        Pair pair = (Pair) hashMap2.get(str5);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new as0(str5, dVar).execute(str5);
                    }
                    qsd.U(ipVar, i4, null);
                    linearLayout2.addView(ipVar, tzg.o(-1, 15));
                    linearLayout.addView(linearLayout2, tzg.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b3 = 0;
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new ve() { // from class: zr0
                        @Override // ve
                        public final void o(df dfVar2, int i5) {
                            byte b4 = b3;
                            bx0 bx0Var3 = bx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(qo6.M0(2131753052, null), new ve() { // from class: zr0
                        @Override // ve
                        public final void o(df dfVar2, int i5) {
                            byte b4 = b2;
                            bx0 bx0Var3 = bx0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b4) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bx0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    dfVar.setOnDismissListener(new bh(zArr, bx0Var2, (byte) 5));
                    dfVar.show();
                    break;
                } else {
                    hy0Var2.u(ey0Var, "file_download_requested", hy0.x("cancelled", "status"));
                    break;
                }
            case 7:
                hy0 hy0Var3 = (hy0) obj5;
                ey0 ey0Var2 = (ey0) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                if (((WebView) obj4) != hy0Var3.a || !hy0Var3.m(ey0Var2)) {
                    hy0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    hy0Var3.C(hy0Var3.v0, ey0Var2, str7, str8);
                    break;
                }
            case 8:
                hy0 hy0Var4 = (hy0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                df dfVar2 = (df) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof TLRPC.Updates) {
                        kq7.w1(hy0Var4.Q).f4((TLRPC.Updates) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    hy0Var4.Y(tL_error5.text);
                }
                dfVar2.dismiss();
                break;
            case 9:
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                cy0 cy0Var = ((by0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str9));
                    request.setMimeType(str10);
                    request.addRequestHeader("User-Agent", str11);
                    request.setDescription(qo6.M0(2131742274, null));
                    request.setTitle(str12);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str12);
                    DownloadManager downloadManager = (DownloadManager) cy0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    hy0 hy0Var5 = cy0Var.U;
                    if (hy0Var5 != null) {
                        new x51(hy0Var5, hy0Var5.e).Q(R.raw.ic_download, 36, an.X2(qo6.a0(null, null, 2131742273, str12))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str13 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str14 = (String) obj2;
                String str15 = (String) obj;
                cy0 cy0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hy0 hy0Var6 = botWebViewContainer$WebViewProxy.a;
                    if (currentTimeMillis - hy0Var6.T > 10000) {
                        cy0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        hy0Var6.T = 0L;
                        Context context2 = cy0Var2.getContext();
                        Activity X = an.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !cy0Var2.isAttachedToWindow()) {
                            cy0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                c = d6h.c(str13);
                                str = c.optString("url", null);
                                try {
                                    str2 = c.optString("text", null);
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
                                str3 = c.optString("title", null);
                            } catch (Exception e4) {
                                e = e4;
                                mk4.g(e, true);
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
                                launchActivity2.w1 = new yi2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, qo6.M0(2131745015, null)), 521);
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
                                        File B = hk4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(hk4.s(str14 == null ? "file" : str14));
                                        sb3.append(i5 > 0 ? kl4.p(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            mk4.g(e5, true);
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
                                            mk4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new yi2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, qo6.M0(2131745015, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                ua1 ua1Var = (ua1) obj5;
                aa1 aa1Var = (aa1) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                aa1Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                fpe fpeVar = ua1Var.n;
                for (int i6 = 0; i6 < fpeVar.getViewPages().length; i6++) {
                    oo9 a = ua1Var.a(fpeVar.getViewPages()[i6]);
                    if (a != null && ((ga1) a.getAdapter()).d == 3) {
                        ga1 ga1Var = (ga1) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= ga1Var.e.size()) {
                                break;
                            } else if (((na1) ga1Var.e.get(i7)).d == aa1Var) {
                                ga1Var.g(i7);
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((CameraController) obj5).lambda$open$10((CameraSession) obj4, (Runnable) obj, (SurfaceTexture) obj3, (Runnable) obj2);
                break;
            case 13:
                uh1 uh1Var = (uh1) obj5;
                String str16 = (String) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                jrc jrcVar = (jrc) obj;
                uh1Var.e = 0;
                String str17 = uh1Var.f;
                if (str17 != null && str17.equals(str16)) {
                    if (tL_error6 != null || !(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                        if (uh1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && jrcVar.username.length() == 4) {
                                uh1Var.K.setText(qo6.M0(2131743103, null));
                                sh1 sh1Var = uh1Var.K;
                                int i8 = ord.j7;
                                sh1Var.setTag(Integer.valueOf(i8));
                                qsd.X(uh1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                uh1Var.K.setText(qo6.M0(2131743107, null));
                                sh1 sh1Var2 = uh1Var.K;
                                int i9 = ord.j7;
                                sh1Var2.setTag(Integer.valueOf(i9));
                                qsd.X(uh1Var.K, i9, null);
                            } else {
                                int length = jrcVar.username.length();
                                sh1 sh1Var3 = uh1Var.K;
                                if (length == 4) {
                                    sh1Var3.setText(qo6.M0(2131743102, null));
                                } else {
                                    sh1Var3.setText(qo6.M0(2131743106, null));
                                }
                                sh1 sh1Var4 = uh1Var.K;
                                int i10 = ord.z6;
                                sh1Var4.setTag(Integer.valueOf(i10));
                                qsd.X(uh1Var.K, i10, null);
                            }
                            th1 th1Var = uh1Var.J;
                            if (th1Var != null) {
                                int i11 = th1.f;
                                th1Var.a();
                                break;
                            }
                        }
                    } else {
                        sh1 sh1Var5 = uh1Var.K;
                        if (sh1Var5 != null) {
                            sh1Var5.setText(qo6.a0("UsernameAvailable", null, 2131743116, str16));
                            sh1 sh1Var6 = uh1Var.K;
                            int i12 = ord.q6;
                            sh1Var6.setTag(Integer.valueOf(i12));
                            qsd.X(uh1Var.K, i12, null);
                            th1 th1Var2 = uh1Var.J;
                            if (th1Var2 != null) {
                                int i13 = th1.f;
                                th1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                slc slcVar = (slc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                df dfVar3 = (df) obj;
                ui1 ui1Var = ((pi1) obj5).a.n;
                ui1Var.F0 = false;
                ui1Var.D0.put(((TLRPC.TL_chatInviteExported) obj4).link, slcVar == null ? 0 : slcVar);
                if (!zArr2[0]) {
                    dfVar3.dismiss();
                    if (slcVar != null) {
                        ui1Var.m1(slcVar, ui1Var.E0);
                        break;
                    } else {
                        sw2.v(null, 2131748552, x51.b0(ui1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                uk1 uk1Var = (uk1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj4;
                uk1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            uk1Var.getMessagesController().I0().b(uk1Var.a, uk1Var.c, new yj1(uk1Var, b2));
                            break;
                        } else {
                            uk1Var.T.setLoading(false);
                            x51.b0(uk1Var).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            uk1Var.finishFragment();
                            e eVar = uk1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof cd2) {
                                    ((cd2) eVar).B0();
                                }
                                sw2.v(null, uk1Var.d ? 2131749140 : 2131752396, x51.b0(uk1Var.p0), R.raw.contact_check, 36);
                                uk1Var.p0 = null;
                            }
                            uk1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                fl1 fl1Var = (fl1) obj5;
                String str18 = (String) obj3;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                yxc yxcVar = (yxc) obj;
                fl1Var.a0 = 0;
                String str19 = fl1Var.b0;
                if (str19 != null && str19.equals(str18)) {
                    if (tL_error8 == null) {
                        if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                            fl1Var.Y.setText(qo6.a0("LinkAvailable", null, 2131748563, str18));
                            sh1 sh1Var7 = fl1Var.Y;
                            int i15 = ord.q6;
                            sh1Var7.setTag(Integer.valueOf(i15));
                            qsd.X(fl1Var.Y, i15, null);
                            fl1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && yxcVar.username.length() == 4) {
                        fl1Var.Y.setText(qo6.M0(2131743103, null));
                        qsd.X(fl1Var.Y, ord.j7, null);
                        fl1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = yxcVar.username.length();
                            sh1 sh1Var8 = fl1Var.Y;
                            if (length2 == 4) {
                                sh1Var8.setText(qo6.M0(2131743102, null));
                            } else {
                                sh1Var8.setText(qo6.M0(2131743106, null));
                            }
                            qsd.X(fl1Var.Y, ord.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            qsd.X(fl1Var.Y, ord.j7, null);
                            fl1Var.n0 = false;
                            fl1Var.s0();
                        }
                        fl1Var.d0 = false;
                    }
                    qsd.X(fl1Var.Y, ord.j7, null);
                    fl1Var.Y.setText(qo6.M0(2131748551, null));
                    fl1Var.d0 = false;
                }
                break;
            case 17:
                ((rx1) obj5).q9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                rx1 rx1Var = (rx1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    xq1 xq1Var = new xq1(jArr, zArr5, imageView2, imageView3);
                    e9d e9dVar = new e9d();
                    e9dVar.msg_id = rx1Var.A5.i1();
                    e9dVar.peer = rx1Var.getMessagesController().q1(rx1Var.A5.k.peer_id);
                    e9dVar.transcription_id = rx1Var.A5.k.voiceTranscriptionId;
                    e9dVar.good = zArr5[0];
                    rx1Var.getConnectionsManager().sendRequest(e9dVar, new aq0((Object) rx1Var, (Object) xq1Var, (Object) jArr, (byte) 17));
                    an.i3(xq1Var, 150L);
                    break;
                }
                break;
            case 19:
                bx1 bx1Var = (bx1) obj5;
                df[] dfVarArr = (df[]) obj3;
                vh7 vh7Var = (vh7) obj2;
                n1 n1Var = (n1) obj;
                rx1 rx1Var2 = bx1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    dfVarArr[0].setOnDismissListener(null);
                    d01 d01Var = (d01) dl.Q(rx1Var2.getParentActivity(), 0L, new a31((Object) bx1Var, (Object) vh7Var, (byte) 18), rx1Var2.getResourceProvider(), 1).b;
                    d01Var.show();
                    d01Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    rx1Var2.getMessagesController().t(vh7Var.k.id, 0, dm3.n(vh7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                a12 a12Var = (a12) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                nt3 F0 = chatActivityEnterView.F0();
                w02 w02Var = new w02(cVar, frameLayout, b2);
                yi2 yi2Var = new yi2((gue) obj2, (byte) 17);
                v02 v02Var = new v02((bue) obj, frameLayout, (byte) 2);
                F0.n();
                Context context3 = F0.h;
                krd krdVar = F0.n;
                t65 t65Var = new t65(context3, a12Var, krdVar, w02Var);
                int[] iArr3 = new int[2];
                a12Var.getLocationInWindow(iArr3);
                t65Var.f0 = iArr3[1] > an.q.y / 2;
                t65Var.d0 = true;
                t65Var.P = an.M(220.0f);
                t65Var.O = ord.q1(0.74f, ord.u0(ord.X5, krdVar));
                t65Var.n = an.M(292.0f);
                int u0 = ord.u0(ord.A6, krdVar);
                ArrayList N = F0.N();
                int size = N.size();
                while (i2 < size) {
                    Object obj6 = N.get(i2);
                    i2++;
                    hs3 hs3Var = (hs3) obj6;
                    t65Var.a(new mt3(F0.h, hs3Var, u0, F0.f.a.U, false), 44, new uj3(yi2Var, hs3Var, (byte) 20));
                }
                t65Var.setFocusableInTouchMode(true);
                t65Var.setOnKeyListener(new x02(t65Var, (byte) 3));
                t65Var.U = v02Var;
                frameLayout.addView(t65Var, new FrameLayout.LayoutParams(-1, -1));
                t65Var.requestFocus();
                t65Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                mue mueVar = (mue) obj4;
                due dueVar = (due) obj2;
                oue oueVar = (oue) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                uu8 h6 = chatActivityEnterView2.H3.h6(mueVar, (g4a) obj3);
                if (h6 == null) {
                    an.F2(mueVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(ord.y8);
                    ArrayList N2 = chatActivityEnterView2.F0().N();
                    int size2 = N2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj7 = N2.get(i16);
                        i16++;
                        hs3 hs3Var2 = (hs3) obj7;
                        h6.e(new mt3(chatActivityEnterView2.getContext(), hs3Var2, M02, chatActivityEnterView2.U, false), 48, new v02(dueVar, hs3Var2, false ? 1 : 0));
                    }
                    h6.M = new v02(cVar2, mueVar, b2);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(oueVar);
                    h6.N = new yi2(oueVar, (byte) 16);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = an.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                qd2 qd2Var = (qd2) obj5;
                String str20 = (String) obj3;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj4;
                TLObject tLObject8 = (TLObject) obj2;
                yxc yxcVar2 = (yxc) obj;
                qd2Var.l0 = 0;
                String str21 = qd2Var.m0;
                if (str21 != null && str21.equals(str20)) {
                    if (tL_error9 == null) {
                        if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                            qd2Var.h.setText(qo6.a0("LinkAvailable", null, 2131748563, str20));
                            qd2Var.h.setTextColorByKey(ord.q6);
                            qd2Var.o0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error9.text) && yxcVar2.username.length() == 4) {
                        qd2Var.h.setText(qo6.M0(2131743103, null));
                        qsd.X(qd2Var.h.getTextView(), ord.j7, null);
                        qd2Var.o0 = false;
                        break;
                    }
                    if (tL_error9 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error9.text)) {
                            int length3 = yxcVar2.username.length();
                            ld2 ld2Var = qd2Var.h;
                            if (length3 == 4) {
                                ld2Var.setText(qo6.M0(2131743102, null));
                            } else {
                                ld2Var.setText(qo6.M0(2131743106, null));
                            }
                            qsd.X(qd2Var.h.getTextView(), ord.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error9.text)) {
                            qd2Var.g0 = false;
                            qd2Var.o0();
                        }
                        qd2Var.o0 = false;
                    }
                    qd2Var.h.setText(qo6.M0(2131748551, null));
                    qd2Var.h.setTextColorByKey(ord.j7);
                    qd2Var.o0 = false;
                }
                break;
            case 23:
                a();
                break;
            case 24:
                b();
                break;
            case 25:
                c();
                break;
            case 26:
                d();
                break;
            case 27:
                e();
                break;
            case 28:
                f();
                break;
            default:
                yf4 yf4Var = (yf4) obj5;
                TLObject tLObject9 = (TLObject) obj4;
                m6d m6dVar = (m6d) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                HashMap hashMap3 = (HashMap) obj;
                ArrayList arrayList3 = new ArrayList();
                if (tLObject9 instanceof Vector) {
                    ArrayList arrayList4 = ((Vector) tLObject9).objects;
                    for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                        if (arrayList4.get(i17) instanceof c3c) {
                            arrayList3.add((c3c) arrayList4.get(i17));
                        }
                    }
                }
                HashMap hashMap4 = new HashMap();
                for (int i18 = 0; i18 < Math.min(m6dVar.msg_id.size(), arrayList3.size()); i18++) {
                    Integer num = m6dVar.msg_id.get(i18);
                    num.getClass();
                    hashMap4.put(num, (c3c) arrayList3.get(i18));
                }
                int i19 = 0;
                for (int i20 = 0; i20 < m6dVar.msg_id.size(); i20++) {
                    xf4 xf4Var = (xf4) arrayList2.get(i20);
                    Integer num2 = m6dVar.msg_id.get(i20);
                    num2.getClass();
                    c3c c3cVar = (c3c) hashMap4.get(num2);
                    qhe qheVar3 = (qhe) hashMap3.get(xf4Var);
                    if (c3cVar != null && !c3cVar.need_check && qheVar3 != null) {
                        qheVar3.a(c3cVar);
                        i19++;
                        yf4Var.d.remove(xf4Var);
                    }
                }
                if (i19 > 0) {
                    e38.f(yf4Var.a).k(e38.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yn7(a38 a38Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = a38Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public /* synthetic */ yn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ yn7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ yn7(TLObject tLObject, kq7 kq7Var, bx0 bx0Var, jp0 jp0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = kq7Var;
        this.e = bx0Var;
        this.f = jp0Var;
        this.c = tL_error;
    }

    public /* synthetic */ yn7(TLRPC.TL_error tL_error, qhe qheVar, TLObject tLObject, kq7 kq7Var, qhe qheVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = qheVar;
        this.e = tLObject;
        this.b = kq7Var;
        this.f = qheVar2;
    }

    public /* synthetic */ yn7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
