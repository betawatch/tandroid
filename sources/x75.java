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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x75 implements iic {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x75(pd pdVar, iic iicVar, f43 f43Var, Context context, int i) {
        this.d = pdVar;
        this.e = iicVar;
        this.f = f43Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // iic
    public final void a(Object obj, Object obj2) {
        r85 r85Var;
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
                rtb rtbVar = (rtb) obj4;
                final t96 t96Var = (t96) obj3;
                final n85 n85Var = (n85) obj;
                String str2 = (String) obj2;
                if (n85Var != null) {
                    int i9 = n85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = n85Var.a;
                    String str3 = n85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || lka.v || lka.A || xgc.t0 != i7) {
                            cVar.g.u(n85Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        r85 r85Var2 = D.g;
                        q85 q85Var = n85Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final uo7 uo7Var = new uo7(context, rtbVar, new View[0]);
                        uo7Var.z0(wtb.v0(wtb.a7, rtbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        af0 af0Var = new af0(context);
                        af0Var.setRoundRadius(ol.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            r85Var = r85Var2;
                            i = i7;
                            z = equals;
                            af0Var.q(cr5.p(a4d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            r85Var = r85Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(af0Var, sye.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = r85.v(context, of6.V(null, null, z ? 2131742833 : 2131742832, tonconnectsession2.manifest.name), 20, rtbVar);
                        v.setTypeface(ol.o());
                        linearLayout2.addView(v, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = ol.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(r85.g(context, K0, rtbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        kxc kxcVar = new kxc(context, R.drawable.wallet_card_info, 24);
                        kxcVar.getCardHolderView().setMaxLines(2);
                        kxcVar.getCardHolderView().setSingleLine(false);
                        List<p85> list = q85Var.b;
                        long j = q85Var.c;
                        kxcVar.setCardHolder(gzc.a0(((p85) list.get(0)).a));
                        kxcVar.getBalanceView().setText(r85.j(j));
                        kxcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(kxcVar, sye.o(-1, -2));
                        final byte b5 = 0;
                        kxcVar.setCardOnClickListener(new View.OnClickListener() { // from class: y75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = b5;
                                uo7 uo7Var2 = uo7Var;
                                switch (b6) {
                                    case 0:
                                        is1 is1Var = uo7Var2.h1;
                                        if (1 < uo7Var2.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                            for (View view2 : is1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    ol.u1(view2);
                                                }
                                            }
                                            is1Var.D(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        is1 is1Var2 = uo7Var2.h1;
                                        if (uo7Var2.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : is1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    ol.u1(view3);
                                                }
                                            }
                                            is1Var2.D(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        to7 to7Var = new to7(context);
                        to7Var.getContent().addView(linearLayout2, sye.c(-2.0f, -1));
                        uo7Var.y0(to7Var);
                        LinearLayout j2 = cn9.j(context, 1);
                        LinearLayout j3 = cn9.j(context, 0);
                        j2.addView(j3, sye.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = wtb.i6;
                        eg0 f0 = wtb.f0(wtb.v0(i10, rtbVar), 1, -1);
                        qub M = uub.M(i10);
                        imageView.setBackground(f0);
                        uub.j(imageView, f0, null, M, rtbVar);
                        int i11 = wtb.G6;
                        uub.s(imageView, i11, rtbVar, PorterDuff.Mode.SRC_IN);
                        d5f.a(imageView);
                        j3.addView(imageView, sye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        af0 af0Var2 = new af0(context);
                        af0Var2.setRoundRadius(ol.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            af0Var2.q(cr5.p(a4d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(af0Var2, sye.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, sye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(ol.o());
                        uub.X(textView, i11, rtbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, sye.o(-1, -2));
                        textView.setText(of6.M0(2131742804, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            uub.X(textView2, wtb.z6, rtbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, sye.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: y75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = i2;
                                uo7 uo7Var2 = uo7Var;
                                switch (b6) {
                                    case 0:
                                        is1 is1Var = uo7Var2.h1;
                                        if (1 < uo7Var2.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                            for (View view2 : is1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    ol.u1(view2);
                                                }
                                            }
                                            is1Var.D(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        is1 is1Var2 = uo7Var2.h1;
                                        if (uo7Var2.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : is1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    ol.u1(view3);
                                                }
                                            }
                                            is1Var2.D(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = r85.F(context, of6.M0(2131742668, null), rtbVar);
                        String C = r85.C(((p85) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = of6.V(null, null, 2131742533, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = of6.V(null, null, 2131742534, objArr2);
                        }
                        F.addView(r85.b(context, w, V, null, null, rtbVar), sye.o(-1, -2));
                        linearLayout4.addView(F, sye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = r85.F(context, of6.M0(2131742844, null), rtbVar);
                        for (p85 p85Var : list) {
                            if (p85Var.b == null || p85Var.d != null) {
                                str = null;
                                i3 = 2131742539;
                            } else {
                                i3 = 2131742790;
                                str = null;
                            }
                            F2.addView(r85.b(context, of6.M0(i3, str), of6.V(str, str, 2131742534, r85.C(p85Var.a)), r85.a(-p85Var.e), p85Var.d, rtbVar), sye.o(-1, -2));
                        }
                        linearLayout4.addView(F2, sye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        rk3 rk3Var = new rk3(context, (byte) 2);
                        rk3Var.setFillViewport(false);
                        rk3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(rk3Var, sye.o(-1, -2));
                        to7 to7Var2 = new to7(context);
                        to7Var2.getContent().addView(linearLayout5, sye.c(-2.0f, -1));
                        uo7Var.y0(to7Var2);
                        LinearLayout j4 = cn9.j(context, 1);
                        TextView v2 = r85.v(context, null, 14, rtbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xe6(ol.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(of6.V(null, null, 2131742756, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        uub.X(v2, wtb.z6, rtbVar);
                        j4.addView(v2, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
                        a61 a61Var = new a61(rtbVar, context, true);
                        a61Var.setRoundRadius(24);
                        a61Var.e();
                        a61Var.setText(of6.M0(2131742780, null));
                        linearLayout6.addView(a61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
                        a61 i12 = ttb.i(24, rtbVar, context, true);
                        i12.setText(of6.M0(z ? 2131742629 : 2131742805, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, sye.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        uo7Var.A0(j4);
                        final byte b6 = 1;
                        final byte b7 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final r85 r85Var3 = r85Var;
                        final z75 z75Var = new z75(n85Var, zArr2, i12, a61Var, r85Var3, uo7Var, zArr, rtbVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: a85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b7;
                                z75 z75Var2 = z75Var;
                                switch (b8) {
                                    case 0:
                                        z75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        z75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        a61Var.setOnClickListener(new View.OnClickListener() { // from class: a85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b6;
                                z75 z75Var2 = z75Var;
                                switch (b8) {
                                    case 0:
                                        z75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        z75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final l85 l85Var = new l85(zArr, n85Var, uo7Var, b6);
                        long j5 = i9;
                        long j6 = q85Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        n85Var.r = new ul4(uo7Var, (byte) 27);
                        final byte b8 = 0;
                        uo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b9 = b8;
                                t96 t96Var2 = t96Var;
                                n85 n85Var2 = n85Var;
                                r85 r85Var4 = r85Var3;
                                Runnable runnable = l85Var;
                                boolean[] zArr3 = zArr;
                                l85 l85Var2 = (l85) runnable;
                                switch (b9) {
                                    case 0:
                                        zArr3[0] = true;
                                        ol.r(l85Var2);
                                        r85Var4.u(n85Var2);
                                        if (t96Var2 != null) {
                                            t96Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        ol.r(l85Var2);
                                        r85Var4.u(n85Var2);
                                        if (t96Var2 != null) {
                                            t96Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        uo7Var.show();
                        ol.e3(l85Var, max);
                        y82 y82Var = new y82(zArr, n85Var, zArr2, i12, z, D, v2, uo7Var, rtbVar);
                        WalletEngine2 walletEngine2 = r85Var3.b.b;
                        if (!n85Var.n && !r85Var3.i(n85Var) && r85Var3.A(n85Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(q85Var, new st(r85Var3, n85Var, y82Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(q85Var, new p((Object) r85Var3, (Object) n85Var, (Object) y82Var, (byte) 21));
                                break;
                            }
                        } else {
                            y82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final r85 r85Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(n85Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            uo7 uo7Var2 = new uo7(context, rtbVar, new View[0]);
                            uo7Var2.z0(wtb.v0(wtb.a7, rtbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = ig4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            uub.s(k, wtb.G6, rtbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = wtb.i6;
                            eg0 f02 = wtb.f0(wtb.v0(i13, rtbVar), 1, -1);
                            qub M2 = uub.M(i13);
                            k.setBackground(f02);
                            uub.j(k, f02, null, M2, rtbVar);
                            k.setContentDescription(of6.M0(2131751998, null));
                            k.setOnClickListener(new ig3(n85Var, uo7Var2, (byte) 22));
                            linearLayout8.addView(k, sye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            af0 af0Var3 = new af0(context);
                            af0Var3.setRoundRadius(ol.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                af0Var3.q(cr5.p(a4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(af0Var3, sye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = r85.v(context, of6.M0(2131742628, null), 18, rtbVar);
                            v3.setTypeface(ol.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, sye.o(-1, -2));
                            TextView v4 = r85.v(context, ol.K0(tonconnectsession2.manifest.url, false), 14, rtbVar);
                            int i14 = wtb.z6;
                            uub.X(v4, i14, rtbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, sye.o(-1, -2));
                            linearLayout8.addView(linearLayout9, sye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, sye.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
                            int M3 = ol.M(16.0f);
                            int i15 = wtb.d6;
                            ShapeDrawable b0 = wtb.b0(M3, wtb.v0(i15, rtbVar));
                            qub M4 = uub.M(i15);
                            linearLayout10.setBackground(b0);
                            uub.j(linearLayout10, b0, M4, null, rtbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = of6.M0(2131742820, null);
                                i4 = 16;
                            }
                            TextView v5 = r85.v(context, M0, i4, rtbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = r85.v(context, of6.M0(2131742627, null), 14, rtbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ol.o());
                                uub.X(v6, wtb.L6, rtbVar);
                                linearLayout10.addView(v6, sye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -2;
                                i6 = -1;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = r85.v(context, "!", 12, rtbVar);
                                v7.setTypeface(ol.o());
                                v7.setTextColor(-1);
                                int M5 = ol.M(8.0f);
                                int i16 = wtb.q7;
                                ShapeDrawable b02 = wtb.b0(M5, wtb.v0(i16, rtbVar));
                                qub M6 = uub.M(i16);
                                v7.setBackground(b02);
                                uub.j(v7, b02, M6, null, rtbVar);
                                linearLayout11.addView(v7, sye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = r85.v(context, of6.M0(2131742821, null), 14, rtbVar);
                                v8.setGravity(3);
                                v8.setTypeface(ol.o());
                                i5 = -2;
                                i6 = -1;
                                linearLayout11.addView(v8, sye.o(-1, -2));
                                linearLayout10.addView(linearLayout11, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, sye.o(i6, i5));
                            if (equals2) {
                                v5.setOnClickListener(new tz4(jSONObject, uo7Var2, rtbVar, (byte) 3));
                            }
                            rk3 rk3Var2 = new rk3(context, (byte) 1);
                            rk3Var2.addView(linearLayout10);
                            linearLayout7.addView(rk3Var2, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            to7 to7Var3 = new to7(context);
                            to7Var3.getContent().addView(linearLayout7, sye.c(-2.0f, -1));
                            uo7Var2.y0(to7Var3);
                            LinearLayout j7 = cn9.j(context, 1);
                            if (equals2) {
                                TextView v9 = r85.v(context, of6.M0(2131742646, null), 14, rtbVar);
                                v9.setGravity(3);
                                uub.X(v9, i14, rtbVar);
                                j7.addView(v9, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                            a61 a61Var2 = new a61(rtbVar, context, true);
                            a61Var2.setRoundRadius(24);
                            a61Var2.e();
                            a61Var2.setText(of6.M0(2131752562, null));
                            a61 i17 = ttb.i(24, rtbVar, context, true);
                            i17.setText(of6.M0(2131742629, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(a61Var2, sye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, sye.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            uo7Var2.A0(j7);
                            byte b9 = 1;
                            uo7Var2.x0 = new fu(n85Var, b9);
                            oh4 oh4Var = new oh4((Object) rk3Var2, (Object) n85Var, (Object) i17, (byte) 16);
                            rk3Var2.getViewTreeObserver().addOnScrollChangedListener(new jd(oh4Var, b9));
                            final byte b10 = 0;
                            rk3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new c85(oh4Var, b10));
                            final d85 d85Var = new d85(i17, a61Var2, r85Var4, n85Var, uo7Var2, rtbVar, oh4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: e85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    d85 d85Var2 = d85Var;
                                    switch (b11) {
                                        case 0:
                                            d85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            d85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            a61Var2.setOnClickListener(new View.OnClickListener() { // from class: e85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    d85 d85Var2 = d85Var;
                                    switch (b112) {
                                        case 0:
                                            d85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            d85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final l85 l85Var2 = new l85(zArr3, n85Var, uo7Var2, b10);
                            n85Var.r = new ul4(uo7Var2, (byte) 27);
                            final byte b12 = 1;
                            uo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b85
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b92 = b12;
                                    t96 t96Var2 = t96Var;
                                    n85 n85Var2 = n85Var;
                                    r85 r85Var42 = r85Var4;
                                    Runnable runnable = l85Var2;
                                    boolean[] zArr32 = zArr3;
                                    l85 l85Var22 = (l85) runnable;
                                    switch (b92) {
                                        case 0:
                                            zArr32[0] = true;
                                            ol.r(l85Var22);
                                            r85Var42.u(n85Var2);
                                            if (t96Var2 != null) {
                                                t96Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            ol.r(l85Var22);
                                            r85Var42.u(n85Var2);
                                            if (t96Var2 != null) {
                                                t96Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            uo7Var2.show();
                            ol.e3(l85Var2, Math.max(0L, i9 - r85Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            r85Var4.u(n85Var);
                            b41.c0(r85.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    b41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                j11 j11Var = (j11) obj5;
                yg7 yg7Var = (yg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (j11Var != null) {
                    j11Var.b();
                }
                if (user2 != null) {
                    yg7Var.h4(user2, false, false);
                    yg7Var.e3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                ba6 ba6Var = (ba6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ba6Var.a;
                ba6Var.h = -1;
                if (!ba6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ba6Var.c();
                        if (ba6Var.a()) {
                            ba6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ba6Var.b).getCurrentTime()) {
                                        if (ba6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            ba6Var.c();
                                            r85.q(ba6Var.a, ba6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new t96(ba6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            nb7 nb7Var = new nb7((Object) ba6Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            ba6Var.i = nb7Var;
                            ol.e3(nb7Var, 500L);
                            break;
                        } else {
                            ba6Var.c();
                            if (ba6Var.a()) {
                                b41.c0(of6.M0(2131742551, null));
                                break;
                            }
                        }
                    }
                } else {
                    ba6Var.c();
                    break;
                }
                break;
            case 3:
                iic iicVar = (iic) obj4;
                f43 f43Var = (f43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((pd) obj5).dismiss();
                if (tL_error3 != null) {
                    iicVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            f43Var.c(context2, new q33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new n48(new qo1(iicVar, context2, i7, b3)));
                            break;
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                            ol.d3(new q55(iicVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                        iicVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                a61 a61Var3 = (a61) obj6;
                ky0 ky0Var = (ky0) obj5;
                View view = (View) obj4;
                rn2 rn2Var = (rn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                a61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = ky0Var.E;
                    if (tL_error4 != null) {
                        np8.u(frameLayout, ky0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new b41(frameLayout, ky0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new b41(ky0Var.E, ky0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = wt2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        ue4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = a3d.a(rn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            id4 id4Var = new id4(applicationContext, p35.c);
                            String str8 = (String) rn2Var.e;
                            fdd fddVar = id4Var.i;
                            ybe ybeVar = new ybe(fddVar, str8, "/tg-wear-auth/token", a);
                            fddVar.b.d(0, ybeVar);
                            lnd.a(ybeVar, jj5.f).addOnSuccessListener(new j2a(rn2Var, a61Var3, b2)).addOnFailureListener(new y2d(a61Var3, b4));
                            ky0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ue4.g(e4, true);
                            new b41(ky0Var.E, ky0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ x75(a61 a61Var, ky0 ky0Var, int i, View view, rn2 rn2Var) {
        this.c = a61Var;
        this.d = ky0Var;
        this.b = i;
        this.e = view;
        this.f = rn2Var;
    }

    public /* synthetic */ x75(ba6 ba6Var, String str, String str2, String str3, int i) {
        this.c = ba6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ x75(Context context, int i, c cVar, rtb rtbVar, t96 t96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = rtbVar;
        this.f = t96Var;
    }

    public /* synthetic */ x75(LaunchActivity launchActivity, j11 j11Var, yg7 yg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j11Var;
        this.e = yg7Var;
        this.b = i;
        this.f = user;
    }
}
