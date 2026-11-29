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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt9 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xt9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e9  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        xa9 L;
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 2;
        byte b4 = 1;
        byte b5 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bu9 bu9Var = (bu9) obj3;
                vg8 vg8Var = (vg8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (vg8Var != null) {
                    vg8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                bu9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                iv4 iv4Var = (iv4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = hm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + hm.m) + hm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + hm.m) + hm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                hm.i(colorMatrix, brb.I.o() ? 0.04f : 0.25f);
                hm.h(colorMatrix, brb.I.o() ? -0.04f : -0.07f);
                Bitmap l = hm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(brb.I.o() ? 2.0f : 3.0f);
                hm.h(colorMatrix2, brb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = hm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                iv4Var.a(l, l2);
                break;
            case 2:
                d1a d1aVar = (d1a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                d1aVar.f = bitmap2;
                Paint paint = new Paint(1);
                d1aVar.n = paint;
                Bitmap bitmap3 = d1aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                d1aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                hm.i(colorMatrix3, brb.I.o() ? 0.05f : 0.25f);
                hm.h(colorMatrix3, brb.I.o() ? -0.02f : -0.04f);
                d1aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                d1aVar.r = new Matrix();
                break;
            case 3:
                s7a s7aVar = (s7a) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = s7aVar.U1;
                Runnable runnable = s7aVar.b2;
                if (runnable != null) {
                    runnable.run();
                }
                s7aVar.dismiss();
                op7.f(aec.t0).k(op7.T2, new Object[0]);
                hm.d3(new ms8(user, (byte) 1), 250L);
                ye7.t1(s7aVar.T1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                haa haaVar = (haa) obj2;
                haaVar.Q = ((Long) obj).longValue();
                ((jaa) obj3).q0(haaVar);
                break;
            case 5:
                ((mea) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                ye7 ye7Var = (ye7) obj3;
                wv5 wv5Var = (wv5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ye7Var.T4(true);
                    if (S != null) {
                        d41.b0(S).P(R.raw.chats_infotip, hm.D2(hm.N2(nd6.M0(2131745270, null), -1, 2, new su8(S, (byte) 26), null), true)).k(true);
                    }
                    wv5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    d41.b0(S).I(R.raw.error, nd6.M0(2131754304, null), nd6.M0(2131754305, null)).j();
                    break;
                }
                break;
            case 7:
                ((zla) obj3).x0((TL_stories.StoryItem) obj2, (t8b) obj);
                break;
            case 8:
                ((sxa) obj3).M1((ie) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                sxa sxaVar = (sxa) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                oxa oxaVar = sxaVar.a2;
                bc[] bcVarArr = sxaVar.o2;
                c61 c61Var = sxaVar.f2;
                if (stargiftupgradepreview != null) {
                    oxaVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    sxaVar.A2(1, false, null);
                    oxaVar.i(1, nd6.M0(2131750063, null), nd6.a0(null, null, 2131750064, str), null);
                    bcVarArr[0].setText(nd6.M0(2131749780, null));
                    bcVarArr[1].setText(nd6.M0(2131749777, null));
                    bcVarArr[2].setText(nd6.M0(2131749774, null));
                    sxaVar.q2.setVisibility(8);
                    sxaVar.p2.setVisibility(8);
                    c61Var.setFilled(true);
                    c61Var.i(nd6.M0(2131747526, null), false, true);
                    c61Var.g(null, false);
                    c61Var.setOnClickListener(new cua(sxaVar, (byte) 17));
                    sxaVar.show();
                    break;
                }
                break;
            case 10:
                sxa sxaVar2 = (sxa) obj3;
                uy4[] uy4VarArr = (uy4[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    uy4 uy4Var = uy4VarArr[0];
                    TL_stars.TL_starGiftUnique B1 = sxaVar2.B1();
                    if (sxaVar2.F2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        long e = aec.h(sxaVar2.a).e();
                        TextView textView = new TextView(sxaVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = brb.r5;
                        asb.X(textView, i3, sxaVar2.J0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xc6(hm.L(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = ye7.t1(sxaVar2.a).k1(e);
                        depositstargift.slug = B1.slug;
                        ConnectionsManager.getInstance(sxaVar2.a).sendRequestTyped(depositstargift, new lc(b5), new s55((Object) sxaVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar2.J0, sxaVar2.getContext());
                        String M0 = nd6.M0(2131750034, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131750032, null);
                        TLRPC.User f2 = aec.h(sxaVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(sxaVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(sxaVar2.getContext());
                        int L2 = hm.L(20.0f);
                        int i4 = brb.j5;
                        ShapeDrawable b0 = brb.b0(L2, brb.p1(0.045f, brb.v0(i4, sxaVar2.J0)));
                        wrb K = asb.K(0.045f, i4);
                        wqb wqbVar = sxaVar2.J0;
                        frameLayout.setBackground(b0);
                        asb.j(frameLayout, b0, K, null, wqbVar);
                        df0 df0Var = new df0(sxaVar2.getContext());
                        df0Var.setRoundRadius(hm.L(21.0f));
                        rc0 rc0Var = new rc0((wqb) null);
                        rc0Var.q(f2);
                        df0Var.g(f2, rc0Var);
                        frameLayout.addView(df0Var, dve.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(sxaVar2.getContext());
                        ht2.t(textView2, 1, 16.0f);
                        asb.X(textView2, i4, sxaVar2.J0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(uw3.m(nec.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, dve.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(sxaVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        asb.X(textView3, i3, sxaVar2.J0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(o98.f().e("+" + f2.phone));
                            } else if (nec.p(f2) != null) {
                                textView3.setText("@" + nec.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, dve.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, dve.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(sxaVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        asb.X(textView4, i4, sxaVar2.J0);
                        mk9.q(textView4, 17, null, 2131750035);
                        linearLayout.addView(textView4, dve.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(sxaVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        sxaVar2.c1(linearLayout2, R.drawable.msg_openprofile, 14, i3, nd6.M0(2131748024, null), true);
                        sxaVar2.c1(linearLayout2, R.drawable.menu_gift, 14, i3, nd6.M0(2131746371, null), false);
                        linearLayout.addView(linearLayout2, dve.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, dve.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        ieVar.H = (byte) 20;
                        alertDialog$Builder.j(nd6.M0(2131750036, null), new op1(sxaVar2, e, stargiftdepositpayloadArr, jArr, uy4Var));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        ieVar.setOnDismissListener(new hg(zArr, runnableArr, (byte) 15));
                        ieVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    uy4 uy4Var2 = uy4VarArr[0];
                    TL_stars.TL_starGiftUnique B12 = sxaVar2.B1();
                    if (sxaVar2.F2() != null && B12 != null && !TextUtils.isEmpty(B12.slug)) {
                        ie ieVar2 = new ie(3, sxaVar2.J0, sxaVar2.getContext());
                        ieVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ye7.t1(sxaVar2.a).k1(longValue);
                        depositstargift2.slug = B12.slug;
                        ConnectionsManager.getInstance(sxaVar2.a).sendRequestTyped(depositstargift2, new lc((byte) 0), new hn3(sxaVar2, ieVar2, uy4Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((pwa) obj2).a((TL_stars.StarGift) obj, true);
                ((rwa) obj3).d(true);
                break;
            case 12:
                xwa xwaVar = (xwa) obj3;
                pk pkVar = (pk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                l11 l11Var = xwaVar.o;
                if (l11Var != null && pkVar == xwaVar.t) {
                    l11Var.c(false);
                }
                xwaVar.s.remove(pkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    xwaVar.r.put(pkVar, new vwa(pkVar, tL_payments_paymentFormStarGift));
                    xwaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((kfc) obj3).a((ok) obj, new mma((z6a[]) obj2, b2));
                break;
            case 14:
                rcb rcbVar = (rcb) obj3;
                ((bw5) obj2).u();
                rcbVar.h(true);
                wcb wcbVar = rcbVar.a0;
                ddb ddbVar = wcbVar.R1;
                if (ddbVar != null) {
                    ddbVar.a(new HashSet(wcbVar.u1));
                    break;
                }
                break;
            case 15:
                rcb rcbVar2 = (rcb) obj3;
                rcbVar2.a0.A1 = true;
                ((e33[]) obj2)[0].dismiss();
                rcbVar2.h(true);
                break;
            case 16:
                sdb sdbVar = (sdb) obj3;
                rfc rfcVar = (rfc) obj2;
                Integer num = (Integer) obj;
                seb sebVar = sdbVar.a;
                boolean q0 = sebVar.q0();
                int i5 = sebVar.c;
                if (q0) {
                    try {
                        sebVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                sebVar.Q1 = false;
                d19 d19Var = sebVar.D0;
                if (d19Var != null) {
                    d19Var.f(false);
                }
                if (sebVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(sebVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            zab m = zab.m(sebVar.H1, r9);
                            m.J0 = sebVar.w0;
                            m.K0 = sebVar.x0;
                            if (sebVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = op7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    zab m2 = zab.m(sebVar.H1, i6);
                    m2.J0 = sebVar.w0;
                    m2.K0 = sebVar.x0;
                    if (sebVar.B0.i()) {
                        sebVar.L1 = m2;
                        ycb.a(i5, m2);
                        sebVar.M1 = false;
                        if (rfcVar != null) {
                            rfcVar.a(new qdb(sdbVar, b3));
                            break;
                        } else {
                            sebVar.J(1, true);
                            break;
                        }
                    } else {
                        sebVar.H1 = null;
                        if (sebVar.B0.l(m2)) {
                            zab a = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
                            sebVar.L1 = a;
                            ycb.a(i5, a);
                            sebVar.M1 = false;
                            if (rfcVar != null) {
                                rfcVar.a(null);
                            }
                        } else if (rfcVar != null) {
                            rfcVar.a(null);
                        }
                        sebVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    rha.r0 = false;
                    rha.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    u99 u99Var = themeActivity.b;
                    if (u99Var != null && u99Var.H && (L = u99Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                wbb wbbVar = (wbb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    wbbVar.run();
                    break;
                } else {
                    d41.b0(themeActivity2).I(R.raw.error, nd6.M0(2131754304, null), nd6.M0(2131754305, null)).j();
                    break;
                }
            case 19:
                mvb mvbVar = (mvb) obj3;
                hvb hvbVar = (hvb) obj2;
                Float f3 = (Float) obj;
                mvbVar.getClass();
                hvbVar.i = f3.floatValue();
                gvb gvbVar = mvbVar.a;
                if (gvbVar != null) {
                    gvbVar.B0(f3.floatValue(), hvbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                ytc ytcVar = (ytc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                ytcVar.F0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    gwc gwcVar = new gwc();
                    gwcVar.s = cVar.D();
                    ytcVar.presentFragment(gwcVar);
                    break;
                } else if (str2 != null) {
                    d41.b0(ytcVar).f0(str2, false);
                    break;
                } else {
                    ytcVar.presentFragment(new rxc());
                    break;
                }
            case 22:
                gwc gwcVar2 = (gwc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                gwcVar2.d.setLoading(false);
                if (str3 != null) {
                    d41.b0(gwcVar2).f0(str3, false);
                    break;
                } else {
                    gwcVar2.finishFragment();
                    cVar2.T();
                    break;
                }
            case 23:
                mwc mwcVar = (mwc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    d41.b0(mwcVar).f0(str4, false);
                    break;
                } else {
                    mwcVar.finishFragment();
                    if (eVar instanceof ytc) {
                        hm.d3(new su8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                rxc rxcVar = (rxc) obj3;
                String str5 = (String) obj;
                rxcVar.getClass();
                ((rfc) obj2).a(str5);
                if (str5 == null && !rxcVar.r) {
                    if (rxcVar.getParentLayout() != null) {
                        for (e eVar2 : rxcVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof ytc) {
                                ((ytc) eVar2).S0();
                            }
                        }
                    }
                    rxcVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((byc) obj3).d0((TL_wallet.tonConnectSession) obj2, (rfc) obj);
                break;
            case 26:
                q0d q0dVar = (q0d) obj3;
                n11 n11Var = (n11) obj;
                ((ii5[]) obj2)[0].finishFragment();
                vt vtVar = q0dVar.f;
                if (vtVar != null) {
                    q0dVar.finishFragment();
                    vtVar.a(n11Var);
                    break;
                } else {
                    m11.u(q0dVar.getParentActivity(), n11Var.c);
                    break;
                }
            default:
                z0d z0dVar = (z0d) obj3;
                z0dVar.getClass();
                hm.c3(new pzc(z0dVar, (y0d) obj2, (Bitmap) obj, b4));
                break;
        }
    }
}
