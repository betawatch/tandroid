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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ww9 extends View {
    public boolean E;
    public vw9 F;
    public geb G;
    public Object H;
    public p59 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final bdb b;
    public ddb c;
    public final mn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public qnb r;
    public qnb s;
    private final Path w;
    public final Paint x;
    public final v51 y;

    public ww9(Activity activity, int i, bdb bdbVar) {
        super(activity);
        this.d = new mn(this, 0L, 320L, r53.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new v51(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = bdbVar;
    }

    public final void a() {
        vw9 vw9Var = this.F;
        if (vw9Var == null) {
            return;
        }
        this.r = new qnb(vw9Var.b(), 16.0f, hm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) hm.D2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            do2 do2Var = new do2(R.drawable.settings_arrow, 0);
            do2Var.I = 1.25f;
            do2Var.J = 1.25f;
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new qnb(spannableStringBuilder, 14.0f, null);
        this.F.d(this.h);
        this.n = true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        Object obj;
        float d = this.d.d(this.E);
        qnb qnbVar = this.r;
        if (qnbVar == null || this.s == null || d <= 0.0f) {
            return;
        }
        qnbVar.p = getWidth() * 0.7f;
        this.s.p = getWidth() * 0.7f;
        float L = hm.L(5.0f);
        float L2 = hm.L(10.0f);
        float L3 = hm.L(32.0f);
        float L4 = hm.L(2.0f);
        float L5 = hm.L(11.0f);
        float max = Math.max(Math.min(hm.L(200.0f), getWidth() * 0.8f), Math.max(this.r.c, this.s.c) + (this.n ? L5 + L3 + L5 : 0.0f) + L + hm.L(15.0f) + L);
        float max2 = Math.max(this.n ? L3 : 0.0f, this.s.h() + this.r.h() + L4) + L2 + L2;
        float R1 = hm.R1(0.6f, 1.0f, d) * this.y.a(0.05f);
        float L6 = (1.0f - d) * hm.L(15.0f);
        float width = (getWidth() - max) / 2.0f;
        float height = (getHeight() - max2) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height2 = (getHeight() + max2) / 2.0f;
        RectF rectF = this.e;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        hm.e3(rectF2, R1, rectF2.centerX(), rectF2.centerY());
        rectF2.offset(0.0f, L6);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.x;
        if (i < 29 || (obj = this.H) == null || this.G == null) {
            f = L;
            f2 = 2.0f;
            paint.setColor(brb.p1(d, -587202560));
            canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint);
        } else {
            RenderNode h = rn0.h(obj);
            this.w.rewind();
            f2 = 2.0f;
            f = L;
            this.w.addRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
            getLocationOnScreen(this.K);
            this.G.getLocationOnScreen(this.L);
            canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
            canvas.clipPath(this.w);
            canvas.translate(r8[0] - r4[0], r8[1] - r4[1]);
            float max3 = Math.max(this.G.getWidth() / h.getWidth(), this.G.getHeight() / h.getHeight());
            canvas.scale(max3, max3);
            canvas.drawRenderNode(h);
            canvas.restore();
            paint.setColor(brb.p1(d, 1879048192));
            canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint);
        }
        canvas.save();
        canvas.translate(0.0f, L6);
        canvas.scale(R1, R1, rectF.centerX(), rectF.centerY());
        if (this.n) {
            float f3 = L3 / f2;
            ImageReceiver imageReceiver = this.h;
            imageReceiver.q0((int) f3);
            imageReceiver.i0(rectF.left + f + L5, rectF.centerY() - f3, L3, L3);
            imageReceiver.setAlpha(d);
            imageReceiver.h(canvas, null);
        }
        float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + L4)) / f2);
        qnb qnbVar2 = this.r;
        qnbVar2.c(rectF.left + (this.n ? L5 + L3 + L5 : 0.0f) + f, (qnbVar2.h() / f2) + centerY, d, -1, canvas);
        this.s.c(rectF.left + (this.n ? L3 + L5 + L5 : 0.0f) + f, (this.s.h() / f2) + this.r.h() + centerY + L4, d, brb.v(-16777216, -1610612737), canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ddb ddbVar;
        boolean z = this.E;
        v51 v51Var = this.y;
        if (!z || this.F == null) {
            this.M = false;
            v51Var.c(false);
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.e;
        byte b = 1;
        if (action == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.M = true;
                v51Var.c(true);
            }
        } else if (motionEvent.getAction() == 2) {
            if (v51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                v51Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (v51Var.i && (ddbVar = this.c) != null && this.F != null) {
                ddbVar.a(new sw9(this, b));
            }
            v51Var.c(false);
            this.M = false;
        } else if (motionEvent.getAction() == 3) {
            v51Var.c(false);
            this.M = false;
        }
        return this.M || v51Var.i;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.K();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r0 = r9.I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r0.run();
        r9.I = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r9.F = null;
        r9.J = r10;
        r0 = r9.a;
        r1 = new sw9(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = ye7.t1(r0);
        r5 = r0.N2;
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
    
        r2 = r5.get(0);
        r5 = r6.getQueryParameter("ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r6 = r0.d2(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if ((r6 instanceof org.telegram.tgnet.TLRPC.User) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r1.a(new tw9(r10, (org.telegram.tgnet.TLRPC.User) r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if ((r6 instanceof org.telegram.tgnet.TLRPC.Chat) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        r1.a(new uw9(r10, (org.telegram.tgnet.TLRPC.Chat) r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r3 = r0.b2().a(r2, r5, new e88((java.lang.Object) r1, (java.lang.Object) r0, (java.lang.Object) r10, (byte) 4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
    
        fd4.g(r10, true);
        r1.a(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLink(String str) {
        vw9 vw9Var;
        boolean isEmpty = TextUtils.isEmpty(str);
        bdb bdbVar = this.b;
        byte b = 0;
        p59 p59Var = null;
        if (isEmpty) {
            p59 p59Var2 = this.I;
            if (p59Var2 != null) {
                p59Var2.run();
                this.I = null;
            }
            if (this.E) {
                invalidate();
            }
            this.E = false;
            this.J = null;
            if (bdbVar != null) {
                bdbVar.run();
                return;
            }
            return;
        }
        if ((r0 = this.F) != null) {
            vw9Var = this.F;
            if (vw9Var == null) {
                return;
            } else {
                return;
            }
        }
        vw9Var = this.F;
        if (vw9Var == null && !this.E && TextUtils.equals(vw9Var.a, str)) {
            this.E = true;
            a();
            invalidate();
            if (bdbVar != null) {
                bdbVar.run();
                return;
            }
            return;
        }
        return;
        this.I = p59Var;
    }
}
