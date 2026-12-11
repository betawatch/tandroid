// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class zyb extends e implements ss3, nu7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public qyb B1;
    public yl5 C0;
    public qyb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public dd0 E0;
    public Bitmap E1;
    public final int F;
    public yxb F0;
    public boolean F1;
    public final int G;
    public yxb G0;
    public boolean G1;
    public final int H;
    public ImageView H0;
    public boolean H1;
    public final int I;
    public ImageView I0;
    public String I1;
    public final boolean J;
    public AnimatorSet J0;
    public int J1;
    public final long K;
    public AnimatorSet K0;
    public yyb K1;
    public final long L;
    public z3d[] L0;
    public long L1;
    public final long M;
    public z3d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public z99 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public zwb R0;
    public ValueAnimator R1;
    public w95 S;
    public xyb S0;
    public sp0 S1;
    public final wvb T;
    public pa6 T0;
    public xxb T1;
    public final wvb U;
    public yk5 U0;
    public final ry4 U1;
    public final wvb V;
    public k01 V0;
    public boolean V1;
    public final wvb W;
    public ArrayList W0;
    public boolean W1;
    public p X;
    public final HashMap X0;
    public TL_stories.TL_premium_boostsStatus X1;
    public int Y;
    public TLRPC.TL_wallPaper Y0;
    public float Y1;
    public int Z;
    public TLRPC.TL_wallPaper Z0;
    public float Z1;
    public final ayb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public k91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public d72 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final iwb g0;
    public int g1;
    public TextView g2;
    public TextView h;
    public final boolean h0;
    public int h1;
    public WeakReference h2;
    public final boolean i0;
    public int i1;
    public BitmapDrawable i2;
    public final boolean j0;
    public int j1;
    public pi1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public mqc l0;
    public int l1;
    public ValueAnimator l2;
    public y2b m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public ye9 p0;
    public float p1;
    public t82 q0;
    public float q1;
    public Drawable r;
    public gt4 r0;
    public ryb r1;
    public int s;
    public ca7 s0;
    public wo2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final hwb w;
    public vxb w0;
    public cf0 w1;
    public boolean x;
    public vyb x0;
    public m4d x1;
    public final int y;
    public final pyb[] y0;
    public Bitmap y1;
    public pyb z0;
    public Bitmap z1;

    /* JADX WARN: Multi-variable type inference failed */
    public zyb(iwb iwbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        hwb i2;
        this.a = new ayb(this);
        this.d = true;
        this.n = 1;
        wvb wvbVar = new wvb(this, 0, false);
        this.T = wvbVar;
        wvb wvbVar2 = new wvb(this, 0, true);
        this.U = wvbVar2;
        wvb wvbVar3 = new wvb(this, 1, false);
        this.V = wvbVar3;
        wvb wvbVar4 = new wvb(this, 1, true);
        this.W = wvbVar4;
        this.Z = -1;
        this.a0 = new nxb(this, (byte) 0);
        this.y0 = new pyb[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new ry4(getParentActivity(), new tf8(this, (byte) 26));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = iwbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = iwbVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.E = i2.d;
                this.F = i2.e;
                this.G = i2.f;
                this.H = i2.g;
                this.I = i2.h;
                this.J = i2.i;
                this.K = i2.j;
                this.L = i2.k;
                this.M = i2.l;
                this.N = i2.m;
                this.O = i2.p;
                this.P = i2.o;
                this.Q = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = iwbVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.Y0 = i2.s;
            }
        }
        if (i2 != null) {
            this.G1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.n1 = i2.p;
            }
            jwb.M = jwb.C0();
            jwb.O = true;
            jwb.P = true;
            jwb.t(iwbVar, false, false);
        }
        ru7.e().k(ru7.z4, new Object[0]);
        wvbVar.v = true;
        wvbVar3.v = true;
        wvbVar2.v = true;
        wvbVar4.v = true;
    }

    @Override // ss3
    public final void C(boolean z) {
        p1();
    }

    @Override // ss3
    public final void O(String str) {
        p1();
    }

    public final void O0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        pyb pybVar = this.z0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(pybVar, (Property<pyb, Float>) View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, (Property<pyb, Float>) View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(pybVar, (Property<pyb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<pyb, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, (Property<pyb, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, (Property<pyb, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(r63.g);
        this.D0.addListener(new eyb(this, b));
        this.D0.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(boolean z) {
        long j;
        int i;
        boolean z2;
        boolean z3;
        File w;
        File file;
        Object obj;
        float f;
        boolean z4;
        TLRPC.TL_wallPaper tL_wallPaper;
        File file2;
        String str;
        int i2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        File w2;
        int i3;
        int i4;
        boolean z5;
        int i5;
        int i6;
        int i7;
        String str2;
        Object obj2;
        long j2;
        boolean z6;
        boolean z7;
        boolean z8;
        float f2;
        TLRPC.UserFull Y1;
        byte b = 2;
        if (this.L1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
                getMessagesController().G0().b(this.L1, this.X1, new qxb(this, b));
                return;
            } else if (this.X1 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new os8((e) this, 22, true));
            return;
        }
        iwb iwbVar = jwb.I;
        String h = iwbVar.h(null, this.H1);
        int i8 = 0;
        String h2 = this.H1 ? iwbVar.h(null, false) : h;
        File e = a4d.e(h);
        Object obj3 = this.D1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.z1;
            if (bitmap != null) {
                try {
                    a4d.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    try {
                        a4d.c(imageReceiver.n(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        lf4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.D1;
                    gf4.H(this.currentAccount);
                    try {
                        z2 = a4d.a(gf4.L(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof w4d) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    gf4.H(this.currentAccount);
                    j = 0;
                    try {
                        i4d.e(bo5.c(g4d.b(this.Y0)), new hgb(gf4.L(this.Y0.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        lf4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        dwb dwbVar = new dwb();
                        dwbVar.a = h2;
                        dwbVar.b = h;
                        dwbVar.c = str;
                        dwbVar.i = this.H1;
                        dwbVar.j = this.G1;
                        dwbVar.d = i8;
                        dwbVar.e = i4;
                        dwbVar.f = i3;
                        dwbVar.g = i5;
                        dwbVar.h = i2;
                        if (this.O1) {
                        }
                        dwbVar.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof w4d) {
                        }
                        j2 = this.L1;
                        dwbVar.n = j2;
                        if (j2 != j) {
                        }
                        dwbVar.o = z;
                        li7.s1(this.currentAccount).M4(file2, dwbVar, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = 0;
                }
            }
            z2 = true;
        } else {
            j = 0;
            if (obj3 instanceof x4d) {
                x4d x4dVar = (x4d) obj3;
                if (x4dVar.b != 0 || "t".equals(x4dVar.a)) {
                    i = 4;
                    z2 = true;
                    z3 = false;
                } else {
                    try {
                    } catch (Exception e5) {
                        e = e5;
                        i = 4;
                    }
                    try {
                        if (!this.c2 || this.Z1 == this.a2) {
                            i = 4;
                            File file3 = x4dVar.e;
                            file = file3 != null ? file3 : x4dVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.b2, this.E1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.Z1 / this.Y1) * (this.E1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.E1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
                            x4dVar.d = file4;
                            a4d.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = x4dVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = a4d.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                lf4.g(e, true);
                                z2 = false;
                                if (this.H1) {
                                }
                                obj = this.D1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                dwb dwbVar2 = new dwb();
                                dwbVar2.a = h2;
                                dwbVar2.b = h;
                                dwbVar2.c = str;
                                dwbVar2.i = this.H1;
                                dwbVar2.j = this.G1;
                                dwbVar2.d = i8;
                                dwbVar2.e = i4;
                                dwbVar2.f = i3;
                                dwbVar2.g = i5;
                                dwbVar2.h = i2;
                                if (this.O1) {
                                }
                                dwbVar2.k = this.n1;
                                obj2 = this.D1;
                                if (obj2 instanceof w4d) {
                                }
                                j2 = this.L1;
                                dwbVar2.n = j2;
                                if (j2 != j) {
                                }
                                dwbVar2.o = z;
                                li7.s1(this.currentAccount).M4(file2, dwbVar2, str == null && this.L1 == j, 0L);
                                if (z5) {
                                }
                                z7 = z6;
                                if (z7) {
                                }
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z3 = false;
                        lf4.g(e, true);
                        z2 = false;
                        if (this.H1) {
                        }
                        obj = this.D1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        dwb dwbVar22 = new dwb();
                        dwbVar22.a = h2;
                        dwbVar22.b = h;
                        dwbVar22.c = str;
                        dwbVar22.i = this.H1;
                        dwbVar22.j = this.G1;
                        dwbVar22.d = i8;
                        dwbVar22.e = i4;
                        dwbVar22.f = i3;
                        dwbVar22.g = i5;
                        dwbVar22.h = i2;
                        if (this.O1) {
                        }
                        dwbVar22.k = this.n1;
                        obj2 = this.D1;
                        if (obj2 instanceof w4d) {
                        }
                        j2 = this.L1;
                        dwbVar22.n = j2;
                        if (j2 != j) {
                        }
                        dwbVar22.o = z;
                        li7.s1(this.currentAccount).M4(file2, dwbVar22, str == null && this.L1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof zt6) {
                    zt6 zt6Var = (zt6) obj3;
                    TLRPC.Photo photo = zt6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x = gf4.x(photo.sizes, this.J1, true, null, false);
                        gf4.H(this.currentAccount);
                        w = gf4.L(x, null, true, true);
                    } else {
                        w = us5.w(zt6Var.C);
                    }
                    try {
                        z2 = a4d.a(w, e);
                    } catch (Exception e8) {
                        lf4.g(e8, true);
                        z2 = false;
                    }
                    z3 = false;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (this.H1) {
                try {
                    a4d.c(this.y1, Bitmap.CompressFormat.JPEG, a4d.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    lf4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.D1;
            int i9222 = 45;
            if (obj instanceof TLRPC.TL_wallPaper) {
                tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                z4 = z3;
                str = tL_wallPaper.slug;
                file2 = null;
                i3 = 0;
                f = 0.0f;
                i2 = 45;
                z5 = z2;
                i5 = 0;
                i4 = 0;
            } else if (obj instanceof w4d) {
                if ("d".equals(((w4d) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                    String str3 = tL_wallPaper5 != null ? tL_wallPaper5.slug : "c";
                    int i10 = this.b1;
                    f = 0.0f;
                    i4 = this.d1;
                    i6 = this.e1;
                    i7 = this.f1;
                    i9222 = this.j1;
                    i8 = i10;
                    str2 = str3;
                }
                int i11 = i9222;
                z5 = z2;
                i5 = i7;
                i2 = i11;
                String str4 = str2;
                i3 = i6;
                str = str4;
                z4 = z3;
                tL_wallPaper = null;
                file2 = null;
            } else {
                f = 0.0f;
                if (obj instanceof x4d) {
                    x4d x4dVar2 = (x4d) obj;
                    String str5 = x4dVar2.a;
                    z4 = z3;
                    file2 = x4dVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof zt6) {
                        zt6 zt6Var2 = (zt6) obj;
                        TLRPC.Photo photo2 = zt6Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize x2 = gf4.x(photo2.sizes, this.J1, true, null, false);
                            gf4.H(this.currentAccount);
                            w2 = gf4.L(x2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = us5.w(zt6Var2.C);
                        }
                        z4 = z3;
                        file2 = w2;
                        str = "";
                        tL_wallPaper = tL_wallPaper2;
                    } else {
                        z4 = z3;
                        tL_wallPaper = null;
                        file2 = null;
                        str = "d";
                    }
                    i2 = 45;
                }
                i3 = 0;
                i8 = 0;
                i4 = 0;
                z5 = z2;
                i5 = 0;
            }
            dwb dwbVar222 = new dwb();
            dwbVar222.a = h2;
            dwbVar222.b = h;
            dwbVar222.c = str;
            dwbVar222.i = this.H1;
            dwbVar222.j = this.G1;
            dwbVar222.d = i8;
            dwbVar222.e = i4;
            dwbVar222.f = i3;
            dwbVar222.g = i5;
            dwbVar222.h = i2;
            if (this.O1) {
                float f3 = this.p1;
                if (f3 >= f) {
                    dwbVar222.k = f3;
                    obj2 = this.D1;
                    if (obj2 instanceof w4d) {
                        w4d w4dVar = (w4d) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = w4dVar.h;
                        if (f4 < f && !jwb.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (w4dVar.k != null && w4dVar.b == i8 && w4dVar.c == i4 && w4dVar.d == i3 && w4dVar.e == i5 && TextUtils.equals(w4dVar.a, str6) && w4dVar.f == i2 && (this.Y0 == null || Math.abs(f4 - this.n1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = w4dVar.k;
                            dwbVar222.l = wallPaper.id;
                            dwbVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.L1;
                    dwbVar222.n = j2;
                    if (j2 != j && (Y1 = getMessagesController().Y1(this.L1)) != null) {
                        dwbVar222.t = Y1.wallpaper;
                    }
                    dwbVar222.o = z;
                    li7.s1(this.currentAccount).M4(file2, dwbVar222, str == null && this.L1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.L1 != j) {
                            if (file2 == null || getMessagesController().M2 != dwbVar222) {
                                z8 = false;
                                yg2.e(this.currentAccount).s(this.L1, null, dwbVar222, this.s0, new uc((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (dwbVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = dwbVar222.i;
                                tL_wallPaperSettings.motion = dwbVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.z0.getMeasuredWidth(), 50.0f / this.z0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.z0.getMeasuredHeight();
                                int measuredWidth = this.z0.getMeasuredWidth();
                                pyb pybVar = this.z0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(pybVar.getMeasuredHeight() - this.z0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(pybVar.getMeasuredWidth() - this.z0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.p1;
                                this.p1 = f2;
                                this.z0.draw(canvas2);
                                this.p1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                ifa.B(this.currentAccount);
                                tL_messageService.random_id = ifa.D();
                                tL_messageService.dialog_id = this.L1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
                                if (ve2.T(M0)) {
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_messageService.from_id = tL_peerChannel;
                                    tL_peerChannel.channel_id = M0.id;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_messageService.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = M0.id;
                                } else {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_messageService.from_id = tL_peerUser;
                                    tL_peerUser.user_id = getUserConfig().e();
                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                    tL_messageService.peer_id = tL_peerUser2;
                                    tL_peerUser2.user_id = this.L1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new ca7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                li7.s1(this.currentAccount).A5(0, this.L1, arrayList);
                                if (this.L1 >= j) {
                                    TLRPC.UserFull Y12 = getMessagesController().Y1(this.L1);
                                    if (Y12 != null) {
                                        Y12.wallpaper = tL_wallPaper;
                                        ru7.f(this.currentAccount).k(ru7.G0, Long.valueOf(this.L1), Y12);
                                    }
                                } else {
                                    TLRPC.ChatFull N0 = getMessagesController().N0(-this.L1);
                                    if (N0 != null) {
                                        N0.wallpaper = tL_wallPaper;
                                        ru7 f6 = ru7.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = N0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(ru7.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.f2 = true;
                            yyb yybVar = this.K1;
                            if (yybVar != null) {
                                yybVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                yyb yybVar2 = this.K1;
                                if (yybVar2 != null) {
                                    yybVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        jwb.b0 = getThemedColor(jwb.cd);
                        jwb.I.v("t".equals(dwbVar222.c) ? null : dwbVar222);
                        z6 = true;
                        jwb.u1(true);
                        if (!z4) {
                            us5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            dwbVar222.k = this.n1;
            obj2 = this.D1;
            if (obj2 instanceof w4d) {
            }
            j2 = this.L1;
            dwbVar222.n = j2;
            if (j2 != j) {
                dwbVar222.t = Y1.wallpaper;
            }
            dwbVar222.o = z;
            li7.s1(this.currentAccount).M4(file2, dwbVar222, str == null && this.L1 == j, 0L);
            if (z5) {
            }
            z7 = z6;
            if (z7) {
            }
        }
        z3 = false;
        i = 4;
        if (this.H1) {
        }
        obj = this.D1;
        int i92222 = 45;
        if (obj instanceof TLRPC.TL_wallPaper) {
        }
        dwb dwbVar2222 = new dwb();
        dwbVar2222.a = h2;
        dwbVar2222.b = h;
        dwbVar2222.c = str;
        dwbVar2222.i = this.H1;
        dwbVar2222.j = this.G1;
        dwbVar2222.d = i8;
        dwbVar2222.e = i4;
        dwbVar2222.f = i3;
        dwbVar2222.g = i5;
        dwbVar2222.h = i2;
        if (this.O1) {
        }
        dwbVar2222.k = this.n1;
        obj2 = this.D1;
        if (obj2 instanceof w4d) {
        }
        j2 = this.L1;
        dwbVar2222.n = j2;
        if (j2 != j) {
        }
        dwbVar2222.o = z;
        li7.s1(this.currentAccount).M4(file2, dwbVar2222, str == null && this.L1 == j, 0L);
        if (z5) {
        }
        z7 = z6;
        if (z7) {
        }
    }

    public final void Q0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (z) {
                return;
            }
            finishFragment();
            return;
        }
        jwb.o();
        ru7.e().n(this, ru7.E4);
        hwb hwbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                hwbVar.c = this.y;
                hwbVar.d = this.E;
                hwbVar.e = this.F;
                hwbVar.f = this.G;
                hwbVar.g = this.H;
                hwbVar.h = this.I;
                hwbVar.i = this.J;
                hwbVar.j = this.K;
                hwbVar.k = this.L;
                hwbVar.l = this.M;
                hwbVar.m = this.N;
                hwbVar.n = this.Q;
                hwbVar.o = this.P;
                hwbVar.p = this.O;
            }
            jwb.z1(this.g0, false, true, false, false, false);
        } else {
            if (hwbVar != null) {
                jwb.z1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.j0) {
                iwb iwbVar = this.g0;
                if (iwbVar.b != null && jwb.H.get(iwbVar.k()) == null) {
                    new File(iwbVar.b).delete();
                }
            }
        }
        if (z) {
            return;
        }
        finishFragment();
    }

    public final BitmapDrawable R0(Drawable drawable) {
        WeakReference weakReference = this.h2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.i2;
        }
        WeakReference weakReference2 = this.h2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.h2 = null;
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            this.i2 = null;
            return null;
        }
        this.h2 = new WeakReference(drawable);
        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, 24);
        ColorFilter colorFilter = drawable.getColorFilter();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.3f);
        am.o2(colorMatrix, 0.94f);
        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        drawable.draw(new Canvas(createBitmap));
        drawable.setColorFilter(colorFilter);
        Utilities.blurBitmap(createBitmap, 3);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
        this.i2 = bitmapDrawable;
        bitmapDrawable.setFilterBitmap(true);
        return this.i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r0.p == r6.n1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S0(boolean z) {
        if (this.b == 1) {
            hwb hwbVar = this.w;
            if (hwbVar.c == this.y && hwbVar.d == this.E && hwbVar.e == this.F && hwbVar.f == this.G && hwbVar.g == this.H && hwbVar.h == this.I && hwbVar.i == this.J && hwbVar.j == this.K && hwbVar.k == this.L && hwbVar.l == this.M && hwbVar.m == this.N && Math.abs(hwbVar.p - this.O) <= 0.001f && hwbVar.n == this.Q) {
                String str = hwbVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.Y0 != null) {
                        if (hwbVar.q == this.G1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131745600, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131745601, null);
            alertDialog$Builder.j(jh6.M0(2131745602, null), new pxb(this, (byte) 3));
            alertDialog$Builder.g(jh6.M0(2131747238, null), new pxb(this, (byte) 4));
            showDialog(ceVar);
            return false;
        }
        return true;
    }

    public final void T0() {
        int themedColor;
        d72 d72Var = this.e;
        int i = 0;
        if (d72Var != null) {
            d72Var.I(getThemedColor(jwb.G8));
            this.e.O(getThemedColor(jwb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(jwb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
        if (this.r1 != null) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var == null || iq5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(jwb.h5));
            } else {
                this.parentLayout.getBottomSheet().G(getThemedColor(jwb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                z3d[] z3dVarArr = this.L0;
                if (i2 >= z3dVarArr.length) {
                    break;
                }
                z3d z3dVar = z3dVarArr[i2];
                if (z3dVar != null) {
                    z3dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                z3d[] z3dVarArr2 = this.M0;
                if (i >= z3dVarArr2.length) {
                    break;
                }
                z3d z3dVar2 = z3dVarArr2[i];
                if (z3dVar2 != null) {
                    z3dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            hxb.X(textView, jwb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        gt4 gt4Var = this.r0;
        if (gt4Var != null) {
            gt4Var.updateColors();
        }
    }

    public final int U0() {
        return ve2.U(this.currentAccount, -this.L1) ? getMessagesController().n4.q2.f() : getMessagesController().n4.i2.f();
    }

    public final ArrayList V0() {
        b20 b20Var = new b20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D8));
        arrayList.add(new jxb(this.u0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.G8));
        arrayList.add(new jxb(this.u0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.E8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new jxb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.L6));
                arrayList.add(new jxb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
                arrayList.add(new jxb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
            }
            arrayList.add(new jxb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.I5));
            if (t7Var != null) {
                b20 b20Var2 = new b20(pVar, (byte) 5);
                arrayList.add(new jxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, jwb.G6));
                arrayList.add(new jxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, jwb.E8));
                arrayList.add(new jxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, jwb.F8));
                arrayList.add(new jxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, jwb.G8));
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.Q0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.P0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.O0.length; i5++) {
            }
            wvb wvbVar = this.T;
            wvb wvbVar2 = this.V;
            arrayList.add(new jxb(this.w0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{wvbVar, wvbVar2}, (ixb) null, jwb.ub));
            arrayList.add(new jxb(this.w0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{wvbVar, wvbVar2}, (ixb) null, jwb.vb));
            arrayList.add(new jxb(this.w0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{wvbVar, wvbVar2}, (ixb) null, jwb.wb));
            arrayList.add(new jxb(this.w0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
            arrayList.add(new jxb(this.w0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((jxb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001a, code lost:
    
        if (r4 != r2.j) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002c, code lost:
    
        r4 = r13.L;
        r9 = r13.N;
        r11 = r13.M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0034, code lost:
    
        if (r4 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0038, code lost:
    
        if (r11 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003c, code lost:
    
        if (r9 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003e, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x003f, code lost:
    
        if (r4 >= 3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0041, code lost:
    
        if (r4 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0043, code lost:
    
        r5 = jwb.D0(jwb.Fe);
        r8 = r2.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x005f, code lost:
    
        r10 = (int) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0060, code lost:
    
        if (r10 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0064, code lost:
    
        if (r8 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0066, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0068, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0069, code lost:
    
        if (r10 != r5) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x004c, code lost:
    
        if (r4 != 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x004e, code lost:
    
        r5 = jwb.D0(jwb.Ge);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = jwb.D0(jwb.He);
        r8 = r2.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0084, code lost:
    
        if (r2.n != r13.Q) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0072, code lost:
    
        if (r4 != r2.k) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0078, code lost:
    
        if (r11 != r2.l) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x007e, code lost:
    
        if (r9 != r2.m) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x002a, code lost:
    
        if (r5 == r4) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W0(int i) {
        if (!this.i0) {
            hwb hwbVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.K;
                if (j == 0) {
                    int D0 = jwb.D0(jwb.Ee);
                    int i2 = (int) hwbVar.j;
                    if (i2 == 0) {
                        i2 = D0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == hwbVar.d) {
                    int i3 = hwbVar.e;
                    int i4 = this.F;
                    if (i4 == 0 ? i3 == 0 || i3 == hwbVar.c : i4 == i3) {
                        int i5 = hwbVar.f;
                        int i6 = this.G;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = hwbVar.g;
                            int i8 = this.H;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = hwbVar.h;
                                int i10 = this.I;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.J == hwbVar.i) {
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean X0() {
        iq5 iq5Var = this.parentLayout;
        return (iq5Var == null || iq5Var.getBottomSheet() == null) ? false : true;
    }

    public final void Y0() {
        sp0 sp0Var = this.S1;
        if (sp0Var != null) {
            sp0Var.invalidate();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.A0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.B0.getChildAt(i2).invalidate();
            }
        }
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                z3d[] z3dVarArr = this.L0;
                if (i3 >= z3dVarArr.length) {
                    break;
                }
                z3d z3dVar = z3dVarArr[i3];
                if (z3dVar != null) {
                    z3dVar.setDimAmount(this.O1 ? this.p1 * this.q1 : 0.0f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof mm1) {
                    j1((mm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof mm1) {
                    j1((mm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        qyb qybVar = this.B1;
        if (qybVar != null) {
            qybVar.invalidate();
        }
        qyb qybVar2 = this.C1;
        if (qybVar2 != null) {
            qybVar2.invalidate();
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
    }

    public final void Z0(fi1 fi1Var) {
        if (getParentActivity() == null) {
            return;
        }
        da6 da6Var = new da6(23, this.currentAccount, this.a, getParentActivity(), this);
        da6Var.m1(fi1Var);
        da6Var.l1(this.X1, true);
        da6Var.n1(this.L1);
        if (!X0()) {
            da6Var.H2 = new nxb(this, (byte) 1);
        }
        showDialog(da6Var);
    }

    public final void a1() {
        iwb iwbVar = jwb.M;
        if (iwbVar == null) {
            return;
        }
        int i = iwbVar.a0;
        hwb i2 = i >= 0 ? (hwb) iwbVar.b0.get(i) : iwbVar.i(false);
        if (this.w != null) {
            c1();
            jwb.z1(this.g0, true, false, false, false, false);
            if (jwb.M != null) {
                jwb.O = false;
                jwb.P = false;
                jwb.M = null;
            }
            jwb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.g0.b);
            iwb iwbVar2 = this.g0;
            jwb.u(file, iwbVar2.a, iwbVar2.G, false);
            li7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ru7.e().k(ru7.u4, iwbVar, i2, Boolean.valueOf(this.j0));
        }
        jwb.M1(eVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.i5));
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.ec));
        hashSet.add(Integer.valueOf(jwb.fe));
        hashSet.add(Integer.valueOf(jwb.jc));
        hashSet.add(Integer.valueOf(jwb.ee));
        hashSet.add(Integer.valueOf(jwb.Wb));
        hashSet.add(Integer.valueOf(jwb.Rd));
        hashSet.add(Integer.valueOf(jwb.Ub));
        hashSet.add(Integer.valueOf(jwb.Pd));
        hashSet.add(Integer.valueOf(jwb.Rb));
        hashSet.add(Integer.valueOf(jwb.Ld));
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.Wc));
        hashSet.add(Integer.valueOf(jwb.Vc));
        hashSet.add(Integer.valueOf(jwb.tb));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.ta));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.Kj));
        hashSet.add(Integer.valueOf(jwb.Ij));
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.Ke));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.B8));
    }

    public final /* synthetic */ void b1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        hwb hwbVar = this.w;
        byte b = 0;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.W0.clear();
            HashMap hashMap = this.X0;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (hwbVar != null && (str = hwbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            h1(false);
                            p1();
                        } else if (hwbVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                            if (tL_wallPaper3 != null) {
                                String str2 = tL_wallPaper3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(tL_wallPaper2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (tL_wallPaper = this.Y0) != null) {
                this.W0.add(0, tL_wallPaper);
            }
            xyb xybVar = this.S0;
            if (xybVar != null) {
                xybVar.f();
            }
            zk7.a0(this.currentAccount).r1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 != null || hwbVar == null || TextUtils.isEmpty(hwbVar.o)) {
            return;
        }
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = hwbVar.o;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new txb(this, b)), this.classGuid);
    }

    public final void c1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        hwb hwbVar = this.w;
        if (hwbVar == null || TextUtils.isEmpty(hwbVar.o) || (tL_wallPaper = this.Y0) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            gf4.H(this.currentAccount);
            i4d.e(bo5.c(hwbVar.o), new hgb(gf4.L(this.Y0.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fa9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e14  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x090f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x091b A[EDGE_INSN: B:248:0x091b->B:249:0x091b BREAK  A[LOOP:2: B:198:0x0830->B:225:0x090f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0da5  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0daf  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e11  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e51  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v18 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        iq5 iq5Var;
        final byte b;
        byte b2;
        int i;
        pyb[] pybVarArr;
        boolean z2;
        int i2;
        float f;
        int i3;
        iwb iwbVar;
        int i4;
        Object obj;
        int i5;
        byte b3;
        byte b4;
        int i6;
        final int i7;
        ayb aybVar;
        byte b5;
        byte b6;
        byte b7;
        final int i8;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        Rect rect;
        ?? r6;
        final byte b8;
        iq5 iq5Var2;
        int i9;
        this.T.p = getResourceProvider();
        this.U.p = getResourceProvider();
        this.V.p = getResourceProvider();
        this.W.p = getResourceProvider();
        byte b9 = 1;
        this.hasOwnBackground = true;
        ryb rybVar = this.r1;
        byte b10 = 0;
        boolean z3 = (rybVar == null || this.L1 == 0) ? false : true;
        this.N1 = z3;
        if (z3) {
            Object obj2 = this.D1;
            if (!(obj2 instanceof x4d)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.O1 = z;
            if (z) {
                this.q1 = rybVar.b() ? 1.0f : 0.0f;
            }
            iq5Var = this.parentLayout;
            if (iq5Var != null && ((ActionBarLayout) iq5Var).x()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.o0 = new FrameLayout(context);
            b = 3;
            if (this.O1 && uma.R < 3) {
                am.g3(new nxb(this, b), 2000L);
            }
            this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new lyb()).setSearchFieldHint(jh6.L0(2131745492));
            this.actionBar.setBackButtonDrawable(new o77());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(jh6.L0(2131743744));
            pgb pgbVar = new pgb(b, context, this);
            this.o0 = pgbVar;
            hxb.h(jwb.d6, getResourceProvider(), pgbVar);
            this.o0.addView(this.actionBar, b1f.c(-2.0f, -1));
            ye9 ye9Var = new ye9(context);
            this.p0 = ye9Var;
            ye9Var.setVerticalScrollBarEnabled(true);
            this.p0.setItemAnimator(null);
            this.p0.setLayoutAnimation(null);
            this.p0.setLayoutManager(new pa6(1, false));
            final byte b11 = 2;
            this.p0.setVerticalScrollbarPosition(!jh6.a0 ? 1 : 2);
            ye9 ye9Var2 = this.p0;
            b2 = this.b;
            ye9Var2.setPadding(0, 0, 0, am.M(b2 == 0 ? 12.0f : 0.0f));
            this.p0.setOnItemClickListener(new m5(b10));
            this.o0.addView(this.p0, b1f.e(-1, -1, 51));
            gt4 gt4Var = new gt4(context, this.resourceProvider);
            this.r0 = gt4Var;
            gt4Var.setImageResource(R.drawable.floating_pencil);
            this.o0.addView(this.r0, gt4.b());
            t82 t82Var = new t82(context);
            this.q0 = t82Var;
            this.p0.setAdapter(t82Var);
            this.v0 = new m7(b, context, this);
            this.x0 = new vyb(this, context);
            this.u0 = createActionBar(context);
            if (am.R1()) {
                this.u0.setOccupyStatusBar(false);
            }
            this.u0.setBackButtonDrawable(new oe0(false));
            this.u0.setActionBarMenuOnItemClick(new oyb(this));
            i = 0;
            while (true) {
                pybVarArr = this.y0;
                if (i < 2) {
                    break;
                }
                pybVarArr[i] = new pyb(this, (Activity) getContext());
                this.v0.addView(pybVarArr[i], b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            pyb pybVar = pybVarArr[0];
            this.z0 = pybVar;
            pybVar.setVisibility(0);
            pybVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.z0.getImageReceiver().h1 = new pxb(this, b10);
            }
            z2 = this.x0.e;
            byte b12 = 5;
            iwb iwbVar2 = this.g0;
            if (!z2) {
                this.u0.setTitle("Telegram Beta Chat");
                this.u0.setSubtitle(jh6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.L1;
                a aVar = this.u0;
                if (j != 0) {
                    aVar.setTitle(jh6.L0(2131742429));
                } else {
                    aVar.setTitle(jh6.L0(2131753727));
                }
                s6 x = this.u0.x();
                Object obj3 = this.D1;
                if ((obj3 instanceof x4d) && ((x4d) obj3).e != null) {
                    x.a(7, R.drawable.msg_header_draw);
                }
                if (this.L1 == 0) {
                    boolean z4 = o21.a;
                    Object obj4 = this.D1;
                    if (((obj4 instanceof w4d) && !"d".equals(((w4d) obj4).a)) || (this.D1 instanceof TLRPC.TL_wallPaper)) {
                        x.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.L1 != 0 && this.N1) {
                    z99 z99Var = new z99(R.raw.sun, am.M(28.0f), am.M(28.0f), true, null);
                    this.P1 = z99Var;
                    this.Q1 = x.c(6, z99Var);
                    this.P1.h = true;
                    ryb rybVar2 = this.r1;
                    if (rybVar2 == null || rybVar2.b()) {
                        this.P1.I(35);
                        this.P1.L(36);
                    } else {
                        this.P1.L(0);
                        this.P1.I(0);
                    }
                    this.P1.a0 = true;
                    int v0 = jwb.v0(jwb.J9);
                    this.P1.M(v0, "Sunny");
                    this.P1.M(v0, "Path 6");
                    this.P1.M(v0, "Path");
                    this.P1.M(v0, "Path 5");
                    this.P1.j();
                }
            } else if (b2 == 1) {
                s6 x2 = this.u0.x();
                this.f = x2.d(4, jh6.L0(2131745602));
                d72 d72Var = new d72(this, context, x2);
                this.e = d72Var;
                d72Var.setSubMenuOpenSide(1);
                this.e.g(2, jh6.L0(2131751975));
                this.e.g(1, jh6.L0(2131751974));
                this.e.g(3, jh6.L0(2131751973));
                d72 d72Var2 = this.e;
                d72Var2.S = false;
                d72Var2.setForceSmoothKeyboard(true);
                this.u0.addView(this.e, b1f.d(-2, -1.0f, 51, am.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: oxb
                    public final /* synthetic */ zyb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b13 = b11;
                        zyb zybVar = this.b;
                        switch (b13) {
                            case 0:
                                zybVar.Q0(false);
                                break;
                            case 1:
                                zybVar.a1();
                                break;
                            case 2:
                                zybVar.e.U(null, null);
                                break;
                            case 3:
                                zybVar.P0(false);
                                break;
                            default:
                                zybVar.P0(true);
                                break;
                        }
                    }
                });
                TextView textView = new TextView(context);
                this.h = textView;
                textView.setImportantForAccessibility(2);
                this.h.setGravity(3);
                this.h.setSingleLine(true);
                this.h.setLines(1);
                this.h.setMaxLines(1);
                this.h.setEllipsize(TextUtils.TruncateAt.END);
                TextView textView2 = this.h;
                int i10 = jwb.A8;
                hxb.X(textView2, i10, getResourceProvider());
                this.h.setTypeface(am.o());
                this.h.setText(jh6.L0(2131751974));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                hxb.x(this.h, mutate, i10, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(am.M(4.0f));
                this.h.setPadding(0, 0, am.M(10.0f), 0);
                this.e.addView(this.h, b1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = iwbVar2.G;
                String l = tL_theme != null ? tL_theme.title : iwbVar2.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.u0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = iwbVar2.G;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.u0.setSubtitle(jh6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.u0.setSubtitle(jh6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.w0 = new vxb(this, context);
            wxb wxbVar = new wxb(this);
            wxbVar.C = false;
            this.w0.setItemAnimator(wxbVar);
            this.w0.setVerticalScrollBarEnabled(true);
            this.w0.setOverScrollMode(2);
            vxb vxbVar = this.w0;
            if (b2 != 2) {
                vxbVar.setPadding(0, am.M(4.0f), 0, (am.M(72 + ((this.M1 || this.L1 <= 0) ? 0 : 58)) - 12) + (X0() ? am.n : 0));
            } else if (b2 == 1) {
                vxbVar.setPadding(0, am.M(4.0f), 0, am.M(16.0f));
            } else {
                vxbVar.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
            }
            this.w0.setClipToPadding(false);
            this.w0.setLayoutManager(new pa6(1, true));
            this.w0.setVerticalScrollbarPosition(!jh6.a0 ? 1 : 2);
            m7 m7Var = this.v0;
            vxb vxbVar2 = this.w0;
            if (b2 != 1) {
                m7Var.addView(vxbVar2, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.w0.setOnItemClickListener(new pxb(this, b9));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(vxbVar2, b1f.e(-1, -1, 51));
            }
            this.w0.setOnScrollListener(new y6b(this, b12));
            this.v0.addView(this.u0, b1f.c(-2.0f, i3));
            m4d m4dVar = new m4d(context);
            this.x1 = m4dVar;
            m4dVar.n = new pxb(this, b11);
            hwb hwbVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    dd0 dd0Var = new dd0(this, context, X0());
                    this.E0 = dd0Var;
                    dd0Var.setWillNotDraw(false);
                    i4 = 2;
                    this.E0.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f) + (X0() ? am.n : 0));
                    this.v0.addView(this.E0, b1f.e(-1, 0, 81));
                    qyb qybVar = new qyb(this, context);
                    this.B1 = qybVar;
                    n7f.b(qybVar, 0.033f, 1.2f);
                    n1(false);
                    this.B1.setOnClickListener(new View.OnClickListener(this) { // from class: oxb
                        public final /* synthetic */ zyb b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b13 = b;
                            zyb zybVar = this.b;
                            switch (b13) {
                                case 0:
                                    zybVar.Q0(false);
                                    break;
                                case 1:
                                    zybVar.a1();
                                    break;
                                case 2:
                                    zybVar.e.U(null, null);
                                    break;
                                case 3:
                                    zybVar.P0(false);
                                    break;
                                default:
                                    zybVar.P0(true);
                                    break;
                            }
                        }
                    });
                    iwbVar = iwbVar2;
                    if (this.L1 <= 0 || this.M1 || this.s0 != null) {
                        this.E0.addView(this.B1, b1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        qyb qybVar2 = new qyb(this, context);
                        this.C1 = qybVar2;
                        n7f.b(qybVar2, 0.033f, 1.2f);
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) jh6.Z(2131754196, rjc.r(X1)));
                        this.C1.c(spannableStringBuilder);
                        try {
                            qyb qybVar3 = this.C1;
                            qybVar3.c(ay3.l(qybVar3.a(), this.C1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b13 = 4;
                        this.C1.setOnClickListener(new View.OnClickListener(this) { // from class: oxb
                            public final /* synthetic */ zyb b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b132 = b13;
                                zyb zybVar = this.b;
                                switch (b132) {
                                    case 0:
                                        zybVar.Q0(false);
                                        break;
                                    case 1:
                                        zybVar.a1();
                                        break;
                                    case 2:
                                        zybVar.e.U(null, null);
                                        break;
                                    case 3:
                                        zybVar.P0(false);
                                        break;
                                    default:
                                        zybVar.P0(true);
                                        break;
                                }
                            }
                        });
                        this.E0.addView(this.B1, b1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.E0.addView(this.C1, b1f.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.O1) {
                        sp0 sp0Var = new sp0(this, (Activity) getContext());
                        this.S1 = sp0Var;
                        sp0Var.setPadding(am.M(f), am.M(f), am.M(f), am.M(f));
                        this.v0.addView(this.S1, b1f.e(ru7.y3, 76, 49));
                        xxb xxbVar = new xxb(getContext(), 3);
                        this.T1 = xxbVar;
                        xxbVar.c(this.p1);
                        this.T1.b();
                        xxb xxbVar2 = this.T1;
                        xxbVar2.h = new qxb(this, b10);
                        this.S1.addView(xxbVar2);
                        ryb rybVar3 = this.r1;
                        if (rybVar3 != null) {
                            this.T1.setVisibility(rybVar3.b() ? 0 : 8);
                            this.T1.setAlpha(this.r1.b() ? 1.0f : 0.0f);
                            this.T1.c(this.r1.b() ? this.p1 : 0.0f);
                        }
                    }
                } else {
                    iwbVar = iwbVar2;
                    i4 = 2;
                }
                Rect rect2 = new Rect();
                Drawable e2 = j10.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect2);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(jwb.d6);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                gp9.p(new TextPaint(1), am.M(14.0f));
                obj = this.D1;
                if (b2 != 1 || (obj instanceof w4d)) {
                    if ((obj instanceof w4d) || !"d".equals(((w4d) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.L0 = new z3d[i5];
                        if (i5 != 0) {
                            this.A0 = new FrameLayout(context);
                            if (b2 == 1 || (this.D1 instanceof w4d)) {
                                strArr[0] = jh6.L0(2131753731);
                                strArr[1] = jh6.L0(2131753728);
                                strArr[i4] = jh6.L0(2131753729);
                            } else {
                                strArr[0] = jh6.L0(2131753736);
                                strArr[1] = jh6.L0(2131753729);
                            }
                            i6 = 0;
                            int i11 = 0;
                            while (true) {
                                b3 = b9;
                                if (i11 >= i5) {
                                    break;
                                }
                                int ceil = (int) Math.ceil(r4.measureText(strArr[i11]));
                                iArr[i11] = ceil;
                                i6 = Math.max(i6, ceil);
                                i11++;
                                b9 = b3;
                                b2 = b2;
                            }
                            b4 = b2;
                            yxb yxbVar = new yxb(this, context, (byte) 0);
                            this.F0 = yxbVar;
                            yxbVar.setWillNotDraw(false);
                            this.F0.setVisibility(this.d1 != 0 ? 0 : 4);
                            this.F0.setScaleX(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setScaleY(this.d1 != 0 ? 1.0f : 0.1f);
                            this.F0.setAlpha(this.d1 != 0 ? 1.0f : 0.0f);
                            this.F0.setTag(this.d1 != 0 ? Integer.valueOf(b3) : null);
                            this.A0.addView(this.F0, b1f.e(48, 48, 17));
                            this.F0.setOnClickListener(new zxb(this, b10));
                            ImageView imageView = new ImageView(context);
                            this.H0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.H0.setImageResource(R.drawable.bg_rotate_large);
                            this.F0.addView(this.H0, b1f.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            b4 = b2;
                            i6 = 0;
                        }
                        i7 = 0;
                        while (true) {
                            aybVar = this.a;
                            if (i7 >= i5) {
                                break;
                            }
                            byte b14 = b4;
                            iwb iwbVar3 = iwbVar;
                            this.L0[i7] = new z3d(context, ((b14 == b3 || (this.D1 instanceof w4d)) && i7 == 0) ? false : true, this.z0, aybVar);
                            this.L0[i7].setBackgroundColor(this.b1);
                            z3d z3dVar = this.L0[i7];
                            String str = strArr[i7];
                            int i12 = iArr[i7];
                            z3dVar.f = str;
                            z3dVar.h = i12;
                            z3dVar.n = i6;
                            int i13 = 1;
                            if (b14 != 1) {
                                if (this.D1 instanceof w4d) {
                                    i13 = 1;
                                } else {
                                    z3dVar.a(i7 == 0 ? this.H1 : this.G1, false);
                                    int M = am.M(56.0f) + i6;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i5 != 3) {
                                        if (i7 == 0 || i7 == 2) {
                                            layoutParams.leftMargin = am.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = am.M(10.0f) + (M / 2);
                                        }
                                    } else if (i7 == 1) {
                                        layoutParams.leftMargin = am.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = am.M(10.0f) + (M / 2);
                                    }
                                    this.A0.addView(this.L0[i7], layoutParams);
                                    final z3d z3dVar2 = this.L0[i7];
                                    final byte b15 = 0;
                                    z3dVar2.setOnClickListener(new View.OnClickListener(this) { // from class: rxb
                                        public final /* synthetic */ zyb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = b15;
                                            z3d z3dVar3 = z3dVar2;
                                            int i14 = i7;
                                            zyb zybVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    byte b17 = zybVar.b;
                                                    FrameLayout[] frameLayoutArr = zybVar.N0;
                                                    if (zybVar.A0.getAlpha() == 1.0f && zybVar.t1 == null) {
                                                        if ((b17 != 1 && !(zybVar.D1 instanceof w4d)) || i14 != 2) {
                                                            if (i14 != 1 || (b17 != 1 && !(zybVar.D1 instanceof w4d))) {
                                                                if (!(zybVar.D1 instanceof w4d)) {
                                                                    if (b17 != 1) {
                                                                        z3dVar3.a(!z3dVar3.s, true);
                                                                        boolean z5 = z3dVar3.s;
                                                                        if (i14 != 0) {
                                                                            zybVar.G1 = z5;
                                                                            zybVar.x1.b(z5);
                                                                            zybVar.O0();
                                                                            break;
                                                                        } else {
                                                                            zybVar.H1 = z5;
                                                                            if (z5) {
                                                                                zybVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            zybVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (zybVar.L0[1].s) {
                                                                    zybVar.a1 = zybVar.Y0;
                                                                    zybVar.z0.setImageDrawable(null);
                                                                    zybVar.Y0 = null;
                                                                    zybVar.G1 = false;
                                                                    zybVar.p1();
                                                                    zybVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b17 == 1) {
                                                                            zybVar.l1(0, true, true);
                                                                        } else {
                                                                            zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    zybVar.f1(zybVar.a1 != null ? -1 : 0);
                                                                    if (b17 == 1) {
                                                                        zybVar.l1(1, true, true);
                                                                    } else {
                                                                        zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                zybVar.L0[1].a(zybVar.Y0 != null, true);
                                                                zybVar.t1();
                                                                zybVar.R0.m1();
                                                                zybVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            z3dVar3.a(!z3dVar3.s, true);
                                                            boolean z6 = z3dVar3.s;
                                                            zybVar.G1 = z6;
                                                            zybVar.x1.b(z6);
                                                            zybVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (zybVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                        z3dVar3.a(!z3dVar3.s, true);
                                                        zybVar.w.i = z3dVar3.s;
                                                        jwb.t1(true, true);
                                                        zybVar.w0.m1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i7 != 2) {
                                        this.L0[i7].setAlpha(0.0f);
                                        this.L0[i7].setVisibility(4);
                                    }
                                    i7++;
                                    b4 = b14;
                                    iwbVar = iwbVar3;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i7 == i13) {
                                z3dVar.a((this.Y0 == null && (hwbVar == null || TextUtils.isEmpty(hwbVar.o))) ? false : true, false);
                            } else if (i7 == i4) {
                                z3dVar.a(this.G1, false);
                            }
                            int M2 = am.M(56.0f) + i6;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i5 != 3) {
                            }
                            this.A0.addView(this.L0[i7], layoutParams2);
                            final z3d z3dVar22 = this.L0[i7];
                            final byte b152 = 0;
                            z3dVar22.setOnClickListener(new View.OnClickListener(this) { // from class: rxb
                                public final /* synthetic */ zyb b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b16 = b152;
                                    z3d z3dVar3 = z3dVar22;
                                    int i14 = i7;
                                    zyb zybVar = this.b;
                                    switch (b16) {
                                        case 0:
                                            byte b17 = zybVar.b;
                                            FrameLayout[] frameLayoutArr = zybVar.N0;
                                            if (zybVar.A0.getAlpha() == 1.0f && zybVar.t1 == null) {
                                                if ((b17 != 1 && !(zybVar.D1 instanceof w4d)) || i14 != 2) {
                                                    if (i14 != 1 || (b17 != 1 && !(zybVar.D1 instanceof w4d))) {
                                                        if (!(zybVar.D1 instanceof w4d)) {
                                                            if (b17 != 1) {
                                                                z3dVar3.a(!z3dVar3.s, true);
                                                                boolean z5 = z3dVar3.s;
                                                                if (i14 != 0) {
                                                                    zybVar.G1 = z5;
                                                                    zybVar.x1.b(z5);
                                                                    zybVar.O0();
                                                                    break;
                                                                } else {
                                                                    zybVar.H1 = z5;
                                                                    if (z5) {
                                                                        zybVar.z0.getImageReceiver().V0 = true;
                                                                    }
                                                                    zybVar.o1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (zybVar.L0[1].s) {
                                                            zybVar.a1 = zybVar.Y0;
                                                            zybVar.z0.setImageDrawable(null);
                                                            zybVar.Y0 = null;
                                                            zybVar.G1 = false;
                                                            zybVar.p1();
                                                            zybVar.O0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b17 == 1) {
                                                                    zybVar.l1(0, true, true);
                                                                } else {
                                                                    zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            zybVar.f1(zybVar.a1 != null ? -1 : 0);
                                                            if (b17 == 1) {
                                                                zybVar.l1(1, true, true);
                                                            } else {
                                                                zybVar.l1(i14, frameLayoutArr[i14].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        zybVar.L0[1].a(zybVar.Y0 != null, true);
                                                        zybVar.t1();
                                                        zybVar.R0.m1();
                                                        zybVar.r1();
                                                        break;
                                                    }
                                                } else {
                                                    z3dVar3.a(!z3dVar3.s, true);
                                                    boolean z6 = z3dVar3.s;
                                                    zybVar.G1 = z6;
                                                    zybVar.x1.b(z6);
                                                    zybVar.O0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (zybVar.B0.getAlpha() == 1.0f && i14 == 0) {
                                                z3dVar3.a(!z3dVar3.s, true);
                                                zybVar.w.i = z3dVar3.s;
                                                jwb.t1(true, true);
                                                zybVar.w0.m1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i7 != 2) {
                            }
                            i7++;
                            b4 = b14;
                            iwbVar = iwbVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        iwb iwbVar4 = iwbVar;
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                            int[] iArr2 = new int[2];
                            this.M0 = new z3d[2];
                            this.B0 = new FrameLayout(context);
                            String[] strArr2 = {jh6.L0(2131753738), jh6.L0(2131753731)};
                            int i14 = 0;
                            int i15 = 0;
                            for (int i16 = 2; i14 < i16; i16 = 2) {
                                int ceil2 = (int) Math.ceil(r4.measureText(strArr2[i14]));
                                iArr2[i14] = ceil2;
                                i15 = Math.max(i15, ceil2);
                                i14++;
                            }
                            if (hwbVar != null) {
                                yxb yxbVar2 = new yxb(this, context, (byte) 1);
                                this.G0 = yxbVar2;
                                yxbVar2.setWillNotDraw(false);
                                this.G0.setVisibility(hwbVar.f != 0 ? 0 : 4);
                                this.G0.setScaleX(hwbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setScaleY(hwbVar.f != 0 ? 1.0f : 0.1f);
                                this.G0.setAlpha(hwbVar.f != 0 ? 1.0f : 0.0f);
                                this.B0.addView(this.G0, b1f.e(48, 48, 17));
                                this.G0.setOnClickListener(new zxb(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.I0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.I0.setImageResource(R.drawable.bg_rotate_large);
                                this.G0.addView(this.I0, b1f.e(-2, -2, 17));
                                final int i17 = 0;
                                while (i17 < 2) {
                                    this.M0[i17] = new z3d(context, i17 == 0, this.z0, aybVar);
                                    z3d z3dVar3 = this.M0[i17];
                                    String str2 = strArr2[i17];
                                    int i18 = iArr2[i17];
                                    z3dVar3.f = str2;
                                    z3dVar3.h = i18;
                                    z3dVar3.n = i15;
                                    if (i17 == 0) {
                                        z3dVar3.a(hwbVar.i, false);
                                    }
                                    int M3 = am.M(56.0f) + i15;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i17 == 1) {
                                        layoutParams3.leftMargin = am.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = am.M(10.0f) + (M3 / 2);
                                    }
                                    this.B0.addView(this.M0[i17], layoutParams3);
                                    final z3d z3dVar4 = this.M0[i17];
                                    final byte b16 = 1;
                                    z3dVar4.setOnClickListener(new View.OnClickListener(this) { // from class: rxb
                                        public final /* synthetic */ zyb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b162 = b16;
                                            z3d z3dVar32 = z3dVar4;
                                            int i142 = i17;
                                            zyb zybVar = this.b;
                                            switch (b162) {
                                                case 0:
                                                    byte b17 = zybVar.b;
                                                    FrameLayout[] frameLayoutArr = zybVar.N0;
                                                    if (zybVar.A0.getAlpha() == 1.0f && zybVar.t1 == null) {
                                                        if ((b17 != 1 && !(zybVar.D1 instanceof w4d)) || i142 != 2) {
                                                            if (i142 != 1 || (b17 != 1 && !(zybVar.D1 instanceof w4d))) {
                                                                if (!(zybVar.D1 instanceof w4d)) {
                                                                    if (b17 != 1) {
                                                                        z3dVar32.a(!z3dVar32.s, true);
                                                                        boolean z5 = z3dVar32.s;
                                                                        if (i142 != 0) {
                                                                            zybVar.G1 = z5;
                                                                            zybVar.x1.b(z5);
                                                                            zybVar.O0();
                                                                            break;
                                                                        } else {
                                                                            zybVar.H1 = z5;
                                                                            if (z5) {
                                                                                zybVar.z0.getImageReceiver().V0 = true;
                                                                            }
                                                                            zybVar.o1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    zybVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (zybVar.L0[1].s) {
                                                                    zybVar.a1 = zybVar.Y0;
                                                                    zybVar.z0.setImageDrawable(null);
                                                                    zybVar.Y0 = null;
                                                                    zybVar.G1 = false;
                                                                    zybVar.p1();
                                                                    zybVar.O0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b17 == 1) {
                                                                            zybVar.l1(0, true, true);
                                                                        } else {
                                                                            zybVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    zybVar.f1(zybVar.a1 != null ? -1 : 0);
                                                                    if (b17 == 1) {
                                                                        zybVar.l1(1, true, true);
                                                                    } else {
                                                                        zybVar.l1(i142, frameLayoutArr[i142].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                zybVar.L0[1].a(zybVar.Y0 != null, true);
                                                                zybVar.t1();
                                                                zybVar.R0.m1();
                                                                zybVar.r1();
                                                                break;
                                                            }
                                                        } else {
                                                            z3dVar32.a(!z3dVar32.s, true);
                                                            boolean z6 = z3dVar32.s;
                                                            zybVar.G1 = z6;
                                                            zybVar.x1.b(z6);
                                                            zybVar.O0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (zybVar.B0.getAlpha() == 1.0f && i142 == 0) {
                                                        z3dVar32.a(!z3dVar32.s, true);
                                                        zybVar.w.i = z3dVar32.s;
                                                        jwb.t1(true, true);
                                                        zybVar.w0.m1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i17++;
                                }
                            }
                            b7 = 1;
                        } else {
                            b7 = b5;
                        }
                        if (b6 != b7 || (this.D1 instanceof w4d)) {
                            this.H1 = false;
                            i8 = 0;
                            while (i8 < 2) {
                                byb bybVar = new byb(this, context, i8, rect2);
                                ViewGroup[] viewGroupArr = this.N0;
                                viewGroupArr[i8] = bybVar;
                                if (i8 == 1 || b6 == 2) {
                                    bybVar.setVisibility(4);
                                }
                                viewGroupArr[i8].setWillNotDraw(false);
                                int i19 = ru7.v4;
                                int i20 = ru7.m5;
                                if (b6 == 2) {
                                    if (i8 == 0) {
                                        i20 = 321;
                                    }
                                    e = b1f.e(-1, i20, 83);
                                } else {
                                    if (i8 == 0) {
                                        i20 = 273;
                                    }
                                    e = b1f.e(-1, i20, 83);
                                }
                                if (i8 == 0) {
                                    if (b6 == 2) {
                                        i19 = 321;
                                    }
                                    f2 = i19;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = am.M(f2);
                                if (X0()) {
                                    e.height += am.n;
                                }
                                if (i8 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect3 = am.Q;
                                    drawable2.getPadding(rect3);
                                    e.height = am.M(12.0f) + rect3.top + e.height;
                                }
                                viewGroupArr[i8].setPadding(0, i8 == 0 ? am.M(12.0f) + rect2.top : 0, 0, X0() ? am.n : 0);
                                this.v0.addView(viewGroupArr[i8], e);
                                if (i8 == 1 || b6 == 2) {
                                    y2b y2bVar = new y2b(this, context, (byte) 1);
                                    ViewGroup[] viewGroupArr2 = this.Q0;
                                    viewGroupArr2[i8] = y2bVar;
                                    y2bVar.setWillNotDraw(false);
                                    viewGroupArr2[i8].setPadding(0, am.M(3.0f), 0, 0);
                                    viewGroupArr2[i8].setClickable(true);
                                    f3 = 21.0f;
                                    viewGroupArr[i8].addView(viewGroupArr2[i8], b1f.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.O0;
                                    textViewArr[i8] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i8].setTypeface(am.o());
                                    TextView textView4 = textViewArr[i8];
                                    int i21 = jwb.sf;
                                    hxb.X(textView4, i21, getResourceProvider());
                                    textViewArr[i8].setText(jh6.L0(2131752564));
                                    textViewArr[i8].setGravity(17);
                                    textViewArr[i8].setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i8];
                                    int i22 = jwb.i6;
                                    hxb.R(textView5, jwb.e0(getThemedColor(i22), 0), null, hxb.M(i22), getResourceProvider());
                                    rect = rect2;
                                    viewGroupArr2[i8].addView(textViewArr[i8], b1f.e(-2, -1, 51));
                                    final byte b17 = 0;
                                    textViewArr[i8].setOnClickListener(new View.OnClickListener(this) { // from class: uxb
                                        public final /* synthetic */ zyb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b18 = b17;
                                            int i23 = i8;
                                            zyb zybVar = this.b;
                                            switch (b18) {
                                                case 0:
                                                    if (zybVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            zybVar.j1 = zybVar.k1;
                                                            zybVar.g1(zybVar.i1, 3, true);
                                                            zybVar.g1(zybVar.h1, 2, true);
                                                            zybVar.g1(zybVar.g1, 1, true);
                                                            zybVar.g1(zybVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = zybVar.Z0;
                                                            zybVar.Y0 = tL_wallPaper2;
                                                            pyb pybVar2 = zybVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                pybVar2.setImageDrawable(null);
                                                            } else {
                                                                vs5 b19 = vs5.b(tL_wallPaper2.document);
                                                                String str3 = zybVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = zybVar.Y0;
                                                                pybVar2.i(1, tL_wallPaper3.document.size, b19, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            zybVar.L0[1].a(zybVar.Y0 != null, false);
                                                            float f4 = zybVar.o1;
                                                            zybVar.n1 = f4;
                                                            zybVar.V0.setProgress(f4);
                                                            zybVar.z0.getImageReceiver().setAlpha(zybVar.n1);
                                                            zybVar.p1();
                                                            zybVar.t1();
                                                        }
                                                        if (zybVar.b != 2) {
                                                            if (zybVar.Y0 == null) {
                                                                if (zybVar.G1) {
                                                                    zybVar.G1 = false;
                                                                    zybVar.L0[0].a(false, true);
                                                                    zybVar.O0();
                                                                }
                                                                zybVar.r1();
                                                            }
                                                            zybVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            zybVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (zybVar.t1 == null) {
                                                        if (zybVar.b != 2) {
                                                            zybVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            zybVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.P0;
                                    textViewArr2[i8] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i8].setTypeface(am.o());
                                    hxb.X(textViewArr2[i8], i21, getResourceProvider());
                                    textViewArr2[i8].setText(jh6.L0(2131754201));
                                    textViewArr2[i8].setGravity(17);
                                    textViewArr2[i8].setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
                                    hxb.R(textViewArr2[i8], jwb.e0(getThemedColor(i22), 0), null, hxb.M(i22), getResourceProvider());
                                    viewGroupArr2[i8].addView(textViewArr2[i8], b1f.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i8];
                                    r6 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: uxb
                                        public final /* synthetic */ zyb b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b18 = c;
                                            int i23 = i8;
                                            zyb zybVar = this.b;
                                            switch (b18) {
                                                case 0:
                                                    if (zybVar.t1 == null) {
                                                        if (i23 == 0) {
                                                            zybVar.j1 = zybVar.k1;
                                                            zybVar.g1(zybVar.i1, 3, true);
                                                            zybVar.g1(zybVar.h1, 2, true);
                                                            zybVar.g1(zybVar.g1, 1, true);
                                                            zybVar.g1(zybVar.c1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = zybVar.Z0;
                                                            zybVar.Y0 = tL_wallPaper2;
                                                            pyb pybVar2 = zybVar.z0;
                                                            if (tL_wallPaper2 == null) {
                                                                pybVar2.setImageDrawable(null);
                                                            } else {
                                                                vs5 b19 = vs5.b(tL_wallPaper2.document);
                                                                String str3 = zybVar.I1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = zybVar.Y0;
                                                                pybVar2.i(1, tL_wallPaper3.document.size, b19, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            zybVar.L0[1].a(zybVar.Y0 != null, false);
                                                            float f4 = zybVar.o1;
                                                            zybVar.n1 = f4;
                                                            zybVar.V0.setProgress(f4);
                                                            zybVar.z0.getImageReceiver().setAlpha(zybVar.n1);
                                                            zybVar.p1();
                                                            zybVar.t1();
                                                        }
                                                        if (zybVar.b != 2) {
                                                            if (zybVar.Y0 == null) {
                                                                if (zybVar.G1) {
                                                                    zybVar.G1 = false;
                                                                    zybVar.L0[0].a(false, true);
                                                                    zybVar.O0();
                                                                }
                                                                zybVar.r1();
                                                            }
                                                            zybVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            zybVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (zybVar.t1 == null) {
                                                        if (zybVar.b != 2) {
                                                            zybVar.l1(0, true, true);
                                                            break;
                                                        } else {
                                                            zybVar.l1(i23, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    rect = rect2;
                                    r6 = 1;
                                    f3 = 21.0f;
                                }
                                if (i8 == r6) {
                                    TextView textView8 = new TextView(context);
                                    this.g2 = textView8;
                                    textView8.setLines(r6);
                                    this.g2.setSingleLine(r6);
                                    this.g2.setText(jh6.L0(2131753735));
                                    hxb.X(this.g2, jwb.G6, getResourceProvider());
                                    this.g2.setTextSize(r6, 20.0f);
                                    this.g2.setTypeface(am.o());
                                    this.g2.setPadding(am.M(f3), am.M(6.0f), am.M(f3), am.M(8.0f));
                                    this.g2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.g2.setGravity(16);
                                    viewGroupArr[i8].addView(this.g2, b1f.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    zwb zwbVar = new zwb(context);
                                    this.R0 = zwbVar;
                                    pa6 pa6Var = new pa6(0, false);
                                    this.T0 = pa6Var;
                                    zwbVar.setLayoutManager(pa6Var);
                                    zwb zwbVar2 = this.R0;
                                    xyb xybVar = new xyb(this, context);
                                    this.S0 = xybVar;
                                    zwbVar2.setAdapter(xybVar);
                                    this.R0.i(new ks1((byte) 16));
                                    viewGroupArr[i8].addView(this.R0, b1f.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.R0.setOnItemClickListener(new cb9(this, (byte) 23));
                                    yk5 yk5Var = new yk5(context);
                                    this.U0 = yk5Var;
                                    yk5Var.setText(jh6.L0(2131753730));
                                    viewGroupArr[i8].addView(this.U0, b1f.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    k01 k01Var = new k01(context, (ayb) getResourceProvider());
                                    this.V0 = k01Var;
                                    k01Var.setProgress(this.n1);
                                    this.V0.setReportChanges(true);
                                    this.V0.setDelegate(new q79(this, (byte) 20));
                                    viewGroupArr[i8].addView(this.V0, b1f.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    p pVar = new p(context, this.i0, new dyb(this));
                                    this.X = pVar;
                                    pVar.setResourcesProvider(getResourceProvider());
                                    if (b6 == 1) {
                                        viewGroupArr[i8].addView(this.X, b1f.e(-1, -1, 1));
                                        boolean o = iwbVar4.o();
                                        p pVar2 = this.X;
                                        if (o) {
                                            pVar2.setMinBrightness(0.2f);
                                        } else {
                                            pVar2.setMinBrightness(0.05f);
                                            this.X.setMaxBrightness(0.8f);
                                        }
                                        if (hwbVar != null) {
                                            int i23 = hwbVar.d != 0 ? 2 : 1;
                                            p pVar3 = this.X;
                                            W0(1);
                                            pVar3.f(1, 2, i23, false);
                                            this.X.e(hwbVar.c, 0);
                                            int i24 = hwbVar.d;
                                            if (i24 != 0) {
                                                this.X.e(i24, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i8].addView(this.X, b1f.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i8++;
                                rect2 = rect;
                            }
                        }
                        p1();
                        if (!this.z0.getImageReceiver().B()) {
                            this.v0.setBackgroundColor(-16777216);
                        }
                        if (b6 != 1 && !(this.D1 instanceof w4d)) {
                            this.z0.getImageReceiver().B0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.L0 = new z3d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        aybVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b14;
                        iwbVar = iwbVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    iwb iwbVar42 = iwbVar;
                    b5 = b3;
                    b6 = b4;
                    if (b6 == b5) {
                    }
                    if (b6 != b7) {
                    }
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    p1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    if (b6 != 1) {
                        this.z0.getImageReceiver().B0 = true;
                    }
                } else {
                    if (!(obj instanceof x4d) || !"t".equals(((x4d) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.L0 = new z3d[i5];
                        if (i5 != 0) {
                        }
                        i7 = 0;
                        while (true) {
                            aybVar = this.a;
                            if (i7 >= i5) {
                            }
                            i7++;
                            b4 = b14;
                            iwbVar = iwbVar3;
                            i4 = 2;
                            b3 = 1;
                        }
                        iwb iwbVar422 = iwbVar;
                        b5 = b3;
                        b6 = b4;
                        if (b6 == b5) {
                        }
                        if (b6 != b7) {
                        }
                        this.H1 = false;
                        i8 = 0;
                        while (i8 < 2) {
                        }
                        p1();
                        if (!this.z0.getImageReceiver().B()) {
                        }
                        if (b6 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.L0 = new z3d[i5];
                    if (i5 != 0) {
                    }
                    i7 = 0;
                    while (true) {
                        aybVar = this.a;
                        if (i7 >= i5) {
                        }
                        i7++;
                        b4 = b14;
                        iwbVar = iwbVar3;
                        i4 = 2;
                        b3 = 1;
                    }
                    iwb iwbVar4222 = iwbVar;
                    b5 = b3;
                    b6 = b4;
                    if (b6 == b5) {
                    }
                    if (b6 != b7) {
                    }
                    this.H1 = false;
                    i8 = 0;
                    while (i8 < 2) {
                    }
                    p1();
                    if (!this.z0.getImageReceiver().B()) {
                    }
                    if (b6 != 1) {
                    }
                }
            } else {
                b6 = b2;
            }
            this.w0.setAdapter(this.x0);
            y2b y2bVar2 = new y2b(this, context, (byte) 2);
            this.m0 = y2bVar2;
            y2bVar2.setWillNotDraw(false);
            y2b y2bVar3 = this.m0;
            this.fragmentView = y2bVar3;
            ViewTreeObserver viewTreeObserver = y2bVar3.getViewTreeObserver();
            w95 w95Var = new w95(this, (byte) 3);
            this.S = w95Var;
            viewTreeObserver.addOnGlobalLayoutListener(w95Var);
            mqc mqcVar = new mqc(context);
            this.l0 = mqcVar;
            mqcVar.b(new hw(this, (byte) 5));
            this.l0.setAdapter(new tg5(this, (byte) 4));
            am.z3(this.l0, getThemedColor(jwb.s8));
            this.m0.addView(this.l0, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.n0 = undoView;
            undoView.setAdditionalTranslationY(am.M(51.0f));
            this.m0.addView(this.n0, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b6 != 0) {
                View view = new View(context);
                hxb.h(jwb.V5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = am.M(48.0f);
                this.m0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.d0 = frameLayout;
                boolean z5 = this.d;
                if (z5) {
                    int i25 = jwb.d6;
                    frameLayout.setBackgroundColor(z5 ? jwb.E0(i25) : getThemedColor(i25));
                } else {
                    hxb.h(jwb.d6, getResourceProvider(), frameLayout);
                }
                this.m0.addView(this.d0, b1f.e(-1, 48, 83));
                k91 k91Var = new k91(this, context);
                this.c0 = k91Var;
                this.d0.addView(k91Var, b1f.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.f0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.f0;
                if (z5) {
                    i9 = jwb.sf;
                    textView10.setTextColor(z5 ? jwb.E0(i9) : getThemedColor(i9));
                } else {
                    i9 = jwb.sf;
                    hxb.X(textView10, i9, getResourceProvider());
                }
                this.f0.setGravity(17);
                this.f0.setBackgroundDrawable(jwb.e0(251658240, 0));
                this.f0.setPadding(am.M(29.0f), 0, am.M(29.0f), 0);
                this.f0.setText(jh6.L0(2131752564));
                this.f0.setTypeface(am.o());
                this.d0.addView(this.f0, b1f.e(-2, -1, 51));
                final byte b18 = 0;
                this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: oxb
                    public final /* synthetic */ zyb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b18;
                        zyb zybVar = this.b;
                        switch (b132) {
                            case 0:
                                zybVar.Q0(false);
                                break;
                            case 1:
                                zybVar.a1();
                                break;
                            case 2:
                                zybVar.e.U(null, null);
                                break;
                            case 3:
                                zybVar.P0(false);
                                break;
                            default:
                                zybVar.P0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.e0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.e0;
                if (z5) {
                    textView12.setTextColor(z5 ? jwb.E0(i9) : getThemedColor(i9));
                } else {
                    hxb.X(textView12, i9, getResourceProvider());
                }
                this.e0.setGravity(17);
                this.e0.setBackgroundDrawable(jwb.e0(251658240, 0));
                this.e0.setPadding(am.M(29.0f), 0, am.M(29.0f), 0);
                this.e0.setText(jh6.L0(2131754201));
                this.e0.setTypeface(am.o());
                this.d0.addView(this.e0, b1f.e(-2, -1, 53));
                b8 = 1;
                this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: oxb
                    public final /* synthetic */ zyb b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b132 = b8;
                        zyb zybVar = this.b;
                        switch (b132) {
                            case 0:
                                zybVar.Q0(false);
                                break;
                            case 1:
                                zybVar.a1();
                                break;
                            case 2:
                                zybVar.e.U(null, null);
                                break;
                            case 3:
                                zybVar.P0(false);
                                break;
                            default:
                                zybVar.P0(true);
                                break;
                        }
                    }
                });
            } else {
                b8 = 1;
            }
            if (b6 == b8 && !jwb.c1() && hwbVar != null && hwbVar.j != 4294967296L) {
                d1();
            }
            this.k0 = V0();
            h1(true);
            s1(false);
            this.c = new Scroller(getContext());
            iq5Var2 = this.parentLayout;
            if (iq5Var2 != null && iq5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().G(getThemedColor(jwb.h5));
                if (b6 == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.O1 = z;
        if (z) {
        }
        iq5Var = this.parentLayout;
        if (iq5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.o0 = new FrameLayout(context);
        b = 3;
        if (this.O1) {
            am.g3(new nxb(this, b), 2000L);
        }
        this.actionBar.x().a(0, R.drawable.outline_header_search).M().K(new lyb()).setSearchFieldHint(jh6.L0(2131745492));
        this.actionBar.setBackButtonDrawable(new o77());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(jh6.L0(2131743744));
        pgb pgbVar2 = new pgb(b, context, this);
        this.o0 = pgbVar2;
        hxb.h(jwb.d6, getResourceProvider(), pgbVar2);
        this.o0.addView(this.actionBar, b1f.c(-2.0f, -1));
        ye9 ye9Var3 = new ye9(context);
        this.p0 = ye9Var3;
        ye9Var3.setVerticalScrollBarEnabled(true);
        this.p0.setItemAnimator(null);
        this.p0.setLayoutAnimation(null);
        this.p0.setLayoutManager(new pa6(1, false));
        final byte b112 = 2;
        this.p0.setVerticalScrollbarPosition(!jh6.a0 ? 1 : 2);
        ye9 ye9Var22 = this.p0;
        b2 = this.b;
        ye9Var22.setPadding(0, 0, 0, am.M(b2 == 0 ? 12.0f : 0.0f));
        this.p0.setOnItemClickListener(new m5(b10));
        this.o0.addView(this.p0, b1f.e(-1, -1, 51));
        gt4 gt4Var2 = new gt4(context, this.resourceProvider);
        this.r0 = gt4Var2;
        gt4Var2.setImageResource(R.drawable.floating_pencil);
        this.o0.addView(this.r0, gt4.b());
        t82 t82Var2 = new t82(context);
        this.q0 = t82Var2;
        this.p0.setAdapter(t82Var2);
        this.v0 = new m7(b, context, this);
        this.x0 = new vyb(this, context);
        this.u0 = createActionBar(context);
        if (am.R1()) {
        }
        this.u0.setBackButtonDrawable(new oe0(false));
        this.u0.setActionBarMenuOnItemClick(new oyb(this));
        i = 0;
        while (true) {
            pybVarArr = this.y0;
            if (i < 2) {
            }
            pybVarArr[i] = new pyb(this, (Activity) getContext());
            this.v0.addView(pybVarArr[i], b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        pyb pybVar2 = pybVarArr[0];
        this.z0 = pybVar2;
        pybVar2.setVisibility(0);
        pybVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.x0.e;
        byte b122 = 5;
        iwb iwbVar22 = this.g0;
        if (!z2) {
        }
        this.w0 = new vxb(this, context);
        wxb wxbVar2 = new wxb(this);
        wxbVar2.C = false;
        this.w0.setItemAnimator(wxbVar2);
        this.w0.setVerticalScrollBarEnabled(true);
        this.w0.setOverScrollMode(2);
        vxb vxbVar3 = this.w0;
        if (b2 != 2) {
        }
        this.w0.setClipToPadding(false);
        this.w0.setLayoutManager(new pa6(1, true));
        this.w0.setVerticalScrollbarPosition(!jh6.a0 ? 1 : 2);
        m7 m7Var2 = this.v0;
        vxb vxbVar22 = this.w0;
        if (b2 != 1) {
        }
        this.w0.setOnScrollListener(new y6b(this, b122));
        this.v0.addView(this.u0, b1f.c(-2.0f, i3));
        m4d m4dVar2 = new m4d(context);
        this.x1 = m4dVar2;
        m4dVar2.n = new pxb(this, b112);
        hwb hwbVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect22 = new Rect();
        Drawable e22 = j10.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect22);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(jwb.d6);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        gp9.p(new TextPaint(1), am.M(14.0f));
        obj = this.D1;
        if (b2 != 1) {
        }
        if (obj instanceof w4d) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.L0 = new z3d[i5];
        if (i5 != 0) {
        }
        i7 = 0;
        while (true) {
            aybVar = this.a;
            if (i7 >= i5) {
            }
            i7++;
            b4 = b14;
            iwbVar = iwbVar3;
            i4 = 2;
            b3 = 1;
        }
        iwb iwbVar42222 = iwbVar;
        b5 = b3;
        b6 = b4;
        if (b6 == b5) {
        }
        if (b6 != b7) {
        }
        this.H1 = false;
        i8 = 0;
        while (i8 < 2) {
        }
        p1();
        if (!this.z0.getImageReceiver().B()) {
        }
        if (b6 != 1) {
        }
        this.w0.setAdapter(this.x0);
        y2b y2bVar22 = new y2b(this, context, (byte) 2);
        this.m0 = y2bVar22;
        y2bVar22.setWillNotDraw(false);
        y2b y2bVar32 = this.m0;
        this.fragmentView = y2bVar32;
        ViewTreeObserver viewTreeObserver2 = y2bVar32.getViewTreeObserver();
        w95 w95Var2 = new w95(this, (byte) 3);
        this.S = w95Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(w95Var2);
        mqc mqcVar2 = new mqc(context);
        this.l0 = mqcVar2;
        mqcVar2.b(new hw(this, (byte) 5));
        this.l0.setAdapter(new tg5(this, (byte) 4));
        am.z3(this.l0, getThemedColor(jwb.s8));
        this.m0.addView(this.l0, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b6 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.n0 = undoView2;
        undoView2.setAdditionalTranslationY(am.M(51.0f));
        this.m0.addView(this.n0, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b6 != 0) {
        }
        if (b6 == b8) {
            d1();
        }
        this.k0 = V0();
        h1(true);
        s1(false);
        this.c = new Scroller(getContext());
        iq5Var2 = this.parentLayout;
        if (iq5Var2 != null) {
            this.parentLayout.getBottomSheet().G(getThemedColor(jwb.h5));
            if (b6 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    public final void d1() {
        e1(2, true);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == ru7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                n1(true);
                return;
            }
            return;
        }
        if (i == ru7.n4) {
            ye9 ye9Var = this.p0;
            if (ye9Var != null) {
                int childCount = ye9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof xh3) {
                        ((xh3) childAt).i0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == ru7.o4) {
            vxb vxbVar = this.w0;
            if (vxbVar != null) {
                vxbVar.m1();
                return;
            }
            return;
        }
        if (i == ru7.E4) {
            if (this.v0 != null) {
                h1(true);
                return;
            }
            return;
        }
        if (i == ru7.k4) {
            Object obj = this.D1;
            if (obj instanceof x4d) {
                x4d x4dVar = (x4d) obj;
                if (x4dVar.a == null) {
                    x4dVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != ru7.j4) {
            if (i != ru7.z5 || this.L1 == 0) {
                return;
            }
            finishFragment();
            return;
        }
        ArrayList arrayList = (ArrayList) objArr[0];
        this.W0.clear();
        HashMap hashMap = this.X0;
        hashMap.clear();
        int size = arrayList.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
            if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                TLRPC.Document document = wallPaper.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.W0.add(wallPaper);
                    hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                }
                hwb hwbVar = this.w;
                if (hwbVar != null && (str = hwbVar.o) != null && str.equals(wallPaper.slug)) {
                    this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                    h1(false);
                    p1();
                } else if (hwbVar == null) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        String str2 = tL_wallPaper2.slug;
                        if (str2 != null) {
                            if (!str2.equals(wallPaper.slug)) {
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (!z && (tL_wallPaper = this.Y0) != null) {
            this.W0.add(0, tL_wallPaper);
        }
        xyb xybVar = this.S0;
        if (xybVar != null) {
            xybVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = rx6.r(j, wallPaper2.id);
            }
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new txb(this, b)), this.classGuid);
    }

    public final void e1(int i, boolean z) {
        hwb hwbVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.t1 != null || (hwbVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (jwb.c1() || hwbVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131752525, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (!jwb.c1() || (jwb.c1() && jwb.I.j0.d != 0)) {
                ceVar.U = jh6.M0(2131752524, null);
                alertDialog$Builder.j(jh6.M0(2131745773, null), new pxb(this, (byte) 5));
                alertDialog$Builder.g(jh6.M0(2131751730, null), new pxb(this, (byte) 6));
            } else {
                ceVar.U = jh6.M0(2131752504, null);
                alertDialog$Builder.j(jh6.M0(2131752527, null), new pxb(this, (byte) 7));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            }
            showDialog(ceVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(jh6.M0(2131751974, null));
            int i4 = hwbVar.d != 0 ? 2 : 1;
            p pVar = this.X;
            W0(1);
            pVar.f(1, 2, i4, false);
            this.X.e(hwbVar.c, 0);
            int i5 = hwbVar.d;
            if (i5 != 0) {
                this.X.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && hwbVar.g != 0)) {
                this.x0.r(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(jh6.M0(2131751973, null));
                int i6 = hwbVar.f != 0 ? hwbVar.h != 0 ? 4 : hwbVar.g != 0 ? 3 : 2 : 1;
                p pVar2 = this.X;
                W0(3);
                pVar2.f(2, 4, i6, true);
                this.X.e(hwbVar.h, 3);
                this.X.e(hwbVar.g, 2);
                this.X.e(hwbVar.f, 1);
                p pVar3 = this.X;
                int i7 = hwbVar.e;
                if (i7 == 0) {
                    i7 = hwbVar.c;
                }
                pVar3.e(i7, 0);
                this.M0[1].b(0, hwbVar.e);
                this.M0[1].b(1, hwbVar.f);
                this.M0[1].b(2, hwbVar.g);
                this.M0[1].b(3, hwbVar.h);
                if (hwbVar.g != 0) {
                    vyb vybVar = this.x0;
                    if (i3 == 1) {
                        vybVar.i(0);
                    } else {
                        vybVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.x0.r(0);
                }
                this.w0.A0(0, am.M(60.0f), null);
                k1();
            }
            i2 = i3;
        } else {
            this.h.setText(jh6.M0(2131751975, null));
            int themedColor = getThemedColor(jwb.Ee);
            int i8 = jwb.Fe;
            int themedColor2 = jwb.f1(i8) ? getThemedColor(i8) : 0;
            int i9 = jwb.Ge;
            int themedColor3 = jwb.f1(i9) ? getThemedColor(i9) : 0;
            int i10 = jwb.He;
            int themedColor4 = jwb.f1(i10) ? getThemedColor(i10) : 0;
            long j = hwbVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = hwbVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = hwbVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) hwbVar.j;
            int i15 = (i11 == 0 && themedColor2 == 0) ? 1 : (i13 == 0 && themedColor4 == 0) ? (i12 == 0 && themedColor3 == 0) ? 2 : 3 : 4;
            p pVar4 = this.X;
            W0(2);
            pVar4.f(2, 4, i15, false);
            p pVar5 = this.X;
            if (i13 == 0) {
                i13 = themedColor4;
            }
            pVar5.e(i13, 3);
            p pVar6 = this.X;
            if (i12 == 0) {
                i12 = themedColor3;
            }
            pVar6.e(i12, 2);
            p pVar7 = this.X;
            if (i11 == 0) {
                i11 = themedColor2;
            }
            pVar7.e(i11, 1);
            p pVar8 = this.X;
            if (i14 != 0) {
                themedColor = i14;
            }
            pVar8.e(themedColor, 0);
            i2 = i3;
            if (i2 == 1 || hwbVar.g == 0) {
                this.x0.i(0);
            } else {
                this.x0.g(0);
            }
            this.w0.A0(0, am.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.N0[1].getVisibility() == 0) {
            l1(0, true, true);
        }
        if (i != 1) {
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
            return;
        }
        boolean o = this.g0.o();
        p pVar9 = this.X;
        if (o) {
            pVar9.setMinBrightness(0.2f);
        } else {
            pVar9.setMinBrightness(0.05f);
            this.X.setMaxBrightness(0.8f);
        }
    }

    public final void f1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper = (i < 0 || i >= this.W0.size()) ? this.a1 : (TLRPC.TL_wallPaper) this.W0.get(i);
        if (tL_wallPaper == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e2.cancel();
        }
        pyb[] pybVarArr = this.y0;
        pyb pybVar = pybVarArr[0];
        pyb pybVar2 = pybVarArr[1];
        pybVarArr[0] = pybVar2;
        pybVarArr[1] = pybVar;
        this.v0.removeView(pybVar2);
        this.v0.addView(pybVarArr[0], this.v0.indexOfChild(pybVarArr[1]) + 1);
        pyb pybVar3 = pybVarArr[0];
        this.z0 = pybVar3;
        pybVar3.setBackground(pybVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        s1(false);
        q1();
        pybVarArr[1].setVisibility(0);
        pybVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new kf0(this, (byte) 15));
        this.e2.addListener(new eyb(this, (byte) 0));
        this.e2.setInterpolator(r63.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(vs5.b(tL_wallPaper.document), this.I1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper;
        this.G1 = this.L0[2].s;
        p1();
    }

    public final void g1(int i, int i2, boolean z) {
        xm7 xm7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        s1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                z3d[] z3dVarArr = this.L0;
                if (i3 >= z3dVarArr.length) {
                    break;
                }
                z3d z3dVar = z3dVarArr[i3];
                if (z3dVar != null) {
                    z3dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && jwb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof xm7) {
                xm7Var = (xm7) background;
            } else {
                xm7Var = new xm7();
                xm7Var.s(this.z0);
                if (this.F1) {
                    xm7Var.o(false);
                }
            }
            xm7 xm7Var2 = xm7Var;
            xm7Var2.p(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(xm7Var2);
            this.l1 = xm7.f(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(gf0.c(this.j1), new int[]{this.b1, this.d1}));
            int W0 = am.W0(am.x0(this.b1, this.d1), false);
            this.m1 = W0;
            this.l1 = W0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int W02 = am.W0(this.b1, false);
            this.m1 = W02;
            this.l1 = W02;
        }
        int i4 = jwb.cd;
        boolean f1 = jwb.f1(i4);
        ayb aybVar = this.a;
        if (!f1 || (this.z0.getBackground() instanceof xm7)) {
            aybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        } else if (jwb.s0() instanceof xm7) {
            getThemedColor(i4);
            aybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            hxb.s(imageView, jwb.Zc, aybVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            hxb.s(imageView2, jwb.Zc, aybVar, PorterDuff.Mode.MULTIPLY);
        }
        pyb pybVar = this.z0;
        if (pybVar != null) {
            pybVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (jwb.I.o() && (this.z0.getBackground() instanceof xm7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((xm7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                k01 k01Var2 = this.V0;
                if (k01Var2 != null) {
                    k01Var2.setTwoSided(false);
                }
            }
            k01 k01Var3 = this.V0;
            if (k01Var3 != null) {
                k01Var3.setProgress(this.n1);
            }
        }
        vxb vxbVar = this.w0;
        if (vxbVar != null) {
            vxbVar.m1();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.A0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.B0.getChildAt(i6).invalidate();
            }
        }
    }

    @Override // ss3
    public final int getObserverTag() {
        return this.v1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ewb getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.N1 ? V0() : super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x028a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h1(boolean z) {
        int i;
        int i2;
        int i3;
        Drawable s0;
        pyb pybVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        xm7 xm7Var;
        hwb hwbVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && hwbVar == null) {
            this.z0.setBackground(jwb.r0());
        } else {
            if (b2 == 2) {
                Object obj = this.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize x = z ? gf4.x(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = x instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(us5.B("b", x.bytes)) : null;
                    pyb pybVar2 = this.z0;
                    pybVar2.a.Z(vs5.b(tL_wallPaper.document), this.I1, vs5.c(x, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    pybVar2.f();
                } else if (obj instanceof w4d) {
                    w4d w4dVar = (w4d) obj;
                    int i4 = w4dVar.f;
                    int i5 = w4dVar.e;
                    int i6 = w4dVar.d;
                    int i7 = w4dVar.c;
                    int i8 = w4dVar.b;
                    this.j1 = i4;
                    g1(i8, 0, false);
                    if (i7 != 0) {
                        g1(i7, 1, false);
                    }
                    g1(i6, 2, false);
                    g1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                    if (tL_wallPaper2 != null) {
                        pyb pybVar3 = this.z0;
                        vs5 b3 = vs5.b(tL_wallPaper2.document);
                        String str = this.I1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                        pybVar3.i(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(w4dVar.a)) {
                        Point point = am.q;
                        this.z0.setImageBitmap(qob.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : xm7.f(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof x4d) {
                    Bitmap bitmap = this.E1;
                    if (bitmap != null) {
                        this.z0.setImageBitmap(bitmap);
                    } else {
                        x4d x4dVar = (x4d) obj;
                        File file = x4dVar.e;
                        if (file != null) {
                            this.z0.p(file.getAbsolutePath(), this.I1, null);
                        } else {
                            File file2 = x4dVar.d;
                            if (file2 != null) {
                                this.z0.p(file2.getAbsolutePath(), this.I1, null);
                            } else if ("t".equals(x4dVar.a)) {
                                this.z0.setImageDrawable(jwb.Y0(false));
                            } else {
                                int i9 = x4dVar.b;
                                if (i9 != 0) {
                                    this.z0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof zt6) {
                    zt6 zt6Var = (zt6) obj;
                    TLRPC.Photo photo = zt6Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize x2 = gf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x3 = gf4.x(zt6Var.K.sizes, this.J1, true, null, false);
                        TLRPC.PhotoSize photoSize = x3 != x2 ? x3 : null;
                        this.z0.i(1, photoSize != null ? photoSize.size : 0, vs5.i(photoSize, zt6Var.K), vs5.i(x2, zt6Var.K), zt6Var, this.I1, "100_100_b", "jpg");
                    } else {
                        pyb pybVar4 = this.z0;
                        String str2 = zt6Var.C;
                        String str3 = this.I1;
                        String str4 = zt6Var.D;
                        pybVar4.getClass();
                        pybVar4.l(vs5.g(str2), str3, vs5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (hwbVar == null) {
                this.z0.setBackground(jwb.r0());
            } else {
                cf0 cf0Var = this.w1;
                if (cf0Var != null) {
                    cf0Var.dispose();
                    this.w1 = null;
                }
                int D0 = jwb.D0(jwb.Ee);
                int i10 = (int) hwbVar.j;
                int i11 = i10 != 0 ? i10 : D0;
                int D02 = jwb.D0(jwb.Fe);
                long j = hwbVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    D02 = i12;
                } else if (j != 0) {
                    D02 = 0;
                }
                int D03 = jwb.D0(jwb.Ge);
                long j2 = hwbVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    D03 = i13;
                } else if (j2 != 0) {
                    D03 = 0;
                }
                int D04 = jwb.D0(jwb.He);
                long j3 = hwbVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    D04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(hwbVar.o) || jwb.c1()) {
                        i2 = D02;
                        i3 = D03;
                        s0 = jwb.s0();
                        if (s0 != null) {
                            if (s0 instanceof xm7) {
                                ((xm7) s0).s(this.z0);
                            }
                            this.z0.setBackground(s0);
                        }
                    } else {
                        if (D03 != 0) {
                            Drawable background = this.z0.getBackground();
                            if (background instanceof xm7) {
                                xm7Var = (xm7) background;
                            } else {
                                xm7Var = new xm7();
                                xm7Var.s(this.z0);
                                if (this.F1) {
                                    xm7Var.o(false);
                                }
                            }
                            xm7 xm7Var2 = xm7Var;
                            i2 = D02;
                            i3 = D03;
                            xm7Var2.p(true, i11, i2, i3, i);
                            colorDrawable = xm7Var2;
                        } else {
                            i2 = D02;
                            i3 = D03;
                            if (i2 != 0) {
                                gf0 gf0Var = new gf0(gf0.c(hwbVar.n), new int[]{i11, i2});
                                this.w1 = gf0Var.f(xhd.M0(3), new iyb(this, b), 100L);
                                colorDrawable = gf0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.z0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.Y0;
                        if (tL_wallPaper4 != null) {
                            pyb pybVar5 = this.z0;
                            vs5 b4 = vs5.b(tL_wallPaper4.document);
                            String str5 = this.I1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.Y0;
                            pybVar5.i(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int W0 = am.W0(i11, false);
                        this.m1 = W0;
                        this.l1 = W0;
                    } else if (i3 != 0) {
                        this.l1 = xm7.f(i11, i2, i3, i);
                        this.m1 = 754974720;
                    } else {
                        int W02 = am.W0(am.x0(i11, i2), false);
                        this.m1 = W02;
                        this.l1 = W02;
                    }
                    pybVar = this.z0;
                    if (pybVar != null) {
                        pybVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
                        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
                        this.z0.invalidate();
                        if (jwb.I.o() && (this.z0.getBackground() instanceof xm7)) {
                            k01 k01Var = this.V0;
                            if (k01Var != null) {
                                k01Var.setTwoSided(true);
                            }
                            if (this.n1 < 0.0f) {
                                this.z0.getImageReceiver().W(((xm7) this.z0.getBackground()).h);
                            }
                        } else {
                            this.z0.getImageReceiver().W(null);
                            k01 k01Var2 = this.V0;
                            if (k01Var2 != null) {
                                k01Var2.setTwoSided(false);
                            }
                        }
                        k01 k01Var3 = this.V0;
                        if (k01Var3 != null) {
                            k01Var3.setProgress(this.n1);
                        }
                    }
                    if (this.L0 != null) {
                        int i15 = 0;
                        while (true) {
                            z3d[] z3dVarArr = this.L0;
                            if (i15 >= z3dVarArr.length) {
                                break;
                            }
                            z3dVarArr[i15].b(0, i11);
                            this.L0[i15].b(1, i2);
                            this.L0[i15].b(2, i3);
                            this.L0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.H0;
                    ayb aybVar = this.a;
                    if (imageView != null) {
                        hxb.s(imageView, jwb.Zc, aybVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.I0;
                    if (imageView2 != null) {
                        hxb.s(imageView2, jwb.Zc, aybVar, PorterDuff.Mode.MULTIPLY);
                    }
                    Y0();
                }
                i = D04;
                if (TextUtils.isEmpty(hwbVar.o)) {
                }
                i2 = D02;
                i3 = D03;
                s0 = jwb.s0();
                if (s0 != null) {
                }
                if (i2 != 0) {
                }
                pybVar = this.z0;
                if (pybVar != null) {
                }
                if (this.L0 != null) {
                }
                imageView = this.H0;
                ayb aybVar2 = this.a;
                if (imageView != null) {
                }
                imageView2 = this.I0;
                if (imageView2 != null) {
                }
                Y0();
            }
        }
        this.F1 = false;
    }

    public final void i1(long j) {
        this.L1 = j;
        this.M1 = j == 0 || j == getUserConfig().e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.c2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + am.m));
    }

    public final void j1(mm1 mm1Var) {
        float f;
        if (this.z0 == null) {
            return;
        }
        Bitmap bitmap = this.a.i;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / r0.i.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = mm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        float f2 = this.O1 ? this.p1 * this.q1 : 0.0f;
        mm1Var.w0 = true;
        mm1Var.v0 = measuredHeight;
        mm1Var.t0 = y;
        mm1Var.u0 = f;
        mm1Var.g2 = f2;
        mm1Var.h2.setColor(vo2.o(-16777216, (int) (f2 * 255.0f)));
        mm1Var.invalidate();
    }

    public final void k1() {
        if (this.v0 == null || this.M0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences e1 = li7.e1();
        if (e1.getBoolean("bganimationhint", false)) {
            return;
        }
        byte b = 4;
        if (this.C0 == null) {
            yl5 yl5Var = new yl5(getParentActivity(), 8);
            this.C0 = yl5Var;
            yl5Var.setShowingDuration(5000L);
            this.C0.setAlpha(0.0f);
            this.C0.setVisibility(4);
            this.C0.setText(jh6.M0(2131753737, null));
            this.C0.setExtraTranslationY(am.M(6.0f));
            this.m0.addView(this.C0, b1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        am.g3(new nqb(this, e1, b), 500L);
    }

    public final void l1(int i, boolean z, boolean z2) {
        int indexOf;
        boolean z3 = z && i == 1 && this.Y0 != null;
        byte b = this.b;
        if (z) {
            if (i != 0) {
                this.Z0 = this.Y0;
                this.o1 = this.n1;
                this.S0.f();
                ArrayList arrayList = this.W0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                    if (tL_wallPaper == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(tL_wallPaper) + (b == 2 ? 1 : 0);
                    }
                    this.T0.g1(indexOf, (this.R0.getMeasuredWidth() - am.M(124.0f)) / 2);
                }
            } else if (b == 2) {
                this.c1 = this.b1;
                int i2 = this.d1;
                this.g1 = i2;
                int i3 = this.e1;
                this.h1 = i3;
                int i4 = this.f1;
                this.i1 = i4;
                this.k1 = this.Q;
                this.X.f(0, 4, i4 != 0 ? 4 : i3 != 0 ? 3 : i2 != 0 ? 2 : 1, false);
                this.X.e(this.f1, 3);
                this.X.e(this.e1, 2);
                this.X.e(this.d1, 1);
                this.X.e(this.b1, 0);
            }
        }
        if (b == 1 || b == 2) {
            this.L0[z3 ? (char) 2 : (char) 0].setVisibility(0);
        }
        if (i == 1) {
            k01 k01Var = this.V0;
            if (!k01Var.N) {
                float f = this.n1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.n1 = f2;
                    k01Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.w0.setTranslationY(i == 1 ? -am.M(21.0f) : 0.0f);
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    am.w1(this.X.F[1]);
                } else if (b == 2) {
                    this.w0.setTranslationY(am.M((this.C1 == null ? 0 : 58) + 72) + (-am.M(i == 0 ? 343.0f : 316.0f)) + (X0() ? am.n : 0));
                    this.L0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.L0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (frameLayoutArr[c].getVisibility() == 0) {
                        frameLayoutArr[c].setAlpha(0.0f);
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[i].setTranslationY(0.0f);
                    } else {
                        frameLayoutArr[i].setTranslationY(0.0f);
                    }
                } else {
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    am.w1(this.X.F[1]);
                }
            } else {
                this.w0.setTranslationY(0.0f);
                frameLayoutArr[i].setTranslationY(r9.getMeasuredHeight());
                this.L0[0].setAlpha(1.0f);
                this.L0[2].setAlpha(1.0f);
                this.z0.setAlpha(1.0f);
            }
            if (!z) {
                frameLayoutArr[i].setVisibility(4);
            } else if (frameLayoutArr[c].getVisibility() == 0) {
                frameLayoutArr[c].setAlpha(1.0f);
                frameLayoutArr[c].setVisibility(4);
            }
            if (b == 1 || b == 2) {
                this.L0[z3 ? (char) 0 : (char) 2].setVisibility(4);
                return;
            } else {
                if (i == 1) {
                    frameLayoutArr[c].setAlpha(0.0f);
                    return;
                }
                return;
            }
        }
        this.t1 = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        int i5 = i == 0 ? 1 : 0;
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                arrayList2.add(ObjectAnimator.ofFloat(this.w0, (Property<vxb, Float>) View.TRANSLATION_Y, i == 1 ? -am.M(21.0f) : 0.0f));
                z3d z3dVar = this.L0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(z3dVar, (Property<z3d, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<z3d, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                am.w1(this.X.F[1]);
            } else if (b == 2) {
                vxb vxbVar = this.w0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(vxbVar, (Property<vxb, Float>) property2, am.M((this.C1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (X0() ? am.n : 0)));
                z3d z3dVar2 = this.L0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(z3dVar2, (Property<z3d, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[0], (Property<z3d, Float>) property3, z3 ? 0.0f : 1.0f));
                if (frameLayoutArr[i5].getVisibility() == 0) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property3, 0.0f));
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property3, 0.0f, 1.0f));
                    frameLayoutArr[i].setTranslationY(0.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property2, r6.getMeasuredHeight(), 0.0f));
                }
            } else {
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                }
                am.w1(this.X.F[1]);
            }
        } else {
            vxb vxbVar2 = this.w0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(vxbVar2, (Property<vxb, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            z3d z3dVar3 = this.L0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(z3dVar3, (Property<z3d, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], (Property<z3d, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<pyb, Float>) property5, 1.0f));
        }
        this.t1.playTogether(arrayList2);
        this.t1.addListener(new hyb(this, z, i5, i, z3));
        this.t1.setInterpolator(r63.g);
        this.t1.setDuration(200L);
        this.t1.start();
    }

    public final void m1() {
        if (this.j2 != null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) (X0() ? this.parentLayout.getBottomSheet().getWindow() : getParentActivity().getWindow()).getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.Q1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.Q1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.Q1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        pi1 pi1Var = new pi1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = pi1Var;
        pi1Var.setOnTouchListener(new y52((byte) 24));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new qi1(this, (byte) 3));
        this.l2.addListener(new eyb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(nv3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        am.f3(new nxb(this, (byte) 2));
    }

    public final void n1(boolean z) {
        long j = this.L1;
        if (j > 0) {
            this.B1.c(jh6.M0(2131754197, null));
            return;
        }
        if (j >= 0) {
            this.B1.c(jh6.M0(2131754199, null));
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
        qyb qybVar = this.B1;
        byte b = 1;
        if (M0 == null) {
            qybVar.c(jh6.a0(null, null, 2131754198, jh6.M0(2131754900, null).toLowerCase()));
            return;
        }
        qybVar.c(jh6.a0(null, null, 2131754198, M0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            wo2 wo2Var = this.s1;
            if (wo2Var == null) {
                wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                this.s1 = wo2Var;
                wo2Var.n = 1;
            }
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.G(U0(), "ReactionLevelRequiredBtn", new Object[0]));
            this.B1.b(spannableStringBuilder, z);
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
        if (tL_premium_boostsStatus2 != null) {
            this.B1.b(null, z);
            return;
        }
        if (this.L1 >= 0 || this.V1 || this.W1 || tL_premium_boostsStatus2 != null) {
            return;
        }
        this.V1 = true;
        getMessagesController().G0().a(this.L1, new qxb(this, b));
    }

    public final void o1() {
        if (this.H1 && this.y1 == null) {
            Bitmap bitmap = this.E1;
            if (bitmap != null) {
                this.z1 = bitmap;
                this.y1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    this.z1 = imageReceiver.n();
                    this.y1 = Utilities.e(imageReceiver.n());
                }
            }
        }
        if (!this.H1) {
            h1(false);
            return;
        }
        Bitmap bitmap2 = this.y1;
        if (bitmap2 != null) {
            this.z0.setImageBitmap(bitmap2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!S0(z)) {
            return false;
        }
        Q0(true);
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null || iq5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().G(getThemedColor(jwb.h5));
        if (this.b != 2 || this.L1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.s3);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.o4);
        getNotificationCenter().b(this, ru7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ru7.e().b(this, ru7.E4);
        }
        if (b == 2 || b == 1) {
            jwb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = jwb.h0;
        } else {
            Point point = am.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / am.p));
            sb.append("_");
            this.I1 = gp9.l(sb, (int) (max / am.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            ru7.e().b(this, ru7.k4);
            ru7.e().b(this, ru7.j4);
            this.v1 = us3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                zk7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ru7.f(this.currentAccount).n(this, ru7.s3);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.o4);
        getNotificationCenter().n(this, ru7.z5);
        y2b y2bVar = this.m0;
        if (y2bVar != null && this.S != null) {
            y2bVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            am.f3(new fta((byte) 11));
        }
        int i = ru7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            ru7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ru7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ru7.e().n(this, ru7.k4);
            ru7.e().n(this, ru7.j4);
        }
        super.onFragmentDestroy();
        R0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        jwb.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.q0;
        if (t82Var != null) {
            t82Var.f();
        }
        vyb vybVar = this.x0;
        if (vybVar != null) {
            vybVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        jwb.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            T0();
            try {
                mqc mqcVar = this.l0;
                if (mqcVar != null) {
                    am.z3(mqcVar, getThemedColor(jwb.s8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(jwb.Kj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.a(null, null, null);
        ru7.e().k(ru7.E4, new Object[0]);
    }

    public final void p1() {
        long j;
        String str;
        File file;
        FrameLayout frameLayout;
        int i;
        Object obj = this.Y0;
        if (obj == null) {
            obj = this.D1;
        }
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = gf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            gf4.H(this.currentAccount);
            File L = gf4.L(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = s;
            file = L;
        } else {
            if (!(obj instanceof zt6)) {
                return;
            }
            zt6 zt6Var = (zt6) obj;
            TLRPC.Photo photo = zt6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = gf4.x(photo.sizes, this.J1, true, null, false);
                gf4.H(this.currentAccount);
                file = gf4.L(x, null, true, true);
                str = gf4.s(null, x);
                i = x.size;
            } else {
                file = us5.w(zt6Var.C);
                str = file.getName();
                i = zt6Var.G;
            }
            j = i;
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            us3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j == 0 || this.L1 != 0) {
                    this.u0.setSubtitle(null);
                } else {
                    this.u0.setSubtitle(am.j0(j, false, false));
                }
            }
        } else {
            us3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(jh6.M0(2131748505, null));
            }
            this.z0.invalidate();
        }
        if (this.Y0 == null && (frameLayout = this.A0) != null) {
            frameLayout.setAlpha(exists ? 1.0f : 0.5f);
        }
        if (b == 0) {
            this.e0.setEnabled(exists);
            this.e0.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        if (b != 2) {
            this.f.setEnabled(exists);
            this.f.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        this.E0.setEnabled(exists);
        qyb qybVar = this.B1;
        if (qybVar != null) {
            qybVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        qyb qybVar2 = this.C1;
        if (qybVar2 != null) {
            qybVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void q1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.m1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof xm7) {
                this.z0.getImageReceiver().W(((xm7) this.z0.getBackground()).h);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        Y0();
    }

    public final void r1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.Y0 == null && (this.D1 instanceof w4d)) {
                this.L0[2].a(false, true);
            }
            this.L0[this.Y0 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            z3d z3dVar = this.L0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(z3dVar, (Property<z3d, Float>) property, this.Y0 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.L0[0], (Property<z3d, Float>) property, this.Y0 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new fyb(this));
            animatorSet.setInterpolator(r63.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.L0[0].isEnabled();
        TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
        if (isEnabled == (tL_wallPaper != null)) {
            return;
        }
        if (tL_wallPaper == null) {
            this.L0[0].a(false, true);
        }
        this.L0[0].setEnabled(this.Y0 != null);
        if (this.Y0 != null) {
            this.L0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (am.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[0], (Property<z3d, Float>) View.ALPHA, this.Y0 == null ? 0.0f : 1.0f));
        z3d z3dVar2 = this.L0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(z3dVar2, (Property<z3d, Float>) property2, this.Y0 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.L0[1], (Property<z3d, Float>) property2, this.Y0 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(r63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new gyb(this));
        animatorSet2.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x008a, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0088, code lost:
    
        if (r3 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r12 != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r23.d1 != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(boolean z) {
        int i;
        byte b;
        char c;
        float f;
        int i2;
        yxb yxbVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        hwb hwbVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = hwbVar != null ? (int) hwbVar.l : getThemedColor(jwb.Ge);
            } else if (b2 == 1) {
                i3 = jwb.D0(jwb.Ge);
                long j = hwbVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.D1 instanceof w4d) {
                    i3 = this.e1;
                }
                i3 = 0;
            }
            if (i3 == 0 || this.n1 < 0.0f) {
                this.z0.getImageReceiver().P(null);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
            }
        }
        byte b3 = 2;
        if (this.F0 != null) {
            if (b2 != 2) {
                if (b2 == 1) {
                    int D0 = jwb.D0(jwb.Fe);
                    long j2 = hwbVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        D0 = i6;
                    } else if (j2 != 0) {
                        D0 = 0;
                    }
                }
                z2 = false;
            }
            boolean z3 = this.F0.getTag() != null;
            this.F0.setTag(z2 ? 1 : null);
            if (z3 != z2) {
                if (z2) {
                    this.F0.setVisibility(0);
                }
                AnimatorSet animatorSet = this.J0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.J0 = animatorSet2;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.F0, (Property<yxb, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<yxb, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.F0, (Property<yxb, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    z3d z3dVar = this.L0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(z3dVar, (Property<z3d, Float>) property, z2 ? am.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[1], (Property<z3d, Float>) property, z2 ? -am.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.L0[2], (Property<z3d, Float>) property, z2 ? am.M(34.0f) : 0.0f));
                    this.J0.setDuration(180L);
                    this.J0.addListener(new eyb(this, b3));
                    this.J0.setInterpolator(r63.g);
                    this.J0.start();
                } else {
                    i = 0;
                    b = 3;
                    c = 4;
                    f = 1.0f;
                    i2 = 5;
                    this.F0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.F0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.F0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.L0[0].setTranslationX(z2 ? am.M(34.0f) : 0.0f);
                    this.L0[1].setTranslationX(z2 ? -am.M(34.0f) : 0.0f);
                    this.L0[2].setTranslationX(z2 ? am.M(34.0f) : 0.0f);
                }
                yxbVar = this.G0;
                if (yxbVar == null) {
                    int i7 = yxbVar.getTag() != null ? 1 : i;
                    this.G0.setTag(1);
                    if (i7 != 1) {
                        this.G0.setVisibility(i);
                        AnimatorSet animatorSet3 = this.K0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        if (!z) {
                            float f2 = f;
                            this.G0.setAlpha(f2);
                            this.G0.setScaleX(f2);
                            this.G0.setScaleY(f2);
                            this.M0[0].setTranslationX(-am.M(34.0f));
                            this.M0[1].setTranslationX(am.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.K0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.G0, (Property<yxb, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.G0, (Property<yxb, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.G0, (Property<yxb, Float>) View.SCALE_Y, f);
                        z3d z3dVar2 = this.M0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(z3dVar2, (Property<z3d, Float>) property2, -am.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.M0[1], (Property<z3d, Float>) property2, am.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.K0.setDuration(180L);
                        this.K0.addListener(new eyb(this, b));
                        this.K0.setInterpolator(r63.g);
                        this.K0.start();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i = 0;
        b = 3;
        c = 4;
        f = 1.0f;
        i2 = 5;
        yxbVar = this.G0;
        if (yxbVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ewb ewbVar) {
        this.a.a = ewbVar;
    }

    public final void t1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof c98) {
                ((c98) childAt).w(true);
            }
        }
    }

    @Override // ss3
    public final void h(long j, long j2) {
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }

    public zyb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new ayb(this);
        this.d = true;
        this.n = 1;
        wvb wvbVar = new wvb(this, 0, false);
        this.T = wvbVar;
        wvb wvbVar2 = new wvb(this, 0, true);
        this.U = wvbVar2;
        wvb wvbVar3 = new wvb(this, 1, false);
        this.V = wvbVar3;
        wvb wvbVar4 = new wvb(this, 1, true);
        this.W = wvbVar4;
        this.Z = -1;
        this.a0 = new nxb(this, (byte) 0);
        this.y0 = new pyb[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new ry4(getParentActivity(), new tf8(this, (byte) 26));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof w4d) {
            w4d w4dVar = (w4d) obj;
            this.G1 = w4dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = w4dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = w4dVar.h;
                this.n1 = f;
                if (f < 0.0f && !jwb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        wvbVar.v = true;
        wvbVar3.v = true;
        wvbVar2.v = true;
        wvbVar4.v = true;
    }

    public zyb(iwb iwbVar) {
        this(iwbVar, false, 0, false, false);
    }
}
