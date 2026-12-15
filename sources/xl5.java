// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xl5 extends FrameLayout {
    public final gc4 a;
    public final ul5 b;
    public final TextView c;
    public final id6 d;
    public final cyb e;
    public final fd6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public xl5(Context context, cyb cybVar) {
        super(context);
        this.e = cybVar;
        LinearLayout i = ss9.i(context, 1);
        gc4 gc4Var = new gc4(context, 1, 0, (byte) 1);
        this.a = gc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = gyb.vk;
        canvas.drawColor(hp2.f(0.5f, gyb.u0(i2, cybVar), gyb.u0(gyb.b5, cybVar)));
        gc4Var.setBackgroundBitmap(createBitmap);
        zw4 zw4Var = gc4Var.b;
        zw4Var.z = i2;
        zw4Var.A = gyb.uk;
        zw4Var.b();
        i.addView(gc4Var, l3f.r(uv7.p2, uv7.p2, 1));
        ul5 ul5Var = new ul5(this, context);
        this.b = ul5Var;
        this.h = new Paint[20];
        a(0.0f);
        b5b b5bVar = ul5Var.a;
        b5bVar.q = false;
        b5bVar.J = false;
        b5bVar.K = true;
        b5bVar.H = true;
        b5bVar.l = new d32(this, (byte) 3);
        b5bVar.c();
        gc4Var.setStarParticlesView(ul5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        ft8.w(textView, 1, 22.0f);
        int i3 = gyb.A6;
        izb.X(textView, i3, cybVar);
        textView.setGravity(1);
        i.addView(textView, l3f.t(-2, -2, 1, 24, -8, 24, 0));
        fd6 fd6Var = new fd6(this);
        this.f = fd6Var;
        id6 id6Var = new id6(context, fd6Var, cybVar);
        this.d = id6Var;
        id6Var.setTextSize(1, 15.0f);
        id6Var.setGravity(17);
        izb.X(id6Var, i3, cybVar);
        id6Var.setMovementMethod(LinkMovementMethod.getInstance());
        izb.G(id6Var, gyb.D6, cybVar);
        id6Var.setImportantForAccessibility(2);
        i.addView(id6Var, l3f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(ul5Var, l3f.e(-1, uv7.J3, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = gyb.uk;
        cyb cybVar = this.e;
        int u0 = gyb.u0(i, cybVar);
        int u02 = gyb.u0(gyb.vk, cybVar);
        int f2 = hp2.f(f, u0, -371690);
        int f3 = hp2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(hp2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        fd6 fd6Var = this.f;
        if (fd6Var != null) {
            canvas.save();
            id6 id6Var = this.d;
            canvas.translate(id6Var.getLeft(), id6Var.getTop());
            if (fd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gc4 gc4Var = this.a;
        ul5 ul5Var = this.b;
        ul5Var.setTranslationY(((gc4Var.getMeasuredHeight() / 2.0f) + gc4Var.getTop()) - (ul5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new vl5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = gyb.U6;
        cyb cybVar = this.e;
        izb.h(i, cybVar, this);
        this.c.setText(ki6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        String a0 = ki6.a0(null, null, bf2.V(chat) ? 2131753497 : 2131753492, new Object[0]);
        id6 id6Var = this.d;
        id6Var.setText(a0);
        izb.X(id6Var, gyb.l5, cybVar);
    }

    public void setPaused(boolean z) {
        this.a.setPaused(z);
        this.b.setPaused(z);
    }

    public void setStars(final boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gc4 gc4Var = this.a;
        final float f = gc4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        bm.r(gc4Var.f0);
        gc4Var.a();
        gc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sl5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                xl5 xl5Var = xl5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                xl5Var.a.b.l = bm.U1(f3, f4, floatValue);
                zw4 zw4Var = xl5Var.a.b;
                zw4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + zw4Var.f;
                xl5Var.a.b.b();
                xl5Var.a(xl5Var.a.b.l);
            }
        });
        this.n.addListener(new wl5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(f73.h);
        this.n.start();
    }
}
