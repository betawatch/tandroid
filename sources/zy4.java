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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
        px0 px0Var;
        yk3 yk3Var;
        yx0 yx0Var;
        byte b = 6;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                cz4 cz4Var = (cz4) this.b;
                Context context = (Context) this.c;
                atb atbVar = (atb) this.d;
                if (cz4Var.w1.a == oj.a) {
                    new d4b(context, atbVar).show();
                    break;
                }
                break;
            case 1:
                m05 m05Var = (m05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lh9 lh9Var = (lh9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    hx5 I = hx5.I(frameLayout, m05Var.H0, lh9Var);
                    lh9Var.b(I, new uz4(Q, b4), new tg4((Object) m05Var, (Object) lh9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                p05 p05Var = (p05) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                p05Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ue6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(ue6.M0(2131749325, null));
                alertDialog$Builder.j(ue6.M0(2131749326, null), new ov3(p05Var, (byte) 29));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                fo7 fo7Var = (fo7) this.c;
                atb atbVar2 = (atb) this.d;
                if (gl.g(jSONObject.optString("text"))) {
                    new p31(fo7Var.E, atbVar2).i(ue6.M0(2131742630, null)).j();
                    break;
                }
                break;
            case 4:
                k98 k98Var = (k98) this.b;
                long[] jArr = (long[]) this.c;
                yx0 yx0Var2 = (yx0) this.d;
                k98Var.a(Long.valueOf(jArr[0]));
                yx0Var2.dismiss();
                break;
            case 5:
                ug8 ug8Var = (ug8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!ug8Var.B1) {
                    Runnable runnable = ug8Var.K1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    vn2 vn2Var = new vn2(context2, ug8Var.G1);
                    vn2Var.z0(ug8Var.A1.a, 2);
                    vn2Var.n1 = new px(ug8Var, bitmap, b);
                    vn2Var.m1 = new b16(ug8Var, (byte) 1);
                    vn2Var.show();
                    break;
                }
                break;
            case 6:
                l86 l86Var = (l86) this.b;
                yx0 yx0Var3 = (yx0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (l86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l86Var.b));
                        if (yx0Var3 == null || (px0Var = yx0Var3.c) == null) {
                            p31.j(eVar2).j();
                        } else {
                            new p31(px0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            case 7:
                lm6 lm6Var = (lm6) this.b;
                hx5 hx5Var = (hx5) this.c;
                lf7 lf7Var = (lf7) this.d;
                lm6Var.getClass();
                hx5Var.v();
                int i = lf7Var.a;
                if (lm6Var.c.getCurrentPosition() == lm6Var.w && (yk3Var = lm6Var.N) != null) {
                    yk3Var.Q4(i);
                    break;
                } else {
                    if (lm6Var.N == null) {
                        lm6Var.t0(null);
                    }
                    lm6Var.M = Integer.valueOf(i);
                    lm6Var.u0(lm6Var.w ? 1 : 0, true);
                    lm6Var.c.E(lm6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                v87 v87Var = (v87) this.b;
                a97 a97Var = (a97) this.c;
                a97 a97Var2 = (a97) this.d;
                b97 b97Var = v87Var.d0;
                d87 d87Var = b97Var.d;
                boolean z = d87Var.l;
                boolean z2 = !z;
                d87Var.l = z2;
                if (z) {
                    if (b97Var.y) {
                        d87Var.k = false;
                    }
                    b97Var.y = false;
                } else if (!d87Var.k) {
                    d87Var.k = true;
                    b97Var.y = true;
                }
                a97Var.a(z2, true);
                a97Var2.a(d87Var.k, true);
                v87Var.i();
                v87Var.l(true);
                break;
            case 9:
                ka7 ka7Var = (ka7) this.b;
                ij.Q((Context) this.c, ka7Var.s1, new gp6(ka7Var, (byte) 12), (atb) this.d, 0).W0();
                break;
            case 10:
                yx0[] yx0VarArr = (yx0[]) this.b;
                vhc vhcVar = (vhc) this.c;
                String str = (String) this.d;
                yx0 yx0Var4 = yx0VarArr[0];
                if (yx0Var4 != null) {
                    yx0Var4.dismiss();
                    yx0VarArr[0] = null;
                    vhcVar.a(str);
                    break;
                }
                break;
            case 11:
                o51 o51Var = (o51) this.b;
                yx0[] yx0VarArr2 = (yx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!o51Var.R && (yx0Var = yx0VarArr2[0]) != null) {
                    yx0Var.dismiss();
                    yx0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                zfb zfbVar = (zfb) this.b;
                Context context3 = (Context) this.c;
                kb8 kb8Var = (kb8) this.d;
                if (!zfbVar.r1) {
                    Runnable runnable3 = zfbVar.A1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    vn2 vn2Var2 = new vn2(context3, zfbVar.w1);
                    zfbVar.J1 = vn2Var2;
                    vn2Var2.z0(zfbVar.q1.a, 2);
                    vn2Var2.n1 = new px((xra) zfbVar, (Object) kb8Var, (byte) 7);
                    vn2Var2.m1 = new mc0(zfbVar, kb8Var, b2);
                    vn2Var2.show();
                    break;
                }
                break;
            case 13:
                sa8 sa8Var = (sa8) this.b;
                xeb xebVar = (xeb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ya8 ya8Var = sa8Var.x;
                ya8Var.x0(xebVar, storyItem);
                sa8 sa8Var2 = ya8Var.j1;
                if (sa8Var2 != null) {
                    sa8Var2.a();
                    break;
                }
                break;
            case 14:
                sa8 sa8Var3 = (sa8) this.b;
                a8 a8Var = (a8) this.c;
                ohb ohbVar = (ohb) this.d;
                a8Var.performHapticFeedback(3);
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, gl.O2(ue6.M0(2131745651, null), -1, 0, new n68(sa8Var3, ohbVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((gb8) this.b).z0((TLRPC.ChatFull) this.c, (rf5) this.d);
                break;
            case 16:
                yh8 yh8Var = (yh8) this.b;
                Context context4 = (Context) this.c;
                atb atbVar3 = (atb) this.d;
                gw4 gw4Var = yh8Var.h;
                if (gw4Var == null) {
                    gw4 gw4Var2 = new gw4(context4, atbVar3, ue6.M0(2131743252, null), yh8Var.f);
                    yh8Var.h = gw4Var2;
                    gw4Var2.n(new f58(yh8Var, (byte) 26));
                    gw4Var = yh8Var.h;
                    gw4Var.l1 = yh8Var.n;
                }
                gw4Var.show();
                break;
            case 17:
                ty8 ty8Var = (ty8) this.b;
                hx5 hx5Var2 = (hx5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                hx5Var2.v();
                cla claVar = ty8Var.a;
                my8 my8Var = new my8(ty8Var, savedStarGift, b4);
                HashMap hashMap = xy8.V;
                claVar.h(my8Var, null);
                break;
            case 18:
                v2c v2cVar = (v2c) this.b;
                er9 er9Var = (er9) this.c;
                fk9 fk9Var = (fk9) this.d;
                v2cVar.a();
                er9Var.C(fk9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                cy9 cy9Var = (cy9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(cy9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((x7a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                h8a h8aVar = (h8a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                hx5 hx5Var3 = (hx5) this.d;
                cv0 cv0Var = new cv0(h8aVar, (byte) 11);
                v8a v8aVar = h8aVar.b;
                new tz3(cv0Var, v8aVar.getContext(), v8aVar.s, arrayList).show();
                hx5Var3.v();
                break;
            case 22:
                v1b v1bVar = (v1b) this.b;
                final yx0 yx0Var5 = (yx0) this.c;
                final o51 o51Var2 = (o51) this.d;
                yx0Var5.b0 = false;
                o51Var2.setLoading(true);
                v1bVar.a(new vhc() { // from class: k2b
                    @Override // vhc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o51 o51Var3 = o51Var2;
                        final yx0 yx0Var6 = yx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: m2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            o51 o51Var4 = o51Var3;
                                            yx0 yx0Var7 = yx0Var6;
                                            switch (b7) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: m2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o51 o51Var4 = o51Var3;
                                            yx0 yx0Var7 = yx0Var6;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                s1b s1bVar = (s1b) this.b;
                final yx0 yx0Var6 = (yx0) this.c;
                final o51 o51Var3 = (o51) this.d;
                yx0Var6.b0 = false;
                o51Var3.setLoading(true);
                s1bVar.a(new vhc() { // from class: k2b
                    @Override // vhc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o51 o51Var32 = o51Var3;
                        final yx0 yx0Var62 = yx0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: m2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            o51 o51Var4 = o51Var32;
                                            yx0 yx0Var7 = yx0Var62;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: m2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o51 o51Var4 = o51Var32;
                                            yx0 yx0Var7 = yx0Var62;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                t8c t8cVar = (t8c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                re6 re6Var = (re6) this.d;
                w8c w8cVar = t8cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = w8cVar.q1;
                v8c v8cVar = w8cVar.D1;
                if (!TextUtils.equals(str2, re6Var.f)) {
                    View view2 = v8cVar.d;
                    if (view2 == w8cVar.u1 || view2 == w8cVar.o1) {
                        w8cVar.r1 = w8cVar.q1;
                    }
                    r8c r8cVar = t8cVar.e;
                    String str3 = re6Var.f;
                    w8cVar.q1 = str3;
                    r8cVar.setText(w8c.z0(w8c.E0(str3, null, null)));
                    v8cVar.D(w8cVar.m1 != null ? w8cVar.n1 : w8cVar.t1);
                    w8c.J0(w8cVar.q1);
                    w8cVar.N0();
                    break;
                }
                break;
            case 25:
                ns1 ns1Var = (ns1) this.b;
                gac gacVar = (gac) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = ns1Var.b;
                gacVar.J(j, true, false);
                TLRPC.Chat M0 = fg7.s1(ns1Var.a).M0(Long.valueOf(-j));
                p31.b0(ns1Var.c).K(R.raw.msg_translate, gl.T2(M0 != null ? ae2.V(M0) ? ue6.M0(2131743595, null) : ue6.M0(2131743593, null) : ue6.M0(2131743594, null)), ue6.M0(2131743530, null), new j9c(ns1Var, gacVar, b4)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((dwc) this.b).y0((Context) this.c, (sqa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                hx5 hx5Var4 = (hx5) this.d;
                y53 y53Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(y53Var.f, str4)) {
                    y53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", y53Var.g()).apply();
                    } catch (Exception e2) {
                        zd4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    y53Var.b.W();
                }
                hx5Var4.v();
                break;
            default:
                xyc xycVar = (xyc) this.b;
                hd[] hdVarArr = (hd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                hdVarArr[0].dismiss();
                gl.g(xycVar.s);
                runnable5.run();
                break;
        }
    }
}
