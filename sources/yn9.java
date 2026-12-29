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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn9 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yn9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0143  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ot6 a;
        int i;
        int i2;
        ci9 N;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((ao0) obj3).a((HashSet) obj2);
                break;
            case 1:
                wp9 wp9Var = (wp9) obj3;
                Object obj4 = (ot6) obj2;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    Editable text = wp9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = ot6.a(str, wp9Var.getCurrentTextColor(), nm.M(apa.S0 + 4))) != null) {
                        boolean z = wp9Var.q2;
                        if (z) {
                            wp9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max = Math.max(0, Math.min(spanStart, wp9Var.length()));
                        text.replace(max, Math.max(max, Math.min(spanEnd, wp9Var.length())), spannableString);
                        wp9Var.setSelection(Math.min(max + 1, wp9Var.length()));
                        if (z) {
                            wp9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                qq9 qq9Var = (qq9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    qq9Var.T.j3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str2;
                    qq9Var.T.W1(pageblockmath2);
                    break;
                }
            case 3:
                fs9 fs9Var = (fs9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                fs9Var.getClass();
                if (!TextUtils.equals(str3, pageblockmath3.source)) {
                    uq9 uq9Var = fs9Var.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    pageblockmath3.source = str3;
                    fs9Var.j3.O(false);
                    uq9 uq9Var2 = fs9Var.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.h();
                    }
                    fs9Var.s3.onContentChanged();
                    break;
                }
                break;
            case 4:
                h1a h1aVar = (h1a) obj3;
                no8 no8Var = (no8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (no8Var != null) {
                    no8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                h1aVar.a();
                break;
            case 5:
                View view = (View) obj3;
                jz4 jz4Var = (jz4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = nm.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + nm.m) + nm.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + nm.m) + nm.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, yle.I.o() ? 0.04f : 0.25f);
                nm.h(colorMatrix, yle.I.o() ? -0.04f : -0.07f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(yle.I.o() ? 2.0f : 3.0f);
                nm.h(colorMatrix2, yle.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jz4Var.a(l, l2);
                break;
            case 6:
                i8a i8aVar = (i8a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                i8aVar.f = bitmap2;
                Paint paint = new Paint(1);
                i8aVar.n = paint;
                Bitmap bitmap3 = i8aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                i8aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, yle.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix3, yle.I.o() ? -0.02f : -0.04f);
                i8aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                i8aVar.r = new Matrix();
                break;
            case 7:
                xea xeaVar = (xea) obj3;
                k2d k2dVar = (k2d) obj2;
                long j5 = xeaVar.T1;
                Runnable runnable = xeaVar.a2;
                if (runnable != null) {
                    runnable.run();
                }
                xeaVar.dismiss();
                ex7.f(t9f.w0).k(ex7.V2, new Object[0]);
                nm.i3(new b09(k2dVar, b2), 250L);
                mk7.w1(xeaVar.S1).d4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 8:
                mha mhaVar = (mha) obj2;
                mhaVar.S = ((Long) obj).longValue();
                ((oha) obj3).q0(mhaVar);
                break;
            case 9:
                ((ula) obj3).p0((wrb) obj2);
                break;
            case 10:
                ((nsa) obj3).E0((TL_stories.StoryItem) obj2, (qfb) obj);
                break;
            case 11:
                mk7 mk7Var = (mk7) obj3;
                c16 c16Var = (c16) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    mk7Var.X4(true);
                    if (T != null) {
                        v41.b0(T).P(R.raw.chats_infotip, nm.I2(nm.S2(fj6.M0(2131745097, null), -1, 2, new h29(T, (byte) 7), null), true)).k(true);
                    }
                    c16Var.a(Boolean.TRUE);
                    break;
                } else if (T != null) {
                    v41.b0(T).I(R.raw.error, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 12:
                Runnable runnable2 = (Runnable) obj3;
                e eVar = (e) obj2;
                String str4 = (String) obj;
                if ("ok".equals(str4)) {
                    runnable2.run();
                    break;
                } else if ("strong_primary".equals(str4)) {
                    runnable2.run();
                    qk.r0(eVar, fj6.M0(2131744829, null), fj6.M0(2131744825, null), null);
                    break;
                } else {
                    rua.n0(eVar, runnable2, false);
                    break;
                }
            case 13:
                ((v4b) obj3).L1((ze) obj2, (voc) obj);
                break;
            case 14:
                v4b v4bVar = (v4b) obj3;
                String str5 = (String) obj2;
                sid sidVar = (sid) obj;
                r4b r4bVar = v4bVar.Z1;
                cc[] ccVarArr = v4bVar.q2;
                w61 w61Var = v4bVar.e2;
                if (sidVar != null) {
                    r4bVar.setPreviewingAttributes(sidVar.sample_attributes);
                    v4bVar.D2(1, false, null);
                    r4bVar.i(1, fj6.M0(2131750014, null), fj6.a0(null, null, 2131750015, str5), null);
                    ccVarArr[0].setText(fj6.M0(2131749732, null));
                    ccVarArr[1].setText(fj6.M0(2131749729, null));
                    ccVarArr[2].setText(fj6.M0(2131749726, null));
                    v4bVar.s2.setVisibility(8);
                    v4bVar.r2.setVisibility(8);
                    w61Var.setFilled(true);
                    w61Var.i(fj6.M0(2131747363, null), false, true);
                    w61Var.g(null, false);
                    w61Var.setOnClickListener(new b1b(v4bVar, (byte) 22));
                    v4bVar.show();
                    break;
                }
                break;
            case 15:
                v4b v4bVar2 = (v4b) obj3;
                o1b o1bVar = (o1b) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    if (!c.P(str6)) {
                        v4bVar2.U0().f0(str6, false);
                    }
                    o1bVar.run();
                    break;
                }
                break;
            case 16:
                v4b v4bVar3 = (v4b) obj3;
                wy6 wy6Var = (wy6) obj2;
                voc vocVar = (voc) obj;
                boolean z2 = (vocVar == null || vocVar.can_craft_at == 0) ? false : true;
                if (!z2) {
                    v4bVar3.u2();
                }
                wy6Var.a(Boolean.valueOf(z2));
                break;
            case 17:
                ((s3b) obj2).a((TL_stars.StarGift) obj, true);
                ((u3b) obj3).e(true);
                break;
            case 18:
                u3b u3bVar = (u3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj2;
                Boolean bool = (Boolean) obj;
                for (s3b s3bVar : u3bVar.n) {
                    if (s3bVar != null) {
                        TL_stars.StarGift starGift2 = s3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift && s3bVar.n) {
                            if (bool.booleanValue()) {
                                s3bVar.c(false);
                            } else {
                                s3bVar.a(null, true);
                                u3bVar.e(true);
                            }
                        }
                    }
                }
                break;
            case 19:
                a4b a4bVar = (a4b) obj3;
                vk vkVar = (vk) obj2;
                uhd uhdVar = (uhd) obj;
                e21 e21Var = a4bVar.o;
                if (e21Var != null && vkVar == a4bVar.t) {
                    e21Var.c(false);
                }
                a4bVar.s.remove(vkVar);
                if (uhdVar != null) {
                    a4bVar.r.put(vkVar, new y3b(vkVar, uhdVar));
                    a4bVar.a(true);
                    break;
                }
                break;
            case 20:
                ((nbf) obj3).a((uk) obj, new qwa(obj2, (byte) 13));
                break;
            case 21:
                sjb sjbVar = (sjb) obj3;
                ((h16) obj2).v();
                sjbVar.h(true);
                xjb xjbVar = sjbVar.d0;
                dkb dkbVar = xjbVar.Q1;
                if (dkbVar != null) {
                    dkbVar.a(new HashSet(xjbVar.t1));
                    break;
                }
                break;
            case 22:
                sjb sjbVar2 = (sjb) obj3;
                sjbVar2.d0.z1 = true;
                ((u33[]) obj2)[0].dismiss();
                sjbVar2.h(true);
                break;
            case 23:
                skb skbVar = (skb) obj3;
                ubf ubfVar = (ubf) obj2;
                Integer num = (Integer) obj;
                rlb rlbVar = skbVar.a;
                boolean q0 = rlbVar.q0();
                int i3 = rlbVar.c;
                if (q0) {
                    try {
                        rlbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                rlbVar.T1 = false;
                w89 w89Var = rlbVar.G0;
                if (w89Var != null) {
                    w89Var.f(false);
                }
                if (rlbVar.K1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(rlbVar.K1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            fib m = fib.m(rlbVar.K1, r5);
                            m.J0 = rlbVar.z0;
                            m.K0 = rlbVar.A0;
                            if (rlbVar.E0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = ex7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    fib m2 = fib.m(rlbVar.K1, i4);
                    m2.J0 = rlbVar.z0;
                    m2.K0 = rlbVar.A0;
                    if (rlbVar.E0.i()) {
                        rlbVar.O1 = m2;
                        gb1.a(i3, m2);
                        rlbVar.P1 = false;
                        if (ubfVar != null) {
                            ubfVar.a(new qkb(skbVar, b2));
                            break;
                        } else {
                            rlbVar.J(1, true);
                            break;
                        }
                    } else {
                        rlbVar.K1 = null;
                        if (rlbVar.E0.l(m2)) {
                            fib a2 = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
                            rlbVar.O1 = a2;
                            gb1.a(i3, a2);
                            rlbVar.P1 = false;
                            if (ubfVar != null) {
                                ubfVar.a(null);
                            }
                        } else if (ubfVar != null) {
                            ubfVar.a(null);
                        }
                        rlbVar.m0(true);
                        break;
                    }
                }
                break;
            case 24:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    apa.p0 = false;
                    apa.z();
                    themeActivity.V0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    ch9 ch9Var = themeActivity.b;
                    if (ch9Var != null && ch9Var.K && (N = ch9Var.N(themeActivity.Q)) != null) {
                        themeActivity.a.t(N, themeActivity.Q);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                ufb ufbVar = (ufb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    ufbVar.run();
                    break;
                } else {
                    v41.b0(themeActivity2).I(R.raw.error, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
                    break;
                }
            case 26:
                rqe rqeVar = (rqe) obj3;
                lqe lqeVar = (lqe) obj2;
                Float f2 = (Float) obj;
                rqeVar.getClass();
                lqeVar.i = f2.floatValue();
                kqe kqeVar = rqeVar.a;
                if (kqeVar != null) {
                    kqeVar.K(f2.floatValue(), lqeVar.a);
                    break;
                }
                break;
            case 27:
                a4f a4fVar = (a4f) obj3;
                String str7 = (String) obj2;
                if (((Boolean) obj).booleanValue() && str7.equals(a4fVar.f) && !a4fVar.isFinishing() && a4fVar.isLastFragment()) {
                    nm.i3(new z3f(a4fVar, str7, c == true ? 1 : 0), 900L);
                    break;
                }
                break;
            case 28:
                ((VoIPDebugToSend) obj3).lambda$done$0((kbe) obj2, (g6c) obj);
                break;
            default:
                wrf wrfVar = (wrf) obj3;
                c cVar = (c) obj2;
                String str8 = (String) obj;
                wrfVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str8)) {
                    euf eufVar = new euf();
                    eufVar.s = cVar.G();
                    wrfVar.presentFragment(eufVar);
                    break;
                } else if (str8 != null) {
                    v41.b0(wrfVar).f0(str8, false);
                    break;
                } else {
                    wrfVar.presentFragment(new pvf());
                    break;
                }
        }
    }
}
