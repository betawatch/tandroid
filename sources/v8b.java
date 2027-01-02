// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class v8b extends uc1 {
    private final Path U1;
    public final /* synthetic */ e9b V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8b(e9b e9bVar, Activity activity, FrameLayout frameLayout, gla glaVar, FrameLayout frameLayout2, e53 e53Var, kn0 kn0Var) {
        super(activity, frameLayout, glaVar, frameLayout2, e53Var, kn0Var);
        this.V1 = e9bVar;
        this.U1 = new Path();
    }

    @Override // kc1
    public final boolean e() {
        w31 w31Var;
        if (rd7.w1(this.b0).R3() || ((w31Var = w31.x) != null && w31Var.a == 2)) {
            return false;
        }
        int f = rd7.w1(this.b0).r4.B1.f();
        SpannableStringBuilder X2 = pm.X2(md6.G(Math.round(f / rd7.w1(this.b0).r4.A1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new to4(eve.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new a41(this, (byte) 14), indexOf, indexOf2, 33);
            }
        }
        w31 I = new d41(this.V1.p0, this.a).I(R.raw.caption_limit, md6.M0(2131752499, null), X2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override // kc1
    public final boolean g() {
        return this.V1.v0.c();
    }

    @Override // uc1
    public final int getTimelineHeight() {
        sze szeVar;
        e9b e9bVar = this.V1;
        if (e9bVar.c1 == null || (szeVar = e9bVar.d1) == null || szeVar.getVisibility() != 0) {
            return 0;
        }
        return e9bVar.d1.getTimelineHeight();
    }

    @Override // kc1
    public final void h(on0 on0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.U1.rewind();
            this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.U1);
            canvas.translate(f2, f3);
            on0Var.b(canvas, true);
            canvas.restore();
        }
    }

    @Override // kc1
    public final void i(Bitmap bitmap) {
        this.V1.n.Q(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override // kc1
    public final boolean l(float f, float f2) {
        e9b e9bVar = this.V1;
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null && j8bVar.v0 != null) {
            v8b v8bVar = e9bVar.g1;
            if (!v8bVar.s0) {
                float x = v8bVar.getX() + f;
                float y = e9bVar.g1.getY() + f2;
                float x2 = e9bVar.p0.getX() + x;
                float y2 = e9bVar.p0.getY() + y;
                float x3 = x2 - e9bVar.l0.getX();
                float y3 = y2 - e9bVar.l0.getY();
                for (int i = 0; i < e9bVar.z1.v0.getChildCount(); i++) {
                    View childAt = e9bVar.z1.v0.getChildAt(i);
                    if (childAt instanceof y34) {
                        z69 selectionBounds = ((y34) childAt).getSelectionBounds();
                        RectF rectF = pm.P;
                        float f3 = selectionBounds.a;
                        float f4 = selectionBounds.b;
                        rectF.set(f3, f4, selectionBounds.c + f3, selectionBounds.d + f4);
                        if (rectF.contains(x3, y3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // kc1
    public final void n() {
        zf8 zf8Var = this.V1.x0;
        if (zf8Var != null) {
            zf8Var.invalidate();
        }
    }

    @Override // kc1
    public final void q(boolean z) {
        boolean z2;
        s5b s5bVar;
        e9b e9bVar = this.V1;
        no8 no8Var = e9bVar.f1;
        if (!e9bVar.R1 && !z) {
            o3b S1 = rd7.w1(this.b0).S1();
            int A = e9bVar.A();
            dz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((s5bVar = e9bVar.O1) != null && s5bVar.g)) {
                z2 = true;
                no8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        no8Var.setShareEnabled(z2);
    }
}
