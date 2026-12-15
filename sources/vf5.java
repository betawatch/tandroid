// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vf5 extends FrameLayout {
    public final RectF E;
    public int F;
    public int G;
    public float H;
    public long I;
    public final float[] J;
    public boolean K;
    public final /* synthetic */ xf5 L;
    public final jb9 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final gb9 d;
    public boolean e;
    public float f;
    public float h;
    public int n;
    public double r;
    public final Paint s;
    public final Paint w;
    private Path x;
    public final float[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf5(xf5 xf5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        this.L = xf5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.E = new RectF();
        this.J = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = bf2.H(groupCallParticipant) / 20000.0f;
        this.H = 1.0f;
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        gb9 gb9Var = new gb9(R.raw.speaker, bm.M(24.0f), bm.M(24.0f), true, null);
        this.d = gb9Var;
        jb9 jb9Var = new jb9(context);
        this.a = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.setAnimation(gb9Var);
        jb9Var.setTag(this.r == 0.0d ? 1 : null);
        addView(jb9Var, l3f.d(-2, 40.0f, (ki6.a0 ? 5 : 3) | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        gb9Var.L(this.r == 0.0d ? 17 : 34);
        gb9Var.J(gb9Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        izb.X(textView, gyb.Qg, null);
        textView.setTextSize(1, 16.0f);
        double H = bf2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        textView.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
        textView.setPadding(ki6.a0 ? 0 : bm.M(43.0f), 0, ki6.a0 ? bm.M(43.0f) : 0, 0);
        addView(textView, l3f.e(-2, -2, (ki6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (bf2.H(groupCallParticipant) / 100.0d);
        int i = 0;
        while (true) {
            float[] fArr = this.J;
            if (i >= fArr.length) {
                return;
            }
            if (H2 > (i == 0 ? 0 : i == 1 ? 50 : uv7.f2)) {
                fArr[i] = 1.0f;
            } else {
                fArr[i] = 0.0f;
            }
            i++;
        }
    }

    public final void a(double d, boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.r = d;
            TLRPC.GroupCallParticipant groupCallParticipant = this.c;
            groupCallParticipant.volume = (int) (d * 20000.0d);
            groupCallParticipant.volume_by_admin = false;
            groupCallParticipant.flags |= 128;
            double H = bf2.H(groupCallParticipant) / 100.0d;
            Locale locale = Locale.US;
            this.b.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(groupCallParticipant, groupCallParticipant.volume);
            if (z) {
                long C1 = db7.C1(groupCallParticipant.peer);
                xf5 xf5Var = this.L;
                k5 k5Var = xf5Var.j1;
                TLObject X1 = C1 > 0 ? oj7.s1(k5Var.a).X1(Long.valueOf(C1)) : oj7.s1(k5Var.a).M0(Long.valueOf(-C1));
                if (groupCallParticipant.volume == 0) {
                    bf5 bf5Var = xf5Var.Q4;
                    if (bf5Var != null) {
                        bf5Var.dismiss();
                        xf5Var.Q4 = null;
                    }
                    xf5Var.O0(true);
                    xf5Var.m1(groupCallParticipant, C1, xf5Var.B0() ? 0 : 5);
                } else {
                    VoIPService.getSharedInstance().editCallMember(X1, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            Integer num = this.r == 0.0d ? 1 : null;
            jb9 jb9Var = this.a;
            if ((jb9Var.getTag() != null || num == null) && (jb9Var.getTag() == null || num != null)) {
                return;
            }
            int i = this.r == 0.0d ? 17 : 34;
            gb9 gb9Var = this.d;
            gb9Var.L(i);
            gb9Var.I(this.r != 0.0d ? 17 : 0);
            gb9Var.start();
            jb9Var.setTag(num);
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = motionEvent.getX();
            this.h = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.e = false;
            if (motionEvent.getAction() == 1) {
                if (Math.abs(motionEvent.getY() - this.h) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    int x = (int) motionEvent.getX();
                    this.n = x;
                    if (x < 0) {
                        this.n = 0;
                    } else if (x > getMeasuredWidth()) {
                        this.n = getMeasuredWidth();
                    }
                    this.K = true;
                }
            }
            if (this.K) {
                if (motionEvent.getAction() == 1) {
                    a(this.n / getMeasuredWidth(), true);
                }
                this.K = false;
                invalidate();
                return true;
            }
        } else if (motionEvent.getAction() == 2) {
            if (!this.e) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                if (Math.abs(motionEvent.getY() - this.h) <= viewConfiguration.getScaledTouchSlop() && Math.abs(motionEvent.getX() - this.f) > viewConfiguration.getScaledTouchSlop()) {
                    this.e = true;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                        int x2 = (int) motionEvent.getX();
                        this.n = x2;
                        if (x2 < 0) {
                            this.n = 0;
                        } else if (x2 > getMeasuredWidth()) {
                            this.n = getMeasuredWidth();
                        }
                        this.K = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (this.K) {
                int x3 = (int) motionEvent.getX();
                this.n = x3;
                if (x3 < 0) {
                    this.n = 0;
                } else if (x3 > getMeasuredWidth()) {
                    this.n = getMeasuredWidth();
                }
                a(this.n / getMeasuredWidth(), false);
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float M;
        int i2;
        int i3;
        vf5 vf5Var = this;
        int i4 = vf5Var.F;
        double d = vf5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            vf5Var.F = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            vf5Var.F = -3562181;
        } else if (d < 0.5d || d > 0.75d) {
            i = -11688225;
            vf5Var.F = -11688225;
        } else {
            i = -11027349;
            vf5Var.F = -11027349;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (i4 == 0) {
            vf5Var.H = 1.0f;
        } else {
            i = bm.T0(vf5Var.H, 1.0f, vf5Var.G, i4);
            if (i4 != vf5Var.F) {
                vf5Var.H = 0.0f;
                vf5Var.G = i;
            }
        }
        Paint paint = vf5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - vf5Var.I;
        if (j > 17) {
            j = 17;
        }
        vf5Var.I = elapsedRealtime;
        float f3 = vf5Var.H;
        if (f3 < 1.0f) {
            float f4 = (j / 200.0f) + f3;
            vf5Var.H = f4;
            if (f4 > 1.0f) {
                vf5Var.H = 1.0f;
            } else {
                vf5Var.invalidate();
            }
        }
        vf5Var.x.reset();
        float f5 = 6.0f;
        float M2 = bm.M(6.0f);
        float[] fArr = vf5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        float M3 = bm.M(6.0f) * (vf5Var.n < bm.M(12.0f) ? Math.max(0.0f, (vf5Var.n - bm.M(6.0f)) / bm.M(6.0f)) : 1.0f);
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        float f6 = vf5Var.n;
        float measuredHeight = vf5Var.getMeasuredHeight();
        RectF rectF = vf5Var.E;
        rectF.set(0.0f, 0.0f, f6, measuredHeight);
        vf5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        vf5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(vf5Var.x, paint);
        int H = (int) (bf2.H(vf5Var.c) / 100.0d);
        jb9 jb9Var = vf5Var.a;
        int M4 = bm.M(5.0f) + (jb9Var.getMeasuredWidth() / 2) + jb9Var.getLeft();
        int measuredHeight2 = (jb9Var.getMeasuredHeight() / 2) + jb9Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = vf5Var.J;
            if (i7 >= fArr2.length) {
                return;
            }
            if (i7 == 0) {
                M = bm.M(f5);
                i3 = i6;
            } else {
                if (i7 == i5) {
                    M = bm.M(10.0f);
                    i2 = 50;
                } else {
                    M = bm.M(14.0f);
                    i2 = uv7.f2;
                }
                i3 = i2;
            }
            float f7 = f;
            float M5 = bm.M(2.0f);
            float f8 = fArr2[i7];
            float f9 = (f2 - f8) * M5;
            float f10 = f2;
            Paint paint2 = vf5Var.w;
            paint2.setAlpha((int) (255.0f * f8));
            float f11 = M4;
            float f12 = measuredHeight2;
            rectF.set((f11 - M) + f9, (f12 - M) + f9, (f11 + M) - f9, (f12 + M) - f9);
            canvas2.drawArc(rectF, -50.0f, 100.0f, false, paint2);
            if (H > i3) {
                float f13 = fArr2[i7];
                if (f13 < f10) {
                    float f14 = (j / 180.0f) + f13;
                    fArr2[i7] = f14;
                    if (f14 > f10) {
                        fArr2[i7] = f10;
                    }
                    invalidate();
                }
            } else {
                float f15 = fArr2[i7];
                if (f15 > f7) {
                    float f16 = f15 - (j / 180.0f);
                    fArr2[i7] = f16;
                    if (f16 < f7) {
                        fArr2[i7] = f7;
                    }
                    invalidate();
                }
            }
            i7++;
            vf5Var = this;
            canvas2 = canvas;
            f = f7;
            f2 = f10;
            f5 = 6.0f;
            i5 = 1;
            i6 = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
