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
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveCallDebug;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vh9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vh9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e5  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        nz6 a;
        int i;
        int i2;
        vp9 N;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bi9 bi9Var = (bi9) obj3;
                yh9 yh9Var = (yh9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (!yh9Var.G && yh9Var.e == null) {
                    bi9Var.E0(yh9Var, bitmap);
                    break;
                }
                break;
            case 1:
                ef efVar = (ef) obj2;
                Boolean bool = (Boolean) obj;
                ((yu9) obj3).Z1 = bool.booleanValue();
                if (bool.booleanValue()) {
                    efVar.r(400L);
                    break;
                } else {
                    efVar.dismiss();
                    break;
                }
            case 2:
                ((ap0) obj3).a((HashSet) obj2);
                break;
            case 3:
                px9 px9Var = (px9) obj3;
                Object obj4 = (nz6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = px9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = nz6.a(str, px9Var.getCurrentTextColor(), cn.M(yxa.S0 + 4))) != null) {
                        boolean z = px9Var.q2;
                        if (z) {
                            px9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, px9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, px9Var.length())), spannableString);
                        px9Var.setSelection(Math.min(max + 1, px9Var.length()));
                        if (z) {
                            px9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 4:
                ly9 ly9Var = (ly9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    ly9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    ly9Var.T.V1(pageblockmath2);
                    break;
                }
            case 5:
                b0a b0aVar = (b0a) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                b0aVar.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    pageblockmath3.source = str3;
                    b0aVar.j3.O(false);
                    py9 py9Var2 = b0aVar.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    b0aVar.s3.onContentChanged();
                    break;
                }
                break;
            case 6:
                j9a j9aVar = (j9a) obj3;
                jv8 jv8Var = (jv8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (jv8Var != null) {
                    jv8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                j9aVar.b();
                break;
            case 7:
                View view = (View) obj3;
                o35 o35Var = (o35) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = cn.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap2.getWidth()), bitmap2.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + cn.m) + cn.n)) * bitmap2.getHeight()), bitmap2.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap2.getWidth()), bitmap2.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + cn.m) + cn.n)) * bitmap2.getHeight()), bitmap2.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap2.getWidth() || j4 != bitmap2.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap2 = Bitmap.createBitmap(bitmap2, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, l8c.I.o() ? 0.04f : 0.25f);
                cn.h(colorMatrix, l8c.I.o() ? -0.04f : -0.07f);
                Bitmap l = cn.l(bitmap2, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(l8c.I.o() ? 2.0f : 3.0f);
                cn.h(colorMatrix2, l8c.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = cn.l(bitmap2, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap2.recycle();
                o35Var.a(l, l2);
                break;
            case 8:
                pga pgaVar = (pga) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap3 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                pgaVar.f = bitmap3;
                Paint paint = new Paint(1);
                pgaVar.n = paint;
                Bitmap bitmap4 = pgaVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                pgaVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cn.i(colorMatrix3, l8c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix3, l8c.I.o() ? -0.02f : -0.04f);
                pgaVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                pgaVar.r = new Matrix();
                break;
            case 9:
                nna nnaVar = (nna) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = nnaVar.T1;
                Runnable runnable = nnaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                nnaVar.dismiss();
                j38.f(hwc.w0).k(j38.V2, new Object[0]);
                cn.h3(new c79(user, c == true ? 1 : 0), 250L);
                pq7.v1(nnaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 10:
                cqa cqaVar = (cqa) obj2;
                cqaVar.S = ((Long) obj).longValue();
                ((eqa) obj3).q0(cqaVar);
                break;
            case 11:
                ((rua) obj3).o0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 12:
                ((a2b) obj3).D0((TL_stories.StoryItem) obj2, (npb) obj);
                break;
            case 13:
                pq7 pq7Var = (pq7) obj3;
                b76 b76Var = (b76) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    pq7Var.X4(true);
                    if (T != null) {
                        d61.b0(T).P(R.raw.chats_infotip, cn.H2(cn.R2(xo6.M0(2131745127, null), -1, 2, new o99(T, (byte) 7), null), true)).k(true);
                    }
                    b76Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    d61.b0(T).I(R.raw.error, xo6.M0(2131754296, null), xo6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if ("ok".equals(str4)) {
                    runnable2.run();
                    break;
                } else if ("strong_primary".equals(str4)) {
                    runnable2.run();
                    el.r0(eVar, xo6.M0(2131744859, null), xo6.M0(2131744855, null), null);
                    break;
                } else {
                    e4b.m0(eVar, runnable2, false);
                    break;
                }
            case 15:
                ((meb) obj3).L1((ef) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 16:
                meb mebVar = (meb) obj3;
                String str5 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                ieb iebVar = mebVar.Z1;
                ec[] ecVarArr = mebVar.q2;
                f81 f81Var = mebVar.e2;
                if (stargiftupgradepreview != null) {
                    iebVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    mebVar.D2(1, false, null);
                    iebVar.i(1, xo6.M0(2131750015, null), xo6.a0(null, null, 2131750016, str5), null);
                    ecVarArr[0].setText(xo6.M0(2131749733, null));
                    ecVarArr[1].setText(xo6.M0(2131749730, null));
                    ecVarArr[2].setText(xo6.M0(2131749727, null));
                    mebVar.s2.setVisibility(8);
                    mebVar.r2.setVisibility(8);
                    f81Var.setFilled(true);
                    f81Var.i(xo6.M0(2131747393, null), false, true);
                    f81Var.g(null, false);
                    f81Var.setOnClickListener(new qab(mebVar, (byte) 21));
                    mebVar.show();
                    break;
                }
                break;
            case 17:
                meb mebVar2 = (meb) obj3;
                abb abbVar = (abb) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        mebVar2.U0().f0(str6, false);
                    }
                    abbVar.run();
                    break;
                }
                break;
            case 18:
                meb mebVar3 = (meb) obj3;
                n18 n18Var = (n18) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                boolean z2 = (savedStarGift == null || savedStarGift.can_craft_at == 0) ? false : true;
                if (!z2) {
                    mebVar3.u2();
                }
                n18Var.a(Boolean.valueOf(z2));
                break;
            case 19:
                ((jdb) obj2).a((TL_stars.StarGift) obj, true);
                ((ldb) obj3).e(true);
                break;
            case 20:
                ldb ldbVar = (ldb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool2 = (Boolean) obj;
                for (jdb jdbVar : ldbVar.n) {
                    if (jdbVar != null) {
                        TL_stars.StarGift starGift2 = jdbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && jdbVar.n) {
                            if (bool2.booleanValue()) {
                                jdbVar.c(false);
                            } else {
                                jdbVar.a(null, true);
                                ldbVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 21:
                rdb rdbVar = (rdb) obj3;
                kl klVar = (kl) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                l31 l31Var = rdbVar.o;
                if (l31Var != null && klVar == rdbVar.t) {
                    l31Var.c(false);
                }
                rdbVar.s.remove(klVar);
                if (tL_payments_paymentFormStarGift != null) {
                    rdbVar.r.put(klVar, new pdb(klVar, tL_payments_paymentFormStarGift));
                    rdbVar.a(true);
                    break;
                }
                break;
            case 22:
                ((dyc) obj3).a((jl) obj, new adb((uma[]) obj2, b2));
                break;
            case 23:
                rtb rtbVar = (rtb) obj3;
                ((g76) obj2).v();
                rtbVar.h(true);
                wtb wtbVar = rtbVar.d0;
                dub dubVar = wtbVar.Q1;
                if (dubVar != null) {
                    dubVar.a(new HashSet(wtbVar.t1));
                    break;
                }
                break;
            case 24:
                rtb rtbVar2 = (rtb) obj3;
                rtbVar2.d0.z1 = true;
                ((y63[]) obj2)[0].dismiss();
                rtbVar2.h(true);
                break;
            case 25:
                sub subVar = (sub) obj3;
                kyc kycVar = (kyc) obj2;
                Integer num = (Integer) obj;
                svb svbVar = subVar.a;
                boolean q0 = svbVar.q0();
                int i3 = svbVar.c;
                if (q0) {
                    try {
                        svbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                svbVar.T1 = false;
                lf1 lf1Var = svbVar.G0;
                if (lf1Var != null) {
                    lf1Var.g(false);
                }
                if (svbVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(svbVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            bsb m = bsb.m(svbVar.K1, r5);
                            m.J0 = svbVar.z0;
                            m.K0 = svbVar.A0;
                            if (svbVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = j38.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    bsb m2 = bsb.m(svbVar.K1, i4);
                    m2.J0 = svbVar.z0;
                    m2.K0 = svbVar.A0;
                    if (svbVar.E0.i()) {
                        svbVar.O1 = m2;
                        ytb.a(i3, m2);
                        svbVar.P1 = false;
                        if (kycVar != null) {
                            kycVar.a(new qub(subVar, b3));
                            break;
                        } else {
                            svbVar.J(1, true);
                            break;
                        }
                    } else {
                        svbVar.K1 = null;
                        if (svbVar.E0.l(m2)) {
                            bsb a2 = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
                            svbVar.O1 = a2;
                            ytb.a(i3, a2);
                            svbVar.P1 = false;
                            if (kycVar != null) {
                                kycVar.a(null);
                            }
                        } else if (kycVar != null) {
                            kycVar.a(null);
                        }
                        svbVar.m0(true);
                        break;
                    }
                }
                break;
            case 26:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    yxa.p0 = false;
                    yxa.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    uo9 uo9Var = themeActivity.b;
                    if (uo9Var != null && uo9Var.K && (N = uo9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 27:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                rpb rpbVar = (rpb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    rpbVar.run();
                    break;
                } else {
                    d61.b0(themeActivity2).I(R.raw.error, xo6.M0(2131754296, null), xo6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                kdc kdcVar = (kdc) obj3;
                edc edcVar = (edc) obj2;
                Float f2 = (Float) obj;
                kdcVar.getClass();
                edcVar.i = f2.floatValue();
                ddc ddcVar = kdcVar.a;
                if (ddcVar != null) {
                    ddcVar.P(f2.floatValue(), edcVar.a);
                    break;
                }
                break;
            default:
                ((VoIPDebugToSend) obj3).lambda$done$0((TLMethod_phone_saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
        }
    }
}
