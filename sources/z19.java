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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class z19 extends e {
    public boolean E;
    public boolean F;
    public q19 G;
    public boolean H;
    public final u19 I;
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
    public f19 a0;
    public long b;
    public int b0;
    public ui4 c;
    public int c0;
    public n29 d;
    public int d0;
    public d29 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public x19 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final ap9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public wy3 y;

    public z19(Bundle bundle) {
        super(bundle);
        this.I = new u19(this, (byte) 0);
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
        this.p0 = new ap9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void Y(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Y(viewGroup.getChildAt(i));
            }
        }
    }

    public static void b0(e eVar) {
        na1.h0(eVar.getParentActivity(), 1, new dd(eVar.getCurrentAccount(), (Object) eVar, (byte) 14));
    }

    public static LinearGradient h0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = mqb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void X() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            gl.i3(parentActivity, false);
            gl.o3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void Z(AnimatorSet animatorSet) {
        k0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = ep7.f(i).p(null, -1, z);
        this.Y = ep7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void a0() {
        n29 n29Var;
        if (this.h == null || (n29Var = this.d) == null || n29Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - gl.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        vy4 vy4Var = new vy4(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!vy4Var.n2) {
            vy4Var.n2 = true;
            i1b i1bVar = vy4Var.p2;
            if (i1bVar != null && (i1bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) vy4Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(vy4Var.p2);
                viewGroup.removeView(vy4Var.p2);
                i1b i1bVar2 = new i1b(vy4Var.getContext(), ep7.Y3, 2);
                vy4Var.p2 = i1bVar2;
                viewGroup.addView(i1bVar2, indexOfChild, que.c(-1.0f, -1));
            }
            s76 s76Var = vy4Var.q2;
            if (s76Var != null) {
                String M0 = sc6.M0(2131750239, null);
                c21 c21Var = vy4Var.e2;
                c21Var.setText(M0);
                c21Var.setBreakStrategy(2);
                s76Var.setVisibility(8);
            }
            vy4Var.T1.O(false);
        }
        vy4Var.show();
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
        q19 q19Var = this.G;
        if (q19Var != null) {
            q19Var.g();
            this.G = null;
        }
        d29 d29Var = this.e;
        if (d29Var != null) {
            d29Var.l();
            this.e = null;
        }
        super.clearViews();
        n29 n29Var = this.d;
        if (n29Var != null) {
            n29Var.O0();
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

    /* JADX WARN: Code restructure failed: missing block: B:137:0x01ab, code lost:
    
        if (r5 != 1) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01be  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        b29 b29Var;
        long j;
        char c;
        boolean startsWith;
        b29 b29Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        x09[] x09VarArr = x09.f;
        if (x09VarArr[i] == null) {
            x09VarArr[i] = new x09(i);
        }
        x09 x09Var = x09VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = x09Var.b;
        nd0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = x09Var.b;
        a88 a88Var = new a88((Object) this, (Object) x09Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 19);
        byte b = 6;
        byte b2 = 0;
        if (x09Var.d) {
            a88Var.run();
        } else {
            x09Var.e.add(a88Var);
            if (!x09Var.c) {
                x09Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = x09Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(x09Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new hc(b2), new jl8(x09Var, b));
            }
        }
        Activity parentActivity = getParentActivity();
        bw7 bw7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (bw7Var != null && this.c == null) {
            ui4 ui4Var = new ui4((Object) bw7Var, (byte) 18);
            bw7Var.b.add(ui4Var);
            bw7Var.a();
            this.c = ui4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        ce7 s1 = ce7.s1(i2);
        String k = b00.k(new StringBuilder("https://"), s1.N2, "/");
        long j4 = 0;
        if (j2 != 0 || j3 == 0) {
            if (j2 == pdc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j2));
            String p = X1 != null ? cec.p(X1) : null;
            if (p != null) {
                j = 0;
                b29Var = new b29(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (X1 != null && X1.phone != null) {
                    ArrayList v = uv2.r(i2).v(6);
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
                                    c = 1;
                                    break;
                                }
                            } else {
                                c = 0;
                                break;
                            }
                        }
                        c = 2;
                        if (c == 2) {
                            ArrayList v2 = uv2.r(i2).v(7);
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
                            String str2 = X1.phone;
                            if (!startsWith) {
                                str2 = b00.i("+", str2);
                            }
                            String str3 = str2;
                            j = 0;
                            b29Var = new b29(b00.i(k, str3), str3, false, false, true, j2, true);
                        }
                        if (c != 0) {
                        }
                        startsWith = X1.phone.startsWith("+");
                        String str22 = X1.phone;
                        if (!startsWith) {
                        }
                        String str32 = str22;
                        j = 0;
                        b29Var = new b29(b00.i(k, str32), str32, false, false, true, j2, true);
                    }
                    j4 = 0;
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.N4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = j4;
                b29Var = new b29(str4, X1 != null ? cec.r(X1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                b29Var = new b29(k, X1 != null ? cec.r(X1) : str, false, false, false, j2, false);
            }
            b29Var2 = b29Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j3));
            String K = fd2.K(M0, false);
            if (K != null) {
                b29Var2 = new b29(k.concat(K), K, true, false, false, -j3, fd2.w(1, M0));
                j = 0;
            } else {
                j = 0;
                b29Var2 = new b29(k, M0 != null ? M0.title : "", false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        n29 n29Var = new n29(context, this.currentAccount, b29Var2.a, b29Var2.b, b29Var2.c, new e44(this, (byte) 29));
        this.d = n29Var;
        this.f.addView(n29Var, que.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean P1 = gl.P1();
            n29 n29Var2 = this.d;
            if (P1) {
                n29Var2.setReveal(1.0f);
                n29Var2.T4 = false;
            } else {
                n29Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        d29 d29Var = this.e;
        if (d29Var != null) {
            d29Var.l();
        }
        int i5 = this.currentAccount;
        n29 n29Var3 = this.d;
        d29 d29Var2 = new d29(i5, n29Var3, b29Var2);
        this.e = d29Var2;
        boolean z2 = b29Var2.d;
        n29Var3.setTimerOnly(z2);
        n29Var3.setTemporaryLink(z2);
        LongSparseArray h = d29.h(i5);
        long j5 = b29Var2.f;
        c29 c29Var = (c29) h.get(j5);
        if (c29Var != null) {
            shareTheme = c29Var.a;
        } else {
            ce7 s12 = ce7.s1(i5);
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
            n29Var3.setInstantTheme(true);
            d29Var2.a(shareTheme);
            n29Var3.setInstantTheme(false);
        }
        boolean z3 = b29Var2.g;
        n29Var3.setThemeEditable(z3);
        if (z3) {
            n29Var3.setGiftsOwner(j5);
        }
        if (b29Var2.e) {
            ep7.f(i5).b(d29Var2, ep7.k0);
            if (z2) {
                ce7 s13 = ce7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.N4;
                d29Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    d29Var2.m();
                } else {
                    n29Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            d29Var2.r();
            d29Var2.g();
            d29Var2.p();
        } else {
            n29Var3.setFeeStars(j);
            d29Var2.g();
        }
        return this.f;
    }

    public final void d0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - gl.M(20.0f), (this.f.getHeight() / 2.0f) - gl.M(20.0f), (this.f.getWidth() / 2.0f) + gl.M(20.0f), (this.f.getHeight() / 2.0f) + gl.M(20.0f));
        }
        this.d.setScanHidden(true);
        q19 q19Var = new q19(getParentActivity(), rectF, rectF2, new us8((Object) this, (byte) 2));
        this.G = q19Var;
        q19Var.setButtonLabel(sc6.M0(2131746189, null));
        q19 q19Var2 = this.G;
        q19Var2.setOnGallery(new v19(this, q19Var2, (byte) 1));
        this.f.addView(this.G, que.c(-1.0f, -1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(float f, float f2, boolean z) {
        x19 x19Var = this.h;
        if (!z) {
            if (x19Var != null && x19Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            wy3 wy3Var = this.y;
            if (wy3Var == null || wy3Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (x19Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            x19 x19Var2 = new x19(this, getParentActivity(), this.currentAccount, new w19(this));
            this.h = x19Var2;
            x19Var2.setOutlineProvider(new y19(this, (byte) 0));
            this.h.setClipToOutline(true);
            wy3 wy3Var2 = new wy3(getParentActivity(), new ui4((Object) this, (byte) 26));
            this.y = wy3Var2;
            wy3Var2.b = this.h;
            this.d.setOnPicksChanged(new u19(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, que.e(-1, -1, 48));
            a0();
            this.f.post(new u19(this, (byte) 2));
        }
        a0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, que.e(-1, -1, 48));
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
        l29 l29Var = this.d.n;
        int i4 = t0 ^ (l29Var != null ? l29Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        x19 x19Var3 = this.h;
        n29 n29Var = this.d;
        l29 l29Var2 = n29Var.n;
        int i5 = l29Var2 != null ? l29Var2.b : -16777216;
        if (i5 != n29Var.c2) {
            n29Var.c2 = i5;
            n29Var.d2 = (en2.f(0.13f, -1, n29.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        x19Var3.setHeaderColor(n29Var.d2);
        if (this.h.getVisibility() != 0) {
            x19 x19Var4 = this.h;
            if (x19Var4.K) {
                x19Var4.K = false;
                x19Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        j0();
    }

    public final void f0() {
        n29 n29Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (n29Var = this.d) == null || n29Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.c(new v19(this, T0, (byte) 0));
            }
        }
    }

    public final void g0(String str) {
        n29 n29Var;
        if (getParentActivity() == null || (n29Var = this.d) == null || n29Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? gl.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, sc6.M0(2131748916, null)));
        } catch (ActivityNotFoundException e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void i0(Canvas canvas, View view, float f, float f2, float f3) {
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
        n29 n29Var = this.d;
        int[] iArr2 = this.l0;
        n29Var.getLocationOnScreen(iArr2);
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
        n29 n29Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = n29Var2.A1;
        paint.setColor(n29Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        l29 l29Var = this.d.n;
        paint2.setColor(l29Var != null ? l29Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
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

    public final void j0() {
        x19 x19Var;
        if (this.r0 || (x19Var = this.h) == null) {
            return;
        }
        j19 tabs = x19Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(gl.M(20.0f));
        float[] fArr = bkd.a[0];
        int ceil = (int) Math.ceil(gl.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new ka8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new r19(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new y19(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = gl.M(10.0f);
            int M2 = gl.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        f19 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new s19(this, grid, tabs);
        grid.f3 = new ez2(this, grid, (byte) 2);
        wy3 wy3Var = this.y;
        byte b = 9;
        if (wy3Var.U != grid) {
            wy3Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new cp2(wy3Var, b));
        }
        int M3 = gl.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, gl.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        l0();
        grid.setClipToPadding(false);
        grid.j(new dj1(this, tabs, b));
        tabs.bringToFront();
    }

    public final void k0() {
        if (this.X >= 0) {
            ep7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            ep7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void l0() {
        n29 n29Var;
        f19 f19Var = this.a0;
        if (f19Var == null || (n29Var = this.d) == null) {
            return;
        }
        int M = gl.M(n29Var.J.isEmpty() ? 12.0f : 73.0f);
        if (f19Var.getPaddingBottom() != M) {
            f19Var.setPadding(f19Var.getPaddingLeft(), f19Var.getPaddingTop(), f19Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        q19 q19Var = this.G;
        if (q19Var != null) {
            if (z) {
                q19Var.e();
            }
            return false;
        }
        n29 n29Var = this.d;
        if (n29Var != null) {
            float f = n29Var.l1;
            if (f > 0.5f || n29Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        n29Var.m1 = 0.0f;
                    } else if (n29Var.g1 > 0.5f) {
                        n29Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || gl.P1()) {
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
        ofFloat.addUpdateListener(new i08(this, (byte) 24));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new qw((Object) this, z, (Object) runnable, (byte) 9));
        gl.d3(new wp8(this, animatorSet, (byte) 29));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && kha.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        k0();
        ui4 ui4Var = this.c;
        if (ui4Var != null) {
            bw7 bw7Var = (bw7) ui4Var.b;
            if (bw7Var.b.remove(ui4Var)) {
                bw7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        q19 q19Var = this.G;
        if (q19Var != null) {
            q19Var.g();
            this.G = null;
        }
        d29 d29Var = this.e;
        if (d29Var != null) {
            d29Var.l();
            this.e = null;
        }
        n29 n29Var = this.d;
        if (n29Var != null) {
            n29Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        q19 q19Var = this.G;
        if (q19Var != null) {
            q19Var.g();
            q19 q19Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(q19Var2);
            }
            if (this.G == q19Var2) {
                this.G = null;
            }
            n29 n29Var = this.d;
            if (n29Var != null) {
                n29Var.setScanHidden(false);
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
                f0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            d0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(sc6.M0(2131746222, null));
        alertDialog$Builder.j(sc6.M0(2131747019, null), new r19(this));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        int i2 = pqb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, pqb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        X();
        if (getParentActivity() != null) {
            gl.i3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            n29 n29Var = this.d;
            if (n29Var != null) {
                n29Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = z09.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && kha.o() == 2) {
            j = Math.max(0L, Math.round(bkd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        u19 u19Var = this.I;
        frameLayout.removeCallbacks(u19Var);
        this.f.postDelayed(u19Var, j + 680);
    }
}
