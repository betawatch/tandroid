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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vd7(ww0 ww0Var, TLObject tLObject, String[] strArr, jxb jxbVar, bf bfVar) {
        this.a = (byte) 8;
        this.b = ww0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = jxbVar;
        this.f = bfVar;
    }

    private final void a() {
        ga2 ga2Var = (ga2) this.b;
        String str = (String) this.d;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.e;
        y1e y1eVar = (y1e) this.f;
        ga2Var.l0 = 0;
        String str2 = ga2Var.m0;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        if (jxbVar == null) {
            if (loa.d(flb.b, tLObject)) {
                ga2Var.h.setText(rf6.a0("LinkAvailable", null, 2131748560, str));
                ga2Var.h.setTextColorByKey(ave.q6);
                ga2Var.o0 = true;
                return;
            }
        } else if ("USERNAME_INVALID".equals(jxbVar.text) && y1eVar.username.length() == 4) {
            ga2Var.h.setText(rf6.M0(2131743067, null));
            bwe.X(ga2Var.h.getTextView(), ave.j7, null);
            ga2Var.o0 = false;
        }
        if (jxbVar != null) {
            if ("USERNAME_PURCHASE_AVAILABLE".equals(jxbVar.text)) {
                int length = y1eVar.username.length();
                ca2 ca2Var = ga2Var.h;
                if (length == 4) {
                    ca2Var.setText(rf6.M0(2131743066, null));
                } else {
                    ca2Var.setText(rf6.M0(2131743070, null));
                }
                bwe.X(ga2Var.h.getTextView(), ave.z6, null);
            } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(jxbVar.text)) {
                ga2Var.g0 = false;
                ga2Var.n0();
            }
            ga2Var.o0 = false;
        }
        ga2Var.h.setText(rf6.M0(2131748548, null));
        ga2Var.h.setTextColorByKey(ave.j7);
        ga2Var.o0 = false;
    }

    private final void b() {
        hg2 hg2Var = (hg2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        bm6 bm6Var = (bm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        sz9 sz9Var = hg2Var.h;
        ig2 ig2Var = hg2Var.H;
        if (ig2Var.r1) {
            hg2Var.s = false;
            hg2Var.d = arrayList;
            hg2Var.e = bm6Var;
            hg2Var.f = arrayList2;
            sz9Var.f(arrayList, null);
            if (!gd2.T(ig2Var.n)) {
                ArrayList arrayList4 = sz9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = hg2Var.r;
            hg2Var.f();
            if (hg2Var.r > i) {
                ig2Var.K0(i);
            }
            if (sz9Var.e() || hg2Var.r != 0) {
                return;
            }
            ig2Var.b.e(false, true);
        }
    }

    private final void c() {
        zw2 zw2Var = (zw2) this.b;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        cbe cbeVar = (cbe) this.f;
        if (jxbVar == null && (tLObject instanceof xnd)) {
            xnd xndVar = (xnd) tLObject;
            ArrayList<szc> arrayList2 = xndVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                szc szcVar = arrayList2.get(i);
                i++;
                szc szcVar2 = szcVar;
                rzc rzcVar = szcVar2.set;
                if (!rzcVar.emojis && !rzcVar.masks) {
                    a7c a7cVar = new a7c();
                    a7cVar.id = szcVar2.set.id;
                    dpd o0 = cw6.e0(zw2Var.r).o0(a7cVar, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(szcVar2);
                    }
                }
            }
            if (xndVar.sets.size() == cbeVar.limit) {
                cbeVar.offset_id = ((szc) c50.g(1, xndVar.sets)).set.id;
                ConnectionsManager.getInstance(zw2Var.r).sendRequest(cbeVar, new wo0((Object) zw2Var, (Object) arrayList, (Object) cbeVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (i9f) this.d, (oh2) this.e, (go3) this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x078f  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, java.lang.Object, xo] */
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
        flb flbVar = flb.b;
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
                sk.c0(((gg7) obj5).currentAccount, (jxb) obj4, (e) obj3, (b4e) obj2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 1:
                gg7 gg7Var = (gg7) obj5;
                s8d s8dVar = (s8d) obj3;
                iqb iqbVar = (iqb) obj2;
                sf7 sf7Var = (sf7) obj;
                jxb jxbVar = (jxb) obj4;
                e R = LaunchActivity.R();
                if (R != null && R.getParentActivity() != null) {
                    z76 z76Var = new z76(11, gg7Var.currentAccount, null, R.getParentActivity(), R);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(s8dVar);
                    z76Var.p1(iqbVar, arrayList, null, null, null);
                    z76Var.show();
                }
                sf7Var.i(jxbVar);
                break;
            case 2:
                jxb jxbVar2 = (jxb) obj4;
                yjf yjfVar = (yjf) obj3;
                TLObject tLObject = (TLObject) obj2;
                gg7 gg7Var2 = (gg7) obj5;
                yjf yjfVar2 = (yjf) obj;
                if (jxbVar2 != null) {
                    yjfVar.a(jxbVar2);
                    break;
                } else if (tLObject instanceof psd) {
                    psd psdVar = (psd) tLObject;
                    gg7Var2.o4(psdVar.users, false);
                    gg7Var2.h4(psdVar.chats, false);
                    yjfVar2.a(psdVar);
                    break;
                }
                break;
            case 3:
                jxb jxbVar3 = (jxb) obj4;
                x0 x0Var = (x0) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                gg7 gg7Var3 = (gg7) obj5;
                se7 se7Var = (se7) obj;
                if (jxbVar3 != null) {
                    x0Var.a(jxbVar3);
                    break;
                } else if (tLObject2 instanceof psd) {
                    psd psdVar2 = (psd) tLObject2;
                    gg7Var3.o4(psdVar2.users, false);
                    gg7Var3.h4(psdVar2.chats, false);
                    se7Var.a(psdVar2);
                    break;
                }
                break;
            case 4:
                TLObject tLObject3 = (TLObject) obj3;
                gg7 gg7Var4 = (gg7) obj5;
                qv0 qv0Var = (qv0) obj2;
                ho0 ho0Var = (ho0) obj;
                jxb jxbVar4 = (jxb) obj4;
                if (tLObject3 instanceof bqd) {
                    bqd bqdVar = (bqd) tLObject3;
                    gg7Var4.h4(bqdVar.chats, false);
                    gg7Var4.o4(bqdVar.users, false);
                    qv0Var.a(bqdVar);
                }
                ho0Var.a(jxbVar4);
                break;
            case 5:
                ww0 ww0Var = (ww0) obj5;
                String str5 = (String) obj3;
                m2c m2cVar = (m2c) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (((jxb) obj4) != null) {
                    ww0Var.D(str5, "failed", false);
                    break;
                } else {
                    ww0Var.c.i(m2cVar, str5, tLObject4);
                    break;
                }
            case 6:
                ww0 ww0Var2 = (ww0) obj5;
                uw0 uw0Var = (uw0) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (loa.d(flbVar, (TLObject) obj4)) {
                    Context context = ww0Var2.getContext();
                    String r = iif.r(ww0Var2.b0);
                    final qv0 qv0Var2 = new qv0((Object) ww0Var2, (Object) uw0Var, (Object) str6, (Object) str7, (byte) 1);
                    HashMap hashMap = ar0.g;
                    ?? alertDialog$Builder = new AlertDialog$Builder(context);
                    String M0 = rf6.M0(2131753050, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.a0(null, null, 2131753051, r));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int M = pm.M(44.0f);
                    int i3 = ave.xi;
                    ShapeDrawable I = ave.I(M, ave.v0(null, i3, false));
                    xve M2 = bwe.M(i3);
                    imageView.setBackground(I);
                    bwe.j(imageView, I, M2, null, null);
                    imageView.setImageResource(R.drawable.msg_round_file_s);
                    linearLayout.addView(imageView, g2i.t(44, 44, 19, 0, 0, 10, 0));
                    ?? linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    TextView k = dd8.k(context, 1, 15.0f);
                    k.setTypeface(pm.o());
                    k.setText(str7);
                    bwe.X(k, ave.h5, null);
                    linearLayout2.addView(k, g2i.k(0.0f, 0.0f, 0.0f, 3.0f, -1, -2));
                    ?? xoVar = new xo(context, true, true, true);
                    xoVar.setTextSize(pm.M(12.0f));
                    SpannableString spannableString = new SpannableString("l");
                    je6 je6Var = new je6(pm.M(55.0f), xoVar);
                    int i4 = ave.pe;
                    je6Var.a(ave.q1(0.35f, ave.v0(null, i4, false)), ave.q1(0.075f, ave.v0(null, i4, false)));
                    spannableString.setSpan(je6Var, 0, 1, 33);
                    xoVar.setText(spannableString);
                    d dVar = new d(xoVar, b3);
                    HashMap hashMap2 = ar0.h;
                    if (hashMap2.containsKey(str6)) {
                        Pair pair = (Pair) hashMap2.get(str6);
                        dVar.a((String) pair.first, (Long) pair.second);
                    } else {
                        new uq0(str6, dVar).execute(str6);
                    }
                    bwe.U(xoVar, i4, null);
                    linearLayout2.addView(xoVar, g2i.o(-1, 15));
                    linearLayout.addView(linearLayout2, g2i.t(-1, -2, 23, 0, 0, 0, 2));
                    alertDialog$Builder.n(linearLayout);
                    final boolean[] zArr = new boolean[1];
                    final byte b7 = 0;
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new te() { // from class: tq0
                        @Override // te
                        public final void q(bf bfVar2, int i5) {
                            byte b8 = b7;
                            qv0 qv0Var3 = qv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        qv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        qv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.j(rf6.M0(2131753052, null), new te() { // from class: tq0
                        @Override // te
                        public final void q(bf bfVar2, int i5) {
                            byte b8 = b5;
                            qv0 qv0Var3 = qv0Var2;
                            boolean[] zArr2 = zArr;
                            switch (b8) {
                                case 0:
                                    if (!zArr2[0]) {
                                        qv0Var3.a(Boolean.FALSE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                                default:
                                    if (!zArr2[0]) {
                                        qv0Var3.a(Boolean.TRUE);
                                        zArr2[0] = true;
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    bfVar.setOnDismissListener(new ah(zArr, qv0Var2, (byte) 5));
                    bfVar.show();
                    break;
                } else {
                    ww0Var2.u(uw0Var, "file_download_requested", ww0.x("cancelled", "status"));
                    break;
                }
            case 7:
                ww0 ww0Var3 = (ww0) obj5;
                uw0 uw0Var2 = (uw0) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                if (((WebView) obj4) != ww0Var3.a || !ww0Var3.m(uw0Var2)) {
                    ww0Var3.e("onBotWebMessage ignored after document change");
                    break;
                } else {
                    ww0Var3.C(ww0Var3.v0, uw0Var2, str8, str9);
                    break;
                }
            case 8:
                ww0 ww0Var4 = (ww0) obj5;
                TLObject tLObject5 = (TLObject) obj3;
                String[] strArr = (String[]) obj2;
                jxb jxbVar5 = (jxb) obj4;
                bf bfVar2 = (bf) obj;
                if (tLObject5 != null) {
                    strArr[0] = "allowed";
                    if (tLObject5 instanceof g8d) {
                        gg7.w1(ww0Var4.Q).d4((g8d) tLObject5, false);
                    }
                }
                if (jxbVar5 != null) {
                    ww0Var4.Y(jxbVar5.text);
                }
                bfVar2.dismiss();
                break;
            case 9:
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                String str12 = (String) obj2;
                String str13 = (String) obj;
                sw0 sw0Var = ((rw0) obj5).a;
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str10));
                    request.setMimeType(str11);
                    request.addRequestHeader("User-Agent", str12);
                    request.setDescription(rf6.M0(2131742237, null));
                    request.setTitle(str13);
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str13);
                    DownloadManager downloadManager = (DownloadManager) sw0Var.getContext().getSystemService("download");
                    if (downloadManager != null) {
                        downloadManager.enqueue(request);
                    }
                    ww0 ww0Var5 = sw0Var.U;
                    if (ww0Var5 != null) {
                        new j41(ww0Var5, ww0Var5.e).Q(R.raw.ic_download, 36, pm.X2(rf6.a0(null, null, 2131742236, str13))).k(true);
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 10:
                BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = (BotWebViewContainer$WebViewProxy) obj5;
                String str14 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                sw0 sw0Var2 = botWebViewContainer$WebViewProxy.b;
                if (botWebViewContainer$WebViewProxy.a != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ww0 ww0Var6 = botWebViewContainer$WebViewProxy.a;
                    int i5 = 0;
                    if (currentTimeMillis - ww0Var6.T > 10000) {
                        sw0Var2.c("window.navigator.__share__receive(\"security\")");
                        break;
                    } else {
                        ww0Var6.T = 0L;
                        Context context2 = sw0Var2.getContext();
                        Activity X = pm.X(context2);
                        if (X == null && (launchActivity = LaunchActivity.N1) != null) {
                            X = launchActivity;
                        }
                        if (context2 == null || X == null || !(X instanceof LaunchActivity) || X.isFinishing() || !sw0Var2.isAttachedToWindow()) {
                            sw0Var2.c("window.navigator.__share__receive(\"security\")");
                            break;
                        } else {
                            LaunchActivity launchActivity2 = (LaunchActivity) X;
                            try {
                                c = l8i.c(str14);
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
                                qe4.g(e, true);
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
                                launchActivity2.w1 = new af2(botWebViewContainer$WebViewProxy, (byte) 8);
                                launchActivity2.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744982, null)), 521);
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
                                        File B = le4.B(4);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(le4.s(str15 == null ? "file" : str15));
                                        sb3.append(i5 > 0 ? of4.q(i5, " (", ")") : "");
                                        file = new File(B, sb3.toString());
                                        i5++;
                                    } else {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            qe4.g(e5, true);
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
                                            qe4.g(e6, true);
                                        }
                                    }
                                }
                            } else {
                                intent2.setType("text/plain");
                            }
                            launchActivity2.w1 = new af2(botWebViewContainer$WebViewProxy, (byte) 8);
                            launchActivity2.startActivityForResult(Intent.createChooser(intent2, rf6.M0(2131744982, null)), 521);
                        }
                    }
                }
                break;
            case 11:
                e91 e91Var = (e91) obj5;
                k81 k81Var = (k81) obj4;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                k81Var.e.b = false;
                tL_documentAttributeAudio.title = (String) obj2;
                tL_documentAttributeAudio.performer = (String) obj;
                urf urfVar = e91Var.n;
                for (int i6 = 0; i6 < urfVar.getViewPages().length; i6++) {
                    rb9 a = e91Var.a(urfVar.getViewPages()[i6]);
                    if (a != null && ((q81) a.getAdapter()).d == 3) {
                        q81 q81Var = (q81) a.getAdapter();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= q81Var.e.size()) {
                                break;
                            } else if (((x81) q81Var.e.get(i7)).d == k81Var) {
                                q81Var.g(i7);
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
                yf1 yf1Var = (yf1) obj5;
                String str17 = (String) obj3;
                jxb jxbVar6 = (jxb) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                qvd qvdVar = (qvd) obj;
                yf1Var.e = 0;
                String str18 = yf1Var.f;
                if (str18 != null && str18.equals(str17)) {
                    if (jxbVar6 != null || !loa.d(flbVar, tLObject6)) {
                        if (yf1Var.K != null) {
                            if (jxbVar6 != null && "USERNAME_INVALID".equals(jxbVar6.text) && qvdVar.username.length() == 4) {
                                yf1Var.K.setText(rf6.M0(2131743067, null));
                                wf1 wf1Var = yf1Var.K;
                                int i8 = ave.j7;
                                wf1Var.setTag(Integer.valueOf(i8));
                                bwe.X(yf1Var.K, i8, null);
                            } else if (jxbVar6 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(jxbVar6.text)) {
                                yf1Var.K.setText(rf6.M0(2131743071, null));
                                wf1 wf1Var2 = yf1Var.K;
                                int i9 = ave.j7;
                                wf1Var2.setTag(Integer.valueOf(i9));
                                bwe.X(yf1Var.K, i9, null);
                            } else {
                                int length = qvdVar.username.length();
                                wf1 wf1Var3 = yf1Var.K;
                                if (length == 4) {
                                    wf1Var3.setText(rf6.M0(2131743066, null));
                                } else {
                                    wf1Var3.setText(rf6.M0(2131743070, null));
                                }
                                wf1 wf1Var4 = yf1Var.K;
                                int i10 = ave.z6;
                                wf1Var4.setTag(Integer.valueOf(i10));
                                bwe.X(yf1Var.K, i10, null);
                            }
                            xf1 xf1Var = yf1Var.J;
                            if (xf1Var != null) {
                                int i11 = xf1.f;
                                xf1Var.a();
                                break;
                            }
                        }
                    } else {
                        wf1 wf1Var5 = yf1Var.K;
                        if (wf1Var5 != null) {
                            wf1Var5.setText(rf6.a0("UsernameAvailable", null, 2131743080, str17));
                            wf1 wf1Var6 = yf1Var.K;
                            int i12 = ave.q6;
                            wf1Var6.setTag(Integer.valueOf(i12));
                            bwe.X(yf1Var.K, i12, null);
                            xf1 xf1Var2 = yf1Var.J;
                            if (xf1Var2 != null) {
                                int i13 = xf1.f;
                                xf1Var2.a();
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                smd smdVar = (smd) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                bf bfVar3 = (bf) obj;
                vg1 vg1Var = ((rg1) obj5).a.n;
                vg1Var.F0 = false;
                vg1Var.D0.put(((kxb) obj4).link, smdVar == null ? 0 : smdVar);
                if (!zArr2[0]) {
                    bfVar3.dismiss();
                    if (smdVar != null) {
                        vg1Var.m1(smdVar, vg1Var.E0);
                        break;
                    } else {
                        os2.v(null, 2131748549, j41.b0(vg1Var), R.raw.linkbroken, 36);
                        break;
                    }
                }
                break;
            case 15:
                ti1 ti1Var = (ti1) obj5;
                boolean[] zArr3 = (boolean[]) obj3;
                int[] iArr = (int[]) obj2;
                int[] iArr2 = (int[]) obj;
                jxb jxbVar7 = (jxb) obj4;
                ti1Var.getClass();
                if (!zArr3[0] && (i = iArr[0]) < iArr2[0]) {
                    if (jxbVar7 != null) {
                        zArr3[0] = true;
                        if ("BOOSTS_REQUIRED".equals(jxbVar7.text)) {
                            ti1Var.getMessagesController().I0().G(ti1Var.a, ti1Var.c, new xh1(ti1Var, b6));
                            break;
                        } else {
                            ti1Var.T.setLoading(false);
                            j41.b0(ti1Var).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar7.text)).j();
                            break;
                        }
                    } else {
                        int i14 = i + 1;
                        iArr[0] = i14;
                        if (i14 == iArr2[0]) {
                            ti1Var.finishFragment();
                            e eVar = ti1Var.p0;
                            if (eVar != null) {
                                if (eVar instanceof u92) {
                                    ((u92) eVar).A0();
                                }
                                os2.v(null, ti1Var.d ? 2131749140 : 2131752396, j41.b0(ti1Var.p0), R.raw.contact_check, 36);
                                ti1Var.p0 = null;
                            }
                            ti1Var.T.setLoading(false);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ej1 ej1Var = (ej1) obj5;
                String str19 = (String) obj3;
                jxb jxbVar8 = (jxb) obj4;
                TLObject tLObject7 = (TLObject) obj2;
                y1e y1eVar = (y1e) obj;
                ej1Var.a0 = 0;
                String str20 = ej1Var.b0;
                if (str20 != null && str20.equals(str19)) {
                    if (jxbVar8 == null) {
                        if (loa.d(flbVar, tLObject7)) {
                            ej1Var.Y.setText(rf6.a0("LinkAvailable", null, 2131748560, str19));
                            wf1 wf1Var7 = ej1Var.Y;
                            int i15 = ave.q6;
                            wf1Var7.setTag(Integer.valueOf(i15));
                            bwe.X(ej1Var.Y, i15, null);
                            ej1Var.d0 = true;
                            break;
                        }
                    } else if ("USERNAME_INVALID".equals(jxbVar8.text) && y1eVar.username.length() == 4) {
                        ej1Var.Y.setText(rf6.M0(2131743067, null));
                        bwe.X(ej1Var.Y, ave.j7, null);
                        ej1Var.d0 = false;
                        break;
                    }
                    if (jxbVar8 != null) {
                        if ("USERNAME_PURCHASE_AVAILABLE".equals(jxbVar8.text)) {
                            int length2 = y1eVar.username.length();
                            wf1 wf1Var8 = ej1Var.Y;
                            if (length2 == 4) {
                                wf1Var8.setText(rf6.M0(2131743066, null));
                            } else {
                                wf1Var8.setText(rf6.M0(2131743070, null));
                            }
                            bwe.X(ej1Var.Y, ave.z6, null);
                        } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(jxbVar8.text)) {
                            bwe.X(ej1Var.Y, ave.j7, null);
                            ej1Var.n0 = false;
                            ej1Var.r0();
                        }
                        ej1Var.d0 = false;
                    }
                    bwe.X(ej1Var.Y, ave.j7, null);
                    ej1Var.Y.setText(rf6.M0(2131748548, null));
                    ej1Var.d0 = false;
                }
                break;
            case 17:
                ((wu1) obj5).q9((View) obj4, (boolean[]) obj3, (o8) obj2, (View) obj);
                break;
            case 18:
                wu1 wu1Var = (wu1) obj5;
                boolean[] zArr4 = (boolean[]) obj4;
                boolean[] zArr5 = (boolean[]) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ImageView imageView3 = (ImageView) obj;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    long[] jArr = {-1};
                    wo1 wo1Var = new wo1(jArr, zArr5, imageView2, imageView3);
                    ade adeVar = new ade();
                    adeVar.msg_id = wu1Var.A5.j1();
                    adeVar.peer = wu1Var.getMessagesController().p1(wu1Var.A5.k.peer_id);
                    adeVar.transcription_id = wu1Var.A5.k.voiceTranscriptionId;
                    adeVar.good = zArr5[0];
                    wu1Var.getConnectionsManager().sendRequest(adeVar, new wo0(wu1Var, wo1Var, jArr, b2));
                    pm.i3(wo1Var, 150L);
                    break;
                }
                break;
            case 19:
                iu1 iu1Var = (iu1) obj5;
                bf[] bfVarArr = (bf[]) obj3;
                z77 z77Var = (z77) obj2;
                n1 n1Var = (n1) obj;
                wu1 wu1Var2 = iu1Var.a;
                if (((fac) obj4).suggested_post.schedule_date == 0) {
                    bfVarArr[0].setOnDismissListener(null);
                    sy0 sy0Var = (sy0) sk.Q(wu1Var2.getParentActivity(), 0L, new o11((Object) iu1Var, (Object) z77Var, (byte) 18), wu1Var2.getResourceProvider(), 1).b;
                    sy0Var.show();
                    sy0Var.setOnDismissListener(n1Var);
                    break;
                } else {
                    wu1Var2.getMessagesController().t(z77Var.k.id, 0, nth.n(z77Var.k.peer_id), null, false);
                    break;
                }
            case 20:
                c cVar = (c) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                fy1 fy1Var = (fy1) obj3;
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                float f = ChatActivityEnterView.s9;
                xo3 E0 = chatActivityEnterView.E0();
                by1 by1Var = new by1(cVar, frameLayout, b5);
                af2 af2Var = new af2((qwf) obj2, b2);
                ay1 ay1Var = new ay1((lwf) obj, frameLayout, b4);
                E0.l();
                Context context3 = E0.h;
                wue wueVar = E0.n;
                d05 d05Var = new d05(context3, fy1Var, wueVar, by1Var);
                int[] iArr3 = new int[2];
                fy1Var.getLocationInWindow(iArr3);
                d05Var.f0 = iArr3[1] > pm.q.y / 2;
                d05Var.d0 = true;
                d05Var.i(ws7.w3);
                d05Var.O = ave.q1(0.74f, ave.u0(ave.X5, wueVar));
                d05Var.n = pm.M(292.0f);
                int u0 = ave.u0(ave.A6, wueVar);
                ArrayList O = E0.O();
                int size = O.size();
                while (b6 < size) {
                    rn3 rn3Var = (rn3) O.get(b6);
                    d05Var.a(new wo3(E0.h, rn3Var, u0, E0.f.a.U, false), 44, new jf3(af2Var, rn3Var, (byte) 20));
                    b6++;
                }
                d05Var.setFocusableInTouchMode(true);
                d05Var.setOnKeyListener(new cy1(d05Var, (byte) 3));
                d05Var.U = ay1Var;
                frameLayout.addView(d05Var, new FrameLayout.LayoutParams(-1, -1));
                d05Var.requestFocus();
                d05Var.g();
                break;
            case 21:
                c cVar2 = (c) obj5;
                wwf wwfVar = (wwf) obj4;
                nwf nwfVar = (nwf) obj2;
                ywf ywfVar = (ywf) obj;
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                ij8 h6 = chatActivityEnterView2.H3.h6(wwfVar, (tm6) obj3);
                if (h6 == null) {
                    pm.F2(wwfVar);
                    break;
                } else {
                    int M02 = chatActivityEnterView2.M0(ave.y8);
                    ArrayList O2 = chatActivityEnterView2.E0().O();
                    int size2 = O2.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        Object obj6 = O2.get(i16);
                        i16++;
                        rn3 rn3Var2 = (rn3) obj6;
                        h6.e(new wo3(chatActivityEnterView2.getContext(), rn3Var2, M02, chatActivityEnterView2.U, false), 48, new ay1(nwfVar, rn3Var2, b6));
                    }
                    h6.M = new ay1(cVar2, wwfVar, b5);
                    chatActivityEnterView2.w1 = true;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView2.F2;
                    if (recordCircle != null) {
                        recordCircle.invalidate();
                    }
                    Objects.requireNonNull(ywfVar);
                    h6.N = new af2(ywfVar, b3);
                    int[] iArr4 = new int[2];
                    chatActivityEnterView2.getLocationInWindow(iArr4);
                    h6.I = iArr4[1];
                    h6.K = pm.M(316.0f);
                    h6.o();
                    break;
                }
            case 22:
                a();
                break;
            case 23:
                ((ce2) obj5).s0((jxb) obj4, (t0c) obj3, (TwoStepVerificationActivity) obj2, (j2e) obj);
                break;
            case 24:
                gf2 gf2Var = (gf2) obj5;
                ydd yddVar = (ydd) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                e17 e17Var = (e17) obj;
                ff2 ff2Var = gf2Var.f;
                ff2Var.e = yddVar.next_offset;
                ff2Var.a = yddVar.hash;
                ff2Var.b = System.currentTimeMillis();
                ArrayList arrayList4 = (ArrayList) ff2Var.d;
                if (arrayList4 == null) {
                    ff2Var.d = new ArrayList(arrayList2);
                } else {
                    arrayList4.addAll(arrayList2);
                }
                if (TextUtils.isEmpty(yddVar.next_offset)) {
                    ff2Var.c = true;
                }
                int size3 = arrayList2.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj7 = arrayList2.get(i17);
                    i17++;
                    e14 e14Var = (e14) obj7;
                    HashMap hashMap3 = gf2Var.e;
                    gwe gweVar = e14Var.c;
                    if (gweVar == null) {
                        str4 = null;
                    } else {
                        str4 = gweVar.b;
                        if (str4 == null) {
                            str4 = gweVar.a;
                        }
                    }
                    hashMap3.put(str4, e14Var);
                }
                int size4 = arrayList3.size();
                while (i2 < size4) {
                    Object obj8 = arrayList3.get(i2);
                    i2++;
                    ftb ftbVar = (ftb) obj8;
                    gf2Var.r(nth.n(ftbVar.gift.theme_peer), ftbVar.gift.slug);
                }
                e17Var.onComplete(null);
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                ((jl3) obj5).x4((TLObject) obj3, (t8d) obj2, (elb) obj, (jxb) obj4);
                break;
            case 28:
                d();
                break;
            default:
                ia4 ia4Var = (ia4) obj5;
                TLObject tLObject8 = (TLObject) obj4;
                jae jaeVar = (jae) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                HashMap hashMap4 = (HashMap) obj;
                ArrayList arrayList6 = new ArrayList();
                if (tLObject8 instanceof Vector) {
                    ArrayList arrayList7 = ((Vector) tLObject8).objects;
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        if (arrayList7.get(i18) instanceof uxb) {
                            arrayList6.add((uxb) arrayList7.get(i18));
                        }
                    }
                }
                HashMap hashMap5 = new HashMap();
                for (int i19 = 0; i19 < Math.min(jaeVar.msg_id.size(), arrayList6.size()); i19++) {
                    Integer num = jaeVar.msg_id.get(i19);
                    num.getClass();
                    hashMap5.put(num, (uxb) arrayList6.get(i19));
                }
                int i20 = 0;
                for (int i21 = 0; i21 < jaeVar.msg_id.size(); i21++) {
                    ha4 ha4Var = (ha4) arrayList5.get(i21);
                    Integer num2 = jaeVar.msg_id.get(i21);
                    num2.getClass();
                    uxb uxbVar = (uxb) hashMap5.get(num2);
                    yjf yjfVar3 = (yjf) hashMap4.get(ha4Var);
                    if (uxbVar != null && !uxbVar.need_check && yjfVar3 != null) {
                        yjfVar3.a(uxbVar);
                        i20++;
                        ia4Var.d.remove(ha4Var);
                    }
                }
                if (i20 > 0) {
                    ws7.f(ia4Var.a).k(ws7.H3, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vd7(ss7 ss7Var, Object obj, Object obj2, Object obj3, jxb jxbVar, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = jxbVar;
    }

    public /* synthetic */ vd7(jxb jxbVar, yjf yjfVar, TLObject tLObject, gg7 gg7Var, yjf yjfVar2, byte b) {
        this.a = b;
        this.c = jxbVar;
        this.d = yjfVar;
        this.e = tLObject;
        this.b = gg7Var;
        this.f = yjfVar2;
    }

    public /* synthetic */ vd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ vd7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public /* synthetic */ vd7(TLObject tLObject, gg7 gg7Var, qv0 qv0Var, ho0 ho0Var, jxb jxbVar) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = gg7Var;
        this.e = qv0Var;
        this.f = ho0Var;
        this.c = jxbVar;
    }

    public /* synthetic */ vd7(e eVar, String str, jxb jxbVar, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = jxbVar;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
