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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class x55 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public t55 g;
    public boolean h;

    public x55(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new hc((byte) 0), new vu4((Object) this, (byte) 7));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return sc6.M0(2131742595, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [ap7, z45] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static um7 D(Context context, final int i, final s55 s55Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final kqb kqbVar, final l55 l55Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        auc aucVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c C = c.C(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : s55Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = me4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M = nrb.M(i3);
        k.setBackground(f0);
        nrb.j(k, f0, null, M, kqbVar);
        int i4 = pqb.G6;
        nrb.s(k, i4, kqbVar, PorterDuff.Mode.SRC_IN);
        g1f.a(k);
        frameLayout.addView(k, que.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(38.0f));
        if (z2) {
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.q(tL_urlAuthResultRequest.bot);
            de0Var.g(tL_urlAuthResultRequest.bot, rb0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                de0Var.q(io5.p(g0d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(de0Var, que.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, que.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(gl.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(sc6.V(null, null, 2131742803, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(sc6.M0(2131742802, null));
                    }
                } else {
                    textView2.setText(sc6.V(null, null, 2131742803, cec.r(tL_urlAuthResultRequest.bot)));
                }
                nrb.X(textView2, i4, kqbVar);
                j.addView(textView2, que.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : gl.K0(s55Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    j.addView(g(context, K0, kqbVar), que.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    C.g.getClass();
                    if (!w(s55Var)) {
                        M0 = sc6.M0(2131742806, null);
                        textView3.setText(M0);
                        nrb.X(textView3, i4, kqbVar);
                        j.addView(textView3, que.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, que.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        aucVar = new auc(context, R.drawable.wallet_card_qr, 46);
                        aucVar.l(C);
                        isAttachedToWindow = aucVar.isAttachedToWindow();
                        i2 = ep7.d4;
                        if (isAttachedToWindow || (cVar = aucVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = aucVar.W;
                            if (i5 != i || cVar != C) {
                                ep7.f(i5).n(aucVar, i2);
                            }
                        }
                        aucVar.W = i;
                        aucVar.a0 = C;
                        if (aucVar.isAttachedToWindow() && aucVar.a0 != null) {
                            ep7.f(i).b(aucVar, i2);
                        }
                        frameLayout2.addView(aucVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        ck9.q(textView4, 17, null, 2131742805);
                        nrb.X(textView4, pqb.z6, kqbVar);
                        j.addView(textView4, que.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                        j.addView(linearLayout, que.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final d51 d51Var = new d51(kqbVar, context, true);
                        d51Var.setRoundRadius(24);
                        d51Var.e();
                        d51Var.setText(sc6.M0(2131742822, null));
                        linearLayout.addView(d51Var, que.m(1.0f, 0, 44, 0, 6, 0));
                        final d51 i6 = mqb.i(24, kqbVar, context, true);
                        i6.setText(sc6.M0(2131742807, null));
                        linearLayout.addView(i6, que.m(1.0f, 0, 44, 6, 0, 0));
                        final um7 um7Var = new um7(context, j, kqbVar);
                        um7Var.z0 = new q55(i6);
                        final boolean z3 = z;
                        final rr6 rr6Var = new rr6(z3, i6, C, tonconnectsession, s55Var, textView2, de0Var, textView);
                        final ?? r2 = new ap7() { // from class: z45
                            @Override // ap7
                            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            s55Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                rr6Var.run();
                            }
                        };
                        ep7.f(i).a(r2, i2);
                        rr6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        um7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a55
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                ep7.f(i).n(r2, ep7.d4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    l55Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        um7Var.show();
                        k.setOnClickListener(new b55(um7Var, (byte) 0));
                        d51Var.setOnClickListener(new se3(i6, um7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i6.setOnClickListener(new View.OnClickListener() { // from class: c55
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = C;
                                x55 x55Var = cVar2.g;
                                d51 d51Var2 = d51.this;
                                if (d51Var2.R) {
                                    return;
                                }
                                d51Var2.setLoading(true);
                                d51 d51Var3 = d51Var;
                                d51Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                l55 l55Var2 = new l55(d51Var2, d51Var3, imageView, um7Var, kqbVar, rr6Var, (byte) 0);
                                if (!z3) {
                                    x55Var.getClass();
                                    gl.d3(new of4((Object) x55Var, (Object) s55Var, (Object) l55Var2, (byte) 19));
                                    return;
                                }
                                String x = cVar2.x();
                                byte[] D = cVar2.D();
                                byte[] bArr = D == null ? null : (byte[]) D.clone();
                                ze2 ze2Var = new ze2((Object) inputtonconnectoauthsessionArr4, (Object) l55Var2, (byte) 22);
                                x55Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                                    ze2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    x55Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x45(x55Var, (Object) ze2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    ze2Var.a(null, x55.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return um7Var;
                    }
                }
                M0 = sc6.M0(2131742804, null);
                textView3.setText(M0);
                nrb.X(textView3, i4, kqbVar);
                j.addView(textView3, que.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, que.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                aucVar = new auc(context, R.drawable.wallet_card_qr, 46);
                aucVar.l(C);
                isAttachedToWindow = aucVar.isAttachedToWindow();
                i2 = ep7.d4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                aucVar.W = i;
                aucVar.a0 = C;
                if (aucVar.isAttachedToWindow()) {
                    ep7.f(i).b(aucVar, i2);
                }
                frameLayout22.addView(aucVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                ck9.q(textView42, 17, null, 2131742805);
                nrb.X(textView42, pqb.z6, kqbVar);
                j.addView(textView42, que.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                j.addView(linearLayout2, que.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final d51 d51Var2 = new d51(kqbVar, context, true);
                d51Var2.setRoundRadius(24);
                d51Var2.e();
                d51Var2.setText(sc6.M0(2131742822, null));
                linearLayout2.addView(d51Var2, que.m(1.0f, 0, 44, 0, 6, 0));
                final d51 i62 = mqb.i(24, kqbVar, context, true);
                i62.setText(sc6.M0(2131742807, null));
                linearLayout2.addView(i62, que.m(1.0f, 0, 44, 6, 0, 0));
                final um7 um7Var2 = new um7(context, j, kqbVar);
                um7Var2.z0 = new q55(i62);
                final boolean z32 = z;
                final rr6 rr6Var2 = new rr6(z32, i62, C, tonconnectsession, s55Var, textView2, de0Var, textView);
                final z45 r22 = new ap7() { // from class: z45
                    @Override // ap7
                    public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    s55Var.e = tonconnectsession2;
                                }
                            }
                        }
                        rr6Var2.run();
                    }
                };
                ep7.f(i).a(r22, i2);
                rr6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                um7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a55
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        ep7.f(i).n(r22, ep7.d4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            l55Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                um7Var2.show();
                k.setOnClickListener(new b55(um7Var2, (byte) 0));
                d51Var2.setOnClickListener(new se3(i62, um7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i62.setOnClickListener(new View.OnClickListener() { // from class: c55
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = C;
                        x55 x55Var = cVar2.g;
                        d51 d51Var22 = d51.this;
                        if (d51Var22.R) {
                            return;
                        }
                        d51Var22.setLoading(true);
                        d51 d51Var3 = d51Var2;
                        d51Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        l55 l55Var2 = new l55(d51Var22, d51Var3, imageView, um7Var2, kqbVar, rr6Var2, (byte) 0);
                        if (!z32) {
                            x55Var.getClass();
                            gl.d3(new of4((Object) x55Var, (Object) s55Var, (Object) l55Var2, (byte) 19));
                            return;
                        }
                        String x = cVar2.x();
                        byte[] D = cVar2.D();
                        byte[] bArr = D == null ? null : (byte[]) D.clone();
                        ze2 ze2Var = new ze2((Object) inputtonconnectoauthsessionArr42, (Object) l55Var2, (byte) 22);
                        x55Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                            ze2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            x55Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x45(x55Var, (Object) ze2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            ze2Var.a(null, x55.h("prepare OAuth request", e));
                        }
                    }
                });
                return um7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(de0Var, que.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, que.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(gl.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        nrb.X(textView22, i4, kqbVar);
        j.addView(textView22, que.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = sc6.M0(2131742804, null);
        textView32.setText(M0);
        nrb.X(textView32, i4, kqbVar);
        j.addView(textView32, que.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, que.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        aucVar = new auc(context, R.drawable.wallet_card_qr, 46);
        aucVar.l(C);
        isAttachedToWindow = aucVar.isAttachedToWindow();
        i2 = ep7.d4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        aucVar.W = i;
        aucVar.a0 = C;
        if (aucVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(aucVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        ck9.q(textView422, 17, null, 2131742805);
        nrb.X(textView422, pqb.z6, kqbVar);
        j.addView(textView422, que.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        j.addView(linearLayout22, que.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final d51 d51Var22 = new d51(kqbVar, context, true);
        d51Var22.setRoundRadius(24);
        d51Var22.e();
        d51Var22.setText(sc6.M0(2131742822, null));
        linearLayout22.addView(d51Var22, que.m(1.0f, 0, 44, 0, 6, 0));
        final d51 i622 = mqb.i(24, kqbVar, context, true);
        i622.setText(sc6.M0(2131742807, null));
        linearLayout22.addView(i622, que.m(1.0f, 0, 44, 6, 0, 0));
        final um7 um7Var22 = new um7(context, j, kqbVar);
        um7Var22.z0 = new q55(i622);
        final boolean z322 = z;
        final rr6 rr6Var22 = new rr6(z322, i622, C, tonconnectsession, s55Var, textView22, de0Var, textView);
        final z45 r222 = new ap7() { // from class: z45
            @Override // ap7
            public final void didReceivedNotification(int i7, int i8, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            s55Var.e = tonconnectsession2;
                        }
                    }
                }
                rr6Var22.run();
            }
        };
        ep7.f(i).a(r222, i2);
        rr6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        um7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a55
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                ep7.f(i).n(r222, ep7.d4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    l55Var.a(inputtonconnectoauthsession);
                }
            }
        });
        um7Var22.show();
        k.setOnClickListener(new b55(um7Var22, (byte) 0));
        d51Var22.setOnClickListener(new se3(i622, um7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i622.setOnClickListener(new View.OnClickListener() { // from class: c55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = C;
                x55 x55Var = cVar2.g;
                d51 d51Var222 = d51.this;
                if (d51Var222.R) {
                    return;
                }
                d51Var222.setLoading(true);
                d51 d51Var3 = d51Var22;
                d51Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                l55 l55Var2 = new l55(d51Var222, d51Var3, imageView, um7Var22, kqbVar, rr6Var22, (byte) 0);
                if (!z322) {
                    x55Var.getClass();
                    gl.d3(new of4((Object) x55Var, (Object) s55Var, (Object) l55Var2, (byte) 19));
                    return;
                }
                String x = cVar2.x();
                byte[] D = cVar2.D();
                byte[] bArr = D == null ? null : (byte[]) D.clone();
                ze2 ze2Var = new ze2((Object) inputtonconnectoauthsessionArr422, (Object) l55Var2, (byte) 22);
                x55Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || x == null || bArr == null) {
                    ze2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = b00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    x55Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x45(x55Var, (Object) ze2Var, (TLObject) tL_urlAuthResultRequest2, x, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    ze2Var.a(null, x55.h("prepare OAuth request", e));
                }
            }
        });
        return um7Var22;
    }

    public static LinearLayout F(Context context, String str, kqb kqbVar) {
        LinearLayout j = ck9.j(context, 1);
        int M = gl.M(16.0f);
        int i = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        j.setBackground(b0);
        nrb.j(j, b0, M2, null, kqbVar);
        kg5 kg5Var = new kg5(context, kqbVar);
        kg5Var.setText(str);
        j.addView(kg5Var, que.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    kr5.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    kr5.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                kr5.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            kr5.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            kr5.i("Wrong signer");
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
            kr5.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            kr5.i("Structured transactions are not supported");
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
            v55 v55Var = new v55(jSONArray.getJSONObject(i2));
            long j2 = v55Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(v55Var);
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
        fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
        fn2Var.d = false;
        fn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, kqb kqbVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(gl.M(12.0f), gl.M(5.0f), gl.M(12.0f), gl.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        linearLayout.addView(imageView, que.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        km8.v(textView, 1, 16.0f);
        int i = pqb.G6;
        nrb.X(textView, i, kqbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = que.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            nrb.X(textView2, pqb.z6, kqbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, que.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            y47 y47Var = new y47(0, false, false, null);
            y47Var.x = false;
            y47Var.w = Integer.valueOf(pqb.v0(pqb.am, kqbVar));
            textView3.setBackground(y47Var);
            textView3.setPadding(gl.M(19.0f), gl.M(9.0f), gl.M(15.0f), gl.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            nrb.X(textView3, i, kqbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, que.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, que.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(gl.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = pqb.lk;
            }
            nrb.X(textView4, i, kqbVar);
            linearLayout.addView(textView4, que.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            kr5.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(z35Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            kr5.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, kqb kqbVar) {
        TextView textView = new TextView(context);
        km8.v(textView, 1, 14.0f);
        nrb.X(textView, pqb.Fi, kqbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        yc4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new fn2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = km8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            yc4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        kr5.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, kqb kqbVar, z66 z66Var) {
        c C = c.C(i);
        x55 x55Var = C.g;
        d55 d55Var = new d55(context, i, C, kqbVar, z66Var);
        if (x55Var.h || x55Var.g != null) {
            d55Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = ce7.s1(x55Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            x55Var.h = true;
            x55Var.b.A0(new y87((Object) x55Var, j, (Object) d55Var, i2, (byte) 6));
            return;
        }
        x55Var.h = true;
        s45 s45Var = new s45(x55Var, d55Var, (byte) 2);
        try {
            x55Var.E(j, i2, new JSONObject(string), s45Var);
        } catch (Exception e) {
            s45Var.a(h("restore response", e));
        }
    }

    public static u55 r(z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            kr5.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(z35Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        kr5.i("Manifest domain does not match the connection request");
        return null;
    }

    public static u55 s(z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        z35 z35Var2 = z35Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            kr5.i("Empty connect request");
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
                    kr5.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(z35Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new u55(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    kr5.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(z35Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    z35Var2 = z35Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", g11.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", ep7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", ep7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(z35Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                u55 u55Var = new u55(jSONObject6);
                u55Var.d = walletownershipproof;
                return u55Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                kr5.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                kr5.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    kr5.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static u55 t(z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            kr5.i("Invalid disconnect session or event ID");
            return null;
        }
        return new u55(WalletEngine2.tonConnectCrypto(z35Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, kqb kqbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        nrb.X(textView, pqb.G6, kqbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(s55 s55Var) {
        if (s55Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(s55Var.a).getJSONArray("items");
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
        kr5.i(str.concat(" must be a string"));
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
        StringBuilder p = km8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : ck9.l(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        yc4.d(p.toString());
        return str2;
    }

    public final boolean A(t55 t55Var) {
        if (t55Var.q) {
            return false;
        }
        String str = t55Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.x()) && Arrays.equals(t55Var.g, cVar.D());
    }

    public final void B(t55 t55Var, z35 z35Var, gfc gfcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(t55Var);
            int i = t55Var.b;
            TL_wallet.tonConnectSession tonconnectsession = t55Var.a;
            if (A && !i(t55Var)) {
                String string = ce7.s1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(z35Var, t55Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new nu0((Object) this, (Object) t55Var, (Object) z35Var, (Object) gfcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new hc((byte) 0), new rm1(this, gfcVar, t55Var, z35Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    gfcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(t55Var, z35Var, null, 0, "Wallet unavailable or request expired", gfcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, gfc gfcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new hc((byte) 0), new mg(this, gfcVar, jSONObject, j, i));
    }

    public final boolean c(s55 s55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = s55Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(s55Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = s55Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(s55Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.x()) && Arrays.equals(bArr, cVar.D());
    }

    public final void d(int i, long j, gfc gfcVar) {
        long j2 = i;
        ce7.s1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        t55 t55Var = this.g;
        if (t55Var != null && t55Var.a.id == j && t55Var.b == i) {
            t55Var.n = true;
        }
        gfcVar.a(null);
    }

    public final void e(t55 t55Var, boolean z, gfc gfcVar) {
        boolean z2 = t55Var.m;
        TL_wallet.tonConnectSession tonconnectsession = t55Var.a;
        if (z2) {
            return;
        }
        if (t55Var.n || i(t55Var) || !A(t55Var) || !(z || t55Var.l >= 0 || "disconnect".equals(t55Var.e) || t55Var.p)) {
            gfcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        t55Var.m = true;
        ft ftVar = new ft(this, t55Var, gfcVar, (byte) 22);
        String string = ce7.s1(this.a).Y3.getString(k(tonconnectsession.id, t55Var.b), null);
        if (string == null) {
            this.b.E(true, false, false, new l35(this, ftVar, t55Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, t55Var.b, new JSONObject(string), ftVar);
            } catch (Exception e) {
                e = e;
                ftVar = ftVar;
                ftVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(t55 t55Var) {
        long currentTime = this.f.getCurrentTime();
        if (t55Var.c <= currentTime) {
            return true;
        }
        w55 w55Var = t55Var.f;
        if (w55Var == null) {
            return false;
        }
        long j = w55Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, s62 s62Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new y45(tonconnectsession, (byte) 1));
                this.b.T();
            }
            s62Var.a(str);
        }
    }

    public final void o(int i, long j) {
        t55 t55Var = this.g;
        if (t55Var == null || t55Var.a.id != j || t55Var.b != i || t55Var.m) {
            return;
        }
        t55Var.n = true;
        Runnable runnable = t55Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        y45 y45Var = new y45(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, y45Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        t55 t55Var = this.g;
        if (t55Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = t55Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                t55Var.q = true;
                o(t55Var.b, tonconnectsession.id);
            }
        }
        ep7.f(this.a).k(ep7.d4, this.b, tonconnectsession);
    }

    public final void u(t55 t55Var) {
        t55Var.r = null;
        if (t55Var.m || this.g != t55Var) {
            return;
        }
        this.g = null;
    }

    public final void y(t55 t55Var, z35 z35Var, Object obj, int i, String str, gfc gfcVar) {
        Utilities.e.c(new rt((Object) this, (Object) t55Var, i, obj, (Object) str, (Object) z35Var, (Object) gfcVar, (byte) 6));
    }
}
