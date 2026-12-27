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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wq1(e eVar, TLRPC.TL_error tL_error, e31 e31Var, df dfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = e31Var;
        this.e = dfVar;
    }

    private final void a() {
        i55 i55Var = (i55) this.c;
        ((vn1) this.d).W0(i55Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        e31 e31Var = (e31) this.b;
        df dfVar = (df) this.e;
        if (eVar != null && tL_error != null) {
            w51.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof qx1) && tL_error == null) {
            ((qx1) eVar).Tc();
        }
        e31Var.c(false);
        dfVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        qe5 qe5Var = (qe5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        qe5Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        le5 le5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            ege egeVar = (ege) cVar.q.remove(wallettransaction);
            if (egeVar != null) {
                egeVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (le5Var = cVar.o) != null) {
                le5Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        de5 de5Var = (de5) this.d;
        String str = (String) this.e;
        ng5 ng5Var = (ng5) this.b;
        if (bArr == null) {
            de5Var.a(str);
        } else {
            ng5Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        ug5 ug5Var = (ug5) this.c;
        qe5 qe5Var = (qe5) this.d;
        rg5 rg5Var = (rg5) this.e;
        de5 de5Var = (de5) this.b;
        try {
            jSONObject = WalletEngine2.signData(qe5Var, rg5Var.a, rg5Var.h, rg5Var.g, p4h.c(rg5Var.k), ug5.n(rg5Var.a.manifest.url), ug5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = ug5.h("sign data", e);
            jSONObject = null;
        }
        an.h3(new fl7((Object) ug5Var, (Object) rg5Var, (Object) qe5Var, (Object) de5Var, (Object) jSONObject, (Object) h, (byte) 16));
    }

    private final void g() {
        ((ug5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (y92) this.b);
    }

    private final void h() {
        ug5 ug5Var = (ug5) this.c;
        qg5 qg5Var = (qg5) this.d;
        dq3 dq3Var = (dq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = ug5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        de5 de5Var = new de5((Object) qg5Var, (Object) dq3Var, (byte) 4);
        if (A == null || bArr == null) {
            de5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new sf5(ug5Var, de5Var, tonconnectsession, A, bArr, qg5Var, (byte) 0));
        }
    }

    private final void i() {
        int i;
        hh5 hh5Var = (hh5) this.c;
        y71 y71Var = (y71) this.d;
        int[] iArr = (int[]) this.e;
        y71 y71Var2 = (y71) this.b;
        boolean a = hh5Var.a();
        boolean z = false;
        y71Var.setText(oo6.M0(iArr[0] == 2 ? 2131742350 : 2131742611, null));
        y71Var.setEnabled((a || hh5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !hh5Var.d) {
            z = true;
        }
        y71Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0206, code lost:
    
        if (r5 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0215, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r24v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, uj] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Throwable th;
        TLRPC.TL_webPage tL_webPage;
        float f;
        float f2;
        a8b a8bVar;
        Dialog dialog;
        a8b a8bVar2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup;
        gk2 gk2Var;
        String[] strArr;
        fk2 fk2Var;
        ArrayList arrayList;
        int i5;
        int i6;
        long F1;
        int i7;
        String lowerCase;
        boolean z2;
        String K;
        String str;
        String str2;
        String str3;
        ?? r1;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 4;
        int i8 = -1;
        byte b3 = 2;
        int i9 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj4;
                hh7 hh7Var = (hh7) obj3;
                df dfVar = (df) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    tL_webPage = gy6.d(hh7Var);
                    th = null;
                    z = true;
                } catch (Throwable th2) {
                    z = true;
                    lk4.g(th2, true);
                    th = th2;
                    tL_webPage = null;
                }
                an.h3(new sna(qx1Var, dfVar, zArr, (th != null || tL_webPage == null) ? false : z, hh7Var, tL_webPage));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                w83 w83Var = (w83) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(w83Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(c93.f);
                ofFloat.start();
                return;
            case 2:
                ((qx1) obj4).J9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (o) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final z3b z3bVar = (z3b) obj3;
                int[] iArr = (int[]) obj2;
                gpa gpaVar = (gpa) obj;
                float f3 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(z3bVar, hyg.e(40, 40, 3));
                    dialog2.setContentView(frameLayout);
                    dialog2.getWindow().setLayout(-1, -1);
                    dialog2.getWindow().clearFlags(1024);
                    dialog2.getWindow().clearFlags(67108864);
                    dialog2.getWindow().clearFlags(TLObject.FLAG_27);
                    dialog2.getWindow().addFlags(TLObject.FLAG_31);
                    dialog2.getWindow().addFlags(512);
                    dialog2.getWindow().addFlags(131072);
                    dialog2.getWindow().getAttributes().windowAnimations = 0;
                    dialog2.getWindow().getDecorView().setSystemUiVisibility(1792);
                    dialog2.getWindow().setStatusBarColor(0);
                    dialog2.getWindow().setNavigationBarColor(0);
                    an.q3(dialog2, fqd.v0(null, fqd.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        an.n3(dialog2, an.B(fqd.v0(null, fqd.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = an.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + an.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    z3bVar.setTranslationX(M2);
                    z3bVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / an.M(40.0f);
                    z3bVar.setPivotX(0.0f);
                    z3bVar.setPivotY(0.0f);
                    z3bVar.setScaleX(0.75f);
                    z3bVar.setScaleY(0.75f);
                    z3bVar.getViewTreeObserver().addOnDrawListener(new f02(z3bVar, gpaVar));
                    dialog2.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    e02 e02Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    dz3 dz3Var = a8b.q;
                    if (z3) {
                        a8bVar = null;
                        f2 = 0.5f;
                    } else {
                        a8b a8bVar3 = new a8b(chatActivityEnterView.t0, dz3Var);
                        f2 = 0.5f;
                        a8bVar3.m = wr1.k(0.5f, 750.0f, f);
                        a8bVar = a8bVar3;
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    dz3 dz3Var2 = a8b.r;
                    if (z4) {
                        dialog = dialog2;
                        a8bVar2 = null;
                    } else {
                        dialog = dialog2;
                        a8b a8bVar4 = new a8b(chatActivityEnterView.t0, dz3Var2);
                        a8bVar4.m = wr1.k(f2, 750.0f, f);
                        a8bVar2 = a8bVar4;
                    }
                    a8b a8bVar5 = new a8b(chatActivityEnterView.t0, a8b.v);
                    a8bVar5.m = wr1.k(0.0f, 750.0f, f);
                    final byte b4 = 0;
                    final Dialog dialog3 = dialog;
                    a8bVar5.a(new ez3() { // from class: yy1
                        @Override // ez3
                        public final void a(a8b a8bVar6, boolean z5, float f7, float f8) {
                            byte b5 = b4;
                            float f9 = f5;
                            float f10 = f4;
                            z3b z3bVar2 = z3bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b5) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        z3bVar2.setTranslationX(f10);
                                        z3bVar2.setTranslationY(f9);
                                        jpa jpaVar = chatActivityEnterView2.t0;
                                        jpaVar.getClass();
                                        jpaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new g02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        z3bVar2.setTranslationX(f10);
                                        z3bVar2.setTranslationY(f9);
                                        jpa jpaVar2 = chatActivityEnterView2.t0;
                                        jpaVar2.getClass();
                                        jpaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new g02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    a8b a8bVar6 = new a8b(z3bVar, a8b.o);
                    a8bVar6.b = lzg.a(M2, f4 - an.M(6.0f), M2);
                    a8bVar6.c = true;
                    a8bVar6.m = wr1.k(f4, 700.0f, 0.75f);
                    a8bVar6.h = f4 - an.M(6.0f);
                    a8b a8bVar7 = new a8b(z3bVar, a8b.p);
                    a8bVar7.b = lzg.a(f6, f6, an.M(6.0f) + f5);
                    a8bVar7.c = true;
                    a8bVar7.m = wr1.k(f5, 700.0f, 0.75f);
                    a8bVar7.g = an.M(6.0f) + f5;
                    a8bVar7.b(new h02(f5, z3bVar));
                    final byte b5 = 1;
                    a8bVar7.a(new ez3() { // from class: yy1
                        @Override // ez3
                        public final void a(a8b a8bVar62, boolean z5, float f7, float f8) {
                            byte b52 = b5;
                            float f9 = f5;
                            float f10 = f4;
                            z3b z3bVar2 = z3bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b52) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        z3bVar2.setTranslationX(f10);
                                        z3bVar2.setTranslationY(f9);
                                        jpa jpaVar = chatActivityEnterView2.t0;
                                        jpaVar.getClass();
                                        jpaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new g02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        z3bVar2.setTranslationX(f10);
                                        z3bVar2.setTranslationY(f9);
                                        jpa jpaVar2 = chatActivityEnterView2.t0;
                                        jpaVar2.getClass();
                                        jpaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new g02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    a8b a8bVar8 = new a8b(z3bVar, dz3Var);
                    a8bVar8.m = wr1.k(scaleX, 1000.0f, 1.0f);
                    a8b a8bVar9 = new a8b(z3bVar, dz3Var2);
                    a8bVar9.m = wr1.k(scaleX, 1000.0f, 1.0f);
                    e02Var.l(a8bVar, a8bVar2, a8bVar5, a8bVar6, a8bVar7, a8bVar8, a8bVar9);
                    return;
                }
                return;
            case 4:
                float f7 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                s65 s65Var = (s65) obj3;
                mse mseVar = (mse) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == s65Var) {
                    chatActivityEnterView2.z6 = null;
                }
                mseVar.setLanguagePillAlpha(1.0f);
                mseVar.setLanguageMenuUp(false);
                an.F2(frameLayout2);
                return;
            case 6:
                na2 na2Var = (na2) obj4;
                Context context = (Context) obj3;
                bqd bqdVar = (bqd) obj;
                long j = na2Var.n0;
                final z21 z21Var = new z21((Object) na2Var, obj2, (byte) 28);
                wd wdVar = new wd((byte) 10);
                if (bqdVar != null) {
                    i = bqdVar.f(fqd.d5);
                    i2 = bqdVar.f(fqd.b5);
                    bqdVar.f(fqd.sj);
                    bqdVar.f(fqd.wj);
                    bqdVar.f(fqd.y8);
                    bqdVar.f(fqd.A8);
                    bqdVar.f(fqd.c6);
                    i3 = bqdVar.f(fqd.Bi);
                    i4 = bqdVar.f(fqd.xi);
                    bqdVar.f(fqd.zi);
                } else {
                    int v0 = fqd.v0(null, fqd.d5, false);
                    int v02 = fqd.v0(null, fqd.b5, false);
                    fqd.v0(null, fqd.sj, false);
                    fqd.v0(null, fqd.wj, false);
                    fqd.v0(null, fqd.y8, false);
                    fqd.v0(null, fqd.A8, false);
                    fqd.v0(null, fqd.c6, false);
                    int v03 = fqd.v0(null, fqd.Bi, false);
                    int v04 = fqd.v0(null, fqd.xi, false);
                    fqd.v0(null, fqd.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = dl.a;
                if (context != null) {
                    final int g = (int) wp7.w1(aee.w0).r4.V.g(TimeUnit.SECONDS);
                    final xef xefVar = new xef(context, bqdVar);
                    Object obj5 = xefVar.b;
                    ((d01) obj5).x0 = false;
                    final o58 o58Var = new o58(context, bqdVar);
                    o58Var.setTextColor(i);
                    o58Var.setTextOffset(an.M(10.0f));
                    o58Var.setItemCount(5);
                    final fk fkVar = new fk(context, bqdVar);
                    fkVar.setWrapSelectorWheel(true);
                    fkVar.setAllItemsCount(24);
                    fkVar.setItemCount(5);
                    fkVar.setTextColor(i);
                    fkVar.setTextOffset(-an.M(10.0f));
                    gk gkVar = new gk(context, bqdVar);
                    gkVar.setWrapSelectorWheel(true);
                    gkVar.setAllItemsCount(60);
                    gkVar.setItemCount(5);
                    gkVar.setTextColor(i);
                    gkVar.setTextOffset(-an.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? ujVar = new uj(context, o58Var, fkVar, gkVar, (byte) 3);
                    ujVar.setOrientation(1);
                    frameLayout3.addView(ujVar, hyg.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    ujVar.addView(frameLayout4, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(oo6.M0(2131744280, null));
                    textView.setTextColor(i);
                    rw2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, hyg.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    hrd.X(textView2, fqd.k5, bqdVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(oo6.M0(2131744281, null));
                    y4h.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                    o58Var.setMinValue(0);
                    o58Var.setMaxValue(365);
                    o58Var.setWrapSelectorWheel(false);
                    o58Var.setFormatter(new vh((byte) 2));
                    yh yhVar = new yh(g, o58Var, fkVar, gkVar, textView2);
                    gk gkVar2 = gkVar;
                    o58Var.setOnValueChangedListener(yhVar);
                    fkVar.setMinValue(0);
                    fkVar.setMaxValue(23);
                    int i10 = i2;
                    linearLayout.addView(fkVar, hyg.l(0.2f, 0, q28.s4));
                    fkVar.setFormatter(new vh((byte) 3));
                    fkVar.setOnValueChangedListener(yhVar);
                    gkVar2.setMinValue(0);
                    gkVar2.setMaxValue(59);
                    gkVar2.setValue(0);
                    gkVar2.setFormatter(new vh((byte) 4));
                    linearLayout.addView(gkVar2, hyg.l(0.3f, 0, q28.s4));
                    gkVar2.setOnValueChangedListener(yhVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            gkVar2 = gkVar2;
                            gkVar2.setValue(calendar.get(12));
                            fkVar.setValue(calendar.get(11));
                            o58Var.setValue(timeInMillis);
                        } else {
                            gkVar2 = gkVar2;
                        }
                    }
                    final boolean[] zArr2 = {true};
                    dl.g(null, null, 0L, g, 3, o58Var, fkVar, gkVar2);
                    dl.e(textView2, o58Var, fkVar, gkVar2);
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i3);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    acVar.setBackground(xpd.e(i4, 24.0f));
                    ujVar.addView(acVar, hyg.t(-1, 48, 83, 14, 15, 14, 16));
                    final gk gkVar3 = gkVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            o58 o58Var2 = o58Var;
                            fk fkVar2 = fkVar;
                            gk gkVar4 = gkVar3;
                            boolean g2 = dl.g(null, null, 0L, j3, 3, o58Var2, fkVar2, gkVar4);
                            dl.e(textView2, o58Var2, fkVar2, gkVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, o58Var2.getValue());
                            calendar2.set(11, fkVar2.getValue());
                            calendar2.set(12, gkVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            z21Var.D((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((d01) xefVar.b).z0.run();
                        }
                    });
                    ujVar.addView(textView2, hyg.t(-1, -2, 83, 14, 0, 14, 16));
                    d01 d01Var = (d01) obj5;
                    d01Var.Q = viewGroup;
                    d01Var.show();
                    d01Var.setOnDismissListener(new h5(wdVar, zArr2, (byte) 3));
                    d01Var.p0(i10);
                    d01Var.E(i10);
                    return;
                }
                return;
            case 7:
                ((hb2) obj4).N.h5((jn0) obj3, (TL_iv.PageBlock) obj2);
                ((w66) obj).v();
                return;
            case 8:
                ((ke2) obj4).j0((df[]) obj3, (TLRPC.Chat) obj2, (yo5) obj);
                return;
            case 9:
                th2 th2Var = (th2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                th2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    th2Var.n0(twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                gk2 gk2Var2 = (gk2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gg ggVar = (gg) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ggVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk2Var2.getParentActivity());
                String M0 = oo6.M0(R.string.AppName, "AppName");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M0;
                dfVar2.X = oo6.a0(null, null, 2131754343, nee.r(user));
                alertDialog$Builder.j(oo6.M0(2131747396, "OK"), new te1((Object) ggVar, (byte) 27));
                alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                gk2Var2.showDialog(dfVar2);
                return;
            case 11:
                fk2 fk2Var2 = (fk2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                gk2 gk2Var3 = fk2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    an.h3(new jn7((Object) fk2Var2, (Object) new ArrayList(), (Object) new dv6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = oo6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i11 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                String[] strArr3 = strArr2;
                ArrayList arrayList4 = new ArrayList();
                dv6 dv6Var = new dv6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i12);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            gk2Var = gk2Var3;
                            strArr = strArr3;
                            F1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            gk2Var = gk2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                F1 = hh7.F1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                fk2Var = fk2Var2;
                                arrayList = arrayList2;
                                i5 = size;
                                i6 = i12;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                gk2Var3 = gk2Var;
                                fk2Var2 = fk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (F1 > 0) {
                            TLRPC.User b22 = gk2Var.getMessagesController().b2(Long.valueOf(F1));
                            i7 = size;
                            i6 = i12;
                            if (b22.id == gk2Var.getUserConfig().e()) {
                                fk2Var = fk2Var2;
                                arrayList = arrayList2;
                                i5 = i7;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                gk2Var3 = gk2Var;
                                fk2Var2 = fk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            } else {
                                lowerCase = nee.r(b22).toLowerCase();
                                String p = nee.p(b22);
                                String str4 = b22.first_name;
                                fk2Var = fk2Var2;
                                str2 = b22.last_name;
                                str = str4;
                                K = p;
                                z2 = false;
                            }
                        } else {
                            i7 = size;
                            i6 = i12;
                            TLRPC.Chat O0 = gk2Var.getMessagesController().O0(Long.valueOf(-F1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            K = xg2.K(O0, false);
                            str = O0.title;
                            fk2Var = fk2Var2;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i7;
                        String S02 = oo6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i11) {
                                boolean z6 = z5;
                                String str5 = strArr[i13];
                                if (lowerCase.startsWith(str5) || dd9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || dd9.s(" ", str5, S02)))) {
                                    str3 = lowerCase;
                                    r1 = 1;
                                } else if (K == null || !K.startsWith(str5)) {
                                    str3 = lowerCase;
                                    r1 = z6;
                                } else {
                                    str3 = lowerCase;
                                    r1 = 2;
                                }
                                if (r1 != 0) {
                                    if (r1 == 1) {
                                        arrayList5.add(an.s0(str, str2, str5));
                                    } else {
                                        arrayList5.add(an.s0(w50.i("@", K), null, "@" + str5));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i13++;
                                    z5 = r1;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i12 = i6 + 1;
                        strArr3 = strArr;
                        gk2Var3 = gk2Var;
                        fk2Var2 = fk2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                gk2 gk2Var4 = gk2Var3;
                String[] strArr4 = strArr3;
                fk2 fk2Var3 = fk2Var2;
                if (arrayList3 != null) {
                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                        TLRPC.User b23 = gk2Var4.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i14)).user_id));
                        if (b23.id != gk2Var4.getUserConfig().e()) {
                            String lowerCase3 = nee.r(b23).toLowerCase();
                            String S03 = oo6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i11) {
                                    String str6 = strArr4[i15];
                                    if (lowerCase3.startsWith(str6) || dd9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || dd9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = nee.p(b23);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(an.s0(b23.first_name, b23.last_name, str6));
                                        } else {
                                            arrayList5.add(an.s0("@" + nee.p(b23), null, "@" + str6));
                                        }
                                        arrayList4.add(b23);
                                        dv6Var.k(b23.id, b23);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                an.h3(new jn7((Object) fk2Var3, (Object) arrayList4, (Object) dv6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                di3 di3Var = (di3) obj4;
                ld0 ld0Var = (ld0) obj3;
                String str7 = ld0Var.a;
                h8e h8eVar = (h8e) obj2;
                jc0 jc0Var = (jc0) obj;
                di3Var.getClass();
                Logger logger = di3.f;
                try {
                    c8e a = di3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        h8eVar.c(new IllegalArgumentException(str8));
                    } else {
                        di3Var.e.i(new vy2(di3Var, ld0Var, ((qg1) a).a(jc0Var), b2));
                        h8eVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    h8eVar.c(e);
                    return;
                }
            case 13:
                f84 f84Var = (f84) obj4;
                df[] dfVarArr = (df[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                xef xefVar2 = (xef) obj;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                if (tLObject4 instanceof s1c) {
                    f31.u(((i84) f84Var.c.b).J.getContext(), ((s1c) tLObject4).url);
                    ((d01) xefVar2.b).z0.run();
                    return;
                }
                return;
            case 14:
                c94 c94Var = (c94) obj4;
                a7d a7dVar = (a7d) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = c94Var.s;
                d94 d94Var = c94Var.x;
                if (d94Var.Q == c94Var.b) {
                    d94Var.P = 0;
                    if (a7dVar.emoticon.equals(c94Var.a)) {
                        if (!(tLObject5 instanceof imc)) {
                            runnable.run();
                            return;
                        }
                        imc imcVar = (imc) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = imcVar.stickers.size();
                        while (i9 < size3) {
                            TLRPC.Document document = imcVar.stickers.get(i9);
                            if (c94Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i9++;
                        }
                        if (size2 != arrayList7.size()) {
                            c94Var.f.put(arrayList7, d94Var.R);
                            if (size2 == 0) {
                                c94Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                tk4 tk4Var = (tk4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                tk4Var.getClass();
                ThreadLocal threadLocal = tk4.k;
                long currentTimeMillis = System.currentTimeMillis();
                tk4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((hh7) arrayList8.get(i16)).L(false);
                    } catch (Throwable th3) {
                        try {
                            lk4.g(th3, true);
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
                tk4 tk4Var2 = (tk4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                tk4Var2.getClass();
                try {
                    tk4Var2.c();
                    sk4 sk4Var = new sk4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        sk4 f8 = tk4Var2.f(((r81) arrayList9.get(i17)).a, sk4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((r81) arrayList9.get(i17)).d = f8.c == 23;
                                arrayList10.add((r81) arrayList9.get(i17));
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
                ((il4) obj4).s((String) obj3, (String) obj2, (ynb) obj, null, true, false);
                return;
            case 18:
                gw4 gw4Var = (gw4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                ege egeVar = (ege) obj;
                gw4Var.t2 = -1;
                e eVar = gw4Var.q1;
                yn4.F0((TLRPC.TL_error) obj3, eVar, w51.b0(eVar));
                if (tLObject6 == null) {
                    gw4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject6;
                    ArrayList<p8c> arrayList11 = updates.updates;
                    if (arrayList11.isEmpty()) {
                        p8c p8cVar = updates.update;
                        if (p8cVar instanceof eac) {
                            i8 = ((eac) p8cVar).id;
                        }
                    } else {
                        while (true) {
                            if (i9 < arrayList11.size()) {
                                if (arrayList11.get(i9) instanceof eac) {
                                    i8 = ((eac) arrayList11.get(i9)).id;
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                }
                if (gw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                    eVar.getMessagesController().p3(true, new e91(gw4Var, egeVar, i8, b3));
                    return;
                }
                if (gw4Var.U1 != null) {
                    eVar.getMessagesController().F(gw4Var.S1, true);
                }
                gw4Var.u2 = true;
                gw4Var.dismiss();
                egeVar.a(Integer.valueOf(i8));
                return;
            case 19:
                ((yp3) obj4).Y4(((Integer) obj3).intValue());
                an.i3(new dn4((ow1) obj2, (e) obj, (byte) 18), 200L);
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
                nl5 nl5Var = (nl5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                xac xacVar = (xac) obj;
                k5 k5Var = nl5Var.m1;
                vg2 vg2Var = new vg2();
                nl5Var.S2 = vg2Var;
                vg2Var.b = new TLRPC.TL_groupCall();
                vg2 vg2Var2 = nl5Var.S2;
                TLRPC.GroupCall groupCall = vg2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                vg2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = nl5Var.b4;
                groupCall.flags |= 128;
                vg2Var2.C = k5Var;
                vg2Var2.y(inputPeer);
                vg2 vg2Var3 = nl5Var.S2;
                TLRPC.GroupCall groupCall2 = vg2Var3.b;
                TLRPC.GroupCall groupCall3 = xacVar.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                vg2Var3.f();
                tl5 tl5Var = nl5Var.g4;
                vg2 vg2Var4 = nl5Var.S2;
                tl5Var.c = vg2Var4;
                nl5Var.S3.setGroupCall(vg2Var4);
                un5 un5Var = nl5Var.f4;
                vg2 vg2Var5 = nl5Var.S2;
                un5Var.c = vg2Var5;
                nl5Var.U1.J0(k5Var.a, vg2Var5.h(false));
                wp7 w1 = wp7.w1(k5Var.a);
                vg2 vg2Var6 = nl5Var.S2;
                w1.o4(vg2Var6.c, vg2Var6);
                return;
        }
    }

    public /* synthetic */ wq1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ wq1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
