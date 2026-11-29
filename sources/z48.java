// default package

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x028f, code lost:
    
        if (r6.b.contains(java.lang.Long.valueOf(r4.id)) == false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0364 A[LOOP:2: B:218:0x035e->B:220:0x0364, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        arb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i;
        zqb i2;
        i68 i68Var;
        boolean z;
        Drawable drawable;
        int i3;
        ns1 ns1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p pVar = (p) ((a54) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 1:
                m11.u(((u48) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 2:
                p68 p68Var = (p68) obj;
                p68Var.T = !p68Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (brb.O0(string) == null || brb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (brb.O0(string2) == null || !brb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                arb arbVar = brb.I;
                if (string.equals(string2)) {
                    if (arbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !p68Var.T ? brb.O0(str2) : brb.O0(str);
                        p68Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? brb.R0(null, str3, strArr) : brb.R0(new File(O0.b), null, strArr);
                        iArr = brb.hm;
                        if (iArr != null) {
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                p68Var.w.put(i4, iArr[i4]);
                            }
                        }
                        for (i = 0; i < R0.size(); i++) {
                            p68Var.w.put(R0.keyAt(i), R0.valueAt(i));
                        }
                        i2 = O0.i(false);
                        if (i2 != null) {
                            i2.d(R0, p68Var.w);
                        }
                        i68Var = p68Var.h;
                        if (i68Var != null && i68Var.w != null) {
                            hn2 I = brb.I(O0, p68Var.w, strArr[0], 0, true);
                            d68 d68Var = p68Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            d68Var.setOverrideBackground(drawable);
                        }
                        z = p68Var.T;
                        if (p68Var.b0 != z) {
                            p68Var.b0 = z;
                            q49 q49Var = p68Var.U;
                            q49Var.K(z ? q49Var.e[0] : 0);
                            q49 q49Var2 = p68Var.U;
                            if (q49Var2 != null) {
                                q49Var2.start();
                            }
                        }
                        p68Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!p68Var.T) {
                }
                p68Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = brb.hm;
                if (iArr != null) {
                }
                while (i < R0.size()) {
                }
                i2 = O0.i(false);
                if (i2 != null) {
                }
                i68Var = p68Var.h;
                if (i68Var != null) {
                    hn2 I2 = brb.I(O0, p68Var.w, strArr[0], 0, true);
                    d68 d68Var2 = p68Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    d68Var2.setOverrideBackground(drawable);
                }
                z = p68Var.T;
                if (p68Var.b0 != z) {
                }
                p68Var.J0();
                break;
            case 3:
                g68 g68Var = (g68) obj;
                i68 i68Var2 = g68Var.c;
                o68 o68Var = i68Var2.F;
                p68 p68Var2 = i68Var2.q0;
                if (o68Var != null && i68Var2.M.size() > 1) {
                    o68Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) i68Var2.N.get(1);
                    i68Var2.L = starGift;
                    yf9 yf9Var = i68Var2.K;
                    if (starGift != null) {
                        if (yf9Var != null) {
                            break;
                        }
                        i3 = ((e) p68Var2).currentAccount;
                        yf9 yf9Var2 = new yf9(i3, i68Var2.L.id, new nk7(g68Var, (byte) 12));
                        yf9Var2.x = true;
                        i68Var2.K = yf9Var2;
                        yf9Var2.o(false);
                    } else if (yf9Var != null) {
                        yf9Var.i();
                        i68Var2.K = null;
                    }
                    i68Var2.e();
                    (p68Var2.J.getCurrentPosition() == 1 ? p68Var2.n : p68Var2.h).d();
                    break;
                }
                break;
            case 4:
                ((z78) obj).a.K0();
                break;
            case 5:
                x88 x88Var = ((c88) obj).y;
                s88 s88Var = x88Var.G1;
                if (s88Var != null) {
                    if (!x88Var.J1 && !x88Var.K1 && !x88Var.L1) {
                        lfb lfbVar = ((cfb) s88Var).d;
                        if (!lfbVar.o0.getCurrentPeerView().Z0(true) && !lfbVar.o0.E(true)) {
                            lfbVar.o(true);
                            break;
                        }
                    } else if (x88Var.E1.e) {
                        ((kfb) x88Var.C2.c).loopBack();
                        break;
                    } else {
                        x88Var.M0 = 0L;
                        break;
                    }
                }
                break;
            case 6:
                ((f98) obj).n1.start();
                break;
            case 7:
                ((ma8) obj).a.invalidate();
                break;
            case 8:
                vg4 vg4Var = ((hb8) obj).c.m0;
                if (vg4Var != null) {
                    vg4Var.b(false, true, false);
                    break;
                }
                break;
            case 9:
                jb8 jb8Var = (jb8) obj;
                jb8Var.r = false;
                jb8Var.invalidate();
                break;
            case 10:
                sb8 sb8Var = (sb8) ((cn0) obj).c;
                sb8Var.g0(sb8Var.Q.getSearchField());
                break;
            case 11:
                ((nb8) obj).p0.M.f();
                break;
            case 12:
                ((kf8) obj).invalidate();
                break;
            case 13:
                vz0 vz0Var = (vz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) vz0Var.d;
                long j = vz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = vz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                vz0Var.c = null;
                break;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ah3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        hm.w2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 15:
                zv1 zv1Var = ((de8) obj).W2.k4;
                if (zv1Var != null && (ns1Var = zv1Var.a0) != null) {
                    ns1Var.q1();
                    break;
                }
                break;
            case 16:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((t88) obj).b).c;
                photoViewer3.H2 = false;
                mic micVar = photoViewer3.G2;
                if (micVar != null) {
                    micVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 17:
                PhotoViewer photoViewer4 = ((dd8) obj).a;
                photoViewer4.H2 = false;
                mic micVar2 = photoViewer4.G2;
                if (micVar2 != null) {
                    micVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 18:
                PhotoViewer photoViewer5 = ((v) ((t88) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 19:
                PhotoViewer photoViewer6 = ((ge8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 20:
                ((ff8) obj).y.e(true);
                break;
            case 21:
                ((jf8) obj).d = true;
                break;
            case 22:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = um8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i5 = D + (!photoViewer7.s ? hm.m : 0);
                if (i5 != layoutParams.topMargin) {
                    layoutParams.topMargin = i5;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = um8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i6 = D2 + (photoViewer8.s ? 0 : hm.m);
                if (layoutParams2.topMargin != i6) {
                    layoutParams2.topMargin = i6;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 23:
                ((vf8) obj).h = null;
                break;
            case 24:
                vf8 vf8Var = (vf8) ((do4) obj).c;
                vf8Var.d.p0(vf8Var.e, false);
                break;
            case 25:
                xe8 xe8Var = (xe8) obj;
                if (xe8Var.y) {
                    xe8Var.h("pollPosition();");
                }
                if (xe8Var.H) {
                    hm.d3(xe8Var.M, 500L);
                    break;
                }
                break;
            case 26:
                nd3 nd3Var = (nd3) obj;
                ArrayList arrayList = (ArrayList) nd3Var.c;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    xg8 xg8Var = (xg8) arrayList.get(i7);
                    an4 an4Var = xg8Var.e;
                    if (an4Var != null && xg8Var.c == 1 && an4Var.h && !an4Var.N) {
                        if ((!an4Var.d && an4Var.b.D() && Settings.canDrawOverlays(an4Var.c)) != an4Var.g) {
                            an4Var.m();
                            an4Var.a();
                        }
                    }
                }
                nd3Var.d();
                break;
            case 27:
                ((ug8) obj).e0();
                break;
            case 28:
                xg8 xg8Var2 = (xg8) obj;
                if (xg8Var2.c == 1) {
                    xg8Var2.a.n0();
                    break;
                }
                break;
            default:
                ((ii8) obj).m--;
                break;
        }
    }
}
