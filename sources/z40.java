// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z40 extends FrameLayout implements ax3, hrd {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final krd O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public wn f;
    public StaticLayout h;
    public final int n;
    public wn r;
    public StaticLayout s;
    public final ImageView w;
    public vh7 x;
    public boolean y;

    public z40(int i, krd krdVar, Activity activity) {
        super(activity);
        this.e = an.M(9.0f);
        this.n = an.M(29.0f);
        int i2 = mfe.w0;
        this.H = i2;
        setWillNotDraw(false);
        this.O = krdVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
        int i3 = ord.c6;
        byte b = 1;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar);
        addView(imageView, tzg.d(42, 42.0f, (qo6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new o30(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.L = radialProgress2;
        radialProgress2.f(ord.Te, ord.Ue, ord.fd, ord.gd);
        this.I = cx3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ew3(), 0, 1, 0);
        }
    }

    private int getIconForCurrentState() {
        byte b = this.J;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 4 ? 3 : 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.K;
        if (i < 0) {
            return 4;
        }
        return i == 0 ? 2 : 3;
    }

    @Override // ax3
    public final void F(boolean z) {
        b(true, z);
    }

    @Override // ax3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.J;
        int i = this.H;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (this.K == 0) {
                hk4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            vh7 vh7Var = this.x;
            int indexOf = x.V0.indexOf(vh7Var);
            if (indexOf == -1) {
                z = x.Q(vh7Var);
            } else {
                x.R(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.K != 1) {
                    this.K = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.J = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.x().P(this.x, true)) {
                this.J = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.n(false, 0.0f);
            hk4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            hk4.I(i).g(this.x.I0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0022, code lost:
    
        if (r1.exists() == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, boolean z2) {
        File file;
        String W0 = this.x.W0();
        if (!TextUtils.isEmpty(this.x.k.attachPath)) {
            file = new File(this.x.k.attachPath);
        }
        file = null;
        int i = this.H;
        if (file == null) {
            hk4.I(i);
            file = hk4.L(this.x.I0());
        }
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!pxa.v0 || ((int) vh7.E0(this.x.k)) == 0) {
            this.K = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (exists) {
                cx3.q(i).v(this);
                boolean H = MediaController.x().H(this.x);
                if (!H || (H && MediaController.x().G())) {
                    this.J = (byte) 0;
                } else {
                    this.J = (byte) 1;
                }
                radialProgress2.n(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            cx3.q(i).a(W0, null, this);
            if (hk4.I(i).V(W0)) {
                this.J = (byte) 4;
                Float s = nz5.z().s(W0);
                if (s != null) {
                    radialProgress2.n(z2, s.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            } else {
                this.J = (byte) 2;
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            }
            invalidate();
            return;
        }
        radialProgress2.k(ord.u0(this.x.a4() ? ord.yc : ord.Te, this.O));
        boolean H2 = MediaController.x().H(this.x);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.J = (byte) 0;
        } else {
            this.J = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            cx3.q(i).v(this);
            this.K = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        cx3.q(i).a(W0, this.x, this);
        if (!hk4.I(i).V(W0)) {
            this.K = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.K = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = nz5.z().s(W0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public vh7 getMessageObject() {
        return this.x;
    }

    @Override // ax3
    public int getObserverTag() {
        return this.I;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        this.L.n(true, Math.min(1.0f, j / j2));
        if (this.b != 0) {
            if (this.K != 1) {
                b(false, true);
            }
        } else if (this.J != 4) {
            b(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.d();
        this.f = ao.update(0, this, this.f, this.h);
        this.r = ao.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        cx3.q(this.H).v(this);
        ao.release(this, this.f);
        ao.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint V0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(an.M(qo6.a0 ? 16.0f : an.C) + ((qo6.a0 && imageView.getVisibility() == 0) ? an.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        krd krdVar = this.O;
        if (staticLayout2 != null) {
            ord.a3.setColor(ord.u0(ord.t6, krdVar));
            canvas.save();
            int M = an.M(qo6.a0 ? 16.0f : an.C);
            if (qo6.a0 && imageView.getVisibility() == 0) {
                i = an.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = ord.u0(ord.Td, krdVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (V0 = ord.V0(krdVar)) == null) {
            return;
        }
        if (qo6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(an.C), getHeight(), V0);
        } else {
            canvas.drawRect(an.M(an.C), getHeight() - 1, getWidth(), getHeight(), V0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.U3()) {
            accessibilityNodeInfo.setText(qo6.a0("AccDescrMusicInfo", null, 2131754827, this.x.A1(true), this.x.C1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        krd krdVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - an.M(an.C)) - an.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.C1(true).replace('\n', ' '), ord.Z2, Math.min((int) Math.ceil(ord.Z2.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = an.z1(ellipsize, this.x.b2, krdVar);
            StaticLayout staticLayout = new StaticLayout(z1 == null ? ellipsize : z1, ord.Z2, size + an.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = ao.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            CharSequence replace = this.x.A1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(op4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, ord.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = an.z1(ellipsize2, this.x.b2, krdVar);
            StaticLayout staticLayout2 = new StaticLayout(z12 == null ? ellipsize2 : z12, ord.a3, size + an.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = ao.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
        int z = qo6.a0 ? qz6.z(8.0f, View.MeasureSpec.getSize(i), an.M(52.0f)) : an.M(8.0f);
        int M = an.M(4.0f) + z;
        this.c = M;
        int M2 = an.M(6.0f);
        this.d = M2;
        this.L.o(M, M2, an.M(48.0f) + z, an.M(50.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int M;
        int M2;
        int i;
        if (this.x == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int M3 = an.M(36.0f);
        boolean z = true;
        boolean z2 = this.K >= 0 && x >= (M2 = this.c + (M = an.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.L;
        if (action == 0) {
            if (z2) {
                this.a = true;
                radialProgress2.m(true, true);
                invalidate();
                if (motionEvent.getAction() == 3) {
                    return z;
                }
                this.a = false;
                return false;
            }
        } else if (this.a) {
            if (motionEvent.getAction() == 1) {
                this.a = false;
                playSoundEffect(0);
                int i2 = this.K;
                int i3 = this.H;
                if (i2 == 0) {
                    this.K = 1;
                    radialProgress2.n(false, 0.0f);
                    hk4.I(i3).a0(this.x.I0(), this.x, 3, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.x)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.K = 0;
                    hk4.I(i3).g(this.x.I0());
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.a = false;
                invalidate();
            } else if (motionEvent.getAction() == 2 && !z2) {
                this.a = false;
                invalidate();
            }
            radialProgress2.m(this.a, true);
        }
        z = false;
        if (motionEvent.getAction() == 3) {
        }
    }

    @Override // hrd
    public final void updateColors() {
        vh7 vh7Var;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 == null || (vh7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.k(ord.u0(vh7Var.a4() ? ord.yc : ord.Te, this.O));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
