// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yof implements eb7 {
    public final pd2 a;
    public final ch9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final fb7 i;
    public final ule j;
    public float k;
    public float l;

    public yof(pd2 pd2Var, ts1 ts1Var, ch9 ch9Var, fb7 fb7Var, ule uleVar) {
        this.j = uleVar;
        this.a = pd2Var;
        this.i = fb7Var;
        this.b = ch9Var;
        pd2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ts1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, nm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = pd2Var.getMessageObject().m1;
        ((ArrayList) fb7Var.c).add(this);
        fb7Var.a();
        ((ViewGroup) fb7Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ueb(this, fb7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new xof(this, pd2Var, fb7Var));
        if (pd2Var.getSeekBarWaveform() != null) {
            z8a seekBarWaveform = pd2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            pd2 pd2Var2 = seekBarWaveform.n;
            if (pd2Var2 != null) {
                pd2Var2.invalidate();
            }
        }
    }

    @Override // eb7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        fb7 fb7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - fb7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - fb7Var.getY();
        }
        pd2 pd2Var = this.a;
        int i = pd2Var.getMessageObject().m1;
        int i2 = this.h;
        ch9 ch9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (ch9Var.getY() + (pd2Var.getY() + pd2Var.getRadialProgress().a.centerY())) - fb7Var.getY();
            x2 = (ch9Var.getX() + (pd2Var.getX() + pd2Var.getRadialProgress().a.centerX())) - fb7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = i63.f.getInterpolation(f2);
        float interpolation2 = i63.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = pd2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        ch9Var.getY();
        fb7Var.getY();
        ch9Var.getMeasuredHeight();
        if (fb7Var.getMeasuredHeight() > 0) {
            fb7Var.getMeasuredHeight();
        }
        int i3 = pd2Var.getRadialProgress().p;
        int i4 = yle.Je;
        ule uleVar = this.j;
        float f8 = f3;
        int u0 = yle.u0(i4, uleVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = so2.f(interpolation, u0, yle.u0(i3, uleVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            hm0 hm0Var = recordCircle.h;
            hm0 hm0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = i63.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((hm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            hm0Var2.a(f4, f6, canvas, hm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((hm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            hm0Var.a(f4, f6, canvas, hm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - pd2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - pd2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        pd2Var.getRadialProgress().E = interpolation;
        pd2Var.getRadialProgress().B = false;
        final float f17 = f;
        pd2Var.I1(canvas, interpolation, new Runnable() { // from class: wof
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                yof yofVar = yof.this;
                RadialProgress2 radialProgress = yofVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f19 = centerX;
                float f20 = centerY;
                canvas3.translate(-f19, -f20);
                float f21 = f16;
                float f22 = 1.0f / f21;
                float f23 = f4;
                float f24 = f6;
                canvas3.scale(f22, f22, f23, f24);
                ChatActivityEnterView.RecordCircle recordCircle2 = yofVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f2;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.m5;
                    Rect rect = chatActivityEnterView2.K4;
                    Drawable drawable2 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            drawable2 = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        }
                        drawable = chatActivityEnterView2.I4;
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(oq1.z(2, i5, drawable), oq1.y(2, i6, drawable), oq1.w(2, i5, drawable), oq1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(oq1.z(2, i5, drawable2), oq1.y(2, i6, drawable2), oq1.w(2, i5, drawable2), oq1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - nm.M(12.0f), i6 - nm.M(12.0f), nm.M(12.0f) + i5, nm.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - nm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - nm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        pd2Var.getRadialProgress().B = true;
        pd2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
