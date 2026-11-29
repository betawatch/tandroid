// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xx2 {
    public static TextPaint f0;
    public static volatile xx2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public zz7 C;
    private Path D;
    public boolean E;
    public float F;
    public StaticLayout G;
    public long H;
    public int I;
    public Drawable J;
    public boolean K;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout L;
    public float M;
    public final Paint N;
    public zm8 O;
    public d31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final tx2 U;
    public int V;
    public TLRPC.Document W;
    public caa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public wqb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public er6 j;
    public m8 k;
    public vx2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final g15 s;
    public final lm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public zd y;
    public su z;
    public float e = 0.0f;
    public gs5 q = gs5.e;

    public xx2() {
        g15 g15Var = new g15();
        this.s = g15Var;
        this.t = new lm0(g15Var, g15Var, g15Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = hm.L(200.0f);
        this.N = new Paint(1);
        this.U = new tx2(this);
    }

    public static xx2 e() {
        xx2 xx2Var;
        xx2 xx2Var2 = g0;
        if (xx2Var2 != null) {
            return xx2Var2;
        }
        synchronized (PhotoViewer.class) {
            xx2Var = g0;
            if (xx2Var == null) {
                xx2Var = new xx2();
                g0 = xx2Var;
            }
        }
        return xx2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        g89 g89Var;
        String str2;
        g89 g89Var2;
        vx2 vx2Var = this.l;
        if (vx2Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll d = vx2Var.d();
        TLRPC.PollAnswer g = this.l.g();
        if (d == null || d.poll == null || g == null) {
            return false;
        }
        TLRPC.PollAnswerVoters E1 = s67.E1(d, g.option);
        boolean z = E1 != null && E1.voters > 0 && s67.A(d);
        boolean z2 = (s67.V4(d) || d.poll.closed || this.l.c()) ? false : true;
        boolean z3 = !z2 && s67.D(d);
        if (z) {
            g89 g89Var3 = new g89(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            bw5 bw5Var = new bw5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = bw5Var.B;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = brb.E8;
            bw5Var.U(brb.p1(0.06f, brb.v0(i3, this.c0)));
            om0 k = swd.k(this.c0);
            if (view != null) {
                g89Var = g89Var3;
                str2 = null;
                jm0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                g89Var = g89Var3;
                str2 = null;
            }
            bw5Var.b(R.drawable.ic_ab_back, nd6.M0(2131753717, str2), new lx2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            bw5Var.j();
            s67 y = this.l.y();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && y != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.N() == null || launchActivity.N().getLastFragment() == null) ? null : launchActivity.N().getLastFragment();
                if (lastFragment != null) {
                    scc a = g89Var.a(lastFragment, s67.B0(y.k), y.e1(), g.option, E1.voters, new ox1(this, lastFragment, b2));
                    g89Var2 = g89Var;
                    bw5Var.p(a);
                    g89Var2.setText(nd6.G(E1.voters, "PollVotesCount", new Object[0]));
                    g89Var2.a.d(E1.recent_voters, false);
                    g89Var2.setLayoutParams(dve.o(-1, 48));
                    int i4 = brb.I5;
                    hg0 Y = brb.Y(brb.v0(i4, this.c0), 12, 0);
                    wrb M = asb.M(i4);
                    wqb wqbVar = this.c0;
                    g89Var2.setBackground(Y);
                    asb.j(g89Var2, Y, null, M, wqbVar);
                    g89Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(g89Var2);
                    View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    asb.i(j8Var, asb.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var.setLayoutParams(dve.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                }
            }
            g89Var2 = g89Var;
            g89Var2.setText(nd6.G(E1.voters, "PollVotesCount", new Object[0]));
            g89Var2.a.d(E1.recent_voters, false);
            g89Var2.setLayoutParams(dve.o(-1, 48));
            int i42 = brb.I5;
            hg0 Y2 = brb.Y(brb.v0(i42, this.c0), 12, 0);
            wrb M2 = asb.M(i42);
            wqb wqbVar2 = this.c0;
            g89Var2.setBackground(Y2);
            asb.j(g89Var2, Y2, null, M2, wqbVar2);
            g89Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(g89Var2);
            View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            j8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            asb.i(j8Var2, asb.K(0.06f, i3), this.c0);
            i = -1;
            j8Var2.setLayoutParams(dve.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, nd6.M0(2131746851, null), false, this.c0).setOnClickListener(new kx2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, nd6.M0(2131743447, str), false, this.c0).setOnClickListener(new kx2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            j8Var3.setTag(R.id.fit_width_tag, 1);
            asb.i(j8Var3, asb.K(f2, brb.E8), this.c0);
            j8Var3.setLayoutParams(dve.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        hm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        hm.d3(new ix2(this, (byte) 0), 200L);
        zm8 zm8Var = this.O;
        if (zm8Var != null) {
            zm8Var.animate().alpha(0.0f).translationY(hm.L(56.0f)).setDuration(150L).setInterpolator(r53.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(r53.f).start();
        }
        op7.e().k(op7.k1, 8);
    }

    public final void c() {
        l63 reactionsWindow;
        d31 d31Var = this.P;
        if (d31Var != null && (reactionsWindow = d31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        m8 m8Var = this.k;
        if (m8Var != null) {
            m8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            um8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(hm.L(-12.0f)), r53.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final /* synthetic */ void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.v0(true, false);
        this.v = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(15.0f, 15.0f);
        bitmapShader.setLocalMatrix(matrix);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = this.N;
        paint.setFilterBitmap(true);
        paint.setShader(bitmapShader);
        g15 g15Var = this.s;
        g15Var.a(bitmap2);
        ul0.c(g15Var, this.y);
        this.t.d();
        this.e0 = false;
        su suVar = this.z;
        if (suVar != null) {
            suVar.invalidate();
        }
    }

    public final void g(Canvas canvas) {
        int min;
        Drawable drawable;
        if (this.z != null) {
            boolean z = this.K;
            byte b = 1;
            ImageReceiver imageReceiver = this.A;
            if (z && this.v == null && this.w != null && !this.e0) {
                this.e0 = true;
                imageReceiver.v0(false, false);
                ex9.d(new q92(this, (byte) 11));
            }
            if (this.v != null) {
                boolean z2 = this.K;
                float f = this.M;
                if (z2) {
                    if (f != 1.0f) {
                        float f2 = f + 0.13333334f;
                        this.M = f2;
                        if (f2 > 1.0f) {
                            this.M = 1.0f;
                        }
                        this.z.invalidate();
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.13333334f;
                    this.M = f3;
                    if (f3 < 0.0f) {
                        this.M = 0.0f;
                    }
                    this.z.invalidate();
                }
                float f4 = this.M;
                if (f4 != 0.0f && this.v != null) {
                    Paint paint = this.N;
                    paint.setAlpha((int) (f4 * 255.0f));
                    if (paint.getAlpha() != 255) {
                        canvas.drawColor(brb.p1(this.M, brb.v0(brb.a7, this.c0)));
                    }
                    canvas.drawPaint(paint);
                }
            }
            int i = (int) (this.F * 180.0f);
            ColorDrawable colorDrawable = this.u;
            colorDrawable.setAlpha(i);
            colorDrawable.setBounds(0, 0, this.z.getWidth(), this.z.getHeight());
            colorDrawable.draw(canvas);
            canvas.save();
            gs5 gs5Var = this.q;
            int i2 = gs5Var.d;
            int i3 = gs5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - hm.L(40.0f);
            } else {
                boolean z3 = this.S;
                su suVar = this.z;
                min = (int) (z3 ? Math.min(suVar.getWidth(), this.z.getHeight() - i4) - hm.N(40.0f) : Math.min(suVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? hm.L(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += hm.L(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, hm.L(70.0f));
            }
            boolean z4 = this.S;
            float f5 = this.F;
            ImageReceiver imageReceiver2 = this.B;
            if (z4) {
                float f6 = i5;
                float f7 = 0.6669f * f6;
                imageReceiver.setAlpha(f5);
                float f8 = f6 - f7;
                float f9 = f6 / 2.0f;
                imageReceiver.i0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.h(canvas, null);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i5) / 2.0f;
                imageReceiver2.i0(f10, f10, f6, f6);
                imageReceiver2.h(canvas, null);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i5) / 2.0f;
                float f12 = i5;
                imageReceiver.i0(f11, f11, f12, f12);
                imageReceiver.h(canvas, null);
            }
            if (this.C != null) {
                canvas.save();
                float f13 = (-i5) / 2.0f;
                canvas.translate(f13, f13);
                float f14 = i5;
                canvas.scale(f14 / this.C.getWidth(), f14 / this.C.getHeight());
                this.C.setAlpha(this.F);
                Path path = this.D;
                if (path == null) {
                    path = new Path();
                    this.D = path;
                }
                path.rewind();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, this.C.getWidth(), this.C.getHeight());
                float f15 = f14 / 8.0f;
                this.D.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                canvas.clipPath(this.D);
                this.C.draw(canvas);
                canvas.restore();
            }
            if (this.V == 1 && !this.m && (drawable = this.J) != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.J.getIntrinsicHeight();
                int L = (int) (imageReceiver.Q0.top - hm.L(((this.d / hm.L(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + L, intrinsicWidth / 2, L);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - hm.L(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - hm.L(30.0f));
                }
                f0.setAlpha((int) (this.F * 255.0f));
                this.G.draw(canvas);
            }
            canvas.restore();
            boolean z5 = this.E;
            float f16 = this.F;
            if (z5) {
                if (f16 != 1.0f) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - this.H;
                    this.H = currentTimeMillis;
                    this.F = (j / 120.0f) + this.F;
                    this.z.invalidate();
                    if (this.F > 1.0f) {
                        this.F = 1.0f;
                        return;
                    }
                    return;
                }
                return;
            }
            if (f16 != 0.0f) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2 - this.H;
                this.H = currentTimeMillis2;
                this.F -= j2 / 120.0f;
                this.z.invalidate();
                float f17 = this.F;
                if (f17 < 0.0f) {
                    this.F = 0.0f;
                    f17 = 0.0f;
                }
                if (f17 == 0.0f) {
                    imageReceiver.g0(null);
                    hm.K3(this.w);
                    hm.c3(new ix2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    hm.T3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, u99 u99Var, vx2 vx2Var, wqb wqbVar) {
        int i;
        this.l = vx2Var;
        if (vx2Var != null) {
            this.m = vx2Var.i();
            this.n = this.l.o();
        }
        vx2 vx2Var2 = this.l;
        if ((vx2Var2 == null || vx2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = u99Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = u99Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top > y || bottom < y || left > x || right < x) {
                        i2++;
                    } else {
                        boolean z = childAt instanceof t5b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((t5b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof q5b) {
                            if (((q5b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof by2) {
                                by2 by2Var = (by2) childAt;
                                if (by2Var.a.n() != null) {
                                    byte b = by2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && by2Var.w) {
                                        imageReceiver.q0(hm.L(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof jz3) {
                                imageReceiver.q0(0);
                            } else if (!(childAt instanceof c34) || ((c34) childAt).getSpan() == null) {
                                if ((childAt instanceof zhb) && (((zhb) childAt).b instanceof wm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            } else {
                                imageReceiver.q0(0);
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            er6 er6Var = new er6((Object) this, (Object) u99Var, i, (Object) wqbVar, (byte) 18);
                            this.j = er6Var;
                            hm.d3(er6Var, 200L);
                            return true;
                        }
                    }
                } else {
                    break;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(MotionEvent motionEvent, u99 u99Var, Object obj, vx2 vx2Var, wqb wqbVar) {
        int i;
        int i2;
        vx2 vx2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = vx2Var;
        if (vx2Var != null) {
            this.m = vx2Var.i();
            this.n = this.l.o();
        }
        vx2 vx2Var3 = this.l;
        if ((vx2Var3 == null || vx2Var3.h()) && (this.j != null || this.E)) {
            byte b = 3;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                hm.d3(new hw2(u99Var, obj, b), 150L);
                er6 er6Var = this.j;
                if (er6Var != null) {
                    hm.r(er6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof t5b) {
                            ((t5b) view3).setScaled(false);
                        } else if (view3 instanceof q5b) {
                            ((q5b) view3).setScaled(false);
                        } else if (view3 instanceof by2) {
                            ((by2) view3).setScaled(false);
                        }
                        this.h = null;
                    }
                }
            } else if (motionEvent.getAction() != 0) {
                if (this.E) {
                    if (motionEvent.getAction() == 2) {
                        if (this.V != 1 || this.m) {
                            int x = (int) motionEvent.getX();
                            int y = (int) motionEvent.getY();
                            int childCount = u99Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = u99Var.getChildAt(i3);
                                    if (childAt == null) {
                                        break;
                                    }
                                    int top = childAt.getTop();
                                    int bottom = childAt.getBottom();
                                    int left = childAt.getLeft();
                                    int right = childAt.getRight();
                                    if (top > y || bottom < y || left > x || right < x) {
                                        i3++;
                                    } else {
                                        boolean z = childAt instanceof t5b;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.q0(0);
                                        } else if (childAt instanceof q5b) {
                                            imageReceiver.q0(0);
                                        } else {
                                            if (childAt instanceof by2) {
                                                by2 by2Var = (by2) childAt;
                                                byte b2 = by2Var.Q;
                                                if (b2 == 6) {
                                                    imageReceiver.q0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && by2Var.w) {
                                                    imageReceiver.q0(hm.L(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof jz3) {
                                                    imageReceiver.q0(0);
                                                } else if (!(childAt instanceof c34) || ((c34) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.q0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                vx2Var2 = this.l;
                                                if (vx2Var2 != null) {
                                                    vx2Var2.r();
                                                }
                                                view = this.h;
                                                if (!(view instanceof t5b)) {
                                                    ((t5b) view).setScaled(false);
                                                } else if (view instanceof q5b) {
                                                    ((q5b) view).setScaled(false);
                                                } else if (view instanceof by2) {
                                                    ((by2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                hm.R3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof t5b)) {
                                                    t5b t5bVar = (t5b) view2;
                                                    TLRPC.Document sticker = t5bVar.getSticker();
                                                    caa stickerPath = t5bVar.getStickerPath();
                                                    String V = s67.V(t5bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    vx2 vx2Var4 = this.l;
                                                    j(sticker, stickerPath, V, vx2Var4 != null ? vx2Var4.F(false) : null, null, i, t5bVar.E, t5bVar.getParentObject(), wqbVar, 0);
                                                    t5bVar.setScaled(true);
                                                } else if (view2 instanceof q5b) {
                                                    q5b q5bVar = (q5b) view2;
                                                    TLRPC.Document sticker2 = q5bVar.getSticker();
                                                    String V2 = s67.V(q5bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    vx2 vx2Var5 = this.l;
                                                    j(sticker2, null, V2, vx2Var5 != null ? vx2Var5.F(false) : null, null, i, false, q5bVar.getParentObject(), wqbVar, 0);
                                                    q5bVar.setScaled(true);
                                                    this.i = q5bVar.h;
                                                } else if (view2 instanceof by2) {
                                                    by2 by2Var2 = (by2) view2;
                                                    TLRPC.Document document2 = by2Var2.getDocument();
                                                    vx2 vx2Var6 = this.l;
                                                    j(document2, null, null, vx2Var6 != null ? vx2Var6.F(true) : null, by2Var2.getBotInlineResult(), i, false, by2Var2.getBotInlineResult() != null ? by2Var2.getInlineBot() : by2Var2.getParentObject(), wqbVar, 0);
                                                    if (i != 1 || this.m) {
                                                        by2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof jz3) {
                                                    TLRPC.Document document3 = ((jz3) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, s67.V(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, wqbVar, 0);
                                                    }
                                                } else if (view2 instanceof c34) {
                                                    hn span = ((c34) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = wm.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, s67.V(document, null, Integer.valueOf(this.r)), null, null, i, false, null, wqbVar, 0);
                                                    }
                                                } else if (view2 instanceof zhb) {
                                                    Drawable drawable = ((zhb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof wm ? ((wm) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, s67.V(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, wqbVar, 0);
                                                    }
                                                }
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                    Vibrator vibrator = (Vibrator) this.z.getContext().getSystemService("vibrator");
                                                    if (this.d0 == null) {
                                                        this.d0 = VibrationEffect.createWaveform(new long[]{0, 2}, -1);
                                                    }
                                                    vibrator.cancel();
                                                    vibrator.vibrate(this.d0);
                                                    return true;
                                                }
                                            }
                                        }
                                        i = 0;
                                        if (i != -1) {
                                            vx2Var2 = this.l;
                                            if (vx2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof t5b)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            hm.R3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof t5b)) {
                                            }
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else if (!this.K) {
                            if (this.F == 1.0f) {
                                if (this.c == -10000.0f) {
                                    this.c = motionEvent.getY();
                                    this.d = 0.0f;
                                    this.e = 0.0f;
                                    return true;
                                }
                                float y2 = motionEvent.getY();
                                float f = (y2 - this.c) + this.d;
                                this.d = f;
                                this.c = y2;
                                if (f > 0.0f) {
                                    this.d = 0.0f;
                                } else if (f < (-hm.L(60.0f))) {
                                    this.d = -hm.L(60.0f);
                                }
                                float f2 = this.d;
                                float L = hm.L(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / L) + 1.0f))) * L)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-hm.L(55.0f))) {
                                    tx2 tx2Var = this.U;
                                    hm.r(tx2Var);
                                    tx2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        hm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > hm.L(10.0f)) {
                        hm.r(this.j);
                        this.j = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028c  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(TLRPC.Document document, caa caaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, wqb wqbVar, int i2) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        ?? r14;
        TLRPC.InputStickerSet inputStickerSet;
        ImageReceiver imageReceiver4;
        ImageReceiver imageReceiver5;
        String str3;
        int i3;
        boolean z2;
        if (this.w == null || this.y == null) {
            return;
        }
        this.c0 = wqbVar;
        this.p = z;
        this.G = null;
        this.u.setColor((hm.B(brb.v0(brb.d6, wqbVar)) > 0.721f ? 1 : (hm.B(brb.v0(brb.d6, wqbVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.p1 = null;
        ImageReceiver imageReceiver7 = this.B;
        tx2 tx2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && caaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(hm.L(24.0f));
            }
            imageReceiver.f();
            this.S = false;
            if (document != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        inputStickerSet = null;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i4);
                    int i5 = i4;
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                        break;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                if (str != null) {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                    this.G = new StaticLayout(hm.G2(TextUtils.ellipsize(uw3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, hm.L(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, hm.L(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    hm.r(tx2Var);
                    str3 = "…";
                    hm.d3(tx2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet n0 = iu6.d0(this.r).n0(inputStickerSet, true);
                if (n0 != null && n0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                if (s67.N4(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(ep5.b(document), null, ep5.c(w, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.b0(ep5.b(document), null, ep5.c(w, document), null, "webp", this.a0, 1);
                    if (s67.W3(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.b0(ep5.d(s67.F1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (s67.B4(document)) {
                            imageReceiver6.p1 = brb.n0(wqbVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(hm.G2(TextUtils.ellipsize(uw3.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, hm.L(200.0f), TextUtils.TruncateAt.END), "", str3), f0, hm.L(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (s67.B4(document)) {
                }
                if (this.G == null) {
                }
            } else if (caaVar != null) {
                imageReceiver6.e0(caaVar.a, null, null, caaVar.e ? "tgs" : null, 0L);
                if (caaVar.g != null) {
                    if (this.C == null) {
                        zz7 zz7Var = new zz7(this.z.getContext());
                        this.C = zz7Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(zz7Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(caaVar.g.G, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(hm.G2(TextUtils.ellipsize(uw3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, hm.L(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, hm.L(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                hm.r(tx2Var);
                hm.d3(tx2Var, i2 > 0 ? i2 : 1300L);
                if (imageReceiver3.y() == null) {
                    i3 = 0;
                    imageReceiver3.y().H(0);
                } else {
                    i3 = 0;
                }
                if (this.S && imageReceiver2.y() != null) {
                    imageReceiver2.y().H(i3);
                }
                this.V = i;
                this.W = document;
                this.X = caaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = wqbVar;
                this.z.invalidate();
                if (this.E) {
                    hm.d2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        fd4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    op7.e().k(op7.j1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize w2 = ad4.w(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize J0 = s67.J0(document);
                ep5 b = ep5.b(document);
                b.p = (byte) 2;
                if (J0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, ep5.d(J0, document), null, ep5.c(w2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Z(b, null, ep5.c(w2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.Y(ep5.p(r0d.c(botInlineResult.content)), null, ep5.p(r0d.c(botInlineResult.thumb)), null, ep5.p(r0d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Z(ep5.p(r0d.c(botInlineResult.content)), null, ep5.p(r0d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            hm.r(tx2Var);
            hm.d3(tx2Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.y() == null) {
        }
        if (this.S) {
            imageReceiver2.y().H(i3);
        }
        this.V = i;
        this.W = document;
        this.X = caaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = wqbVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        er6 er6Var = this.j;
        if (er6Var != null) {
            hm.r(er6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof t5b) {
                ((t5b) view).setScaled(false);
            } else if (view instanceof q5b) {
                ((q5b) view).setScaled(false);
            } else if (view instanceof by2) {
                ((by2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(vx2 vx2Var) {
        this.l = vx2Var;
        if (vx2Var != null) {
            this.m = vx2Var.i();
            this.n = this.l.o();
        }
    }

    public final void m(Activity activity) {
        int i = aec.t0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(R.drawable.preview_arrow);
        this.y = new zd((byte) 16, (Context) activity, (Object) this);
        amc amcVar = new amc(this.y);
        zd zdVar = this.y;
        lm0 lm0Var = this.t;
        lm0Var.h = amcVar;
        lm0Var.i = zdVar;
        lm0Var.g = new jb9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        zd zdVar2 = this.y;
        jx2 jx2Var = new jx2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(zdVar2, jx2Var);
        su suVar = new su(this, activity);
        this.z = suVar;
        suVar.setFocusable(false);
        this.y.addView(this.z, dve.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ye7.t1(this.r);
        this.I = ye7.e1().getInt("kbd_height", hm.L(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        hm.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof t5b)) {
            return false;
        }
        Activity W = hm.W(view.getContext());
        if (W == null) {
            return true;
        }
        m(W);
        t5b t5bVar = (t5b) view;
        View view2 = this.h;
        if (view2 instanceof t5b) {
            ((t5b) view2).setScaled(false);
        } else if (view2 instanceof q5b) {
            ((q5b) view2).setScaled(false);
        } else if (view2 instanceof by2) {
            ((by2) view2).setScaled(false);
        }
        this.h = t5bVar;
        TLRPC.Document sticker = t5bVar.getSticker();
        caa stickerPath = t5bVar.getStickerPath();
        String V = s67.V(t5bVar.getSticker(), null, Integer.valueOf(this.r));
        vx2 vx2Var = this.l;
        j(sticker, stickerPath, V, vx2Var != null ? vx2Var.F(false) : null, null, 0, t5bVar.E, t5bVar.getParentObject(), this.c0, 0);
        tx2 tx2Var = this.U;
        hm.r(tx2Var);
        hm.d3(tx2Var, 16L);
        t5bVar.setScaled(true);
        return true;
    }
}
