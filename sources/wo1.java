// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wo1(e eVar, jxb jxbVar, t11 t11Var, bf bfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = jxbVar;
        this.b = t11Var;
        this.e = bfVar;
    }

    private final void a() {
        ty4 ty4Var = (ty4) this.c;
        ((tl1) this.d).O0(ty4Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        jxb jxbVar = (jxb) this.d;
        t11 t11Var = (t11) this.b;
        bf bfVar = (bf) this.e;
        if (eVar != null && jxbVar != null) {
            j41.b0(eVar).f0(jxbVar, false);
        }
        if ((eVar instanceof wu1) && jxbVar == null) {
            ((wu1) eVar).Vc();
        }
        t11Var.c(false);
        bfVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        v75 v75Var = (v75) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        v75Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        q75 q75Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        wud wudVar = (wud) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            yjf yjfVar = (yjf) cVar.q.remove(wallettransaction);
            if (yjfVar != null) {
                yjfVar.a(Boolean.FALSE);
            }
            if (wudVar != null && (q75Var = cVar.o) != null) {
                q75Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        i75 i75Var = (i75) this.d;
        String str = (String) this.e;
        s95 s95Var = (s95) this.b;
        if (bArr == null) {
            i75Var.a(str);
        } else {
            s95Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        aa5 aa5Var = (aa5) this.c;
        v75 v75Var = (v75) this.d;
        x95 x95Var = (x95) this.e;
        i75 i75Var = (i75) this.b;
        try {
            jSONObject = WalletEngine2.signData(v75Var, x95Var.a, x95Var.h, x95Var.g, l8i.c(x95Var.k), aa5.n(x95Var.a.manifest.url), aa5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = aa5.h("sign data", e);
            jSONObject = null;
        }
        pm.h3(new vb7((Object) aa5Var, (Object) x95Var, (Object) v75Var, (Object) i75Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void g() {
        ((aa5) this.c).l((u1d) this.d, (String) this.e, (v62) this.b);
    }

    private final void h() {
        aa5 aa5Var = (aa5) this.c;
        w95 w95Var = (w95) this.d;
        ol3 ol3Var = (ol3) this.e;
        u1d u1dVar = (u1d) this.b;
        c cVar = aa5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        i75 i75Var = new i75((Object) w95Var, (Object) ol3Var, (byte) 4);
        if (A == null || bArr == null) {
            i75Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new a95(aa5Var, i75Var, u1dVar, A, bArr, w95Var, (byte) 0));
        }
    }

    private final void i() {
        int i;
        na5 na5Var = (na5) this.c;
        k61 k61Var = (k61) this.d;
        int[] iArr = (int[]) this.e;
        k61 k61Var2 = (k61) this.b;
        boolean a = na5Var.a();
        boolean z = false;
        k61Var.setText(rf6.M0(iArr[0] == 2 ? 2131742313 : 2131742574, null));
        k61Var.setEnabled((a || na5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !na5Var.d) {
            z = true;
        }
        k61Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x020a, code lost:
    
        if (r6 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0219, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, nj] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        edd eddVar;
        float f;
        ata ataVar;
        float f2;
        final float f3;
        ata ataVar2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup;
        ig2 ig2Var;
        String[] strArr;
        ArrayList arrayList;
        hg2 hg2Var;
        long G1;
        int i5;
        int i6;
        String lowerCase;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r1;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 4;
        int i7 = -1;
        byte b4 = 2;
        int i8 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj4;
                z77 z77Var = (z77) obj3;
                bf bfVar = (bf) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    eddVar = ip6.d(z77Var);
                    th = null;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    qe4.g(th, true);
                    eddVar = null;
                }
                pm.h3(new oaa(wu1Var, bfVar, zArr, (th != null || eddVar == null) ? false : z, z77Var, eddVar));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                n43 n43Var = (n43) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(n43Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t43.f);
                ofFloat.start();
                return;
            case 2:
                ((wu1) obj4).J9((ogc) obj3, (zcd) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final apa apaVar = (apa) obj3;
                int[] iArr = (int[]) obj2;
                oba obaVar = (oba) obj;
                float f4 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(apaVar, g2i.e(40, 40, 3));
                    dialog.setContentView(frameLayout);
                    dialog.getWindow().setLayout(-1, -1);
                    dialog.getWindow().clearFlags(1024);
                    dialog.getWindow().clearFlags(67108864);
                    dialog.getWindow().clearFlags(TLObject.FLAG_27);
                    dialog.getWindow().addFlags(TLObject.FLAG_31);
                    dialog.getWindow().addFlags(512);
                    dialog.getWindow().addFlags(131072);
                    dialog.getWindow().getAttributes().windowAnimations = 0;
                    dialog.getWindow().getDecorView().setSystemUiVisibility(1792);
                    dialog.getWindow().setStatusBarColor(0);
                    dialog.getWindow().setNavigationBarColor(0);
                    pm.q3(dialog, ave.v0(null, ave.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        pm.n3(dialog, pm.B(ave.v0(null, ave.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = pm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + pm.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    apaVar.setTranslationX(M2);
                    apaVar.setTranslationY(f7);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / pm.M(40.0f);
                    apaVar.setPivotX(0.0f);
                    apaVar.setPivotY(0.0f);
                    apaVar.setScaleX(0.75f);
                    apaVar.setScaleY(0.75f);
                    apaVar.getViewTreeObserver().addOnDrawListener(new lx1(apaVar, obaVar));
                    dialog.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    kx1 kx1Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    ou3 ou3Var = ata.q;
                    if (z3) {
                        ataVar = null;
                        f2 = 0.5f;
                    } else {
                        ataVar = new ata(chatActivityEnterView.t0, ou3Var);
                        f2 = 0.5f;
                        ataVar.m = vp1.k(0.5f, 750.0f, f);
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    ou3 ou3Var2 = ata.r;
                    if (z4) {
                        f3 = f6;
                        ataVar2 = null;
                    } else {
                        f3 = f6;
                        ata ataVar3 = new ata(chatActivityEnterView.t0, ou3Var2);
                        ataVar3.m = vp1.k(f2, 750.0f, f);
                        ataVar2 = ataVar3;
                    }
                    ata ataVar4 = new ata(chatActivityEnterView.t0, ata.v);
                    ataVar4.m = vp1.k(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    pu3 pu3Var = new pu3() { // from class: dw1
                        @Override // pu3
                        public final void a(ata ataVar5, boolean z5, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f3;
                            float f11 = f5;
                            apa apaVar2 = apaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        apaVar2.setTranslationX(f11);
                                        apaVar2.setTranslationY(f10);
                                        sba sbaVar = chatActivityEnterView2.t0;
                                        sbaVar.getClass();
                                        sbaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new mx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        apaVar2.setTranslationX(f11);
                                        apaVar2.setTranslationY(f10);
                                        sba sbaVar2 = chatActivityEnterView2.t0;
                                        sbaVar2.getClass();
                                        sbaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new mx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    float f8 = f3;
                    ataVar4.a(pu3Var);
                    ata ataVar5 = new ata(apaVar, ata.o);
                    ataVar5.b = o3i.a(M2, f5 - pm.M(6.0f), M2);
                    ataVar5.c = true;
                    ataVar5.m = vp1.k(f5, 700.0f, 0.75f);
                    ataVar5.h = f5 - pm.M(6.0f);
                    ata ataVar6 = new ata(apaVar, ata.p);
                    ataVar6.b = o3i.a(f7, f7, pm.M(6.0f) + f8);
                    ataVar6.c = true;
                    ataVar6.m = vp1.k(f8, 700.0f, 0.75f);
                    ataVar6.g = pm.M(6.0f) + f8;
                    ataVar6.b(new nx1(f8, apaVar));
                    final byte b6 = 1;
                    ataVar6.a(new pu3() { // from class: dw1
                        @Override // pu3
                        public final void a(ata ataVar52, boolean z5, float f82, float f9) {
                            byte b62 = b6;
                            float f10 = f3;
                            float f11 = f5;
                            apa apaVar2 = apaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        apaVar2.setTranslationX(f11);
                                        apaVar2.setTranslationY(f10);
                                        sba sbaVar = chatActivityEnterView2.t0;
                                        sbaVar.getClass();
                                        sbaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new mx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        apaVar2.setTranslationX(f11);
                                        apaVar2.setTranslationY(f10);
                                        sba sbaVar2 = chatActivityEnterView2.t0;
                                        sbaVar2.getClass();
                                        sbaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new mx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ata ataVar7 = new ata(apaVar, ou3Var);
                    ataVar7.m = vp1.k(scaleX, 1000.0f, 1.0f);
                    ata ataVar8 = new ata(apaVar, ou3Var2);
                    ataVar8.m = vp1.k(scaleX, 1000.0f, 1.0f);
                    kx1Var.l(ataVar, ataVar2, ataVar4, ataVar5, ataVar6, ataVar7, ataVar8);
                    return;
                }
                return;
            case 4:
                float f9 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).M1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                d05 d05Var = (d05) obj3;
                lwf lwfVar = (lwf) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == d05Var) {
                    chatActivityEnterView2.z6 = null;
                }
                lwfVar.setLanguagePillAlpha(1.0f);
                lwfVar.setLanguageMenuUp(false);
                pm.F2(frameLayout2);
                return;
            case 6:
                i72 i72Var = (i72) obj4;
                Context context = (Context) obj3;
                wue wueVar = (wue) obj;
                long j = i72Var.n0;
                final o11 o11Var = new o11((Object) i72Var, obj2, (byte) 28);
                ud udVar = new ud((byte) 10);
                if (wueVar != null) {
                    i = wueVar.f(ave.d5);
                    i2 = wueVar.f(ave.b5);
                    wueVar.f(ave.sj);
                    wueVar.f(ave.wj);
                    wueVar.f(ave.y8);
                    wueVar.f(ave.A8);
                    wueVar.f(ave.c6);
                    i3 = wueVar.f(ave.Bi);
                    i4 = wueVar.f(ave.xi);
                    wueVar.f(ave.zi);
                } else {
                    int v0 = ave.v0(null, ave.d5, false);
                    int v02 = ave.v0(null, ave.b5, false);
                    ave.v0(null, ave.sj, false);
                    ave.v0(null, ave.wj, false);
                    ave.v0(null, ave.y8, false);
                    ave.v0(null, ave.A8, false);
                    ave.v0(null, ave.c6, false);
                    int v03 = ave.v0(null, ave.Bi, false);
                    int v04 = ave.v0(null, ave.xi, false);
                    ave.v0(null, ave.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = sk.a;
                if (context != null) {
                    final int g = (int) gg7.w1(zhf.w0).r4.W.g(TimeUnit.SECONDS);
                    final jt2 jt2Var = new jt2(context, wueVar);
                    Object obj5 = jt2Var.b;
                    ((sy0) obj5).x0 = false;
                    final vv7 vv7Var = new vv7(context, wueVar);
                    vv7Var.setTextColor(i);
                    vv7Var.setTextOffset(pm.M(10.0f));
                    vv7Var.setItemCount(5);
                    final xj xjVar = new xj(context, wueVar);
                    xjVar.setWrapSelectorWheel(true);
                    xjVar.setAllItemsCount(24);
                    xjVar.setItemCount(5);
                    xjVar.setTextColor(i);
                    xjVar.setTextOffset(-pm.M(10.0f));
                    final yj yjVar = new yj(context, wueVar);
                    yjVar.setWrapSelectorWheel(true);
                    yjVar.setAllItemsCount(60);
                    yjVar.setItemCount(5);
                    yjVar.setTextColor(i);
                    yjVar.setTextOffset(-pm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? njVar = new nj(context, vv7Var, xjVar, yjVar, (byte) 3);
                    njVar.setOrientation(1);
                    frameLayout3.addView(njVar, g2i.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    njVar.addView(frameLayout4, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(rf6.M0(2131744245, null));
                    textView.setTextColor(i);
                    os2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    bwe.X(textView2, ave.k5, wueVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 7);
                    acVar.setText(rf6.M0(2131744246, null));
                    u8i.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                    vv7Var.setMinValue(0);
                    vv7Var.setMaxValue(365);
                    vv7Var.setWrapSelectorWheel(false);
                    vv7Var.setFormatter(new uh((byte) 2));
                    yh yhVar = new yh(g, vv7Var, xjVar, yjVar, textView2);
                    vv7Var.setOnValueChangedListener(yhVar);
                    xjVar.setMinValue(0);
                    xjVar.setMaxValue(23);
                    int i9 = i2;
                    linearLayout.addView(xjVar, g2i.l(0.2f, 0, ws7.s4));
                    xjVar.setFormatter(new uh((byte) 3));
                    xjVar.setOnValueChangedListener(yhVar);
                    yjVar.setMinValue(0);
                    yjVar.setMaxValue(59);
                    yjVar.setValue(0);
                    yjVar.setFormatter(new uh((byte) 4));
                    linearLayout.addView(yjVar, g2i.l(0.3f, 0, ws7.s4));
                    yjVar.setOnValueChangedListener(yhVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                    } else {
                        long j2 = 1000 * j;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        viewGroup = frameLayout3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            yjVar.setValue(calendar.get(12));
                            xjVar.setValue(calendar.get(11));
                            vv7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr2 = {true};
                    sk.g(null, null, 0L, g, 3, vv7Var, xjVar, yjVar);
                    sk.e(textView2, vv7Var, xjVar, yjVar);
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i3);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setBackground(sue.e(i4, 24.0f));
                    njVar.addView(acVar, g2i.t(-1, 48, 83, 14, 15, 14, 16));
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            vv7 vv7Var2 = vv7Var;
                            xj xjVar2 = xjVar;
                            yj yjVar2 = yjVar;
                            boolean g2 = sk.g(null, null, 0L, j3, 3, vv7Var2, xjVar2, yjVar2);
                            sk.e(textView2, vv7Var2, xjVar2, yjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, vv7Var2.getValue());
                            calendar2.set(11, xjVar2.getValue());
                            calendar2.set(12, yjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            o11Var.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((sy0) jt2Var.b).z0.run();
                        }
                    });
                    njVar.addView(textView2, g2i.t(-1, -2, 83, 14, 0, 14, 16));
                    sy0 sy0Var = (sy0) obj5;
                    sy0Var.Q = viewGroup;
                    sy0Var.show();
                    sy0Var.setOnDismissListener(new j5(udVar, zArr2, (byte) 3));
                    sy0Var.o0(i9);
                    sy0Var.E(i9);
                    return;
                }
                return;
            case 7:
                ((b82) obj4).N.h5((hm0) obj3, (wjc) obj2);
                ((wx5) obj).v();
                return;
            case 8:
                ((wa2) obj4).i0((bf[]) obj3, (iqb) obj2, (qg5) obj);
                return;
            case 9:
                ce2 ce2Var = (ce2) obj4;
                jxb jxbVar = (jxb) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                ce2Var.getClass();
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    ce2Var.m0(twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                ig2 ig2Var2 = (ig2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                s8d s8dVar = (s8d) obj2;
                wf wfVar = (wf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof msb)) {
                    wfVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ig2Var2.getParentActivity());
                String M0 = rf6.M0(R.string.AppName, "AppName");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = rf6.a0(null, null, 2131754343, iif.r(s8dVar));
                alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new xc1((Object) wfVar, (byte) 27));
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                ig2Var2.showDialog(bfVar2);
                return;
            case 11:
                hg2 hg2Var2 = (hg2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ig2 ig2Var3 = hg2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    pm.h3(new vd7((Object) hg2Var2, (Object) new ArrayList(), (Object) new bm6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i10 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i10];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                String[] strArr3 = strArr2;
                ArrayList arrayList4 = new ArrayList();
                bm6 bm6Var = new bm6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i11);
                        if (tLObject3 instanceof ksb) {
                            ig2Var = ig2Var3;
                            strArr = strArr3;
                            G1 = ((ksb) tLObject3).user_id;
                        } else {
                            ig2Var = ig2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                G1 = z77.G1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                arrayList = arrayList2;
                                hg2Var = hg2Var2;
                                i6 = size;
                                i5 = i11;
                                i11 = i5 + 1;
                                strArr3 = strArr;
                                ig2Var3 = ig2Var;
                                hg2Var2 = hg2Var;
                                arrayList2 = arrayList;
                                size = i6;
                            }
                        }
                        if (G1 > 0) {
                            s8d b22 = ig2Var.getMessagesController().b2(Long.valueOf(G1));
                            ArrayList arrayList7 = arrayList2;
                            if (b22.id == ig2Var.getUserConfig().e()) {
                                hg2Var = hg2Var2;
                                arrayList = arrayList7;
                                i6 = size;
                                i5 = i11;
                                i11 = i5 + 1;
                                strArr3 = strArr;
                                ig2Var3 = ig2Var;
                                hg2Var2 = hg2Var;
                                arrayList2 = arrayList;
                                size = i6;
                            } else {
                                String lowerCase3 = iif.r(b22).toLowerCase();
                                String p = iif.p(b22);
                                String str5 = b22.first_name;
                                arrayList = arrayList7;
                                str3 = b22.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                hg2Var = hg2Var2;
                                str2 = p;
                                z2 = false;
                            }
                        } else {
                            ArrayList arrayList8 = arrayList2;
                            iqb O0 = ig2Var.getMessagesController().O0(Long.valueOf(-G1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            String K = gd2.K(false, O0);
                            str = O0.title;
                            hg2Var = hg2Var2;
                            str2 = K;
                            arrayList = arrayList8;
                            str3 = null;
                        }
                        i6 = size;
                        i5 = i11;
                        String S02 = rf6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i12 = 0;
                        while (true) {
                            if (i12 < i10) {
                                boolean z6 = z5;
                                String str6 = strArr[i12];
                                if (lowerCase.startsWith(str6) || dd8.t(" ", str6, lowerCase) || (S02 != null && (S02.startsWith(str6) || dd8.t(" ", str6, S02)))) {
                                    str4 = lowerCase;
                                    r1 = 1;
                                } else if (str2 == null || !str2.startsWith(str6)) {
                                    str4 = lowerCase;
                                    r1 = z6;
                                } else {
                                    str4 = lowerCase;
                                    r1 = 2;
                                }
                                if (r1 != 0) {
                                    if (r1 == 1) {
                                        arrayList5.add(pm.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(pm.s0(c50.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i12++;
                                    z5 = r1;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i11 = i5 + 1;
                        strArr3 = strArr;
                        ig2Var3 = ig2Var;
                        hg2Var2 = hg2Var;
                        arrayList2 = arrayList;
                        size = i6;
                    }
                }
                ig2 ig2Var4 = ig2Var3;
                String[] strArr4 = strArr3;
                hg2 hg2Var3 = hg2Var2;
                if (arrayList3 != null) {
                    for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                        s8d b23 = ig2Var4.getMessagesController().b2(Long.valueOf(((jub) arrayList3.get(i13)).user_id));
                        if (b23.id != ig2Var4.getUserConfig().e()) {
                            String lowerCase4 = iif.r(b23).toLowerCase();
                            String S03 = rf6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 < i10) {
                                    String str7 = strArr4[i14];
                                    if (lowerCase4.startsWith(str7) || dd8.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || dd8.t(" ", str7, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = iif.p(b23);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(pm.s0(b23.first_name, b23.last_name, str7));
                                        } else {
                                            arrayList5.add(pm.s0("@" + iif.p(b23), null, "@" + str7));
                                        }
                                        arrayList4.add(b23);
                                        bm6Var.k(b23.id, b23);
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                    }
                }
                pm.h3(new vd7((Object) hg2Var3, (Object) arrayList4, (Object) bm6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                td3 td3Var = (td3) obj4;
                qc0 qc0Var = (qc0) obj3;
                String str8 = qc0Var.a;
                pcf pcfVar = (pcf) obj2;
                ob0 ob0Var = (ob0) obj;
                td3Var.getClass();
                Logger logger = td3.f;
                try {
                    kcf a = td3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        pcfVar.c(new IllegalArgumentException(str9));
                    } else {
                        td3Var.e.i(new qu2(td3Var, qc0Var, ((ue1) a).a(ob0Var), b3));
                        pcfVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    pcfVar.c(e);
                    return;
                }
            case 13:
                uw1 uw1Var = (uw1) obj4;
                bf[] bfVarArr = (bf[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                jt2 jt2Var2 = (jt2) obj;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                if (tLObject4 instanceof xwb) {
                    j4h.u(((z24) ((i6) uw1Var.d).b).J.getContext(), ((xwb) tLObject4).url);
                    ((sy0) jt2Var2.b).z0.run();
                    return;
                }
                return;
            case 14:
                r34 r34Var = (r34) obj4;
                gce gceVar = (gce) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList9 = r34Var.s;
                s34 s34Var = r34Var.x;
                if (s34Var.Q == r34Var.b) {
                    s34Var.P = 0;
                    if (gceVar.emoticon.equals(r34Var.a)) {
                        if (!(tLObject5 instanceof lpd)) {
                            runnable.run();
                            return;
                        }
                        lpd lpdVar = (lpd) tLObject5;
                        int size2 = arrayList9.size();
                        int size3 = lpdVar.stickers.size();
                        while (i8 < size3) {
                            TLRPC.Document document = lpdVar.stickers.get(i8);
                            if (r34Var.w.indexOfKey(document.id) < 0) {
                                arrayList9.add(document);
                            }
                            i8++;
                        }
                        if (size2 != arrayList9.size()) {
                            r34Var.f.put(arrayList9, s34Var.R);
                            if (size2 == 0) {
                                r34Var.h.add(arrayList9);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ye4 ye4Var = (ye4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ye4Var.getClass();
                ThreadLocal threadLocal = ye4.k;
                long currentTimeMillis = System.currentTimeMillis();
                ye4Var.c();
                boolean z7 = arrayList10.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i15 = 0; i15 < arrayList10.size(); i15++) {
                    try {
                        ((z77) arrayList10.get(i15)).L(false);
                    } catch (Throwable th2) {
                        try {
                            qe4.g(th2, true);
                            break;
                        } finally {
                            if (z7) {
                                threadLocal.remove();
                            }
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                break;
            case 16:
                ye4 ye4Var2 = (ye4) obj4;
                ArrayList arrayList11 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ye4Var2.getClass();
                try {
                    ye4Var2.c();
                    xe4 xe4Var = new xe4();
                    for (int i16 = 0; i16 < arrayList11.size(); i16++) {
                        xe4 f10 = ye4Var2.f(((d71) arrayList11.get(i16)).a, xe4Var);
                        if (f10 != null) {
                            long j3 = f10.a;
                            if (j3 != 0) {
                                ArrayList arrayList12 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    longSparseArray.put(f10.a, arrayList12);
                                }
                                ((d71) arrayList11.get(i16)).d = f10.c == 23;
                                arrayList12.add((d71) arrayList11.get(i16));
                            }
                        }
                    }
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            case 17:
                ((nf4) obj4).s((String) obj3, (String) obj2, (e8b) obj, null, true, false);
                return;
            case 18:
                vp4 vp4Var = (vp4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                yjf yjfVar = (yjf) obj;
                vp4Var.t2 = -1;
                e eVar = vp4Var.q1;
                yh4.E0((jxb) obj3, eVar, j41.b0(eVar));
                if (tLObject6 == null) {
                    vp4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject6;
                    ArrayList<a2d> arrayList13 = g8dVar.updates;
                    if (arrayList13.isEmpty()) {
                        a2d a2dVar = g8dVar.update;
                        if (a2dVar instanceof p3d) {
                            i7 = ((p3d) a2dVar).id;
                        }
                    } else {
                        while (true) {
                            if (i8 < arrayList13.size()) {
                                if (arrayList13.get(i8) instanceof p3d) {
                                    i7 = ((p3d) arrayList13.get(i8)).id;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                }
                if (vp4Var.T1 instanceof qhd) {
                    eVar.getMessagesController().n3(true, new p71(vp4Var, yjfVar, i7, b4));
                    return;
                }
                if (vp4Var.U1 != null) {
                    eVar.getMessagesController().F(vp4Var.S1, true);
                }
                vp4Var.u2 = true;
                vp4Var.dismiss();
                yjfVar.a(Integer.valueOf(i7));
                return;
            case 19:
                ((jl3) obj4).Y4(((Integer) obj3).intValue());
                pm.i3(new hh4((mw1) obj2, (e) obj, b2), 200L);
                return;
            case 20:
                a();
                return;
            case 21:
                b();
                return;
            case 22:
                c();
                return;
            case 23:
                d();
                return;
            case 24:
                e();
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                rd5 rd5Var = (rd5) obj4;
                iqb iqbVar = (iqb) obj3;
                h4c h4cVar = (h4c) obj2;
                i4d i4dVar = (i4d) obj;
                l5 l5Var = rd5Var.m1;
                ed2 ed2Var = new ed2();
                rd5Var.S2 = ed2Var;
                ed2Var.b = new dzb();
                ed2 ed2Var2 = rd5Var.S2;
                tyb tybVar = ed2Var2.b;
                tybVar.participants_count = 0;
                tybVar.version = 1;
                tybVar.can_start_video = true;
                tybVar.can_change_join_muted = true;
                ed2Var2.c = iqbVar == null ? 0L : iqbVar.id;
                tybVar.schedule_date = rd5Var.b4;
                tybVar.flags |= 128;
                ed2Var2.C = l5Var;
                ed2Var2.y(h4cVar);
                ed2 ed2Var3 = rd5Var.S2;
                tyb tybVar2 = ed2Var3.b;
                tyb tybVar3 = i4dVar.call;
                tybVar2.access_hash = tybVar3.access_hash;
                tybVar2.id = tybVar3.id;
                ed2Var3.f();
                wd5 wd5Var = rd5Var.g4;
                ed2 ed2Var4 = rd5Var.S2;
                wd5Var.c = ed2Var4;
                rd5Var.S3.setGroupCall(ed2Var4);
                of5 of5Var = rd5Var.f4;
                ed2 ed2Var5 = rd5Var.S2;
                of5Var.c = ed2Var5;
                rd5Var.U1.J0(l5Var.a, ed2Var5.h(false));
                gg7 w1 = gg7.w1(l5Var.a);
                ed2 ed2Var6 = rd5Var.S2;
                w1.m4(ed2Var6.c, ed2Var6);
                return;
        }
    }

    public /* synthetic */ wo1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ wo1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
