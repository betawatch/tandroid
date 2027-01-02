// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class z0a extends Dialog {
    public final int H;
    public final int I;
    public final int J;
    public final int[] K;
    public boolean L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ d1a T;
    public final n0a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final t0a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final ks5 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public ny0 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0a(d1a d1aVar, Context context, t0a t0aVar, View view, n0a n0aVar, ave aveVar) {
        super(context);
        boolean z;
        vo5 b;
        String str;
        ColorFilter colorFilter;
        this.T = d1aVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.K = iArr;
        this.L = false;
        this.S = false;
        this.a = n0aVar;
        this.f = t0aVar;
        this.h = view;
        final vz9 vz9Var = (vz9) this;
        ks5 ks5Var = new ks5((byte) 25, context, vz9Var);
        this.s = ks5Var;
        setContentView(ks5Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new zf8((byte) 9, context, vz9Var), f2i.t(jq7.p2, jq7.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, aveVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, f2i.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131745055, null), false, aveVar).setOnClickListener(new View.OnClickListener() { // from class: v0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                vz9 vz9Var2 = vz9Var;
                switch (b3) {
                    case 0:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131745053, null), false, aveVar).setOnClickListener(new View.OnClickListener() { // from class: v0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                vz9 vz9Var2 = vz9Var;
                switch (b32) {
                    case 0:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131745052, null), false, aveVar).setOnClickListener(new View.OnClickListener() { // from class: v0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                vz9 vz9Var2 = vz9Var;
                switch (b32) {
                    case 0:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131745054, null), false, aveVar).setOnClickListener(new View.OnClickListener() { // from class: v0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                vz9 vz9Var2 = vz9Var;
                switch (b32) {
                    case 0:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        vz9Var2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131745050, null), false, aveVar).setOnClickListener(new pr8(vz9Var, context, (byte) 8));
        ks5Var.addView(linearLayout, f2i.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            ks5Var.setOnApplyWindowInsetsListener(new gu(vz9Var));
            attributes.flags |= 1024;
            z = true;
            ks5Var.setFitsSystemWindows(true);
            ks5Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        n0aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.n0(ks5Var);
        imageReceiver.k0(7);
        dsb dsbVar = n0aVar.d;
        if (dsbVar == null) {
            Drawable drawable = n0aVar.H;
            if (drawable instanceof en) {
                dsbVar = ((en) drawable).e;
            }
        }
        if (dsbVar != null) {
            aeb f = iuh.f(dsbVar.thumbs, eve.g6, 0.2f, false);
            qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
            if ("video/webm".equals(dsbVar.mime_type)) {
                b = vo5.b(dsbVar);
                if (f != null) {
                    f.d = 512;
                    f.e = 512;
                }
                str = "160_160_g";
            } else {
                if (f != null && n57.W2(dsbVar, false)) {
                    f.d = 512;
                    f.e = 512;
                }
                b = vo5.b(dsbVar);
                str = "160_160";
            }
            dsb dsbVar2 = dsbVar;
            imageReceiver.W(b, str, vo5.c(y, dsbVar), "160_160", null, null, f, dsbVar.size, null, dsbVar2, 1);
            if ((n0aVar.H instanceof en) && (n57.P4(dsbVar2) || ((en) n0aVar.H).c())) {
                if (!n57.P4(dsbVar2)) {
                    en enVar = (en) n0aVar.H;
                    SparseArray sparseArray = en.r;
                    if (enVar == null || !enVar.k()) {
                        colorFilter = eve.m0(aveVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = d1aVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        n0aVar.getLocationOnScreen(iArr);
        rect.left = n0aVar.getPaddingLeft() + iArr[0];
        rect.top = n0aVar.getPaddingTop() + iArr[1];
        rect.right = (n0aVar.getWidth() + iArr[0]) - n0aVar.getPaddingRight();
        rect.bottom = (n0aVar.getHeight() + iArr[1]) - n0aVar.getPaddingBottom();
        pm.a2(rect, rect2, this.M, rect3);
        view.getLocationOnScreen(iArr);
        this.H = iArr[0];
        int i = iArr[1];
        this.I = i;
        this.J = view.getHeight() + i;
    }

    public static /* synthetic */ WindowInsets e(View view, WindowInsets windowInsets) {
        view.requestLayout();
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            if (this.Q == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.Q = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, z ? 1.0f : 0.0f);
        this.R = ofFloat;
        ofFloat.addUpdateListener(new vx9(this, (byte) 3));
        this.R.addListener(new ph4(this, z, (byte) 28));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(q33.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(q33.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, x0a x0aVar, final x0a x0aVar2, final boolean z2) {
        n0a n0aVar = this.a;
        if (n0aVar == null) {
            if (x0aVar != null) {
                x0aVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.N = z;
        if (z) {
            n0aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w0a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                x0a x0aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                z0a z0aVar = z0a.this;
                z0aVar.M = floatValue;
                pm.a2(z0aVar.c, z0aVar.d, floatValue, z0aVar.e);
                z0aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    z0aVar.w.setAlpha(z0aVar.M);
                }
                if (z0aVar.M < 0.025f && !z3) {
                    if (z2) {
                        z0aVar.a.b = false;
                        z0aVar.T.l0.invalidate();
                    }
                    jq7.e().k(jq7.m1, 4);
                }
                if (z0aVar.M >= 0.5f || z3 || (x0aVar3 = x0aVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                x0aVar3.run();
            }
        });
        this.O.addListener(new y0a(this, z, x0aVar2, zArr, z2, x0aVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(q33.h);
        this.O.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        t0a t0aVar;
        if (this.L) {
            return;
        }
        byte b = 1;
        this.L = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            hm6 hm6Var = ((vz9) this).W;
            d1a d1aVar = (d1a) hm6Var.f;
            if (d1aVar.s1 != null && ((Integer) hm6Var.e) != null) {
                rect.set(d1aVar.t1);
                z = true;
                this.y = z;
                int[] iArr = this.K;
                if (z) {
                    n0a n0aVar = this.a;
                    n0aVar.getLocationOnScreen(iArr);
                    rect.left = n0aVar.getPaddingLeft() + iArr[0];
                    rect.top = n0aVar.getPaddingTop() + iArr[1];
                    rect.right = (n0aVar.getWidth() + iArr[0]) - n0aVar.getPaddingRight();
                    rect.bottom = (n0aVar.getHeight() + iArr[1]) - n0aVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (t0aVar = this.f) != null) {
                    t0aVar.run();
                }
                b(false, new x0a(this, num, b2), new x0a(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.K;
        if (z) {
        }
        if (num != null) {
            t0aVar.run();
        }
        b(false, new x0a(this, num, b2), new x0a(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        t0a t0aVar;
        vz9 vz9Var = (vz9) this;
        if (num != null && (t0aVar = ((d1a) vz9Var.W.f).Y1) != null) {
            t0aVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.S) {
            return;
        }
        c(null);
        this.S = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (dispatchTouchEvent || motionEvent.getAction() != 0) {
            return dispatchTouchEvent;
        }
        dismiss();
        return false;
    }

    public final void f() {
        Activity activity;
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        int measuredWidth = (int) (decorView.getMeasuredWidth() / 12.0f);
        int measuredHeight = (int) (decorView.getMeasuredHeight() / 12.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.083333336f, 0.083333336f);
        canvas.drawColor(eve.v0(null, eve.X5, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.O().getLastFragment().getVisibleDialog() != null) {
                launchActivity.O().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.K);
            canvas.save();
            canvas.translate(r2[0], r2[1]);
            view.draw(canvas);
            canvas.restore();
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / jq7.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        jq7.e().k(jq7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
