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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class x75 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public t75 g;
    public boolean h;

    public x75(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new hc((byte) 0), new ew4((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return ue6.M0(2131742531, null);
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
    /* JADX WARN: Type inference failed for: r2v27, types: [kr7, z65] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wo7 D(Context context, final int i, final s75 s75Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final atb atbVar, final l75 l75Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr;
        String K0;
        String M0;
        pwc pwcVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c D = c.D(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : s75Var.e;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr2 = {null};
        LinearLayout i3 = nm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView k = nf4.k(context, R.drawable.ic_ab_close);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int i4 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i4, atbVar), 1, -1);
        ytb M = cub.M(i4);
        k.setBackground(f0);
        cub.j(k, f0, null, M, atbVar);
        int i5 = etb.G6;
        cub.s(k, i5, atbVar, PorterDuff.Mode.SRC_IN);
        g4f.a(k);
        frameLayout.addView(k, vxe.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(38.0f));
        if (z2) {
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.q(tL_urlAuthResultRequest.bot);
            ne0Var.g(tL_urlAuthResultRequest.bot, bc0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
                ne0Var.q(iq5.p(c3d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(ne0Var, vxe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                i3.addView(frameLayout, vxe.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(gl.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(ue6.V(null, null, 2131742798, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(ue6.M0(2131742797, null));
                    }
                } else {
                    textView2.setText(ue6.V(null, null, 2131742798, rgc.r(tL_urlAuthResultRequest.bot)));
                }
                cub.X(textView2, i5, atbVar);
                i3.addView(textView2, vxe.t(-2, -2, 49, 36, 16, 36, 0));
                K0 = !z ? tL_urlAuthResultRequest.domain : gl.K0(s75Var.b, false);
                if (!TextUtils.isEmpty(K0)) {
                    i3.addView(g(context, K0, atbVar), vxe.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    D.g.getClass();
                    if (!w(s75Var)) {
                        M0 = ue6.M0(2131742801, null);
                        textView3.setText(M0);
                        cub.X(textView3, i5, atbVar);
                        i3.addView(textView3, vxe.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        i3.addView(frameLayout2, vxe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        pwcVar = new pwc(context, R.drawable.wallet_card_qr, 46);
                        pwcVar.l(D);
                        isAttachedToWindow = pwcVar.isAttachedToWindow();
                        i2 = or7.c4;
                        if (isAttachedToWindow || (cVar = pwcVar.a0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i6 = pwcVar.W;
                            if (i6 != i || cVar != D) {
                                or7.f(i6).n(pwcVar, i2);
                            }
                        }
                        pwcVar.W = i;
                        pwcVar.a0 = D;
                        if (pwcVar.isAttachedToWindow() && pwcVar.a0 != null) {
                            or7.f(i).b(pwcVar, i2);
                        }
                        frameLayout2.addView(pwcVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        nm9.p(textView4, 17, null, 2131742800);
                        cub.X(textView4, etb.z6, atbVar);
                        i3.addView(textView4, vxe.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                        i3.addView(linearLayout, vxe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final o51 o51Var = new o51(atbVar, context, true);
                        o51Var.setRoundRadius(24);
                        o51Var.e();
                        o51Var.setText(ue6.M0(2131742817, null));
                        linearLayout.addView(o51Var, vxe.m(1.0f, 0, 44, 0, 6, 0));
                        final o51 i7 = psb.i(24, atbVar, context, true);
                        i7.setText(ue6.M0(2131742802, null));
                        linearLayout.addView(i7, vxe.m(1.0f, 0, 44, 6, 0, 0));
                        final wo7 wo7Var = new wo7(context, i3, atbVar);
                        wo7Var.x0 = new q75(i7);
                        final boolean z3 = z;
                        final rt6 rt6Var = new rt6(z3, i7, D, tonconnectsession, s75Var, textView2, ne0Var, textView);
                        final ?? r2 = new kr7() { // from class: z65
                            @Override // kr7
                            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            s75Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                rt6Var.run();
                            }
                        };
                        or7.f(i).a(r2, i2);
                        rt6Var.run();
                        final boolean[] zArr = {false};
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr3 = inputtonconnectoauthsessionArr;
                        wo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                                or7.f(i).n(r2, or7.c4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    l75Var.a(inputtonconnectoauthsession);
                                }
                            }
                        });
                        wo7Var.show();
                        k.setOnClickListener(new b75(wo7Var, (byte) 0));
                        o51Var.setOnClickListener(new pf3(i7, wo7Var, (byte) 21));
                        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr4 = inputtonconnectoauthsessionArr;
                        i7.setOnClickListener(new View.OnClickListener() { // from class: c75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = D;
                                x75 x75Var = cVar2.g;
                                o51 o51Var2 = o51.this;
                                if (o51Var2.R) {
                                    return;
                                }
                                o51Var2.setLoading(true);
                                o51 o51Var3 = o51Var;
                                o51Var3.setEnabled(false);
                                ImageView imageView = k;
                                imageView.setEnabled(false);
                                l75 l75Var2 = new l75(o51Var2, o51Var3, imageView, wo7Var, atbVar, rt6Var, (byte) 0);
                                if (!z3) {
                                    x75Var.getClass();
                                    gl.d3(new tg4((Object) x75Var, (Object) s75Var, (Object) l75Var2, (byte) 18));
                                    return;
                                }
                                String y = cVar2.y();
                                byte[] E = cVar2.E();
                                byte[] bArr = E == null ? null : (byte[]) E.clone();
                                tf2 tf2Var = new tf2((Object) inputtonconnectoauthsessionArr4, (Object) l75Var2, (byte) 22);
                                x75Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                                    tf2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    tonconnectcreatesession.manifest_url = m00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    x75Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x65(x75Var, (Object) tf2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                                } catch (JSONException e) {
                                    tf2Var.a(null, x75.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return wo7Var;
                    }
                }
                M0 = ue6.M0(2131742799, null);
                textView3.setText(M0);
                cub.X(textView3, i5, atbVar);
                i3.addView(textView3, vxe.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                i3.addView(frameLayout22, vxe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                pwcVar = new pwc(context, R.drawable.wallet_card_qr, 46);
                pwcVar.l(D);
                isAttachedToWindow = pwcVar.isAttachedToWindow();
                i2 = or7.c4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                pwcVar.W = i;
                pwcVar.a0 = D;
                if (pwcVar.isAttachedToWindow()) {
                    or7.f(i).b(pwcVar, i2);
                }
                frameLayout22.addView(pwcVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                nm9.p(textView42, 17, null, 2131742800);
                cub.X(textView42, etb.z6, atbVar);
                i3.addView(textView42, vxe.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                i3.addView(linearLayout2, vxe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final o51 o51Var2 = new o51(atbVar, context, true);
                o51Var2.setRoundRadius(24);
                o51Var2.e();
                o51Var2.setText(ue6.M0(2131742817, null));
                linearLayout2.addView(o51Var2, vxe.m(1.0f, 0, 44, 0, 6, 0));
                final o51 i72 = psb.i(24, atbVar, context, true);
                i72.setText(ue6.M0(2131742802, null));
                linearLayout2.addView(i72, vxe.m(1.0f, 0, 44, 6, 0, 0));
                final wo7 wo7Var2 = new wo7(context, i3, atbVar);
                wo7Var2.x0 = new q75(i72);
                final boolean z32 = z;
                final rt6 rt6Var2 = new rt6(z32, i72, D, tonconnectsession, s75Var, textView2, ne0Var, textView);
                final z65 r22 = new kr7() { // from class: z65
                    @Override // kr7
                    public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    s75Var.e = tonconnectsession2;
                                }
                            }
                        }
                        rt6Var2.run();
                    }
                };
                or7.f(i).a(r22, i2);
                rt6Var2.run();
                final boolean[] zArr2 = {false};
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr32 = inputtonconnectoauthsessionArr;
                wo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a75
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                        or7.f(i).n(r22, or7.c4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr32[0]) == null) {
                            runnable.run();
                        } else {
                            l75Var.a(inputtonconnectoauthsession);
                        }
                    }
                });
                wo7Var2.show();
                k.setOnClickListener(new b75(wo7Var2, (byte) 0));
                o51Var2.setOnClickListener(new pf3(i72, wo7Var2, (byte) 21));
                final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr42 = inputtonconnectoauthsessionArr;
                i72.setOnClickListener(new View.OnClickListener() { // from class: c75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = D;
                        x75 x75Var = cVar2.g;
                        o51 o51Var22 = o51.this;
                        if (o51Var22.R) {
                            return;
                        }
                        o51Var22.setLoading(true);
                        o51 o51Var3 = o51Var2;
                        o51Var3.setEnabled(false);
                        ImageView imageView = k;
                        imageView.setEnabled(false);
                        l75 l75Var2 = new l75(o51Var22, o51Var3, imageView, wo7Var2, atbVar, rt6Var2, (byte) 0);
                        if (!z32) {
                            x75Var.getClass();
                            gl.d3(new tg4((Object) x75Var, (Object) s75Var, (Object) l75Var2, (byte) 18));
                            return;
                        }
                        String y = cVar2.y();
                        byte[] E = cVar2.E();
                        byte[] bArr = E == null ? null : (byte[]) E.clone();
                        tf2 tf2Var = new tf2((Object) inputtonconnectoauthsessionArr42, (Object) l75Var2, (byte) 22);
                        x75Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                            tf2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                            tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            tonconnectcreatesession.manifest_url = m00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            x75Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x65(x75Var, (Object) tf2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                        } catch (JSONException e) {
                            tf2Var.a(null, x75.h("prepare OAuth request", e));
                        }
                    }
                });
                return wo7Var2;
            }
        }
        z = z2;
        inputtonconnectoauthsessionArr = inputtonconnectoauthsessionArr2;
        frameLayout.addView(ne0Var, vxe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        i3.addView(frameLayout, vxe.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(gl.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        cub.X(textView22, i5, atbVar);
        i3.addView(textView22, vxe.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(K0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = ue6.M0(2131742799, null);
        textView32.setText(M0);
        cub.X(textView32, i5, atbVar);
        i3.addView(textView32, vxe.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        i3.addView(frameLayout222, vxe.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        pwcVar = new pwc(context, R.drawable.wallet_card_qr, 46);
        pwcVar.l(D);
        isAttachedToWindow = pwcVar.isAttachedToWindow();
        i2 = or7.c4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        pwcVar.W = i;
        pwcVar.a0 = D;
        if (pwcVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(pwcVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        nm9.p(textView422, 17, null, 2131742800);
        cub.X(textView422, etb.z6, atbVar);
        i3.addView(textView422, vxe.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        i3.addView(linearLayout22, vxe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final o51 o51Var22 = new o51(atbVar, context, true);
        o51Var22.setRoundRadius(24);
        o51Var22.e();
        o51Var22.setText(ue6.M0(2131742817, null));
        linearLayout22.addView(o51Var22, vxe.m(1.0f, 0, 44, 0, 6, 0));
        final o51 i722 = psb.i(24, atbVar, context, true);
        i722.setText(ue6.M0(2131742802, null));
        linearLayout22.addView(i722, vxe.m(1.0f, 0, 44, 6, 0, 0));
        final wo7 wo7Var22 = new wo7(context, i3, atbVar);
        wo7Var22.x0 = new q75(i722);
        final boolean z322 = z;
        final rt6 rt6Var22 = new rt6(z322, i722, D, tonconnectsession, s75Var, textView22, ne0Var, textView);
        final z65 r222 = new kr7() { // from class: z65
            @Override // kr7
            public final void didReceivedNotification(int i8, int i9, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            s75Var.e = tonconnectsession2;
                        }
                    }
                }
                rt6Var22.run();
            }
        };
        or7.f(i).a(r222, i2);
        rt6Var22.run();
        final boolean[] zArr22 = {false};
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr322 = inputtonconnectoauthsessionArr;
        wo7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a75
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession;
                or7.f(i).n(r222, or7.c4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (inputtonconnectoauthsession = inputtonconnectoauthsessionArr322[0]) == null) {
                    runnable.run();
                } else {
                    l75Var.a(inputtonconnectoauthsession);
                }
            }
        });
        wo7Var22.show();
        k.setOnClickListener(new b75(wo7Var22, (byte) 0));
        o51Var22.setOnClickListener(new pf3(i722, wo7Var22, (byte) 21));
        final TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr422 = inputtonconnectoauthsessionArr;
        i722.setOnClickListener(new View.OnClickListener() { // from class: c75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = D;
                x75 x75Var = cVar2.g;
                o51 o51Var222 = o51.this;
                if (o51Var222.R) {
                    return;
                }
                o51Var222.setLoading(true);
                o51 o51Var3 = o51Var22;
                o51Var3.setEnabled(false);
                ImageView imageView = k;
                imageView.setEnabled(false);
                l75 l75Var2 = new l75(o51Var222, o51Var3, imageView, wo7Var22, atbVar, rt6Var22, (byte) 0);
                if (!z322) {
                    x75Var.getClass();
                    gl.d3(new tg4((Object) x75Var, (Object) s75Var, (Object) l75Var2, (byte) 18));
                    return;
                }
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E == null ? null : (byte[]) E.clone();
                tf2 tf2Var = new tf2((Object) inputtonconnectoauthsessionArr422, (Object) l75Var2, (byte) 22);
                x75Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || y == null || bArr == null) {
                    tf2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                    tonconnectcreatesession.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    tonconnectcreatesession.manifest_url = m00.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    x75Var.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x65(x75Var, (Object) tf2Var, (TLObject) tL_urlAuthResultRequest2, y, bArr, (Object) put, (byte) 2));
                } catch (JSONException e) {
                    tf2Var.a(null, x75.h("prepare OAuth request", e));
                }
            }
        });
        return wo7Var22;
    }

    public static LinearLayout F(Context context, String str, atb atbVar) {
        LinearLayout i = nm9.i(context, 1);
        int M = gl.M(16.0f);
        int i2 = etb.d6;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i2, atbVar));
        ytb M2 = cub.M(i2);
        i.setBackground(b0);
        cub.j(i, b0, M2, null, atbVar);
        li5 li5Var = new li5(context, atbVar);
        li5Var.setText(str);
        i.addView(li5Var, vxe.o(-1, -2));
        return i;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    te6.i("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    te6.i("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                te6.i("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            te6.i("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            te6.i("Wrong signer");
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
            te6.i("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            te6.i("Structured transactions are not supported");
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
            v75 v75Var = new v75(jSONArray.getJSONObject(i2));
            long j2 = v75Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(v75Var);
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
        zn2 zn2Var = new zn2(R.drawable.wallet_gram_small, 2);
        zn2Var.d = false;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, atb atbVar) {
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
        linearLayout.addView(imageView, vxe.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 16.0f);
        int i = etb.G6;
        cub.X(textView, i, atbVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = vxe.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            cub.X(textView2, etb.z6, atbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, vxe.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            y67 y67Var = new y67(0, false, false, null);
            y67Var.x = false;
            y67Var.w = Integer.valueOf(etb.v0(etb.am, atbVar));
            textView3.setBackground(y67Var);
            textView3.setPadding(gl.M(19.0f), gl.M(9.0f), gl.M(15.0f), gl.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            cub.X(textView3, i, atbVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, vxe.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, vxe.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(gl.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = etb.lk;
            }
            cub.X(textView4, i, atbVar);
            linearLayout.addView(textView4, vxe.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            te6.i("Missing registered session key");
            return null;
        }
        JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(r55Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = jSONObject.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            te6.i("Request ID must contain 1–100 printable ASCII characters");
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

    public static TextView g(Context context, String str, atb atbVar) {
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 14.0f);
        cub.X(textView, etb.Fi, atbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        zd4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new zn2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = zo8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            zd4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        te6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, atb atbVar, z86 z86Var) {
        c D = c.D(i);
        x75 x75Var = D.g;
        d75 d75Var = new d75(context, i, D, atbVar, z86Var);
        if (x75Var.h || x75Var.g != null) {
            d75Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = fg7.s1(x75Var.a).Y3.getString(k(j, i2), null);
        if (string == null) {
            x75Var.h = true;
            x75Var.b.D0(new bb7((Object) x75Var, j, (Object) d75Var, i2, (byte) 6));
            return;
        }
        x75Var.h = true;
        z55 z55Var = new z55(x75Var, d75Var, (byte) 3);
        try {
            x75Var.E(j, i2, new JSONObject(string), z55Var);
        } catch (Exception e) {
            z55Var.a(h("restore response", e));
        }
    }

    public static u75 r(r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (!str3.equals(jSONObject.getString("manifestUrl"))) {
            te6.i("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(r55Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
        }
        te6.i("Manifest domain does not match the connection request");
        return null;
    }

    public static u75 s(r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        r55 r55Var2 = r55Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            te6.i("Empty connect request");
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
                    te6.i("Missing ton_addr item");
                    return null;
                }
                if (tonconnectchallenge != null) {
                    put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(r55Var2, tonconnectsession, str, bArr, put);
                if (tonconnectchallenge == null) {
                    return new u75(jSONObject2);
                }
                if (tonconnectchallenge.event_id < 0) {
                    te6.i("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(r55Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                    r55Var2 = r55Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", r11.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", or7.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", or7.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(r55Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                u75 u75Var = new u75(jSONObject6);
                u75Var.d = walletownershipproof;
                return u75Var;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                te6.i("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                te6.i("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    te6.i("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static u75 t(r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            te6.i("Invalid disconnect session or event ID");
            return null;
        }
        return new u75(WalletEngine2.tonConnectCrypto(r55Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, atb atbVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        cub.X(textView, etb.G6, atbVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(s75 s75Var) {
        if (s75Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(s75Var.a).getJSONArray("items");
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
        te6.i(str.concat(" must be a string"));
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
        StringBuilder p = zo8.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : nm9.k(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        zd4.d(p.toString());
        return str2;
    }

    public final boolean A(t75 t75Var) {
        if (t75Var.q) {
            return false;
        }
        String str = t75Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.y()) && Arrays.equals(t75Var.g, cVar.E());
    }

    public final void B(t75 t75Var, r55 r55Var, vhc vhcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(t75Var);
            int i = t75Var.b;
            TL_wallet.tonConnectSession tonconnectsession = t75Var.a;
            if (A && !i(t75Var)) {
                String string = fg7.s1(this.a).Y3.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(r55Var, t75Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new zu0((Object) this, (Object) t75Var, (Object) r55Var, (Object) vhcVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                    sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                    sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    sendtransfer.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(sendtransfer, new hc((byte) 0), new dn1(this, vhcVar, t75Var, r55Var, sendtransfer, (byte) 6));
                    return;
                } catch (Exception e) {
                    vhcVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(t75Var, r55Var, null, 0, "Wallet unavailable or request expired", vhcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, vhc vhcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new hc((byte) 0), new mg(this, vhcVar, jSONObject, j, i));
    }

    public final boolean c(s75 s75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = s75Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(s75Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = s75Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(s75Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E());
    }

    public final void d(int i, long j, vhc vhcVar) {
        long j2 = i;
        fg7.s1(this.a).Y3.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        t75 t75Var = this.g;
        if (t75Var != null && t75Var.a.id == j && t75Var.b == i) {
            t75Var.n = true;
        }
        vhcVar.a(null);
    }

    public final void e(t75 t75Var, boolean z, vhc vhcVar) {
        boolean z2 = t75Var.m;
        TL_wallet.tonConnectSession tonconnectsession = t75Var.a;
        if (z2) {
            return;
        }
        if (t75Var.n || i(t75Var) || !A(t75Var) || !(z || t75Var.l >= 0 || "disconnect".equals(t75Var.e) || t75Var.p)) {
            vhcVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        t75Var.m = true;
        et etVar = new et(this, t75Var, vhcVar, (byte) 23);
        String string = fg7.s1(this.a).Y3.getString(k(tonconnectsession.id, t75Var.b), null);
        if (string == null) {
            this.b.F(true, false, false, new d55(this, etVar, t75Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, t75Var.b, new JSONObject(string), etVar);
            } catch (Exception e) {
                e = e;
                etVar = etVar;
                etVar.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(t75 t75Var) {
        long currentTime = this.f.getCurrentTime();
        if (t75Var.c <= currentTime) {
            return true;
        }
        w75 w75Var = t75Var.f;
        if (w75Var == null) {
            return false;
        }
        long j = w75Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, n72 n72Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new y65(tonconnectsession, (byte) 1));
                this.b.W();
            }
            n72Var.a(str);
        }
    }

    public final void o(int i, long j) {
        t75 t75Var = this.g;
        if (t75Var == null || t75Var.a.id != j || t75Var.b != i || t75Var.m) {
            return;
        }
        t75Var.n = true;
        Runnable runnable = t75Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        y65 y65Var = new y65(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, y65Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        t75 t75Var = this.g;
        if (t75Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = t75Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                t75Var.q = true;
                o(t75Var.b, tonconnectsession.id);
            }
        }
        or7.f(this.a).k(or7.c4, this.b, tonconnectsession);
    }

    public final void u(t75 t75Var) {
        t75Var.r = null;
        if (t75Var.m || this.g != t75Var) {
            return;
        }
        this.g = null;
    }

    public final void y(t75 t75Var, r55 r55Var, Object obj, int i, String str, vhc vhcVar) {
        Utilities.e.c(new qt((Object) this, (Object) t75Var, i, obj, (Object) str, (Object) r55Var, (Object) vhcVar, (byte) 6));
    }
}
