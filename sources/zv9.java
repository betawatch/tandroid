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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv9 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zv9(Object obj, Object obj2, byte b) {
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
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        zc9 L;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                dw9 dw9Var = (dw9) obj3;
                zi8 zi8Var = (zi8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (zi8Var != null) {
                    zi8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                dw9Var.a();
                break;
            case 1:
                View view = (View) obj3;
                ew4 ew4Var = (ew4) obj2;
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
                gl.i(colorMatrix, etb.I.o() ? 0.04f : 0.25f);
                gl.h(colorMatrix, etb.I.o() ? -0.04f : -0.07f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(etb.I.o() ? 2.0f : 3.0f);
                gl.h(colorMatrix2, etb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ew4Var.a(l, l2);
                break;
            case 2:
                f3a f3aVar = (f3a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                f3aVar.f = bitmap2;
                Paint paint = new Paint(1);
                f3aVar.n = paint;
                Bitmap bitmap3 = f3aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                f3aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, etb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix3, etb.I.o() ? -0.02f : -0.04f);
                f3aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                f3aVar.r = new Matrix();
                break;
            case 3:
                w9a w9aVar = (w9a) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = w9aVar.Q1;
                Runnable runnable = w9aVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                w9aVar.dismiss();
                or7.f(dgc.t0).k(or7.T2, new Object[0]);
                gl.e3(new pu8(user, (byte) 1), 250L);
                fg7.s1(w9aVar.P1).Y3.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 4:
                mca mcaVar = (mca) obj2;
                mcaVar.Q = ((Long) obj).longValue();
                ((oca) obj3).q0(mcaVar);
                break;
            case 5:
                ((rga) obj3).h0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 6:
                fg7 fg7Var = (fg7) obj3;
                cx5 cx5Var = (cx5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    fg7Var.S4(true);
                    if (S != null) {
                        p31.b0(S).P(R.raw.chats_infotip, gl.E2(gl.O2(ue6.M0(2131745289, null), -1, 2, new ww8(S, (byte) 26), null), true)).k(true);
                    }
                    cx5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    p31.b0(S).I(R.raw.error, ue6.M0(2131754296, null), ue6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                ((foa) obj3).x0((TL_stories.StoryItem) obj2, (yab) obj);
                break;
            case 8:
                ((xza) obj3).G1((hd) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 9:
                xza xzaVar = (xza) obj3;
                String str = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                tza tzaVar = xzaVar.W1;
                ac[] acVarArr = xzaVar.k2;
                o51 o51Var = xzaVar.b2;
                if (stargiftupgradepreview != null) {
                    tzaVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    xzaVar.u2(1, false, null);
                    tzaVar.i(1, ue6.M0(2131750087, null), ue6.a0(null, null, 2131750088, str), null);
                    acVarArr[0].setText(ue6.M0(2131749804, null));
                    acVarArr[1].setText(ue6.M0(2131749801, null));
                    acVarArr[2].setText(ue6.M0(2131749798, null));
                    xzaVar.m2.setVisibility(8);
                    xzaVar.l2.setVisibility(8);
                    o51Var.setFilled(true);
                    o51Var.i(ue6.M0(2131747545, null), false, true);
                    o51Var.g(null, false);
                    o51Var.setOnClickListener(new gwa(xzaVar, (byte) 17));
                    xzaVar.show();
                    break;
                }
                break;
            case 10:
                xza xzaVar2 = (xza) obj3;
                pz4[] pz4VarArr = (pz4[]) obj2;
                Long l3 = (Long) obj;
                if (l3.longValue() == -97) {
                    pz4 pz4Var = pz4VarArr[0];
                    TL_stars.TL_starGiftUnique v1 = xzaVar2.v1();
                    if (xzaVar2.z2() != null && v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        long e = dgc.h(xzaVar2.a).e();
                        TextView textView = new TextView(xzaVar2.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i3 = etb.r5;
                        cub.X(textView, i3, xzaVar2.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new de6(gl.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = fg7.s1(xzaVar2.a).j1(e);
                        depositstargift.slug = v1.slug;
                        ConnectionsManager.getInstance(xzaVar2.a).sendRequestTyped(depositstargift, new hc(b3), new x65((Object) xzaVar2, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xzaVar2.H0, xzaVar2.getContext());
                        String M0 = ue6.M0(2131750058, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131750056, null);
                        TLRPC.User f2 = dgc.h(xzaVar2.a).f();
                        LinearLayout linearLayout = new LinearLayout(xzaVar2.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(xzaVar2.getContext());
                        int M = gl.M(20.0f);
                        int i4 = etb.j5;
                        ShapeDrawable b0 = etb.b0(M, etb.p1(0.045f, etb.v0(i4, xzaVar2.H0)));
                        ytb K = cub.K(0.045f, i4);
                        atb atbVar = xzaVar2.H0;
                        frameLayout.setBackground(b0);
                        cub.j(frameLayout, b0, K, null, atbVar);
                        ne0 ne0Var = new ne0(xzaVar2.getContext());
                        ne0Var.setRoundRadius(gl.M(21.0f));
                        bc0 bc0Var = new bc0((atb) null);
                        bc0Var.q(f2);
                        ne0Var.g(f2, bc0Var);
                        frameLayout.addView(ne0Var, vxe.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(xzaVar2.getContext());
                        et2.s(textView2, 1, 16.0f);
                        cub.X(textView2, i4, xzaVar2.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(yw3.m(rgc.r(f2), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, vxe.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(xzaVar2.getContext());
                        textView3.setTextSize(1, 14.0f);
                        cub.X(textView3, i3, xzaVar2.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f2 != null) {
                            if (!TextUtils.isEmpty(f2.phone)) {
                                textView3.setText(pb8.f().e("+" + f2.phone));
                            } else if (rgc.p(f2) != null) {
                                textView3.setText("@" + rgc.p(f2));
                            }
                        }
                        frameLayout.addView(textView3, vxe.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, vxe.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(xzaVar2.getContext());
                        textView4.setTextSize(1, 15.0f);
                        cub.X(textView4, i4, xzaVar2.H0);
                        nm9.p(textView4, 17, null, 2131750059);
                        linearLayout.addView(textView4, vxe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(xzaVar2.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        xzaVar2.W0(linearLayout2, R.drawable.msg_openprofile, 14, i3, ue6.M0(2131748045, null), true);
                        xzaVar2.W0(linearLayout2, R.drawable.menu_gift, 14, i3, ue6.M0(2131746390, null), false);
                        linearLayout.addView(linearLayout2, vxe.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, vxe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        hdVar.H = (byte) 20;
                        alertDialog$Builder.j(ue6.M0(2131750060, null), new cp1(xzaVar2, e, stargiftdepositpayloadArr, jArr, pz4Var));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new ff(zArr, runnableArr, (byte) 15));
                        hdVar.show();
                        break;
                    }
                } else if (l3.longValue() != -99 && l3.longValue() != -98) {
                    long longValue = l3.longValue();
                    pz4 pz4Var2 = pz4VarArr[0];
                    TL_stars.TL_starGiftUnique v12 = xzaVar2.v1();
                    if (xzaVar2.z2() != null && v12 != null && !TextUtils.isEmpty(v12.slug)) {
                        hd hdVar2 = new hd(3, xzaVar2.H0, xzaVar2.getContext());
                        hdVar2.q(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = fg7.s1(xzaVar2.a).j1(longValue);
                        depositstargift2.slug = v12.slug;
                        ConnectionsManager.getInstance(xzaVar2.a).sendRequestTyped(depositstargift2, new hc((byte) 0), new en3(xzaVar2, hdVar2, pz4Var2, longValue));
                        break;
                    }
                }
                break;
            case 11:
                ((uya) obj2).a((TL_stars.StarGift) obj, true);
                ((wya) obj3).d(true);
                break;
            case 12:
                cza czaVar = (cza) obj3;
                oj ojVar = (oj) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                x01 x01Var = czaVar.o;
                if (x01Var != null && ojVar == czaVar.t) {
                    x01Var.c(false);
                }
                czaVar.s.remove(ojVar);
                if (tL_payments_paymentFormStarGift != null) {
                    czaVar.r.put(ojVar, new aza(ojVar, tL_payments_paymentFormStarGift));
                    czaVar.a(true);
                    break;
                }
                break;
            case 13:
                ((ohc) obj3).a((nj) obj, new ona(obj2, (byte) 18));
                break;
            case 14:
                ueb uebVar = (ueb) obj3;
                ((hx5) obj2).v();
                uebVar.h(true);
                zeb zebVar = uebVar.a0;
                gfb gfbVar = zebVar.N1;
                if (gfbVar != null) {
                    gfbVar.a(new HashSet(zebVar.q1));
                    break;
                }
                break;
            case 15:
                ueb uebVar2 = (ueb) obj3;
                uebVar2.a0.w1 = true;
                ((c33[]) obj2)[0].dismiss();
                uebVar2.h(true);
                break;
            case 16:
                vfb vfbVar = (vfb) obj3;
                vhc vhcVar = (vhc) obj2;
                Integer num = (Integer) obj;
                vgb vgbVar = vfbVar.a;
                boolean q0 = vgbVar.q0();
                int i5 = vgbVar.c;
                if (q0) {
                    try {
                        vgbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                vgbVar.Q1 = false;
                uc1 uc1Var = vgbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (vgbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(vgbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            ddb m = ddb.m(vgbVar.H1, r8);
                            m.J0 = vgbVar.w0;
                            m.K0 = vgbVar.x0;
                            if (vgbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i6 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i6 = or7.s4;
                        }
                    } else if (i2 > i && i6 != 0) {
                        i6 = 0;
                    }
                    ddb m2 = ddb.m(vgbVar.H1, i6);
                    m2.J0 = vgbVar.w0;
                    m2.K0 = vgbVar.x0;
                    if (vgbVar.B0.i()) {
                        vgbVar.L1 = m2;
                        bfb.a(i5, m2);
                        vgbVar.M1 = false;
                        if (vhcVar != null) {
                            vhcVar.a(new tfb(vfbVar, b2));
                            break;
                        } else {
                            vgbVar.J(1, true);
                            break;
                        }
                    } else {
                        vgbVar.H1 = null;
                        if (vgbVar.B0.l(m2)) {
                            ddb a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
                            vgbVar.L1 = a;
                            bfb.a(i5, a);
                            vgbVar.M1 = false;
                            if (vhcVar != null) {
                                vhcVar.a(null);
                            }
                        } else if (vhcVar != null) {
                            vhcVar.a(null);
                        }
                        vgbVar.m0(true);
                        break;
                    }
                }
                break;
            case 17:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    wja.r0 = false;
                    wja.x();
                    themeActivity.P0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    ub9 ub9Var = themeActivity.b;
                    if (ub9Var != null && ub9Var.H && (L = ub9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                pdb pdbVar = (pdb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    pdbVar.run();
                    break;
                } else {
                    p31.b0(themeActivity2).I(R.raw.error, ue6.M0(2131754296, null), ue6.M0(2131754297, null)).j();
                    break;
                }
            case 19:
                pxb pxbVar = (pxb) obj3;
                kxb kxbVar = (kxb) obj2;
                Float f3 = (Float) obj;
                pxbVar.getClass();
                kxbVar.i = f3.floatValue();
                jxb jxbVar = pxbVar.a;
                if (jxbVar != null) {
                    jxbVar.E0(f3.floatValue(), kxbVar.a);
                    break;
                }
                break;
            case 20:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 21:
                dwc dwcVar = (dwc) obj3;
                c cVar = (c) obj2;
                String str2 = (String) obj;
                dwcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str2)) {
                    myc mycVar = new myc();
                    mycVar.s = cVar.E();
                    dwcVar.presentFragment(mycVar);
                    break;
                } else if (str2 != null) {
                    p31.b0(dwcVar).f0(str2, false);
                    break;
                } else {
                    dwcVar.presentFragment(new xzc());
                    break;
                }
            case 22:
                myc mycVar2 = (myc) obj3;
                c cVar2 = (c) obj2;
                String str3 = (String) obj;
                mycVar2.d.setLoading(false);
                if (str3 != null) {
                    p31.b0(mycVar2).f0(str3, false);
                    break;
                } else {
                    mycVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 23:
                syc sycVar = (syc) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    p31.b0(sycVar).f0(str4, false);
                    break;
                } else {
                    sycVar.finishFragment();
                    if (eVar instanceof dwc) {
                        gl.e3(new ww8(eVar, (byte) 29), 300L);
                        break;
                    }
                }
                break;
            case 24:
                xzc xzcVar = (xzc) obj3;
                String str5 = (String) obj;
                xzcVar.getClass();
                ((vhc) obj2).a(str5);
                if (str5 == null && !xzcVar.r) {
                    if (xzcVar.getParentLayout() != null) {
                        for (e eVar2 : xzcVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof dwc) {
                                ((dwc) eVar2).W0();
                            }
                        }
                    }
                    xzcVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((n0d) obj3).d0((TL_wallet.tonConnectSession) obj2, (vhc) obj);
                break;
            case 26:
                b3d b3dVar = (b3d) obj3;
                z01 z01Var = (z01) obj;
                ((nj5[]) obj2)[0].finishFragment();
                ts tsVar = b3dVar.f;
                if (tsVar != null) {
                    b3dVar.finishFragment();
                    tsVar.a(z01Var);
                    break;
                } else {
                    y01.u(b3dVar.getParentActivity(), z01Var.c);
                    break;
                }
            default:
                k3d k3dVar = (k3d) obj3;
                k3dVar.getClass();
                gl.d3(new pxc(k3dVar, (j3d) obj2, (Bitmap) obj, (byte) 7));
                break;
        }
    }
}
