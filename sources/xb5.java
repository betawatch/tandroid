// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class xb5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, cyb cybVar) {
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        linearLayout.addView(mf0Var, l3f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = ib5.v(context, charSequence, 20, cybVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, l3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = wlc.p(user);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), l3f.o(-1, 12));
            return;
        }
        linearLayout.addView(ib5.g(context, "@" + p, cybVar), l3f.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(jr7 jr7Var, wb5 wb5Var) {
        jr7Var.c0 = false;
        jr7Var.x0 = new qu(wb5Var, (byte) 2);
        jr7Var.setOnDismissListener(new o1(wb5Var, (byte) 23));
        jr7Var.show();
        bm.g3(new si4(wb5Var, jr7Var, (byte) 23), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final cyb cybVar, ub5 ub5Var) {
        String M0;
        int i2;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final jr7 jr7Var = new jr7(context, cybVar, new View[0]);
        jr7Var.z0(gyb.u0(gyb.U6, cybVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ki6.V(null, null, 2131742749, wlc.r(user)), cybVar);
        LinearLayout i3 = ss9.i(context, 1);
        i3.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i4 = gyb.X5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i4, cybVar));
        ezb M2 = izb.M(i4);
        i3.setBackground(Y);
        izb.j(i3, Y, M2, null, cybVar);
        TextView v = ib5.v(context, ki6.M0(equals ? 2131742543 : 2131742737, null), 14, cybVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        izb.X(v, equals ? gyb.F6 : gyb.k7, cybVar);
        i3.addView(v, l3f.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = ki6.M0(2131742736, null);
            i2 = 16;
        }
        TextView v2 = ib5.v(context, M0, i2, cybVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i3.addView(v2, l3f.o(-1, -2));
        tb5 tb5Var = new tb5(context, uv7.q5);
        tb5Var.addView(i3);
        linearLayout.addView(tb5Var, l3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        ir7 ir7Var = new ir7(context);
        ir7Var.getContent().addView(linearLayout, l3f.c(-2.0f, -1));
        jr7Var.y0(ir7Var);
        LinearLayout i5 = ss9.i(context, 1);
        if (equals) {
            TextView v3 = ib5.v(context, ki6.M0(2131742562, null), 14, cybVar);
            v3.setGravity(3);
            izb.X(v3, gyb.t6, cybVar);
            i5.addView(v3, l3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(cybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(ki6.M0(2131752564, null));
        final o61 i6 = n4c.i(24, cybVar, context, true);
        i6.setText(ki6.M0(2131742545, null));
        linearLayout2.addView(o61Var, l3f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, l3f.m(1.0f, 0, 44, 6, 0, 0));
        i5.addView(linearLayout2);
        jr7Var.A0(i5);
        final wb5 wb5Var = new wb5(jr7Var, ub5Var);
        final pj4 pj4Var = new pj4(wb5Var, i6, o61Var, (byte) 18);
        wb5Var.g = pj4Var;
        o61Var.setOnClickListener(new mb5(wb5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() { // from class: sb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final wb5 wb5Var2 = wb5Var;
                if (wb5Var2.a() || wb5Var2.d) {
                    return;
                }
                wb5Var2.d = true;
                final o61 o61Var2 = i6;
                o61Var2.setLoading(true);
                final pj4 pj4Var2 = pj4Var;
                pj4Var2.run();
                final int i7 = i;
                final jr7 jr7Var2 = jr7Var;
                final cyb cybVar2 = cybVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final TLRPC.User user2 = user;
                final c cVar = D;
                final byte[] bArr2 = bArr;
                cVar.F(true, false, false, new vmc() { // from class: ob5
                    @Override // vmc
                    public final void a(Object obj, Object obj2) {
                        wb5 wb5Var3 = wb5Var2;
                        o61 o61Var3 = o61Var2;
                        jr7 jr7Var3 = jr7Var2;
                        cyb cybVar3 = cybVar2;
                        pj4 pj4Var3 = pj4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i8 = i7;
                        TLRPC.User user3 = user2;
                        JSONObject jSONObject3 = jSONObject2;
                        b95 b95Var = (b95) obj;
                        String str4 = (String) obj2;
                        if (wb5Var3.e) {
                            return;
                        }
                        if (b95Var == null || str4 != null) {
                            wb5Var3.d = false;
                            o61Var3.setLoading(false);
                            if (str4 != null) {
                                m41.d0(str4, jr7Var3.E, cybVar3);
                            }
                            pj4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                            Utilities.e.b(new kl0(b95Var.b(), str3, bArr3, jSONObject3, "bot" + user3.id, ConnectionsManager.getInstance(i8).getCurrentTime(), wb5Var3, cVar2, (byte) 2));
                            return;
                        }
                        m41.c0(ki6.M0(2131742416, null));
                        wb5Var3.d = false;
                        if (!wb5Var3.f) {
                            wb5Var3.f = true;
                            wb5Var3.b.a();
                        }
                        if (wb5Var3.e) {
                            return;
                        }
                        wb5Var3.a.dismiss();
                    }
                });
            }
        });
        b(jr7Var, wb5Var);
        pj4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final hb5 hb5Var, final String str, final byte[] bArr, final cyb cybVar, ub5 ub5Var) {
        final c D = c.D(i);
        char c = 0;
        final jr7 jr7Var = new jr7(context, cybVar, new View[0]);
        jr7Var.z0(gyb.u0(gyb.U6, cybVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ki6.V(null, null, 2131742748, wlc.r(user)), cybVar);
        y1d y1dVar = new y1d(context, R.drawable.wallet_card_info, 24);
        y1dVar.getCardHolderView().setMaxLines(2);
        y1dVar.getCardHolderView().setSingleLine(false);
        List<gb5> list = hb5Var.b;
        y1dVar.setCardHolder(v3d.b0(((gb5) list.get(0)).a));
        jo balanceView = y1dVar.getBalanceView();
        long j = hb5Var.c;
        balanceView.setText(ib5.j(j));
        y1dVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(y1dVar, l3f.o(-1, -2));
        LinearLayout F = ib5.F(context, ki6.M0(2131742760, null), cybVar);
        for (gb5 gb5Var : list) {
            String M0 = ki6.M0((gb5Var.b == null || gb5Var.d != null) ? 2131742452 : 2131742706, null);
            Object[] objArr = new Object[1];
            objArr[c] = ib5.C(gb5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(ib5.b(context, M0, ki6.V(null, null, 2131742447, objArr), ib5.a(-gb5Var.e), gb5Var.d, cybVar), l3f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        tb5 tb5Var = new tb5(context, uv7.O3);
        tb5Var.addView(linearLayout3);
        linearLayout.addView(tb5Var, l3f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        ir7 ir7Var = new ir7(context);
        ir7Var.getContent().addView(linearLayout, l3f.c(-2.0f, -1));
        jr7Var.y0(ir7Var);
        LinearLayout i2 = ss9.i(context, 1);
        TextView v = ib5.v(context, null, 14, cybVar);
        izb.X(v, gyb.t6, cybVar);
        i2.addView(v, l3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(cybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(ki6.M0(2131742696, null));
        linearLayout4.addView(o61Var, l3f.m(1.0f, 0, 44, 0, 6, 0));
        final o61 i3 = n4c.i(24, cybVar, context, true);
        i3.setText(ki6.M0(2131742721, null));
        linearLayout4.addView(i3, l3f.m(1.0f, 0, 44, 6, 0, 0));
        i2.addView(linearLayout4);
        jr7Var.A0(i2);
        final wb5 wb5Var = new wb5(jr7Var, ub5Var);
        final int[] iArr = {0};
        final kb5 kb5Var = new kb5(wb5Var, i3, iArr, o61Var);
        Runnable[] runnableArr = {new cg7((Object) wb5Var, (Object) iArr, (Object) v, (Object) kb5Var, (Object) D, (Object) hb5Var, (byte) 16)};
        lb5 lb5Var = new lb5(iArr, D, hb5Var, runnableArr, (byte) 0);
        uv7.f(i).a(lb5Var, uv7.e4);
        wb5Var.h = new f33(i, (Object) lb5Var, (byte) 15);
        wb5Var.g = kb5Var;
        o61Var.setOnClickListener(new mb5(wb5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() { // from class: nb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final wb5 wb5Var2 = wb5.this;
                if (wb5Var2.a() || wb5Var2.d) {
                    return;
                }
                int i4 = iArr[0];
                final int i5 = i;
                final cyb cybVar2 = cybVar;
                if (i4 == 2) {
                    m1d.P0(i5, cybVar2, context);
                    return;
                }
                if (i4 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    final hb5 hb5Var2 = hb5Var;
                    long j2 = hb5Var2.a;
                    if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                        m41.c0(ki6.M0(2131742415, null));
                        wb5Var2.d = false;
                        if (!wb5Var2.f) {
                            wb5Var2.f = true;
                            wb5Var2.b.a();
                        }
                        if (wb5Var2.e) {
                            return;
                        }
                        wb5Var2.a.dismiss();
                        return;
                    }
                    wb5Var2.d = true;
                    o61 o61Var2 = i3;
                    o61Var2.setLoading(true);
                    kb5 kb5Var2 = kb5Var;
                    kb5Var2.run();
                    final jr7 jr7Var2 = jr7Var;
                    final qv0 qv0Var = new qv0(wb5Var2, o61Var2, jr7Var2, cybVar2, kb5Var2, (byte) 7);
                    final c cVar = D;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final TLRPC.User user2 = user;
                    cVar.F(true, false, false, new vmc() { // from class: pb5
                        @Override // vmc
                        public final void a(Object obj, Object obj2) {
                            final wb5 wb5Var3 = wb5.this;
                            qv0 qv0Var2 = qv0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final hb5 hb5Var3 = hb5Var2;
                            final TLRPC.User user3 = user2;
                            final int i6 = i5;
                            final jr7 jr7Var3 = jr7Var2;
                            final cyb cybVar3 = cybVar2;
                            b95 b95Var = (b95) obj;
                            String str4 = (String) obj2;
                            if (wb5Var3.e) {
                                return;
                            }
                            if (b95Var == null || str4 != null) {
                                qv0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    qv0Var2.a(ki6.M0(2131742416, null));
                                    return;
                                } else {
                                    final b95 b = b95Var.b();
                                    Utilities.e.b(new Runnable() { // from class: qb5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final b95 b95Var2 = b95.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = xb5.f(b95Var2, str5, bArr4);
                                            final wb5 wb5Var4 = wb5Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final hb5 hb5Var4 = hb5Var3;
                                            final TLRPC.User user4 = user3;
                                            final int i7 = i6;
                                            final c cVar3 = cVar2;
                                            final jr7 jr7Var4 = jr7Var3;
                                            final cyb cybVar4 = cybVar3;
                                            bm.f3(new Runnable() { // from class: rb5
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    wb5 wb5Var5 = wb5.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    b95 b95Var3 = b95Var2;
                                                    hb5 hb5Var5 = hb5Var4;
                                                    TLRPC.User user5 = user4;
                                                    int i8 = i7;
                                                    c cVar4 = cVar3;
                                                    jr7 jr7Var5 = jr7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    cyb cybVar5 = cybVar4;
                                                    try {
                                                        if (!wb5Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(b95Var3, hb5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new jb5(i8, cVar4, jr7Var5, wb5Var5, str6, bArr5, bArr6, cybVar5));
                                                        }
                                                    } finally {
                                                        b95Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            m41.c0(ki6.M0(2131742416, null));
                            wb5Var3.d = false;
                            if (!wb5Var3.f) {
                                wb5Var3.f = true;
                                wb5Var3.b.a();
                            }
                            if (wb5Var3.e) {
                                return;
                            }
                            wb5Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(jr7Var, wb5Var);
        runnableArr[0].run();
    }

    public static TL_wallet.tonConnectSession e() {
        TL_wallet.tonConnectSession tonconnectsession = new TL_wallet.tonConnectSession();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        tonconnectsession.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        tonconnectsession.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return tonconnectsession;
    }

    public static byte[] f(b95 b95Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(b95Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }
}
