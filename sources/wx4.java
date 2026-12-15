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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wx4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        my0 my0Var;
        om3 om3Var;
        vy0 vy0Var;
        byte b = 3;
        byte b2 = 12;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                xx4 xx4Var = (xx4) this.b;
                wu6 wu6Var = (wu6) this.c;
                zx4 zx4Var = (zx4) this.d;
                dy4 dy4Var = xx4Var.c;
                ArrayList arrayList = dy4Var.k0;
                if (arrayList.contains(wu6Var)) {
                    arrayList.remove(wu6Var);
                } else if (arrayList.size() + 1 > dy4Var.S) {
                    int i = -dy4Var.O;
                    dy4Var.O = i;
                    bm.D3(i, zx4Var, null);
                    gy0.E.a();
                    break;
                } else {
                    arrayList.add(wu6Var);
                }
                bm.Y3(dy4Var.d);
                dy4Var.k();
                break;
            case 1:
                j25 j25Var = (j25) this.b;
                Context context = (Context) this.c;
                cyb cybVar = (cyb) this.d;
                if (j25Var.w1.a == jk.a) {
                    new c9b(context, cybVar).show();
                    break;
                }
                break;
            case 2:
                s35 s35Var = (s35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                pl9 pl9Var = (pl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    v06 I = v06.I(frameLayout, s35Var.H0, pl9Var);
                    a35 a35Var = new a35(Q, b4);
                    long j = pl9Var.r + pl9Var.s;
                    j49 j49Var = new j49(a35Var, (byte) 18);
                    gk9 gk9Var = new gk9(pl9Var, a35Var, (byte) 10);
                    if (pl9Var.n > 0 && j > 0) {
                        String M0 = ki6.M0(2131750238, null);
                        String E = ki6.E(pl9Var.n, ' ');
                        int i2 = gyb.z8;
                        int i3 = gyb.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i2, i3, j49Var);
                        I.a(R.drawable.menu_gram_24, null, ki6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, gk9Var);
                        x45 x45Var = s35Var.A2;
                        if (x45Var == null) {
                            s35Var.N();
                            x45Var = new x45(s35Var.X0, u4e.l(s35Var.H0), s35Var.H0, bm.M(6.0f));
                            s35Var.A2 = x45Var;
                        }
                        if (!x45Var.d(pl9Var, pl9Var.getContent(), s35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        j49Var.run();
                        break;
                    } else {
                        gk9Var.run();
                        break;
                    }
                }
                break;
            case 3:
                v35 v35Var = (v35) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                v35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ki6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(ki6.M0(2131749300, null));
                alertDialog$Builder.j(ki6.M0(2131749301, null), new hx3(v35Var, (byte) 29));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 4:
                JSONObject jSONObject = (JSONObject) this.b;
                jr7 jr7Var = (jr7) this.c;
                cyb cybVar2 = (cyb) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new m41(jr7Var.E, cybVar2).i(ki6.M0(2131742542, null)).j();
                    break;
                }
                break;
            case 5:
                ud8 ud8Var = (ud8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                ud8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 6:
                bl8 bl8Var = (bl8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!bl8Var.m1) {
                    Runnable runnable = bl8Var.v1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    fp2 fp2Var = new fp2(context2, bl8Var.r1);
                    fp2Var.z0(bl8Var.l1.a, 2);
                    fp2Var.n1 = new oy((qwa) bl8Var, (Object) bitmap, (byte) 6);
                    fp2Var.m1 = new p46(bl8Var, (byte) 1);
                    fp2Var.show();
                    break;
                }
                break;
            case 7:
                cc6 cc6Var = (cc6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (cc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cc6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 8:
                bq6 bq6Var = (bq6) this.b;
                v06 v06Var = (v06) this.c;
                ti7 ti7Var = (ti7) this.d;
                bq6Var.getClass();
                v06Var.v();
                int i4 = ti7Var.a;
                if (bq6Var.c.getCurrentPosition() == bq6Var.w && (om3Var = bq6Var.N) != null) {
                    om3Var.R4(i4);
                    break;
                } else {
                    if (bq6Var.N == null) {
                        bq6Var.u0(null);
                    }
                    bq6Var.M = Integer.valueOf(i4);
                    bq6Var.v0(bq6Var.w ? 1 : 0, true);
                    bq6Var.c.E(bq6Var.w ? 1 : 0);
                    break;
                }
            case 9:
                zb7 zb7Var = (zb7) this.b;
                ec7 ec7Var = (ec7) this.c;
                ec7 ec7Var2 = (ec7) this.d;
                fc7 fc7Var = zb7Var.d0;
                hb7 hb7Var = fc7Var.d;
                boolean z = hb7Var.l;
                boolean z2 = !z;
                hb7Var.l = z2;
                if (z) {
                    if (fc7Var.y) {
                        hb7Var.k = false;
                    }
                    fc7Var.y = false;
                } else if (!hb7Var.k) {
                    hb7Var.k = true;
                    fc7Var.y = true;
                }
                ec7Var.a(z2, true);
                ec7Var2.a(hb7Var.k, true);
                zb7Var.i();
                zb7Var.l(true);
                break;
            case 10:
                rd7 rd7Var = (rd7) this.b;
                dk.Q((Context) this.c, rd7Var.s1, new ws6(rd7Var, b2), (cyb) this.d, 0).O2();
                break;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                cnc cncVar = (cnc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    cncVar.a(str);
                    break;
                }
                break;
            case 12:
                o61 o61Var = (o61) this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!o61Var.R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 13:
                dlb dlbVar = (dlb) this.b;
                Context context3 = (Context) this.c;
                tf8 tf8Var = (tf8) this.d;
                if (!dlbVar.c1) {
                    Runnable runnable3 = dlbVar.l1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    fp2 fp2Var2 = new fp2(context3, dlbVar.h1);
                    dlbVar.u1 = fp2Var2;
                    fp2Var2.z0(dlbVar.b1.a, 2);
                    fp2Var2.n1 = new oy((qwa) dlbVar, (Object) tf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(dlbVar, tf8Var, b);
                    fp2Var2.show();
                    break;
                }
                break;
            case 14:
                cf8 cf8Var = (cf8) this.b;
                bkb bkbVar = (bkb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                hf8 hf8Var = cf8Var.x;
                hf8Var.r0(bkbVar, storyItem);
                cf8 cf8Var2 = hf8Var.U0;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                    break;
                }
                break;
            case 15:
                cf8 cf8Var3 = (cf8) this.b;
                c8 c8Var = (c8) this.c;
                smb smbVar = (smb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.Q2(ki6.M0(2131745573, null), -1, 0, new k28(cf8Var3, smbVar, (byte) 20), null)).j();
                    break;
                }
                break;
            case 16:
                ((pf8) this.b).z0((TLRPC.ChatFull) this.c, (ej5) this.d);
                break;
            case 17:
                hm8 hm8Var = (hm8) this.b;
                Context context4 = (Context) this.c;
                cyb cybVar3 = (cyb) this.d;
                ly4 ly4Var = hm8Var.h;
                if (ly4Var == null) {
                    ly4 ly4Var2 = new ly4(context4, cybVar3, ki6.M0(2131743165, null), hm8Var.f);
                    hm8Var.h = ly4Var2;
                    ly4Var2.n(new il8(hm8Var, (byte) 5));
                    ly4Var = hm8Var.h;
                    ly4Var.l1 = hm8Var.n;
                }
                ly4Var.show();
                break;
            case 18:
                i39 i39Var = (i39) this.b;
                v06 v06Var2 = (v06) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                v06Var2.v();
                opa opaVar = i39Var.a;
                d39 d39Var = new d39(i39Var, savedStarGift, b4);
                HashMap hashMap = m39.a0;
                opaVar.i(d39Var, null);
                break;
            case 19:
                b8c b8cVar = (b8c) this.b;
                jv9 jv9Var = (jv9) this.c;
                io9 io9Var = (io9) this.d;
                b8cVar.a();
                jv9Var.C(io9Var);
                break;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                i2a i2aVar = (i2a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(i2aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                break;
            case 21:
                ((cca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 22:
                mca mcaVar = (mca) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                v06 v06Var3 = (v06) this.d;
                zv0 zv0Var = new zv0(mcaVar, b2);
                ada adaVar = mcaVar.b;
                new m14(zv0Var, adaVar.getContext(), adaVar.s, arrayList2).show();
                v06Var3.v();
                break;
            case 23:
                t6b t6bVar = (t6b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                t6bVar.a(new cnc() { // from class: h7b
                    @Override // cnc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o61 o61Var3 = o61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b7) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    bm.g3(new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                r6b r6bVar = (r6b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final o61 o61Var3 = (o61) this.d;
                vy0Var6.b0 = false;
                o61Var3.setLoading(true);
                r6bVar.a(new cnc() { // from class: h7b
                    @Override // cnc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o61 o61Var32 = o61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    bm.g3(new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 25:
                ydc ydcVar = (ydc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                hi6 hi6Var = (hi6) this.d;
                bec becVar = ydcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = becVar.q1;
                aec aecVar = becVar.D1;
                if (!TextUtils.equals(str2, hi6Var.f)) {
                    View view2 = aecVar.d;
                    if (view2 == becVar.u1 || view2 == becVar.o1) {
                        becVar.r1 = becVar.q1;
                    }
                    wdc wdcVar = ydcVar.e;
                    String str3 = hi6Var.f;
                    becVar.q1 = str3;
                    wdcVar.setText(bec.A0(bec.F0(str3, null, null, false)));
                    aecVar.D(becVar.m1 != null ? becVar.n1 : becVar.t1);
                    bec.K0(becVar.q1);
                    becVar.O0();
                    break;
                }
                break;
            case 26:
                it1 it1Var = (it1) this.b;
                lfc lfcVar = (lfc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = it1Var.b;
                lfcVar.K(j2, true, false);
                TLRPC.Chat M02 = oj7.s1(it1Var.a).M0(Long.valueOf(-j2));
                m41.b0(it1Var.c).K(R.raw.msg_translate, bm.V2(M02 != null ? bf2.V(M02) ? ki6.M0(2131743508, null) : ki6.M0(2131743506, null) : ki6.M0(2131743507, null)), ki6.M0(2131743443, null), new cpb((Object) it1Var, (Object) lfcVar, (byte) 22)).j();
                o8Var2.d(true);
                break;
            case 27:
                ((m1d) this.b).z0((Context) this.c, (lva) this.d, view);
                break;
            case 28:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                v06 v06Var4 = (v06) this.d;
                n73 n73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        cg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                v06Var4.v();
                break;
            default:
                f4d f4dVar = (f4d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(f4dVar.s);
                runnable5.run();
                break;
        }
    }
}
