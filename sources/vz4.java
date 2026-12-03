// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vz4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cy0 cy0Var;
        sl3 sl3Var;
        ly0 ly0Var;
        byte b = 6;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                yz4 yz4Var = (yz4) this.b;
                Context context = (Context) this.c;
                stb stbVar = (stb) this.d;
                if (yz4Var.w1.a == xj.a) {
                    new w4b(context, stbVar).show();
                    break;
                }
                break;
            case 1:
                i15 i15Var = (i15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                bi9 bi9Var = (bi9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    dy5 I = dy5.I(frameLayout, i15Var.H0, bi9Var);
                    bi9Var.b(I, new q05(Q, b4), new ph4((Object) i15Var, (Object) bi9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                l15 l15Var = (l15) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                l15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = qf6.M0(2131749324, null);
                alertDialog$Builder.a.U = pl.U2(qf6.M0(2131749325, null));
                alertDialog$Builder.j(qf6.M0(2131749326, null), new jw3(l15Var, (byte) 29));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                vo7 vo7Var = (vo7) this.c;
                stb stbVar2 = (stb) this.d;
                if (pl.g(jSONObject.optString("text"))) {
                    new c41(vo7Var.E, stbVar2).i(qf6.M0(2131742623, null)).j();
                    break;
                }
                break;
            case 4:
                aa8 aa8Var = (aa8) this.b;
                long[] jArr = (long[]) this.c;
                ly0 ly0Var2 = (ly0) this.d;
                aa8Var.a(Long.valueOf(jArr[0]));
                ly0Var2.dismiss();
                break;
            case 5:
                kh8 kh8Var = (kh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!kh8Var.F1) {
                    Runnable runnable = kh8Var.O1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    ko2 ko2Var = new ko2(context2, kh8Var.K1);
                    ko2Var.z0(kh8Var.E1.a, 2);
                    ko2Var.n1 = new ey(kh8Var, bitmap, b);
                    ko2Var.m1 = new x16(kh8Var, (byte) 1);
                    ko2Var.show();
                    break;
                }
                break;
            case 6:
                h96 h96Var = (h96) this.b;
                ly0 ly0Var3 = (ly0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (h96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h96Var.b));
                        if (ly0Var3 == null || (cy0Var = ly0Var3.c) == null) {
                            c41.j(eVar2).j();
                        } else {
                            new c41(cy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 7:
                gn6 gn6Var = (gn6) this.b;
                dy5 dy5Var = (dy5) this.c;
                gg7 gg7Var = (gg7) this.d;
                gn6Var.getClass();
                dy5Var.v();
                int i = gg7Var.a;
                if (gn6Var.c.getCurrentPosition() == gn6Var.w && (sl3Var = gn6Var.N) != null) {
                    sl3Var.Q4(i);
                    break;
                } else {
                    if (gn6Var.N == null) {
                        gn6Var.t0(null);
                    }
                    gn6Var.M = Integer.valueOf(i);
                    gn6Var.u0(gn6Var.w ? 1 : 0, true);
                    gn6Var.c.D(gn6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                q97 q97Var = (q97) this.b;
                v97 v97Var = (v97) this.c;
                v97 v97Var2 = (v97) this.d;
                w97 w97Var = q97Var.d0;
                y87 y87Var = w97Var.d;
                boolean z = y87Var.l;
                boolean z2 = !z;
                y87Var.l = z2;
                if (z) {
                    if (w97Var.y) {
                        y87Var.k = false;
                    }
                    w97Var.y = false;
                } else if (!y87Var.k) {
                    y87Var.k = true;
                    w97Var.y = true;
                }
                v97Var.a(z2, true);
                v97Var2.a(y87Var.k, true);
                q97Var.i();
                q97Var.l(true);
                break;
            case 9:
                eb7 eb7Var = (eb7) this.b;
                rj.Q((Context) this.c, eb7Var.s1, new bq6(eb7Var, (byte) 12), (stb) this.d, 0).W0();
                break;
            case 10:
                ly0[] ly0VarArr = (ly0[]) this.b;
                qic qicVar = (qic) this.c;
                String str = (String) this.d;
                ly0 ly0Var4 = ly0VarArr[0];
                if (ly0Var4 != null) {
                    ly0Var4.dismiss();
                    ly0VarArr[0] = null;
                    qicVar.a(str);
                    break;
                }
                break;
            case 11:
                b61 b61Var = (b61) this.b;
                ly0[] ly0VarArr2 = (ly0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!b61Var.R && (ly0Var = ly0VarArr2[0]) != null) {
                    ly0Var.dismiss();
                    ly0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                sgb sgbVar = (sgb) this.b;
                Context context3 = (Context) this.c;
                ac8 ac8Var = (ac8) this.d;
                if (!sgbVar.v1) {
                    Runnable runnable3 = sgbVar.E1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    ko2 ko2Var2 = new ko2(context3, sgbVar.A1);
                    sgbVar.N1 = ko2Var2;
                    ko2Var2.z0(sgbVar.u1.a, 2);
                    ko2Var2.n1 = new ey((qsa) sgbVar, (Object) ac8Var, (byte) 7);
                    ko2Var2.m1 = new ad0(sgbVar, ac8Var, b2);
                    ko2Var2.show();
                    break;
                }
                break;
            case 13:
                ib8 ib8Var = (ib8) this.b;
                qfb qfbVar = (qfb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ob8 ob8Var = ib8Var.x;
                ob8Var.z0(qfbVar, storyItem);
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    break;
                }
                break;
            case 14:
                ib8 ib8Var3 = (ib8) this.b;
                a8 a8Var = (a8) this.c;
                hib hibVar = (hib) this.d;
                a8Var.performHapticFeedback(3);
                c41 Y = c41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, pl.P2(qf6.M0(2131745645, null), -1, 0, new d78(ib8Var3, hibVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((wb8) this.b).z0((TLRPC.ChatFull) this.c, (ng5) this.d);
                break;
            case 16:
                oi8 oi8Var = (oi8) this.b;
                Context context4 = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                cx4 cx4Var = oi8Var.h;
                if (cx4Var == null) {
                    cx4 cx4Var2 = new cx4(context4, stbVar3, qf6.M0(2131743245, null), oi8Var.f);
                    oi8Var.h = cx4Var2;
                    cx4Var2.n(new v58(oi8Var, (byte) 25));
                    cx4Var = oi8Var.h;
                    cx4Var.l1 = oi8Var.n;
                }
                cx4Var.show();
                break;
            case 17:
                lz8 lz8Var = (lz8) this.b;
                dy5 dy5Var2 = (dy5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                dy5Var2.v();
                sla slaVar = lz8Var.a;
                gz8 gz8Var = new gz8(lz8Var, savedStarGift, b4);
                HashMap hashMap = pz8.W;
                slaVar.i(gz8Var, null);
                break;
            case 18:
                o3c o3cVar = (o3c) this.b;
                ur9 ur9Var = (ur9) this.c;
                vk9 vk9Var = (vk9) this.d;
                o3cVar.a();
                ur9Var.C(vk9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                sy9 sy9Var = (sy9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(sy9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((m8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                w8a w8aVar = (w8a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                dy5 dy5Var3 = (dy5) this.d;
                pv0 pv0Var = new pv0(w8aVar, (byte) 11);
                k9a k9aVar = w8aVar.b;
                new p04(pv0Var, k9aVar.getContext(), k9aVar.s, arrayList).show();
                dy5Var3.v();
                break;
            case 22:
                o2b o2bVar = (o2b) this.b;
                final ly0 ly0Var5 = (ly0) this.c;
                final b61 b61Var2 = (b61) this.d;
                ly0Var5.b0 = false;
                b61Var2.setLoading(true);
                o2bVar.a(new qic() { // from class: d3b
                    @Override // qic
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final b61 b61Var3 = b61Var2;
                        final ly0 ly0Var6 = ly0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pl.f3(new Runnable() { // from class: f3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            b61 b61Var4 = b61Var3;
                                            ly0 ly0Var7 = ly0Var6;
                                            switch (b7) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pl.f3(new Runnable() { // from class: f3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            b61 b61Var4 = b61Var3;
                                            ly0 ly0Var7 = ly0Var6;
                                            switch (b72) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                l2b l2bVar = (l2b) this.b;
                final ly0 ly0Var6 = (ly0) this.c;
                final b61 b61Var3 = (b61) this.d;
                ly0Var6.b0 = false;
                b61Var3.setLoading(true);
                l2bVar.a(new qic() { // from class: d3b
                    @Override // qic
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final b61 b61Var32 = b61Var3;
                        final ly0 ly0Var62 = ly0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pl.f3(new Runnable() { // from class: f3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            b61 b61Var4 = b61Var32;
                                            ly0 ly0Var7 = ly0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pl.f3(new Runnable() { // from class: f3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            b61 b61Var4 = b61Var32;
                                            ly0 ly0Var7 = ly0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                m9c m9cVar = (m9c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                nf6 nf6Var = (nf6) this.d;
                p9c p9cVar = m9cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p9cVar.q1;
                o9c o9cVar = p9cVar.D1;
                if (!TextUtils.equals(str2, nf6Var.f)) {
                    View view2 = o9cVar.d;
                    if (view2 == p9cVar.u1 || view2 == p9cVar.o1) {
                        p9cVar.r1 = p9cVar.q1;
                    }
                    k9c k9cVar = m9cVar.e;
                    String str3 = nf6Var.f;
                    p9cVar.q1 = str3;
                    k9cVar.setText(p9c.z0(p9c.E0(str3, null, null)));
                    o9cVar.D(p9cVar.m1 != null ? p9cVar.n1 : p9cVar.t1);
                    p9c.J0(p9cVar.q1);
                    p9cVar.N0();
                    break;
                }
                break;
            case 25:
                bt1 bt1Var = (bt1) this.b;
                zac zacVar = (zac) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = bt1Var.b;
                zacVar.J(j, true, false);
                TLRPC.Chat M0 = ah7.s1(bt1Var.a).M0(Long.valueOf(-j));
                c41.b0(bt1Var.c).K(R.raw.msg_translate, pl.U2(M0 != null ? oe2.V(M0) ? qf6.M0(2131743588, null) : qf6.M0(2131743586, null) : qf6.M0(2131743587, null)), qf6.M0(2131743523, null), new cac(bt1Var, zacVar, b4)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((ywc) this.b).y0((Context) this.c, (ira) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                dy5 dy5Var4 = (dy5) this.d;
                s63 s63Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(s63Var.f, str4)) {
                    s63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", s63Var.g()).apply();
                    } catch (Exception e2) {
                        ve4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    s63Var.b.W();
                }
                dy5Var4.v();
                break;
            default:
                szc szcVar = (szc) this.b;
                qd[] qdVarArr = (qd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                qdVarArr[0].dismiss();
                pl.g(szcVar.s);
                runnable5.run();
                break;
        }
    }
}
