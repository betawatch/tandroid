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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv9 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yv9(Object obj, Object obj2, byte b) {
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
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        yc9 L;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cw9 cw9Var = (cw9) obj3;
                yi8 yi8Var = (yi8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (yi8Var != null) {
                    yi8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                cw9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                fw4 fw4Var = (fw4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = gl.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + gl.m) + gl.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + gl.m) + gl.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, ctb.I.o() ? 0.04f : 0.25f);
                gl.h(colorMatrix, ctb.I.o() ? -0.04f : -0.07f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ctb.I.o() ? 2.0f : 3.0f);
                gl.h(colorMatrix2, ctb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                fw4Var.a(l, l2);
                break;
            case 2:
                e3a e3aVar = (e3a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                e3aVar.f = bitmap2;
                Paint paint = new Paint(1);
                e3aVar.n = paint;
                Bitmap bitmap3 = e3aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                e3aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, ctb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix3, ctb.I.o() ? -0.02f : -0.04f);
                e3aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                e3aVar.r = new Matrix();
                break;
            case 3:
                v9a v9aVar = (v9a) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = v9aVar.Q1;
                Runnable runnable = v9aVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                v9aVar.dismiss();
                nr7.f(bgc.t0).k(nr7.T2, new Object[0]);
                gl.e3(new ou8(user, (byte) 1), 250L);
                fg7.s1(v9aVar.P1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                lca lcaVar = (lca) obj2;
                lcaVar.Q = ((Long) obj).longValue();
                ((nca) obj3).q0(lcaVar);
                break;
            case 5:
                ((qga) obj3).g0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                fg7 fg7Var = (fg7) obj3;
                dx5 dx5Var = (dx5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    fg7Var.S4(true);
                    if (S != null) {
                        p31.b0(S).P(R.raw.chats_infotip, gl.E2(gl.O2(ve6.M0(2131745294, null), -1, 2, new vw8(S, (byte) 26), null), true)).k(true);
                    }
                    dx5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    p31.b0(S).I(R.raw.error, ve6.M0(2131754296, null), ve6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((eoa) obj3).x0((TL_stories.StoryItem) obj2, (xab) obj);
                break;
            case 8:
                ((wza) obj3).G1((hd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                wza wzaVar = (wza) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                sza szaVar = wzaVar.W1;
                ac[] acVarArr = wzaVar.k2;
                o51 o51Var = wzaVar.b2;
                if (stargiftupgradepreview != null) {
                    szaVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    wzaVar.u2(1, false, null);
                    szaVar.i(1, ve6.M0(2131750087, null), ve6.a0(null, null, 2131750088, str), null);
                    acVarArr[0].setText(ve6.M0(2131749804, null));
                    acVarArr[1].setText(ve6.M0(2131749801, null));
                    acVarArr[2].setText(ve6.M0(2131749798, null));
                    wzaVar.m2.setVisibility(8);
                    wzaVar.l2.setVisibility(8);
                    o51Var.setFilled(true);
                    o51Var.i(ve6.M0(2131747550, null), false, true);
                    o51Var.g(null, false);
                    o51Var.setOnClickListener(new fwa(wzaVar, (byte) 17));
                    wzaVar.show();
                    break;
                }
                break;
            case 10:
                wza wzaVar2 = (wza) obj3;
                qz4[] qz4VarArr = (qz4[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    qz4 qz4Var = qz4VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = wzaVar2.v1();
                    if (wzaVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = bgc.h(wzaVar2.a).e();
                        TextView textView = new TextView(wzaVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = ctb.r5;
                        aub.X(textView, i3, wzaVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new ee6(gl.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = fg7.s1(wzaVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(wzaVar2.a).sendRequestTyped(depositstargift, new hc(b4), new y65((Object) wzaVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar2.H0, wzaVar2.getContext());
                        String M0 = ve6.M0(2131750058, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131750056, null);
                        TLRPC.User f2 = bgc.h(wzaVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(wzaVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(wzaVar2.getContext());
                        int M = gl.M(20.0f);
                        int i4 = ctb.j5;
                        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.045f, ctb.v0(i4, wzaVar2.H0)));
                        wtb K = aub.K(0.045f, i4);
                        ysb ysbVar = wzaVar2.H0;
                        frameLayout.setBackground(b0);
                        aub.j(frameLayout, b0, K, null, ysbVar);
                        ne0 ne0Var = new ne0(wzaVar2.getContext());
                        ne0Var.setRoundRadius(gl.M(21.0f));
                        bc0 bc0Var = new bc0((ysb) null);
                        bc0Var.q(f2);
                        ne0Var.g(f2, bc0Var);
                        frameLayout.addView(ne0Var, uxe.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(wzaVar2.getContext());
                        et2.s(textView2, 1, 16.0f);
                        aub.X(textView2, i4, wzaVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(zw3.m(ogc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, uxe.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(wzaVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        aub.X(textView3, i3, wzaVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(ob8.f().e("+" + f2.phone));
                            } else if (ogc.p(f2) != null) {
                                textView3.setText("@" + ogc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, uxe.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, uxe.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(wzaVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        aub.X(textView4, i4, wzaVar2.H0);
                        mm9.p(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, uxe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(wzaVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        wzaVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, ve6.M0(2131748048, null), true);
                        wzaVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, ve6.M0(2131746395, null), false);
                        linearLayout.addView(linearLayout2, uxe.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, uxe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        hdVar.H = (byte) 20;
                        alertDialog$Builder.j(ve6.M0(2131750060, null), new cp1(wzaVar2, e, stargiftdepositpayloadArr, jArr, qz4Var));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new ff(zArr, runnableArr, (byte) 15));
                        hdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    qz4 qz4Var2 = qz4VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = wzaVar2.v1();
                    if (wzaVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        hd hdVar2 = new hd(3, wzaVar2.H0, wzaVar2.getContext());
                        hdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = fg7.s1(wzaVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(wzaVar2.a).sendRequestTyped(depositstargift2, new hc((byte) 0), new fn3(wzaVar2, hdVar2, qz4Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((tya) obj2).a((TL_stars.StarGift) obj, true);
                ((vya) obj3).d(true);
                break;
            case 12:
                bza bzaVar = (bza) obj3;
                oj ojVar = (oj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                x01 x01Var = bzaVar.o;
                if (x01Var != null && ojVar == bzaVar.t) {
                    x01Var.c(false);
                }
                bzaVar.s.remove(ojVar);
                if (tL_payments_paymentFormStarGift != null) {
                    bzaVar.r.put(ojVar, new zya(ojVar, tL_payments_paymentFormStarGift));
                    bzaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((lhc) obj3).a((nj) obj, new hoa((c9a[]) obj2, b2));
                break;
            case 14:
                teb tebVar = (teb) obj3;
                ((ix5) obj2).v();
                tebVar.h(true);
                yeb yebVar = tebVar.a0;
                efb efbVar = yebVar.N1;
                if (efbVar != null) {
                    efbVar.a(new HashSet(yebVar.q1));
                    break;
                }
                break;
            case 15:
                teb tebVar2 = (teb) obj3;
                tebVar2.a0.w1 = true;
                ((c33[]) obj2)[0].dismiss();
                tebVar2.h(true);
                break;
            case 16:
                ufb ufbVar = (ufb) obj3;
                shc shcVar = (shc) obj2;
                Integer num = (Integer) obj;
                ugb ugbVar = ufbVar.a;
                boolean q0 = ugbVar.q0();
                int i5 = ugbVar.c;
                if (q0) {
                    try {
                        ugbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                ugbVar.Q1 = false;
                uc1 uc1Var = ugbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (ugbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(ugbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            cdb m = cdb.m(ugbVar.H1, r9);
                            m.J0 = ugbVar.w0;
                            m.K0 = ugbVar.x0;
                            if (ugbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = nr7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    cdb m2 = cdb.m(ugbVar.H1, i6);
                    m2.J0 = ugbVar.w0;
                    m2.K0 = ugbVar.x0;
                    if (ugbVar.B0.i()) {
                        ugbVar.L1 = m2;
                        afb.a(i5, m2);
                        ugbVar.M1 = false;
                        if (shcVar != null) {
                            shcVar.a(new sfb(ufbVar, b3));
                            break;
                        } else {
                            ugbVar.J(1, true);
                            break;
                        }
                    } else {
                        ugbVar.H1 = null;
                        if (ugbVar.B0.l(m2)) {
                            cdb a = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
                            ugbVar.L1 = a;
                            afb.a(i5, a);
                            ugbVar.M1 = false;
                            if (shcVar != null) {
                                shcVar.a(null);
                            }
                        } else if (shcVar != null) {
                            shcVar.a(null);
                        }
                        ugbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    vja.r0 = false;
                    vja.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    tb9 tb9Var = themeActivity.b;
                    if (tb9Var != null && tb9Var.H && (L = tb9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                sdb sdbVar = (sdb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    sdbVar.run();
                    break;
                } else {
                    p31.b0(themeActivity2).I(R.raw.error, ve6.M0(2131754296, null), ve6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                nxb nxbVar = (nxb) obj3;
                hxb hxbVar = (hxb) obj2;
                Float f3 = (Float) obj;
                nxbVar.getClass();
                hxbVar.i = f3.floatValue();
                gxb gxbVar = nxbVar.a;
                if (gxbVar != null) {
                    gxbVar.E0(f3.floatValue(), hxbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                cwc cwcVar = (cwc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                cwcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    lyc lycVar = new lyc();
                    lycVar.s = cVar.E();
                    cwcVar.presentFragment(lycVar);
                    break;
                } else if (str2 != null) {
                    p31.b0(cwcVar).f0(str2, false);
                    break;
                } else {
                    cwcVar.presentFragment(new vzc());
                    break;
                }
            case 22:
                lyc lycVar2 = (lyc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                lycVar2.d.setLoading(false);
                if (str3 != null) {
                    p31.b0(lycVar2).f0(str3, false);
                    break;
                } else {
                    lycVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                ryc rycVar = (ryc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    p31.b0(rycVar).f0(str4, false);
                    break;
                } else {
                    rycVar.finishFragment();
                    if (eVar instanceof cwc) {
                        gl.e3(new vw8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                vzc vzcVar = (vzc) obj3;
                String str5 = (String) obj;
                vzcVar.getClass();
                ((shc) obj2).a(str5);
                if (str5 == null && !vzcVar.r) {
                    if (vzcVar.getParentLayout() != null) {
                        for (e eVar2 : vzcVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof cwc) {
                                ((cwc) eVar2).V0();
                            }
                        }
                    }
                    vzcVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((m0d) obj3).c0((TL_wallet.tonConnectSession) obj2, (shc) obj);
                break;
            case 26:
                a3d a3dVar = (a3d) obj3;
                z01 z01Var = (z01) obj;
                ((oj5[]) obj2)[0].finishFragment();
                ts tsVar = a3dVar.f;
                if (tsVar != null) {
                    a3dVar.finishFragment();
                    tsVar.a(z01Var);
                    break;
                } else {
                    y01.u(a3dVar.getParentActivity(), z01Var.c);
                    break;
                }
            default:
                j3d j3dVar = (j3d) obj3;
                j3dVar.getClass();
                gl.d3(new pxc(j3dVar, (i3d) obj2, (Bitmap) obj, (byte) 6));
                break;
        }
    }
}
