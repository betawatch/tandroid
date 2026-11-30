// default package

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu9 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        ub9 L;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                av9 av9Var = (av9) obj3;
                uh8 uh8Var = (uh8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (uh8Var != null) {
                    uh8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                av9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                iv4 iv4Var = (iv4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = hl.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + hl.m) + hl.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + hl.m) + hl.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, xrb.I.o() ? 0.04f : 0.25f);
                hl.h(colorMatrix, xrb.I.o() ? -0.04f : -0.07f);
                Bitmap l = hl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(xrb.I.o() ? 2.0f : 3.0f);
                hl.h(colorMatrix2, xrb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = hl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                iv4Var.a(l, l2);
                break;
            case 2:
                c2a c2aVar = (c2a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                c2aVar.f = bitmap2;
                Paint paint = new Paint(1);
                c2aVar.n = paint;
                Bitmap bitmap3 = c2aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                c2aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                hl.i(colorMatrix3, xrb.I.o() ? 0.05f : 0.25f);
                hl.h(colorMatrix3, xrb.I.o() ? -0.02f : -0.04f);
                c2aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                c2aVar.r = new Matrix();
                break;
            case 3:
                s8a s8aVar = (s8a) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = s8aVar.U1;
                Runnable runnable = s8aVar.b2;
                if (runnable != null) {
                    runnable.run();
                }
                s8aVar.dismiss();
                lq7.f(wec.t0).k(lq7.T2, new Object[0]);
                hl.e3(new lt8(user, (byte) 1), 250L);
                ef7.s1(s8aVar.T1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                iba ibaVar = (iba) obj2;
                ibaVar.Q = ((Long) obj).longValue();
                ((kba) obj3).q0(ibaVar);
                break;
            case 5:
                ((mfa) obj3).g0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                ef7 ef7Var = (ef7) obj3;
                ew5 ew5Var = (ew5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ef7Var.S4(true);
                    if (S != null) {
                        e31.b0(S).P(R.raw.chats_infotip, hl.E2(hl.O2(xd6.M0(2131745294, null), -1, 2, new sv8(S, (byte) 26), null), true)).k(true);
                    }
                    ew5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    e31.b0(S).I(R.raw.error, xd6.M0(2131754296, null), xd6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((yma) obj3).x0((TL_stories.StoryItem) obj2, (t9b) obj);
                break;
            case 8:
                ((sya) obj3).M1((id) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                sya syaVar = (sya) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                oya oyaVar = syaVar.a2;
                bc[] bcVarArr = syaVar.o2;
                d51 d51Var = syaVar.f2;
                if (stargiftupgradepreview != null) {
                    oyaVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    syaVar.A2(1, false, null);
                    oyaVar.i(1, xd6.M0(2131750087, null), xd6.a0(null, null, 2131750088, str), null);
                    bcVarArr[0].setText(xd6.M0(2131749804, null));
                    bcVarArr[1].setText(xd6.M0(2131749801, null));
                    bcVarArr[2].setText(xd6.M0(2131749798, null));
                    syaVar.q2.setVisibility(8);
                    syaVar.p2.setVisibility(8);
                    d51Var.setFilled(true);
                    d51Var.i(xd6.M0(2131747550, null), false, true);
                    d51Var.g(null, false);
                    d51Var.setOnClickListener(new bva(syaVar, (byte) 17));
                    syaVar.show();
                    break;
                }
                break;
            case 10:
                sya syaVar2 = (sya) obj3;
                ty4[] ty4VarArr = (ty4[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    ty4 ty4Var = ty4VarArr[0];
                    TL_stars.TL_starGiftUnique B1 = syaVar2.B1();
                    if (syaVar2.F2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        long e = wec.h(syaVar2.a).e();
                        TextView textView = new TextView(syaVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = xrb.r5;
                        vsb.X(textView, i3, syaVar2.J0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new gd6(hl.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = ef7.s1(syaVar2.a).j1(e);
                        depositstargift.slug = B1.slug;
                        ConnectionsManager.getInstance(syaVar2.a).sendRequestTyped(depositstargift, new ic(b3), new a65((Object) syaVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar2.J0, syaVar2.getContext());
                        String M0 = xd6.M0(2131750058, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131750056, null);
                        TLRPC.User f2 = wec.h(syaVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(syaVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(syaVar2.getContext());
                        int M = hl.M(20.0f);
                        int i4 = xrb.j5;
                        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.045f, xrb.v0(i4, syaVar2.J0)));
                        rsb K = vsb.K(0.045f, i4);
                        trb trbVar = syaVar2.J0;
                        frameLayout.setBackground(b0);
                        vsb.j(frameLayout, b0, K, null, trbVar);
                        de0 de0Var = new de0(syaVar2.getContext());
                        de0Var.setRoundRadius(hl.M(21.0f));
                        rb0 rb0Var = new rb0((trb) null);
                        rb0Var.q(f2);
                        de0Var.g(f2, rb0Var);
                        frameLayout.addView(de0Var, rwe.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(syaVar2.getContext());
                        ls2.s(textView2, 1, 16.0f);
                        vsb.X(textView2, i4, syaVar2.J0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(bw3.m(jfc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, rwe.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(syaVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        vsb.X(textView3, i3, syaVar2.J0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(ka8.f().e("+" + f2.phone));
                            } else if (jfc.p(f2) != null) {
                                textView3.setText("@" + jfc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, rwe.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, rwe.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(syaVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        vsb.X(textView4, i4, syaVar2.J0);
                        jl9.p(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, rwe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(syaVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        syaVar2.c1(linearLayout2, R.drawable.msg_openprofile, 14, i3, xd6.M0(2131748048, null), true);
                        syaVar2.c1(linearLayout2, R.drawable.menu_gift, 14, i3, xd6.M0(2131746395, null), false);
                        linearLayout.addView(linearLayout2, rwe.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, rwe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        idVar.H = (byte) 20;
                        alertDialog$Builder.j(xd6.M0(2131750060, null), new qo1(syaVar2, e, stargiftdepositpayloadArr, jArr, ty4Var));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        idVar.setOnDismissListener(new gf(zArr, runnableArr, (byte) 15));
                        idVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    ty4 ty4Var2 = ty4VarArr[0];
                    TL_stars.TL_starGiftUnique B12 = syaVar2.B1();
                    if (syaVar2.F2() != null && B12 != null && !TextUtils.isEmpty(B12.slug)) {
                        id idVar2 = new id(3, syaVar2.J0, syaVar2.getContext());
                        idVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ef7.s1(syaVar2.a).j1(longValue);
                        depositstargift2.slug = B12.slug;
                        ConnectionsManager.getInstance(syaVar2.a).sendRequestTyped(depositstargift2, new ic((byte) 0), new mm3(syaVar2, idVar2, ty4Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((pxa) obj2).a((TL_stars.StarGift) obj, true);
                ((rxa) obj3).d(true);
                break;
            case 12:
                xxa xxaVar = (xxa) obj3;
                pj pjVar = (pj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                m01 m01Var = xxaVar.o;
                if (m01Var != null && pjVar == xxaVar.t) {
                    m01Var.c(false);
                }
                xxaVar.s.remove(pjVar);
                if (tL_payments_paymentFormStarGift != null) {
                    xxaVar.r.put(pjVar, new vxa(pjVar, tL_payments_paymentFormStarGift));
                    xxaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((ggc) obj3).a((oj) obj, new lqa(obj2, (byte) 14));
                break;
            case 14:
                pdb pdbVar = (pdb) obj3;
                ((jw5) obj2).v();
                pdbVar.h(true);
                udb udbVar = pdbVar.a0;
                aeb aebVar = udbVar.R1;
                if (aebVar != null) {
                    aebVar.a(new HashSet(udbVar.u1));
                    break;
                }
                break;
            case 15:
                pdb pdbVar2 = (pdb) obj3;
                pdbVar2.a0.A1 = true;
                ((i23[]) obj2)[0].dismiss();
                pdbVar2.h(true);
                break;
            case 16:
                qeb qebVar = (qeb) obj3;
                ngc ngcVar = (ngc) obj2;
                Integer num = (Integer) obj;
                qfb qfbVar = qebVar.a;
                boolean q0 = qfbVar.q0();
                int i5 = qfbVar.c;
                if (q0) {
                    try {
                        qfbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                qfbVar.Q1 = false;
                jc1 jc1Var = qfbVar.D0;
                if (jc1Var != null) {
                    jc1Var.g(false);
                }
                if (qfbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(qfbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            zbb m = zbb.m(qfbVar.H1, r8);
                            m.J0 = qfbVar.w0;
                            m.K0 = qfbVar.x0;
                            if (qfbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = lq7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    zbb m2 = zbb.m(qfbVar.H1, i6);
                    m2.J0 = qfbVar.w0;
                    m2.K0 = qfbVar.x0;
                    if (qfbVar.B0.i()) {
                        qfbVar.L1 = m2;
                        wdb.a(i5, m2);
                        qfbVar.M1 = false;
                        if (ngcVar != null) {
                            ngcVar.a(new oeb(qebVar, b2));
                            break;
                        } else {
                            qfbVar.J(1, true);
                            break;
                        }
                    } else {
                        qfbVar.H1 = null;
                        if (qfbVar.B0.l(m2)) {
                            zbb a = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
                            qfbVar.L1 = a;
                            wdb.a(i5, a);
                            qfbVar.M1 = false;
                            if (ngcVar != null) {
                                ngcVar.a(null);
                            }
                        } else if (ngcVar != null) {
                            ngcVar.a(null);
                        }
                        qfbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    qia.r0 = false;
                    qia.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    ra9 ra9Var = themeActivity.b;
                    if (ra9Var != null && ra9Var.H && (L = ra9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                pcb pcbVar = (pcb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    pcbVar.run();
                    break;
                } else {
                    e31.b0(themeActivity2).I(R.raw.error, xd6.M0(2131754296, null), xd6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                hwb hwbVar = (hwb) obj3;
                cwb cwbVar = (cwb) obj2;
                Float f3 = (Float) obj;
                hwbVar.getClass();
                cwbVar.i = f3.floatValue();
                bwb bwbVar = hwbVar.a;
                if (bwbVar != null) {
                    bwbVar.B0(f3.floatValue(), cwbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                zuc zucVar = (zuc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                zucVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    hxc hxcVar = new hxc();
                    hxcVar.s = cVar.E();
                    zucVar.presentFragment(hxcVar);
                    break;
                } else if (str2 != null) {
                    e31.b0(zucVar).f0(str2, false);
                    break;
                } else {
                    zucVar.presentFragment(new syc());
                    break;
                }
            case 22:
                hxc hxcVar2 = (hxc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                hxcVar2.d.setLoading(false);
                if (str3 != null) {
                    e31.b0(hxcVar2).f0(str3, false);
                    break;
                } else {
                    hxcVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                nxc nxcVar = (nxc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    e31.b0(nxcVar).f0(str4, false);
                    break;
                } else {
                    nxcVar.finishFragment();
                    if (eVar instanceof zuc) {
                        hl.e3(new sv8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                syc sycVar = (syc) obj3;
                String str5 = (String) obj;
                sycVar.getClass();
                ((ngc) obj2).a(str5);
                if (str5 == null && !sycVar.r) {
                    if (sycVar.getParentLayout() != null) {
                        for (e eVar2 : sycVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof zuc) {
                                ((zuc) eVar2).V0();
                            }
                        }
                    }
                    sycVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((jzc) obj3).c0((TL_wallet.tonConnectSession) obj2, (ngc) obj);
                break;
            case 26:
                x1d x1dVar = (x1d) obj3;
                o01 o01Var = (o01) obj;
                ((ri5[]) obj2)[0].finishFragment();
                us usVar = x1dVar.f;
                if (usVar != null) {
                    x1dVar.finishFragment();
                    usVar.a(o01Var);
                    break;
                } else {
                    n01.u(x1dVar.getParentActivity(), o01Var.c);
                    break;
                }
            default:
                g2d g2dVar = (g2d) obj3;
                g2dVar.getClass();
                hl.d3(new kwc(g2dVar, (f2d) obj2, (Bitmap) obj, (byte) 7));
                break;
        }
    }
}
