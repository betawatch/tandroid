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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xq1(e eVar, TLRPC.TL_error tL_error, f31 f31Var, df dfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = f31Var;
        this.e = dfVar;
    }

    private final void a() {
        j55 j55Var = (j55) this.c;
        ((wn1) this.d).X0(j55Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        f31 f31Var = (f31) this.b;
        df dfVar = (df) this.e;
        if (eVar != null && tL_error != null) {
            x51.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof rx1) && tL_error == null) {
            ((rx1) eVar).Tc();
        }
        f31Var.c(false);
        dfVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        re5 re5Var = (re5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        re5Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        me5 me5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            qhe qheVar = (qhe) cVar.q.remove(wallettransaction);
            if (qheVar != null) {
                qheVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (me5Var = cVar.o) != null) {
                me5Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        ee5 ee5Var = (ee5) this.d;
        String str = (String) this.e;
        pg5 pg5Var = (pg5) this.b;
        if (bArr == null) {
            ee5Var.a(str);
        } else {
            pg5Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        wg5 wg5Var = (wg5) this.c;
        re5 re5Var = (re5) this.d;
        tg5 tg5Var = (tg5) this.e;
        ee5 ee5Var = (ee5) this.b;
        try {
            jSONObject = WalletEngine2.signData(re5Var, tg5Var.a, tg5Var.h, tg5Var.g, d6h.c(tg5Var.k), wg5.n(tg5Var.a.manifest.url), wg5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = wg5.h("sign data", e);
            jSONObject = null;
        }
        an.h3(new ul7((Object) wg5Var, (Object) tg5Var, (Object) re5Var, (Object) ee5Var, (Object) jSONObject, (Object) h, (byte) 16));
    }

    private final void g() {
        ((wg5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (z92) this.b);
    }

    private final void h() {
        wg5 wg5Var = (wg5) this.c;
        sg5 sg5Var = (sg5) this.d;
        eq3 eq3Var = (eq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = wg5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        ee5 ee5Var = new ee5((Object) sg5Var, (Object) eq3Var, (byte) 4);
        if (A == null || bArr == null) {
            ee5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new uf5(wg5Var, ee5Var, tonconnectsession, A, bArr, sg5Var, (byte) 0));
        }
    }

    private final void i() {
        int i;
        jh5 jh5Var = (jh5) this.c;
        z71 z71Var = (z71) this.d;
        int[] iArr = (int[]) this.e;
        z71 z71Var2 = (z71) this.b;
        boolean a = jh5Var.a();
        boolean z = false;
        z71Var.setText(qo6.M0(iArr[0] == 2 ? 2131742350 : 2131742611, null));
        z71Var.setEnabled((a || jh5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !jh5Var.d) {
            z = true;
        }
        z71Var2.setEnabled(z);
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
        z8b z8bVar;
        Dialog dialog;
        z8b z8bVar2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup;
        hk2 hk2Var;
        String[] strArr;
        gk2 gk2Var;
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
                rx1 rx1Var = (rx1) obj4;
                vh7 vh7Var = (vh7) obj3;
                df dfVar = (df) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    tL_webPage = uy6.d(vh7Var);
                    th = null;
                    z = true;
                } catch (Throwable th2) {
                    z = true;
                    mk4.g(th2, true);
                    th = th2;
                    tL_webPage = null;
                }
                an.h3(new roa(rx1Var, dfVar, zArr, (th != null || tL_webPage == null) ? false : z, vh7Var, tL_webPage));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                x83 x83Var = (x83) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(x83Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(d93.f);
                ofFloat.start();
                return;
            case 2:
                ((rx1) obj4).J9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (o) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final y4b y4bVar = (y4b) obj3;
                int[] iArr = (int[]) obj2;
                fqa fqaVar = (fqa) obj;
                float f3 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(y4bVar, tzg.e(40, 40, 3));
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
                    an.q3(dialog2, ord.v0(null, ord.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        an.n3(dialog2, an.B(ord.v0(null, ord.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = an.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + an.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    y4bVar.setTranslationX(M2);
                    y4bVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / an.M(40.0f);
                    y4bVar.setPivotX(0.0f);
                    y4bVar.setPivotY(0.0f);
                    y4bVar.setScaleX(0.75f);
                    y4bVar.setScaleY(0.75f);
                    y4bVar.getViewTreeObserver().addOnDrawListener(new g02(y4bVar, fqaVar));
                    dialog2.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    f02 f02Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    ez3 ez3Var = z8b.q;
                    if (z3) {
                        z8bVar = null;
                        f2 = 0.5f;
                    } else {
                        z8b z8bVar3 = new z8b(chatActivityEnterView.t0, ez3Var);
                        f2 = 0.5f;
                        z8bVar3.m = xr1.k(0.5f, 750.0f, f);
                        z8bVar = z8bVar3;
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    ez3 ez3Var2 = z8b.r;
                    if (z4) {
                        dialog = dialog2;
                        z8bVar2 = null;
                    } else {
                        dialog = dialog2;
                        z8b z8bVar4 = new z8b(chatActivityEnterView.t0, ez3Var2);
                        z8bVar4.m = xr1.k(f2, 750.0f, f);
                        z8bVar2 = z8bVar4;
                    }
                    z8b z8bVar5 = new z8b(chatActivityEnterView.t0, z8b.v);
                    z8bVar5.m = xr1.k(0.0f, 750.0f, f);
                    final byte b4 = 0;
                    final Dialog dialog3 = dialog;
                    z8bVar5.a(new fz3() { // from class: zy1
                        @Override // fz3
                        public final void a(z8b z8bVar6, boolean z5, float f7, float f8) {
                            byte b5 = b4;
                            float f9 = f5;
                            float f10 = f4;
                            y4b y4bVar2 = y4bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b5) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        y4bVar2.setTranslationX(f10);
                                        y4bVar2.setTranslationY(f9);
                                        iqa iqaVar = chatActivityEnterView2.t0;
                                        iqaVar.getClass();
                                        iqaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new h02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        y4bVar2.setTranslationX(f10);
                                        y4bVar2.setTranslationY(f9);
                                        iqa iqaVar2 = chatActivityEnterView2.t0;
                                        iqaVar2.getClass();
                                        iqaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new h02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    z8b z8bVar6 = new z8b(y4bVar, z8b.o);
                    z8bVar6.b = x0h.a(M2, f4 - an.M(6.0f), M2);
                    z8bVar6.c = true;
                    z8bVar6.m = xr1.k(f4, 700.0f, 0.75f);
                    z8bVar6.h = f4 - an.M(6.0f);
                    z8b z8bVar7 = new z8b(y4bVar, z8b.p);
                    z8bVar7.b = x0h.a(f6, f6, an.M(6.0f) + f5);
                    z8bVar7.c = true;
                    z8bVar7.m = xr1.k(f5, 700.0f, 0.75f);
                    z8bVar7.g = an.M(6.0f) + f5;
                    z8bVar7.b(new i02(f5, y4bVar));
                    final byte b5 = 1;
                    z8bVar7.a(new fz3() { // from class: zy1
                        @Override // fz3
                        public final void a(z8b z8bVar62, boolean z5, float f7, float f8) {
                            byte b52 = b5;
                            float f9 = f5;
                            float f10 = f4;
                            y4b y4bVar2 = y4bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b52) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        y4bVar2.setTranslationX(f10);
                                        y4bVar2.setTranslationY(f9);
                                        iqa iqaVar = chatActivityEnterView2.t0;
                                        iqaVar.getClass();
                                        iqaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new h02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        y4bVar2.setTranslationX(f10);
                                        y4bVar2.setTranslationY(f9);
                                        iqa iqaVar2 = chatActivityEnterView2.t0;
                                        iqaVar2.getClass();
                                        iqaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new h02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    z8b z8bVar8 = new z8b(y4bVar, ez3Var);
                    z8bVar8.m = xr1.k(scaleX, 1000.0f, 1.0f);
                    z8b z8bVar9 = new z8b(y4bVar, ez3Var2);
                    z8bVar9.m = xr1.k(scaleX, 1000.0f, 1.0f);
                    f02Var.l(z8bVar, z8bVar2, z8bVar5, z8bVar6, z8bVar7, z8bVar8, z8bVar9);
                    return;
                }
                return;
            case 4:
                float f7 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                t65 t65Var = (t65) obj3;
                bue bueVar = (bue) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == t65Var) {
                    chatActivityEnterView2.z6 = null;
                }
                bueVar.setLanguagePillAlpha(1.0f);
                bueVar.setLanguageMenuUp(false);
                an.F2(frameLayout2);
                return;
            case 6:
                oa2 oa2Var = (oa2) obj4;
                Context context = (Context) obj3;
                krd krdVar = (krd) obj;
                long j = oa2Var.n0;
                final a31 a31Var = new a31((Object) oa2Var, obj2, (byte) 28);
                wd wdVar = new wd((byte) 10);
                if (krdVar != null) {
                    i = krdVar.f(ord.d5);
                    i2 = krdVar.f(ord.b5);
                    krdVar.f(ord.sj);
                    krdVar.f(ord.wj);
                    krdVar.f(ord.y8);
                    krdVar.f(ord.A8);
                    krdVar.f(ord.c6);
                    i3 = krdVar.f(ord.Bi);
                    i4 = krdVar.f(ord.xi);
                    krdVar.f(ord.zi);
                } else {
                    int v0 = ord.v0(null, ord.d5, false);
                    int v02 = ord.v0(null, ord.b5, false);
                    ord.v0(null, ord.sj, false);
                    ord.v0(null, ord.wj, false);
                    ord.v0(null, ord.y8, false);
                    ord.v0(null, ord.A8, false);
                    ord.v0(null, ord.c6, false);
                    int v03 = ord.v0(null, ord.Bi, false);
                    int v04 = ord.v0(null, ord.xi, false);
                    ord.v0(null, ord.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = dl.a;
                if (context != null) {
                    final int g = (int) kq7.w1(mfe.w0).r4.W.g(TimeUnit.SECONDS);
                    final mgf mgfVar = new mgf(context, krdVar);
                    Object obj5 = mgfVar.b;
                    ((d01) obj5).x0 = false;
                    final c68 c68Var = new c68(context, krdVar);
                    c68Var.setTextColor(i);
                    c68Var.setTextOffset(an.M(10.0f));
                    c68Var.setItemCount(5);
                    final fk fkVar = new fk(context, krdVar);
                    fkVar.setWrapSelectorWheel(true);
                    fkVar.setAllItemsCount(24);
                    fkVar.setItemCount(5);
                    fkVar.setTextColor(i);
                    fkVar.setTextOffset(-an.M(10.0f));
                    gk gkVar = new gk(context, krdVar);
                    gkVar.setWrapSelectorWheel(true);
                    gkVar.setAllItemsCount(60);
                    gkVar.setItemCount(5);
                    gkVar.setTextColor(i);
                    gkVar.setTextOffset(-an.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? ujVar = new uj(context, c68Var, fkVar, gkVar, (byte) 3);
                    ujVar.setOrientation(1);
                    frameLayout3.addView(ujVar, tzg.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    ujVar.addView(frameLayout4, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(qo6.M0(2131744280, null));
                    textView.setTextColor(i);
                    sw2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    qsd.X(textView2, ord.k5, krdVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(qo6.M0(2131744281, null));
                    m6h.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                    c68Var.setMinValue(0);
                    c68Var.setMaxValue(365);
                    c68Var.setWrapSelectorWheel(false);
                    c68Var.setFormatter(new vh((byte) 2));
                    yh yhVar = new yh(g, c68Var, fkVar, gkVar, textView2);
                    gk gkVar2 = gkVar;
                    c68Var.setOnValueChangedListener(yhVar);
                    fkVar.setMinValue(0);
                    fkVar.setMaxValue(23);
                    int i10 = i2;
                    linearLayout.addView(fkVar, tzg.l(0.2f, 0, e38.s4));
                    fkVar.setFormatter(new vh((byte) 3));
                    fkVar.setOnValueChangedListener(yhVar);
                    gkVar2.setMinValue(0);
                    gkVar2.setMaxValue(59);
                    gkVar2.setValue(0);
                    gkVar2.setFormatter(new vh((byte) 4));
                    linearLayout.addView(gkVar2, tzg.l(0.3f, 0, e38.s4));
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
                            c68Var.setValue(timeInMillis);
                        } else {
                            gkVar2 = gkVar2;
                        }
                    }
                    final boolean[] zArr2 = {true};
                    dl.g(null, null, 0L, g, 3, c68Var, fkVar, gkVar2);
                    dl.e(textView2, c68Var, fkVar, gkVar2);
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i3);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    acVar.setBackground(grd.e(i4, 24.0f));
                    ujVar.addView(acVar, tzg.t(-1, 48, 83, 14, 15, 14, 16));
                    final gk gkVar3 = gkVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            c68 c68Var2 = c68Var;
                            fk fkVar2 = fkVar;
                            gk gkVar4 = gkVar3;
                            boolean g2 = dl.g(null, null, 0L, j3, 3, c68Var2, fkVar2, gkVar4);
                            dl.e(textView2, c68Var2, fkVar2, gkVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, c68Var2.getValue());
                            calendar2.set(11, fkVar2.getValue());
                            calendar2.set(12, gkVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            a31Var.D((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((d01) mgfVar.b).z0.run();
                        }
                    });
                    ujVar.addView(textView2, tzg.t(-1, -2, 83, 14, 0, 14, 16));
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
                ((ib2) obj4).N.h5((jn0) obj3, (TL_iv.PageBlock) obj2);
                ((y66) obj).v();
                return;
            case 8:
                ((le2) obj4).j0((df[]) obj3, (TLRPC.Chat) obj2, (ap5) obj);
                return;
            case 9:
                uh2 uh2Var = (uh2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                uh2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    uh2Var.n0(twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                hk2 hk2Var2 = (hk2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gg ggVar = (gg) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ggVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk2Var2.getParentActivity());
                String M0 = qo6.M0(R.string.AppName, "AppName");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M0;
                dfVar2.X = qo6.a0(null, null, 2131754343, zfe.r(user));
                alertDialog$Builder.j(qo6.M0(2131747396, "OK"), new ue1((Object) ggVar, (byte) 27));
                alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                hk2Var2.showDialog(dfVar2);
                return;
            case 11:
                gk2 gk2Var2 = (gk2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                hk2 hk2Var3 = gk2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    an.h3(new yn7((Object) gk2Var2, (Object) new ArrayList(), (Object) new fv6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = qo6.D0().S0(lowerCase2, true, false);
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
                fv6 fv6Var = new fv6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i12);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            hk2Var = hk2Var3;
                            strArr = strArr3;
                            F1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            hk2Var = hk2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                F1 = vh7.F1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                gk2Var = gk2Var2;
                                arrayList = arrayList2;
                                i5 = size;
                                i6 = i12;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                hk2Var3 = hk2Var;
                                gk2Var2 = gk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (F1 > 0) {
                            TLRPC.User b22 = hk2Var.getMessagesController().b2(Long.valueOf(F1));
                            i7 = size;
                            i6 = i12;
                            if (b22.id == hk2Var.getUserConfig().e()) {
                                gk2Var = gk2Var2;
                                arrayList = arrayList2;
                                i5 = i7;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                hk2Var3 = hk2Var;
                                gk2Var2 = gk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            } else {
                                lowerCase = zfe.r(b22).toLowerCase();
                                String p = zfe.p(b22);
                                String str4 = b22.first_name;
                                gk2Var = gk2Var2;
                                str2 = b22.last_name;
                                str = str4;
                                K = p;
                                z2 = false;
                            }
                        } else {
                            i7 = size;
                            i6 = i12;
                            TLRPC.Chat O0 = hk2Var.getMessagesController().O0(Long.valueOf(-F1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            K = yg2.K(O0, false);
                            str = O0.title;
                            gk2Var = gk2Var2;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i7;
                        String S02 = qo6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i11) {
                                boolean z6 = z5;
                                String str5 = strArr[i13];
                                if (lowerCase.startsWith(str5) || de9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || de9.s(" ", str5, S02)))) {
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
                        hk2Var3 = hk2Var;
                        gk2Var2 = gk2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                hk2 hk2Var4 = hk2Var3;
                String[] strArr4 = strArr3;
                gk2 gk2Var3 = gk2Var2;
                if (arrayList3 != null) {
                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                        TLRPC.User b23 = hk2Var4.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i14)).user_id));
                        if (b23.id != hk2Var4.getUserConfig().e()) {
                            String lowerCase3 = zfe.r(b23).toLowerCase();
                            String S03 = qo6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i11) {
                                    String str6 = strArr4[i15];
                                    if (lowerCase3.startsWith(str6) || de9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || de9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = zfe.p(b23);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(an.s0(b23.first_name, b23.last_name, str6));
                                        } else {
                                            arrayList5.add(an.s0("@" + zfe.p(b23), null, "@" + str6));
                                        }
                                        arrayList4.add(b23);
                                        fv6Var.k(b23.id, b23);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                an.h3(new yn7((Object) gk2Var3, (Object) arrayList4, (Object) fv6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                ei3 ei3Var = (ei3) obj4;
                ld0 ld0Var = (ld0) obj3;
                String str7 = ld0Var.a;
                t9e t9eVar = (t9e) obj2;
                jc0 jc0Var = (jc0) obj;
                ei3Var.getClass();
                Logger logger = ei3.f;
                try {
                    o9e a = ei3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        t9eVar.c(new IllegalArgumentException(str8));
                    } else {
                        ei3Var.e.i(new wy2(ei3Var, ld0Var, ((rg1) a).a(jc0Var), b2));
                        t9eVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    t9eVar.c(e);
                    return;
                }
            case 13:
                g84 g84Var = (g84) obj4;
                df[] dfVarArr = (df[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                mgf mgfVar2 = (mgf) obj;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                if (tLObject4 instanceof z2c) {
                    g31.u(((j84) g84Var.c.b).J.getContext(), ((z2c) tLObject4).url);
                    ((d01) mgfVar2.b).z0.run();
                    return;
                }
                return;
            case 14:
                d94 d94Var = (d94) obj4;
                k8d k8dVar = (k8d) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = d94Var.s;
                e94 e94Var = d94Var.x;
                if (e94Var.Q == d94Var.b) {
                    e94Var.P = 0;
                    if (k8dVar.emoticon.equals(d94Var.a)) {
                        if (!(tLObject5 instanceof qnc)) {
                            runnable.run();
                            return;
                        }
                        qnc qncVar = (qnc) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = qncVar.stickers.size();
                        while (i9 < size3) {
                            TLRPC.Document document = qncVar.stickers.get(i9);
                            if (d94Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i9++;
                        }
                        if (size2 != arrayList7.size()) {
                            d94Var.f.put(arrayList7, e94Var.R);
                            if (size2 == 0) {
                                d94Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                uk4 uk4Var = (uk4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                uk4Var.getClass();
                ThreadLocal threadLocal = uk4.k;
                long currentTimeMillis = System.currentTimeMillis();
                uk4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((vh7) arrayList8.get(i16)).L(false);
                    } catch (Throwable th3) {
                        try {
                            mk4.g(th3, true);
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
                uk4 uk4Var2 = (uk4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                uk4Var2.getClass();
                try {
                    uk4Var2.c();
                    tk4 tk4Var = new tk4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        tk4 f8 = uk4Var2.f(((s81) arrayList9.get(i17)).a, tk4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((s81) arrayList9.get(i17)).d = f8.c == 23;
                                arrayList10.add((s81) arrayList9.get(i17));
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
                ((jl4) obj4).s((String) obj3, (String) obj2, (xob) obj, null, true, false);
                return;
            case 18:
                hw4 hw4Var = (hw4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                qhe qheVar = (qhe) obj;
                hw4Var.t2 = -1;
                e eVar = hw4Var.q1;
                zn4.F0((TLRPC.TL_error) obj3, eVar, x51.b0(eVar));
                if (tLObject6 == null) {
                    hw4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject6;
                    ArrayList<x9c> arrayList11 = updates.updates;
                    if (arrayList11.isEmpty()) {
                        x9c x9cVar = updates.update;
                        if (x9cVar instanceof mbc) {
                            i8 = ((mbc) x9cVar).id;
                        }
                    } else {
                        while (true) {
                            if (i9 < arrayList11.size()) {
                                if (arrayList11.get(i9) instanceof mbc) {
                                    i8 = ((mbc) arrayList11.get(i9)).id;
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                }
                if (hw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                    eVar.getMessagesController().p3(true, new f91(hw4Var, qheVar, i8, b3));
                    return;
                }
                if (hw4Var.U1 != null) {
                    eVar.getMessagesController().F(hw4Var.S1, true);
                }
                hw4Var.u2 = true;
                hw4Var.dismiss();
                qheVar.a(Integer.valueOf(i8));
                return;
            case 19:
                ((zp3) obj4).Y4(((Integer) obj3).intValue());
                an.i3(new en4((pw1) obj2, (e) obj, (byte) 18), 200L);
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
                pl5 pl5Var = (pl5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                fcc fccVar = (fcc) obj;
                k5 k5Var = pl5Var.m1;
                wg2 wg2Var = new wg2();
                pl5Var.S2 = wg2Var;
                wg2Var.b = new TLRPC.TL_groupCall();
                wg2 wg2Var2 = pl5Var.S2;
                TLRPC.GroupCall groupCall = wg2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                wg2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = pl5Var.b4;
                groupCall.flags |= 128;
                wg2Var2.C = k5Var;
                wg2Var2.y(inputPeer);
                wg2 wg2Var3 = pl5Var.S2;
                TLRPC.GroupCall groupCall2 = wg2Var3.b;
                TLRPC.GroupCall groupCall3 = fccVar.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                wg2Var3.f();
                vl5 vl5Var = pl5Var.g4;
                wg2 wg2Var4 = pl5Var.S2;
                vl5Var.c = wg2Var4;
                pl5Var.S3.setGroupCall(wg2Var4);
                wn5 wn5Var = pl5Var.f4;
                wg2 wg2Var5 = pl5Var.S2;
                wn5Var.c = wg2Var5;
                pl5Var.U1.J0(k5Var.a, wg2Var5.h(false));
                kq7 w1 = kq7.w1(k5Var.a);
                wg2 wg2Var6 = pl5Var.S2;
                w1.o4(wg2Var6.c, wg2Var6);
                return;
        }
    }

    public /* synthetic */ xq1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ xq1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
