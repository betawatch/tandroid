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
import android.view.animation.LinearInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y8d implements tf7 {
    public final bf2 a;
    public final bn9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final uf7 i;
    public final f6c j;
    public float k;
    public float l;

    public y8d(bf2 bf2Var, ot1 ot1Var, bn9 bn9Var, uf7 uf7Var, f6c f6cVar) {
        this.j = f6cVar;
        this.a = bf2Var;
        this.i = uf7Var;
        this.b = bn9Var;
        bf2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ot1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, cm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = bf2Var.getMessageObject().m1;
        uf7Var.a.add(this);
        uf7Var.a();
        uf7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new umb(this, uf7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new x8d(this, bf2Var, uf7Var));
        if (bf2Var.getSeekBarWaveform() != null) {
            qfa seekBarWaveform = bf2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            bf2 bf2Var2 = seekBarWaveform.n;
            if (bf2Var2 != null) {
                bf2Var2.invalidate();
            }
        }
    }

    @Override // tf7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        uf7 uf7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - uf7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - uf7Var.getY();
        }
        bf2 bf2Var = this.a;
        int i = bf2Var.getMessageObject().m1;
        int i2 = this.h;
        bn9 bn9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (bn9Var.getY() + (bf2Var.getY() + bf2Var.getRadialProgress().a.centerY())) - uf7Var.getY();
            x2 = (bn9Var.getX() + (bf2Var.getX() + bf2Var.getRadialProgress().a.centerX())) - uf7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = i83.f.getInterpolation(f2);
        float interpolation2 = i83.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = bf2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        bn9Var.getY();
        uf7Var.getY();
        bn9Var.getMeasuredHeight();
        if (uf7Var.getMeasuredHeight() > 0) {
            uf7Var.getMeasuredHeight();
        }
        int i3 = bf2Var.getRadialProgress().p;
        int i4 = j6c.Je;
        f6c f6cVar = this.j;
        float f8 = f3;
        int u0 = j6c.u0(i4, f6cVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = lq2.f(interpolation, u0, j6c.u0(i3, f6cVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            gm0 gm0Var = recordCircle.h;
            gm0 gm0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = i83.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((gm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            gm0Var2.a(f4, f6, canvas, gm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((gm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            gm0Var.a(f4, f6, canvas, gm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - bf2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - bf2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        bf2Var.getRadialProgress().E = interpolation;
        bf2Var.getRadialProgress().B = false;
        final float f17 = f;
        bf2Var.D1(canvas, interpolation, new Runnable() { // from class: w8d
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                y8d y8dVar = y8d.this;
                RadialProgress2 radialProgress = y8dVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = y8dVar.g;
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
                        rect.set(fr1.z(2, i5, drawable), fr1.y(2, i6, drawable), fr1.w(2, i5, drawable), fr1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(fr1.z(2, i5, drawable2), fr1.y(2, i6, drawable2), fr1.w(2, i5, drawable2), fr1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - cm.M(12.0f), i6 - cm.M(12.0f), cm.M(12.0f) + i5, cm.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - cm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - cm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        bf2Var.getRadialProgress().B = true;
        bf2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
