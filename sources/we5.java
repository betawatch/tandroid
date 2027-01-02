// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class we5 extends View implements xue {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final ave K;
    public final boolean L;
    public final byte M;
    public boolean N;
    public int O;
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;
    public final Drawable e;
    public final RectF f;
    public final ImageReceiver h;
    public final StaticLayout n;
    public final md0 r;
    public final tu2 s;
    public final int w;
    public final float x;
    public float y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public we5(Context context, Object obj, tu2 tu2Var, boolean z, ave aveVar) {
        super(context);
        String str;
        md0 md0Var;
        String str2;
        vo5 b;
        jlb jlbVar;
        vo5 m;
        jlb jlbVar2;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = aveVar;
        this.L = z;
        this.d = false;
        this.s = tu2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = pm.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        md0 md0Var2 = new md0((ave) null);
        this.r = md0Var2;
        md0Var2.s(pm.M(20.0f));
        boolean z2 = obj instanceof String;
        boolean z3 = true;
        if (z2) {
            String str3 = (String) obj;
            md0Var2.p = 0.8f;
            switch (str3.hashCode()) {
                case -1716307998:
                    str3.equals("archived");
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str3.equals("miniapps")) {
                        this.d = true;
                        md0Var2.h(eve.u0(eve.N7, aveVar), eve.u0(eve.U7, aveVar));
                        this.M = (byte) 2;
                        str2 = md6.M0(2131746339, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str3.equals("groups")) {
                        md0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str2 = md6.M0(2131750697, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str3.equals("non_contacts")) {
                        md0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str2 = md6.M0(2131750641, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str3.equals("contacts")) {
                        md0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str2 = md6.M0(2131750714, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str3.equals("premium")) {
                        this.d = true;
                        md0Var2.g(eve.u0(eve.zk, aveVar));
                        this.M = (byte) 1;
                        str2 = md6.M0(2131746313, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str3.equals("new_chats")) {
                        md0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str2 = md6.M0(2131750650, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str3.equals("bots")) {
                        md0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str2 = md6.M0(2131750724, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str3.equals("read")) {
                        md0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str2 = md6.M0(2131750640, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str3.equals("muted")) {
                        md0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str2 = md6.M0(2131750659, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str3.equals("existing_chats")) {
                        md0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str2 = md6.M0(2131750699, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str3.equals("channels")) {
                        md0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str2 = md6.M0(2131750723, null);
                        break;
                    }
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
                default:
                    md0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = md6.M0(2131750727, null);
                    break;
            }
            b = null;
            jlbVar = null;
        } else {
            if (!(obj instanceof w8d)) {
                if (obj instanceof jlb) {
                    jlb jlbVar3 = (jlb) obj;
                    md0Var2.o(jlbVar3);
                    this.b = -jlbVar3.id;
                    str2 = jlbVar3.title;
                    vo5 m2 = vo5.m(yhf.w0, 1, jlbVar3);
                    jlbVar = jlbVar3;
                    md0Var = md0Var2;
                    str = "premium";
                    b = m2;
                } else {
                    if (obj instanceof ujd) {
                        ujd ujdVar = (ujd) obj;
                        String E0 = md6.E0(ujdVar.iso2);
                        String str4 = ujdVar.default_name;
                        md0Var2.f(17);
                        md0Var2.s(pm.M(24.0f));
                        str = "premium";
                        md0Var2.j(0L, E0, null, null);
                        md0Var2.g(eve.q1(0.7f, eve.u0(eve.j7, aveVar)));
                        this.M = (byte) 3;
                        md0Var2.w = false;
                        this.b = ujdVar.default_name.hashCode();
                        this.a = ujdVar.iso2;
                        str2 = str4;
                        md0Var = md0Var2;
                        z3 = false;
                    } else {
                        str = "premium";
                        if (obj instanceof cwc) {
                            cwc cwcVar = (cwc) obj;
                            dsb b2 = vci.b(cwcVar);
                            this.b = cwcVar.id;
                            str2 = cwcVar.title;
                            str2 = str2 == null ? "" : str2;
                            md0Var2.g(eve.q1(0.7f, eve.u0(eve.j7, aveVar)));
                            this.M = (byte) 3;
                            b = vo5.b(b2);
                            jlbVar = b2;
                            md0Var = md0Var2;
                            z3 = true;
                        } else {
                            md0Var2.j(tu2Var.a, tu2Var.i, tu2Var.j, null);
                            md0Var = md0Var2;
                            this.b = tu2Var.a;
                            this.c = tu2Var.b;
                            str2 = !TextUtils.isEmpty(tu2Var.i) ? tu2Var.i : tu2Var.j;
                            z3 = true;
                        }
                    }
                    b = null;
                    jlbVar = null;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.o0(pm.M(16.0f));
                imageReceiver.n0(this);
                imageReceiver.g0(!z3 ? 0.0f : pm.M(4.0f), 0.0f, pm.M(!z ? 28.0f : 32.0f), pm.M(z ? 28.0f : 32.0f));
                if (pm.S1()) {
                    Point point = pm.q;
                    E = qm8.E((z ? 28 : 32) + jq7.P1, Math.min(point.x, point.y), 2);
                } else {
                    E = pm.M(398 - (z ? 28 : 32)) / 2;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(lw3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z2) {
                    String str5 = (String) obj;
                    if (str.equals(str5)) {
                        imageReceiver.e0(xe5.b(getContext(), true));
                    } else if ("miniapps".equals(str5)) {
                        getContext();
                        imageReceiver.e0(xe5.a(true));
                    }
                    c();
                    jq7.i(this);
                }
                if (obj instanceof cwc) {
                    imageReceiver.a0(b, "50_50", md0Var, 0L, null, jlbVar, 1);
                } else {
                    int M2 = pm.M(z ? 20.0f : 24.0f);
                    imageReceiver.o0(0);
                    float f = M2;
                    imageReceiver.g0(pm.M(z ? 6.0f : 8.0f), pm.M(4.0f), f, f);
                    imageReceiver.a0(b, "56_56_firstframe", iuh.e((dsb) jlbVar, eve.U6, 0.3f, null), 0L, null, jlbVar, 1);
                }
                c();
                jq7.i(this);
            }
            w8d w8dVar = (w8d) obj;
            this.b = w8dVar.id;
            if (hif.B(w8dVar)) {
                str2 = md6.M0(2131745795, null);
                md0Var2.p = 0.8f;
                md0Var2.f(12);
            } else if (hif.D(w8dVar)) {
                str2 = md6.M0(2131745430, null);
                md0Var2.p = 0.8f;
                md0Var2.f(1);
            } else {
                md0Var2.p(w8dVar);
                String k = hif.k(w8dVar, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = vo5.m(yhf.w0, 1, w8dVar);
                String str6 = k;
                jlbVar2 = w8dVar;
                str2 = str6;
                jlbVar = jlbVar2;
                b = m;
            }
            jlbVar2 = null;
            m = null;
            jlbVar = jlbVar2;
            b = m;
        }
        md0Var = md0Var2;
        str = "premium";
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.o0(pm.M(16.0f));
        imageReceiver2.n0(this);
        imageReceiver2.g0(!z3 ? 0.0f : pm.M(4.0f), 0.0f, pm.M(!z ? 28.0f : 32.0f), pm.M(z ? 28.0f : 32.0f));
        if (pm.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(lw3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z2) {
        }
        if (obj instanceof cwc) {
        }
        c();
        jq7.i(this);
    }

    public final void a() {
        if (this.H) {
            this.H = false;
            this.I = System.currentTimeMillis();
            invalidate();
        }
    }

    public final void b() {
        if (this.H) {
            return;
        }
        this.H = true;
        this.I = System.currentTimeMillis();
        invalidate();
    }

    public final void c() {
        int b = this.r.b();
        int i = eve.A6;
        ave aveVar = this.K;
        int q1 = eve.q1(0.05f, eve.u0(i, aveVar));
        int u0 = eve.u0(eve.Mi, aveVar);
        int red = Color.red(q1);
        int[] iArr = this.J;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(q1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(q1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(q1);
        iArr[7] = Color.alpha(b);
        if (!this.N || u0 != this.O) {
            this.N = true;
            this.O = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        Q.setColor(q1);
    }

    public tu2 getContact() {
        return this.s;
    }

    public String getCountryIso2() {
        return this.a;
    }

    public String getKey() {
        return this.c;
    }

    public long getUid() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.H;
        float f = this.y;
        if (!z ? f != 0.0f : f != 1.0f) {
            long currentTimeMillis = System.currentTimeMillis() - this.I;
            if (currentTimeMillis < 0 || currentTimeMillis > 17) {
                currentTimeMillis = 17;
            }
            boolean z2 = this.H;
            float f2 = this.y;
            float f3 = currentTimeMillis / 120.0f;
            if (z2) {
                float f4 = f3 + f2;
                this.y = f4;
                if (f4 >= 1.0f) {
                    this.y = 1.0f;
                }
            } else {
                float f5 = f2 - f3;
                this.y = f5;
                if (f5 < 0.0f) {
                    this.y = 0.0f;
                }
            }
            invalidate();
        }
        canvas.save();
        float measuredWidth = getMeasuredWidth();
        boolean z3 = this.L;
        float M = pm.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, pm.M(16.0f), pm.M(16.0f));
            int M2 = pm.M(z3 ? 9.0f : 11.0f);
            int M3 = pm.M(z3 ? 9.0f : 11.0f);
            int M4 = pm.M(z3 ? 19.0f : 21.0f);
            int M5 = pm.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + pm.M((z3 ? 26 : 32) + 9), pm.M(z3 ? 6.0f : 8.0f));
        int i2 = eve.Ki;
        ave aveVar = this.K;
        P.setColor(im2.f(this.y, eve.u0(i2, aveVar), eve.u0(eve.D7, aveVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), md6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(pm.M((z ? 20 : 32) + 25) + this.w, pm.M(z ? 28.0f : 32.0f));
    }

    @Override // xue
    public final void updateColors() {
        try {
            md0 md0Var = this.r;
            if (md0Var != null) {
                byte b = this.M;
                ave aveVar = this.K;
                if (b == 1) {
                    md0Var.g(eve.u0(eve.zk, aveVar));
                } else if (b == 2) {
                    md0Var.h(eve.u0(eve.N7, aveVar), eve.u0(eve.U7, aveVar));
                } else if (b == 3) {
                    md0Var.g(eve.q1(0.7f, eve.u0(eve.j7, aveVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public we5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
