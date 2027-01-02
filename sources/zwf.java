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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zwf implements r47 {
    public final nb2 a;
    public final a89 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final s47 i;
    public final ave j;
    public float k;
    public float l;

    public zwf(nb2 nb2Var, pr1 pr1Var, a89 a89Var, s47 s47Var, ave aveVar) {
        this.j = aveVar;
        this.a = nb2Var;
        this.i = s47Var;
        this.b = a89Var;
        nb2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = pr1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = nb2Var.getMessageObject().m1;
        ((ArrayList) s47Var.b).add(this);
        s47Var.a();
        ((ViewGroup) s47Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new m2b(this, s47Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new ywf(this, nb2Var, s47Var));
        if (nb2Var.getSeekBarWaveform() != null) {
            oy9 seekBarWaveform = nb2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            nb2 nb2Var2 = seekBarWaveform.n;
            if (nb2Var2 != null) {
                nb2Var2.invalidate();
            }
        }
    }

    @Override // r47
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        s47 s47Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - s47Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - s47Var.getY();
        }
        nb2 nb2Var = this.a;
        int i = nb2Var.getMessageObject().m1;
        int i2 = this.h;
        a89 a89Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (a89Var.getY() + (nb2Var.getY() + nb2Var.getRadialProgress().a.centerY())) - s47Var.getY();
            x2 = (a89Var.getX() + (nb2Var.getX() + nb2Var.getRadialProgress().a.centerX())) - s47Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = q33.f.getInterpolation(f2);
        float interpolation2 = q33.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = nb2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        a89Var.getY();
        s47Var.getY();
        a89Var.getMeasuredHeight();
        if (s47Var.getMeasuredHeight() > 0) {
            s47Var.getMeasuredHeight();
        }
        int i3 = nb2Var.getRadialProgress().p;
        int i4 = eve.Je;
        ave aveVar = this.j;
        float f8 = f3;
        int u0 = eve.u0(i4, aveVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = im2.f(interpolation, u0, eve.u0(i3, aveVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            yl0 yl0Var = recordCircle.h;
            yl0 yl0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = q33.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((yl0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            yl0Var2.a(f4, f6, canvas, yl0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((yl0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            yl0Var.a(f4, f6, canvas, yl0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - nb2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - nb2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        nb2Var.getRadialProgress().E = interpolation;
        nb2Var.getRadialProgress().B = false;
        final float f17 = f;
        nb2Var.I1(canvas, interpolation, new Runnable() { // from class: xwf
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                zwf zwfVar = zwf.this;
                RadialProgress2 radialProgress = zwfVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = zwfVar.g;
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
                        rect.set(op1.z(2, i5, drawable), op1.y(2, i6, drawable), op1.w(2, i5, drawable), op1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(op1.z(2, i5, drawable2), op1.y(2, i6, drawable2), op1.w(2, i5, drawable2), op1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - pm.M(12.0f), i6 - pm.M(12.0f), pm.M(12.0f) + i5, pm.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - pm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - pm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        nb2Var.getRadialProgress().B = true;
        nb2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
