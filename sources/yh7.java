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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yh7(hx0 hx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ze zeVar) {
        this.a = (byte) 8;
        this.b = hx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = zeVar;
    }

    private final void a() {
        ob2 ob2Var = (ob2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        wsd wsdVar = (wsd) this.f;
        ob2Var.l0 = 0;
        String str2 = ob2Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (tL_error == null) {
            if (mob.d(psb.b, tLObject)) {
                ob2Var.h.setText(fj6.a0("LinkAvailable", null, 2131748560, str));
                ob2Var.h.setTextColorByKey(yle.q6);
                ob2Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(tL_error.text) && wsdVar.username.length() == 4) {
            ob2Var.h.setText(fj6.M0(2131743069, null));
            ane.X(ob2Var.h.getTextView(), yle.j7, null);
            ob2Var.o0 = false;
        }
        if (tL_error != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                int length = wsdVar.username.length();
                jb2 jb2Var = ob2Var.h;
                if (length == 4) {
                    jb2Var.setText(fj6.M0(2131743068, null));
                } else {
                    jb2Var.setText(fj6.M0(2131743072, null));
                }
                ane.X(ob2Var.h.getTextView(), yle.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                ob2Var.g0 = false;
                ob2Var.o0();
            }
            ob2Var.o0 = false;
        }
        ob2Var.h.setText(fj6.M0(2131748548, null));
        ob2Var.h.setTextColorByKey(yle.j7);
        ob2Var.o0 = false;
    }

    private final void b() {
        uh2 uh2Var = (uh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        sp6 sp6Var = (sp6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        q5a q5aVar = uh2Var.h;
        vh2 vh2Var = uh2Var.H;
        if (vh2Var.r1) {
            uh2Var.s = false;
            uh2Var.d = arrayList;
            uh2Var.e = sp6Var;
            uh2Var.f = arrayList2;
            q5aVar.f(arrayList, null);
            if (!qe2.T(vh2Var.n)) {
                ArrayList arrayList4 = q5aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = uh2Var.r;
            uh2Var.f();
            if (uh2Var.r > i) {
                vh2Var.K0(i);
            }
            if (q5aVar.e() || uh2Var.r != 0) {
                return;
            }
            vh2Var.b.e(false, true);
        }
    }

    private final void c() {
        oy2 oy2Var = (oy2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        b2e b2eVar = (b2e) this.f;
        if (tL_error == null && (tLObject instanceof nfd)) {
            nfd nfdVar = (nfd) tLObject;
            ArrayList<juc> arrayList2 = nfdVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                juc jucVar = arrayList2.get(i);
                i++;
                juc jucVar2 = jucVar;
                TLRPC.StickerSet stickerSet = jucVar2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    wac wacVar = new wac();
                    wacVar.id = jucVar2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = zz6.e0(oy2Var.r).o0(wacVar, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(jucVar2);
                    }
                }
            }
            if (nfdVar.sets.size() == b2eVar.limit) {
                b2eVar.offset_id = ((juc) h50.g(1, nfdVar.sets)).set.id;
                ConnectionsManager.getInstance(oy2Var.r).sendRequest(b2eVar, new dp0((Object) oy2Var, (Object) arrayList, (Object) b2eVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (y0f) this.d, (cl2) this.e, (wp3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0797  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, vo] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v20, types: [int] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
        String str4;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 16;
        psb psbVar = psb.b;
        byte b4 = 2;
        final byte b5 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        byte b6 = 0;
        int i2 = 0;
        switch (b) {
            case 0:
                qk.c0(((mk7) obj5).currentAccount, (TLRPC.TL_error) obj4, (e) obj3, (zud) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                mk7 mk7Var = (mk7) obj5;
                k2d k2dVar = (k2d) obj3;
                bxb bxbVar = (bxb) obj2;
                yj7 yj7Var = (yj7) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    kb6 kb6Var = new kb6(11, mk7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(k2dVar);
                    kb6Var.p1(bxbVar, arrayList, null, null, null);
                    kb6Var.show();
                }
                yj7Var.b(tL_error);
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject = (TLObject) obj2;
                mk7 mk7Var2 = (mk7) obj5;
                xi7 xi7Var = (xi7) obj;
                if (tL_error2 != null) {
                    x0Var.a(tL_error2);
                    break;
                } else if (tLObject instanceof vjd) {
                    vjd vjdVar = (vjd) tLObject;
                    mk7Var2.o4(vjdVar.users, false);
                    mk7Var2.h4(vjdVar.chats, false);
                    xi7Var.a(vjdVar);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                ubf ubfVar = (ubf) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                mk7 mk7Var3 = (mk7) obj5;
                ubf ubfVar2 = (ubf) obj;
                if (tL_error3 != null) {
                    ubfVar.a(tL_error3);
                    break;
                } else if (tLObject2 instanceof vjd) {
                    vjd vjdVar2 = (vjd) tLObject2;
                    mk7Var3.o4(vjdVar2.users, false);
                    mk7Var3.h4(vjdVar2.chats, false);
                    ubfVar2.a(vjdVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                mk7 mk7Var4 = (mk7) obj5;
                bw0 bw0Var = (bw0) obj2;
                no0 no0Var = (no0) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                if (tLObject3 instanceof TLRPC.TL_payments_checkedGiftCode) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) tLObject3;
                    mk7Var4.h4(tL_payments_checkedGiftCode.chats, false);
                    mk7Var4.o4(tL_payments_checkedGiftCode.users, false);
                    bw0Var.a(tL_payments_checkedGiftCode);
                }
                no0Var.a(tL_error4);
                break;
            case 5:
                hx0 hx0Var = (hx0) obj5;
                String str5 = (String) obj3;
                i7c i7cVar = (i7c) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((TLRPC.TL_error) obj4) != null) {
                    hx0Var.D(str5, "failed", false);
                    break;
                } else {
                    hx0Var.c.k(i7cVar, str5, tLObject4);
                    break;
                }
            case 6:
                hx0 hx0Var2 = (hx0) obj5;
                fx0 fx0Var = (fx0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (mob.d(psbVar, (TLObject) obj4)) {
                    Context context = hx0Var2.getContext();
                    String r = faf.r(hx0Var2.b0);
                    final bw0 bw0Var2 = new bw0((Object) hx0Var2, (Object) fx0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = ir0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = fj6.M0(2131753050, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = nm.M(44.0f);
                    int i3 = yle.xi;
                    ShapeDrawable I = yle.I(M, yle.v0(null, i3, false));
                    wme M2 = ane.M(i3);
                    imageView.setBackground(I);
                    ane.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, euh.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = y69.k(context, 1, 15.0f);
                    k.setTypeface(nm.o());
                    k.setText(str7);
                    ane.X(k, yle.h5, null);
                    linearLayout2.addView(k, euh.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? voVar = new vo(context, true, true, true);
                    voVar.setTextSize(nm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    xh6 xh6Var = new xh6(nm.M(55.0f), voVar);
                    int i4 = yle.pe;
                    xh6Var.a(yle.q1(0.35f, yle.v0(null, i4, false)), yle.q1(0.075f, yle.v0(null, i4, false)));
                    spannableString.setSpan(xh6Var, 0, 1, 33);
                    voVar.setText(spannableString);
                    d dVar = new d(voVar, b3);
                    HashMap hashMap2 = ir0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new cr0(str6, dVar).execute(str6);
                    }
                    ane.U(voVar, i4, null);
                    linearLayout2.addView(voVar, euh.o(-1, 15));
                    linearLayout.addView(linearLayout2, euh.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b7 = 0;
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new re() { // from class: br0
                        @Override // re
                        public final void u(ze zeVar2, int i5) {
                            byte b8 = b7;
                            bw0 bw0Var3 = bw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(fj6.M0(2131753052, null), new re() { // from class: br0
                        @Override // re
                        public final void u(ze zeVar2, int i5) {
                            byte b8 = b5;
                            bw0 bw0Var3 = bw0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        bw0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    zeVar.setOnDismissListener(new yg(zArr, bw0Var2, (byte) 5));
                    zeVar.show();
                    break;
                } else {
                    hx0Var2.u(fx0Var, "file_download_requested", hx0.x("cancelled", "status"));
                    break;
                }
            case 7:
                hx0 hx0Var3 = (hx0) obj5;
                fx0 fx0Var2 = (fx0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != hx0Var3.a || !hx0Var3.m(fx0Var2)) {
                    hx0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    hx0Var3.C(hx0Var3.v0, fx0Var2, str8, str9);
                    break;
                }
                break;
            case 8:
                hx0 hx0Var4 = (hx0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                ze zeVar2 = (ze) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof y1d) {
                        mk7.w1(hx0Var4.Q).d4((y1d) tLObject5, false);
                    }
                }
                if (tL_error5 != null) {
                    hx0Var4.Y(tL_error5.text);
                }
                zeVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                dx0 dx0Var = ((cx0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(fj6.M0(2131742239, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) dx0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    hx0 hx0Var5 = dx0Var.U;
                    if (hx0Var5 != null) {
                        new v41(hx0Var5, hx0Var5.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                dx0 dx0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hx0 hx0Var6 = botWebViewContainer$WebViewProxy.a;
                    int i5 = 0;
                    if (currentTimeMillis - hx0Var6.T > 10000) {
                        dx0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        hx0Var6.T = 0L;
                        Context context2 = dx0Var2.getContext();
                        Activity X = nm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !dx0Var2.isAttachedToWindow()) {
                            dx0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                c = j0i.c(str14);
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
                                ug4.g(e, true);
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
                                launchActivity2.w1 = new ng2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744982, null)), 521);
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
                                        File B = pg4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(pg4.s(str15 == null ? "file" : str15));
                                        sb3.append(i5 > 0 ? sh4.p(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            ug4.g(e5, true);
                                        }
                                        try {
                                            if (str16 == null) {
                                                intent2.setType("text/plain");
                                            } else {
                                                intent2.setType(str16);
                                            }
                                            if (str15 != null) {
                                                intent2.putExtra("android.intent.extra.TITLE", str15);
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
                                            ug4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new ng2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, fj6.M0(2131744982, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                q91 q91Var = (q91) obj5;
                w81 w81Var = (w81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                w81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                qjf qjfVar = q91Var.n;
                for (int i6 = 0; i6 < qjfVar.getViewPages().length; i6++) {
                    ch9 a = q91Var.a(qjfVar.getViewPages()[i6]);
                    if (a != null && ((c91) a.getAdapter()).d == 3) {
                        c91 c91Var = (c91) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= c91Var.e.size()) {
                                break;
                            } else if (((j91) c91Var.e.get(i7)).d == w81Var) {
                                c91Var.g(i7);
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
                ng1 ng1Var = (ng1) obj5;
                String str17 = (String) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                omd omdVar = (omd) obj;
                ng1Var.e = 0;
                String str18 = ng1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (tL_error6 != null || !mob.d(psbVar, tLObject6)) {
                        if (ng1Var.K != null) {
                            if (tL_error6 != null && "USERNAME_INVALID".equals(tL_error6.text) && omdVar.username.length() == 4) {
                                ng1Var.K.setText(fj6.M0(2131743069, null));
                                lg1 lg1Var = ng1Var.K;
                                int i8 = yle.j7;
                                lg1Var.setTag(Integer.valueOf(i8));
                                ane.X(ng1Var.K, i8, null);
                            } else if (tL_error6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error6.text)) {
                                ng1Var.K.setText(fj6.M0(2131743073, null));
                                lg1 lg1Var2 = ng1Var.K;
                                int i9 = yle.j7;
                                lg1Var2.setTag(Integer.valueOf(i9));
                                ane.X(ng1Var.K, i9, null);
                            } else {
                                int length = omdVar.username.length();
                                lg1 lg1Var3 = ng1Var.K;
                                if (length == 4) {
                                    lg1Var3.setText(fj6.M0(2131743068, null));
                                } else {
                                    lg1Var3.setText(fj6.M0(2131743072, null));
                                }
                                lg1 lg1Var4 = ng1Var.K;
                                int i10 = yle.z6;
                                lg1Var4.setTag(Integer.valueOf(i10));
                                ane.X(ng1Var.K, i10, null);
                            }
                            mg1 mg1Var = ng1Var.J;
                            if (mg1Var != null) {
                                int i11 = mg1.f;
                                mg1Var.a();
                                break;
                            }
                        }
                    } else {
                        lg1 lg1Var5 = ng1Var.K;
                        if (lg1Var5 != null) {
                            lg1Var5.setText(fj6.a0("UsernameAvailable", null, 2131743082, str17));
                            lg1 lg1Var6 = ng1Var.K;
                            int i12 = yle.q6;
                            lg1Var6.setTag(Integer.valueOf(i12));
                            ane.X(ng1Var.K, i12, null);
                            mg1 mg1Var2 = ng1Var.J;
                            if (mg1Var2 != null) {
                                int i13 = mg1.f;
                                mg1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                led ledVar = (led) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ze zeVar3 = (ze) obj;
                kh1 kh1Var = ((gh1) obj5).a.n;
                kh1Var.F0 = false;
                kh1Var.D0.put(((o2c) obj4).link, ledVar == null ? 0 : ledVar);
                if (!zArr2[0]) {
                    zeVar3.dismiss();
                    if (ledVar != null) {
                        kh1Var.m1(ledVar, kh1Var.E0);
                        break;
                    } else {
                        eu2.v(null, 2131748549, v41.b0(kh1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                kj1 kj1Var = (kj1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj4;
                kj1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (tL_error7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(tL_error7.text)) {
                            kj1Var.getMessagesController().I0().b(kj1Var.a, kj1Var.c, new ni1(kj1Var, b6));
                            break;
                        } else {
                            kj1Var.T.setLoading(false);
                            v41.b0(kj1Var).Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, tL_error7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            kj1Var.finishFragment();
                            e eVar = kj1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof bb2) {
                                    ((bb2) eVar).B0();
                                }
                                eu2.v(null, kj1Var.d ? 2131749140 : 2131752396, v41.b0(kj1Var.p0), R.raw.contact_check, 36);
                                kj1Var.p0 = null;
                            }
                            kj1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                vj1 vj1Var = (vj1) obj5;
                String str19 = (String) obj3;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                wsd wsdVar = (wsd) obj;
                vj1Var.a0 = 0;
                String str20 = vj1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (tL_error8 == null) {
                        if (mob.d(psbVar, tLObject7)) {
                            vj1Var.Y.setText(fj6.a0("LinkAvailable", null, 2131748560, str19));
                            lg1 lg1Var7 = vj1Var.Y;
                            int i15 = yle.q6;
                            lg1Var7.setTag(Integer.valueOf(i15));
                            ane.X(vj1Var.Y, i15, null);
                            vj1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(tL_error8.text) && wsdVar.username.length() == 4) {
                        vj1Var.Y.setText(fj6.M0(2131743069, null));
                        ane.X(vj1Var.Y, yle.j7, null);
                        vj1Var.d0 = false;
                        break;
                    }
                    if (tL_error8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error8.text)) {
                            int length2 = wsdVar.username.length();
                            lg1 lg1Var8 = vj1Var.Y;
                            if (length2 == 4) {
                                lg1Var8.setText(fj6.M0(2131743068, null));
                            } else {
                                lg1Var8.setText(fj6.M0(2131743072, null));
                            }
                            ane.X(vj1Var.Y, yle.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error8.text)) {
                            ane.X(vj1Var.Y, yle.j7, null);
                            vj1Var.n0 = false;
                            vj1Var.s0();
                        }
                        vj1Var.d0 = false;
                    }
                    ane.X(vj1Var.Y, yle.j7, null);
                    vj1Var.Y.setText(fj6.M0(2131748548, null));
                    vj1Var.d0 = false;
                }
                break;
            case 17:
                ((yv1) obj5).q9((View) obj4, (boolean[]) obj3, (m8) obj2, (View) obj);
                break;
            case 18:
                yv1 yv1Var = (yv1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    qp1 qp1Var = new qp1(jArr, zArr5, imageView2, imageView3, (byte) 1);
                    z3e z3eVar = new z3e();
                    z3eVar.msg_id = yv1Var.A5.j1();
                    z3eVar.peer = yv1Var.getMessagesController().p1(yv1Var.A5.k.peer_id);
                    z3eVar.transcription_id = yv1Var.A5.k.voiceTranscriptionId;
                    z3eVar.good = zArr5[0];
                    yv1Var.getConnectionsManager().sendRequest(z3eVar, new dp0(yv1Var, qp1Var, jArr, b2));
                    nm.i3(qp1Var, 150L);
                    break;
                }
                break;
            case 19:
                kv1 kv1Var = (kv1) obj5;
                ze[] zeVarArr = (ze[]) obj3;
                dc7 dc7Var = (dc7) obj2;
                n1 n1Var = (n1) obj;
                yv1 yv1Var2 = kv1Var.a;
                if (((TLRPC.Message) obj4).suggested_post.schedule_date == 0) {
                    zeVarArr[0].setOnDismissListener(null);
                    dz0 dz0Var = (dz0) qk.Q(yv1Var2.getParentActivity(), 0L, new z11((Object) kv1Var, (Object) dc7Var, (byte) 18), yv1Var2.getResourceProvider(), 1).b;
                    dz0Var.show();
                    dz0Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    yv1Var2.getMessagesController().t(dc7Var.k.id, 0, gj3.n(dc7Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                gz1 gz1Var = (gz1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                nq3 F0 = chatActivityEnterView.F0();
                cz1 cz1Var = new cz1(cVar, frameLayout, b5);
                ng2 ng2Var = new ng2((nof) obj2, b2);
                bz1 bz1Var = new bz1((iof) obj, frameLayout, b4);
                F0.j();
                Context context3 = F0.h;
                ule uleVar = F0.n;
                t25 t25Var = new t25(context3, gz1Var, uleVar, cz1Var);
                int[] iArr3 = new int[2];
                gz1Var.getLocationInWindow(iArr3);
                t25Var.f0 = iArr3[1] > nm.q.y / 2;
                t25Var.d0 = true;
                t25Var.i(ex7.w3);
                t25Var.O = yle.q1(0.74f, yle.u0(yle.X5, uleVar));
                t25Var.n = nm.M(292.0f);
                int u0 = yle.u0(yle.A6, uleVar);
                ArrayList O = F0.O();
                int size = O.size();
                while (b6 < size) {
                    hp3 hp3Var = (hp3) O.get(b6);
                    t25Var.a(new mq3(F0.h, hp3Var, u0, F0.f.a.U, false), 44, new ah3(ng2Var, hp3Var, (byte) 20));
                    b6++;
                }
                t25Var.setFocusableInTouchMode(true);
                t25Var.setOnKeyListener(new dz1(t25Var, (byte) 3));
                t25Var.U = bz1Var;
                frameLayout.addView(t25Var, new FrameLayout.LayoutParams(-1, -1));
                t25Var.requestFocus();
                t25Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                tof tofVar = (tof) obj4;
                kof kofVar = (kof) obj2;
                vof vofVar = (vof) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                co8 h6 = chatActivityEnterView2.H3.h6(tofVar, (oag) obj3);
                if (h6 == null) {
                    nm.F2(tofVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(yle.y8);
                    ArrayList O2 = chatActivityEnterView2.F0().O();
                    int size2 = O2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj6 = O2.get(i16);
                        i16++;
                        hp3 hp3Var2 = (hp3) obj6;
                        h6.e(new mq3(chatActivityEnterView2.getContext(), hp3Var2, M02, chatActivityEnterView2.U, false), 48, new bz1(kofVar, hp3Var2, b6));
                    }
                    h6.M = new bz1(cVar2, tofVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(vofVar);
                    h6.N = new ng2(vofVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = nm.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((mf2) obj5).t0((TLRPC.TL_error) obj4, (p5c) obj3, (TwoStepVerificationActivity) obj2, (htd) obj);
                break;
            case 24:
                tg2 tg2Var = (tg2) obj5;
                w5d w5dVar = (w5d) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                fg2 fg2Var = (fg2) obj;
                sg2 sg2Var = tg2Var.f;
                sg2Var.e = w5dVar.next_offset;
                sg2Var.a = w5dVar.hash;
                sg2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) sg2Var.d;
                if (arrayList4 == null) {
                    sg2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(w5dVar.next_offset)) {
                    sg2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj7 = arrayList2.get(i17);
                    i17++;
                    y24 y24Var = (y24) obj7;
                    HashMap hashMap3 = tg2Var.e;
                    fne fneVar = y24Var.c;
                    if (fneVar == null) {
                        str4 = null;
                    } else {
                        str4 = fneVar.b;
                        if (str4 == null) {
                            str4 = fneVar.a;
                        }
                    }
                    hashMap3.put(str4, y24Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj8 = arrayList3.get(i2);
                    i2++;
                    ezb ezbVar = (ezb) obj8;
                    tg2Var.r(gj3.n(ezbVar.gift.theme_peer), ezbVar.gift.slug);
                }
                fg2Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((an3) obj5).x4((TLObject) obj3, (l2d) obj2, (osb) obj, (TLRPC.TL_error) obj4);
                break;
            case 28:
                d();
                break;
            default:
                jc4 jc4Var = (jc4) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                i1e i1eVar = (i1e) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        if (arrayList7.get(i18) instanceof x2c) {
                            arrayList6.add((x2c) arrayList7.get(i18));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i19 = 0; i19 < Math.min(i1eVar.msg_id.size(), arrayList6.size()); i19++) {
                    Integer num = i1eVar.msg_id.get(i19);
                    num.getClass();
                    hashMap5.put(num, (x2c) arrayList6.get(i19));
                }
                int i20 = 0;
                for (int i21 = 0; i21 < i1eVar.msg_id.size(); i21++) {
                    ic4 ic4Var = (ic4) arrayList5.get(i21);
                    Integer num2 = i1eVar.msg_id.get(i21);
                    num2.getClass();
                    x2c x2cVar = (x2c) hashMap5.get(num2);
                    ubf ubfVar3 = (ubf) hashMap4.get(ic4Var);
                    if (x2cVar != null && !x2cVar.need_check && ubfVar3 != null) {
                        ubfVar3.a(x2cVar);
                        i20++;
                        jc4Var.d.remove(ic4Var);
                    }
                }
                if (i20 > 0) {
                    ex7.f(jc4Var.a).k(ex7.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yh7(ax7 ax7Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public /* synthetic */ yh7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ yh7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ yh7(TLObject tLObject, mk7 mk7Var, bw0 bw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = mk7Var;
        this.e = bw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public /* synthetic */ yh7(TLRPC.TL_error tL_error, ubf ubfVar, TLObject tLObject, mk7 mk7Var, ubf ubfVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = ubfVar;
        this.e = tLObject;
        this.b = mk7Var;
        this.f = ubfVar2;
    }

    public /* synthetic */ yh7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
