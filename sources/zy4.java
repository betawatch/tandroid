// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zy4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ey0 ey0Var;
        dk3 dk3Var;
        ny0 ny0Var;
        byte b = 12;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                bz4 bz4Var = (bz4) this.b;
                Context context = (Context) this.c;
                ave aveVar = (ave) this.d;
                if (bz4Var.z1.a == xk.a) {
                    new exa(context, aveVar).show();
                    break;
                }
                break;
            case 1:
                h05 h05Var = (h05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ed9 ed9Var = (ed9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    uv5 I = uv5.I(frameLayout, h05Var.K0, ed9Var);
                    qz4 qz4Var = new qz4(R, b4);
                    long j = ed9Var.r + ed9Var.s;
                    xs8 xs8Var = new xs8(qz4Var, (byte) 25);
                    u09 u09Var = new u09(ed9Var, qz4Var, (byte) 27);
                    if (ed9Var.n > 0 && j > 0) {
                        String M0 = md6.M0(2131750167, null);
                        String E = md6.E(ed9Var.n, ' ');
                        int i = eve.z8;
                        int i2 = eve.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, xs8Var);
                        I.a(R.drawable.menu_gram_24, null, md6.M0(2131750168, null), wk.j(j, xk.b).o(2).d(), i, i2, u09Var);
                        w15 w15Var = h05Var.D2;
                        if (w15Var == null) {
                            h05Var.N();
                            w15Var = new w15(h05Var.a1, n3h.m(h05Var.K0), h05Var.K0, pm.M(6.0f));
                            h05Var.D2 = w15Var;
                        }
                        if (!w15Var.e(ed9Var, ed9Var.getContent(), h05Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        xs8Var.run();
                        break;
                    } else {
                        u09Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ts1 ts1Var = (ts1) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                ts1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = md6.M0(2131749220, null);
                alertDialog$Builder.a.X = pm.X2(md6.M0(2131749221, null));
                alertDialog$Builder.j(md6.M0(2131749222, null), new ix4(ts1Var, b2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                zl7 zl7Var = (zl7) this.c;
                ave aveVar2 = (ave) this.d;
                if (pm.g(jSONObject.optString("text"))) {
                    new d41(zl7Var.H, aveVar2).i(md6.M0(2131742332, null)).j();
                    break;
                }
                break;
            case 4:
                x78 x78Var = (x78) this.b;
                long[] jArr = (long[]) this.c;
                ny0 ny0Var2 = (ny0) this.d;
                x78Var.a(Long.valueOf(jArr[0]));
                ny0Var2.dismiss();
                break;
            case 5:
                ue8 ue8Var = (ue8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!ue8Var.q1) {
                    Runnable runnable = ue8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    gm2 gm2Var = new gm2(context2, ue8Var.v1);
                    gm2Var.A0(ue8Var.p1.a, 2);
                    gm2Var.q1 = new xy((ViewGroup) ue8Var, (Object) bitmap, (byte) 8);
                    gm2Var.p1 = new kz5(ue8Var, (byte) 1);
                    gm2Var.show();
                    break;
                }
                break;
            case 6:
                s66 s66Var = (s66) this.b;
                ny0 ny0Var3 = (ny0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (s66Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", s66Var.b));
                        if (ny0Var3 == null || (ey0Var = ny0Var3.c) == null) {
                            d41.j(eVar2).j();
                        } else {
                            new d41(ey0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 7:
                dl6 dl6Var = (dl6) this.b;
                uv5 uv5Var = (uv5) this.c;
                xc7 xc7Var = (xc7) this.d;
                dl6Var.getClass();
                uv5Var.v();
                int i3 = xc7Var.a;
                if (dl6Var.c.getCurrentPosition() == dl6Var.w && (dk3Var = dl6Var.Q) != null) {
                    dk3Var.Y4(i3);
                    break;
                } else {
                    if (dl6Var.Q == null) {
                        dl6Var.B0(null);
                    }
                    dl6Var.P = Integer.valueOf(i3);
                    dl6Var.C0(dl6Var.w ? 1 : 0, true);
                    dl6Var.c.E(dl6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                f67 f67Var = (f67) this.b;
                j67 j67Var = (j67) this.c;
                j67 j67Var2 = (j67) this.d;
                k67 k67Var = f67Var.g0;
                r57 r57Var = k67Var.d;
                boolean z = r57Var.l;
                boolean z2 = !z;
                r57Var.l = z2;
                if (z) {
                    if (k67Var.y) {
                        r57Var.k = false;
                    }
                    k67Var.y = false;
                } else if (!r57Var.k) {
                    r57Var.k = true;
                    k67Var.y = true;
                }
                j67Var.a(z2, true);
                j67Var2.a(r57Var.k, true);
                f67Var.i();
                f67Var.l(true);
                break;
            case 9:
                r77 r77Var = (r77) this.b;
                sk.Q((Context) this.c, r77Var.v1, new l36(r77Var, (byte) 20), (ave) this.d, 0).K();
                break;
            case 10:
                ny0[] ny0VarArr = (ny0[]) this.b;
                xjf xjfVar = (xjf) this.c;
                String str = (String) this.d;
                ny0 ny0Var4 = ny0VarArr[0];
                if (ny0Var4 != null) {
                    ny0Var4.dismiss();
                    ny0VarArr[0] = null;
                    xjfVar.a(str);
                    break;
                }
                break;
            case 11:
                e61 e61Var = (e61) this.b;
                ny0[] ny0VarArr2 = (ny0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!e61Var.U && (ny0Var = ny0VarArr2[0]) != null) {
                    ny0Var.dismiss();
                    ny0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                j8b j8bVar = (j8b) this.b;
                Context context3 = (Context) this.c;
                r98 r98Var = (r98) this.d;
                if (!j8bVar.h1) {
                    Runnable runnable3 = j8bVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    gm2 gm2Var2 = new gm2(context3, j8bVar.m1);
                    j8bVar.z1 = gm2Var2;
                    gm2Var2.A0(j8bVar.g1.a, 2);
                    gm2Var2.q1 = new xy((ViewGroup) j8bVar, (Object) r98Var, (byte) 9);
                    gm2Var2.p1 = new wd0(j8bVar, r98Var, b2);
                    gm2Var2.show();
                    break;
                }
                break;
            case 13:
                a98 a98Var = (a98) this.b;
                h7b h7bVar = (h7b) this.c;
                i0d i0dVar = (i0d) this.d;
                f98 f98Var = a98Var.x;
                f98Var.r0(h7bVar, i0dVar);
                a98 a98Var2 = f98Var.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                    break;
                }
                break;
            case 14:
                a98 a98Var3 = (a98) this.b;
                c8 c8Var = (c8) this.c;
                v9b v9bVar = (v9b) this.d;
                c8Var.performHapticFeedback(3);
                d41 Y = d41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, pm.S2(md6.M0(2131745462, null), -1, 0, new j58(a98Var3, v9bVar, (byte) 7), null)).j();
                    break;
                }
                break;
            case 15:
                ((n98) this.b).A0((nlb) this.c, (qe5) this.d);
                break;
            case 16:
                xf8 xf8Var = (xf8) this.b;
                Context context4 = (Context) this.c;
                ave aveVar3 = (ave) this.d;
                bv4 bv4Var = xf8Var.h;
                if (bv4Var == null) {
                    bv4 bv4Var2 = new bv4(context4, aveVar3, md6.M0(2131742958, null), xf8Var.f);
                    xf8Var.h = bv4Var2;
                    bv4Var2.m(new rb8(xf8Var, (byte) 12));
                    bv4Var = xf8Var.h;
                    bv4Var.o1 = xf8Var.n;
                }
                bv4Var.show();
                break;
            case 17:
                uv8 uv8Var = (uv8) this.b;
                uv5 uv5Var2 = (uv5) this.c;
                btc btcVar = (btc) this.d;
                uv5Var2.v();
                cfa cfaVar = uv8Var.a;
                pv8 pv8Var = new pv8(uv8Var, btcVar, b4);
                HashMap hashMap = xv8.d0;
                cfaVar.i(pv8Var, null);
                break;
            case 18:
                s4f s4fVar = (s4f) this.b;
                wl9 wl9Var = (wl9) this.c;
                uf9 uf9Var = (uf9) this.d;
                s4fVar.b();
                wl9Var.C(uf9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                zs9 zs9Var = (zs9) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(zs9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.k0();
                break;
            case 20:
                ((m2a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                lq8 lq8Var = (lq8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                uv5 uv5Var3 = (uv5) this.d;
                sv0 sv0Var = new sv0(lq8Var, b);
                i3a i3aVar = (i3a) lq8Var.c;
                new wy3(sv0Var, i3aVar.getContext(), i3aVar.s, arrayList).show();
                uv5Var3.v();
                break;
            case 22:
                xua xuaVar = (xua) this.b;
                final ny0 ny0Var5 = (ny0) this.c;
                final e61 e61Var2 = (e61) this.d;
                ny0Var5.e0 = false;
                e61Var2.setLoading(true);
                xuaVar.a(new xjf() { // from class: ova
                    @Override // xjf
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final e61 e61Var3 = e61Var2;
                        final ny0 ny0Var6 = ny0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pm.i3(new Runnable() { // from class: qva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            e61 e61Var4 = e61Var3;
                                            ny0 ny0Var7 = ny0Var6;
                                            switch (b7) {
                                                case 0:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ny0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pm.i3(new Runnable() { // from class: qva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            e61 e61Var4 = e61Var3;
                                            ny0 ny0Var7 = ny0Var6;
                                            switch (b72) {
                                                case 0:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ny0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                zua zuaVar = (zua) this.b;
                final ny0 ny0Var6 = (ny0) this.c;
                final e61 e61Var3 = (e61) this.d;
                ny0Var6.e0 = false;
                e61Var3.setLoading(true);
                zuaVar.a(new xjf() { // from class: ova
                    @Override // xjf
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final e61 e61Var32 = e61Var3;
                        final ny0 ny0Var62 = ny0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pm.i3(new Runnable() { // from class: qva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            e61 e61Var4 = e61Var32;
                                            ny0 ny0Var7 = ny0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ny0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pm.i3(new Runnable() { // from class: qva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            e61 e61Var4 = e61Var32;
                                            ny0 ny0Var7 = ny0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ny0Var7.e0 = false;
                                                    e61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ny0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                zr1 zr1Var = (zr1) this.b;
                fcf fcfVar = (fcf) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = zr1Var.b;
                fcfVar.T(j2, true, false);
                jlb O0 = rd7.w1(zr1Var.a).O0(Long.valueOf(-j2));
                d41.b0(zr1Var.c).K(R.raw.msg_translate, pm.X2(O0 != null ? lc2.V(O0) ? md6.M0(2131743301, null) : md6.M0(2131743299, null) : md6.M0(2131743300, null)), md6.M0(2131743236, null), new qwe((Object) zr1Var, (Object) fcfVar, (byte) 17)).j();
                o8Var2.d(true);
                break;
            case 25:
                c cVar = (c) this.b;
                upb upbVar = (upb) this.c;
                uv5 uv5Var4 = (uv5) this.d;
                y33 y33Var = cVar.h;
                String str2 = upbVar.currency;
                if (!TextUtils.equals(y33Var.f, str2)) {
                    y33Var.f = str2;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", y33Var.g()).apply();
                    } catch (Exception e2) {
                        xc4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    y33Var.b.Z();
                }
                uv5Var4.v();
                break;
            case 26:
                ((szf) this.b).G0((Context) this.c, (zja) this.d, view);
                break;
            default:
                k2g k2gVar = (k2g) this.b;
                bf[] bfVarArr = (bf[]) this.c;
                Runnable runnable4 = (Runnable) this.d;
                bfVarArr[0].dismiss();
                pm.g(k2gVar.s);
                runnable4.run();
                break;
        }
    }
}
