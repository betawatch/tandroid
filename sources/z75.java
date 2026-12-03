// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z75 implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z75(qd qdVar, jic jicVar, g43 g43Var, Context context, int i) {
        this.d = qdVar;
        this.e = jicVar;
        this.f = g43Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // jic
    public final void a(Object obj, Object obj2) {
        t85 t85Var;
        int i;
        boolean z;
        LinearLayout linearLayout;
        final int i2;
        CharSequence V;
        String str;
        int i3;
        String M0;
        int i4;
        int i5;
        int i6;
        TL_wallet.tonConnectSession tonconnectsession;
        e S;
        byte b = this.a;
        byte b2 = 27;
        byte b3 = 3;
        int i7 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i8 = 0;
        byte b4 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                stb stbVar = (stb) obj4;
                final v96 v96Var = (v96) obj3;
                final p85 p85Var = (p85) obj;
                String str2 = (String) obj2;
                if (p85Var != null) {
                    int i9 = p85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = p85Var.a;
                    String str3 = p85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || mka.v || mka.A || ygc.t0 != i7) {
                            cVar.g.u(p85Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        t85 t85Var2 = D.g;
                        s85 s85Var = p85Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
                        vo7Var.z0(wtb.v0(wtb.a7, stbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        bf0 bf0Var = new bf0(context);
                        bf0Var.setRoundRadius(pl.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            t85Var = t85Var2;
                            i = i7;
                            z = equals;
                            bf0Var.q(er5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            t85Var = t85Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(bf0Var, sye.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = t85.v(context, qf6.V(null, null, z ? 2131742831 : 2131742830, tonconnectsession2.manifest.name), 20, stbVar);
                        v.setTypeface(pl.o());
                        linearLayout2.addView(v, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = pl.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(t85.g(context, K0, stbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        lxc lxcVar = new lxc(context, R.drawable.wallet_card_info, 24);
                        lxcVar.getCardHolderView().setMaxLines(2);
                        lxcVar.getCardHolderView().setSingleLine(false);
                        List<r85> list = s85Var.b;
                        long j = s85Var.c;
                        lxcVar.setCardHolder(hzc.a0(((r85) list.get(0)).a));
                        lxcVar.getBalanceView().setText(t85.j(j));
                        lxcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(lxcVar, sye.o(-1, -2));
                        final byte b5 = 0;
                        lxcVar.setCardOnClickListener(new View.OnClickListener() { // from class: a85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = b5;
                                vo7 vo7Var2 = vo7Var;
                                switch (b6) {
                                    case 0:
                                        js1 js1Var = vo7Var2.h1;
                                        if (1 < vo7Var2.i1.size() && 1 != js1Var.getCurrentPosition()) {
                                            for (View view2 : js1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pl.v1(view2);
                                                }
                                            }
                                            js1Var.D(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        js1 js1Var2 = vo7Var2.h1;
                                        if (vo7Var2.i1.size() > 0 && js1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : js1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pl.v1(view3);
                                                }
                                            }
                                            js1Var2.D(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        uo7 uo7Var = new uo7(context);
                        uo7Var.getContent().addView(linearLayout2, sye.c(-2.0f, -1));
                        vo7Var.y0(uo7Var);
                        LinearLayout i10 = ep9.i(context, 1);
                        LinearLayout i11 = ep9.i(context, 0);
                        i10.addView(i11, sye.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = wtb.i6;
                        fg0 f0 = wtb.f0(wtb.v0(i12, stbVar), 1, -1);
                        qub M = uub.M(i12);
                        imageView.setBackground(f0);
                        uub.j(imageView, f0, null, M, stbVar);
                        int i13 = wtb.G6;
                        uub.s(imageView, i13, stbVar, PorterDuff.Mode.SRC_IN);
                        d5f.a(imageView);
                        i11.addView(imageView, sye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        bf0 bf0Var2 = new bf0(context);
                        bf0Var2.setRoundRadius(pl.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            bf0Var2.q(er5.p(b4d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(bf0Var2, sye.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, sye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(pl.o());
                        uub.X(textView, i13, stbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, sye.o(-1, -2));
                        textView.setText(qf6.M0(2131742802, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            uub.X(textView2, wtb.z6, stbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, sye.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: a85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = i2;
                                vo7 vo7Var2 = vo7Var;
                                switch (b6) {
                                    case 0:
                                        js1 js1Var = vo7Var2.h1;
                                        if (1 < vo7Var2.i1.size() && 1 != js1Var.getCurrentPosition()) {
                                            for (View view2 : js1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pl.v1(view2);
                                                }
                                            }
                                            js1Var.D(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        js1 js1Var2 = vo7Var2.h1;
                                        if (vo7Var2.i1.size() > 0 && js1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : js1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pl.v1(view3);
                                                }
                                            }
                                            js1Var2.D(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = t85.F(context, qf6.M0(2131742666, null), stbVar);
                        String C = t85.C(((r85) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = qf6.V(null, null, 2131742531, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = qf6.V(null, null, 2131742532, objArr2);
                        }
                        F.addView(t85.b(context, w, V, null, null, stbVar), sye.o(-1, -2));
                        linearLayout4.addView(F, sye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = t85.F(context, qf6.M0(2131742842, null), stbVar);
                        for (r85 r85Var : list) {
                            if (r85Var.b == null || r85Var.d != null) {
                                str = null;
                                i3 = 2131742537;
                            } else {
                                i3 = 2131742788;
                                str = null;
                            }
                            F2.addView(t85.b(context, qf6.M0(i3, str), qf6.V(str, str, 2131742532, t85.C(r85Var.a)), t85.a(-r85Var.e), r85Var.d, stbVar), sye.o(-1, -2));
                        }
                        linearLayout4.addView(F2, sye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        sk3 sk3Var = new sk3(context, (byte) 2);
                        sk3Var.setFillViewport(false);
                        sk3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(sk3Var, sye.o(-1, -2));
                        uo7 uo7Var2 = new uo7(context);
                        uo7Var2.getContent().addView(linearLayout5, sye.c(-2.0f, -1));
                        vo7Var.y0(uo7Var2);
                        LinearLayout i14 = ep9.i(context, 1);
                        TextView v2 = t85.v(context, null, 14, stbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new ze6(pl.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(qf6.V(null, null, 2131742754, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        uub.X(v2, wtb.z6, stbVar);
                        i14.addView(v2, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
                        b61 b61Var = new b61(stbVar, context, true);
                        b61Var.setRoundRadius(24);
                        b61Var.e();
                        b61Var.setText(qf6.M0(2131742778, null));
                        linearLayout6.addView(b61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                        b61 i15 = zzb.i(24, stbVar, context, true);
                        i15.setText(qf6.M0(z ? 2131742627 : 2131742803, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, sye.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        vo7Var.A0(i14);
                        final byte b6 = 1;
                        final byte b7 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final t85 t85Var3 = t85Var;
                        final b85 b85Var = new b85(p85Var, zArr2, i15, b61Var, t85Var3, vo7Var, zArr, stbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: c85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b7;
                                b85 b85Var2 = b85Var;
                                switch (b8) {
                                    case 0:
                                        b85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        b85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        b61Var.setOnClickListener(new View.OnClickListener() { // from class: c85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b6;
                                b85 b85Var2 = b85Var;
                                switch (b8) {
                                    case 0:
                                        b85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        b85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final n85 n85Var = new n85(zArr, p85Var, vo7Var, b6);
                        long j2 = i9;
                        long j3 = s85Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        p85Var.r = new vl4(vo7Var, (byte) 27);
                        final byte b8 = 0;
                        vo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b9 = b8;
                                v96 v96Var2 = v96Var;
                                p85 p85Var2 = p85Var;
                                t85 t85Var4 = t85Var3;
                                Runnable runnable = n85Var;
                                boolean[] zArr3 = zArr;
                                n85 n85Var2 = (n85) runnable;
                                switch (b9) {
                                    case 0:
                                        zArr3[0] = true;
                                        pl.r(n85Var2);
                                        t85Var4.u(p85Var2);
                                        if (v96Var2 != null) {
                                            v96Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        pl.r(n85Var2);
                                        t85Var4.u(p85Var2);
                                        if (v96Var2 != null) {
                                            v96Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        vo7Var.show();
                        pl.f3(n85Var, max);
                        z82 z82Var = new z82(zArr, p85Var, zArr2, i15, z, D, v2, vo7Var, stbVar);
                        WalletEngine2 walletEngine2 = t85Var3.b.b;
                        if (!p85Var.n && !t85Var3.i(p85Var) && t85Var3.A(p85Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(s85Var, new tt(t85Var3, p85Var, z82Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(s85Var, new p((Object) t85Var3, (Object) p85Var, (Object) z82Var, (byte) 21));
                                break;
                            }
                        } else {
                            z82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final t85 t85Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(p85Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            vo7 vo7Var2 = new vo7(context, stbVar, new View[0]);
                            vo7Var2.z0(wtb.v0(wtb.a7, stbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = en4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            uub.s(k, wtb.G6, stbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = wtb.i6;
                            fg0 f02 = wtb.f0(wtb.v0(i16, stbVar), 1, -1);
                            qub M2 = uub.M(i16);
                            k.setBackground(f02);
                            uub.j(k, f02, null, M2, stbVar);
                            k.setContentDescription(qf6.M0(2131751998, null));
                            k.setOnClickListener(new jg3(p85Var, vo7Var2, (byte) 22));
                            linearLayout8.addView(k, sye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            bf0 bf0Var3 = new bf0(context);
                            bf0Var3.setRoundRadius(pl.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                bf0Var3.q(er5.p(b4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(bf0Var3, sye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = t85.v(context, qf6.M0(2131742626, null), 18, stbVar);
                            v3.setTypeface(pl.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, sye.o(-1, -2));
                            TextView v4 = t85.v(context, pl.K0(tonconnectsession2.manifest.url, false), 14, stbVar);
                            int i17 = wtb.z6;
                            uub.X(v4, i17, stbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, sye.o(-1, -2));
                            linearLayout8.addView(linearLayout9, sye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, sye.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(pl.M(20.0f), pl.M(16.0f), pl.M(20.0f), pl.M(16.0f));
                            int M3 = pl.M(16.0f);
                            int i18 = wtb.d6;
                            ShapeDrawable b0 = wtb.b0(M3, wtb.v0(i18, stbVar));
                            qub M4 = uub.M(i18);
                            linearLayout10.setBackground(b0);
                            uub.j(linearLayout10, b0, M4, null, stbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = qf6.M0(2131742818, null);
                                i4 = 16;
                            }
                            TextView v5 = t85.v(context, M0, i4, stbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = t85.v(context, qf6.M0(2131742625, null), 14, stbVar);
                                v6.setGravity(3);
                                v6.setTypeface(pl.o());
                                uub.X(v6, wtb.L6, stbVar);
                                linearLayout10.addView(v6, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -2;
                                i6 = -1;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = t85.v(context, "!", 12, stbVar);
                                v7.setTypeface(pl.o());
                                v7.setTextColor(-1);
                                int M5 = pl.M(8.0f);
                                int i19 = wtb.q7;
                                ShapeDrawable b02 = wtb.b0(M5, wtb.v0(i19, stbVar));
                                qub M6 = uub.M(i19);
                                v7.setBackground(b02);
                                uub.j(v7, b02, M6, null, stbVar);
                                linearLayout11.addView(v7, sye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = t85.v(context, qf6.M0(2131742819, null), 14, stbVar);
                                v8.setGravity(3);
                                v8.setTypeface(pl.o());
                                i5 = -2;
                                i6 = -1;
                                linearLayout11.addView(v8, sye.o(-1, -2));
                                linearLayout10.addView(linearLayout11, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, sye.o(i6, i5));
                            if (equals2) {
                                v5.setOnClickListener(new vz4(jSONObject, vo7Var2, stbVar, (byte) 3));
                            }
                            sk3 sk3Var2 = new sk3(context, (byte) 1);
                            sk3Var2.addView(linearLayout10);
                            linearLayout7.addView(sk3Var2, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            uo7 uo7Var3 = new uo7(context);
                            uo7Var3.getContent().addView(linearLayout7, sye.c(-2.0f, -1));
                            vo7Var2.y0(uo7Var3);
                            LinearLayout i20 = ep9.i(context, 1);
                            if (equals2) {
                                TextView v9 = t85.v(context, qf6.M0(2131742644, null), 14, stbVar);
                                v9.setGravity(3);
                                uub.X(v9, i17, stbVar);
                                i20.addView(v9, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                            b61 b61Var2 = new b61(stbVar, context, true);
                            b61Var2.setRoundRadius(24);
                            b61Var2.e();
                            b61Var2.setText(qf6.M0(2131752562, null));
                            b61 i21 = zzb.i(24, stbVar, context, true);
                            i21.setText(qf6.M0(2131742627, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(b61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, sye.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            vo7Var2.A0(i20);
                            byte b9 = 1;
                            vo7Var2.x0 = new gu(p85Var, b9);
                            ph4 ph4Var = new ph4((Object) sk3Var2, (Object) p85Var, (Object) i21, (byte) 16);
                            sk3Var2.getViewTreeObserver().addOnScrollChangedListener(new kd(ph4Var, b9));
                            final byte b10 = 0;
                            sk3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new e85(ph4Var, b10));
                            final f85 f85Var = new f85(i21, b61Var2, t85Var4, p85Var, vo7Var2, stbVar, ph4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: g85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    f85 f85Var2 = f85Var;
                                    switch (b11) {
                                        case 0:
                                            f85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            f85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            b61Var2.setOnClickListener(new View.OnClickListener() { // from class: g85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    f85 f85Var2 = f85Var;
                                    switch (b112) {
                                        case 0:
                                            f85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            f85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final n85 n85Var2 = new n85(zArr3, p85Var, vo7Var2, b10);
                            p85Var.r = new vl4(vo7Var2, (byte) 27);
                            final byte b12 = 1;
                            vo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d85
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b92 = b12;
                                    v96 v96Var2 = v96Var;
                                    p85 p85Var2 = p85Var;
                                    t85 t85Var42 = t85Var4;
                                    Runnable runnable = n85Var2;
                                    boolean[] zArr32 = zArr3;
                                    n85 n85Var22 = (n85) runnable;
                                    switch (b92) {
                                        case 0:
                                            zArr32[0] = true;
                                            pl.r(n85Var22);
                                            t85Var42.u(p85Var2);
                                            if (v96Var2 != null) {
                                                v96Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            pl.r(n85Var22);
                                            t85Var42.u(p85Var2);
                                            if (v96Var2 != null) {
                                                v96Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            vo7Var2.show();
                            pl.f3(n85Var2, Math.max(0L, i9 - t85Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            t85Var4.u(p85Var);
                            c41.c0(t85.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    c41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                k11 k11Var = (k11) obj5;
                ah7 ah7Var = (ah7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (k11Var != null) {
                    k11Var.b();
                }
                if (user2 != null) {
                    ah7Var.j4(user2, false, false);
                    ah7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                da6 da6Var = (da6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = da6Var.a;
                da6Var.h = -1;
                if (!da6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        da6Var.c();
                        if (da6Var.a()) {
                            da6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i8);
                                    i8++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(da6Var.b).getCurrentTime()) {
                                        if (da6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            da6Var.c();
                                            t85.q(da6Var.a, da6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new v96(da6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            ob7 ob7Var = new ob7((Object) da6Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            da6Var.i = ob7Var;
                            pl.f3(ob7Var, 500L);
                            break;
                        } else {
                            da6Var.c();
                            if (da6Var.a()) {
                                c41.c0(qf6.M0(2131742549, null));
                                break;
                            }
                        }
                    }
                } else {
                    da6Var.c();
                    break;
                }
                break;
            case 3:
                jic jicVar = (jic) obj4;
                g43 g43Var = (g43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((qd) obj5).dismiss();
                if (tL_error3 != null) {
                    jicVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            g43Var.c(context2, new r33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new o48(new oo1(jicVar, context2, i7, b3)));
                            break;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            pl.e3(new s55(jicVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                        jicVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                b61 b61Var3 = (b61) obj6;
                ly0 ly0Var = (ly0) obj5;
                View view = (View) obj4;
                sn2 sn2Var = (sn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                b61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = ly0Var.E;
                    if (tL_error4 != null) {
                        op8.u(frameLayout, ly0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new c41(frameLayout, ly0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new c41(ly0Var.E, ly0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder o = zt2.o("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        ve4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = b3d.a(sn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            jd4 jd4Var = new jd4(applicationContext, r35.c);
                            String str8 = (String) sn2Var.e;
                            fdd fddVar = jd4Var.i;
                            ybe ybeVar = new ybe(fddVar, str8, "/tg-wear-auth/token", a);
                            fddVar.b.d(0, ybeVar);
                            lnd.a(ybeVar, lj5.f).addOnSuccessListener(new k2a(sn2Var, b61Var3, b2)).addOnFailureListener(new z2d(b61Var3, b4));
                            ly0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ve4.g(e4, true);
                            new c41(ly0Var.E, ly0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ z75(b61 b61Var, ly0 ly0Var, int i, View view, sn2 sn2Var) {
        this.c = b61Var;
        this.d = ly0Var;
        this.b = i;
        this.e = view;
        this.f = sn2Var;
    }

    public /* synthetic */ z75(da6 da6Var, String str, String str2, String str3, int i) {
        this.c = da6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ z75(Context context, int i, c cVar, stb stbVar, v96 v96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = stbVar;
        this.f = v96Var;
    }

    public /* synthetic */ z75(LaunchActivity launchActivity, k11 k11Var, ah7 ah7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = k11Var;
        this.e = ah7Var;
        this.b = i;
        this.f = user;
    }
}
