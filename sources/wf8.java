// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wf8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final jl4 n;
    public final eoa r;
    public final /* synthetic */ PhotoViewer s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        jl4 jl4Var = new jl4(0.0f);
        this.n = jl4Var;
        eoa eoaVar = new eoa(jl4Var);
        eoaVar.m = op1.k(0.0f, 750.0f, 1.0f);
        eoaVar.b(new d30(this, (byte) 12));
        this.r = eoaVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.r3.setAlpha(f);
        photoViewer.s3.setAlpha(f);
        if (!this.b) {
            if (this.c) {
                setTranslationY((1.0f - f) * pm.O(24.0f));
            }
            photoViewer.u3.setAlpha(f);
            return;
        }
        photoViewer.r3.setPivotX(r3.getWidth());
        photoViewer.r3.setPivotY(r3.getHeight());
        float f2 = 1.0f - f;
        float f3 = 1.0f - (0.1f * f2);
        photoViewer.r3.setScaleX(f3);
        photoViewer.r3.setScaleY(f3);
        jof jofVar = photoViewer.t3;
        if (jofVar.y != f2) {
            jofVar.y = f2;
            jofVar.v.invalidate();
        }
    }

    public final void b(float f) {
        if (this.a != f) {
            this.a = f;
            a(f);
        }
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            PhotoViewer photoViewer = this.s;
            if (z) {
                setTranslationY(0.0f);
                photoViewer.u3.setAlpha(1.0f);
            } else {
                photoViewer.r3.setScaleX(1.0f);
                photoViewer.r3.setScaleY(1.0f);
                jof jofVar = photoViewer.t3;
                if (jofVar.y != 0.0f) {
                    jofVar.y = 0.0f;
                    jofVar.v.invalidate();
                }
            }
            a(this.a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.a = 0.0f;
        this.h = 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        PhotoViewer photoViewer = this.s;
        float S = photoViewer.J2 != null ? r1.S() / photoViewer.J2.U() : 0.0f;
        if (photoViewer.Z2) {
            photoViewer.t3.h(false, S);
        }
        photoViewer.g8.setProgress(S);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Locale locale;
        String format;
        this.d = true;
        PhotoViewer photoViewer = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.r3.getLayoutParams();
        int i4 = this.e;
        int i5 = this.f;
        ImageView imageView = photoViewer.s3;
        if (i4 > i5) {
            if (imageView.getVisibility() != 0) {
                photoViewer.s3.setVisibility(0);
            }
            i3 = pm.M(48.0f);
            layoutParams.rightMargin = pm.M(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.s3.setVisibility(4);
            }
            layoutParams.rightMargin = pm.M(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        aof aofVar = photoViewer.J2;
        long j = 0;
        if (aofVar != null) {
            long U = aofVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            af8 af8Var = photoViewer.j0;
            if (af8Var != null && af8Var.y) {
                j = af8Var.getVideoDuration();
            }
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        if (j3 > 60) {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
        } else {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d", Long.valueOf(j3), Long.valueOf(j2 % 60));
        }
        int ceil = (int) Math.ceil(photoViewer.r3.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        eoa eoaVar = this.r;
        eoaVar.d();
        int i6 = this.h;
        jl4 jl4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (jl4Var.a != f) {
                eoaVar.m.i = f;
                eoaVar.h();
                this.h = ceil;
            }
        }
        jof jofVar = photoViewer.t3;
        int measuredWidth = ((getMeasuredWidth() - pm.M(16.0f)) - ceil) - i3;
        int measuredHeight = getMeasuredHeight();
        jofVar.h = measuredWidth;
        jofVar.i = measuredHeight;
        View view = jofVar.v;
        if (view != null) {
            view.invalidate();
        }
        jl4Var.a = ceil;
        this.h = ceil;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.t3.e(motionEvent.getX() - pm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            photoViewer.u3.invalidate();
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }
}
