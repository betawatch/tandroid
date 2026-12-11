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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn9 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yn9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d0  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        zf9 L;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 2;
        byte b4 = 1;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ko9 ko9Var = (ko9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    ko9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    ko9Var.Q.U1(pageblockmath2);
                    break;
                }
            case 1:
                cq9 cq9Var = (cq9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                cq9Var.getClass();
                if (!TextUtils.equals(str2, pageblockmath3.source)) {
                    oo9 oo9Var = cq9Var.S3;
                    if (oo9Var != null) {
                        oo9Var.d();
                    }
                    pageblockmath3.source = str2;
                    cq9Var.h3.O(false);
                    oo9 oo9Var2 = cq9Var.S3;
                    if (oo9Var2 != null) {
                        oo9Var2.h();
                    }
                    cq9Var.q3.onContentChanged();
                    break;
                }
                break;
            case 2:
                yy9 yy9Var = (yy9) obj3;
                bm8 bm8Var = (bm8) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (bm8Var != null) {
                    bm8Var.a();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                yy9Var.a();
                break;
            case 3:
                View view = (View) obj3;
                qx4 qx4Var = (qx4) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float f = iArr[0];
                    Point point = am.q;
                    int j = Utilities.j((int) ((f / point.x) * bitmap.getWidth()), bitmap.getWidth(), 0);
                    int j2 = Utilities.j((int) ((iArr[1] / ((point.y + am.m) + am.n)) * bitmap.getHeight()), bitmap.getHeight(), 0);
                    int j3 = Utilities.j((int) ((view.getWidth() / point.x) * bitmap.getWidth()), bitmap.getWidth() - j, 0);
                    int j4 = Utilities.j((int) ((view.getHeight() / ((point.y + am.m) + am.n)) * bitmap.getHeight()), bitmap.getHeight() - j2, 0);
                    if ((j != 0 || j2 != 0 || j3 != bitmap.getWidth() || j4 != bitmap.getHeight()) && j3 > 0 && j4 > 0) {
                        bitmap = Bitmap.createBitmap(bitmap, j, j2, j3, j4);
                    }
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                am.i(colorMatrix, jwb.I.o() ? 0.04f : 0.25f);
                am.h(colorMatrix, jwb.I.o() ? -0.04f : -0.07f);
                Bitmap l = am.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(jwb.I.o() ? 2.0f : 3.0f);
                am.h(colorMatrix2, jwb.I.o() ? -0.2f : -0.07f);
                Bitmap l2 = am.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                qx4Var.a(l, l2);
                break;
            case 4:
                z5a z5aVar = (z5a) obj3;
                View view2 = (View) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                z5aVar.f = bitmap2;
                Paint paint = new Paint(1);
                z5aVar.n = paint;
                Bitmap bitmap3 = z5aVar.f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                z5aVar.h = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                am.i(colorMatrix3, jwb.I.o() ? 0.05f : 0.25f);
                am.h(colorMatrix3, jwb.I.o() ? -0.02f : -0.04f);
                z5aVar.n.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                z5aVar.r = new Matrix();
                break;
            case 5:
                rca rcaVar = (rca) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                long j5 = rcaVar.Q1;
                Runnable runnable = rcaVar.X1;
                if (runnable != null) {
                    runnable.run();
                }
                rcaVar.dismiss();
                ru7.f(djc.t0).k(ru7.V2, new Object[0]);
                am.g3(new ox8(user, b4), 250L);
                li7.s1(rcaVar.P1).a4.edit().putBoolean("show_gift_for_" + j5, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j5, true).apply();
                break;
            case 6:
                gfa gfaVar = (gfa) obj2;
                gfaVar.Q = ((Long) obj).longValue();
                ((ifa) obj3).q0(gfaVar);
                break;
            case 7:
                ((mja) obj3).i0((TLRPC.TL_attachMenuBot) obj2);
                break;
            case 8:
                ((era) obj3).B0((TL_stories.StoryItem) obj2, (geb) obj);
                break;
            case 9:
                li7 li7Var = (li7) obj3;
                pz5 pz5Var = (pz5) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    li7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, am.G2(am.Q2(jh6.M0(2131745224, null), -1, 2, new c09(S, (byte) 7), null), true)).k(true);
                    }
                    pz5Var.a(Boolean.TRUE);
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, jh6.M0(2131754296, null), jh6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 10:
                ((d3b) obj3).I1((ce) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 11:
                d3b d3bVar = (d3b) obj3;
                String str3 = (String) obj2;
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                z2b z2bVar = d3bVar.W1;
                dc[] dcVarArr = d3bVar.n2;
                l61 l61Var = d3bVar.b2;
                if (stargiftupgradepreview != null) {
                    z2bVar.setPreviewingAttributes(stargiftupgradepreview.sample_attributes);
                    d3bVar.x2(1, false, null);
                    z2bVar.i(1, jh6.M0(2131750089, null), jh6.a0(null, null, 2131750090, str3), null);
                    dcVarArr[0].setText(jh6.M0(2131749807, null));
                    dcVarArr[1].setText(jh6.M0(2131749804, null));
                    dcVarArr[2].setText(jh6.M0(2131749801, null));
                    d3bVar.p2.setVisibility(8);
                    d3bVar.o2.setVisibility(8);
                    l61Var.setFilled(true);
                    l61Var.i(jh6.M0(2131747489, null), false, true);
                    l61Var.g(null, false);
                    l61Var.setOnClickListener(new lza(d3bVar, (byte) 20));
                    d3bVar.show();
                    break;
                }
                break;
            case 12:
                ((z1b) obj2).a((TL_stars.StarGift) obj, true);
                ((b2b) obj3).d(true);
                break;
            case 13:
                h2b h2bVar = (h2b) obj3;
                ik ikVar = (ik) obj2;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                u11 u11Var = h2bVar.o;
                if (u11Var != null && ikVar == h2bVar.t) {
                    u11Var.c(false);
                }
                h2bVar.s.remove(ikVar);
                if (tL_payments_paymentFormStarGift != null) {
                    h2bVar.r.put(ikVar, new f2b(ikVar, tL_payments_paymentFormStarGift));
                    h2bVar.a(true);
                    break;
                }
                break;
            case 14:
                ((qkc) obj3).a((hk) obj, new jia((yba[]) obj2, (byte) 26));
                break;
            case 15:
                zhb zhbVar = (zhb) obj3;
                ((uz5) obj2).v();
                zhbVar.h(true);
                eib eibVar = zhbVar.a0;
                kib kibVar = eibVar.N1;
                if (kibVar != null) {
                    kibVar.a(new HashSet(eibVar.q1));
                    break;
                }
                break;
            case 16:
                zhb zhbVar2 = (zhb) obj3;
                zhbVar2.a0.w1 = true;
                ((e43[]) obj2)[0].dismiss();
                zhbVar2.h(true);
                break;
            case 17:
                bjb bjbVar = (bjb) obj3;
                xkc xkcVar = (xkc) obj2;
                Integer num = (Integer) obj;
                bkb bkbVar = bjbVar.a;
                boolean q0 = bkbVar.q0();
                int i3 = bkbVar.c;
                if (q0) {
                    try {
                        bkbVar.n.performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                }
                bkbVar.Q1 = false;
                rd1 rd1Var = bkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (bkbVar.H1 != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(bkbVar.H1.getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused2) {
                            i2 = -1;
                            if (num.intValue() != -1) {
                            }
                            if (num.intValue() != -1) {
                            }
                            kgb m = kgb.m(bkbVar.H1, r5);
                            m.J0 = bkbVar.w0;
                            m.K0 = bkbVar.x0;
                            if (bkbVar.B0.i()) {
                            }
                        }
                    } catch (Exception unused3) {
                        i = -1;
                    }
                    int i4 = num.intValue() != -1 ? 0 : 90;
                    if (num.intValue() != -1) {
                        if (i > i2) {
                            i4 = ru7.s4;
                        }
                    } else if (i2 > i && i4 != 0) {
                        i4 = 0;
                    }
                    kgb m2 = kgb.m(bkbVar.H1, i4);
                    m2.J0 = bkbVar.w0;
                    m2.K0 = bkbVar.x0;
                    if (bkbVar.B0.i()) {
                        bkbVar.L1 = m2;
                        gib.a(i3, m2);
                        bkbVar.M1 = false;
                        if (xkcVar != null) {
                            xkcVar.a(new zib(bjbVar, b3));
                            break;
                        } else {
                            bkbVar.J(1, true);
                            break;
                        }
                    } else {
                        bkbVar.H1 = null;
                        if (bkbVar.B0.l(m2)) {
                            kgb a = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
                            bkbVar.L1 = a;
                            gib.a(i3, a);
                            bkbVar.M1 = false;
                            if (xkcVar != null) {
                                xkcVar.a(null);
                            }
                        } else if (xkcVar != null) {
                            xkcVar.a(null);
                        }
                        bkbVar.m0(true);
                        break;
                    }
                }
                break;
            case 18:
                ThemeActivity themeActivity = (ThemeActivity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                themeActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    uma.q0 = false;
                    uma.x();
                    themeActivity.O0 = true;
                    ((Dialog) atomicReference.get()).dismiss();
                    ye9 ye9Var = themeActivity.b;
                    if (ye9Var != null && ye9Var.H && (L = ye9Var.L(themeActivity.N)) != null) {
                        themeActivity.a.t(L, themeActivity.N);
                        break;
                    }
                }
                break;
            case 19:
                ThemeActivity themeActivity2 = (ThemeActivity) obj3;
                nqb nqbVar = (nqb) obj2;
                themeActivity2.getClass();
                if (((Boolean) obj).booleanValue()) {
                    nqbVar.run();
                    break;
                } else {
                    m41.b0(themeActivity2).I(R.raw.error, jh6.M0(2131754296, null), jh6.M0(2131754297, null)).j();
                    break;
                }
            case 20:
                t0c t0cVar = (t0c) obj3;
                o0c o0cVar = (o0c) obj2;
                Float f2 = (Float) obj;
                t0cVar.getClass();
                o0cVar.i = f2.floatValue();
                n0c n0cVar = t0cVar.a;
                if (n0cVar != null) {
                    n0cVar.B0(f2.floatValue(), o0cVar.a);
                    break;
                }
                break;
            case 21:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 22:
                hzc hzcVar = (hzc) obj3;
                c cVar = (c) obj2;
                String str4 = (String) obj;
                hzcVar.K0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str4)) {
                    n1d n1dVar = new n1d();
                    n1dVar.s = cVar.E();
                    hzcVar.presentFragment(n1dVar);
                    break;
                } else if (str4 != null) {
                    m41.b0(hzcVar).f0(str4, false);
                    break;
                } else {
                    hzcVar.presentFragment(new x2d());
                    break;
                }
            case 23:
                n1d n1dVar2 = (n1d) obj3;
                c cVar2 = (c) obj2;
                String str5 = (String) obj;
                n1dVar2.d.setLoading(false);
                if (str5 != null) {
                    m41.b0(n1dVar2).f0(str5, false);
                    break;
                } else {
                    n1dVar2.finishFragment();
                    cVar2.W();
                    break;
                }
            case 24:
                t1d t1dVar = (t1d) obj3;
                e eVar = (e) obj2;
                String str6 = (String) obj;
                if (str6 != null) {
                    m41.b0(t1dVar).f0(str6, false);
                    break;
                } else {
                    t1dVar.finishFragment();
                    if (eVar instanceof hzc) {
                        am.g3(new c09(eVar, b2), 300L);
                        break;
                    }
                }
                break;
            case 25:
                x2d x2dVar = (x2d) obj3;
                String str7 = (String) obj;
                x2dVar.getClass();
                ((xkc) obj2).a(str7);
                if (str7 == null && !x2dVar.r) {
                    if (x2dVar.getParentLayout() != null) {
                        for (e eVar2 : x2dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof hzc) {
                                ((hzc) eVar2).X0();
                            }
                        }
                    }
                    x2dVar.finishFragment();
                    break;
                }
                break;
            case 26:
                ((p3d) obj3).e0((TL_wallet.tonConnectSession) obj2, (xkc) obj);
                break;
            case 27:
                f6d f6dVar = (f6d) obj3;
                w11 w11Var = (w11) obj;
                ((am5[]) obj2)[0].finishFragment();
                tt ttVar = f6dVar.f;
                if (ttVar != null) {
                    f6dVar.finishFragment();
                    ttVar.a(w11Var);
                    break;
                } else {
                    v11.u(f6dVar.getParentActivity(), w11Var.c);
                    break;
                }
            default:
                p6d p6dVar = (p6d) obj3;
                p6dVar.getClass();
                am.f3(new nyc(p6dVar, (o6d) obj2, (Bitmap) obj, b2));
                break;
        }
    }
}
