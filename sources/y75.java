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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y75 implements jic {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y75(pd pdVar, jic jicVar, f43 f43Var, Context context, int i) {
        this.d = pdVar;
        this.e = jicVar;
        this.f = f43Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // jic
    public final void a(Object obj, Object obj2) {
        s85 s85Var;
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
                final u96 u96Var = (u96) obj3;
                final o85 o85Var = (o85) obj;
                String str2 = (String) obj2;
                if (o85Var != null) {
                    int i9 = o85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = o85Var.a;
                    String str3 = o85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || mka.v || mka.A || ygc.t0 != i7) {
                            cVar.g.u(o85Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        s85 s85Var2 = D.g;
                        r85 r85Var = o85Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
                        vo7Var.z0(xtb.v0(xtb.a7, stbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        af0 af0Var = new af0(context);
                        af0Var.setRoundRadius(ol.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            s85Var = s85Var2;
                            i = i7;
                            z = equals;
                            af0Var.q(dr5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            s85Var = s85Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(af0Var, tye.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = s85.v(context, pf6.V(null, null, z ? 2131742833 : 2131742832, tonconnectsession2.manifest.name), 20, stbVar);
                        v.setTypeface(ol.o());
                        linearLayout2.addView(v, tye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = ol.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(s85.g(context, K0, stbVar), tye.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        lxc lxcVar = new lxc(context, R.drawable.wallet_card_info, 24);
                        lxcVar.getCardHolderView().setMaxLines(2);
                        lxcVar.getCardHolderView().setSingleLine(false);
                        List<q85> list = r85Var.b;
                        long j = r85Var.c;
                        lxcVar.setCardHolder(hzc.a0(((q85) list.get(0)).a));
                        lxcVar.getBalanceView().setText(s85.j(j));
                        lxcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(lxcVar, tye.o(-1, -2));
                        final byte b5 = 0;
                        lxcVar.setCardOnClickListener(new View.OnClickListener() { // from class: z75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = b5;
                                vo7 vo7Var2 = vo7Var;
                                switch (b6) {
                                    case 0:
                                        is1 is1Var = vo7Var2.h1;
                                        if (1 < vo7Var2.i1.size() && 1 != is1Var.getCurrentPosition()) {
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
                                        is1 is1Var2 = vo7Var2.h1;
                                        if (vo7Var2.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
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
                        uo7 uo7Var = new uo7(context);
                        uo7Var.getContent().addView(linearLayout2, tye.c(-2.0f, -1));
                        vo7Var.y0(uo7Var);
                        LinearLayout j2 = dn9.j(context, 1);
                        LinearLayout j3 = dn9.j(context, 0);
                        j2.addView(j3, tye.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = xtb.i6;
                        eg0 f0 = xtb.f0(xtb.v0(i10, stbVar), 1, -1);
                        rub M = vub.M(i10);
                        imageView.setBackground(f0);
                        vub.j(imageView, f0, null, M, stbVar);
                        int i11 = xtb.G6;
                        vub.s(imageView, i11, stbVar, PorterDuff.Mode.SRC_IN);
                        e5f.a(imageView);
                        j3.addView(imageView, tye.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        af0 af0Var2 = new af0(context);
                        af0Var2.setRoundRadius(ol.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            af0Var2.q(dr5.p(b4d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(af0Var2, tye.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, tye.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(ol.o());
                        vub.X(textView, i11, stbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, tye.o(-1, -2));
                        textView.setText(pf6.M0(2131742804, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            vub.X(textView2, xtb.z6, stbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, tye.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: z75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = i2;
                                vo7 vo7Var2 = vo7Var;
                                switch (b6) {
                                    case 0:
                                        is1 is1Var = vo7Var2.h1;
                                        if (1 < vo7Var2.i1.size() && 1 != is1Var.getCurrentPosition()) {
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
                                        is1 is1Var2 = vo7Var2.h1;
                                        if (vo7Var2.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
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
                        LinearLayout F = s85.F(context, pf6.M0(2131742668, null), stbVar);
                        String C = s85.C(((q85) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = pf6.V(null, null, 2131742533, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = pf6.V(null, null, 2131742534, objArr2);
                        }
                        F.addView(s85.b(context, w, V, null, null, stbVar), tye.o(-1, -2));
                        linearLayout4.addView(F, tye.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = s85.F(context, pf6.M0(2131742844, null), stbVar);
                        for (q85 q85Var : list) {
                            if (q85Var.b == null || q85Var.d != null) {
                                str = null;
                                i3 = 2131742539;
                            } else {
                                i3 = 2131742790;
                                str = null;
                            }
                            F2.addView(s85.b(context, pf6.M0(i3, str), pf6.V(str, str, 2131742534, s85.C(q85Var.a)), s85.a(-q85Var.e), q85Var.d, stbVar), tye.o(-1, -2));
                        }
                        linearLayout4.addView(F2, tye.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        rk3 rk3Var = new rk3(context, (byte) 2);
                        rk3Var.setFillViewport(false);
                        rk3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(rk3Var, tye.o(-1, -2));
                        uo7 uo7Var2 = new uo7(context);
                        uo7Var2.getContent().addView(linearLayout5, tye.c(-2.0f, -1));
                        vo7Var.y0(uo7Var2);
                        LinearLayout j4 = dn9.j(context, 1);
                        TextView v2 = s85.v(context, null, 14, stbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new ye6(ol.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(pf6.V(null, null, 2131742756, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        vub.X(v2, xtb.z6, stbVar);
                        j4.addView(v2, tye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
                        a61 a61Var = new a61(stbVar, context, true);
                        a61Var.setRoundRadius(24);
                        a61Var.e();
                        a61Var.setText(pf6.M0(2131742780, null));
                        linearLayout6.addView(a61Var, tye.m(1.0f, 0, 44, 0, 6, 0));
                        a61 i12 = utb.i(24, stbVar, context, true);
                        i12.setText(pf6.M0(z ? 2131742629 : 2131742805, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, tye.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        vo7Var.A0(j4);
                        final byte b6 = 1;
                        final byte b7 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final s85 s85Var3 = s85Var;
                        final a85 a85Var = new a85(o85Var, zArr2, i12, a61Var, s85Var3, vo7Var, zArr, stbVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: b85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b7;
                                a85 a85Var2 = a85Var;
                                switch (b8) {
                                    case 0:
                                        a85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        a85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        a61Var.setOnClickListener(new View.OnClickListener() { // from class: b85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b6;
                                a85 a85Var2 = a85Var;
                                switch (b8) {
                                    case 0:
                                        a85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        a85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final m85 m85Var = new m85(zArr, o85Var, vo7Var, b6);
                        long j5 = i9;
                        long j6 = r85Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        o85Var.r = new vl4(vo7Var, (byte) 27);
                        final byte b8 = 0;
                        vo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: c85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b9 = b8;
                                u96 u96Var2 = u96Var;
                                o85 o85Var2 = o85Var;
                                s85 s85Var4 = s85Var3;
                                Runnable runnable = m85Var;
                                boolean[] zArr3 = zArr;
                                m85 m85Var2 = (m85) runnable;
                                switch (b9) {
                                    case 0:
                                        zArr3[0] = true;
                                        ol.r(m85Var2);
                                        s85Var4.u(o85Var2);
                                        if (u96Var2 != null) {
                                            u96Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        ol.r(m85Var2);
                                        s85Var4.u(o85Var2);
                                        if (u96Var2 != null) {
                                            u96Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        vo7Var.show();
                        ol.e3(m85Var, max);
                        y82 y82Var = new y82(zArr, o85Var, zArr2, i12, z, D, v2, vo7Var, stbVar);
                        WalletEngine2 walletEngine2 = s85Var3.b.b;
                        if (!o85Var.n && !s85Var3.i(o85Var) && s85Var3.A(o85Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(r85Var, new st(s85Var3, o85Var, y82Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(r85Var, new p((Object) s85Var3, (Object) o85Var, (Object) y82Var, (byte) 21));
                                break;
                            }
                        } else {
                            y82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final s85 s85Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(o85Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            vo7 vo7Var2 = new vo7(context, stbVar, new View[0]);
                            vo7Var2.z0(xtb.v0(xtb.a7, stbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = jg4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            vub.s(k, xtb.G6, stbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = xtb.i6;
                            eg0 f02 = xtb.f0(xtb.v0(i13, stbVar), 1, -1);
                            rub M2 = vub.M(i13);
                            k.setBackground(f02);
                            vub.j(k, f02, null, M2, stbVar);
                            k.setContentDescription(pf6.M0(2131751998, null));
                            k.setOnClickListener(new ig3(o85Var, vo7Var2, (byte) 22));
                            linearLayout8.addView(k, tye.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            af0 af0Var3 = new af0(context);
                            af0Var3.setRoundRadius(ol.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                af0Var3.q(dr5.p(b4d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(af0Var3, tye.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = s85.v(context, pf6.M0(2131742628, null), 18, stbVar);
                            v3.setTypeface(ol.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, tye.o(-1, -2));
                            TextView v4 = s85.v(context, ol.K0(tonconnectsession2.manifest.url, false), 14, stbVar);
                            int i14 = xtb.z6;
                            vub.X(v4, i14, stbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, tye.o(-1, -2));
                            linearLayout8.addView(linearLayout9, tye.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, tye.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
                            int M3 = ol.M(16.0f);
                            int i15 = xtb.d6;
                            ShapeDrawable b0 = xtb.b0(M3, xtb.v0(i15, stbVar));
                            rub M4 = vub.M(i15);
                            linearLayout10.setBackground(b0);
                            vub.j(linearLayout10, b0, M4, null, stbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = pf6.M0(2131742820, null);
                                i4 = 16;
                            }
                            TextView v5 = s85.v(context, M0, i4, stbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = s85.v(context, pf6.M0(2131742627, null), 14, stbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ol.o());
                                vub.X(v6, xtb.L6, stbVar);
                                linearLayout10.addView(v6, tye.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -2;
                                i6 = -1;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = s85.v(context, "!", 12, stbVar);
                                v7.setTypeface(ol.o());
                                v7.setTextColor(-1);
                                int M5 = ol.M(8.0f);
                                int i16 = xtb.q7;
                                ShapeDrawable b02 = xtb.b0(M5, xtb.v0(i16, stbVar));
                                rub M6 = vub.M(i16);
                                v7.setBackground(b02);
                                vub.j(v7, b02, M6, null, stbVar);
                                linearLayout11.addView(v7, tye.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = s85.v(context, pf6.M0(2131742821, null), 14, stbVar);
                                v8.setGravity(3);
                                v8.setTypeface(ol.o());
                                i5 = -2;
                                i6 = -1;
                                linearLayout11.addView(v8, tye.o(-1, -2));
                                linearLayout10.addView(linearLayout11, tye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, tye.o(i6, i5));
                            if (equals2) {
                                v5.setOnClickListener(new uz4(jSONObject, vo7Var2, stbVar, (byte) 3));
                            }
                            rk3 rk3Var2 = new rk3(context, (byte) 1);
                            rk3Var2.addView(linearLayout10);
                            linearLayout7.addView(rk3Var2, tye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            uo7 uo7Var3 = new uo7(context);
                            uo7Var3.getContent().addView(linearLayout7, tye.c(-2.0f, -1));
                            vo7Var2.y0(uo7Var3);
                            LinearLayout j7 = dn9.j(context, 1);
                            if (equals2) {
                                TextView v9 = s85.v(context, pf6.M0(2131742646, null), 14, stbVar);
                                v9.setGravity(3);
                                vub.X(v9, i14, stbVar);
                                j7.addView(v9, tye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                            a61 a61Var2 = new a61(stbVar, context, true);
                            a61Var2.setRoundRadius(24);
                            a61Var2.e();
                            a61Var2.setText(pf6.M0(2131752562, null));
                            a61 i17 = utb.i(24, stbVar, context, true);
                            i17.setText(pf6.M0(2131742629, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(a61Var2, tye.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, tye.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            vo7Var2.A0(j7);
                            byte b9 = 1;
                            vo7Var2.x0 = new fu(o85Var, b9);
                            ph4 ph4Var = new ph4((Object) rk3Var2, (Object) o85Var, (Object) i17, (byte) 16);
                            rk3Var2.getViewTreeObserver().addOnScrollChangedListener(new jd(ph4Var, b9));
                            final byte b10 = 0;
                            rk3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new d85(ph4Var, b10));
                            final e85 e85Var = new e85(i17, a61Var2, s85Var4, o85Var, vo7Var2, stbVar, ph4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: f85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    e85 e85Var2 = e85Var;
                                    switch (b11) {
                                        case 0:
                                            e85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            e85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            a61Var2.setOnClickListener(new View.OnClickListener() { // from class: f85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    e85 e85Var2 = e85Var;
                                    switch (b112) {
                                        case 0:
                                            e85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            e85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final m85 m85Var2 = new m85(zArr3, o85Var, vo7Var2, b10);
                            o85Var.r = new vl4(vo7Var2, (byte) 27);
                            final byte b12 = 1;
                            vo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: c85
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b92 = b12;
                                    u96 u96Var2 = u96Var;
                                    o85 o85Var2 = o85Var;
                                    s85 s85Var42 = s85Var4;
                                    Runnable runnable = m85Var2;
                                    boolean[] zArr32 = zArr3;
                                    m85 m85Var22 = (m85) runnable;
                                    switch (b92) {
                                        case 0:
                                            zArr32[0] = true;
                                            ol.r(m85Var22);
                                            s85Var42.u(o85Var2);
                                            if (u96Var2 != null) {
                                                u96Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            ol.r(m85Var22);
                                            s85Var42.u(o85Var2);
                                            if (u96Var2 != null) {
                                                u96Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            vo7Var2.show();
                            ol.e3(m85Var2, Math.max(0L, i9 - s85Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            s85Var4.u(o85Var);
                            b41.c0(s85.h("display signing data", e));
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
                zg7 zg7Var = (zg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (j11Var != null) {
                    j11Var.b();
                }
                if (user2 != null) {
                    zg7Var.h4(user2, false, false);
                    zg7Var.e3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                ca6 ca6Var = (ca6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ca6Var.a;
                ca6Var.h = -1;
                if (!ca6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ca6Var.c();
                        if (ca6Var.a()) {
                            ca6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ca6Var.b).getCurrentTime()) {
                                        if (ca6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            ca6Var.c();
                                            s85.q(ca6Var.a, ca6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new u96(ca6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            ob7 ob7Var = new ob7((Object) ca6Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            ca6Var.i = ob7Var;
                            ol.e3(ob7Var, 500L);
                            break;
                        } else {
                            ca6Var.c();
                            if (ca6Var.a()) {
                                b41.c0(pf6.M0(2131742551, null));
                                break;
                            }
                        }
                    }
                } else {
                    ca6Var.c();
                    break;
                }
                break;
            case 3:
                jic jicVar = (jic) obj4;
                f43 f43Var = (f43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((pd) obj5).dismiss();
                if (tL_error3 != null) {
                    jicVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            f43Var.c(context2, new q33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new o48(new qo1(jicVar, context2, i7, b3)));
                            break;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            ol.d3(new r55(jicVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                        jicVar.a(null, e3.getMessage());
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
                        op8.u(frameLayout, ky0Var.H0, tL_error4, false);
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
                        ve4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = b3d.a(rn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            jd4 jd4Var = new jd4(applicationContext, q35.c);
                            String str8 = (String) rn2Var.e;
                            gdd gddVar = jd4Var.i;
                            zbe zbeVar = new zbe(gddVar, str8, "/tg-wear-auth/token", a);
                            gddVar.b.d(0, zbeVar);
                            mnd.a(zbeVar, kj5.f).addOnSuccessListener(new k2a(rn2Var, a61Var3, b2)).addOnFailureListener(new z2d(a61Var3, b4));
                            ky0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ve4.g(e4, true);
                            new b41(ky0Var.E, ky0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ y75(a61 a61Var, ky0 ky0Var, int i, View view, rn2 rn2Var) {
        this.c = a61Var;
        this.d = ky0Var;
        this.b = i;
        this.e = view;
        this.f = rn2Var;
    }

    public /* synthetic */ y75(ca6 ca6Var, String str, String str2, String str3, int i) {
        this.c = ca6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ y75(Context context, int i, c cVar, stb stbVar, u96 u96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = stbVar;
        this.f = u96Var;
    }

    public /* synthetic */ y75(LaunchActivity launchActivity, j11 j11Var, zg7 zg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j11Var;
        this.e = zg7Var;
        this.b = i;
        this.f = user;
    }
}
