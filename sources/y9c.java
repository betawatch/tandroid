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
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.tlgen.TLMethod_account_getWallPapers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class y9c extends e implements ex3, r28 {
    public u9c A0;
    public hid A1;
    public final o9c[] B0;
    public Bitmap B1;
    public o9c C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public p9c E1;
    public ts5 F0;
    public p9c F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public v8c H0;
    public Bitmap H1;
    public final int I;
    public x8c I0;
    public boolean I1;
    public final int J;
    public x8c J0;
    public boolean J1;
    public final int K;
    public ImageView K0;
    public boolean K1;
    public final int L;
    public ImageView L0;
    public String L1;
    public final boolean M;
    public AnimatorSet M0;
    public int M1;
    public final long N;
    public AnimatorSet N0;
    public x9c N1;
    public final long O;
    public thd[] O0;
    public long O1;
    public final long P;
    public thd[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public vi9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public t7c U0;
    public ValueAnimator U1;
    public mg5 V;
    public w9c V0;
    public hp8 V1;
    public final r6c W;
    public bi6 W0;
    public w8c W1;
    public final r6c X;
    public tr5 X0;
    public final n45 X1;
    public final r6c Y;
    public y11 Y0;
    public boolean Y1;
    public final r6c Z;
    public ArrayList Z0;
    public boolean Z1;
    public final z8c a;
    public q a0;
    public final HashMap a1;
    public TL_stories.TL_premium_boostsStatus a2;
    public final byte b;
    public int b0;
    public TLRPC.TL_wallPaper b1;
    public float b2;
    public Scroller c;
    public int c0;
    public TLRPC.TL_wallPaper c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public TLRPC.TL_wallPaper d1;
    public float d2;
    public a92 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public cb1 f0;
    public int f1;
    public boolean f2;
    public FrameLayout g0;
    public int g1;
    public int g2;
    public TextView h;
    public TextView h0;
    public int h1;
    public ValueAnimator h2;
    public TextView i0;
    public int i1;
    public boolean i2;
    public final c7c j0;
    public int j1;
    public TextView j2;
    public final boolean k0;
    public int k1;
    public WeakReference k2;
    public final boolean l0;
    public int l1;
    public BitmapDrawable l2;
    public final boolean m0;
    public int m1;
    public ik1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public y3d o0;
    public int o1;
    public ValueAnimator o2;
    public b9c p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public un9 s0;
    public float s1;
    public ra2 t0;
    public float t1;
    public uy4 u0;
    public q9c u1;
    public qh7 v0;
    public nr2 v1;
    public final b7c w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public t8c z0;
    public og0 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public y9c(c7c c7cVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        b7c i2;
        this.a = new z8c(this);
        this.d = true;
        this.n = 1;
        r6c r6cVar = new r6c(this, 0, false);
        this.W = r6cVar;
        r6c r6cVar2 = new r6c(this, 0, true);
        this.X = r6cVar2;
        r6c r6cVar3 = new r6c(this, 1, false);
        this.Y = r6cVar3;
        r6c r6cVar4 = new r6c(this, 1, true);
        this.Z = r6cVar4;
        this.c0 = -1;
        this.d0 = new l8c(this, (byte) 0);
        this.B0 = new o9c[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new n45(getParentActivity(), new r29((Object) this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = c7cVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = c7cVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.H = i2.d;
                this.I = i2.e;
                this.J = i2.f;
                this.K = i2.g;
                this.L = i2.h;
                this.M = i2.i;
                this.N = i2.j;
                this.O = i2.k;
                this.P = i2.l;
                this.Q = i2.m;
                this.R = i2.p;
                this.S = i2.o;
                this.T = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = c7cVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.b1 = i2.s;
            }
        }
        if (i2 != null) {
            this.J1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.q1 = i2.p;
            }
            d7c.M = d7c.B0();
            d7c.O = true;
            d7c.P = true;
            d7c.q(c7cVar, false, false);
        }
        v28.e().k(v28.D4, new Object[0]);
        r6cVar.v = true;
        r6cVar3.v = true;
        r6cVar2.v = true;
        r6cVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof nh8) {
                ((nh8) childAt).w(true);
            }
        }
    }

    @Override // ex3
    public final void G(boolean z) {
        w1();
    }

    @Override // ex3
    public final void S(String str) {
        w1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        o9c o9cVar = this.C0;
        byte b = 1;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o9cVar, (Property<o9c, Float>) View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, (Property<o9c, Float>) View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o9cVar, (Property<o9c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<o9c, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, (Property<o9c, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, (Property<o9c, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(k93.g);
        this.G0.addListener(new d9c(this, b));
        this.G0.start();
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
    public final void W0(boolean z) {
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
        TLRPC.UserFull c2;
        byte b = 2;
        if (this.O1 < 0) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
            if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
                getMessagesController().I0().b(this.O1, this.a2, new o8c(this, b));
                return;
            } else if (this.a2 == null) {
                return;
            }
        }
        if (!getUserConfig().p() && z) {
            showDialog(new a19((e) this, 22, true));
            return;
        }
        c7c c7cVar = d7c.I;
        String h = c7cVar.h(null, this.K1);
        int i8 = 0;
        String h2 = this.K1 ? c7cVar.h(null, false) : h;
        File e = uhd.e(h);
        Object obj3 = this.G1;
        if (obj3 instanceof TLRPC.TL_wallPaper) {
            Bitmap bitmap = this.C1;
            if (bitmap != null) {
                try {
                    uhd.c(bitmap, Bitmap.CompressFormat.JPEG, e);
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    try {
                        uhd.c(imageReceiver.m(), Bitmap.CompressFormat.JPEG, e);
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                    }
                }
                z2 = false;
                if (!z2) {
                    TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.G1;
                    mk4.I(this.currentAccount);
                    try {
                        z2 = uhd.a(mk4.M(tL_wallPaper3.document, null, true, true), e);
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        z2 = false;
                    }
                }
                j = 0;
            }
            z2 = true;
            if (!z2) {
            }
            j = 0;
        } else if (obj3 instanceof qid) {
            TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
            if (tL_wallPaper4 == null || tL_wallPaper4.document == null) {
                j = 0;
            } else {
                try {
                    mk4.I(this.currentAccount);
                    j = 0;
                    try {
                        did.e(wu5.c(aid.b(this.b1)), new zqb(mk4.M(this.b1.document, null, true, true), (byte) 4));
                    } catch (Throwable th) {
                        th = th;
                        rk4.g(th, true);
                        z2 = true;
                        z3 = false;
                        i = 4;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i9 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        y6c y6cVar = new y6c();
                        y6cVar.a = h2;
                        y6cVar.b = h;
                        y6cVar.c = str;
                        y6cVar.i = this.K1;
                        y6cVar.j = this.J1;
                        y6cVar.d = i8;
                        y6cVar.e = i4;
                        y6cVar.f = i3;
                        y6cVar.g = i5;
                        y6cVar.h = i2;
                        if (this.R1) {
                        }
                        y6cVar.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof qid) {
                        }
                        j2 = this.O1;
                        y6cVar.n = j2;
                        if (j2 != j) {
                        }
                        y6cVar.o = z;
                        cq7.w1(this.currentAccount).R4(file2, y6cVar, str == null && this.O1 == j, 0L);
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
            if (obj3 instanceof rid) {
                rid ridVar = (rid) obj3;
                if (ridVar.b != 0 || "t".equals(ridVar.a)) {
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
                        if (!this.f2 || this.c2 == this.d2) {
                            i = 4;
                            File file3 = ridVar.e;
                            file = file3 != null ? file3 : ridVar.d;
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap((int) this.e2, this.H1.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            i = 4;
                            canvas.translate(-((this.c2 / this.b2) * (this.H1.getWidth() - createBitmap.getWidth())), 0.0f);
                            canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
                            File file4 = new File(mk4.B(4), Utilities.b.nextInt() + ".jpg");
                            ridVar.d = file4;
                            uhd.c(createBitmap, Bitmap.CompressFormat.JPEG, file4);
                            createBitmap.recycle();
                            file = ridVar.d;
                        }
                        z3 = file.equals(e);
                        if (z3) {
                            z2 = true;
                        } else {
                            try {
                                z2 = uhd.a(file, e);
                            } catch (Exception e6) {
                                e = e6;
                                rk4.g(e, true);
                                z2 = false;
                                if (this.K1) {
                                }
                                obj = this.G1;
                                int i92 = 45;
                                if (obj instanceof TLRPC.TL_wallPaper) {
                                }
                                y6c y6cVar2 = new y6c();
                                y6cVar2.a = h2;
                                y6cVar2.b = h;
                                y6cVar2.c = str;
                                y6cVar2.i = this.K1;
                                y6cVar2.j = this.J1;
                                y6cVar2.d = i8;
                                y6cVar2.e = i4;
                                y6cVar2.f = i3;
                                y6cVar2.g = i5;
                                y6cVar2.h = i2;
                                if (this.R1) {
                                }
                                y6cVar2.k = this.q1;
                                obj2 = this.G1;
                                if (obj2 instanceof qid) {
                                }
                                j2 = this.O1;
                                y6cVar2.n = j2;
                                if (j2 != j) {
                                }
                                y6cVar2.o = z;
                                cq7.w1(this.currentAccount).R4(file2, y6cVar2, str == null && this.O1 == j, 0L);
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
                        rk4.g(e, true);
                        z2 = false;
                        if (this.K1) {
                        }
                        obj = this.G1;
                        int i922 = 45;
                        if (obj instanceof TLRPC.TL_wallPaper) {
                        }
                        y6c y6cVar22 = new y6c();
                        y6cVar22.a = h2;
                        y6cVar22.b = h;
                        y6cVar22.c = str;
                        y6cVar22.i = this.K1;
                        y6cVar22.j = this.J1;
                        y6cVar22.d = i8;
                        y6cVar22.e = i4;
                        y6cVar22.f = i3;
                        y6cVar22.g = i5;
                        y6cVar22.h = i2;
                        if (this.R1) {
                        }
                        y6cVar22.k = this.q1;
                        obj2 = this.G1;
                        if (obj2 instanceof qid) {
                        }
                        j2 = this.O1;
                        y6cVar22.n = j2;
                        if (j2 != j) {
                        }
                        y6cVar22.o = z;
                        cq7.w1(this.currentAccount).R4(file2, y6cVar22, str == null && this.O1 == j, 0L);
                        if (z5) {
                        }
                        z7 = z6;
                        if (z7) {
                        }
                    }
                }
            } else {
                i = 4;
                if (obj3 instanceof p17) {
                    p17 p17Var = (p17) obj3;
                    TLRPC.Photo photo = p17Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y = mk4.y(photo.sizes, this.M1, true, null, false);
                        mk4.I(this.currentAccount);
                        w = mk4.M(y, null, true, true);
                    } else {
                        w = sz5.w(p17Var.C);
                    }
                    try {
                        z2 = uhd.a(w, e);
                    } catch (Exception e8) {
                        rk4.g(e8, true);
                        z2 = false;
                    }
                    z3 = false;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (this.K1) {
                try {
                    uhd.c(this.B1, Bitmap.CompressFormat.JPEG, uhd.e(h2));
                    z2 = true;
                } catch (Throwable th3) {
                    rk4.g(th3, true);
                    z2 = false;
                }
            }
            obj = this.G1;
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
            } else if (obj instanceof qid) {
                if ("d".equals(((qid) obj).a)) {
                    i6 = 0;
                    i7 = 0;
                    str2 = "d";
                    f = 0.0f;
                    i4 = 0;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                    String str3 = tL_wallPaper5 != null ? tL_wallPaper5.slug : "c";
                    int i10 = this.e1;
                    f = 0.0f;
                    i4 = this.g1;
                    i6 = this.h1;
                    i7 = this.i1;
                    i9222 = this.m1;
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
                if (obj instanceof rid) {
                    rid ridVar2 = (rid) obj;
                    String str5 = ridVar2.a;
                    z4 = z3;
                    file2 = ridVar2.d;
                    str = str5;
                    i2 = 45;
                    tL_wallPaper = null;
                } else {
                    if (obj instanceof p17) {
                        p17 p17Var2 = (p17) obj;
                        TLRPC.Photo photo2 = p17Var2.K;
                        if (photo2 != null) {
                            tL_wallPaper2 = null;
                            TLRPC.PhotoSize y2 = mk4.y(photo2.sizes, this.M1, true, null, false);
                            mk4.I(this.currentAccount);
                            w2 = mk4.M(y2, null, true, true);
                        } else {
                            tL_wallPaper2 = null;
                            w2 = sz5.w(p17Var2.C);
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
            y6c y6cVar222 = new y6c();
            y6cVar222.a = h2;
            y6cVar222.b = h;
            y6cVar222.c = str;
            y6cVar222.i = this.K1;
            y6cVar222.j = this.J1;
            y6cVar222.d = i8;
            y6cVar222.e = i4;
            y6cVar222.f = i3;
            y6cVar222.g = i5;
            y6cVar222.h = i2;
            if (this.R1) {
                float f3 = this.s1;
                if (f3 >= f) {
                    y6cVar222.k = f3;
                    obj2 = this.G1;
                    if (obj2 instanceof qid) {
                        qid qidVar = (qid) obj2;
                        String str6 = ("c".equals(str) || "t".equals(str) || "d".equals(str)) ? null : str;
                        float f4 = qidVar.h;
                        if (f4 < f && !d7c.I.o()) {
                            f4 *= -1.0f;
                        }
                        if (qidVar.k != null && qidVar.b == i8 && qidVar.c == i4 && qidVar.d == i3 && qidVar.e == i5 && TextUtils.equals(qidVar.a, str6) && qidVar.f == i2 && (this.b1 == null || Math.abs(f4 - this.q1) < 0.001f)) {
                            TLRPC.WallPaper wallPaper = qidVar.k;
                            y6cVar222.l = wallPaper.id;
                            y6cVar222.m = wallPaper.access_hash;
                        }
                    }
                    j2 = this.O1;
                    y6cVar222.n = j2;
                    if (j2 != j && (c2 = getMessagesController().c2(this.O1)) != null) {
                        y6cVar222.t = c2.wallpaper;
                    }
                    y6cVar222.o = z;
                    cq7.w1(this.currentAccount).R4(file2, y6cVar222, str == null && this.O1 == j, 0L);
                    if (z5) {
                        z6 = true;
                    } else {
                        if (this.O1 != j) {
                            if (file2 == null || getMessagesController().P2 != y6cVar222) {
                                z8 = false;
                                mj2.e(this.currentAccount).s(this.O1, null, y6cVar222, this.v0, new wd((byte) 10));
                            } else {
                                tL_wallPaper = new TLRPC.TL_wallPaper();
                                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                                tL_wallPaper.settings = tL_wallPaperSettings;
                                tL_wallPaperSettings.intensity = (int) (y6cVar222.k * 100.0f);
                                tL_wallPaperSettings.blur = y6cVar222.i;
                                tL_wallPaperSettings.motion = y6cVar222.j;
                                tL_wallPaper.uploadingImage = file2.getAbsolutePath();
                                Bitmap createBitmap2 = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                                Canvas canvas2 = new Canvas(createBitmap2);
                                float max = Math.max(50.0f / this.C0.getMeasuredWidth(), 50.0f / this.C0.getMeasuredHeight());
                                canvas2.scale(max, max);
                                int measuredHeight = this.C0.getMeasuredHeight();
                                int measuredWidth = this.C0.getMeasuredWidth();
                                o9c o9cVar = this.C0;
                                if (measuredHeight > measuredWidth) {
                                    f2 = f;
                                    canvas2.translate(f2, (-(o9cVar.getMeasuredHeight() - this.C0.getMeasuredWidth())) / 2.0f);
                                } else {
                                    f2 = f;
                                    canvas2.translate((-(o9cVar.getMeasuredWidth() - this.C0.getMeasuredHeight())) / 2.0f, f2);
                                }
                                float f5 = this.s1;
                                this.s1 = f2;
                                this.C0.draw(canvas2);
                                this.s1 = f5;
                                Utilities.blurBitmap(createBitmap2, 3);
                                tL_wallPaper.stripedThumb = createBitmap2;
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                epa.B(this.currentAccount);
                                tL_messageService.random_id = epa.D();
                                tL_messageService.dialog_id = this.O1;
                                tL_messageService.unread = true;
                                tL_messageService.out = true;
                                int i12 = getUserConfig().i();
                                tL_messageService.id = i12;
                                tL_messageService.local_id = i12;
                                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
                                if (fh2.T(O0)) {
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_messageService.from_id = tL_peerChannel;
                                    tL_peerChannel.channel_id = O0.id;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_messageService.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = O0.id;
                                } else {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_messageService.from_id = tL_peerUser;
                                    tL_peerUser.user_id = getUserConfig().e();
                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                    tL_messageService.peer_id = tL_peerUser2;
                                    tL_peerUser2.user_id = this.O1;
                                }
                                tL_messageService.flags |= 256;
                                tL_messageService.date = getConnectionsManager().getCurrentTime();
                                TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = new TLRPC.TL_messageActionSetChatWallPaper();
                                tL_messageService.action = tL_messageActionSetChatWallPaper;
                                tL_messageActionSetChatWallPaper.wallpaper = tL_wallPaper;
                                tL_messageActionSetChatWallPaper.for_both = z;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new qh7(this.currentAccount, tL_messageService, false, false));
                                new ArrayList().add(tL_messageService);
                                cq7.w1(this.currentAccount).F5(0, this.O1, arrayList);
                                if (this.O1 >= j) {
                                    TLRPC.UserFull c22 = getMessagesController().c2(this.O1);
                                    if (c22 != null) {
                                        c22.wallpaper = tL_wallPaper;
                                        v28.f(this.currentAccount).k(v28.G0, Long.valueOf(this.O1), c22);
                                    }
                                } else {
                                    TLRPC.ChatFull P0 = getMessagesController().P0(-this.O1);
                                    if (P0 != null) {
                                        P0.wallpaper = tL_wallPaper;
                                        v28 f6 = v28.f(this.currentAccount);
                                        z8 = false;
                                        Object[] objArr = new Object[i];
                                        objArr[0] = P0;
                                        objArr[1] = 0;
                                        Boolean bool = Boolean.FALSE;
                                        objArr[2] = bool;
                                        objArr[3] = bool;
                                        f6.k(v28.V, objArr);
                                    }
                                }
                                z8 = false;
                            }
                            this.i2 = true;
                            x9c x9cVar = this.N1;
                            if (x9cVar != null) {
                                x9cVar.a(tL_wallPaper);
                            }
                            finishFragment();
                            z7 = z8;
                            if (z7) {
                                x9c x9cVar2 = this.N1;
                                if (x9cVar2 != null) {
                                    x9cVar2.a(tL_wallPaper);
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        d7c.Z = getThemedColor(d7c.Wc);
                        d7c.I.v("t".equals(y6cVar222.c) ? null : y6cVar222);
                        z6 = true;
                        d7c.t1(true);
                        if (!z4) {
                            sz5.z().N(Utilities.a(e.getAbsolutePath()) + "@100_100");
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                }
            }
            y6cVar222.k = this.q1;
            obj2 = this.G1;
            if (obj2 instanceof qid) {
            }
            j2 = this.O1;
            y6cVar222.n = j2;
            if (j2 != j) {
                y6cVar222.t = c2.wallpaper;
            }
            y6cVar222.o = z;
            cq7.w1(this.currentAccount).R4(file2, y6cVar222, str == null && this.O1 == j, 0L);
            if (z5) {
            }
            z7 = z6;
            if (z7) {
            }
        }
        z3 = false;
        i = 4;
        if (this.K1) {
        }
        obj = this.G1;
        int i92222 = 45;
        if (obj instanceof TLRPC.TL_wallPaper) {
        }
        y6c y6cVar2222 = new y6c();
        y6cVar2222.a = h2;
        y6cVar2222.b = h;
        y6cVar2222.c = str;
        y6cVar2222.i = this.K1;
        y6cVar2222.j = this.J1;
        y6cVar2222.d = i8;
        y6cVar2222.e = i4;
        y6cVar2222.f = i3;
        y6cVar2222.g = i5;
        y6cVar2222.h = i2;
        if (this.R1) {
        }
        y6cVar2222.k = this.q1;
        obj2 = this.G1;
        if (obj2 instanceof qid) {
        }
        j2 = this.O1;
        y6cVar2222.n = j2;
        if (j2 != j) {
        }
        y6cVar2222.o = z;
        cq7.w1(this.currentAccount).R4(file2, y6cVar2222, str == null && this.O1 == j, 0L);
        if (z5) {
        }
        z7 = z6;
        if (z7) {
        }
    }

    public final void X0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (z) {
                return;
            }
            finishFragment();
            return;
        }
        d7c.o();
        v28.e().n(this, v28.I4);
        b7c b7cVar = this.w;
        if (b == 1) {
            if (this.l0) {
                b7cVar.c = this.y;
                b7cVar.d = this.H;
                b7cVar.e = this.I;
                b7cVar.f = this.J;
                b7cVar.g = this.K;
                b7cVar.h = this.L;
                b7cVar.i = this.M;
                b7cVar.j = this.N;
                b7cVar.k = this.O;
                b7cVar.l = this.P;
                b7cVar.m = this.Q;
                b7cVar.n = this.T;
                b7cVar.o = this.S;
                b7cVar.p = this.R;
            }
            d7c.y1(this.j0, false, true, false, false, false);
        } else {
            if (b7cVar != null) {
                d7c.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                c7c c7cVar = this.j0;
                if (c7cVar.b != null && d7c.H.get(c7cVar.k()) == null) {
                    new File(c7cVar.b).delete();
                }
            }
        }
        if (z) {
            return;
        }
        finishFragment();
    }

    public final BitmapDrawable Y0(Drawable drawable) {
        WeakReference weakReference = this.k2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.l2;
        }
        WeakReference weakReference2 = this.k2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.k2 = null;
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            this.l2 = null;
            return null;
        }
        this.k2 = new WeakReference(drawable);
        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, 24);
        ColorFilter colorFilter = drawable.getColorFilter();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.3f);
        cn.p2(colorMatrix, 0.94f);
        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        drawable.draw(new Canvas(createBitmap));
        drawable.setColorFilter(colorFilter);
        Utilities.blurBitmap(createBitmap, 3);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
        this.l2 = bitmapDrawable;
        bitmapDrawable.setFilterBitmap(true);
        return this.l2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r0.p == r6.q1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z0(boolean z) {
        if (this.b == 1) {
            b7c b7cVar = this.w;
            if (b7cVar.c == this.y && b7cVar.d == this.H && b7cVar.e == this.I && b7cVar.f == this.J && b7cVar.g == this.K && b7cVar.h == this.L && b7cVar.i == this.M && b7cVar.j == this.N && b7cVar.k == this.O && b7cVar.l == this.P && b7cVar.m == this.Q && Math.abs(b7cVar.p - this.R) <= 0.001f && b7cVar.n == this.T) {
                String str = b7cVar.o;
                TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                if (str.equals(tL_wallPaper != null ? tL_wallPaper.slug : "")) {
                    if (this.b1 != null) {
                        if (b7cVar.q == this.J1) {
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131745506, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131745507, null);
            alertDialog$Builder.j(uo6.M0(2131745508, null), new n8c(this, (byte) 3));
            alertDialog$Builder.g(uo6.M0(2131747145, null), new n8c(this, (byte) 4));
            showDialog(efVar);
            return false;
        }
        return true;
    }

    public final void a1() {
        int themedColor;
        a92 a92Var = this.e;
        int i = 0;
        if (a92Var != null) {
            a92Var.I(getThemedColor(d7c.A8));
            this.e.O(getThemedColor(d7c.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(d7c.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        v8c v8cVar = this.H0;
        if (v8cVar != null) {
            v8cVar.invalidate();
        }
        if (this.u1 != null) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var == null || dx5Var.getBottomSheet() == null) {
                setNavigationBarColor(getThemedColor(d7c.b5));
            } else {
                this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i2 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i2];
                if (thdVar != null) {
                    thdVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                thd[] thdVarArr2 = this.P0;
                if (i >= thdVarArr2.length) {
                    break;
                }
                thd thdVar2 = thdVarArr2[i];
                if (thdVar2 != null) {
                    thdVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            f8c.X(textView, d7c.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        uy4 uy4Var = this.u0;
        if (uy4Var != null) {
            uy4Var.updateColors();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.c5));
        hashSet.add(Integer.valueOf(d7c.b5));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Yb));
        hashSet.add(Integer.valueOf(d7c.Zd));
        hashSet.add(Integer.valueOf(d7c.dc));
        hashSet.add(Integer.valueOf(d7c.Yd));
        hashSet.add(Integer.valueOf(d7c.Qb));
        hashSet.add(Integer.valueOf(d7c.Ld));
        hashSet.add(Integer.valueOf(d7c.Ob));
        hashSet.add(Integer.valueOf(d7c.Jd));
        hashSet.add(Integer.valueOf(d7c.Lb));
        hashSet.add(Integer.valueOf(d7c.Fd));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.Pc));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.Cj));
        hashSet.add(Integer.valueOf(d7c.De));
        hashSet.add(Integer.valueOf(d7c.Ee));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.v8));
    }

    public final int b1() {
        return fh2.U(this.currentAccount, -this.O1) ? getMessagesController().r4.v2.f() : getMessagesController().r4.n2.f();
    }

    public final ArrayList c1() {
        m30 m30Var = new m30(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        arrayList.add(new h8c(this.x0, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.A8));
        arrayList.add(new h8c(this.x0, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new h8c(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                arrayList.add(new h8c(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
                arrayList.add(new h8c(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
            }
            arrayList.add(new h8c(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C5));
            if (t7Var != null) {
                m30 m30Var2 = new m30(qVar, (byte) 5);
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.A6));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.y8));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.z8));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.T0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.S0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.R0.length; i5++) {
            }
            r6c r6cVar = this.W;
            r6c r6cVar2 = this.Y;
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.ob));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.pb));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.qb));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((h8c) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r7.pattern == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0fa4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e0f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x090b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0917 A[EDGE_INSN: B:247:0x0917->B:248:0x0917 BREAK  A[LOOP:2: B:197:0x082c->B:224:0x090b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0da1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0dab  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[LOOP:0: B:45:0x019c->B:47:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cb A[EDGE_INSN: B:48:0x01cb->B:49:0x01cb BREAK  A[LOOP:0: B:45:0x019c->B:47:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e0c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e4c  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        boolean z;
        dx5 dx5Var;
        final byte b;
        byte b2;
        int i;
        o9c[] o9cVarArr;
        boolean z2;
        c7c c7cVar;
        int i2;
        float f;
        int i3;
        int i4;
        Object obj;
        int i5;
        byte b3;
        int i6;
        int i7;
        final int i8;
        z8c z8cVar;
        int i9;
        byte b4;
        byte b5;
        final int i10;
        FrameLayout.LayoutParams e;
        float f2;
        float f3;
        ViewGroup[] viewGroupArr;
        ?? r9;
        byte b6;
        final byte b7;
        dx5 dx5Var2;
        int i11;
        this.W.p = getResourceProvider();
        this.X.p = getResourceProvider();
        this.Y.p = getResourceProvider();
        this.Z.p = getResourceProvider();
        byte b8 = 1;
        this.hasOwnBackground = true;
        q9c q9cVar = this.u1;
        byte b9 = 0;
        boolean z3 = (q9cVar == null || this.O1 == 0) ? false : true;
        this.Q1 = z3;
        if (z3) {
            Object obj2 = this.G1;
            if (!(obj2 instanceof rid)) {
                if (obj2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                    if (tL_wallPaper.document != null) {
                    }
                }
            }
            z = true;
            this.R1 = z;
            if (z) {
                this.t1 = q9cVar.a() ? 1.0f : 0.0f;
            }
            dx5Var = this.parentLayout;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).y()) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.r0 = new FrameLayout(context);
            b = 3;
            if (this.R1 && xwa.Q < 3) {
                cn.h3(new l8c(this, b), 2000L);
            }
            this.actionBar.z().a(0, R.drawable.outline_header_search).M().K(new k9c()).setSearchFieldHint(uo6.L0(2131745398));
            this.actionBar.setBackButtonDrawable(new df7());
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitle(uo6.L0(2131743621));
            irb irbVar = new irb(b, context, this);
            this.r0 = irbVar;
            f8c.h(d7c.X5, getResourceProvider(), irbVar);
            this.r0.addView(this.actionBar, eff.c(-2.0f, -1));
            un9 un9Var = new un9(context);
            this.s0 = un9Var;
            un9Var.setVerticalScrollBarEnabled(true);
            this.s0.setItemAnimator(null);
            this.s0.setLayoutAnimation(null);
            this.s0.setLayoutManager(new bi6(1, false));
            final byte b10 = 2;
            this.s0.setVerticalScrollbarPosition(!uo6.a0 ? 1 : 2);
            un9 un9Var2 = this.s0;
            b2 = this.b;
            un9Var2.setPadding(0, 0, 0, cn.M(b2 == 0 ? 12.0f : 0.0f));
            this.s0.setOnItemClickListener(new m5(b9));
            this.r0.addView(this.s0, eff.e(-1, -1, 51));
            uy4 uy4Var = new uy4(context, this.resourceProvider);
            this.u0 = uy4Var;
            uy4Var.setImageResource(R.drawable.floating_pencil);
            this.r0.addView(this.u0, uy4.b());
            ra2 ra2Var = new ra2(context);
            this.t0 = ra2Var;
            this.s0.setAdapter(ra2Var);
            this.y0 = new m7(b, context, this);
            this.A0 = new u9c(this, context);
            this.x0 = createActionBar(context);
            if (cn.S1()) {
                this.x0.setOccupyStatusBar(false);
            }
            this.x0.setBackButtonDrawable(new ag0(false));
            this.x0.setActionBarMenuOnItemClick(new n9c(this));
            i = 0;
            while (true) {
                o9cVarArr = this.B0;
                if (i < 2) {
                    break;
                }
                o9cVarArr[i] = new o9c(this, (Activity) getContext());
                this.y0.addView(o9cVarArr[i], eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                i++;
            }
            o9c o9cVar = o9cVarArr[0];
            this.C0 = o9cVar;
            o9cVar.setVisibility(0);
            o9cVarArr[1].setVisibility(8);
            if (b2 == 2) {
                this.C0.getImageReceiver().k1 = new n8c(this, b9);
            }
            z2 = this.A0.e;
            byte b11 = 6;
            c7cVar = this.j0;
            if (!z2) {
                this.x0.setTitle("Telegram Beta Chat");
                this.x0.setSubtitle(uo6.G(505, "Members", new Object[0]));
            } else if (b2 == 2) {
                long j = this.O1;
                a aVar = this.x0;
                if (j != 0) {
                    aVar.setTitle(uo6.L0(2131742298));
                } else {
                    aVar.setTitle(uo6.L0(2131753695));
                }
                s6 z4 = this.x0.z();
                Object obj3 = this.G1;
                if ((obj3 instanceof rid) && ((rid) obj3).e != null) {
                    z4.a(7, R.drawable.msg_header_draw);
                }
                if (this.O1 == 0) {
                    boolean z5 = e41.a;
                    Object obj4 = this.G1;
                    if (((obj4 instanceof qid) && !"d".equals(((qid) obj4).a)) || (this.G1 instanceof TLRPC.TL_wallPaper)) {
                        z4.a(5, R.drawable.msg_header_share);
                    }
                }
                if (this.O1 != 0 && this.Q1) {
                    vi9 vi9Var = new vi9(R.raw.sun, cn.M(28.0f), cn.M(28.0f), true, null);
                    this.S1 = vi9Var;
                    this.T1 = z4.c(6, vi9Var);
                    this.S1.h = true;
                    q9c q9cVar2 = this.u1;
                    if (q9cVar2 == null || q9cVar2.a()) {
                        this.S1.I(35);
                        this.S1.L(36);
                    } else {
                        this.S1.L(0);
                        this.S1.I(0);
                    }
                    this.S1.d0 = true;
                    int t0 = d7c.t0(d7c.D9);
                    this.S1.M(t0, "Sunny");
                    this.S1.M(t0, "Path 6");
                    this.S1.M(t0, "Path");
                    this.S1.M(t0, "Path 5");
                    this.S1.j();
                }
            } else if (b2 == 1) {
                s6 z6 = this.x0.z();
                this.f = z6.d(4, uo6.L0(2131745508));
                a92 a92Var = new a92(this, context, z6);
                this.e = a92Var;
                a92Var.setSubMenuOpenSide(1);
                this.e.g(2, uo6.L0(2131751939));
                this.e.g(1, uo6.L0(2131751938));
                this.e.g(3, uo6.L0(2131751937));
                a92 a92Var2 = this.e;
                a92Var2.V = false;
                a92Var2.setForceSmoothKeyboard(true);
                this.x0.addView(this.e, eff.d(-2, -1.0f, 51, cn.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                this.e.setOnClickListener(new View.OnClickListener(this) { // from class: m8c
                    public final /* synthetic */ y9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b12 = b10;
                        y9c y9cVar = this.b;
                        switch (b12) {
                            case 0:
                                y9cVar.X0(false);
                                break;
                            case 1:
                                y9cVar.h1();
                                break;
                            case 2:
                                y9cVar.e.U(null, null);
                                break;
                            case 3:
                                y9cVar.W0(false);
                                break;
                            default:
                                y9cVar.W0(true);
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
                int i12 = d7c.u8;
                f8c.X(textView2, i12, getResourceProvider());
                this.h.setTypeface(cn.o());
                this.h.setText(uo6.L0(2131751938));
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                f8c.x(this.h, mutate, i12, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                this.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
                this.h.setCompoundDrawablePadding(cn.M(4.0f));
                this.h.setPadding(0, 0, cn.M(10.0f), 0);
                this.e.addView(this.h, eff.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 1.0f));
            } else {
                TLRPC.TL_theme tL_theme = c7cVar.J;
                String l = tL_theme != null ? tL_theme.title : c7cVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf >= 0) {
                    l = l.substring(0, lastIndexOf);
                }
                this.x0.setTitle(l);
                TLRPC.TL_theme tL_theme2 = c7cVar.J;
                if (tL_theme2 == null || (i2 = tL_theme2.installs_count) <= 0) {
                    this.x0.setSubtitle(uo6.w((System.currentTimeMillis() / 1000) - 3600, null));
                } else {
                    this.x0.setSubtitle(uo6.G(i2, "ThemeInstallCount", new Object[0]));
                }
            }
            this.z0 = new t8c(this, context);
            u8c u8cVar = new u8c(this);
            u8cVar.C = false;
            this.z0.setItemAnimator(u8cVar);
            this.z0.setVerticalScrollBarEnabled(true);
            this.z0.setOverScrollMode(2);
            t8c t8cVar = this.z0;
            if (b2 != 2) {
                t8cVar.setPadding(0, cn.M(4.0f), 0, (cn.M(72 + ((this.P1 || this.O1 <= 0) ? 0 : 58)) - 12) + (e1() ? cn.n : 0));
            } else if (b2 == 1) {
                t8cVar.setPadding(0, cn.M(4.0f), 0, cn.M(16.0f));
            } else {
                t8cVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
            }
            this.z0.setClipToPadding(false);
            this.z0.setLayoutManager(new bi6(1, true));
            this.z0.setVerticalScrollbarPosition(!uo6.a0 ? 1 : 2);
            m7 m7Var = this.y0;
            t8c t8cVar2 = this.z0;
            if (b2 != 1) {
                m7Var.addView(t8cVar2, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 273.0f));
                this.z0.setOnItemClickListener(new n8c(this, b8));
                f = 16.0f;
                i3 = -1;
            } else {
                f = 16.0f;
                i3 = -1;
                m7Var.addView(t8cVar2, eff.e(-1, -1, 51));
            }
            this.z0.setOnScrollListener(new wbb(this, b11));
            this.y0.addView(this.x0, eff.c(-2.0f, i3));
            hid hidVar = new hid(context);
            this.A1 = hidVar;
            hidVar.n = new n8c(this, b10);
            b7c b7cVar = this.w;
            if (b2 != 1 || b2 == 2) {
                if (b2 != 2) {
                    v8c v8cVar = new v8c(this, context, e1());
                    this.H0 = v8cVar;
                    v8cVar.setWillNotDraw(false);
                    i4 = 2;
                    this.H0.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f) + (e1() ? cn.n : 0));
                    this.y0.addView(this.H0, eff.e(-1, 0, 81));
                    p9c p9cVar = new p9c(this, context);
                    this.E1 = p9cVar;
                    slf.b(p9cVar, 0.033f, 1.2f);
                    u1(false);
                    this.E1.setOnClickListener(new View.OnClickListener(this) { // from class: m8c
                        public final /* synthetic */ y9c b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b12 = b;
                            y9c y9cVar = this.b;
                            switch (b12) {
                                case 0:
                                    y9cVar.X0(false);
                                    break;
                                case 1:
                                    y9cVar.h1();
                                    break;
                                case 2:
                                    y9cVar.e.U(null, null);
                                    break;
                                case 3:
                                    y9cVar.W0(false);
                                    break;
                                default:
                                    y9cVar.W0(true);
                                    break;
                            }
                        }
                    });
                    if (this.O1 <= 0 || this.P1 || this.v0 != null) {
                        this.H0.addView(this.E1, eff.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    } else {
                        p9c p9cVar2 = new p9c(this, context);
                        this.F1 = p9cVar2;
                        slf.b(p9cVar2, 0.033f, 1.2f);
                        TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.O1));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        if (!getUserConfig().p()) {
                            spannableStringBuilder.append((CharSequence) "l ");
                            spannableStringBuilder.setSpan(new nr2(R.drawable.msg_mini_lock3), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) uo6.Z(2131754164, lvc.r(b22)));
                        this.F1.c(spannableStringBuilder);
                        try {
                            p9c p9cVar3 = this.F1;
                            p9cVar3.c(s24.l(p9cVar3.a(), this.F1.a.g(), false));
                        } catch (Exception unused) {
                        }
                        final byte b12 = 4;
                        this.F1.setOnClickListener(new View.OnClickListener(this) { // from class: m8c
                            public final /* synthetic */ y9c b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b122 = b12;
                                y9c y9cVar = this.b;
                                switch (b122) {
                                    case 0:
                                        y9cVar.X0(false);
                                        break;
                                    case 1:
                                        y9cVar.h1();
                                        break;
                                    case 2:
                                        y9cVar.e.U(null, null);
                                        break;
                                    case 3:
                                        y9cVar.W0(false);
                                        break;
                                    default:
                                        y9cVar.W0(true);
                                        break;
                                }
                            }
                        });
                        this.H0.addView(this.E1, eff.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 58.0f));
                        this.H0.addView(this.F1, eff.d(-1, 48.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                    }
                    if (this.R1) {
                        hp8 hp8Var = new hp8(this, (Activity) getContext());
                        this.V1 = hp8Var;
                        hp8Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
                        this.y0.addView(this.V1, eff.e(v28.y3, 76, 49));
                        w8c w8cVar = new w8c(getContext(), 3);
                        this.W1 = w8cVar;
                        w8cVar.c(this.s1);
                        this.W1.b();
                        w8c w8cVar2 = this.W1;
                        w8cVar2.h = new o8c(this, b9);
                        this.V1.addView(w8cVar2);
                        q9c q9cVar3 = this.u1;
                        if (q9cVar3 != null) {
                            this.W1.setVisibility(q9cVar3.a() ? 0 : 8);
                            this.W1.setAlpha(this.u1.a() ? 1.0f : 0.0f);
                            this.W1.c(this.u1.a() ? this.s1 : 0.0f);
                        }
                    }
                } else {
                    i4 = 2;
                }
                Rect rect = new Rect();
                Drawable e2 = y50.e(context, R.drawable.sheet_shadow_round);
                this.r = e2;
                e2.getPadding(rect);
                Drawable drawable = this.r;
                int themedColor = getThemedColor(d7c.X5);
                this.s = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                hd9.o(new TextPaint(1), cn.M(14.0f));
                obj = this.G1;
                if (b2 != 1 || (obj instanceof qid)) {
                    if ((obj instanceof qid) || !"d".equals(((qid) obj).a)) {
                        i5 = 3;
                        String[] strArr = new String[i5];
                        int[] iArr = new int[i5];
                        this.O0 = new thd[i5];
                        if (i5 != 0) {
                            this.D0 = new FrameLayout(context);
                            if (b2 == 1 || (this.G1 instanceof qid)) {
                                strArr[0] = uo6.L0(2131753699);
                                strArr[1] = uo6.L0(2131753696);
                                strArr[i4] = uo6.L0(2131753697);
                            } else {
                                strArr[0] = uo6.L0(2131753704);
                                strArr[1] = uo6.L0(2131753697);
                            }
                            b3 = 1;
                            i7 = 0;
                            int i13 = 0;
                            while (i13 < i5) {
                                int ceil = (int) Math.ceil(r8.measureText(strArr[i13]));
                                iArr[i13] = ceil;
                                i7 = Math.max(i7, ceil);
                                i13++;
                                i5 = i5;
                            }
                            i6 = i5;
                            x8c x8cVar = new x8c(this, context, (byte) 0);
                            this.I0 = x8cVar;
                            x8cVar.setWillNotDraw(false);
                            this.I0.setVisibility(this.g1 != 0 ? 0 : 4);
                            this.I0.setScaleX(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setScaleY(this.g1 != 0 ? 1.0f : 0.1f);
                            this.I0.setAlpha(this.g1 != 0 ? 1.0f : 0.0f);
                            this.I0.setTag(this.g1 != 0 ? 1 : null);
                            this.D0.addView(this.I0, eff.e(48, 48, 17));
                            this.I0.setOnClickListener(new y8c(this, b9));
                            ImageView imageView = new ImageView(context);
                            this.K0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.K0.setImageResource(R.drawable.bg_rotate_large);
                            this.I0.addView(this.K0, eff.e(-2, -2, 17));
                        } else {
                            b3 = 1;
                            i6 = i5;
                            i7 = 0;
                        }
                        i8 = 0;
                        while (true) {
                            z8cVar = this.a;
                            i9 = i6;
                            if (i8 >= i9) {
                                break;
                            }
                            c7c c7cVar2 = c7cVar;
                            this.O0[i8] = new thd(context, ((b2 == b3 || (this.G1 instanceof qid)) && i8 == 0) ? false : true, this.C0, z8cVar);
                            this.O0[i8].setBackgroundColor(this.e1);
                            thd thdVar = this.O0[i8];
                            String str = strArr[i8];
                            int i14 = iArr[i8];
                            thdVar.h = str;
                            thdVar.n = i14;
                            thdVar.r = i7;
                            int i15 = 1;
                            if (b2 != 1) {
                                if (this.G1 instanceof qid) {
                                    i15 = 1;
                                } else {
                                    thdVar.a(i8 == 0 ? this.K1 : this.J1, false);
                                    int M = cn.M(56.0f) + i7;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, -2);
                                    layoutParams.gravity = 17;
                                    if (i9 != 3) {
                                        if (i8 == 0 || i8 == 2) {
                                            layoutParams.leftMargin = cn.M(10.0f) + (M / 2);
                                        } else {
                                            layoutParams.rightMargin = cn.M(10.0f) + (M / 2);
                                        }
                                    } else if (i8 == 1) {
                                        layoutParams.leftMargin = cn.M(10.0f) + (M / 2);
                                    } else {
                                        layoutParams.rightMargin = cn.M(10.0f) + (M / 2);
                                    }
                                    this.D0.addView(this.O0[i8], layoutParams);
                                    final thd thdVar2 = this.O0[i8];
                                    final byte b13 = 0;
                                    thdVar2.setOnClickListener(new View.OnClickListener(this) { // from class: p8c
                                        public final /* synthetic */ y9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b14 = b13;
                                            thd thdVar3 = thdVar2;
                                            int i16 = i8;
                                            y9c y9cVar = this.b;
                                            switch (b14) {
                                                case 0:
                                                    byte b15 = y9cVar.b;
                                                    FrameLayout[] frameLayoutArr = y9cVar.Q0;
                                                    if (y9cVar.D0.getAlpha() == 1.0f && y9cVar.w1 == null) {
                                                        if ((b15 != 1 && !(y9cVar.G1 instanceof qid)) || i16 != 2) {
                                                            if (i16 != 1 || (b15 != 1 && !(y9cVar.G1 instanceof qid))) {
                                                                if (!(y9cVar.G1 instanceof qid)) {
                                                                    if (b15 != 1) {
                                                                        thdVar3.a(!thdVar3.w, true);
                                                                        boolean z7 = thdVar3.w;
                                                                        if (i16 != 0) {
                                                                            y9cVar.J1 = z7;
                                                                            y9cVar.A1.b(z7);
                                                                            y9cVar.V0();
                                                                            break;
                                                                        } else {
                                                                            y9cVar.K1 = z7;
                                                                            if (z7) {
                                                                                y9cVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            y9cVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (y9cVar.O0[1].w) {
                                                                    y9cVar.d1 = y9cVar.b1;
                                                                    y9cVar.C0.setImageDrawable(null);
                                                                    y9cVar.b1 = null;
                                                                    y9cVar.J1 = false;
                                                                    y9cVar.w1();
                                                                    y9cVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            y9cVar.s1(0, true, true);
                                                                        } else {
                                                                            y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    y9cVar.m1(y9cVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        y9cVar.s1(1, true, true);
                                                                    } else {
                                                                        y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                y9cVar.O0[1].a(y9cVar.b1 != null, true);
                                                                y9cVar.A1();
                                                                y9cVar.U0.n1();
                                                                y9cVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            thdVar3.a(!thdVar3.w, true);
                                                            boolean z8 = thdVar3.w;
                                                            y9cVar.J1 = z8;
                                                            y9cVar.A1.b(z8);
                                                            y9cVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (y9cVar.E0.getAlpha() == 1.0f && i16 == 0) {
                                                        thdVar3.a(!thdVar3.w, true);
                                                        y9cVar.w.i = thdVar3.w;
                                                        d7c.s1(true, true);
                                                        y9cVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    if (i8 != 2) {
                                        this.O0[i8].setAlpha(0.0f);
                                        this.O0[i8].setVisibility(4);
                                    }
                                    i8++;
                                    i6 = i9;
                                    c7cVar = c7cVar2;
                                    i4 = 2;
                                    b3 = 1;
                                }
                            }
                            if (i8 == i15) {
                                thdVar.a((this.b1 == null && (b7cVar == null || TextUtils.isEmpty(b7cVar.o))) ? false : true, false);
                            } else if (i8 == i4) {
                                thdVar.a(this.J1, false);
                            }
                            int M2 = cn.M(56.0f) + i7;
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(M2, -2);
                            layoutParams2.gravity = 17;
                            if (i9 != 3) {
                            }
                            this.D0.addView(this.O0[i8], layoutParams2);
                            final thd thdVar22 = this.O0[i8];
                            final byte b132 = 0;
                            thdVar22.setOnClickListener(new View.OnClickListener(this) { // from class: p8c
                                public final /* synthetic */ y9c b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b14 = b132;
                                    thd thdVar3 = thdVar22;
                                    int i16 = i8;
                                    y9c y9cVar = this.b;
                                    switch (b14) {
                                        case 0:
                                            byte b15 = y9cVar.b;
                                            FrameLayout[] frameLayoutArr = y9cVar.Q0;
                                            if (y9cVar.D0.getAlpha() == 1.0f && y9cVar.w1 == null) {
                                                if ((b15 != 1 && !(y9cVar.G1 instanceof qid)) || i16 != 2) {
                                                    if (i16 != 1 || (b15 != 1 && !(y9cVar.G1 instanceof qid))) {
                                                        if (!(y9cVar.G1 instanceof qid)) {
                                                            if (b15 != 1) {
                                                                thdVar3.a(!thdVar3.w, true);
                                                                boolean z7 = thdVar3.w;
                                                                if (i16 != 0) {
                                                                    y9cVar.J1 = z7;
                                                                    y9cVar.A1.b(z7);
                                                                    y9cVar.V0();
                                                                    break;
                                                                } else {
                                                                    y9cVar.K1 = z7;
                                                                    if (z7) {
                                                                        y9cVar.C0.getImageReceiver().Y0 = true;
                                                                    }
                                                                    y9cVar.v1();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                            break;
                                                        }
                                                    } else {
                                                        if (y9cVar.O0[1].w) {
                                                            y9cVar.d1 = y9cVar.b1;
                                                            y9cVar.C0.setImageDrawable(null);
                                                            y9cVar.b1 = null;
                                                            y9cVar.J1 = false;
                                                            y9cVar.w1();
                                                            y9cVar.V0();
                                                            if (frameLayoutArr[1].getVisibility() == 0) {
                                                                if (b15 == 1) {
                                                                    y9cVar.s1(0, true, true);
                                                                } else {
                                                                    y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                                }
                                                            }
                                                        } else {
                                                            y9cVar.m1(y9cVar.d1 != null ? -1 : 0);
                                                            if (b15 == 1) {
                                                                y9cVar.s1(1, true, true);
                                                            } else {
                                                                y9cVar.s1(i16, frameLayoutArr[i16].getVisibility() != 0, true);
                                                            }
                                                        }
                                                        y9cVar.O0[1].a(y9cVar.b1 != null, true);
                                                        y9cVar.A1();
                                                        y9cVar.U0.n1();
                                                        y9cVar.y1();
                                                        break;
                                                    }
                                                } else {
                                                    thdVar3.a(!thdVar3.w, true);
                                                    boolean z8 = thdVar3.w;
                                                    y9cVar.J1 = z8;
                                                    y9cVar.A1.b(z8);
                                                    y9cVar.V0();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (y9cVar.E0.getAlpha() == 1.0f && i16 == 0) {
                                                thdVar3.a(!thdVar3.w, true);
                                                y9cVar.w.i = thdVar3.w;
                                                d7c.s1(true, true);
                                                y9cVar.z0.n1();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            if (i8 != 2) {
                            }
                            i8++;
                            i6 = i9;
                            c7cVar = c7cVar2;
                            i4 = 2;
                            b3 = 1;
                        }
                        c7c c7cVar3 = c7cVar;
                        b4 = b3;
                        if (b2 == b4) {
                            int[] iArr2 = new int[2];
                            this.P0 = new thd[2];
                            this.E0 = new FrameLayout(context);
                            String[] strArr2 = {uo6.L0(2131753706), uo6.L0(2131753699)};
                            int i16 = 0;
                            int i17 = 0;
                            for (int i18 = 2; i16 < i18; i18 = 2) {
                                int ceil2 = (int) Math.ceil(r8.measureText(strArr2[i16]));
                                iArr2[i16] = ceil2;
                                i17 = Math.max(i17, ceil2);
                                i16++;
                            }
                            if (b7cVar != null) {
                                x8c x8cVar2 = new x8c(this, context, (byte) 1);
                                this.J0 = x8cVar2;
                                x8cVar2.setWillNotDraw(false);
                                this.J0.setVisibility(b7cVar.f != 0 ? 0 : 4);
                                this.J0.setScaleX(b7cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setScaleY(b7cVar.f != 0 ? 1.0f : 0.1f);
                                this.J0.setAlpha(b7cVar.f != 0 ? 1.0f : 0.0f);
                                this.E0.addView(this.J0, eff.e(48, 48, 17));
                                this.J0.setOnClickListener(new y8c(this, (byte) 1));
                                ImageView imageView2 = new ImageView(context);
                                this.L0 = imageView2;
                                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                                this.L0.setImageResource(R.drawable.bg_rotate_large);
                                this.J0.addView(this.L0, eff.e(-2, -2, 17));
                                final int i19 = 0;
                                while (i19 < 2) {
                                    this.P0[i19] = new thd(context, i19 == 0, this.C0, z8cVar);
                                    thd thdVar3 = this.P0[i19];
                                    String str2 = strArr2[i19];
                                    int i20 = iArr2[i19];
                                    thdVar3.h = str2;
                                    thdVar3.n = i20;
                                    thdVar3.r = i17;
                                    if (i19 == 0) {
                                        thdVar3.a(b7cVar.i, false);
                                    }
                                    int M3 = cn.M(56.0f) + i17;
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(M3, -2);
                                    layoutParams3.gravity = 17;
                                    if (i19 == 1) {
                                        layoutParams3.leftMargin = cn.M(10.0f) + (M3 / 2);
                                    } else {
                                        layoutParams3.rightMargin = cn.M(10.0f) + (M3 / 2);
                                    }
                                    this.E0.addView(this.P0[i19], layoutParams3);
                                    final thd thdVar4 = this.P0[i19];
                                    final byte b14 = 1;
                                    thdVar4.setOnClickListener(new View.OnClickListener(this) { // from class: p8c
                                        public final /* synthetic */ y9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b142 = b14;
                                            thd thdVar32 = thdVar4;
                                            int i162 = i19;
                                            y9c y9cVar = this.b;
                                            switch (b142) {
                                                case 0:
                                                    byte b15 = y9cVar.b;
                                                    FrameLayout[] frameLayoutArr = y9cVar.Q0;
                                                    if (y9cVar.D0.getAlpha() == 1.0f && y9cVar.w1 == null) {
                                                        if ((b15 != 1 && !(y9cVar.G1 instanceof qid)) || i162 != 2) {
                                                            if (i162 != 1 || (b15 != 1 && !(y9cVar.G1 instanceof qid))) {
                                                                if (!(y9cVar.G1 instanceof qid)) {
                                                                    if (b15 != 1) {
                                                                        thdVar32.a(!thdVar32.w, true);
                                                                        boolean z7 = thdVar32.w;
                                                                        if (i162 != 0) {
                                                                            y9cVar.J1 = z7;
                                                                            y9cVar.A1.b(z7);
                                                                            y9cVar.V0();
                                                                            break;
                                                                        } else {
                                                                            y9cVar.K1 = z7;
                                                                            if (z7) {
                                                                                y9cVar.C0.getImageReceiver().Y0 = true;
                                                                            }
                                                                            y9cVar.v1();
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    y9cVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                    break;
                                                                }
                                                            } else {
                                                                if (y9cVar.O0[1].w) {
                                                                    y9cVar.d1 = y9cVar.b1;
                                                                    y9cVar.C0.setImageDrawable(null);
                                                                    y9cVar.b1 = null;
                                                                    y9cVar.J1 = false;
                                                                    y9cVar.w1();
                                                                    y9cVar.V0();
                                                                    if (frameLayoutArr[1].getVisibility() == 0) {
                                                                        if (b15 == 1) {
                                                                            y9cVar.s1(0, true, true);
                                                                        } else {
                                                                            y9cVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                        }
                                                                    }
                                                                } else {
                                                                    y9cVar.m1(y9cVar.d1 != null ? -1 : 0);
                                                                    if (b15 == 1) {
                                                                        y9cVar.s1(1, true, true);
                                                                    } else {
                                                                        y9cVar.s1(i162, frameLayoutArr[i162].getVisibility() != 0, true);
                                                                    }
                                                                }
                                                                y9cVar.O0[1].a(y9cVar.b1 != null, true);
                                                                y9cVar.A1();
                                                                y9cVar.U0.n1();
                                                                y9cVar.y1();
                                                                break;
                                                            }
                                                        } else {
                                                            thdVar32.a(!thdVar32.w, true);
                                                            boolean z8 = thdVar32.w;
                                                            y9cVar.J1 = z8;
                                                            y9cVar.A1.b(z8);
                                                            y9cVar.V0();
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (y9cVar.E0.getAlpha() == 1.0f && i162 == 0) {
                                                        thdVar32.a(!thdVar32.w, true);
                                                        y9cVar.w.i = thdVar32.w;
                                                        d7c.s1(true, true);
                                                        y9cVar.z0.n1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i19++;
                                }
                            }
                            b5 = 1;
                        } else {
                            b5 = b4;
                        }
                        if (b2 != b5 || (this.G1 instanceof qid)) {
                            this.K1 = false;
                            i10 = 0;
                            while (i10 < 2) {
                                a9c a9cVar = new a9c(this, context, i10, rect);
                                ViewGroup[] viewGroupArr2 = this.Q0;
                                viewGroupArr2[i10] = a9cVar;
                                if (i10 == 1 || b2 == 2) {
                                    a9cVar.setVisibility(4);
                                }
                                viewGroupArr2[i10].setWillNotDraw(false);
                                int i21 = v28.v4;
                                int i22 = v28.m5;
                                if (b2 == 2) {
                                    if (i10 == 0) {
                                        i22 = 321;
                                    }
                                    e = eff.e(-1, i22, 83);
                                } else {
                                    if (i10 == 0) {
                                        i22 = 273;
                                    }
                                    e = eff.e(-1, i22, 83);
                                }
                                if (i10 == 0) {
                                    if (b2 == 2) {
                                        i21 = 321;
                                    }
                                    f2 = i21;
                                } else {
                                    f2 = 316.0f;
                                }
                                e.height = cn.M(f2);
                                if (e1()) {
                                    e.height += cn.n;
                                }
                                if (i10 == 0) {
                                    Drawable drawable2 = this.r;
                                    Rect rect2 = cn.Q;
                                    drawable2.getPadding(rect2);
                                    e.height = cn.M(12.0f) + rect2.top + e.height;
                                }
                                viewGroupArr2[i10].setPadding(0, i10 == 0 ? cn.M(12.0f) + rect.top : 0, 0, e1() ? cn.n : 0);
                                this.y0.addView(viewGroupArr2[i10], e);
                                if (i10 == 1 || b2 == 2) {
                                    b9c b9cVar = new b9c(this, context, (byte) 0);
                                    ViewGroup[] viewGroupArr3 = this.T0;
                                    viewGroupArr3[i10] = b9cVar;
                                    b9cVar.setWillNotDraw(false);
                                    viewGroupArr3[i10].setPadding(0, cn.M(3.0f), 0, 0);
                                    viewGroupArr3[i10].setClickable(true);
                                    viewGroupArr2[i10].addView(viewGroupArr3[i10], eff.e(-1, 51, 80));
                                    TextView textView3 = new TextView(context);
                                    TextView[] textViewArr = this.R0;
                                    textViewArr[i10] = textView3;
                                    textView3.setTextSize(1, 15.0f);
                                    textViewArr[i10].setTypeface(cn.o());
                                    TextView textView4 = textViewArr[i10];
                                    int i23 = d7c.mf;
                                    f8c.X(textView4, i23, getResourceProvider());
                                    textViewArr[i10].setText(uo6.L0(2131752532));
                                    textViewArr[i10].setGravity(17);
                                    textViewArr[i10].setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                                    TextView textView5 = textViewArr[i10];
                                    int i24 = d7c.c6;
                                    f3 = 21.0f;
                                    f8c.R(textView5, d7c.c0(getThemedColor(i24), 0), null, f8c.M(i24), getResourceProvider());
                                    viewGroupArr = viewGroupArr2;
                                    viewGroupArr3[i10].addView(textViewArr[i10], eff.e(-2, -1, 51));
                                    final byte b15 = 0;
                                    textViewArr[i10].setOnClickListener(new View.OnClickListener(this) { // from class: s8c
                                        public final /* synthetic */ y9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = b15;
                                            int i25 = i10;
                                            y9c y9cVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (y9cVar.w1 == null) {
                                                        if (i25 == 0) {
                                                            y9cVar.m1 = y9cVar.n1;
                                                            y9cVar.n1(y9cVar.l1, 3, true);
                                                            y9cVar.n1(y9cVar.k1, 2, true);
                                                            y9cVar.n1(y9cVar.j1, 1, true);
                                                            y9cVar.n1(y9cVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = y9cVar.c1;
                                                            y9cVar.b1 = tL_wallPaper2;
                                                            o9c o9cVar2 = y9cVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                o9cVar2.setImageDrawable(null);
                                                            } else {
                                                                tz5 b17 = tz5.b(tL_wallPaper2.document);
                                                                String str3 = y9cVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = y9cVar.b1;
                                                                o9cVar2.h(1, tL_wallPaper3.document.size, b17, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            y9cVar.O0[1].a(y9cVar.b1 != null, false);
                                                            float f4 = y9cVar.r1;
                                                            y9cVar.q1 = f4;
                                                            y9cVar.Y0.setProgress(f4);
                                                            y9cVar.C0.getImageReceiver().setAlpha(y9cVar.q1);
                                                            y9cVar.w1();
                                                            y9cVar.A1();
                                                        }
                                                        if (y9cVar.b != 2) {
                                                            if (y9cVar.b1 == null) {
                                                                if (y9cVar.J1) {
                                                                    y9cVar.J1 = false;
                                                                    y9cVar.O0[0].a(false, true);
                                                                    y9cVar.V0();
                                                                }
                                                                y9cVar.y1();
                                                            }
                                                            y9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            y9cVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (y9cVar.w1 == null) {
                                                        if (y9cVar.b != 2) {
                                                            y9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            y9cVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView6 = new TextView(context);
                                    TextView[] textViewArr2 = this.S0;
                                    textViewArr2[i10] = textView6;
                                    textView6.setTextSize(1, 15.0f);
                                    textViewArr2[i10].setTypeface(cn.o());
                                    f8c.X(textViewArr2[i10], i23, getResourceProvider());
                                    textViewArr2[i10].setText(uo6.L0(2131754169));
                                    textViewArr2[i10].setGravity(17);
                                    textViewArr2[i10].setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                                    f8c.R(textViewArr2[i10], d7c.c0(getThemedColor(i24), 0), null, f8c.M(i24), getResourceProvider());
                                    viewGroupArr3[i10].addView(textViewArr2[i10], eff.e(-2, -1, 53));
                                    TextView textView7 = textViewArr2[i10];
                                    r9 = 1;
                                    final char c = 1 == true ? 1 : 0;
                                    textView7.setOnClickListener(new View.OnClickListener(this) { // from class: s8c
                                        public final /* synthetic */ y9c b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b16 = c;
                                            int i25 = i10;
                                            y9c y9cVar = this.b;
                                            switch (b16) {
                                                case 0:
                                                    if (y9cVar.w1 == null) {
                                                        if (i25 == 0) {
                                                            y9cVar.m1 = y9cVar.n1;
                                                            y9cVar.n1(y9cVar.l1, 3, true);
                                                            y9cVar.n1(y9cVar.k1, 2, true);
                                                            y9cVar.n1(y9cVar.j1, 1, true);
                                                            y9cVar.n1(y9cVar.f1, 0, true);
                                                        } else {
                                                            TLRPC.TL_wallPaper tL_wallPaper2 = y9cVar.c1;
                                                            y9cVar.b1 = tL_wallPaper2;
                                                            o9c o9cVar2 = y9cVar.C0;
                                                            if (tL_wallPaper2 == null) {
                                                                o9cVar2.setImageDrawable(null);
                                                            } else {
                                                                tz5 b17 = tz5.b(tL_wallPaper2.document);
                                                                String str3 = y9cVar.L1;
                                                                TLRPC.TL_wallPaper tL_wallPaper3 = y9cVar.b1;
                                                                o9cVar2.h(1, tL_wallPaper3.document.size, b17, null, tL_wallPaper3, str3, null, "jpg");
                                                            }
                                                            y9cVar.O0[1].a(y9cVar.b1 != null, false);
                                                            float f4 = y9cVar.r1;
                                                            y9cVar.q1 = f4;
                                                            y9cVar.Y0.setProgress(f4);
                                                            y9cVar.C0.getImageReceiver().setAlpha(y9cVar.q1);
                                                            y9cVar.w1();
                                                            y9cVar.A1();
                                                        }
                                                        if (y9cVar.b != 2) {
                                                            if (y9cVar.b1 == null) {
                                                                if (y9cVar.J1) {
                                                                    y9cVar.J1 = false;
                                                                    y9cVar.O0[0].a(false, true);
                                                                    y9cVar.V0();
                                                                }
                                                                y9cVar.y1();
                                                            }
                                                            y9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            y9cVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (y9cVar.w1 == null) {
                                                        if (y9cVar.b != 2) {
                                                            y9cVar.s1(0, true, true);
                                                            break;
                                                        } else {
                                                            y9cVar.s1(i25, false, true);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } else {
                                    viewGroupArr = viewGroupArr2;
                                    f3 = 21.0f;
                                    r9 = 1;
                                }
                                if (i10 == r9) {
                                    TextView textView8 = new TextView(context);
                                    this.j2 = textView8;
                                    textView8.setLines(r9);
                                    this.j2.setSingleLine(r9);
                                    this.j2.setText(uo6.L0(2131753703));
                                    f8c.X(this.j2, d7c.A6, getResourceProvider());
                                    this.j2.setTextSize(r9, 20.0f);
                                    this.j2.setTypeface(cn.o());
                                    this.j2.setPadding(cn.M(f3), cn.M(6.0f), cn.M(f3), cn.M(8.0f));
                                    this.j2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                    this.j2.setGravity(16);
                                    viewGroupArr[i10].addView(this.j2, eff.d(-1, 48.0f, 51, 0.0f, 21.0f, 0.0f, 0.0f));
                                    t7c t7cVar = new t7c(context);
                                    this.U0 = t7cVar;
                                    bi6 bi6Var = new bi6(0, false);
                                    this.W0 = bi6Var;
                                    t7cVar.setLayoutManager(bi6Var);
                                    t7c t7cVar2 = this.U0;
                                    w9c w9cVar = new w9c(this, context);
                                    this.V0 = w9cVar;
                                    t7cVar2.setAdapter(w9cVar);
                                    this.U0.i(new wm3((byte) 15));
                                    viewGroupArr[i10].addView(this.U0, eff.d(-1, 100.0f, 51, 0.0f, 76.0f, 0.0f, 0.0f));
                                    this.U0.setOnItemClickListener(new nf9(this, (byte) 24));
                                    tr5 tr5Var = new tr5(context);
                                    this.X0 = tr5Var;
                                    tr5Var.setText(uo6.L0(2131753698));
                                    viewGroupArr[i10].addView(this.X0, eff.d(-1, -2.0f, 51, 0.0f, 175.0f, 0.0f, 0.0f));
                                    y11 y11Var = new y11(context, (z8c) getResourceProvider());
                                    this.Y0 = y11Var;
                                    y11Var.setProgress(this.q1);
                                    this.Y0.setReportChanges(true);
                                    this.Y0.setDelegate(new ef9(this, (byte) 21));
                                    viewGroupArr[i10].addView(this.Y0, eff.d(-1, 38.0f, 51, 5.0f, 211.0f, 5.0f, 0.0f));
                                } else {
                                    q qVar = new q(context, this.l0, new c9c(this));
                                    this.a0 = qVar;
                                    qVar.setResourcesProvider(getResourceProvider());
                                    if (b2 == 1) {
                                        viewGroupArr[i10].addView(this.a0, eff.e(-1, -1, 1));
                                        boolean o = c7cVar3.o();
                                        q qVar2 = this.a0;
                                        if (o) {
                                            qVar2.setMinBrightness(0.2f);
                                        } else {
                                            qVar2.setMinBrightness(0.05f);
                                            this.a0.setMaxBrightness(0.8f);
                                        }
                                        if (b7cVar != null) {
                                            int i25 = b7cVar.d != 0 ? 2 : 1;
                                            q qVar3 = this.a0;
                                            d1(1);
                                            qVar3.f(1, 2, i25, false);
                                            this.a0.e(b7cVar.c, 0);
                                            int i26 = b7cVar.d;
                                            if (i26 != 0) {
                                                this.a0.e(i26, 1);
                                            }
                                        }
                                    } else {
                                        viewGroupArr[i10].addView(this.a0, eff.d(-1, -1.0f, 1, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                }
                                i10++;
                            }
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                            this.y0.setBackgroundColor(-16777216);
                        }
                        b6 = 1;
                        if (b2 != 1 && !(this.G1 instanceof qid)) {
                            this.C0.getImageReceiver().E0 = true;
                        }
                    }
                    i5 = 0;
                    String[] strArr3 = new String[i5];
                    int[] iArr3 = new int[i5];
                    this.O0 = new thd[i5];
                    if (i5 != 0) {
                    }
                    i8 = 0;
                    while (true) {
                        z8cVar = this.a;
                        i9 = i6;
                        if (i8 >= i9) {
                        }
                        i8++;
                        i6 = i9;
                        c7cVar = c7cVar2;
                        i4 = 2;
                        b3 = 1;
                    }
                    c7c c7cVar32 = c7cVar;
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i10 = 0;
                    while (i10 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b6 = 1;
                    if (b2 != 1) {
                        this.C0.getImageReceiver().E0 = true;
                    }
                } else {
                    if (!(obj instanceof rid) || !"t".equals(((rid) obj).a)) {
                        i5 = i4;
                        String[] strArr32 = new String[i5];
                        int[] iArr32 = new int[i5];
                        this.O0 = new thd[i5];
                        if (i5 != 0) {
                        }
                        i8 = 0;
                        while (true) {
                            z8cVar = this.a;
                            i9 = i6;
                            if (i8 >= i9) {
                            }
                            i8++;
                            i6 = i9;
                            c7cVar = c7cVar2;
                            i4 = 2;
                            b3 = 1;
                        }
                        c7c c7cVar322 = c7cVar;
                        b4 = b3;
                        if (b2 == b4) {
                        }
                        if (b2 != b5) {
                        }
                        this.K1 = false;
                        i10 = 0;
                        while (i10 < 2) {
                        }
                        w1();
                        if (!this.C0.getImageReceiver().A()) {
                        }
                        b6 = 1;
                        if (b2 != 1) {
                        }
                    }
                    i5 = 0;
                    String[] strArr322 = new String[i5];
                    int[] iArr322 = new int[i5];
                    this.O0 = new thd[i5];
                    if (i5 != 0) {
                    }
                    i8 = 0;
                    while (true) {
                        z8cVar = this.a;
                        i9 = i6;
                        if (i8 >= i9) {
                        }
                        i8++;
                        i6 = i9;
                        c7cVar = c7cVar2;
                        i4 = 2;
                        b3 = 1;
                    }
                    c7c c7cVar3222 = c7cVar;
                    b4 = b3;
                    if (b2 == b4) {
                    }
                    if (b2 != b5) {
                    }
                    this.K1 = false;
                    i10 = 0;
                    while (i10 < 2) {
                    }
                    w1();
                    if (!this.C0.getImageReceiver().A()) {
                    }
                    b6 = 1;
                    if (b2 != 1) {
                    }
                }
            } else {
                b6 = 1;
            }
            this.z0.setAdapter(this.A0);
            b9c b9cVar2 = new b9c(this, context, b6);
            this.p0 = b9cVar2;
            b9cVar2.setWillNotDraw(false);
            b9c b9cVar3 = this.p0;
            this.fragmentView = b9cVar3;
            ViewTreeObserver viewTreeObserver = b9cVar3.getViewTreeObserver();
            mg5 mg5Var = new mg5(this, (byte) 3);
            this.V = mg5Var;
            viewTreeObserver.addOnGlobalLayoutListener(mg5Var);
            y3d y3dVar = new y3d(context);
            this.o0 = y3dVar;
            y3dVar.b(new kx(this, (byte) 5));
            this.o0.setAdapter(new pn5(this, (byte) 4));
            cn.A3(this.o0, getThemedColor(d7c.m8));
            this.p0.addView(this.o0, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
            UndoView undoView = new UndoView(this, context);
            this.q0 = undoView;
            undoView.setAdditionalTranslationY(cn.M(51.0f));
            this.p0.addView(this.q0, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (b2 != 0) {
                View view = new View(context);
                f8c.h(d7c.P5, getResourceProvider(), view);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, 1, 83);
                layoutParams4.bottomMargin = cn.M(48.0f);
                this.p0.addView(view, layoutParams4);
                FrameLayout frameLayout = new FrameLayout(context);
                this.g0 = frameLayout;
                boolean z7 = this.d;
                if (z7) {
                    int i27 = d7c.X5;
                    frameLayout.setBackgroundColor(z7 ? d7c.D0(i27) : getThemedColor(i27));
                } else {
                    f8c.h(d7c.X5, getResourceProvider(), frameLayout);
                }
                this.p0.addView(this.g0, eff.e(-1, 48, 83));
                cb1 cb1Var = new cb1(this, context);
                this.f0 = cb1Var;
                this.g0.addView(cb1Var, eff.e(22, 8, 17));
                TextView textView9 = new TextView(context);
                this.i0 = textView9;
                textView9.setTextSize(1, 14.0f);
                TextView textView10 = this.i0;
                if (z7) {
                    i11 = d7c.mf;
                    textView10.setTextColor(z7 ? d7c.D0(i11) : getThemedColor(i11));
                } else {
                    i11 = d7c.mf;
                    f8c.X(textView10, i11, getResourceProvider());
                }
                this.i0.setGravity(17);
                this.i0.setBackgroundDrawable(d7c.c0(251658240, 0));
                this.i0.setPadding(cn.M(29.0f), 0, cn.M(29.0f), 0);
                this.i0.setText(uo6.L0(2131752532));
                this.i0.setTypeface(cn.o());
                this.g0.addView(this.i0, eff.e(-2, -1, 51));
                final byte b16 = 0;
                this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: m8c
                    public final /* synthetic */ y9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b16;
                        y9c y9cVar = this.b;
                        switch (b122) {
                            case 0:
                                y9cVar.X0(false);
                                break;
                            case 1:
                                y9cVar.h1();
                                break;
                            case 2:
                                y9cVar.e.U(null, null);
                                break;
                            case 3:
                                y9cVar.W0(false);
                                break;
                            default:
                                y9cVar.W0(true);
                                break;
                        }
                    }
                });
                TextView textView11 = new TextView(context);
                this.h0 = textView11;
                textView11.setTextSize(1, 14.0f);
                TextView textView12 = this.h0;
                if (z7) {
                    textView12.setTextColor(z7 ? d7c.D0(i11) : getThemedColor(i11));
                } else {
                    f8c.X(textView12, i11, getResourceProvider());
                }
                this.h0.setGravity(17);
                this.h0.setBackgroundDrawable(d7c.c0(251658240, 0));
                this.h0.setPadding(cn.M(29.0f), 0, cn.M(29.0f), 0);
                this.h0.setText(uo6.L0(2131754169));
                this.h0.setTypeface(cn.o());
                this.g0.addView(this.h0, eff.e(-2, -1, 53));
                b7 = 1;
                this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: m8c
                    public final /* synthetic */ y9c b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b122 = b7;
                        y9c y9cVar = this.b;
                        switch (b122) {
                            case 0:
                                y9cVar.X0(false);
                                break;
                            case 1:
                                y9cVar.h1();
                                break;
                            case 2:
                                y9cVar.e.U(null, null);
                                break;
                            case 3:
                                y9cVar.W0(false);
                                break;
                            default:
                                y9cVar.W0(true);
                                break;
                        }
                    }
                });
            } else {
                b7 = 1;
            }
            if (b2 == b7 && !d7c.c1() && b7cVar != null && b7cVar.j != 4294967296L) {
                k1();
            }
            this.n0 = c1();
            o1(true);
            z1(false);
            this.c = new Scroller(getContext());
            dx5Var2 = this.parentLayout;
            if (dx5Var2 != null && dx5Var2.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
                if (b2 == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            }
            return this.fragmentView;
        }
        z = false;
        this.R1 = z;
        if (z) {
        }
        dx5Var = this.parentLayout;
        if (dx5Var != null) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.r0 = new FrameLayout(context);
        b = 3;
        if (this.R1) {
            cn.h3(new l8c(this, b), 2000L);
        }
        this.actionBar.z().a(0, R.drawable.outline_header_search).M().K(new k9c()).setSearchFieldHint(uo6.L0(2131745398));
        this.actionBar.setBackButtonDrawable(new df7());
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle(uo6.L0(2131743621));
        irb irbVar2 = new irb(b, context, this);
        this.r0 = irbVar2;
        f8c.h(d7c.X5, getResourceProvider(), irbVar2);
        this.r0.addView(this.actionBar, eff.c(-2.0f, -1));
        un9 un9Var3 = new un9(context);
        this.s0 = un9Var3;
        un9Var3.setVerticalScrollBarEnabled(true);
        this.s0.setItemAnimator(null);
        this.s0.setLayoutAnimation(null);
        this.s0.setLayoutManager(new bi6(1, false));
        final byte b102 = 2;
        this.s0.setVerticalScrollbarPosition(!uo6.a0 ? 1 : 2);
        un9 un9Var22 = this.s0;
        b2 = this.b;
        un9Var22.setPadding(0, 0, 0, cn.M(b2 == 0 ? 12.0f : 0.0f));
        this.s0.setOnItemClickListener(new m5(b9));
        this.r0.addView(this.s0, eff.e(-1, -1, 51));
        uy4 uy4Var2 = new uy4(context, this.resourceProvider);
        this.u0 = uy4Var2;
        uy4Var2.setImageResource(R.drawable.floating_pencil);
        this.r0.addView(this.u0, uy4.b());
        ra2 ra2Var2 = new ra2(context);
        this.t0 = ra2Var2;
        this.s0.setAdapter(ra2Var2);
        this.y0 = new m7(b, context, this);
        this.A0 = new u9c(this, context);
        this.x0 = createActionBar(context);
        if (cn.S1()) {
        }
        this.x0.setBackButtonDrawable(new ag0(false));
        this.x0.setActionBarMenuOnItemClick(new n9c(this));
        i = 0;
        while (true) {
            o9cVarArr = this.B0;
            if (i < 2) {
            }
            o9cVarArr[i] = new o9c(this, (Activity) getContext());
            this.y0.addView(o9cVarArr[i], eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
            i++;
        }
        o9c o9cVar2 = o9cVarArr[0];
        this.C0 = o9cVar2;
        o9cVar2.setVisibility(0);
        o9cVarArr[1].setVisibility(8);
        if (b2 == 2) {
        }
        z2 = this.A0.e;
        byte b112 = 6;
        c7cVar = this.j0;
        if (!z2) {
        }
        this.z0 = new t8c(this, context);
        u8c u8cVar2 = new u8c(this);
        u8cVar2.C = false;
        this.z0.setItemAnimator(u8cVar2);
        this.z0.setVerticalScrollBarEnabled(true);
        this.z0.setOverScrollMode(2);
        t8c t8cVar3 = this.z0;
        if (b2 != 2) {
        }
        this.z0.setClipToPadding(false);
        this.z0.setLayoutManager(new bi6(1, true));
        this.z0.setVerticalScrollbarPosition(!uo6.a0 ? 1 : 2);
        m7 m7Var2 = this.y0;
        t8c t8cVar22 = this.z0;
        if (b2 != 1) {
        }
        this.z0.setOnScrollListener(new wbb(this, b112));
        this.y0.addView(this.x0, eff.c(-2.0f, i3));
        hid hidVar2 = new hid(context);
        this.A1 = hidVar2;
        hidVar2.n = new n8c(this, b102);
        b7c b7cVar2 = this.w;
        if (b2 != 1) {
        }
        if (b2 != 2) {
        }
        Rect rect3 = new Rect();
        Drawable e22 = y50.e(context, R.drawable.sheet_shadow_round);
        this.r = e22;
        e22.getPadding(rect3);
        Drawable drawable3 = this.r;
        int themedColor2 = getThemedColor(d7c.X5);
        this.s = themedColor2;
        drawable3.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        hd9.o(new TextPaint(1), cn.M(14.0f));
        obj = this.G1;
        if (b2 != 1) {
        }
        if (obj instanceof qid) {
        }
        i5 = 3;
        String[] strArr3222 = new String[i5];
        int[] iArr3222 = new int[i5];
        this.O0 = new thd[i5];
        if (i5 != 0) {
        }
        i8 = 0;
        while (true) {
            z8cVar = this.a;
            i9 = i6;
            if (i8 >= i9) {
            }
            i8++;
            i6 = i9;
            c7cVar = c7cVar2;
            i4 = 2;
            b3 = 1;
        }
        c7c c7cVar32222 = c7cVar;
        b4 = b3;
        if (b2 == b4) {
        }
        if (b2 != b5) {
        }
        this.K1 = false;
        i10 = 0;
        while (i10 < 2) {
        }
        w1();
        if (!this.C0.getImageReceiver().A()) {
        }
        b6 = 1;
        if (b2 != 1) {
        }
        this.z0.setAdapter(this.A0);
        b9c b9cVar22 = new b9c(this, context, b6);
        this.p0 = b9cVar22;
        b9cVar22.setWillNotDraw(false);
        b9c b9cVar32 = this.p0;
        this.fragmentView = b9cVar32;
        ViewTreeObserver viewTreeObserver2 = b9cVar32.getViewTreeObserver();
        mg5 mg5Var2 = new mg5(this, (byte) 3);
        this.V = mg5Var2;
        viewTreeObserver2.addOnGlobalLayoutListener(mg5Var2);
        y3d y3dVar2 = new y3d(context);
        this.o0 = y3dVar2;
        y3dVar2.b(new kx(this, (byte) 5));
        this.o0.setAdapter(new pn5(this, (byte) 4));
        cn.A3(this.o0, getThemedColor(d7c.m8));
        this.p0.addView(this.o0, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, b2 != 0 ? 48.0f : 0.0f));
        UndoView undoView2 = new UndoView(this, context);
        this.q0 = undoView2;
        undoView2.setAdditionalTranslationY(cn.M(51.0f));
        this.p0.addView(this.q0, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (b2 != 0) {
        }
        if (b2 == b7) {
            k1();
        }
        this.n0 = c1();
        o1(true);
        z1(false);
        this.c = new Scroller(getContext());
        dx5Var2 = this.parentLayout;
        if (dx5Var2 != null) {
            this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
            if (b2 == 2) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
        return this.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001a, code lost:
    
        if (r4 != r2.j) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002c, code lost:
    
        r4 = r13.O;
        r9 = r13.Q;
        r11 = r13.P;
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
    
        r5 = d7c.C0(d7c.ze);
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
    
        r5 = d7c.C0(d7c.Ae);
        r8 = r2.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0057, code lost:
    
        r5 = d7c.C0(d7c.Be);
        r8 = r2.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0084, code lost:
    
        if (r2.n != r13.T) goto L75;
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
    public final boolean d1(int i) {
        if (!this.l0) {
            b7c b7cVar = this.w;
            if (i == 1 || i == 2) {
                long j = this.N;
                if (j == 0) {
                    int C0 = d7c.C0(d7c.ye);
                    int i2 = (int) b7cVar.j;
                    if (i2 == 0) {
                        i2 = C0;
                    }
                }
            }
            if (i == 1 || i == 3) {
                if (this.y == b7cVar.d) {
                    int i3 = b7cVar.e;
                    int i4 = this.I;
                    if (i4 == 0 ? i3 == 0 || i3 == b7cVar.c : i4 == i3) {
                        int i5 = b7cVar.f;
                        int i6 = this.J;
                        if (i6 == 0 ? i5 == 0 : i6 == i5) {
                            int i7 = b7cVar.g;
                            int i8 = this.K;
                            if (i8 == 0 ? i7 == 0 : i8 == i7) {
                                int i9 = b7cVar.h;
                                int i10 = this.L;
                                if (i10 == 0 ? i9 == 0 : i10 == i9) {
                                    if (this.M == b7cVar.i) {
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        byte b = 1;
        if (i == v28.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                u1(true);
                return;
            }
            return;
        }
        if (i == v28.r4) {
            un9 un9Var = this.s0;
            if (un9Var != null) {
                int childCount = un9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof am3) {
                        ((am3) childAt).g0(0, true);
                    }
                }
                return;
            }
            return;
        }
        if (i == v28.s4) {
            t8c t8cVar = this.z0;
            if (t8cVar != null) {
                t8cVar.n1();
                return;
            }
            return;
        }
        if (i == v28.I4) {
            if (this.y0 != null) {
                o1(true);
                return;
            }
            return;
        }
        if (i == v28.o4) {
            Object obj = this.G1;
            if (obj instanceof rid) {
                rid ridVar = (rid) obj;
                if (ridVar.a == null) {
                    ridVar.a = (String) objArr[0];
                    return;
                }
                return;
            }
            return;
        }
        long j = 0;
        if (i != v28.n4) {
            if (i != v28.D5 || this.O1 == 0) {
                return;
            }
            finishFragment();
            return;
        }
        ArrayList arrayList = (ArrayList) objArr[0];
        this.Z0.clear();
        HashMap hashMap = this.a1;
        hashMap.clear();
        int size = arrayList.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
            if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                TLRPC.Document document = wallPaper.document;
                if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                    this.Z0.add(wallPaper);
                    hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                }
                b7c b7cVar = this.w;
                if (b7cVar != null && (str = b7cVar.o) != null && str.equals(wallPaper.slug)) {
                    this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                    o1(false);
                    w1();
                } else if (b7cVar == null) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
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
        if (!z && (tL_wallPaper = this.b1) != null) {
            this.Z0.add(0, tL_wallPaper);
        }
        w9c w9cVar = this.V0;
        if (w9cVar != null) {
            w9cVar.f();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                j = i57.s(j, wallPaper2.id);
            }
        }
        TLMethod_account_getWallPapers tLMethod_account_getWallPapers = new TLMethod_account_getWallPapers();
        tLMethod_account_getWallPapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getWallPapers, new r8c(this, b)), this.classGuid);
    }

    public boolean e1() {
        dx5 dx5Var = this.parentLayout;
        return (dx5Var == null || dx5Var.getBottomSheet() == null) ? false : true;
    }

    public final void f1() {
        hp8 hp8Var = this.V1;
        if (hp8Var != null) {
            hp8Var.invalidate();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.D0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.E0.getChildAt(i2).invalidate();
            }
        }
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i3 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i3];
                if (thdVar != null) {
                    thdVar.setDimAmount(this.R1 ? this.s1 * this.t1 : 0.0f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof do1) {
                    q1((do1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof do1) {
                    q1((do1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        p9c p9cVar = this.E1;
        if (p9cVar != null) {
            p9cVar.invalidate();
        }
        p9c p9cVar2 = this.F1;
        if (p9cVar2 != null) {
            p9cVar2.invalidate();
        }
        v8c v8cVar = this.H0;
        if (v8cVar != null) {
            v8cVar.invalidate();
        }
    }

    public final void g1(yj1 yj1Var) {
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(23, this.currentAccount, this.a, getParentActivity(), this);
        ph6Var.n1(yj1Var);
        ph6Var.m1(this.a2, true);
        ph6Var.o1(this.O1);
        if (!e1()) {
            ph6Var.K2 = new l8c(this, (byte) 1);
        }
        showDialog(ph6Var);
    }

    @Override // ex3
    public final int getObserverTag() {
        return this.y1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return this.Q1 ? c1() : super.getThemeDescriptions();
    }

    public final void h1() {
        c7c c7cVar = d7c.M;
        if (c7cVar == null) {
            return;
        }
        int i = c7cVar.d0;
        b7c i2 = i >= 0 ? (b7c) c7cVar.e0.get(i) : c7cVar.i(false);
        if (this.w != null) {
            j1();
            d7c.y1(this.j0, true, false, false, false, false);
            if (d7c.M != null) {
                d7c.O = false;
                d7c.P = false;
                d7c.M = null;
            }
            d7c.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            c7c c7cVar2 = this.j0;
            d7c.r(file, c7cVar2.a, c7cVar2.J, false);
            cq7.w1(this.j0.I).O4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            v28.e().k(v28.y4, c7cVar, i2, Boolean.valueOf(this.m0));
        }
        d7c.M1(eVar);
    }

    public final /* synthetic */ void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        b7c b7cVar = this.w;
        byte b = 0;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (b7cVar != null && (str = b7cVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (b7cVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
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
            if (!z2 && (tL_wallPaper = this.b1) != null) {
                this.Z0.add(0, tL_wallPaper);
            }
            w9c w9cVar = this.V0;
            if (w9cVar != null) {
                w9cVar.f();
            }
            qs7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.b1 != null || b7cVar == null || TextUtils.isEmpty(b7cVar.o)) {
            return;
        }
        TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = b7cVar.o;
        tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_account_getWallPaper, new r8c(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b != 2) {
            return false;
        }
        if (!this.f2 || motionEvent == null) {
            return true;
        }
        return motionEvent.getY() <= ((float) (a.getCurrentActionBarHeight() + cn.m));
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        b7c b7cVar = this.w;
        if (b7cVar == null || TextUtils.isEmpty(b7cVar.o) || (tL_wallPaper = this.b1) == null || tL_wallPaper.document == null) {
            return;
        }
        try {
            mk4.I(this.currentAccount);
            did.e(wu5.c(b7cVar.o), new zqb(mk4.M(this.b1.document, null, true, true), (byte) 3));
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        b7c b7cVar;
        int i2;
        if (getParentActivity() == null || this.n == i || this.w1 != null || (b7cVar = this.w) == null) {
            return;
        }
        if (z && i == 2 && (d7c.c1() || b7cVar.j == 4294967296L)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131752493, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (!d7c.c1() || (d7c.c1() && d7c.I.m0.d != 0)) {
                efVar.X = uo6.M0(2131752492, null);
                alertDialog$Builder.j(uo6.M0(2131745679, null), new n8c(this, (byte) 5));
                alertDialog$Builder.g(uo6.M0(2131751694, null), new n8c(this, (byte) 6));
            } else {
                efVar.X = uo6.M0(2131752472, null);
                alertDialog$Builder.j(uo6.M0(2131752495, null), new n8c(this, (byte) 7));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            }
            showDialog(efVar);
            return;
        }
        int i3 = this.n;
        this.n = i;
        if (i == 1) {
            i2 = i3;
            this.h.setText(uo6.M0(2131751938, null));
            int i4 = b7cVar.d != 0 ? 2 : 1;
            q qVar = this.a0;
            d1(1);
            qVar.f(1, 2, i4, false);
            this.a0.e(b7cVar.c, 0);
            int i5 = b7cVar.d;
            if (i5 != 0) {
                this.a0.e(i5, 1);
            }
            if (i2 == 2 || (i2 == 3 && b7cVar.g != 0)) {
                this.A0.s(0);
            }
        } else if (i != 2) {
            if (i == 3) {
                this.h.setText(uo6.M0(2131751937, null));
                int i6 = b7cVar.f != 0 ? b7cVar.h != 0 ? 4 : b7cVar.g != 0 ? 3 : 2 : 1;
                q qVar2 = this.a0;
                d1(3);
                qVar2.f(2, 4, i6, true);
                this.a0.e(b7cVar.h, 3);
                this.a0.e(b7cVar.g, 2);
                this.a0.e(b7cVar.f, 1);
                q qVar3 = this.a0;
                int i7 = b7cVar.e;
                if (i7 == 0) {
                    i7 = b7cVar.c;
                }
                qVar3.e(i7, 0);
                this.P0[1].b(0, b7cVar.e);
                this.P0[1].b(1, b7cVar.f);
                this.P0[1].b(2, b7cVar.g);
                this.P0[1].b(3, b7cVar.h);
                if (b7cVar.g != 0) {
                    u9c u9cVar = this.A0;
                    if (i3 == 1) {
                        u9cVar.i(0);
                    } else {
                        u9cVar.g(0);
                    }
                } else if (i3 == 2) {
                    this.A0.s(0);
                }
                this.z0.C0(0, cn.M(60.0f), null);
                r1();
            }
            i2 = i3;
        } else {
            this.h.setText(uo6.M0(2131751939, null));
            int themedColor = getThemedColor(d7c.ye);
            int i8 = d7c.ze;
            int themedColor2 = d7c.e1(i8) ? getThemedColor(i8) : 0;
            int i9 = d7c.Ae;
            int themedColor3 = d7c.e1(i9) ? getThemedColor(i9) : 0;
            int i10 = d7c.Be;
            int themedColor4 = d7c.e1(i10) ? getThemedColor(i10) : 0;
            long j = b7cVar.k;
            int i11 = (int) j;
            if (i11 == 0 && j != 0) {
                themedColor2 = 0;
            }
            long j2 = b7cVar.l;
            int i12 = (int) j2;
            if (i12 == 0 && j2 != 0) {
                themedColor3 = 0;
            }
            long j3 = b7cVar.m;
            int i13 = (int) j3;
            if (i13 == 0 && j3 != 0) {
                themedColor4 = 0;
            }
            int i14 = (int) b7cVar.j;
            int i15 = (i11 == 0 && themedColor2 == 0) ? 1 : (i13 == 0 && themedColor4 == 0) ? (i12 == 0 && themedColor3 == 0) ? 2 : 3 : 4;
            q qVar4 = this.a0;
            d1(2);
            qVar4.f(2, 4, i15, false);
            q qVar5 = this.a0;
            if (i13 == 0) {
                i13 = themedColor4;
            }
            qVar5.e(i13, 3);
            q qVar6 = this.a0;
            if (i12 == 0) {
                i12 = themedColor3;
            }
            qVar6.e(i12, 2);
            q qVar7 = this.a0;
            if (i11 == 0) {
                i11 = themedColor2;
            }
            qVar7.e(i11, 1);
            q qVar8 = this.a0;
            if (i14 != 0) {
                themedColor = i14;
            }
            qVar8.e(themedColor, 0);
            i2 = i3;
            if (i2 == 1 || b7cVar.g == 0) {
                this.A0.i(0);
            } else {
                this.A0.g(0);
            }
            this.z0.C0(0, cn.M(60.0f), null);
        }
        if (i != 1 && i != 3) {
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
            return;
        }
        if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
            s1(0, true, true);
        }
        if (i != 1) {
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
            return;
        }
        boolean o = this.j0.o();
        q qVar9 = this.a0;
        if (o) {
            qVar9.setMinBrightness(0.2f);
        } else {
            qVar9.setMinBrightness(0.05f);
            this.a0.setMaxBrightness(0.8f);
        }
    }

    public final void m1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper = (i < 0 || i >= this.Z0.size()) ? this.d1 : (TLRPC.TL_wallPaper) this.Z0.get(i);
        if (tL_wallPaper == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        o9c[] o9cVarArr = this.B0;
        o9c o9cVar = o9cVarArr[0];
        o9c o9cVar2 = o9cVarArr[1];
        o9cVarArr[0] = o9cVar2;
        o9cVarArr[1] = o9cVar;
        this.y0.removeView(o9cVar2);
        this.y0.addView(o9cVarArr[0], this.y0.indexOfChild(o9cVarArr[1]) + 1);
        o9c o9cVar3 = o9cVarArr[0];
        this.C0 = o9cVar3;
        o9cVar3.setBackground(o9cVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        o9cVarArr[1].setVisibility(0);
        o9cVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new xg0(this, (byte) 14));
        this.h2.addListener(new d9c(this, (byte) 0));
        this.h2.setInterpolator(k93.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(tz5.b(tL_wallPaper.document), this.L1, null, null, null, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
        this.C0.f();
        this.b1 = tL_wallPaper;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        pu7 pu7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        z1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i3 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i3];
                if (thdVar != null) {
                    thdVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && d7c.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof pu7) {
                pu7Var = (pu7) background;
            } else {
                pu7Var = new pu7();
                pu7Var.t(this.C0);
                if (this.I1) {
                    pu7Var.p(false);
                }
            }
            pu7 pu7Var2 = pu7Var;
            pu7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(pu7Var2);
            this.o1 = pu7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(sg0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = cn.X0(cn.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = cn.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = d7c.Wc;
        boolean e1 = d7c.e1(i4);
        z8c z8cVar = this.a;
        if (!e1 || (this.C0.getBackground() instanceof pu7)) {
            z8cVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        } else if (d7c.r0() instanceof pu7) {
            getThemedColor(i4);
            z8cVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            f8c.s(imageView, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            f8c.s(imageView2, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
        }
        o9c o9cVar = this.C0;
        if (o9cVar != null) {
            o9cVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (d7c.I.o() && (this.C0.getBackground() instanceof pu7)) {
                y11 y11Var = this.Y0;
                if (y11Var != null) {
                    y11Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((pu7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                y11 y11Var2 = this.Y0;
                if (y11Var2 != null) {
                    y11Var2.setTwoSided(false);
                }
            }
            y11 y11Var3 = this.Y0;
            if (y11Var3 != null) {
                y11Var3.setProgress(this.q1);
            }
        }
        t8c t8cVar = this.z0;
        if (t8cVar != null) {
            t8cVar.n1();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.D0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.E0.getChildAt(i6).invalidate();
            }
        }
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
    public final void o1(boolean z) {
        int i;
        int i2;
        int i3;
        Drawable r0;
        o9c o9cVar;
        ImageView imageView;
        ImageView imageView2;
        ColorDrawable colorDrawable;
        pu7 pu7Var;
        b7c b7cVar = this.w;
        byte b = 0;
        byte b2 = this.b;
        if (b2 == 0 && b7cVar == null) {
            this.C0.setBackground(d7c.q0());
        } else {
            if (b2 == 2) {
                Object obj = this.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
                    TLRPC.PhotoSize y = z ? mk4.y(tL_wallPaper.document.thumbs, 100, false, null, false) : null;
                    BitmapDrawable bitmapDrawable = y instanceof TLRPC.TL_photoStrippedSize ? new BitmapDrawable(sz5.B("b", y.bytes)) : null;
                    o9c o9cVar2 = this.C0;
                    o9cVar2.a.Y(tz5.b(tL_wallPaper.document), this.L1, tz5.c(y, tL_wallPaper.document), "100_100_b", bitmapDrawable, tL_wallPaper.document.size, "jpg", tL_wallPaper, 1);
                    o9cVar2.f();
                } else if (obj instanceof qid) {
                    qid qidVar = (qid) obj;
                    int i4 = qidVar.f;
                    int i5 = qidVar.e;
                    int i6 = qidVar.d;
                    int i7 = qidVar.c;
                    int i8 = qidVar.b;
                    this.m1 = i4;
                    n1(i8, 0, false);
                    if (i7 != 0) {
                        n1(i7, 1, false);
                    }
                    n1(i6, 2, false);
                    n1(i5, 3, false);
                    TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
                    if (tL_wallPaper2 != null) {
                        o9c o9cVar3 = this.C0;
                        tz5 b3 = tz5.b(tL_wallPaper2.document);
                        String str = this.L1;
                        TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
                        o9cVar3.h(1, tL_wallPaper3.document.size, b3, null, tL_wallPaper3, str, null, "jpg");
                    } else if ("d".equals(qidVar.a)) {
                        Point point = cn.q;
                        this.C0.setImageBitmap(kzb.d(R.raw.default_pattern, Math.min(point.x, point.y), Math.max(point.x, point.y), Build.VERSION.SDK_INT >= 29 ? 1459617792 : pu7.g(i8, i7, i6, i5)));
                    }
                } else if (obj instanceof rid) {
                    Bitmap bitmap = this.H1;
                    if (bitmap != null) {
                        this.C0.setImageBitmap(bitmap);
                    } else {
                        rid ridVar = (rid) obj;
                        File file = ridVar.e;
                        if (file != null) {
                            this.C0.p(file.getAbsolutePath(), this.L1, null);
                        } else {
                            File file2 = ridVar.d;
                            if (file2 != null) {
                                this.C0.p(file2.getAbsolutePath(), this.L1, null);
                            } else if ("t".equals(ridVar.a)) {
                                this.C0.setImageDrawable(d7c.Z0(false));
                            } else {
                                int i9 = ridVar.b;
                                if (i9 != 0) {
                                    this.C0.setImageResource(i9);
                                }
                            }
                        }
                    }
                } else if (obj instanceof p17) {
                    p17 p17Var = (p17) obj;
                    TLRPC.Photo photo = p17Var.K;
                    if (photo != null) {
                        TLRPC.PhotoSize y2 = mk4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y3 = mk4.y(p17Var.K.sizes, this.M1, true, null, false);
                        TLRPC.PhotoSize photoSize = y3 != y2 ? y3 : null;
                        this.C0.h(1, photoSize != null ? photoSize.size : 0, tz5.i(photoSize, p17Var.K), tz5.i(y2, p17Var.K), p17Var, this.L1, "100_100_b", "jpg");
                    } else {
                        o9c o9cVar4 = this.C0;
                        String str2 = p17Var.C;
                        String str3 = this.L1;
                        String str4 = p17Var.D;
                        o9cVar4.getClass();
                        o9cVar4.l(tz5.g(str2), str3, tz5.g(str4), "100_100_b", null, null, 0, null);
                    }
                }
            } else if (b7cVar == null) {
                this.C0.setBackground(d7c.q0());
            } else {
                og0 og0Var = this.z1;
                if (og0Var != null) {
                    og0Var.dispose();
                    this.z1 = null;
                }
                int C0 = d7c.C0(d7c.ye);
                int i10 = (int) b7cVar.j;
                int i11 = i10 != 0 ? i10 : C0;
                int C02 = d7c.C0(d7c.ze);
                long j = b7cVar.k;
                int i12 = (int) j;
                if (i12 != 0) {
                    C02 = i12;
                } else if (j != 0) {
                    C02 = 0;
                }
                int C03 = d7c.C0(d7c.Ae);
                long j2 = b7cVar.l;
                int i13 = (int) j2;
                if (i13 != 0) {
                    C03 = i13;
                } else if (j2 != 0) {
                    C03 = 0;
                }
                int C04 = d7c.C0(d7c.Be);
                long j3 = b7cVar.m;
                int i14 = (int) j3;
                if (i14 != 0) {
                    C04 = i14;
                } else if (j3 != 0) {
                    i = 0;
                    if (!TextUtils.isEmpty(b7cVar.o) || d7c.c1()) {
                        i2 = C02;
                        i3 = C03;
                        r0 = d7c.r0();
                        if (r0 != null) {
                            if (r0 instanceof pu7) {
                                ((pu7) r0).t(this.C0);
                            }
                            this.C0.setBackground(r0);
                        }
                    } else {
                        if (C03 != 0) {
                            Drawable background = this.C0.getBackground();
                            if (background instanceof pu7) {
                                pu7Var = (pu7) background;
                            } else {
                                pu7Var = new pu7();
                                pu7Var.t(this.C0);
                                if (this.I1) {
                                    pu7Var.p(false);
                                }
                            }
                            pu7 pu7Var2 = pu7Var;
                            i2 = C02;
                            i3 = C03;
                            pu7Var2.q(true, i11, i2, i3, i);
                            colorDrawable = pu7Var2;
                        } else {
                            i2 = C02;
                            i3 = C03;
                            if (i2 != 0) {
                                sg0 sg0Var = new sg0(sg0.c(b7cVar.n), new int[]{i11, i2});
                                this.z1 = sg0Var.f(wvd.a1(3), new h9c(this, b), 100L);
                                colorDrawable = sg0Var;
                            } else {
                                colorDrawable = new ColorDrawable(i11);
                            }
                        }
                        this.C0.setBackground(colorDrawable);
                        TLRPC.TL_wallPaper tL_wallPaper4 = this.b1;
                        if (tL_wallPaper4 != null) {
                            o9c o9cVar5 = this.C0;
                            tz5 b4 = tz5.b(tL_wallPaper4.document);
                            String str5 = this.L1;
                            TLRPC.TL_wallPaper tL_wallPaper5 = this.b1;
                            o9cVar5.h(1, tL_wallPaper5.document.size, b4, null, tL_wallPaper5, str5, null, "jpg");
                        }
                    }
                    if (i2 != 0) {
                        int X0 = cn.X0(i11, false);
                        this.p1 = X0;
                        this.o1 = X0;
                    } else if (i3 != 0) {
                        this.o1 = pu7.g(i11, i2, i3, i);
                        this.p1 = 754974720;
                    } else {
                        int X02 = cn.X0(cn.y0(i11, i2), false);
                        this.p1 = X02;
                        this.o1 = X02;
                    }
                    o9cVar = this.C0;
                    if (o9cVar != null) {
                        o9cVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
                        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
                        this.C0.invalidate();
                        if (d7c.I.o() && (this.C0.getBackground() instanceof pu7)) {
                            y11 y11Var = this.Y0;
                            if (y11Var != null) {
                                y11Var.setTwoSided(true);
                            }
                            if (this.q1 < 0.0f) {
                                this.C0.getImageReceiver().V(((pu7) this.C0.getBackground()).h);
                            }
                        } else {
                            this.C0.getImageReceiver().V(null);
                            y11 y11Var2 = this.Y0;
                            if (y11Var2 != null) {
                                y11Var2.setTwoSided(false);
                            }
                        }
                        y11 y11Var3 = this.Y0;
                        if (y11Var3 != null) {
                            y11Var3.setProgress(this.q1);
                        }
                    }
                    if (this.O0 != null) {
                        int i15 = 0;
                        while (true) {
                            thd[] thdVarArr = this.O0;
                            if (i15 >= thdVarArr.length) {
                                break;
                            }
                            thdVarArr[i15].b(0, i11);
                            this.O0[i15].b(1, i2);
                            this.O0[i15].b(2, i3);
                            this.O0[i15].b(3, i);
                            i15++;
                        }
                    }
                    imageView = this.K0;
                    z8c z8cVar = this.a;
                    if (imageView != null) {
                        f8c.s(imageView, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    imageView2 = this.L0;
                    if (imageView2 != null) {
                        f8c.s(imageView2, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    f1();
                }
                i = C04;
                if (TextUtils.isEmpty(b7cVar.o)) {
                }
                i2 = C02;
                i3 = C03;
                r0 = d7c.r0();
                if (r0 != null) {
                }
                if (i2 != 0) {
                }
                o9cVar = this.C0;
                if (o9cVar != null) {
                }
                if (this.O0 != null) {
                }
                imageView = this.K0;
                z8c z8cVar2 = this.a;
                if (imageView != null) {
                }
                imageView2 = this.L0;
                if (imageView2 != null) {
                }
                f1();
            }
        }
        this.I1 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!Z0(z)) {
            return false;
        }
        X0(true);
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || dx5Var.getBottomSheet() == null) {
            return;
        }
        this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
        if (this.b != 2 || this.O1 == 0) {
            return;
        }
        this.parentLayout.getBottomSheet().t0(-16777216);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.v3);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.s4);
        getNotificationCenter().b(this, v28.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            v28.e().b(this, v28.I4);
        }
        if (b == 2 || b == 1) {
            d7c.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = d7c.f0;
        } else {
            Point point = cn.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / cn.p));
            sb.append("_");
            this.L1 = bxb.j(sb, (int) (max / cn.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            v28.e().b(this, v28.o4);
            v28.e().b(this, v28.n4);
            this.y1 = gx3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                qs7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        v28.f(this.currentAccount).n(this, v28.v3);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.s4);
        getNotificationCenter().n(this, v28.D5);
        b9c b9cVar = this.p0;
        if (b9cVar != null && this.V != null) {
            b9cVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            cn.g3(new ebb((byte) 9));
        }
        int i = v28.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            v28.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            v28.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            v28.e().n(this, v28.o4);
            v28.e().n(this, v28.n4);
        }
        super.onFragmentDestroy();
        Y0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J1) {
            this.A1.b(false);
        }
        d7c.b = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.t0;
        if (ra2Var != null) {
            ra2Var.f();
        }
        u9c u9cVar = this.A0;
        if (u9cVar != null) {
            u9cVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        d7c.b = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                y3d y3dVar = this.o0;
                if (y3dVar != null) {
                    cn.A3(y3dVar, getThemedColor(d7c.m8));
                }
                y11 y11Var = this.Y0;
                if (y11Var != null) {
                    y11Var.setOuterColor(getThemedColor(d7c.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z || this.b != 2) {
            return;
        }
        this.a.k(null, null, null);
        v28.e().k(v28.I4, new Object[0]);
    }

    public final void p1(long j) {
        this.O1 = j;
        this.P1 = j == 0 || j == getUserConfig().e();
    }

    public final void q1(do1 do1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        lqa lqaVar = this.a.c.a[0];
        Bitmap bitmap = lqaVar.g;
        if (bitmap == null || lqaVar.h != null) {
            f = this.c2 + 0.0f;
        } else {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        }
        do1Var.e0(do1Var.getY() - ((-this.C0.N) + 0.0f), f, this.R1 ? this.s1 * this.t1 : 0.0f, this.C0.getMeasuredHeight());
    }

    public final void r1() {
        if (this.y0 == null || this.P0 == null || this.w.g == 0) {
            return;
        }
        SharedPreferences g1 = cq7.g1();
        if (g1.getBoolean("bganimationhint", false)) {
            return;
        }
        if (this.F0 == null) {
            ts5 ts5Var = new ts5(getParentActivity(), 8);
            this.F0 = ts5Var;
            ts5Var.setShowingDuration(5000L);
            this.F0.setAlpha(0.0f);
            this.F0.setVisibility(4);
            this.F0.setText(uo6.M0(2131753705, null));
            this.F0.setExtraTranslationY(cn.M(6.0f));
            this.p0.addView(this.F0, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        cn.h3(new epb(this, g1, (byte) 26), 500L);
    }

    public final void s1(int i, boolean z, boolean z2) {
        int indexOf;
        boolean z3 = z && i == 1 && this.b1 != null;
        byte b = this.b;
        if (z) {
            if (i != 0) {
                this.c1 = this.b1;
                this.r1 = this.q1;
                this.V0.f();
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                    if (tL_wallPaper == null) {
                        indexOf = 0;
                    } else {
                        indexOf = arrayList.indexOf(tL_wallPaper) + (b == 2 ? 1 : 0);
                    }
                    this.W0.g1(indexOf, (this.U0.getMeasuredWidth() - cn.M(124.0f)) / 2);
                }
            } else if (b == 2) {
                this.f1 = this.e1;
                int i2 = this.g1;
                this.j1 = i2;
                int i3 = this.h1;
                this.k1 = i3;
                int i4 = this.i1;
                this.l1 = i4;
                this.n1 = this.T;
                this.a0.f(0, 4, i4 != 0 ? 4 : i3 != 0 ? 3 : i2 != 0 ? 2 : 1, false);
                this.a0.e(this.i1, 3);
                this.a0.e(this.h1, 2);
                this.a0.e(this.g1, 1);
                this.a0.e(this.e1, 0);
            }
        }
        if (b == 1 || b == 2) {
            this.O0[z3 ? (char) 2 : (char) 0].setVisibility(0);
        }
        if (i == 1) {
            y11 y11Var = this.Y0;
            if (!y11Var.Q) {
                float f = this.q1;
                if (f < 0.0f) {
                    float f2 = -f;
                    this.q1 = f2;
                    y11Var.setProgress(f2);
                }
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (!z2) {
            char c = i == 0 ? (char) 1 : (char) 0;
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    this.z0.setTranslationY(i == 1 ? -cn.M(21.0f) : 0.0f);
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
                    if (i == 1) {
                        frameLayoutArr[i].setAlpha(1.0f);
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        frameLayoutArr[c].setAlpha(0.0f);
                    }
                    cn.x1(this.a0.I[1]);
                } else if (b == 2) {
                    this.z0.setTranslationY(cn.M((this.F1 == null ? 0 : 58) + 72) + (-cn.M(i == 0 ? 343.0f : 316.0f)) + (e1() ? cn.n : 0));
                    this.O0[2].setAlpha(z3 ? 1.0f : 0.0f);
                    this.O0[0].setAlpha(z3 ? 0.0f : 1.0f);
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
                    cn.x1(this.a0.I[1]);
                }
            } else {
                this.z0.setTranslationY(0.0f);
                frameLayoutArr[i].setTranslationY(r9.getMeasuredHeight());
                this.O0[0].setAlpha(1.0f);
                this.O0[2].setAlpha(1.0f);
                this.C0.setAlpha(1.0f);
            }
            if (!z) {
                frameLayoutArr[i].setVisibility(4);
            } else if (frameLayoutArr[c].getVisibility() == 0) {
                frameLayoutArr[c].setAlpha(1.0f);
                frameLayoutArr[c].setVisibility(4);
            }
            if (b == 1 || b == 2) {
                this.O0[z3 ? (char) 0 : (char) 2].setVisibility(4);
                return;
            } else {
                if (i == 1) {
                    frameLayoutArr[c].setAlpha(0.0f);
                    return;
                }
                return;
            }
        }
        this.w1 = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        int i5 = i == 0 ? 1 : 0;
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, (Property<t8c, Float>) View.TRANSLATION_Y, i == 1 ? -cn.M(21.0f) : 0.0f));
                thd thdVar = this.O0[2];
                Property property = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(thdVar, (Property<thd, Float>) property, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<thd, Float>) property, z3 ? 0.0f : 1.0f));
                if (i == 1) {
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property, 0.0f, 1.0f));
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i5], (Property<FrameLayout, Float>) property, 0.0f));
                }
                cn.x1(this.a0.I[1]);
            } else if (b == 2) {
                t8c t8cVar = this.z0;
                Property property2 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(t8cVar, (Property<t8c, Float>) property2, cn.M((this.F1 == null ? 0 : 58) + 72) + (-frameLayoutArr[i].getMeasuredHeight()) + (e1() ? cn.n : 0)));
                thd thdVar2 = this.O0[2];
                Property property3 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(thdVar2, (Property<thd, Float>) property3, z3 ? 1.0f : 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[0], (Property<thd, Float>) property3, z3 ? 0.0f : 1.0f));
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
                cn.x1(this.a0.I[1]);
            }
        } else {
            t8c t8cVar2 = this.z0;
            Property property4 = View.TRANSLATION_Y;
            arrayList2.add(ObjectAnimator.ofFloat(t8cVar2, (Property<t8c, Float>) property4, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], (Property<FrameLayout, Float>) property4, r6.getMeasuredHeight()));
            thd thdVar3 = this.O0[0];
            Property property5 = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(thdVar3, (Property<thd, Float>) property5, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], (Property<thd, Float>) property5, 0.0f));
            arrayList2.add(ObjectAnimator.ofFloat(this.C0, (Property<o9c, Float>) property5, 1.0f));
        }
        this.w1.playTogether(arrayList2);
        this.w1.addListener(new g9c(this, z, i5, i, z3));
        this.w1.setInterpolator(k93.g);
        this.w1.setDuration(200L);
        this.w1.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(z6c z6cVar) {
        this.a.a = z6cVar;
    }

    public final void t1() {
        if (this.m2 != null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) (e1() ? this.parentLayout.getBottomSheet().getWindow() : getParentActivity().getWindow()).getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.T1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.T1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.T1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ik1 ik1Var = new ik1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ik1Var;
        ik1Var.setOnTouchListener(new v72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new jk1(this, (byte) 3));
        this.o2.addListener(new d9c(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(xz3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        cn.g3(new l8c(this, (byte) 2));
    }

    public final void u1(boolean z) {
        long j = this.O1;
        if (j > 0) {
            this.E1.c(uo6.M0(2131754165, null));
            return;
        }
        if (j >= 0) {
            this.E1.c(uo6.M0(2131754167, null));
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
        p9c p9cVar = this.E1;
        byte b = 1;
        if (O0 == null) {
            p9cVar.c(uo6.a0(null, null, 2131754166, uo6.M0(2131754900, null).toLowerCase()));
            return;
        }
        p9cVar.c(uo6.a0(null, null, 2131754166, O0.title));
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
            nr2 nr2Var = this.v1;
            if (nr2Var == null) {
                nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
                this.v1 = nr2Var;
                nr2Var.n = 1;
            }
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
            this.E1.b(spannableStringBuilder, z);
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.a2;
        if (tL_premium_boostsStatus2 != null) {
            this.E1.b(null, z);
            return;
        }
        if (this.O1 >= 0 || this.Y1 || this.Z1 || tL_premium_boostsStatus2 != null) {
            return;
        }
        this.Y1 = true;
        getMessagesController().I0().a(this.O1, new o8c(this, b));
    }

    public final void v1() {
        if (this.K1 && this.B1 == null) {
            Bitmap bitmap = this.H1;
            if (bitmap != null) {
                this.C1 = bitmap;
                this.B1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    this.C1 = imageReceiver.m();
                    this.B1 = Utilities.e(imageReceiver.m());
                }
            }
        }
        if (!this.K1) {
            o1(false);
            return;
        }
        Bitmap bitmap2 = this.B1;
        if (bitmap2 != null) {
            this.C0.setImageBitmap(bitmap2);
        }
    }

    public final void w1() {
        long j;
        String str;
        File file;
        FrameLayout frameLayout;
        int i;
        Object obj = this.b1;
        if (obj == null) {
            obj = this.G1;
        }
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = mk4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            mk4.I(this.currentAccount);
            File M = mk4.M(tL_wallPaper.document, null, true, true);
            j = tL_wallPaper.document.size;
            str = t;
            file = M;
        } else {
            if (!(obj instanceof p17)) {
                return;
            }
            p17 p17Var = (p17) obj;
            TLRPC.Photo photo = p17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = mk4.y(photo.sizes, this.M1, true, null, false);
                mk4.I(this.currentAccount);
                file = mk4.M(y, null, true, true);
                str = mk4.t(null, y);
                i = y.size;
            } else {
                file = sz5.w(p17Var.C);
                str = file.getName();
                i = p17Var.G;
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
            gx3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j == 0 || this.O1 != 0) {
                    this.x0.setSubtitle(null);
                } else {
                    this.x0.setSubtitle(cn.j0(j, false, false));
                }
            }
        } else {
            gx3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(uo6.M0(2131748417, null));
            }
            this.C0.invalidate();
        }
        if (this.b1 == null && (frameLayout = this.D0) != null) {
            frameLayout.setAlpha(exists ? 1.0f : 0.5f);
        }
        if (b == 0) {
            this.h0.setEnabled(exists);
            this.h0.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        if (b != 2) {
            this.f.setEnabled(exists);
            this.f.setAlpha(exists ? 1.0f : 0.5f);
            return;
        }
        this.H0.setEnabled(exists);
        p9c p9cVar = this.E1;
        if (p9cVar != null) {
            p9cVar.setAlpha(exists ? 1.0f : 0.5f);
        }
        p9c p9cVar2 = this.F1;
        if (p9cVar2 != null) {
            p9cVar2.setAlpha(exists ? 1.0f : 0.5f);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().V(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof pu7) {
                this.C0.getImageReceiver().V(((pu7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        byte b = this.b;
        if (b == 1 || b == 2) {
            if (this.b1 == null && (this.G1 instanceof qid)) {
                this.O0[2].a(false, true);
            }
            this.O0[this.b1 != null ? (char) 2 : (char) 0].setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            thd thdVar = this.O0[2];
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(thdVar, (Property<thd, Float>) property, this.b1 != null ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.O0[0], (Property<thd, Float>) property, this.b1 != null ? 0.0f : 1.0f));
            animatorSet.addListener(new e9c(this));
            animatorSet.setInterpolator(k93.g);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        boolean isEnabled = this.O0[0].isEnabled();
        TLRPC.TL_wallPaper tL_wallPaper = this.b1;
        if (isEnabled == (tL_wallPaper != null)) {
            return;
        }
        if (tL_wallPaper == null) {
            this.O0[0].a(false, true);
        }
        this.O0[0].setEnabled(this.b1 != null);
        if (this.b1 != null) {
            this.O0[0].setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O0[1].getLayoutParams();
        AnimatorSet animatorSet2 = new AnimatorSet();
        int M = (cn.M(9.0f) + layoutParams.width) / 2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[0], (Property<thd, Float>) View.ALPHA, this.b1 == null ? 0.0f : 1.0f));
        thd thdVar2 = this.O0[0];
        Property property2 = View.TRANSLATION_X;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(thdVar2, (Property<thd, Float>) property2, this.b1 != null ? 0.0f : M));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.O0[1], (Property<thd, Float>) property2, this.b1 == null ? -M : 0.0f));
        animatorSet2.setInterpolator(k93.g);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new f9c(this));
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
    
        if (r23.g1 != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z1(boolean z) {
        int i;
        byte b;
        char c;
        float f;
        int i2;
        x8c x8cVar;
        boolean z2;
        int i3;
        BlendMode blendMode;
        int i4 = Build.VERSION.SDK_INT;
        byte b2 = this.b;
        b7c b7cVar = this.w;
        if (i4 >= 29) {
            if (b2 == 0) {
                i3 = b7cVar != null ? (int) b7cVar.l : getThemedColor(d7c.Ae);
            } else if (b2 == 1) {
                i3 = d7c.C0(d7c.Ae);
                long j = b7cVar.l;
                int i5 = (int) j;
                if (i5 != 0) {
                    i3 = i5;
                }
            } else {
                if (this.G1 instanceof qid) {
                    i3 = this.h1;
                }
                i3 = 0;
            }
            if (i3 == 0 || this.q1 < 0.0f) {
                this.C0.getImageReceiver().O(null);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
            }
        }
        byte b3 = 2;
        if (this.I0 != null) {
            if (b2 != 2) {
                if (b2 == 1) {
                    int C0 = d7c.C0(d7c.ze);
                    long j2 = b7cVar.k;
                    int i6 = (int) j2;
                    if (i6 != 0) {
                        C0 = i6;
                    } else if (j2 != 0) {
                        C0 = 0;
                    }
                }
                z2 = false;
            }
            boolean z3 = this.I0.getTag() != null;
            this.I0.setTag(z2 ? 1 : null);
            if (z3 != z2) {
                if (z2) {
                    this.I0.setVisibility(0);
                }
                AnimatorSet animatorSet = this.M0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.M0 = animatorSet2;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I0, (Property<x8c, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
                    c = 4;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<x8c, Float>) View.SCALE_X, z2 ? 1.0f : 0.0f);
                    f = 1.0f;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.I0, (Property<x8c, Float>) View.SCALE_Y, z2 ? 1.0f : 0.0f);
                    thd thdVar = this.O0[0];
                    Property property = View.TRANSLATION_X;
                    b = 3;
                    i2 = 5;
                    i = 0;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(thdVar, (Property<thd, Float>) property, z2 ? cn.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[1], (Property<thd, Float>) property, z2 ? -cn.M(34.0f) : 0.0f), ObjectAnimator.ofFloat(this.O0[2], (Property<thd, Float>) property, z2 ? cn.M(34.0f) : 0.0f));
                    this.M0.setDuration(180L);
                    this.M0.addListener(new d9c(this, b3));
                    this.M0.setInterpolator(k93.g);
                    this.M0.start();
                } else {
                    i = 0;
                    b = 3;
                    c = 4;
                    f = 1.0f;
                    i2 = 5;
                    this.I0.setAlpha(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleX(z2 ? 1.0f : 0.0f);
                    this.I0.setScaleY(z2 ? 1.0f : 0.0f);
                    this.O0[0].setTranslationX(z2 ? cn.M(34.0f) : 0.0f);
                    this.O0[1].setTranslationX(z2 ? -cn.M(34.0f) : 0.0f);
                    this.O0[2].setTranslationX(z2 ? cn.M(34.0f) : 0.0f);
                }
                x8cVar = this.J0;
                if (x8cVar == null) {
                    int i7 = x8cVar.getTag() != null ? 1 : i;
                    this.J0.setTag(1);
                    if (i7 != 1) {
                        this.J0.setVisibility(i);
                        AnimatorSet animatorSet3 = this.N0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        if (!z) {
                            float f2 = f;
                            this.J0.setAlpha(f2);
                            this.J0.setScaleX(f2);
                            this.J0.setScaleY(f2);
                            this.P0[0].setTranslationX(-cn.M(34.0f));
                            this.P0[1].setTranslationX(cn.M(34.0f));
                            return;
                        }
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.N0 = animatorSet4;
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.J0, (Property<x8c, Float>) View.ALPHA, f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.J0, (Property<x8c, Float>) View.SCALE_X, f);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.J0, (Property<x8c, Float>) View.SCALE_Y, f);
                        thd thdVar2 = this.P0[0];
                        Property property2 = View.TRANSLATION_X;
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(thdVar2, (Property<thd, Float>) property2, -cn.M(34.0f));
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.P0[1], (Property<thd, Float>) property2, cn.M(34.0f));
                        Animator[] animatorArr = new Animator[i2];
                        animatorArr[0] = ofFloat4;
                        animatorArr[1] = ofFloat5;
                        animatorArr[2] = ofFloat6;
                        animatorArr[b] = ofFloat7;
                        animatorArr[c] = ofFloat8;
                        animatorSet4.playTogether(animatorArr);
                        this.N0.setDuration(180L);
                        this.N0.addListener(new d9c(this, b));
                        this.N0.setInterpolator(k93.g);
                        this.N0.start();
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
        x8cVar = this.J0;
        if (x8cVar == null) {
        }
    }

    @Override // ex3
    public final void i(long j, long j2) {
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }

    public y9c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new z8c(this);
        this.d = true;
        this.n = 1;
        r6c r6cVar = new r6c(this, 0, false);
        this.W = r6cVar;
        r6c r6cVar2 = new r6c(this, 0, true);
        this.X = r6cVar2;
        r6c r6cVar3 = new r6c(this, 1, false);
        this.Y = r6cVar3;
        r6c r6cVar4 = new r6c(this, 1, true);
        this.Z = r6cVar4;
        this.c0 = -1;
        this.d0 = new l8c(this, (byte) 0);
        this.B0 = new o9c[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new n45(getParentActivity(), new r29((Object) this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof qid) {
            qid qidVar = (qid) obj;
            this.J1 = qidVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = qidVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = qidVar.h;
                this.q1 = f;
                if (f < 0.0f && !d7c.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        r6cVar.v = true;
        r6cVar3.v = true;
        r6cVar2.v = true;
        r6cVar4.v = true;
    }

    public y9c(c7c c7cVar) {
        this(c7cVar, false, 0, false, false);
    }
}
