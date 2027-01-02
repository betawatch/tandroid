// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wt9 extends View {
    public boolean H;
    public vt9 I;
    public t8b J;
    public Object K;
    public m0f L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final n7b b;
    public o7b c;
    public final un d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public tre r;
    public tre s;
    private final Path w;
    public final Paint x;
    public final u51 y;

    public wt9(Activity activity, int i, n7b n7bVar) {
        super(activity);
        this.d = new un(this, 0L, 320L, q33.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new u51(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = n7bVar;
    }

    public final void a() {
        String r;
        vt9 vt9Var = this.I;
        if (vt9Var == null) {
            return;
        }
        switch (vt9Var.b) {
            case 0:
                r = hif.r((w8d) vt9Var.c);
                break;
            default:
                r = ((jlb) vt9Var.c).title;
                break;
        }
        this.r = new tre(r, 16.0f, pm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) pm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            jm2 jm2Var = new jm2(R.drawable.settings_arrow, 0);
            jm2Var.L = 1.25f;
            jm2Var.M = 1.25f;
            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new tre(spannableStringBuilder, 14.0f, null);
        vt9 vt9Var2 = this.I;
        byte b = vt9Var2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                md0 md0Var = new md0((ave) null);
                w8d w8dVar = (w8d) vt9Var2.c;
                md0Var.p(w8dVar);
                imageReceiver.S(w8dVar, md0Var, null);
                break;
            default:
                md0 md0Var2 = new md0((ave) null);
                jlb jlbVar = (jlb) vt9Var2.c;
                md0Var2.o(jlbVar);
                imageReceiver.S(jlbVar, md0Var2, null);
                break;
        }
        this.n = true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        Object obj;
        float e = this.d.e(this.H);
        tre treVar = this.r;
        if (treVar == null || this.s == null || e <= 0.0f) {
            return;
        }
        treVar.p = getWidth() * 0.7f;
        this.s.p = getWidth() * 0.7f;
        float M = pm.M(5.0f);
        float M2 = pm.M(10.0f);
        float M3 = pm.M(32.0f);
        float M4 = pm.M(2.0f);
        float M5 = pm.M(11.0f);
        float max = Math.max(Math.min(pm.M(200.0f), getWidth() * 0.8f), Math.max(this.r.c, this.s.c) + (this.n ? M5 + M3 + M5 : 0.0f) + M + pm.M(15.0f) + M);
        float max2 = Math.max(this.n ? M3 : 0.0f, this.s.h() + this.r.h() + M4) + M2 + M2;
        float V1 = pm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
        float M6 = (1.0f - e) * pm.M(15.0f);
        float width = (getWidth() - max) / 2.0f;
        float height = (getHeight() - max2) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height2 = (getHeight() + max2) / 2.0f;
        RectF rectF = this.e;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        pm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
        rectF2.offset(0.0f, M6);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.x;
        if (i < 29 || (obj = this.K) == null || this.J == null) {
            f = M;
            f2 = 2.0f;
            paint.setColor(eve.q1(e, -587202560));
            canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
        } else {
            RenderNode h = gn0.h(obj);
            this.w.rewind();
            f2 = 2.0f;
            f = M;
            this.w.addRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
            getLocationOnScreen(this.N);
            this.J.getLocationOnScreen(this.O);
            canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
            canvas.clipPath(this.w);
            canvas.translate(r8[0] - r4[0], r8[1] - r4[1]);
            float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
            canvas.scale(max3, max3);
            canvas.drawRenderNode(h);
            canvas.restore();
            paint.setColor(eve.q1(e, 1879048192));
            canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
        }
        canvas.save();
        canvas.translate(0.0f, M6);
        canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
        if (this.n) {
            float f3 = M3 / f2;
            ImageReceiver imageReceiver = this.h;
            imageReceiver.o0((int) f3);
            imageReceiver.g0(rectF.left + f + M5, rectF.centerY() - f3, M3, M3);
            imageReceiver.setAlpha(e);
            imageReceiver.g(canvas);
        }
        float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f2);
        tre treVar2 = this.r;
        treVar2.c(rectF.left + (this.n ? M5 + M3 + M5 : 0.0f) + f, (treVar2.h() / f2) + centerY, e, -1, canvas);
        this.s.c(rectF.left + (this.n ? M3 + M5 + M5 : 0.0f) + f, (this.s.h() / f2) + this.r.h() + centerY + M4, e, eve.s(-16777216, -1610612737), canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o7b o7bVar;
        boolean z = this.H;
        u51 u51Var = this.y;
        if (!z || this.I == null) {
            this.P = false;
            u51Var.c(false);
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.e;
        byte b = 1;
        if (action == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.P = true;
                u51Var.c(true);
            }
        } else if (motionEvent.getAction() == 2) {
            if (u51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                u51Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (u51Var.i && (o7bVar = this.c) != null && this.I != null) {
                o7bVar.a(new ut9(this, b));
            }
            u51Var.c(false);
            this.P = false;
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
            this.P = false;
        }
        return this.P || u51Var.i;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.J();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r0 = r9.L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r0.run();
        r9.L = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r9.I = null;
        r9.M = r10;
        r0 = r9.a;
        r1 = new ut9(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = rd7.w1(r0);
        r5 = r0.S2;
        r6 = android.net.Uri.parse(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (android.text.TextUtils.equals(r6.getHost(), r5) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        r5 = r6.getPathSegments();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r5.isEmpty() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r5 = r5.get(0);
        r6 = r6.getQueryParameter("ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r7 = r0.g2(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if ((r7 instanceof w8d) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r1.a(new vt9(r10, (w8d) r7, (byte) 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if ((r7 instanceof jlb) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        r1.a(new vt9(r10, (jlb) r7, (byte) 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r3 = r0.e2().Q(r5, r6, new rq6((byte) 9, (java.lang.Object) r1, (java.lang.Object) r0, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        xc4.g(r10, true);
        r1.a(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLink(String str) {
        vt9 vt9Var;
        boolean isEmpty = TextUtils.isEmpty(str);
        n7b n7bVar = this.b;
        byte b = 0;
        m0f m0fVar = null;
        if (isEmpty) {
            m0f m0fVar2 = this.L;
            if (m0fVar2 != null) {
                m0fVar2.run();
                this.L = null;
            }
            if (this.H) {
                invalidate();
            }
            this.H = false;
            this.M = null;
            if (n7bVar != null) {
                n7bVar.run();
                return;
            }
            return;
        }
        if ((r0 = this.I) != null) {
            vt9Var = this.I;
            if (vt9Var == null) {
                return;
            } else {
                return;
            }
        }
        vt9Var = this.I;
        if (vt9Var == null && !this.H && TextUtils.equals(vt9Var.a, str)) {
            this.H = true;
            a();
            invalidate();
            if (n7bVar != null) {
                n7bVar.run();
                return;
            }
            return;
        }
        return;
        this.L = m0fVar;
    }
}
