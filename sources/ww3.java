// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ww3 extends View {
    public mm2 a;
    public boolean b;
    public final int c;
    public en d;
    public final xw3 e;
    public ImageReceiver f;
    public long h;
    public ImageReceiver n;
    public final u51 r;
    public boolean s;

    public ww3(Context context, xw3 xw3Var) {
        super(context);
        this.c = yhf.w0;
        this.r = new u51(this);
        setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        this.e = xw3Var;
    }

    public final void a(dsb dsbVar, boolean z) {
        if (this.h != (dsbVar == null ? 0L : dsbVar.id)) {
            en enVar = this.d;
            if (enVar != null) {
                enVar.o(this);
            }
            if (dsbVar == null) {
                this.b = false;
                this.h = 0L;
                this.d = null;
                return;
            }
            this.b = true;
            this.h = dsbVar.id;
            int i = sx3.B1;
            en l = en.l(this.c, a3i.e(z ? 1 : 16388) ? 3 : 13, dsbVar);
            this.d = l;
            if (this.s) {
                l.b(this);
            }
        }
    }

    public float getScale() {
        return this.r.a(0.15f);
    }

    @Override // android.view.View
    public final void invalidate() {
        this.e.invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        en enVar = this.d;
        if (enVar != null) {
            enVar.b(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.g0(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f.g(canvas);
            return;
        }
        en enVar = this.d;
        if (enVar != null) {
            enVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
        this.d = null;
        this.h = 0L;
        this.b = false;
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            this.f = imageReceiver;
            imageReceiver.k0(7);
            ImageReceiver imageReceiver2 = this.f;
            imageReceiver2.V0 = true;
            if (this.s) {
                imageReceiver2.H();
            }
        }
        this.f.e0(drawable);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }

    public void setSticker(dsb dsbVar) {
        this.b = false;
        if (dsbVar == null) {
            ImageReceiver imageReceiver = this.f;
            if (imageReceiver != null) {
                this.h = 0L;
                imageReceiver.f();
                return;
            }
            return;
        }
        long j = this.h;
        long j2 = dsbVar.id;
        if (j != j2) {
            this.h = j2;
            if (this.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                this.f = imageReceiver2;
                imageReceiver2.k0(7);
                ImageReceiver imageReceiver3 = this.f;
                imageReceiver3.V0 = true;
                if (this.s) {
                    imageReceiver3.H();
                }
            }
            this.f.n0(!this.b ? this : this.e);
            qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
            String str = "video/webm".equals(dsbVar.mime_type) ? "80_80_g" : "80_80";
            if (!a3i.e(1)) {
                str = str.concat("_firstframe");
            }
            this.f.X(vo5.b(dsbVar), str, vo5.c(y, dsbVar), "80_80", null, 0L, null, dsbVar, 0);
        }
    }
}
