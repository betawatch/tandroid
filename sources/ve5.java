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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ve5 extends FrameLayout {
    public final RectF E;
    public int F;
    public int G;
    public float H;
    public long I;
    public final float[] J;
    public boolean K;
    public final /* synthetic */ xe5 L;
    public final la9 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final ia9 d;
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
    public ve5(xe5 xe5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        this.L = xe5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.E = new RectF();
        this.J = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = we2.H(groupCallParticipant) / 20000.0f;
        this.H = 1.0f;
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        ia9 ia9Var = new ia9(R.raw.speaker, bm.M(24.0f), bm.M(24.0f), true, null);
        this.d = ia9Var;
        la9 la9Var = new la9(context);
        this.a = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.setAnimation(ia9Var);
        la9Var.setTag(this.r == 0.0d ? 1 : null);
        addView(la9Var, k1f.d(-2, 40.0f, (kh6.a0 ? 5 : 3) | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        ia9Var.L(this.r == 0.0d ? 17 : 34);
        ia9Var.J(ia9Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(textView, nwb.Wg, null);
        textView.setTextSize(1, 16.0f);
        double H = we2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        textView.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
        textView.setPadding(kh6.a0 ? 0 : bm.M(43.0f), 0, kh6.a0 ? bm.M(43.0f) : 0, 0);
        addView(textView, k1f.e(-2, -2, (kh6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (we2.H(groupCallParticipant) / 100.0d);
        int i = 0;
        while (true) {
            float[] fArr = this.J;
            if (i >= fArr.length) {
                return;
            }
            if (H2 > (i == 0 ? 0 : i == 1 ? 50 : dv7.f2)) {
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
            double H = we2.H(groupCallParticipant) / 100.0d;
            Locale locale = Locale.US;
            this.b.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(groupCallParticipant, groupCallParticipant.volume);
            if (z) {
                long C1 = pa7.C1(groupCallParticipant.peer);
                xe5 xe5Var = this.L;
                k5 k5Var = xe5Var.j1;
                TLObject X1 = C1 > 0 ? xi7.s1(k5Var.a).X1(Long.valueOf(C1)) : xi7.s1(k5Var.a).M0(Long.valueOf(-C1));
                if (groupCallParticipant.volume == 0) {
                    be5 be5Var = xe5Var.Q4;
                    if (be5Var != null) {
                        be5Var.dismiss();
                        xe5Var.Q4 = null;
                    }
                    xe5Var.O0(true);
                    xe5Var.m1(groupCallParticipant, C1, xe5Var.B0() ? 0 : 5);
                } else {
                    VoIPService.getSharedInstance().editCallMember(X1, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            Integer num = this.r == 0.0d ? 1 : null;
            la9 la9Var = this.a;
            if ((la9Var.getTag() != null || num == null) && (la9Var.getTag() == null || num != null)) {
                return;
            }
            int i = this.r == 0.0d ? 17 : 34;
            ia9 ia9Var = this.d;
            ia9Var.L(i);
            ia9Var.I(this.r != 0.0d ? 17 : 0);
            ia9Var.start();
            la9Var.setTag(num);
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
        ve5 ve5Var = this;
        int i4 = ve5Var.F;
        double d = ve5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            ve5Var.F = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            ve5Var.F = -3562181;
        } else if (d < 0.5d || d > 0.75d) {
            i = -11688225;
            ve5Var.F = -11688225;
        } else {
            i = -11027349;
            ve5Var.F = -11027349;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (i4 == 0) {
            ve5Var.H = 1.0f;
        } else {
            i = bm.T0(ve5Var.H, 1.0f, ve5Var.G, i4);
            if (i4 != ve5Var.F) {
                ve5Var.H = 0.0f;
                ve5Var.G = i;
            }
        }
        Paint paint = ve5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - ve5Var.I;
        if (j > 17) {
            j = 17;
        }
        ve5Var.I = elapsedRealtime;
        float f3 = ve5Var.H;
        if (f3 < 1.0f) {
            float f4 = (j / 200.0f) + f3;
            ve5Var.H = f4;
            if (f4 > 1.0f) {
                ve5Var.H = 1.0f;
            } else {
                ve5Var.invalidate();
            }
        }
        ve5Var.x.reset();
        float f5 = 6.0f;
        float M2 = bm.M(6.0f);
        float[] fArr = ve5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        float M3 = bm.M(6.0f) * (ve5Var.n < bm.M(12.0f) ? Math.max(0.0f, (ve5Var.n - bm.M(6.0f)) / bm.M(6.0f)) : 1.0f);
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        float f6 = ve5Var.n;
        float measuredHeight = ve5Var.getMeasuredHeight();
        RectF rectF = ve5Var.E;
        rectF.set(0.0f, 0.0f, f6, measuredHeight);
        ve5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        ve5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(ve5Var.x, paint);
        int H = (int) (we2.H(ve5Var.c) / 100.0d);
        la9 la9Var = ve5Var.a;
        int M4 = bm.M(5.0f) + (la9Var.getMeasuredWidth() / 2) + la9Var.getLeft();
        int measuredHeight2 = (la9Var.getMeasuredHeight() / 2) + la9Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = ve5Var.J;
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
                    i2 = dv7.f2;
                }
                i3 = i2;
            }
            float f7 = f;
            float M5 = bm.M(2.0f);
            float f8 = fArr2[i7];
            float f9 = (f2 - f8) * M5;
            float f10 = f2;
            Paint paint2 = ve5Var.w;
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
            ve5Var = this;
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
