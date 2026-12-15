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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo9 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wo9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01be  */
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        is6 a;
        int i;
        int i2;
        hh9 M;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bp9 bp9Var = (bp9) obj3;
                is6 is6Var = (is6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = bp9Var.getText();
                    int spanStart = text.getSpanStart(is6Var);
                    int spanEnd = text.getSpanEnd(is6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = is6.a(str, bp9Var.getCurrentTextColor(), bm.M(joa.S0 + 4))) != null) {
                        boolean z = bp9Var.n2;
                        if (z) {
                            bp9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, bp9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, bp9Var.length())), spannableString);
                        bp9Var.setSelection(Math.min(max + 1, bp9Var.length()));
                        if (z) {
                            bp9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 1:
                wp9 wp9Var = (wp9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    wp9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    wp9Var.Q.U1(pageblockmath2);
                    break;
                }
            case 2:
                mr9 mr9Var = (mr9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                mr9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    aq9 aq9Var = mr9Var.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    pageblockmath3.source = str3;
                    mr9Var.h3.O(false);
                    aq9 aq9Var2 = mr9Var.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    mr9Var.q3.onContentChanged();
                    break;
                }
                break;
            case 3:
                j0a j0aVar = (j0a) obj3;
                hn8 hn8Var = (hn8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (hn8Var != null) {
                    hn8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                j0aVar.a();
                break;
            case 4:
                View view = (View) obj3;
                jy4 jy4Var = (jy4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = bm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + bm.m) + bm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + bm.m) + bm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, gyb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, gyb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(gyb.I.o() ? 2.0f : 3.0f);
                bm.h(colorMatrix2, gyb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jy4Var.a(l, l2);
                break;
            case 5:
                j7a j7aVar = (j7a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                j7aVar.f = bitmap2;
                Paint paint = new Paint(1);
                j7aVar.n = paint;
                Bitmap bitmap3 = j7aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                j7aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, gyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix3, gyb.I.o() ? -0.02f : -0.04f);
                j7aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                j7aVar.r = new Matrix();
                break;
            case 6:
                bea beaVar = (bea) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = beaVar.Q1;
                Runnable runnable = beaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                beaVar.dismiss();
                uv7.f(ilc.t0).k(uv7.V2, new Object[0]);
                bm.g3(new vy8(user, b3), 250L);
                oj7.s1(beaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 7:
                rga rgaVar = (rga) obj2;
                rgaVar.S = ((Long) obj).longValue();
                ((tga) obj3).q0(rgaVar);
                break;
            case 8:
                ((cla) obj3).i0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 9:
                ((tsa) obj3).B0((TL_stories.StoryItem) obj2, (yfb) obj);
                break;
            case 10:
                oj7 oj7Var = (oj7) obj3;
                q06 q06Var = (q06) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    oj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(ki6.M0(2131745208, null), -1, 2, new k19(S, (byte) 7), null), true)).k(true);
                    }
                    q06Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 11:
                ((v4b) obj3).I1((de) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 12:
                v4b v4bVar = (v4b) obj3;
                String str4 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                r4b r4bVar = v4bVar.W1;
                ec[] ecVarArr = v4bVar.n2;
                o61 o61Var = v4bVar.b2;
                if (stargiftupgradepreview != null) {
                    r4bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    v4bVar.w2(1, false, null);
                    r4bVar.i(1, ki6.M0(2131750085, null), ki6.a0(null, null, 2131750086, str4), null);
                    ecVarArr[0].setText(ki6.M0(2131749803, null));
                    ecVarArr[1].setText(ki6.M0(2131749800, null));
                    ecVarArr[2].setText(ki6.M0(2131749797, null));
                    v4bVar.p2.setVisibility(8);
                    v4bVar.o2.setVisibility(8);
                    o61Var.setFilled(true);
                    o61Var.i(ki6.M0(2131747473, null), false, true);
                    o61Var.g(null, false);
                    o61Var.setOnClickListener(new b1b(v4bVar, (byte) 20));
                    v4bVar.show();
                    break;
                }
                break;
            case 13:
                ((r3b) obj2).a((TL_stars.StarGift) obj, true);
                ((t3b) obj3).e(true);
                break;
            case 14:
                t3b t3bVar = (t3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool = (Boolean) obj;
                for (r3b r3bVar : t3bVar.n) {
                    if (r3bVar != null) {
                        TL_stars.StarGift starGift2 = r3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && r3bVar.n) {
                            if (bool.booleanValue()) {
                                r3bVar.c(false);
                            } else {
                                r3bVar.a(null, true);
                                t3bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 15:
                z3b z3bVar = (z3b) obj3;
                jk jkVar = (jk) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                u11 u11Var = z3bVar.o;
                if (u11Var != null && jkVar == z3bVar.t) {
                    u11Var.c(false);
                }
                z3bVar.s.remove(jkVar);
                if (tL_payments_paymentFormStarGift != null) {
                    z3bVar.r.put(jkVar, new x3b(jkVar, tL_payments_paymentFormStarGift));
                    z3bVar.a(true);
                    break;
                }
                break;
            case 16:
                ((vmc) obj3).a((ik) obj, new g8b((ida[]) obj2, b4));
                break;
            case 17:
                xjb xjbVar = (xjb) obj3;
                ((v06) obj2).v();
                xjbVar.h(true);
                dkb dkbVar = xjbVar.a0;
                jkb jkbVar = dkbVar.N1;
                if (jkbVar != null) {
                    jkbVar.a(new HashSet(dkbVar.q1));
                    break;
                }
                break;
            case 18:
                xjb xjbVar2 = (xjb) obj3;
                xjbVar2.a0.w1 = true;
                ((r43[]) obj2)[0].dismiss();
                xjbVar2.h(true);
                break;
            case 19:
                zkb zkbVar = (zkb) obj3;
                cnc cncVar = (cnc) obj2;
                Integer num = (Integer) obj;
                zlb zlbVar = zkbVar.a;
                boolean q0 = zlbVar.q0();
                int i3 = zlbVar.c;
                if (q0) {
                    try {
                        zlbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                zlbVar.Q1 = false;
                ud1 ud1Var = zlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (zlbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(zlbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            iib m = iib.m(zlbVar.H1, r5);
                            m.J0 = zlbVar.w0;
                            m.K0 = zlbVar.x0;
                            if (zlbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = uv7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    iib m2 = iib.m(zlbVar.H1, i4);
                    m2.J0 = zlbVar.w0;
                    m2.K0 = zlbVar.x0;
                    if (zlbVar.B0.i()) {
                        zlbVar.L1 = m2;
                        fkb.a(i3, m2);
                        zlbVar.M1 = false;
                        if (cncVar != null) {
                            cncVar.a(new xkb(zkbVar, b2));
                            break;
                        } else {
                            zlbVar.J(1, true);
                            break;
                        }
                    } else {
                        zlbVar.H1 = null;
                        if (zlbVar.B0.l(m2)) {
                            iib a2 = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
                            zlbVar.L1 = a2;
                            fkb.a(i3, a2);
                            zlbVar.M1 = false;
                            if (cncVar != null) {
                                cncVar.a(null);
                            }
                        } else if (cncVar != null) {
                            cncVar.a(null);
                        }
                        zlbVar.m0(true);
                        break;
                    }
                }
                break;
            case 20:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    joa.q0 = false;
                    joa.x();
                    themeActivity.S0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    gg9 gg9Var = themeActivity.b;
                    if (gg9Var != null && gg9Var.H && (M = gg9Var.M(themeActivity.N)) != null) {
                        themeActivity.a.t(M, themeActivity.N);
                        break;
                    }
                }
                break;
            case 21:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                cpb cpbVar = (cpb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    cpbVar.run();
                    break;
                } else {
                    m41.b0(themeActivity2).I(R.raw.error, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
                    break;
                }
            case 22:
                w2c w2cVar = (w2c) obj3;
                r2c r2cVar = (r2c) obj2;
                Float f2 = (Float) obj;
                w2cVar.getClass();
                r2cVar.i = f2.floatValue();
                q2c q2cVar = w2cVar.a;
                if (q2cVar != null) {
                    q2cVar.I(f2.floatValue(), r2cVar.a);
                    break;
                }
                break;
            case 23:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 24:
                m1d m1dVar = (m1d) obj3;
                c cVar = (c) obj2;
                String str5 = (String) obj;
                m1dVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str5)) {
                    v3d v3dVar = new v3d();
                    v3dVar.s = cVar.E();
                    m1dVar.presentFragment(v3dVar);
                    break;
                } else if (str5 != null) {
                    m41.b0(m1dVar).f0(str5, false);
                    break;
                } else {
                    m1dVar.presentFragment(new f5d());
                    break;
                }
            case 25:
                v3d v3dVar2 = (v3d) obj3;
                c cVar2 = (c) obj2;
                String str6 = (String) obj;
                v3dVar2.d.setLoading(false);
                if (str6 != null) {
                    m41.b0(v3dVar2).f0(str6, false);
                    break;
                } else {
                    v3dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 26:
                b4d b4dVar = (b4d) obj3;
                e eVar = (e) obj2;
                String str7 = (String) obj;
                if (str7 != null) {
                    m41.b0(b4dVar).f0(str7, false);
                    break;
                } else {
                    b4dVar.finishFragment();
                    if (eVar instanceof m1d) {
                        bm.g3(new k19(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 27:
                f5d f5dVar = (f5d) obj3;
                String str8 = (String) obj;
                f5dVar.getClass();
                ((cnc) obj2).a(str8);
                if (str8 == null && !f5dVar.r) {
                    if (f5dVar.getParentLayout() != null) {
                        for (e eVar2 : f5dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof m1d) {
                                ((m1d) eVar2).X0();
                            }
                        }
                    }
                    f5dVar.finishFragment();
                    break;
                }
                break;
            case 28:
                ((w5d) obj3).e0((TL_wallet.tonConnectSession) obj2, (cnc) obj);
                break;
            default:
                o8d o8dVar = (o8d) obj3;
                w11 w11Var = (w11) obj;
                ((an5[]) obj2)[0].finishFragment();
                ut utVar = o8dVar.f;
                if (utVar != null) {
                    o8dVar.finishFragment();
                    utVar.a(w11Var);
                    break;
                } else {
                    v11.u(o8dVar.getParentActivity(), w11Var.c);
                    break;
                }
        }
    }
}
