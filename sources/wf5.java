// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class wf5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public sf5 g;
    public boolean h;

    public wf5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc((byte) 0), new k25((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return on6.M0(2131742405, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
    /* JADX WARN: Type inference failed for: r2v28, types: [r18, xe5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dy7 D(Context context, final int i, final rf5 rf5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final f6c f6cVar, final kf5 kf5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        hcd hcdVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : rf5Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = nk4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M = m7c.M(i3);
        l.setBackground(c0);
        m7c.j(l, c0, null, M, f6cVar);
        int i4 = j6c.A6;
        m7c.s(l, i4, f6cVar, PorterDuff.Mode.SRC_IN);
        nkf.a(l);
        frameLayout.addView(l, zdf.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(38.0f));
        if (z2) {
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.q(tL_urlAuthResultRequest.bot);
            xf0Var.g(tL_urlAuthResultRequest.bot, ld0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                xf0Var.q(qy5.p(vid.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(xf0Var, zdf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                k.addView(frameLayout, zdf.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(cm.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(on6.V(null, null, 2131742676, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(on6.M0(2131742675, null));
                    }
                } else {
                    textView2.setText(on6.V(null, null, 2131742676, muc.r(tL_urlAuthResultRequest.bot)));
                }
                m7c.X(textView2, i4, f6cVar);
                k.addView(textView2, zdf.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : cm.K0(rf5Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    k.addView(g(context, K0, f6cVar), zdf.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(rf5Var)) {
                        M0 = on6.M0(2131742679, null);
                        textView3.setText(M0);
                        m7c.X(textView3, i4, f6cVar);
                        k.addView(textView3, zdf.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        k.addView(frameLayout2, zdf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        hcdVar = new hcd(context, R.drawable.wallet_card_qr, 46);
                        hcdVar.l(D);
                        isAttachedToWindow = hcdVar.isAttachedToWindow();
                        i2 = v18.e4;
                        if (isAttachedToWindow || (cVar = hcdVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = hcdVar.d0;
                            if (i5 != i || cVar != D) {
                                v18.f(i5).n(hcdVar, i2);
                            }
                        }
                        hcdVar.d0 = i;
                        hcdVar.e0 = D;
                        if (hcdVar.isAttachedToWindow() && hcdVar.e0 != null) {
                            v18.f(i).b(hcdVar, i2);
                        }
                        frameLayout2.addView(hcdVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        le9.q(textView4, 17, null, 2131742678);
                        m7c.X(textView4, j6c.t6, f6cVar);
                        k.addView(textView4, zdf.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                        k.addView(linearLayout, zdf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final f71 f71Var = new f71(f6cVar, context, true);
                        f71Var.setRoundRadius(24);
                        f71Var.e();
                        f71Var.setText(on6.M0(2131742696, null));
                        linearLayout.addView(f71Var, zdf.m(1.0f, 0, 44, 0, 6, 0));
                        final f71 f = cyb.f(24, f6cVar, context, true);
                        f.setText(on6.M0(2131742680, null));
                        linearLayout.addView(f, zdf.m(1.0f, 0, 44, 6, 0, 0));
                        final dy7 dy7Var = new dy7(context, k, f6cVar);
                        dy7Var.A0 = new pf5(f);
                        final boolean z3 = z;
                        final o27 o27Var = new o27(z3, f, D, tonconnectsession, rf5Var, textView2, xf0Var, textView);
                        final ?? r2 = new r18() { // from class: xe5
                            @Override // r18
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            rf5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                o27Var.run();
                            }
                        };
                        v18.f(i).a(r2, i2);
                        o27Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        dy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ye5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                v18.f(i).n(r2, v18.e4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    kf5Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        dy7Var.show();
                        l.setOnClickListener(new ze5(dy7Var, (byte) 0));
                        f71Var.setOnClickListener(new tj3(f, dy7Var, (byte) 24));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        f.setOnClickListener(new View.OnClickListener() { // from class: af5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                wf5 wf5Var = cVar2.g;
                                f71 f71Var2 = f71.this;
                                if (f71Var2.U) {
                                    return;
                                }
                                f71Var2.setLoading(true);
                                f71 f71Var3 = f71Var;
                                byte b = 0;
                                f71Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                kf5 kf5Var2 = new kf5(f71Var2, f71Var3, imageView, dy7Var, f6cVar, o27Var, (byte) 0);
                                if (!z3) {
                                    wf5Var.getClass();
                                    cm.f3(new dn4((Object) wf5Var, (Object) rf5Var, (Object) kf5Var2, (byte) 16));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                ai2 ai2Var = new ai2((Object) inputtonconnectoauthsessionArr4, (Object) kf5Var2, (byte) 21);
                                wf5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    ai2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = y40.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    wf5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new ve5(wf5Var, (Object) ai2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    ai2Var.a(null, wf5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return dy7Var;
                    }
                }
                M0 = on6.M0(2131742677, null);
                textView3.setText(M0);
                m7c.X(textView3, i4, f6cVar);
                k.addView(textView3, zdf.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                k.addView(frameLayout22, zdf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                hcdVar = new hcd(context, R.drawable.wallet_card_qr, 46);
                hcdVar.l(D);
                isAttachedToWindow = hcdVar.isAttachedToWindow();
                i2 = v18.e4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                hcdVar.d0 = i;
                hcdVar.e0 = D;
                if (hcdVar.isAttachedToWindow()) {
                    v18.f(i).b(hcdVar, i2);
                }
                frameLayout22.addView(hcdVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                le9.q(textView42, 17, null, 2131742678);
                m7c.X(textView42, j6c.t6, f6cVar);
                k.addView(textView42, zdf.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                k.addView(linearLayout2, zdf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final f71 f71Var2 = new f71(f6cVar, context, true);
                f71Var2.setRoundRadius(24);
                f71Var2.e();
                f71Var2.setText(on6.M0(2131742696, null));
                linearLayout2.addView(f71Var2, zdf.m(1.0f, 0, 44, 0, 6, 0));
                final f71 f2 = cyb.f(24, f6cVar, context, true);
                f2.setText(on6.M0(2131742680, null));
                linearLayout2.addView(f2, zdf.m(1.0f, 0, 44, 6, 0, 0));
                final dy7 dy7Var2 = new dy7(context, k, f6cVar);
                dy7Var2.A0 = new pf5(f2);
                final boolean z32 = z;
                final o27 o27Var2 = new o27(z32, f2, D, tonconnectsession, rf5Var, textView2, xf0Var, textView);
                final xe5 r22 = new r18() { // from class: xe5
                    @Override // r18
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    rf5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        o27Var2.run();
                    }
                };
                v18.f(i).a(r22, i2);
                o27Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                dy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ye5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        v18.f(i).n(r22, v18.e4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            kf5Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                dy7Var2.show();
                l.setOnClickListener(new ze5(dy7Var2, (byte) 0));
                f71Var2.setOnClickListener(new tj3(f2, dy7Var2, (byte) 24));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                f2.setOnClickListener(new View.OnClickListener() { // from class: af5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        wf5 wf5Var = cVar2.g;
                        f71 f71Var22 = f71.this;
                        if (f71Var22.U) {
                            return;
                        }
                        f71Var22.setLoading(true);
                        f71 f71Var3 = f71Var2;
                        byte b = 0;
                        f71Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        kf5 kf5Var2 = new kf5(f71Var22, f71Var3, imageView, dy7Var2, f6cVar, o27Var2, (byte) 0);
                        if (!z32) {
                            wf5Var.getClass();
                            cm.f3(new dn4((Object) wf5Var, (Object) rf5Var, (Object) kf5Var2, (byte) 16));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        ai2 ai2Var = new ai2((Object) inputtonconnectoauthsessionArr42, (Object) kf5Var2, (byte) 21);
                        wf5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            ai2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = y40.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            wf5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new ve5(wf5Var, (Object) ai2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            ai2Var.a(null, wf5.h("prepare OAuth request", e));
                        }
                    }
                });
                return dy7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(xf0Var, zdf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        k.addView(frameLayout, zdf.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(cm.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        m7c.X(textView22, i4, f6cVar);
        k.addView(textView22, zdf.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = on6.M0(2131742677, null);
        textView32.setText(M0);
        m7c.X(textView32, i4, f6cVar);
        k.addView(textView32, zdf.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        k.addView(frameLayout222, zdf.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        hcdVar = new hcd(context, R.drawable.wallet_card_qr, 46);
        hcdVar.l(D);
        isAttachedToWindow = hcdVar.isAttachedToWindow();
        i2 = v18.e4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        hcdVar.d0 = i;
        hcdVar.e0 = D;
        if (hcdVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(hcdVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        le9.q(textView422, 17, null, 2131742678);
        m7c.X(textView422, j6c.t6, f6cVar);
        k.addView(textView422, zdf.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        k.addView(linearLayout22, zdf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final f71 f71Var22 = new f71(f6cVar, context, true);
        f71Var22.setRoundRadius(24);
        f71Var22.e();
        f71Var22.setText(on6.M0(2131742696, null));
        linearLayout22.addView(f71Var22, zdf.m(1.0f, 0, 44, 0, 6, 0));
        final f71 f22 = cyb.f(24, f6cVar, context, true);
        f22.setText(on6.M0(2131742680, null));
        linearLayout22.addView(f22, zdf.m(1.0f, 0, 44, 6, 0, 0));
        final dy7 dy7Var22 = new dy7(context, k, f6cVar);
        dy7Var22.A0 = new pf5(f22);
        final boolean z322 = z;
        final o27 o27Var22 = new o27(z322, f22, D, tonconnectsession, rf5Var, textView22, xf0Var, textView);
        final xe5 r222 = new r18() { // from class: xe5
            @Override // r18
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            rf5Var.e = tonconnectsession2;
                        }
                    }
                }
                o27Var22.run();
            }
        };
        v18.f(i).a(r222, i2);
        o27Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        dy7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ye5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                v18.f(i).n(r222, v18.e4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    kf5Var.a(inputtonconnectoauthsession);
                }
            }
        });
        dy7Var22.show();
        l.setOnClickListener(new ze5(dy7Var22, (byte) 0));
        f71Var22.setOnClickListener(new tj3(f22, dy7Var22, (byte) 24));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        f22.setOnClickListener(new View.OnClickListener() { // from class: af5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                wf5 wf5Var = cVar2.g;
                f71 f71Var222 = f71.this;
                if (f71Var222.U) {
                    return;
                }
                f71Var222.setLoading(true);
                f71 f71Var3 = f71Var22;
                byte b = 0;
                f71Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                kf5 kf5Var2 = new kf5(f71Var222, f71Var3, imageView, dy7Var22, f6cVar, o27Var22, (byte) 0);
                if (!z322) {
                    wf5Var.getClass();
                    cm.f3(new dn4((Object) wf5Var, (Object) rf5Var, (Object) kf5Var2, (byte) 16));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                ai2 ai2Var = new ai2((Object) inputtonconnectoauthsessionArr422, (Object) kf5Var2, (byte) 21);
                wf5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    ai2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = y40.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    wf5Var.f.sendRequestTyped(tonconnectcreatesession, new tc(b), new ve5(wf5Var, (Object) ai2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    ai2Var.a(null, wf5.h("prepare OAuth request", e));
                }
            }
        });
        return dy7Var22;
    }

    public static LinearLayout F(Context context, String str, f6c f6cVar) {
        LinearLayout k = le9.k(context, 1);
        int M = cm.M(16.0f);
        int i = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        k.setBackground(Y);
        m7c.j(k, Y, M2, null, f6cVar);
        qq5 qq5Var = new qq5(context, f6cVar);
        qq5Var.setText(str);
        k.addView(qq5Var, zdf.o(-1, -2));
        return k;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    nn6.k("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    nn6.k("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                nn6.k("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            nn6.k("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            nn6.k("Wrong signer");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if (r0.longValue() <= 4294967295L) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I(JSONObject jSONObject, String str, int i) {
        H(str, jSONObject);
        if (jSONObject.has("valid_until")) {
            Object obj = jSONObject.get("valid_until");
            if (obj instanceof Number) {
                Number number = (Number) obj;
                if (number.doubleValue() == number.longValue()) {
                    if (number.longValue() > i) {
                    }
                }
            }
            nn6.k("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            nn6.k("Structured transactions are not supported");
            return;
        }
        long optLong = jSONObject.optLong("valid_until", 0L);
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() == 0 || jSONArray.length() > 255 || optLong < 0) {
            throw new JSONException("Invalid transaction");
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j = 0;
        while (i2 < jSONArray.length()) {
            uf5 uf5Var = new uf5(jSONArray.getJSONObject(i2));
            long j2 = uf5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(uf5Var);
            i2++;
            j = j3;
        }
        DesugarCollections.unmodifiableList(arrayList);
    }

    public static SpannableStringBuilder a(long j) {
        String s = c.s(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s);
        int indexOf = s.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        mq2 mq2Var = new mq2(R.drawable.wallet_gram_small, 2);
        mq2Var.d = false;
        mq2Var.c(cm.M(16.0f));
        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, f6c f6cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cm.M(12.0f), cm.M(5.0f), cm.M(12.0f), cm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        linearLayout.addView(imageView, zdf.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 16.0f);
        int i = j6c.A6;
        m7c.X(textView, i, f6cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = zdf.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            m7c.X(textView2, j6c.t6, f6cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, zdf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            sf7 sf7Var = new sf7(0, false, false, null);
            sf7Var.x = false;
            sf7Var.w = Integer.valueOf(j6c.u0(j6c.Sl, f6cVar));
            textView3.setBackground(sf7Var);
            textView3.setPadding(cm.M(19.0f), cm.M(9.0f), cm.M(15.0f), cm.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            m7c.X(textView3, i, f6cVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, zdf.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, zdf.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(cm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = j6c.dk;
            }
            m7c.X(textView4, i, f6cVar);
            linearLayout.addView(textView4, zdf.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            nn6.k("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            nn6.k("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        try {
            String string = jSONObject.getString("method");
            JSONArray jSONArray = jSONObject.getJSONArray("params");
            if ("disconnect".equals(string)) {
                if (jSONArray.length() != 0) {
                    throw new IllegalArgumentException("Disconnect takes no parameters");
                }
            } else if ("sendTransaction".equals(string) || "signMessage".equals(string)) {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON transaction parameter");
                }
                JSONObject jSONObject2 = new JSONObject(jSONArray.getString(0));
                I(jSONObject2, str, i);
                jSONObject.put("transaction", jSONObject2);
            } else if (!"signData".equals(string)) {
                jSONObject.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject jSONObject3 = new JSONObject(jSONArray.getString(0));
                G(str, jSONObject3);
                jSONObject.put("data", jSONObject3);
            }
        } catch (Exception e) {
            jSONObject.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
            jSONObject.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return jSONObject;
    }

    public static TextView g(Context context, String str, f6c f6cVar) {
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 14.0f);
        m7c.X(textView, j6c.xi, f6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        pj4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new mq2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) on6.M0(2131749218, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = wz8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            pj4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        nn6.k("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, f6c f6cVar, uh6 uh6Var) {
        c D = c.D(i);
        wf5 wf5Var = D.g;
        bf5 bf5Var = new bf5(context, i, D, f6cVar, uh6Var);
        if (wf5Var.h || wf5Var.g != null) {
            bf5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = ep7.s1(wf5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            wf5Var.h = true;
            wf5Var.b.E0(new zj7((Object) wf5Var, j, (Object) bf5Var, i2, (byte) 6));
            return;
        }
        wf5Var.h = true;
        cd5 cd5Var = new cd5(wf5Var, bf5Var, (byte) 4);
        try {
            wf5Var.E(j, i2, new JSONObject(string), cd5Var);
        } catch (Exception e) {
            cd5Var.a(h("restore response", e));
        }
    }

    public static tf5 r(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            nn6.k("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(pd5Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        nn6.k("Manifest domain does not match the connection request");
        return null;
    }

    public static tf5 s(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        pd5 pd5Var2 = pd5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            nn6.k("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", tonconnectchallenge != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            TL_wallet.walletOwnershipProof walletownershipproof = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    nn6.k("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(pd5Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new tf5(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    nn6.k("Invalid connect event ID");
                    return null;
                }
                JSONArray jSONArray3 = new JSONArray();
                int i4 = 0;
                while (i4 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i4);
                    String string = jSONObject3.getString("name");
                    if (str9.equals(string)) {
                        jSONArray3.put(jSONObject2.getJSONObject(str7));
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                    } else if (str8.equals(string)) {
                        String string2 = jSONObject3.getString("payload");
                        str4 = str9;
                        i2 = i4;
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(pd5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        TL_wallet.walletOwnershipProof walletownershipproof2 = new TL_wallet.walletOwnershipProof();
                        walletownershipproof2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        walletownershipproof2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        walletownershipproof = walletownershipproof2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    pd5Var2 = pd5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", g31.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", v18.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", v18.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                tf5 tf5Var = new tf5(jSONObject6);
                tf5Var.d = walletownershipproof;
                return tf5Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                nn6.k("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                nn6.k("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    nn6.k("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static tf5 t(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            nn6.k("Invalid disconnect session or event ID");
            return null;
        }
        return new tf5(WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, f6c f6cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(rf5 rf5Var) {
        if (rf5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(rf5Var.a).getJSONArray("items");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if ("ton_proof".equals(jSONArray.getJSONObject(i).optString("name"))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                h("read proof request", e);
            }
        }
        return false;
    }

    public static String x(String str, JSONObject jSONObject) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        nn6.k(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = wz8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : cyb.h(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        pj4.d(p.toString());
        return str2;
    }

    public final boolean A(sf5 sf5Var) {
        if (sf5Var.q) {
            return false;
        }
        String str = sf5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(sf5Var.g, cVar.E());
    }

    public final void B(sf5 sf5Var, pd5 pd5Var, yvc yvcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(sf5Var);
            int i = sf5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
            if (A && !i(sf5Var)) {
                String string = ep7.s1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(pd5Var, sf5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new kw0((Object) this, (Object) sf5Var, (Object) pd5Var, (Object) yvcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new so1(this, yvcVar, sf5Var, pd5Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    yvcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(sf5Var, pd5Var, null, 0, "Wallet unavailable or request expired", yvcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, yvc yvcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new tc((byte) 0), new ih(this, yvcVar, jSONObject, j, i));
    }

    public final boolean c(rf5 rf5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = rf5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(rf5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = rf5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(rf5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, yvc yvcVar) {
        long j2 = i;
        ep7.s1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        sf5 sf5Var = this.g;
        if (sf5Var != null && sf5Var.a.id == j && sf5Var.b == i) {
            sf5Var.n = true;
        }
        yvcVar.a(null);
    }

    public final void e(sf5 sf5Var, boolean z, yvc yvcVar) {
        boolean z2 = sf5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
        if (z2) {
            return;
        }
        if (sf5Var.n || i(sf5Var) || !A(sf5Var) || !(z || sf5Var.l >= 0 || "disconnect".equals(sf5Var.e) || sf5Var.p)) {
            yvcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        sf5Var.m = true;
        sd sdVar = new sd(this, sf5Var, yvcVar, (byte) 24);
        String string = ep7.s1(this.a).d4.getString(k(tonconnectsession.id, sf5Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new ad5(this, sdVar, sf5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, sf5Var.b, new JSONObject(string), sdVar);
            } catch (Exception e) {
                e = e;
                sdVar = sdVar;
                sdVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(sf5 sf5Var) {
        long currentTime = this.f.getCurrentTime();
        if (sf5Var.c <= currentTime) {
            return true;
        }
        vf5 vf5Var = sf5Var.f;
        if (vf5Var == null) {
            return false;
        }
        long j = vf5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, j92 j92Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new we5(tonconnectsession, (byte) 1));
                this.b.W();
            }
            j92Var.a(str);
        }
    }

    public final void o(int i, long j) {
        sf5 sf5Var = this.g;
        if (sf5Var == null || sf5Var.a.id != j || sf5Var.b != i || sf5Var.m) {
            return;
        }
        sf5Var.n = true;
        Runnable runnable = sf5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        we5 we5Var = new we5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, we5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        sf5 sf5Var = this.g;
        if (sf5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = sf5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                sf5Var.q = true;
                o(sf5Var.b, tonconnectsession.id);
            }
        }
        v18.f(this.a).k(v18.e4, this.b, tonconnectsession);
    }

    public final void u(sf5 sf5Var) {
        sf5Var.r = null;
        if (sf5Var.m || this.g != sf5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(sf5 sf5Var, pd5 pd5Var, Object obj, int i, String str, yvc yvcVar) {
        Utilities.e.b(new ru((Object) this, (Object) sf5Var, i, obj, (Object) str, (Object) pd5Var, (Object) yvcVar, (byte) 6));
    }
}
