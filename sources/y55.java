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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y55 implements kfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y55(ie ieVar, kfc kfcVar, vk0 vk0Var, Context context, int i) {
        this.d = ieVar;
        this.e = kfcVar;
        this.f = vk0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v52 */
    @Override // kfc
    public final void a(Object obj, Object obj2) {
        s65 s65Var;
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
        byte b2 = 3;
        int i7 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i8 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                wqb wqbVar = (wqb) obj4;
                final u76 u76Var = (u76) obj3;
                final o65 o65Var = (o65) obj;
                String str2 = (String) obj2;
                if (o65Var != null) {
                    int i9 = o65Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = o65Var.a;
                    String str3 = o65Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || rha.w || rha.B || aec.t0 != i7) {
                            cVar.g.u(o65Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c C = c.C(i7);
                        s65 s65Var2 = C.g;
                        r65 r65Var = o65Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final ym7 ym7Var = new ym7(context, wqbVar, new View[0]);
                        ym7Var.F0(brb.v0(brb.a7, wqbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        df0 df0Var = new df0(context);
                        df0Var.setRoundRadius(hm.L(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            s65Var = s65Var2;
                            i = i7;
                            z = equals;
                            df0Var.q(ep5.p(r0d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            s65Var = s65Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(df0Var, dve.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = s65.v(context, nd6.V(null, null, z ? 2131742815 : 2131742814, tonconnectsession2.manifest.name), 20, wqbVar);
                        v.setTypeface(hm.o());
                        linearLayout2.addView(v, dve.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String J0 = hm.J0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(J0)) {
                            linearLayout2.addView(s65.g(context, J0, wqbVar), dve.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        kuc kucVar = new kuc(context, R.drawable.wallet_card_info, 24);
                        kucVar.getCardHolderView().setMaxLines(2);
                        kucVar.getCardHolderView().setSingleLine(false);
                        List<q65> list = r65Var.b;
                        long j = r65Var.c;
                        kucVar.setCardHolder(gwc.a0(((q65) list.get(0)).a));
                        kucVar.getBalanceView().setText(s65.j(j));
                        kucVar.getUsdBalanceView().setText(C.q(j, false));
                        linearLayout2.addView(kucVar, dve.o(-1, -2));
                        final byte b4 = 0;
                        kucVar.setCardOnClickListener(new View.OnClickListener() { // from class: z55
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                ym7 ym7Var2 = ym7Var;
                                switch (b5) {
                                    case 0:
                                        is1 is1Var = ym7Var2.l1;
                                        if (1 < ym7Var2.m1.size() && 1 != is1Var.getCurrentPosition()) {
                                            for (View view2 : is1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    hm.t1(view2);
                                                }
                                            }
                                            is1Var.F(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        is1 is1Var2 = ym7Var2.l1;
                                        if (ym7Var2.m1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : is1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    hm.t1(view3);
                                                }
                                            }
                                            is1Var2.F(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        xm7 xm7Var = new xm7(context);
                        xm7Var.getContent().addView(linearLayout2, dve.c(-2.0f, -1));
                        ym7Var.E0(xm7Var);
                        LinearLayout j2 = mk9.j(context, 1);
                        LinearLayout j3 = mk9.j(context, 0);
                        j2.addView(j3, dve.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = brb.i6;
                        hg0 f0 = brb.f0(brb.v0(i10, wqbVar), 1, -1);
                        wrb M = asb.M(i10);
                        imageView.setBackground(f0);
                        asb.j(imageView, f0, null, M, wqbVar);
                        int i11 = brb.G6;
                        asb.s(imageView, i11, wqbVar, PorterDuff.Mode.SRC_IN);
                        s1f.a(imageView);
                        j3.addView(imageView, dve.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        df0 df0Var2 = new df0(context);
                        df0Var2.setRoundRadius(hm.L(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            df0Var2.q(ep5.p(r0d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(df0Var2, dve.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, dve.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(hm.o());
                        asb.X(textView, i11, wqbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, dve.o(-1, -2));
                        textView.setText(nd6.M0(2131742786, null));
                        if (TextUtils.isEmpty(J0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            asb.X(textView2, brb.z6, wqbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, dve.o(-1, -2));
                            textView2.setText(J0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: z55
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                ym7 ym7Var2 = ym7Var;
                                switch (b5) {
                                    case 0:
                                        is1 is1Var = ym7Var2.l1;
                                        if (1 < ym7Var2.m1.size() && 1 != is1Var.getCurrentPosition()) {
                                            for (View view2 : is1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    hm.t1(view2);
                                                }
                                            }
                                            is1Var.F(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        is1 is1Var2 = ym7Var2.l1;
                                        if (ym7Var2.m1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : is1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    hm.t1(view3);
                                                }
                                            }
                                            is1Var2.F(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = s65.F(context, nd6.M0(2131742650, null), wqbVar);
                        String C2 = s65.C(((q65) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C2;
                            objArr[i2] = valueOf;
                            V = nd6.V(null, null, 2131742574, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C2;
                            V = nd6.V(null, null, 2131742575, objArr2);
                        }
                        F.addView(s65.b(context, w, V, null, null, wqbVar), dve.o(-1, -2));
                        linearLayout4.addView(F, dve.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = s65.F(context, nd6.M0(2131742826, null), wqbVar);
                        for (q65 q65Var : list) {
                            if (q65Var.b == null || q65Var.d != null) {
                                str = null;
                                i3 = 2131742580;
                            } else {
                                i3 = 2131742772;
                                str = null;
                            }
                            F2.addView(s65.b(context, nd6.M0(i3, str), nd6.V(str, str, 2131742575, s65.C(q65Var.a)), s65.a(-q65Var.e), q65Var.d, wqbVar), dve.o(-1, -2));
                        }
                        linearLayout4.addView(F2, dve.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        ak3 ak3Var = new ak3(context, (byte) 2);
                        ak3Var.setFillViewport(false);
                        ak3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(ak3Var, dve.o(-1, -2));
                        xm7 xm7Var2 = new xm7(context);
                        xm7Var2.getContent().addView(linearLayout5, dve.c(-2.0f, -1));
                        ym7Var.E0(xm7Var2);
                        LinearLayout j4 = mk9.j(context, 1);
                        TextView v2 = s65.v(context, null, 14, wqbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xc6(hm.L(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(nd6.V(null, null, 2131742738, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        asb.X(v2, brb.z6, wqbVar);
                        j4.addView(v2, dve.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(16.0f));
                        c61 c61Var = new c61(wqbVar, context, true);
                        c61Var.setRoundRadius(24);
                        c61Var.e();
                        c61Var.setText(nd6.M0(2131742762, null));
                        linearLayout6.addView(c61Var, dve.m(1.0f, 0, 44, 0, 6, 0));
                        c61 i12 = yqb.i(24, wqbVar, context, true);
                        i12.setText(nd6.M0(z ? 2131742611 : 2131742787, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, dve.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        ym7Var.G0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final s65 s65Var3 = s65Var;
                        final a65 a65Var = new a65(o65Var, zArr2, i12, c61Var, s65Var3, ym7Var, zArr, wqbVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: b65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                a65 a65Var2 = a65Var;
                                switch (b7) {
                                    case 0:
                                        a65Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        a65Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        c61Var.setOnClickListener(new View.OnClickListener() { // from class: b65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                a65 a65Var2 = a65Var;
                                switch (b7) {
                                    case 0:
                                        a65Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        a65Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final m65 m65Var = new m65(zArr, o65Var, ym7Var, b5);
                        long j5 = i9;
                        long j6 = r65Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        o65Var.r = new qi4(ym7Var, (byte) 28);
                        final byte b7 = 0;
                        ym7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: c65
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                u76 u76Var2 = u76Var;
                                o65 o65Var2 = o65Var;
                                s65 s65Var4 = s65Var3;
                                Runnable runnable = m65Var;
                                boolean[] zArr3 = zArr;
                                m65 m65Var2 = (m65) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        hm.r(m65Var2);
                                        s65Var4.u(o65Var2);
                                        if (u76Var2 != null) {
                                            u76Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        hm.r(m65Var2);
                                        s65Var4.u(o65Var2);
                                        if (u76Var2 != null) {
                                            u76Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ym7Var.show();
                        hm.d3(m65Var, max);
                        m82 m82Var = new m82(zArr, o65Var, zArr2, i12, z, C, v2, ym7Var, wqbVar);
                        WalletEngine2 walletEngine2 = s65Var3.b.b;
                        if (!o65Var.n && !s65Var3.i(o65Var) && s65Var3.A(o65Var) && walletEngine2 != null) {
                            byte b8 = 21;
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(r65Var, new gu(s65Var3, o65Var, m82Var, b8));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(r65Var, new p(s65Var3, o65Var, m82Var, b8));
                                break;
                            }
                        } else {
                            m82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final s65 s65Var4 = c.C(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(o65Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            ym7 ym7Var2 = new ym7(context, wqbVar, new View[0]);
                            ym7Var2.F0(brb.v0(brb.a7, wqbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = te4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            asb.s(k, brb.G6, wqbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = brb.i6;
                            hg0 f02 = brb.f0(brb.v0(i13, wqbVar), 1, -1);
                            wrb M2 = asb.M(i13);
                            k.setBackground(f02);
                            asb.j(k, f02, null, M2, wqbVar);
                            k.setContentDescription(nd6.M0(2131751974, null));
                            k.setOnClickListener(new sf3(o65Var, ym7Var2, (byte) 22));
                            linearLayout8.addView(k, dve.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            df0 df0Var3 = new df0(context);
                            df0Var3.setRoundRadius(hm.L(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                df0Var3.q(ep5.p(r0d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(df0Var3, dve.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = s65.v(context, nd6.M0(2131742610, null), 18, wqbVar);
                            v3.setTypeface(hm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, dve.o(-1, -2));
                            TextView v4 = s65.v(context, hm.J0(tonconnectsession2.manifest.url, false), 14, wqbVar);
                            int i14 = brb.z6;
                            asb.X(v4, i14, wqbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, dve.o(-1, -2));
                            linearLayout8.addView(linearLayout9, dve.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, dve.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(hm.L(20.0f), hm.L(16.0f), hm.L(20.0f), hm.L(16.0f));
                            int L = hm.L(16.0f);
                            int i15 = brb.d6;
                            ShapeDrawable b0 = brb.b0(L, brb.v0(i15, wqbVar));
                            wrb M3 = asb.M(i15);
                            linearLayout10.setBackground(b0);
                            asb.j(linearLayout10, b0, M3, null, wqbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = nd6.M0(2131742802, null);
                                i4 = 16;
                            }
                            TextView v5 = s65.v(context, M0, i4, wqbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = s65.v(context, nd6.M0(2131742609, null), 14, wqbVar);
                                v6.setGravity(3);
                                v6.setTypeface(hm.o());
                                asb.X(v6, brb.L6, wqbVar);
                                linearLayout10.addView(v6, dve.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = s65.v(context, "!", 12, wqbVar);
                                v7.setTypeface(hm.o());
                                v7.setTextColor(-1);
                                int L2 = hm.L(8.0f);
                                int i16 = brb.q7;
                                ShapeDrawable b02 = brb.b0(L2, brb.v0(i16, wqbVar));
                                wrb M4 = asb.M(i16);
                                v7.setBackground(b02);
                                asb.j(v7, b02, M4, null, wqbVar);
                                linearLayout11.addView(v7, dve.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = s65.v(context, nd6.M0(2131742803, null), 14, wqbVar);
                                v8.setGravity(3);
                                v8.setTypeface(hm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, dve.o(-1, -2));
                                linearLayout10.addView(linearLayout11, dve.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, dve.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new ey4(jSONObject, ym7Var2, wqbVar, (byte) 3));
                            }
                            ak3 ak3Var2 = new ak3(context, (byte) 1);
                            ak3Var2.addView(linearLayout10);
                            linearLayout7.addView(ak3Var2, dve.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            xm7 xm7Var3 = new xm7(context);
                            xm7Var3.getContent().addView(linearLayout7, dve.c(-2.0f, -1));
                            ym7Var2.E0(xm7Var3);
                            LinearLayout j7 = mk9.j(context, 1);
                            if (equals2) {
                                TextView v9 = s65.v(context, nd6.M0(2131742628, null), 14, wqbVar);
                                v9.setGravity(3);
                                asb.X(v9, i14, wqbVar);
                                j7.addView(v9, dve.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                            c61 c61Var2 = new c61(wqbVar, context, true);
                            c61Var2.setRoundRadius(24);
                            c61Var2.e();
                            c61Var2.setText(nd6.M0(2131752538, null));
                            c61 i17 = yqb.i(24, wqbVar, context, true);
                            i17.setText(nd6.M0(2131742611, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(c61Var2, dve.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, dve.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            ym7Var2.G0(j7);
                            byte b9 = 1;
                            ym7Var2.z0 = new tu(o65Var, b9);
                            wf4 wf4Var = new wf4((Object) ak3Var2, (Object) o65Var, (Object) i17, (byte) 17);
                            ak3Var2.getViewTreeObserver().addOnScrollChangedListener(new ce(wf4Var, b9));
                            final byte b10 = 0;
                            ak3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new d65(wf4Var, b10));
                            final e65 e65Var = new e65(i17, c61Var2, s65Var4, o65Var, ym7Var2, wqbVar, wf4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: f65
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    e65 e65Var2 = e65Var;
                                    switch (b11) {
                                        case 0:
                                            e65Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            e65Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            c61Var2.setOnClickListener(new View.OnClickListener() { // from class: f65
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    e65 e65Var2 = e65Var;
                                    switch (b112) {
                                        case 0:
                                            e65Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            e65Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final m65 m65Var2 = new m65(zArr3, o65Var, ym7Var2, b10);
                            o65Var.r = new qi4(ym7Var2, (byte) 28);
                            final byte b12 = 1;
                            ym7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: c65
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b12;
                                    u76 u76Var2 = u76Var;
                                    o65 o65Var2 = o65Var;
                                    s65 s65Var42 = s65Var4;
                                    Runnable runnable = m65Var2;
                                    boolean[] zArr32 = zArr3;
                                    m65 m65Var22 = (m65) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            hm.r(m65Var22);
                                            s65Var42.u(o65Var2);
                                            if (u76Var2 != null) {
                                                u76Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            hm.r(m65Var22);
                                            s65Var42.u(o65Var2);
                                            if (u76Var2 != null) {
                                                u76Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            ym7Var2.show();
                            hm.d3(m65Var2, Math.max(0L, i9 - s65Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            s65Var4.u(o65Var);
                            d41.c0(s65.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    d41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                l11 l11Var = (l11) obj5;
                ye7 ye7Var = (ye7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (l11Var != null) {
                    l11Var.b();
                }
                if (user2 != null) {
                    ye7Var.j4(user2, false, false);
                    ye7Var.g3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                c86 c86Var = (c86) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = c86Var.a;
                c86Var.h = -1;
                if (!c86Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        c86Var.c();
                        if (c86Var.a()) {
                            c86.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(c86Var.b).getCurrentTime()) {
                                        if (c86Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            c86Var.c();
                                            s65.q(c86Var.a, c86Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new u76(c86Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            o97 o97Var = new o97((Object) c86Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            c86Var.i = o97Var;
                            hm.d3(o97Var, 500L);
                            break;
                        } else {
                            c86Var.c();
                            if (c86Var.a()) {
                                d41.c0(nd6.M0(2131742592, null));
                                break;
                            }
                        }
                    }
                } else {
                    c86Var.c();
                    break;
                }
                break;
            case 3:
                kfc kfcVar = (kfc) obj4;
                vk0 vk0Var = (vk0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ie) obj5).dismiss();
                if (tL_error3 != null) {
                    kfcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            vk0Var.c(context2, new z23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new x18(new po1(kfcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            hm.c3(new z35(kfcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                        kfcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                c61 c61Var3 = (c61) obj6;
                my0 my0Var = (my0) obj5;
                View view = (View) obj4;
                hn2 hn2Var = (hn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = my0Var.F;
                    if (tL_error4 != null) {
                        um8.u(frameLayout, my0Var.J0, tL_error4, false);
                        break;
                    } else {
                        new d41(frameLayout, my0Var.J0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d41(my0Var.F, my0Var.J0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = ht2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        fd4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = szc.a(hn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            tb4 tb4Var = new tb4(applicationContext, y15.c);
                            String str8 = (String) hn2Var.e;
                            x9d x9dVar = tb4Var.i;
                            r8e r8eVar = new r8e(x9dVar, str8, "/tg-wear-auth/token", a);
                            x9dVar.b.d(0, r8eVar);
                            zjd.a(r8eVar, jh5.f).addOnSuccessListener(new sz9(hn2Var, c61Var3, (byte) 27)).addOnFailureListener(new qzc(c61Var3, b3));
                            my0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            fd4.g(e4, true);
                            new d41(my0Var.F, my0Var.J0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ y55(c61 c61Var, my0 my0Var, int i, View view, hn2 hn2Var) {
        this.c = c61Var;
        this.d = my0Var;
        this.b = i;
        this.e = view;
        this.f = hn2Var;
    }

    public /* synthetic */ y55(c86 c86Var, String str, String str2, String str3, int i) {
        this.c = c86Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ y55(Context context, int i, c cVar, wqb wqbVar, u76 u76Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = wqbVar;
        this.f = u76Var;
    }

    public /* synthetic */ y55(LaunchActivity launchActivity, l11 l11Var, ye7 ye7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = l11Var;
        this.e = ye7Var;
        this.b = i;
        this.f = user;
    }
}
