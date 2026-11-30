// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zb5 extends ViewGroup {
    public static final /* synthetic */ int W = 0;
    public final long E;
    public boolean F;
    public long G;
    public boolean H;
    public float I;
    public long J;
    public float K;
    public float L;
    public boolean M;
    public final float[] N;
    public final float[] O;
    public final float[] P;
    public float Q;
    public float R;
    public int S;
    public int T;
    public final p91 U;
    public final /* synthetic */ ac5 V;
    public final String a;
    public ed2 b;
    public final apc c;
    public final n91 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb5(ac5 ac5Var, Context context, String str, ed2 ed2Var) {
        super(context);
        Context context2;
        this.V = ac5Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.E = SystemClock.elapsedRealtime();
        this.F = false;
        this.K = 0.0f;
        this.L = 0.0f;
        this.N = new float[4];
        this.O = new float[4];
        this.P = new float[4];
        this.U = new p91(this, (byte) 1);
        this.a = str;
        this.b = ed2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new xi((byte) 4));
        setClipToOutline(true);
        if (ed2Var != null) {
            context2 = context;
            apc apcVar = new apc(context2, false, false, false, false);
            this.c = apcVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            zoc zocVar = apcVar.d;
            zocVar.setScalingType(scalingType);
            zocVar.setEnableHardwareScaler(true);
            apcVar.b0 = (byte) 1;
            zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new yb5(this));
            View view = apcVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(apcVar);
        } else {
            context2 = context;
            this.c = null;
        }
        n91 n91Var = new n91(context2);
        this.d = n91Var;
        addView(n91Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(pqb.w0(null, pqb.hh, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant = this.n;
        if (groupCallParticipant != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(groupCallParticipant, this.r, this.U);
        }
        this.n = null;
        apc apcVar = this.c;
        if (apcVar != null) {
            apcVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = this.b;
        if (ed2Var == null || this.c == null || this.n != null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(ed2Var.a, ed2Var.b, this.U)) {
            return;
        }
        ed2 ed2Var2 = this.b;
        this.n = ed2Var2.a;
        this.r = ed2Var2.b;
    }

    public final void c(boolean z) {
        ed2 ed2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.K = i3 / i4;
            return;
        }
        apc apcVar = this.c;
        if (apcVar != null) {
            zoc zocVar = apcVar.d;
            if (zocVar.c.P && (i = zocVar.e) > 0 && (i2 = zocVar.f) > 0) {
                this.K = i / i2;
                return;
            }
        }
        if (!z || this.K > 0.0f || (ed2Var = this.b) == null) {
            return;
        }
        float f = ed2Var.c;
        if (f > 0.0f) {
            this.K = f;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.J;
        long min = j == 0 ? 16L : Math.min(48L, uptimeMillis - j);
        this.J = uptimeMillis;
        float f = (this.H && this.F) ? 1.0f : 0.0f;
        float f2 = this.I;
        float min2 = (Math.min(1.0f, min / 150.0f) * (f - f2)) + f2;
        this.I = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.I * 255.0f));
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        if (Math.abs(f - this.I) > 0.01f) {
            invalidate();
        } else {
            this.I = f;
            this.J = 0L;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.d.layout(0, 0, i5, i6);
        apc apcVar = this.c;
        if (apcVar != null) {
            int measuredWidth = apcVar.getMeasuredWidth();
            int measuredHeight = apcVar.getMeasuredHeight();
            int i7 = (i5 - measuredWidth) / 2;
            int i8 = (i6 - measuredHeight) / 2;
            apcVar.layout(i7, i8, i7 + measuredWidth, i8 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            apcVar.setScaleX(max);
            apcVar.setScaleY(max);
        }
        int i9 = i5 >= gl.M(72.0f) && i6 >= gl.M(48.0f) ? 0 : 8;
        TextView textView = this.e;
        textView.setVisibility(i9);
        int M = (i6 - gl.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(gl.M(6.0f), M, textView.getMeasuredWidth() + gl.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(12.0f)), TLObject.FLAG_30), 0);
        apc apcVar = this.c;
        if (apcVar != null) {
            int i3 = this.S;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.T;
            if (i4 > 0) {
                size2 = i4;
            }
            if (apcVar.getMeasuredWidth() == size && apcVar.getMeasuredHeight() == size2 && !apcVar.isLayoutRequested()) {
                return;
            }
            apcVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
    }
}
