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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx9 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xx9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e7  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        ue9 L;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                by9 by9Var = (by9) obj3;
                xk8 xk8Var = (xk8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xk8Var != null) {
                    xk8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                by9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                ix4 ix4Var = (ix4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = pl.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + pl.m) + pl.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + pl.m) + pl.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, lvb.I.o() ? 0.04f : 0.25f);
                pl.h(colorMatrix, lvb.I.o() ? -0.04f : -0.07f);
                Bitmap l = pl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(lvb.I.o() ? 2.0f : 3.0f);
                pl.h(colorMatrix2, lvb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = pl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ix4Var.a(l, l2);
                break;
            case 2:
                d5a d5aVar = (d5a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                d5aVar.f = bitmap2;
                Paint paint = new Paint(1);
                d5aVar.n = paint;
                Bitmap bitmap3 = d5aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                d5aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pl.i(colorMatrix3, lvb.I.o() ? 0.05f : 0.25f);
                pl.h(colorMatrix3, lvb.I.o() ? -0.02f : -0.04f);
                d5aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                d5aVar.r = new Matrix();
                break;
            case 3:
                tba tbaVar = (tba) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = tbaVar.Q1;
                Runnable runnable = tbaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                tbaVar.dismiss();
                rt7.f(nic.t0).k(rt7.V2, new Object[0]);
                pl.f3(new nw8(user, (byte) 1), 250L);
                kh7.s1(tbaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                iea ieaVar = (iea) obj2;
                ieaVar.Q = ((Long) obj).longValue();
                ((kea) obj3).q0(ieaVar);
                break;
            case 5:
                ((nia) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                kh7 kh7Var = (kh7) obj3;
                iy5 iy5Var = (iy5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    kh7Var.T4(true);
                    if (S != null) {
                        c41.b0(S).P(R.raw.chats_infotip, pl.F2(pl.P2(ag6.M0(2131745246, null), -1, 2, new vy8(S, (byte) 6), null), true)).k(true);
                    }
                    iy5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    c41.b0(S).I(R.raw.error, ag6.M0(2131754296, null), ag6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((bqa) obj3).B0((TL_stories.StoryItem) obj2, (gdb) obj);
                break;
            case 8:
                ((d2b) obj3).G1((qd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                d2b d2bVar = (d2b) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                z1b z1bVar = d2bVar.W1;
                bc[] bcVarArr = d2bVar.k2;
                b61 b61Var = d2bVar.b2;
                if (stargiftupgradepreview != null) {
                    z1bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    d2bVar.u2(1, false, null);
                    z1bVar.i(1, ag6.M0(2131750087, null), ag6.a0(null, null, 2131750088, str), null);
                    bcVarArr[0].setText(ag6.M0(2131749804, null));
                    bcVarArr[1].setText(ag6.M0(2131749801, null));
                    bcVarArr[2].setText(ag6.M0(2131749798, null));
                    d2bVar.m2.setVisibility(8);
                    d2bVar.l2.setVisibility(8);
                    b61Var.setFilled(true);
                    b61Var.i(ag6.M0(2131747505, null), false, true);
                    b61Var.g(null, false);
                    b61Var.setOnClickListener(new nya(d2bVar, (byte) 17));
                    d2bVar.show();
                    break;
                }
                break;
            case 10:
                d2b d2bVar2 = (d2b) obj3;
                t05[] t05VarArr = (t05[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    t05 t05Var = t05VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = d2bVar2.v1();
                    if (d2bVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = nic.h(d2bVar2.a).e();
                        TextView textView = new TextView(d2bVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = lvb.r5;
                        jwb.X(textView, i3, d2bVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new jf6(pl.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = kh7.s1(d2bVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(d2bVar2.a).sendRequestTyped(depositstargift, new qc(b4), new b85((Object) d2bVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar2.H0, d2bVar2.getContext());
                        String M0 = ag6.M0(2131750058, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131750056, null);
                        TLRPC.User f2 = nic.h(d2bVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(d2bVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(d2bVar2.getContext());
                        int M = pl.M(20.0f);
                        int i4 = lvb.j5;
                        ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.045f, lvb.v0(i4, d2bVar2.H0)));
                        fwb K = jwb.K(0.045f, i4);
                        hvb hvbVar = d2bVar2.H0;
                        frameLayout.setBackground(b0);
                        jwb.j(frameLayout, b0, K, null, hvbVar);
                        bf0 bf0Var = new bf0(d2bVar2.getContext());
                        bf0Var.setRoundRadius(pl.M(21.0f));
                        pc0 pc0Var = new pc0((hvb) null);
                        pc0Var.q(f2);
                        bf0Var.g(f2, pc0Var);
                        frameLayout.addView(bf0Var, j0f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(d2bVar2.getContext());
                        zt2.s(textView2, 1, 16.0f);
                        jwb.X(textView2, i4, d2bVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(ux3.m(bjc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, j0f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(d2bVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        jwb.X(textView3, i3, d2bVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(nd8.g().f("+" + f2.phone));
                            } else if (bjc.p(f2) != null) {
                                textView3.setText("@" + bjc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, j0f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, j0f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(d2bVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        jwb.X(textView4, i4, d2bVar2.H0);
                        io9.p(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, j0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(d2bVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        d2bVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, ag6.M0(2131748045, null), true);
                        d2bVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, ag6.M0(2131746350, null), false);
                        linearLayout.addView(linearLayout2, j0f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, j0f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        qdVar.H = (byte) 20;
                        alertDialog$Builder.j(ag6.M0(2131750060, null), new qp1(d2bVar2, e, stargiftdepositpayloadArr, jArr, t05Var));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        qdVar.setOnDismissListener(new pf(zArr, runnableArr, (byte) 15));
                        qdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    t05 t05Var2 = t05VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = d2bVar2.v1();
                    if (d2bVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        qd qdVar2 = new qd(3, d2bVar2.H0, d2bVar2.getContext());
                        qdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = kh7.s1(d2bVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(d2bVar2.a).sendRequestTyped(depositstargift2, new qc((byte) 0), new xn3(d2bVar2, qdVar2, t05Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((a1b) obj2).a((TL_stars.StarGift) obj, true);
                ((c1b) obj3).d(true);
                break;
            case 12:
                i1b i1bVar = (i1b) obj3;
                xj xjVar = (xj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                k11 k11Var = i1bVar.o;
                if (k11Var != null && xjVar == i1bVar.t) {
                    k11Var.c(false);
                }
                i1bVar.s.remove(xjVar);
                if (tL_payments_paymentFormStarGift != null) {
                    i1bVar.r.put(xjVar, new g1b(xjVar, tL_payments_paymentFormStarGift));
                    i1bVar.a(true);
                    break;
                }
                break;
            case 13:
                ((yjc) obj3).a((wj) obj, new yma(obj2, (byte) 22));
                break;
            case 14:
                ahb ahbVar = (ahb) obj3;
                ((ny5) obj2).v();
                ahbVar.h(true);
                fhb fhbVar = ahbVar.a0;
                lhb lhbVar = fhbVar.N1;
                if (lhbVar != null) {
                    lhbVar.a(new HashSet(fhbVar.q1));
                    break;
                }
                break;
            case 15:
                ahb ahbVar2 = (ahb) obj3;
                ahbVar2.a0.w1 = true;
                ((v33[]) obj2)[0].dismiss();
                ahbVar2.h(true);
                break;
            case 16:
                bib bibVar = (bib) obj3;
                fkc fkcVar = (fkc) obj2;
                Integer num = (Integer) obj;
                bjb bjbVar = bibVar.a;
                boolean q0 = bjbVar.q0();
                int i5 = bjbVar.c;
                if (q0) {
                    try {
                        bjbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                bjbVar.Q1 = false;
                hd1 hd1Var = bjbVar.D0;
                if (hd1Var != null) {
                    hd1Var.g(false);
                }
                if (bjbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(bjbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            lfb m = lfb.m(bjbVar.H1, r9);
                            m.J0 = bjbVar.w0;
                            m.K0 = bjbVar.x0;
                            if (bjbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = rt7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    lfb m2 = lfb.m(bjbVar.H1, i6);
                    m2.J0 = bjbVar.w0;
                    m2.K0 = bjbVar.x0;
                    if (bjbVar.B0.i()) {
                        bjbVar.L1 = m2;
                        hhb.a(i5, m2);
                        bjbVar.M1 = false;
                        if (fkcVar != null) {
                            fkcVar.a(new zhb(bibVar, b3));
                            break;
                        } else {
                            bjbVar.J(1, true);
                            break;
                        }
                    } else {
                        bjbVar.H1 = null;
                        if (bjbVar.B0.l(m2)) {
                            lfb a = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
                            bjbVar.L1 = a;
                            hhb.a(i5, a);
                            bjbVar.M1 = false;
                            if (fkcVar != null) {
                                fkcVar.a(null);
                            }
                        } else if (fkcVar != null) {
                            fkcVar.a(null);
                        }
                        bjbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    tla.q0 = false;
                    tla.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    td9 td9Var = themeActivity.b;
                    if (td9Var != null && td9Var.H && (L = td9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                xdb xdbVar = (xdb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    xdbVar.run();
                    break;
                } else {
                    c41.b0(themeActivity2).I(R.raw.error, ag6.M0(2131754296, null), ag6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                xzb xzbVar = (xzb) obj3;
                szb szbVar = (szb) obj2;
                Float f3 = (Float) obj;
                xzbVar.getClass();
                szbVar.i = f3.floatValue();
                rzb rzbVar = xzbVar.a;
                if (rzbVar != null) {
                    rzbVar.C0(f3.floatValue(), szbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                pyc pycVar = (pyc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                pycVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    w0d w0dVar = new w0d();
                    w0dVar.s = cVar.E();
                    pycVar.presentFragment(w0dVar);
                    break;
                } else if (str2 != null) {
                    c41.b0(pycVar).f0(str2, false);
                    break;
                } else {
                    pycVar.presentFragment(new f2d());
                    break;
                }
            case 22:
                w0d w0dVar2 = (w0d) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                w0dVar2.d.setLoading(false);
                if (str3 != null) {
                    c41.b0(w0dVar2).f0(str3, false);
                    break;
                } else {
                    w0dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                c1d c1dVar = (c1d) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    c41.b0(c1dVar).f0(str4, false);
                    break;
                } else {
                    c1dVar.finishFragment();
                    if (eVar instanceof pyc) {
                        pl.f3(new vy8(eVar, b2), 300L);
                        break;
                    }
                }
                break;
            case 24:
                f2d f2dVar = (f2d) obj3;
                String str5 = (String) obj;
                f2dVar.getClass();
                ((fkc) obj2).a(str5);
                if (str5 == null && !f2dVar.r) {
                    if (f2dVar.getParentLayout() != null) {
                        for (e eVar2 : f2dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof pyc) {
                                ((pyc) eVar2).W0();
                            }
                        }
                    }
                    f2dVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((x2d) obj3).d0((TL_wallet.tonConnectSession) obj2, (fkc) obj);
                break;
            case 26:
                p5d p5dVar = (p5d) obj3;
                m11 m11Var = (m11) obj;
                ((rk5[]) obj2)[0].finishFragment();
                ht htVar = p5dVar.f;
                if (htVar != null) {
                    p5dVar.finishFragment();
                    htVar.a(m11Var);
                    break;
                } else {
                    l11.u(p5dVar.getParentActivity(), m11Var.c);
                    break;
                }
            default:
                y5d y5dVar = (y5d) obj3;
                y5dVar.getClass();
                pl.e3(new tyc(y5dVar, (x5d) obj2, (Bitmap) obj, b2));
                break;
        }
    }
}
