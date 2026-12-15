// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class w89 extends e {
    public boolean E;
    public boolean F;
    public n89 G;
    public boolean H;
    public final r89 I;
    public int J;
    public final Paint K;
    public float L;
    public final int[] M;
    public final int[] N;
    public LinearGradient O;
    public final Paint P;
    public final Matrix Q;
    public final Paint R;
    public final RectF S;
    public final float[] T;
    public final int[] U;
    public final int[] V;
    public LinearGradient W;
    public int X;
    public int Y;
    public int Z;
    public long a;
    public c89 a0;
    public long b;
    public int b0;
    public w64 c;
    public int c0;
    public k99 d;
    public int d0;
    public a99 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public u89 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final pv9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public o14 y;

    public w89(Bundle bundle) {
        super(bundle);
        this.I = new r89(this, (byte) 0);
        this.K = new Paint();
        this.L = Float.NaN;
        this.M = new int[2];
        this.N = new int[2];
        this.P = new Paint();
        this.Q = new Matrix();
        this.R = new Paint(1);
        this.S = new RectF();
        this.T = new float[2];
        this.U = new int[2];
        this.V = new int[2];
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.h0 = new Paint();
        this.i0 = new RectF();
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new Path();
        this.n0 = new RectF();
        this.p0 = new pv9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void b0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                b0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void e0(e eVar) {
        zb1.k0(eVar.getParentActivity(), 1, new qd(eVar.getCurrentAccount(), (Object) eVar, (byte) 13));
    }

    public static LinearGradient k0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float z2 = l4c.z(f, 2.0f, 3.0f, f * f);
            if (!z) {
                z2 = 1.0f - z2;
            }
            iArr[i] = ((int) ((z2 * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            bm.k3(parentActivity, false);
            bm.q3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void c0(AnimatorSet animatorSet) {
        n0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = sv7.f(i).p(null, -1, z);
        this.Y = sv7.e().p(null, -1, z);
        animatorSet.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        n89 n89Var = this.G;
        if (n89Var != null) {
            n89Var.g();
            this.G = null;
        }
        a99 a99Var = this.e;
        if (a99Var != null) {
            a99Var.l();
            this.e = null;
        }
        super.clearViews();
        k99 k99Var = this.d;
        if (k99Var != null) {
            k99Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.a0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x01b0, code lost:
    
        if (r3 != 1) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c3  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        boolean z;
        y89 y89Var;
        long j;
        byte b2;
        boolean startsWith;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        u79[] u79VarArr = u79.f;
        if (u79VarArr[i] == null) {
            u79VarArr[i] = new u79(i);
        }
        u79 u79Var = u79VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = u79Var.b;
        we0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = u79Var.b;
        va8 va8Var = new va8((Object) this, (Object) u79Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 23);
        byte b3 = 0;
        if (u79Var.d) {
            va8Var.run();
        } else {
            u79Var.e.add(va8Var);
            if (!u79Var.c) {
                u79Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = u79Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(u79Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new tc(b3), new gr8(u79Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        t28 t28Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).u1 : null;
        if (t28Var != null && this.c == null) {
            w64 w64Var = new w64(t28Var);
            t28Var.b.add(w64Var);
            t28Var.a();
            this.c = w64Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        mj7 s1 = mj7.s1(i2);
        String l = o40.l(new StringBuilder("https://"), s1.P2, "/");
        long j4 = 0;
        if (j2 != 0 || j3 == 0) {
            if (j2 == glc.h(i2).e()) {
                b = 2;
                z = true;
            } else {
                b = 2;
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? tlc.p(X1) : null;
            if (p != null) {
                j = 0;
                y89Var = new y89(l.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null) {
                    ArrayList v = by2.r(i2).v(6);
                    if (v != null) {
                        int size = v.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = v.get(i3);
                            i3++;
                            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) obj;
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowAll)) {
                                if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                                    break;
                                }
                                if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                                    b2 = 1;
                                    break;
                                }
                            } else {
                                b2 = 0;
                                break;
                            }
                        }
                        b2 = b;
                        if (b2 == b) {
                            ArrayList v2 = by2.r(i2).v(7);
                            if (v2 != null && !v2.isEmpty()) {
                                int size2 = v2.size();
                                int i4 = 0;
                                while (i4 < size2) {
                                    Object obj2 = v2.get(i4);
                                    i4++;
                                    TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj2;
                                    if (!(privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll)) {
                                        if ((privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll) || (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts)) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            startsWith = X1.phone.startsWith("+");
                            String str = X1.phone;
                            if (!startsWith) {
                                str = o40.j("+", str);
                            }
                            String str2 = str;
                            j = 0;
                            y89Var = new y89(o40.j(l, str2), str2, false, false, true, j2, true);
                        }
                        if (b2 != 0) {
                        }
                        startsWith = X1.phone.startsWith("+");
                        String str3 = X1.phone;
                        if (!startsWith) {
                        }
                        String str22 = str3;
                        j = 0;
                        y89Var = new y89(o40.j(l, str22), str22, false, false, true, j2, true);
                    }
                    j4 = 0;
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.R4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = j4;
                y89Var = new y89(str4, X1 != null ? tlc.r(X1) : "", false, true, true, j2, true);
            } else {
                j = 0;
                y89Var = new y89(l, X1 != null ? tlc.r(X1) : "", false, false, false, j2, false);
            }
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = bf2.K(M0, false);
            if (K != null) {
                y89 y89Var2 = new y89(l.concat(K), K, true, false, false, -j3, bf2.w(1, M0));
                j = 0;
                b = 2;
                y89Var = y89Var2;
            } else {
                y89 y89Var3 = new y89(l, M0 != null ? M0.title : "", false, false, false, -j3, false);
                j = 0;
                b = 2;
                y89Var = y89Var3;
            }
        }
        this.f = new FrameLayout(context);
        k99 k99Var = new k99(context, this.currentAccount, y89Var.a, y89Var.b, y89Var.c, new a09(this, b));
        this.d = k99Var;
        this.f.addView(k99Var, j3f.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean R1 = bm.R1();
            k99 k99Var2 = this.d;
            if (R1) {
                k99Var2.setReveal(1.0f);
                k99Var2.T4 = false;
            } else {
                k99Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        a99 a99Var = this.e;
        if (a99Var != null) {
            a99Var.l();
        }
        int i5 = this.currentAccount;
        k99 k99Var3 = this.d;
        a99 a99Var2 = new a99(i5, k99Var3, y89Var);
        this.e = a99Var2;
        boolean z2 = y89Var.d;
        k99Var3.setTimerOnly(z2);
        k99Var3.setTemporaryLink(z2);
        LongSparseArray h = a99.h(i5);
        long j5 = y89Var.f;
        z89 z89Var = (z89) h.get(j5);
        if (z89Var != null) {
            shareTheme = z89Var.a;
        } else {
            mj7 s12 = mj7.s1(i5);
            if (j5 > j) {
                TLRPC.UserFull Y1 = s12.Y1(j5);
                if (Y1 != null) {
                    shareTheme = Y1.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull N0 = s12.N0(-j5);
                if (N0 != null) {
                    shareTheme = N0.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            }
        }
        if (shareTheme != null) {
            k99Var3.setInstantTheme(true);
            a99Var2.a(shareTheme);
            k99Var3.setInstantTheme(false);
        }
        boolean z3 = y89Var.g;
        k99Var3.setThemeEditable(z3);
        if (z3) {
            k99Var3.setGiftsOwner(j5);
        }
        if (y89Var.e) {
            sv7.f(i5).b(a99Var2, sv7.m0);
            if (z2) {
                mj7 s13 = mj7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.R4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.R4;
                a99Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    a99Var2.m();
                } else {
                    k99Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            a99Var2.r();
            a99Var2.g();
            a99Var2.p();
        } else {
            k99Var3.setFeeStars(j);
            a99Var2.g();
        }
        return this.f;
    }

    public final void d0() {
        k99 k99Var;
        if (this.h == null || (k99Var = this.d) == null || k99Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - bm.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        q35 q35Var = new q35(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!q35Var.j2) {
            q35Var.j2 = true;
            p8b p8bVar = q35Var.m2;
            if (p8bVar != null && (p8bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) q35Var.m2.getParent();
                int indexOfChild = viewGroup.indexOfChild(q35Var.m2);
                viewGroup.removeView(q35Var.m2);
                p8b p8bVar2 = new p8b(q35Var.getContext(), sv7.Y3, 2);
                q35Var.m2 = p8bVar2;
                viewGroup.addView(p8bVar2, indexOfChild, j3f.c(-1.0f, -1));
            }
            gd6 gd6Var = q35Var.n2;
            if (gd6Var != null) {
                String M0 = ii6.M0(2131750237, null);
                k31 k31Var = q35Var.a2;
                k31Var.setText(M0);
                k31Var.setBreakStrategy(2);
                gd6Var.setVisibility(8);
            }
            q35Var.P1.O(false);
        }
        q35Var.show();
    }

    public final void g0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - bm.M(20.0f), (this.f.getHeight() / 2.0f) - bm.M(20.0f), (this.f.getWidth() / 2.0f) + bm.M(20.0f), (this.f.getHeight() / 2.0f) + bm.M(20.0f));
        }
        this.d.setScanHidden(true);
        n89 n89Var = new n89(getParentActivity(), rectF, rectF2, new s89((Object) this, (byte) 0));
        this.G = n89Var;
        n89Var.setButtonLabel(ii6.M0(2131746112, null));
        n89 n89Var2 = this.G;
        n89Var2.setOnGallery(new xz8((Object) this, (Object) n89Var2, (byte) 17));
        this.f.addView(this.G, j3f.c(-1.0f, -1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0(float f, float f2, boolean z) {
        u89 u89Var = this.h;
        if (!z) {
            if (u89Var != null && u89Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            o14 o14Var = this.y;
            if (o14Var == null || o14Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (u89Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            u89 u89Var2 = new u89(this, getParentActivity(), this.currentAccount, new t89(this));
            this.h = u89Var2;
            u89Var2.setOutlineProvider(new v89(this, (byte) 0));
            this.h.setClipToOutline(true);
            byte b = 2;
            o14 o14Var2 = new o14(getParentActivity(), new jv8(this, b));
            this.y = o14Var2;
            o14Var2.b = this.h;
            this.d.setOnPicksChanged(new r89(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, j3f.e(-1, -1, 48));
            d0();
            this.f.post(new r89(this, b));
        }
        d0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, j3f.e(-1, -1, 48));
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        if (layoutParams2.height != i || layoutParams2.leftMargin != i2 || layoutParams2.rightMargin != i3) {
            layoutParams2.height = i;
            layoutParams2.leftMargin = i2;
            layoutParams2.rightMargin = i3;
            this.y.setLayoutParams(layoutParams2);
        }
        this.y.setTranslationY(f);
        this.y.setAlpha(f2);
        this.y.invalidateOutline();
        this.y.invalidate();
        if (this.y.getVisibility() != 0) {
            this.y.setVisibility(0);
        }
        int t0 = this.d.t0();
        i99 i99Var = this.d.n;
        int i4 = t0 ^ (i99Var != null ? i99Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        u89 u89Var3 = this.h;
        k99 k99Var = this.d;
        i99 i99Var2 = k99Var.n;
        int i5 = i99Var2 != null ? i99Var2.b : -16777216;
        if (i5 != k99Var.c2) {
            k99Var.c2 = i5;
            k99Var.d2 = (hp2.f(0.13f, -1, k99.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        u89Var3.setHeaderColor(k99Var.d2);
        if (this.h.getVisibility() != 0) {
            u89 u89Var4 = this.h;
            if (u89Var4.K) {
                u89Var4.K = false;
                u89Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        m0();
    }

    public final void i0() {
        k99 k99Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (k99Var = this.d) == null || k99Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new xz8((Object) this, (Object) T0, (byte) 16));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(String str) {
        k99 k99Var;
        if (getParentActivity() == null || (k99Var = this.d) == null || k99Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? bm.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (C0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", C0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, ii6.M0(2131748891, null)));
        } catch (ActivityNotFoundException e) {
            cg4.g(e, true);
        }
    }

    public final void l0(Canvas canvas, View view, float f, float f2, float f3) {
        if (this.a0 == null || this.d == null) {
            return;
        }
        float f4 = this.b0;
        RectF rectF = this.i0;
        rectF.set(f + f4, this.c0 + 0.0f, f2 - f4, f3 - this.d0);
        canvas.save();
        this.m0.rewind();
        this.m0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.m0);
        int[] iArr = this.j0;
        view.getLocationOnScreen(iArr);
        k99 k99Var = this.d;
        int[] iArr2 = this.l0;
        k99Var.getLocationOnScreen(iArr2);
        float max = Math.max(0.01f, view.getScaleX());
        canvas.translate(f, 0.0f);
        float f5 = 1.0f / max;
        canvas.scale(f5, f5);
        float f6 = (rectF.left - f) * max;
        float f7 = (rectF.top - 0.0f) * max;
        float f8 = (rectF.right - f) * max;
        float f9 = (rectF.bottom - 0.0f) * max;
        RectF rectF2 = this.n0;
        rectF2.set(f6, f7, f8, f9);
        k99 k99Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = k99Var2.A1;
        paint.setColor(k99Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        i99 i99Var = this.d.n;
        paint2.setColor(i99Var != null ? i99Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void m0() {
        u89 u89Var;
        if (this.r0 || (u89Var = this.h) == null) {
            return;
        }
        g89 tabs = u89Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(bm.M(20.0f));
        float[] fArr = nsd.a[0];
        int ceil = (int) Math.ceil(bm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new qe8((Object) this, (Object) tabs, (byte) 19);
        tabs.b = new o89(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new v89(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = bm.M(10.0f);
            int M2 = bm.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        c89 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new p89(this, grid, tabs);
        grid.g3 = new l13(this, grid, (byte) 2);
        o14 o14Var = this.y;
        if (o14Var.U != grid) {
            o14Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.k(new br2(o14Var, (byte) 10));
        }
        int M3 = bm.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, bm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        o0();
        grid.setClipToPadding(false);
        grid.k(new ok1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void n0() {
        if (this.X >= 0) {
            sv7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            sv7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void o0() {
        k99 k99Var;
        c89 c89Var = this.a0;
        if (c89Var == null || (k99Var = this.d) == null) {
            return;
        }
        int M = bm.M(k99Var.J.isEmpty() ? 12.0f : 73.0f);
        if (c89Var.getPaddingBottom() != M) {
            c89Var.setPadding(c89Var.getPaddingLeft(), c89Var.getPaddingTop(), c89Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        n89 n89Var = this.G;
        if (n89Var != null) {
            if (z) {
                n89Var.e();
            }
            return false;
        }
        k99 k99Var = this.d;
        if (k99Var != null) {
            float f = k99Var.l1;
            if (f > 0.5f || k99Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        k99Var.m1 = 0.0f;
                    } else if (k99Var.g1 > 0.5f) {
                        k99Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || bm.R1()) {
            return null;
        }
        this.d.setRevealOpening(z);
        float f = 1.0f;
        float f2 = 0.0f;
        this.d.setReveal(z ? 0.0f : 1.0f);
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new f29(this, (byte) 5));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new nx((Object) this, z, (Object) runnable, (byte) 9));
        bm.f3(new xz8((Object) this, (Object) animatorSet, (byte) 15));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && hoa.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        n0();
        w64 w64Var = this.c;
        if (w64Var != null) {
            t28 t28Var = (t28) w64Var.a;
            if (t28Var.b.remove(w64Var)) {
                t28Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        n89 n89Var = this.G;
        if (n89Var != null) {
            n89Var.g();
            this.G = null;
        }
        a99 a99Var = this.e;
        if (a99Var != null) {
            a99Var.l();
            this.e = null;
        }
        k99 k99Var = this.d;
        if (k99Var != null) {
            k99Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        n89 n89Var = this.G;
        if (n89Var != null) {
            n89Var.g();
            n89 n89Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(n89Var2);
            }
            if (this.G == n89Var2) {
                this.G = null;
            }
            k99 k99Var = this.d;
            if (k99Var != null) {
                k99Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || Build.VERSION.SDK_INT < 29 || this.s0 == null) {
            return;
        }
        parentActivity.getWindow().setNavigationBarContrastEnforced(this.s0.booleanValue());
        this.s0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 4) {
            boolean z = iArr.length > 0 && iArr[0] == 0;
            if (this.F && z) {
                this.F = false;
                i0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            g0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = bm.V2(ii6.M0(2131746145, null));
        alertDialog$Builder.j(ii6.M0(2131746942, null), new o89(this));
        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
        int i2 = eyb.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eyb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a0();
        if (getParentActivity() != null) {
            bm.k3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            k99 k99Var = this.d;
            if (k99Var != null) {
                k99Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = w79.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && hoa.o() == 2) {
            j = Math.max(0L, Math.round(nsd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        r89 r89Var = this.I;
        frameLayout.removeCallbacks(r89Var);
        this.f.postDelayed(r89Var, j + 680);
    }
}
