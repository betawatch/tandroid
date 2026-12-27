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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wg5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public tg5 g;
    public boolean h;

    public wg5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new skd((byte) 0), new oc((byte) 0), new j35((Object) this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return qo6.M0(2131742332, null);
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
    /* JADX WARN: Type inference failed for: r2v28, types: [a38, zf5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static lz7 D(Context context, final int i, final sg5 sg5Var, final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, final krd krdVar, final lg5 lg5Var, final Runnable runnable) {
        TLRPC.WebDocument webDocument;
        boolean z;
        k5c[] k5cVarArr;
        String L0;
        String M0;
        cye cyeVar;
        boolean isAttachedToWindow;
        int i2;
        TextView textView;
        c cVar;
        final c F = c.F(i);
        boolean z2 = tL_urlAuthResultRequest != null;
        final TL_wallet.tonConnectSession tonconnectsession = z2 ? null : sg5Var.e;
        k5c[] k5cVarArr2 = {null};
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageView l = kl4.l(context, R.drawable.ic_ab_close);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M = qsd.M(i3);
        l.setBackground(d0);
        qsd.j(l, d0, null, M, krdVar);
        int i4 = ord.A6;
        qsd.s(l, i4, krdVar, PorterDuff.Mode.SRC_IN);
        m6h.a(l);
        frameLayout.addView(l, tzg.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(38.0f));
        if (z2) {
            je0 je0Var = new je0((krd) null);
            je0Var.q(tL_urlAuthResultRequest.bot);
            vg0Var.g(tL_urlAuthResultRequest.bot, je0Var);
        } else {
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                z = z2;
                k5cVarArr = k5cVarArr2;
                vg0Var.q(oz5.p(r4f.c(webDocument)), "76_76", null, tonconnectsession.manifest);
                frameLayout.addView(vg0Var, tzg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                j.addView(frameLayout, tzg.o(-1, -2));
                TextView textView2 = new TextView(context);
                textView2.setTypeface(an.o());
                textView2.setTextSize(1, 20.0f);
                textView2.setGravity(17);
                if (z) {
                    TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
                    if (tonconnectmanifest2 != null) {
                        textView2.setText(qo6.V(null, null, 2131742603, tonconnectmanifest2.name));
                    } else {
                        textView2.setText(qo6.M0(2131742602, null));
                    }
                } else {
                    textView2.setText(qo6.V(null, null, 2131742603, zfe.r(tL_urlAuthResultRequest.bot)));
                }
                qsd.X(textView2, i4, krdVar);
                j.addView(textView2, tzg.t(-2, -2, 49, 36, 16, 36, 0));
                L0 = !z ? tL_urlAuthResultRequest.domain : an.L0(sg5Var.b, false);
                if (!TextUtils.isEmpty(L0)) {
                    j.addView(g(context, L0, krdVar), tzg.t(-2, -2, 49, 36, 6, 36, 0));
                }
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                if (!z) {
                    F.g.getClass();
                    if (!w(sg5Var)) {
                        M0 = qo6.M0(2131742606, null);
                        textView3.setText(M0);
                        qsd.X(textView3, i4, krdVar);
                        j.addView(textView3, tzg.t(-2, -2, 49, 36, 16, 36, 28));
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        j.addView(frameLayout2, tzg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                        cyeVar = new cye(context, R.drawable.wallet_card_qr, 46);
                        cyeVar.m(F);
                        isAttachedToWindow = cyeVar.isAttachedToWindow();
                        i2 = e38.i4;
                        if (isAttachedToWindow || (cVar = cyeVar.e0) == null) {
                            textView = textView3;
                        } else {
                            textView = textView3;
                            int i5 = cyeVar.d0;
                            if (i5 != i || cVar != F) {
                                e38.f(i5).n(cyeVar, i2);
                            }
                        }
                        cyeVar.d0 = i;
                        cyeVar.e0 = F;
                        if (cyeVar.isAttachedToWindow() && cyeVar.e0 != null) {
                            e38.f(i).b(cyeVar, i2);
                        }
                        frameLayout2.addView(cyeVar);
                        TextView textView4 = new TextView(context);
                        textView4.setTextSize(1, 14.0f);
                        de9.p(textView4, 17, null, 2131742605);
                        qsd.X(textView4, ord.t6, krdVar);
                        j.addView(textView4, tzg.t(-2, -2, 49, 36, 16, 36, 28));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                        j.addView(linearLayout, tzg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                        final z71 z71Var = new z71(krdVar, context, true);
                        z71Var.setRoundRadius(24);
                        z71Var.e();
                        z71Var.setText(qo6.M0(2131742623, null));
                        linearLayout.addView(z71Var, tzg.m(1.0f, 0, 44, 0, 6, 0));
                        final z71 g = ayb.g(24, krdVar, context, true);
                        g.setText(qo6.M0(2131742607, null));
                        linearLayout.addView(g, tzg.m(1.0f, 0, 44, 6, 0, 0));
                        final lz7 lz7Var = new lz7(context, j, krdVar);
                        lz7Var.A0 = new qg5(g);
                        final boolean z3 = z;
                        final q37 q37Var = new q37(z3, g, F, tonconnectsession, sg5Var, textView2, vg0Var, textView);
                        final ?? r2 = new a38() { // from class: zf5
                            @Override // a38
                            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                                if (!z3 && objArr.length > 1) {
                                    Object obj = objArr[1];
                                    if (obj instanceof TL_wallet.tonConnectSession) {
                                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                        if (tonconnectsession2.id == tonconnectsession.id) {
                                            sg5Var.e = tonconnectsession2;
                                        }
                                    }
                                }
                                q37Var.run();
                            }
                        };
                        e38.f(i).a(r2, i2);
                        q37Var.run();
                        final boolean[] zArr = {false};
                        final k5c[] k5cVarArr3 = k5cVarArr;
                        lz7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ag5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                k5c k5cVar;
                                e38.f(i).n(r2, e38.i4);
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                if (!z3 || (k5cVar = k5cVarArr3[0]) == null) {
                                    runnable.run();
                                } else {
                                    lg5Var.a(k5cVar);
                                }
                            }
                        });
                        lz7Var.show();
                        l.setOnClickListener(new bg5(lz7Var, (byte) 0));
                        z71Var.setOnClickListener(new qk3(g, lz7Var, (byte) 24));
                        final k5c[] k5cVarArr4 = k5cVarArr;
                        g.setOnClickListener(new View.OnClickListener() { // from class: cg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                c cVar2 = F;
                                wg5 wg5Var = cVar2.g;
                                z71 z71Var2 = z71.this;
                                if (z71Var2.U) {
                                    return;
                                }
                                z71Var2.setLoading(true);
                                z71 z71Var3 = z71Var;
                                byte b = 0;
                                z71Var3.setEnabled(false);
                                ImageView imageView = l;
                                imageView.setEnabled(false);
                                lg5 lg5Var2 = new lg5(z71Var2, z71Var3, imageView, lz7Var, krdVar, q37Var, (byte) 0);
                                if (!z3) {
                                    wg5Var.getClass();
                                    an.h3(new jn4((Object) wg5Var, (Object) sg5Var, (Object) lg5Var2, (byte) 18));
                                    return;
                                }
                                String A = cVar2.A();
                                byte[] G = cVar2.G();
                                byte[] bArr = G == null ? null : (byte[]) G.clone();
                                vi2 vi2Var = new vi2((Object) k5cVarArr4, (Object) lg5Var2, (byte) 23);
                                wg5Var.getClass();
                                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                                    vi2Var.a(null, "Missing wallet login request data");
                                    return;
                                }
                                try {
                                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                                    qkd qkdVar = new qkd();
                                    qkdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                                    qkdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                                    wg5Var.f.sendRequestTyped(qkdVar, new oc(b), new uf5(wg5Var, vi2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                                } catch (JSONException e) {
                                    vi2Var.a(null, wg5.h("prepare OAuth request", e));
                                }
                            }
                        });
                        return lz7Var;
                    }
                }
                M0 = qo6.M0(2131742604, null);
                textView3.setText(M0);
                qsd.X(textView3, i4, krdVar);
                j.addView(textView3, tzg.t(-2, -2, 49, 36, 16, 36, 28));
                FrameLayout frameLayout22 = new FrameLayout(context);
                j.addView(frameLayout22, tzg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
                cyeVar = new cye(context, R.drawable.wallet_card_qr, 46);
                cyeVar.m(F);
                isAttachedToWindow = cyeVar.isAttachedToWindow();
                i2 = e38.i4;
                if (isAttachedToWindow) {
                }
                textView = textView3;
                cyeVar.d0 = i;
                cyeVar.e0 = F;
                if (cyeVar.isAttachedToWindow()) {
                    e38.f(i).b(cyeVar, i2);
                }
                frameLayout22.addView(cyeVar);
                TextView textView42 = new TextView(context);
                textView42.setTextSize(1, 14.0f);
                de9.p(textView42, 17, null, 2131742605);
                qsd.X(textView42, ord.t6, krdVar);
                j.addView(textView42, tzg.t(-2, -2, 49, 36, 16, 36, 28));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                j.addView(linearLayout2, tzg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                final z71 z71Var2 = new z71(krdVar, context, true);
                z71Var2.setRoundRadius(24);
                z71Var2.e();
                z71Var2.setText(qo6.M0(2131742623, null));
                linearLayout2.addView(z71Var2, tzg.m(1.0f, 0, 44, 0, 6, 0));
                final z71 g2 = ayb.g(24, krdVar, context, true);
                g2.setText(qo6.M0(2131742607, null));
                linearLayout2.addView(g2, tzg.m(1.0f, 0, 44, 6, 0, 0));
                final lz7 lz7Var2 = new lz7(context, j, krdVar);
                lz7Var2.A0 = new qg5(g2);
                final boolean z32 = z;
                final q37 q37Var2 = new q37(z32, g2, F, tonconnectsession, sg5Var, textView2, vg0Var, textView);
                final zf5 r22 = new a38() { // from class: zf5
                    @Override // a38
                    public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                        if (!z32 && objArr.length > 1) {
                            Object obj = objArr[1];
                            if (obj instanceof TL_wallet.tonConnectSession) {
                                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                                if (tonconnectsession2.id == tonconnectsession.id) {
                                    sg5Var.e = tonconnectsession2;
                                }
                            }
                        }
                        q37Var2.run();
                    }
                };
                e38.f(i).a(r22, i2);
                q37Var2.run();
                final boolean[] zArr2 = {false};
                final k5c[] k5cVarArr32 = k5cVarArr;
                lz7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ag5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        k5c k5cVar;
                        e38.f(i).n(r22, e38.i4);
                        boolean[] zArr22 = zArr2;
                        if (zArr22[0]) {
                            return;
                        }
                        zArr22[0] = true;
                        if (!z32 || (k5cVar = k5cVarArr32[0]) == null) {
                            runnable.run();
                        } else {
                            lg5Var.a(k5cVar);
                        }
                    }
                });
                lz7Var2.show();
                l.setOnClickListener(new bg5(lz7Var2, (byte) 0));
                z71Var2.setOnClickListener(new qk3(g2, lz7Var2, (byte) 24));
                final k5c[] k5cVarArr42 = k5cVarArr;
                g2.setOnClickListener(new View.OnClickListener() { // from class: cg5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c cVar2 = F;
                        wg5 wg5Var = cVar2.g;
                        z71 z71Var22 = z71.this;
                        if (z71Var22.U) {
                            return;
                        }
                        z71Var22.setLoading(true);
                        z71 z71Var3 = z71Var2;
                        byte b = 0;
                        z71Var3.setEnabled(false);
                        ImageView imageView = l;
                        imageView.setEnabled(false);
                        lg5 lg5Var2 = new lg5(z71Var22, z71Var3, imageView, lz7Var2, krdVar, q37Var2, (byte) 0);
                        if (!z32) {
                            wg5Var.getClass();
                            an.h3(new jn4((Object) wg5Var, (Object) sg5Var, (Object) lg5Var2, (byte) 18));
                            return;
                        }
                        String A = cVar2.A();
                        byte[] G = cVar2.G();
                        byte[] bArr = G == null ? null : (byte[]) G.clone();
                        vi2 vi2Var = new vi2((Object) k5cVarArr42, (Object) lg5Var2, (byte) 23);
                        wg5Var.getClass();
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                        if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                            vi2Var.a(null, "Missing wallet login request data");
                            return;
                        }
                        try {
                            JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                            qkd qkdVar = new qkd();
                            qkdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                            qkdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                            wg5Var.f.sendRequestTyped(qkdVar, new oc(b), new uf5(wg5Var, vi2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                        } catch (JSONException e) {
                            vi2Var.a(null, wg5.h("prepare OAuth request", e));
                        }
                    }
                });
                return lz7Var2;
            }
        }
        z = z2;
        k5cVarArr = k5cVarArr2;
        frameLayout.addView(vg0Var, tzg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
        j.addView(frameLayout, tzg.o(-1, -2));
        TextView textView22 = new TextView(context);
        textView22.setTypeface(an.o());
        textView22.setTextSize(1, 20.0f);
        textView22.setGravity(17);
        if (z) {
        }
        qsd.X(textView22, i4, krdVar);
        j.addView(textView22, tzg.t(-2, -2, 49, 36, 16, 36, 0));
        if (!z) {
        }
        if (!TextUtils.isEmpty(L0)) {
        }
        TextView textView32 = new TextView(context);
        textView32.setTextSize(1, 14.0f);
        textView32.setGravity(17);
        if (!z) {
        }
        M0 = qo6.M0(2131742604, null);
        textView32.setText(M0);
        qsd.X(textView32, i4, krdVar);
        j.addView(textView32, tzg.t(-2, -2, 49, 36, 16, 36, 28));
        FrameLayout frameLayout222 = new FrameLayout(context);
        j.addView(frameLayout222, tzg.k(0.0f, -12.0f, 0.0f, -12.0f, -1, -2));
        cyeVar = new cye(context, R.drawable.wallet_card_qr, 46);
        cyeVar.m(F);
        isAttachedToWindow = cyeVar.isAttachedToWindow();
        i2 = e38.i4;
        if (isAttachedToWindow) {
        }
        textView = textView32;
        cyeVar.d0 = i;
        cyeVar.e0 = F;
        if (cyeVar.isAttachedToWindow()) {
        }
        frameLayout222.addView(cyeVar);
        TextView textView422 = new TextView(context);
        textView422.setTextSize(1, 14.0f);
        de9.p(textView422, 17, null, 2131742605);
        qsd.X(textView422, ord.t6, krdVar);
        j.addView(textView422, tzg.t(-2, -2, 49, 36, 16, 36, 28));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(0);
        linearLayout22.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        j.addView(linearLayout22, tzg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
        final z71 z71Var22 = new z71(krdVar, context, true);
        z71Var22.setRoundRadius(24);
        z71Var22.e();
        z71Var22.setText(qo6.M0(2131742623, null));
        linearLayout22.addView(z71Var22, tzg.m(1.0f, 0, 44, 0, 6, 0));
        final z71 g22 = ayb.g(24, krdVar, context, true);
        g22.setText(qo6.M0(2131742607, null));
        linearLayout22.addView(g22, tzg.m(1.0f, 0, 44, 6, 0, 0));
        final lz7 lz7Var22 = new lz7(context, j, krdVar);
        lz7Var22.A0 = new qg5(g22);
        final boolean z322 = z;
        final q37 q37Var22 = new q37(z322, g22, F, tonconnectsession, sg5Var, textView22, vg0Var, textView);
        final zf5 r222 = new a38() { // from class: zf5
            @Override // a38
            public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                if (!z322 && objArr.length > 1) {
                    Object obj = objArr[1];
                    if (obj instanceof TL_wallet.tonConnectSession) {
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            sg5Var.e = tonconnectsession2;
                        }
                    }
                }
                q37Var22.run();
            }
        };
        e38.f(i).a(r222, i2);
        q37Var22.run();
        final boolean[] zArr22 = {false};
        final k5c[] k5cVarArr322 = k5cVarArr;
        lz7Var22.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ag5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                k5c k5cVar;
                e38.f(i).n(r222, e38.i4);
                boolean[] zArr222 = zArr22;
                if (zArr222[0]) {
                    return;
                }
                zArr222[0] = true;
                if (!z322 || (k5cVar = k5cVarArr322[0]) == null) {
                    runnable.run();
                } else {
                    lg5Var.a(k5cVar);
                }
            }
        });
        lz7Var22.show();
        l.setOnClickListener(new bg5(lz7Var22, (byte) 0));
        z71Var22.setOnClickListener(new qk3(g22, lz7Var22, (byte) 24));
        final k5c[] k5cVarArr422 = k5cVarArr;
        g22.setOnClickListener(new View.OnClickListener() { // from class: cg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar2 = F;
                wg5 wg5Var = cVar2.g;
                z71 z71Var222 = z71.this;
                if (z71Var222.U) {
                    return;
                }
                z71Var222.setLoading(true);
                z71 z71Var3 = z71Var22;
                byte b = 0;
                z71Var3.setEnabled(false);
                ImageView imageView = l;
                imageView.setEnabled(false);
                lg5 lg5Var2 = new lg5(z71Var222, z71Var3, imageView, lz7Var22, krdVar, q37Var22, (byte) 0);
                if (!z322) {
                    wg5Var.getClass();
                    an.h3(new jn4((Object) wg5Var, (Object) sg5Var, (Object) lg5Var2, (byte) 18));
                    return;
                }
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G == null ? null : (byte[]) G.clone();
                vi2 vi2Var = new vi2((Object) k5cVarArr422, (Object) lg5Var2, (byte) 23);
                wg5Var.getClass();
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = tL_urlAuthResultRequest;
                if (!tL_urlAuthResultRequest2.request_wallet || tL_urlAuthResultRequest2.bot == null || TextUtils.isEmpty(tL_urlAuthResultRequest2.domain) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 512) || !TLObject.hasFlag(tL_urlAuthResultRequest2.flags, 1024) || TextUtils.isEmpty(tL_urlAuthResultRequest2.tc_client_id) || A == null || bArr == null) {
                    vi2Var.a(null, "Missing wallet login request data");
                    return;
                }
                try {
                    JSONArray put = new JSONArray().put(new JSONObject().put("name", "ton_addr")).put(new JSONObject().put("name", "ton_proof").put("payload", "tc-login:" + tL_urlAuthResultRequest2.bot.id + ":" + tL_urlAuthResultRequest2.tc_client_id + ":" + tL_urlAuthResultRequest2.tc_session_id));
                    qkd qkdVar = new qkd();
                    qkdVar.dapp_client_id = tL_urlAuthResultRequest2.tc_client_id;
                    qkdVar.manifest_url = w50.k(new StringBuilder("https://"), tL_urlAuthResultRequest2.domain, "/tonconnect-manifest.json");
                    wg5Var.f.sendRequestTyped(qkdVar, new oc(b), new uf5(wg5Var, vi2Var, tL_urlAuthResultRequest2, A, bArr, put, (byte) 2));
                } catch (JSONException e) {
                    vi2Var.a(null, wg5.h("prepare OAuth request", e));
                }
            }
        });
        return lz7Var22;
    }

    public static LinearLayout F(Context context, String str, krd krdVar) {
        LinearLayout j = de9.j(context, 1);
        int M = an.M(16.0f);
        int i = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        j.setBackground(Z);
        qsd.j(j, Z, M2, null, krdVar);
        or5 or5Var = new or5(context, krdVar);
        or5Var.setText(str);
        j.addView(or5Var, tzg.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        switch (x(TeXSymbolParser.TYPE_ATTR, jSONObject)) {
            case "binary":
                String x = x("bytes", jSONObject);
                if (!x.matches("[A-Za-z0-9+/]*={0,2}") || !Base64.encodeToString(Base64.decode(x, 2), 2).replace("=", "").equals(x.replace("=", ""))) {
                    po6.j("Invalid base64 data");
                    break;
                }
                break;
            case "cell":
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    po6.j("Invalid data cell");
                    break;
                }
                break;
            case "text":
                x("text", jSONObject);
                break;
            default:
                po6.j("Unknown signing data type");
                break;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            po6.j("Wrong network");
        } else {
            if (!jSONObject.has("from") || WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
                return;
            }
            po6.j("Wrong signer");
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
            po6.j("Invalid or expired transaction");
            return;
        }
        if (jSONObject.has("items")) {
            po6.j("Structured transactions are not supported");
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
            ug5 ug5Var = new ug5(jSONArray.getJSONObject(i2));
            long j2 = ug5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(ug5Var);
            i2++;
            j = j3;
        }
        DesugarCollections.unmodifiableList(arrayList);
    }

    public static SpannableStringBuilder a(long j) {
        String u = c.u(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u);
        int indexOf = u.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        hr2 hr2Var = new hr2(R.drawable.wallet_gram_small, 2);
        hr2Var.d = false;
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, krd krdVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(12.0f), an.M(5.0f), an.M(12.0f), an.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.mini_gram_24);
        imageView.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        linearLayout.addView(imageView, tzg.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        g19.w(textView, 1, 16.0f);
        int i = ord.A6;
        qsd.X(textView, i, krdVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = tzg.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = de9.k(context, 1, 14.0f);
            qsd.X(k, ord.t6, krdVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, tzg.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            vg7 vg7Var = new vg7(0, false, false, null);
            vg7Var.x = false;
            vg7Var.w = Integer.valueOf(ord.u0(ord.Sl, krdVar));
            textView2.setBackground(vg7Var);
            textView2.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            qsd.X(textView2, i, krdVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, tzg.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, tzg.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = ord.dk;
            }
            qsd.X(textView3, i, krdVar);
            linearLayout.addView(textView3, tzg.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id == null) {
            po6.j("Missing registered session key");
            return null;
        }
        JSONObject c = d6h.c(WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
        Object obj = c.get("id");
        if (!(obj instanceof String) || !((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
            po6.j("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        try {
            String string = c.getString("method");
            JSONArray jSONArray = c.getJSONArray("params");
            if ("disconnect".equals(string)) {
                if (jSONArray.length() != 0) {
                    throw new IllegalArgumentException("Disconnect takes no parameters");
                }
            } else if ("sendTransaction".equals(string) || "signMessage".equals(string)) {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON transaction parameter");
                }
                JSONObject c2 = d6h.c(jSONArray.getString(0));
                I(c2, str, i);
                c.put("transaction", c2);
            } else if (!"signData".equals(string)) {
                c.put("errorCode", 400).put("errorMessage", "Method is not supported");
            } else {
                if (jSONArray.length() != 1 || !(jSONArray.get(0) instanceof String)) {
                    throw new IllegalArgumentException("Expected one JSON data parameter");
                }
                JSONObject c3 = d6h.c(jSONArray.getString(0));
                G(str, c3);
                c.put("data", c3);
            }
        } catch (Exception e) {
            c.put("errorCode", 1).put("errorMessage", e.getMessage());
        }
        if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
            c.put("errorCode", 100).put("errorMessage", "Unknown app");
        }
        return c;
    }

    public static TextView g(Context context, String str, krd krdVar) {
        TextView textView = new TextView(context);
        g19.w(textView, 1, 14.0f);
        qsd.X(textView, ord.xi, krdVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        mk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        return (message == null || message.isEmpty()) ? exc.getClass().getSimpleName() : message;
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new hr2(R.drawable.wallet_gram_large, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = g19.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            mk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        po6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, krd krdVar, xi6 xi6Var) {
        c F = c.F(i);
        wg5 wg5Var = F.g;
        dg5 dg5Var = new dg5(context, i, F, krdVar, xi6Var);
        if (wg5Var.h || wg5Var.g != null) {
            dg5Var.a(null, "A TON Connect request is already open");
            return;
        }
        String string = kq7.w1(wg5Var.a).d4.getString(k(j, i2), null);
        if (string == null) {
            wg5Var.h = true;
            wg5Var.b.H0(new zk7((Object) wg5Var, j, (Object) dg5Var, i2, (byte) 6));
            return;
        }
        wg5Var.h = true;
        ee5 ee5Var = new ee5((Object) wg5Var, (Object) dg5Var, (byte) 6);
        try {
            wg5Var.E(j, i2, new JSONObject(string), ee5Var);
        } catch (Exception e) {
            ee5Var.a(h("restore response", e));
        }
    }

    public static ira r(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, zqc zqcVar, int i) {
        JSONObject c = d6h.c(str2);
        if (!str3.equals(c.getString("manifestUrl"))) {
            po6.j("Manifest URL changed");
            return null;
        }
        String n = n(str3);
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
            return s(re5Var, tonconnectsession, str, bArr, c.getJSONArray("items"), n, str4, zqcVar, i);
        }
        po6.j("Manifest domain does not match the connection request");
        return null;
    }

    public static ira s(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, zqc zqcVar, int i) {
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        re5 re5Var2 = re5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() == 0) {
            po6.j("Empty connect request");
            return null;
        }
        String str7 = "account";
        JSONObject put = new JSONObject().put("account", zqcVar != null);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            String str8 = "ton_proof";
            ogc ogcVar = null;
            String str9 = "ton_addr";
            if (i3 >= jSONArray2.length()) {
                if (!hashSet.contains("ton_addr")) {
                    po6.j("Missing ton_addr item");
                    return null;
                }
                if (zqcVar != null) {
                    put.put("challenge", Base64.encodeToString(zqcVar.challenge, 2));
                }
                JSONObject jSONObject2 = WalletEngine2.tonConnectCrypto(re5Var2, tonconnectsession, str, bArr, put);
                if (zqcVar == null) {
                    return new ira(jSONObject2);
                }
                if (zqcVar.event_id < 0) {
                    po6.j("Invalid connect event ID");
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
                        JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(re5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                        str5 = str7;
                        ogc ogcVar2 = new ogc();
                        ogcVar2.timestamp = i;
                        str6 = str8;
                        jSONObject = jSONObject2;
                        ogcVar2.signature = Base64.decode(jSONObject4.getString("signature"), 2);
                        jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject4.getString("signature"))));
                        ogcVar = ogcVar2;
                    } else {
                        jSONObject = jSONObject2;
                        str4 = str9;
                        i2 = i4;
                        str5 = str7;
                        str6 = str8;
                        jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                    }
                    i4 = i2 + 1;
                    re5Var2 = re5Var;
                    jSONArray2 = jSONArray;
                    str9 = str4;
                    str7 = str5;
                    str8 = str6;
                    jSONObject2 = jSONObject;
                }
                JSONObject jSONObject5 = jSONObject2;
                JSONObject put2 = new JSONObject().put("event", "connect").put("id", zqcVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", a41.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", e38.d4)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", e38.d4)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                if (str3 != null) {
                    put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                }
                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                jSONObject6.put("challengeAnswer", jSONObject5.getString("challengeAnswer"));
                ira iraVar = new ira(jSONObject6);
                iraVar.e = ogcVar;
                return iraVar;
            }
            JSONObject jSONObject7 = jSONArray2.getJSONObject(i3);
            int i5 = i3;
            if (!hashSet.add(jSONObject7.getString("name"))) {
                po6.j("Duplicate connect item");
                return null;
            }
            if ("ton_addr".equals(jSONObject7.getString("name")) && jSONObject7.has("network") && !"-239".equals(jSONObject7.getString("network"))) {
                po6.j("Requested network does not match the wallet network");
                return null;
            }
            if ("ton_proof".equals(jSONObject7.getString("name"))) {
                if (str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                    po6.j("The telegram.org proof domain is reserved for wallet import");
                    return null;
                }
                jSONObject7.getString("payload");
            }
            i3 = i5 + 1;
        }
    }

    public static ira t(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j < 0 || tonconnectsession.client_id == null) {
            po6.j("Invalid disconnect session or event ID");
            return null;
        }
        return new ira(WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
    }

    public static TextView v(Context context, CharSequence charSequence, int i, krd krdVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        qsd.X(textView, ord.A6, krdVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(sg5 sg5Var) {
        if (sg5Var != null) {
            try {
                JSONArray jSONArray = d6h.c(sg5Var.a).getJSONArray("items");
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
        po6.j(str.concat(" must be a string"));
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
        StringBuilder p = g19.p("[gram-wallet] TON Connect ", str, ": ");
        p.append(tL_error == null ? "" : ayb.j(new StringBuilder("code="), tL_error.code, " "));
        p.append(str2);
        mk4.d(p.toString());
        return str2;
    }

    public final boolean A(tg5 tg5Var) {
        if (tg5Var.q) {
            return false;
        }
        String str = tg5Var.h;
        c cVar = this.b;
        return Objects.equals(str, cVar.A()) && Arrays.equals(tg5Var.g, cVar.G());
    }

    public final void B(tg5 tg5Var, re5 re5Var, qhe qheVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(tg5Var);
            int i = tg5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
            if (A && !i(tg5Var)) {
                String string = kq7.w1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string == null) {
                    walletEngine2.prepareTonConnectTransfer(re5Var, tg5Var.f, "ton-connect:" + tonconnectsession.id + ":" + i, new ex0((Object) this, (Object) tg5Var, (Object) re5Var, (Object) qheVar, (byte) 9));
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    lkd lkdVar = new lkd();
                    lkdVar.user_id = new TLRPC.TL_inputUserEmpty();
                    lkdVar.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                    lkdVar.random_id = jSONObject.getLong("randomId");
                    this.f.sendRequestTyped(lkdVar, new oc((byte) 0), new kp1(this, qheVar, tg5Var, re5Var, lkdVar, (byte) 5));
                    return;
                } catch (Exception e) {
                    qheVar.a(h("restore transfer", e));
                    return;
                }
            }
        }
        y(tg5Var, re5Var, null, 0, "Wallet unavailable or request expired", qheVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, qhe qheVar) {
        wkd wkdVar = new wkd();
        wkdVar.session_id = j;
        wkdVar.msg_id = i;
        wkdVar.trace_id = jSONObject.optString("traceId", null);
        wkdVar.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(wkdVar, new oc((byte) 0), new hi(this, qheVar, jSONObject, j, i));
    }

    public final boolean c(sg5 sg5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = sg5Var.e;
        if (tonconnectsession2.closed || tonconnectsession2.closing || tonconnectsession2.manifest_error != null || (tonconnectmanifest = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) || !Objects.equals(sg5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            return false;
        }
        TLRPC.WebDocument webDocument = sg5Var.e.manifest.icon;
        TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
        if ((webDocument != webDocument2 && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))) || !Arrays.equals(sg5Var.e.nonce, tonconnectsession.nonce)) {
            return false;
        }
        c cVar = this.b;
        return str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G());
    }

    public final void d(int i, long j, qhe qheVar) {
        long j2 = i;
        kq7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        tg5 tg5Var = this.g;
        if (tg5Var != null && tg5Var.a.id == j && tg5Var.b == i) {
            tg5Var.n = true;
        }
        qheVar.a(null);
    }

    public final void e(tg5 tg5Var, boolean z, qhe qheVar) {
        boolean z2 = tg5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
        if (z2) {
            return;
        }
        if (tg5Var.n || i(tg5Var) || !A(tg5Var) || !(z || tg5Var.l >= 0 || "disconnect".equals(tg5Var.e) || tg5Var.p)) {
            qheVar.a("Request expired, was processed, or the wallet changed");
            return;
        }
        tg5Var.m = true;
        vo7 vo7Var = new vo7(this, tg5Var, qheVar, (byte) 25);
        String string = kq7.w1(this.a).d4.getString(k(tonconnectsession.id, tg5Var.b), null);
        if (string == null) {
            this.b.H(true, false, false, new ce5(this, vo7Var, tg5Var, z, (byte) 1));
            return;
        }
        try {
            try {
                E(tonconnectsession.id, tg5Var.b, new JSONObject(string), vo7Var);
            } catch (Exception e) {
                e = e;
                vo7Var = vo7Var;
                vo7Var.a(h("restore response", e));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean i(tg5 tg5Var) {
        long currentTime = this.f.getCurrentTime();
        if (tg5Var.c <= currentTime) {
            return true;
        }
        vg5 vg5Var = tg5Var.f;
        if (vg5Var == null) {
            return false;
        }
        long j = vg5Var.a;
        return j != 0 && j <= currentTime;
    }

    public final /* synthetic */ void l(TL_wallet.tonConnectSession tonconnectsession, String str, z92 z92Var) {
        if (this.c.remove(Long.valueOf(tonconnectsession.id))) {
            if (str == null) {
                Collection.-EL.removeIf(this.d, new yf5(tonconnectsession, (byte) 1));
                this.b.Z();
            }
            z92Var.a(str);
        }
    }

    public final void o(int i, long j) {
        tg5 tg5Var = this.g;
        if (tg5Var == null || tg5Var.a.id != j || tg5Var.b != i || tg5Var.m) {
            return;
        }
        tg5Var.n = true;
        Runnable runnable = tg5Var.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        yf5 yf5Var = new yf5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.-EL.removeIf(arrayList, yf5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        tg5 tg5Var = this.g;
        if (tg5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = tg5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                tg5Var.q = true;
                o(tg5Var.b, tonconnectsession.id);
            }
        }
        e38.f(this.a).k(e38.i4, this.b, tonconnectsession);
    }

    public final void u(tg5 tg5Var) {
        tg5Var.r = null;
        if (tg5Var.m || this.g != tg5Var) {
            return;
        }
        this.g = null;
    }

    public final void y(tg5 tg5Var, re5 re5Var, Object obj, int i, String str, qhe qheVar) {
        Utilities.e.b(new pv((Object) this, (Object) tg5Var, i, obj, (Object) str, (Object) re5Var, (Object) qheVar, (byte) 6));
    }
}
