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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zw2 {
    public static TextPaint f0;
    public static volatile zw2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public t38 C;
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
    public wp8 O;
    public k31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public dpd T;
    public final ww2 U;
    public int V;
    public TLRPC.Document W;
    public bba X;
    public String Y;
    public pmb Z;
    public int a;
    public q6c a0;
    public int b;
    public Object b0;
    public float c;
    public wue c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public jt6 j;
    public o8 k;
    public xw2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final f45 s;
    public final en0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ke y;
    public o2a z;
    public float e = 0.0f;
    public ut5 q = ut5.e;

    public zw2() {
        f45 f45Var = new f45();
        this.s = f45Var;
        this.t = new en0(f45Var, f45Var, f45Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = pm.M(200.0f);
        this.N = new Paint(1);
        this.U = new ww2(this);
    }

    public static zw2 e() {
        zw2 zw2Var;
        zw2 zw2Var2 = g0;
        if (zw2Var2 != null) {
            return zw2Var2;
        }
        synchronized (PhotoViewer.class) {
            zw2Var = g0;
            if (zw2Var == null) {
                zw2Var = new zw2();
                g0 = zw2Var;
            }
        }
        return zw2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        ha9 ha9Var;
        String str2;
        ha9 ha9Var2;
        xw2 xw2Var = this.l;
        if (xw2Var == null) {
            return false;
        }
        hgc f3 = xw2Var.f();
        toc n = this.l.n();
        if (f3 == null || f3.poll == null || n == null) {
            return false;
        }
        uoc J1 = z77.J1(f3, n.option);
        boolean z = J1 != null && J1.voters > 0 && z77.A(f3);
        boolean z2 = (z77.k5(f3) || f3.poll.closed || this.l.e()) ? false : true;
        boolean z3 = !z2 && z77.E(f3);
        if (z) {
            ha9 ha9Var3 = new ha9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            wx5 wx5Var = new wx5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = wx5Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = ave.y8;
            wx5Var.W(ave.q1(0.06f, ave.u0(i3, this.c0)));
            hn0 k = u3h.k(this.c0);
            if (view != null) {
                ha9Var = ha9Var3;
                str2 = null;
                cn0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                ha9Var = ha9Var3;
                str2 = null;
            }
            wx5Var.b(R.drawable.ic_ab_back, rf6.M0(2131753710, str2), new ow2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            wx5Var.k();
            z77 y0 = this.l.y0();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && y0 != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.O() == null || launchActivity.O().getLastFragment() == null) ? null : launchActivity.O().getLastFragment();
                if (lastFragment != null) {
                    pgf a = ha9Var.a(lastFragment, z77.E0(y0.k), y0.j1(), n.option, J1.voters, new mw1(this, lastFragment, b2));
                    ha9Var2 = ha9Var;
                    wx5Var.q(a);
                    ha9Var2.setText(rf6.G(J1.voters, "PollVotesCount", new Object[0]));
                    ha9Var2.a.d(J1.recent_voters, false);
                    ha9Var2.setLayoutParams(g2i.o(-1, 48));
                    int i4 = ave.C5;
                    rq9 W = ave.W(ave.u0(i4, this.c0), 12, 0);
                    xve M = bwe.M(i4);
                    wue wueVar = this.c0;
                    ha9Var2.setBackground(W);
                    bwe.j(ha9Var2, W, null, M, wueVar);
                    ha9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ha9Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    bwe.i(l8Var, bwe.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(g2i.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            ha9Var2 = ha9Var;
            ha9Var2.setText(rf6.G(J1.voters, "PollVotesCount", new Object[0]));
            ha9Var2.a.d(J1.recent_voters, false);
            ha9Var2.setLayoutParams(g2i.o(-1, 48));
            int i42 = ave.C5;
            rq9 W2 = ave.W(ave.u0(i42, this.c0), 12, 0);
            xve M2 = bwe.M(i42);
            wue wueVar2 = this.c0;
            ha9Var2.setBackground(W2);
            bwe.j(ha9Var2, W2, null, M2, wueVar2);
            ha9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ha9Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            bwe.i(l8Var2, bwe.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(g2i.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, rf6.M0(2131746687, null), false, this.c0).setOnClickListener(new nw2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, rf6.M0(2131743237, str), false, this.c0).setOnClickListener(new nw2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            bwe.i(l8Var3, bwe.K(f2, ave.y8), this.c0);
            l8Var3.setLayoutParams(g2i.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        pm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        pm.i3(new lw2(this, (byte) 0), 200L);
        wp8 wp8Var = this.O;
        if (wp8Var != null) {
            wp8Var.animate().alpha(0.0f).translationY(pm.M(56.0f)).setDuration(150L).setInterpolator(t43.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(t43.f).start();
        }
        ws7.e().k(ws7.m1, 8);
    }

    public final void c() {
        n53 reactionsWindow;
        k31 k31Var = this.P;
        if (k31Var != null && (reactionsWindow = k31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        o8 o8Var = this.k;
        if (o8Var != null) {
            o8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            qp8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(pm.M(-12.0f)), t43.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final /* synthetic */ void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.t0(true, false);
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
        f45 f45Var = this.s;
        f45Var.b(bitmap2);
        pm0.d(f45Var, this.y);
        this.t.d();
        this.e0 = false;
        o2a o2aVar = this.z;
        if (o2aVar != null) {
            o2aVar.invalidate();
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
                imageReceiver.t0(false, false);
                ny9.d(new z82(this, (byte) 11));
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
                        canvas.drawColor(ave.q1(this.M, ave.u0(ave.U6, this.c0)));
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
            ut5 ut5Var = this.q;
            int i2 = ut5Var.d;
            int i3 = ut5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - pm.M(40.0f);
            } else {
                boolean z3 = this.S;
                o2a o2aVar = this.z;
                min = (int) (z3 ? Math.min(o2aVar.getWidth(), this.z.getHeight() - i4) - pm.O(40.0f) : Math.min(o2aVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? pm.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += pm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, pm.M(70.0f));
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
                imageReceiver.g0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i5) / 2.0f;
                imageReceiver2.g0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i5) / 2.0f;
                float f12 = i5;
                imageReceiver.g0(f11, f11, f12, f12);
                imageReceiver.g(canvas);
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
                RectF rectF = pm.P;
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
                int M = (int) (imageReceiver.T0.top - pm.M(((this.d / pm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - pm.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - pm.M(30.0f));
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
                    imageReceiver.e0(null);
                    pm.P3(this.w);
                    pm.h3(new lw2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    pm.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, rb9 rb9Var, xw2 xw2Var, wue wueVar) {
        int i;
        this.l = xw2Var;
        if (xw2Var != null) {
            this.m = xw2Var.r();
            this.n = this.l.I();
        }
        xw2 xw2Var2 = this.l;
        if ((xw2Var2 == null || xw2Var2.p()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = rb9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = rb9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof p5b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((p5b) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof m5b) {
                            if (((m5b) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof dx2) {
                                dx2 dx2Var = (dx2) childAt;
                                if (dx2Var.a.m() != null) {
                                    byte b = dx2Var.T;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && dx2Var.w) {
                                        imageReceiver.o0(pm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof f04) {
                                imageReceiver.o0(0);
                            } else if (!(childAt instanceof h34) || ((h34) childAt).getSpan() == null) {
                                if ((childAt instanceof aib) && (((aib) childAt).b instanceof en)) {
                                    imageReceiver.o0(0);
                                }
                                i = -1;
                            } else {
                                imageReceiver.o0(0);
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            jt6 jt6Var = new jt6((Object) this, (Object) rb9Var, i, (Object) wueVar, (byte) 18);
                            this.j = jt6Var;
                            pm.i3(jt6Var, 200L);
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
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(MotionEvent motionEvent, rb9 rb9Var, Object obj, xw2 xw2Var, wue wueVar) {
        int i;
        int i2;
        xw2 xw2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = xw2Var;
        if (xw2Var != null) {
            this.m = xw2Var.r();
            this.n = this.l.I();
        }
        xw2 xw2Var3 = this.l;
        if ((xw2Var3 == null || xw2Var3.p()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                pm.i3(new kv2(rb9Var, obj, b), 150L);
                jt6 jt6Var = this.j;
                if (jt6Var != null) {
                    pm.r(jt6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof p5b) {
                            ((p5b) view3).setScaled(false);
                        } else if (view3 instanceof m5b) {
                            ((m5b) view3).setScaled(false);
                        } else if (view3 instanceof dx2) {
                            ((dx2) view3).setScaled(false);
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
                            int childCount = rb9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = rb9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof p5b;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.o0(0);
                                        } else if (childAt instanceof m5b) {
                                            imageReceiver.o0(0);
                                        } else {
                                            if (childAt instanceof dx2) {
                                                dx2 dx2Var = (dx2) childAt;
                                                byte b2 = dx2Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.o0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && dx2Var.w) {
                                                    imageReceiver.o0(pm.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof f04) {
                                                    imageReceiver.o0(0);
                                                } else if (!(childAt instanceof h34) || ((h34) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.o0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                xw2Var2 = this.l;
                                                if (xw2Var2 != null) {
                                                    xw2Var2.T();
                                                }
                                                view = this.h;
                                                if (!(view instanceof p5b)) {
                                                    ((p5b) view).setScaled(false);
                                                } else if (view instanceof m5b) {
                                                    ((m5b) view).setScaled(false);
                                                } else if (view instanceof dx2) {
                                                    ((dx2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                pm.W3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof p5b)) {
                                                    p5b p5bVar = (p5b) view2;
                                                    TLRPC.Document sticker = p5bVar.getSticker();
                                                    bba stickerPath = p5bVar.getStickerPath();
                                                    String W = z77.W(p5bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    xw2 xw2Var4 = this.l;
                                                    j(sticker, stickerPath, W, xw2Var4 != null ? xw2Var4.V0(false) : null, null, i, p5bVar.H, p5bVar.getParentObject(), wueVar, 0);
                                                    p5bVar.setScaled(true);
                                                } else if (view2 instanceof m5b) {
                                                    m5b m5bVar = (m5b) view2;
                                                    TLRPC.Document sticker2 = m5bVar.getSticker();
                                                    String W2 = z77.W(m5bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    xw2 xw2Var5 = this.l;
                                                    j(sticker2, null, W2, xw2Var5 != null ? xw2Var5.V0(false) : null, null, i, false, m5bVar.getParentObject(), wueVar, 0);
                                                    m5bVar.setScaled(true);
                                                    this.i = m5bVar.h;
                                                } else if (view2 instanceof dx2) {
                                                    dx2 dx2Var2 = (dx2) view2;
                                                    TLRPC.Document document2 = dx2Var2.getDocument();
                                                    xw2 xw2Var6 = this.l;
                                                    j(document2, null, null, xw2Var6 != null ? xw2Var6.V0(true) : null, dx2Var2.getBotInlineResult(), i, false, dx2Var2.getBotInlineResult() != null ? dx2Var2.getInlineBot() : dx2Var2.getParentObject(), wueVar, 0);
                                                    if (i != 1 || this.m) {
                                                        dx2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof f04) {
                                                    TLRPC.Document document3 = ((f04) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, z77.W(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, wueVar, 0);
                                                    }
                                                } else if (view2 instanceof h34) {
                                                    pn span = ((h34) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = en.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, z77.W(document, null, Integer.valueOf(this.r)), null, null, i, false, null, wueVar, 0);
                                                    }
                                                } else if (view2 instanceof aib) {
                                                    Drawable drawable = ((aib) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof en ? ((en) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, z77.W(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, wueVar, 0);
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
                                            xw2Var2 = this.l;
                                            if (xw2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof p5b)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            pm.W3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof p5b)) {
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
                                } else if (f < (-pm.M(60.0f))) {
                                    this.d = -pm.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = pm.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-pm.M(55.0f))) {
                                    ww2 ww2Var = this.U;
                                    pm.r(ww2Var);
                                    ww2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        pm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > pm.M(10.0f)) {
                        pm.r(this.j);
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
    public final void j(TLRPC.Document document, bba bbaVar, String str, String str2, pmb pmbVar, int i, boolean z, Object obj, wue wueVar, int i2) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        ?? r14;
        q6c q6cVar;
        ImageReceiver imageReceiver4;
        ImageReceiver imageReceiver5;
        String str3;
        int i3;
        boolean z2;
        if (this.w == null || this.y == null) {
            return;
        }
        this.c0 = wueVar;
        this.p = z;
        this.G = null;
        this.u.setColor((pm.B(ave.u0(ave.X5, wueVar)) > 0.721f ? 1 : (pm.B(ave.u0(ave.X5, wueVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        ww2 ww2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && bbaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(pm.M(24.0f));
            }
            imageReceiver.f();
            this.S = false;
            if (document != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        q6cVar = null;
                        break;
                    }
                    jvb jvbVar = document.attributes.get(i4);
                    int i5 = i4;
                    if ((jvbVar instanceof pvb) && (q6cVar = jvbVar.stickerset) != null) {
                        break;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                if (str != null) {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(wx3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (q6cVar != null || i == 2) {
                    pm.r(ww2Var);
                    str3 = "…";
                    pm.i3(ww2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                dpd o0 = cw6.e0(this.r).o0(q6cVar, true);
                if (o0 != null && o0.documents.isEmpty()) {
                    q6cVar = null;
                }
                this.a0 = q6cVar;
                TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                if (z77.c5(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.X(tq5.c(document), null, tq5.d(y, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(tq5.c(document), null, tq5.d(y, document), null, "webp", this.a0, 1);
                    if (z77.k4(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.Z(tq5.b(z77.K1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (z77.P4(document)) {
                            imageReceiver6.r1 = ave.m0(wueVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                jvb jvbVar2 = document.attributes.get(i6);
                                if ((jvbVar2 instanceof pvb) && !TextUtils.isEmpty(jvbVar2.alt)) {
                                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(wx3.m(jvbVar2.alt, f0.getFontMetricsInt(), false, null, 0), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (z77.P4(document)) {
                }
                if (this.G == null) {
                }
            } else if (bbaVar != null) {
                imageReceiver6.c0(bbaVar.a, null, null, bbaVar.e ? "tgs" : null, 0L);
                if (bbaVar.g != null) {
                    if (this.C == null) {
                        t38 t38Var = new t38(this.z.getContext());
                        this.C = t38Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(t38Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(bbaVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(wx3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                pm.r(ww2Var);
                pm.i3(ww2Var, i2 > 0 ? i2 : 1300L);
                if (imageReceiver3.x() == null) {
                    i3 = 0;
                    imageReceiver3.x().I(0);
                } else {
                    i3 = 0;
                }
                if (this.S && imageReceiver2.x() != null) {
                    imageReceiver2.x().I(i3);
                }
                this.V = i;
                this.W = document;
                this.X = bbaVar;
                this.Y = str2;
                this.Z = pmbVar;
                this.b0 = obj;
                this.c0 = wueVar;
                this.z.invalidate();
                if (this.E) {
                    pm.h2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        qe4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    ws7.e().k(ws7.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize y2 = le4.y(document.thumbs, 90, false, null, false);
                dbd N0 = z77.N0(document);
                tq5 c = tq5.c(document);
                c.p = (byte) 2;
                if (N0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.W(c, null, tq5.b(N0, document), null, tq5.d(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(c, null, tq5.d(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (pmbVar == null || pmbVar.content == null) {
                    return;
                }
                ocd ocdVar = pmbVar.thumb;
                if ((ocdVar instanceof pcd) && "video/mp4".equals(ocdVar.mime_type)) {
                    imageReceiver6.W(tq5.p(o6g.c(pmbVar.content)), null, tq5.p(o6g.c(pmbVar.thumb)), null, tq5.p(o6g.c(pmbVar.thumb)), "90_90_b", null, pmbVar.content.size, null, "gif" + pmbVar, 1);
                } else {
                    imageReceiver6.X(tq5.p(o6g.c(pmbVar.content)), null, tq5.p(o6g.c(pmbVar.thumb)), "90_90_b", null, pmbVar.content.size, null, "gif" + pmbVar, 1);
                }
            }
            pm.r(ww2Var);
            pm.i3(ww2Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.x() == null) {
        }
        if (this.S) {
            imageReceiver2.x().I(i3);
        }
        this.V = i;
        this.W = document;
        this.X = bbaVar;
        this.Y = str2;
        this.Z = pmbVar;
        this.b0 = obj;
        this.c0 = wueVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        jt6 jt6Var = this.j;
        if (jt6Var != null) {
            pm.r(jt6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof p5b) {
                ((p5b) view).setScaled(false);
            } else if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof dx2) {
                ((dx2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(xw2 xw2Var) {
        this.l = xw2Var;
        if (xw2Var != null) {
            this.m = xw2Var.r();
            this.n = this.l.I();
        }
    }

    public final void m(Activity activity) {
        int i = zhf.w0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(R.drawable.preview_arrow);
        this.y = new ke((byte) 17, (Context) activity, (Object) this);
        xrf xrfVar = new xrf(this.y);
        ke keVar = this.y;
        en0 en0Var = this.t;
        en0Var.h = xrfVar;
        en0Var.i = keVar;
        en0Var.g = new ed9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ke keVar2 = this.y;
        mw2 mw2Var = new mw2(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(keVar2, mw2Var);
        o2a o2aVar = new o2a(this, activity);
        this.z = o2aVar;
        o2aVar.setFocusable(false);
        this.y.addView(this.z, g2i.e(-1, -1, 51));
        this.z.setOnTouchListener(new d7(this, (byte) 3));
        gg7.w1(this.r);
        this.I = gg7.f1().getInt("kbd_height", pm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        pm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof p5b)) {
            return false;
        }
        Activity X = pm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        p5b p5bVar = (p5b) view;
        View view2 = this.h;
        if (view2 instanceof p5b) {
            ((p5b) view2).setScaled(false);
        } else if (view2 instanceof m5b) {
            ((m5b) view2).setScaled(false);
        } else if (view2 instanceof dx2) {
            ((dx2) view2).setScaled(false);
        }
        this.h = p5bVar;
        TLRPC.Document sticker = p5bVar.getSticker();
        bba stickerPath = p5bVar.getStickerPath();
        String W = z77.W(p5bVar.getSticker(), null, Integer.valueOf(this.r));
        xw2 xw2Var = this.l;
        j(sticker, stickerPath, W, xw2Var != null ? xw2Var.V0(false) : null, null, 0, p5bVar.H, p5bVar.getParentObject(), this.c0, 0);
        ww2 ww2Var = this.U;
        pm.r(ww2Var);
        pm.i3(ww2Var, 16L);
        p5bVar.setScaled(true);
        return true;
    }
}
