// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vbb extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vbb(Context context, wue wueVar, hyf hyfVar, hyf hyfVar2) {
        super(context);
        this.b = wueVar;
        this.f = hyfVar2;
        setOrientation(1);
        setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = ave.X5;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        Drawable X = ave.X(u0, ave.s(u02, ave.u0(i2, wueVar)), 20, 20);
        xve M = bwe.M(i);
        xve p = bwe.p(i, i2);
        frameLayout.setBackground(X);
        bwe.j(frameLayout, X, M, p, wueVar);
        addView(frameLayout, g2i.o(-1, 72));
        frameLayout.addView(vei.g(context, 44), g2i.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, wueVar);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        bwe.s(imageView, ave.t6, wueVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        aa6 aa6Var = new aa6(context, wueVar);
        this.e = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.xi, wueVar);
        addView(aa6Var, g2i.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new p4f(hyfVar, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(avd avdVar, long j, boolean z) {
        int i;
        aa6 aa6Var = (aa6) this.e;
        wue wueVar = (wue) this.b;
        TextView textView = (TextView) this.d;
        String b = vei.b(avdVar.apr);
        long j2 = avdVar.staked;
        boolean z2 = j2 > 0;
        TextView textView2 = (TextView) this.c;
        CharSequence charSequence = null;
        if (z2) {
            textView2.setText(rf6.V(null, null, 2131742343, c.z(vei.d(j2))));
            if (!z) {
                bwe.X(textView, ave.dk, wueVar);
                i = 0;
                textView.setText(rf6.V(null, null, 2131742383, b, vei.c(vei.l(avdVar.apr, avdVar.staked))));
                if (!avdVar.halted) {
                    charSequence = rf6.M0(2131742368, null);
                } else if (z2) {
                    if (avdVar.deposits_closed) {
                        charSequence = rf6.M0(2131742379, null);
                    } else if (!z) {
                        long max = Math.max(0L, j - 1060000000);
                        if (max >= 1000000000) {
                            charSequence = pm.L2(pm.S2(rf6.M0(2131742369, null), ave.xi, i, (hyf) this.f, wueVar), vei.c(vei.l(avdVar.apr, max)), "%1$s");
                        }
                    }
                }
                aa6Var.setText(charSequence);
                aa6Var.setVisibility(charSequence == null ? i : 8);
            }
            qp8.y(textView, ave.t6, wueVar, null, 2131742336);
        } else {
            textView2.setText(rf6.a0(null, null, 2131742382, b));
            qp8.y(textView, ave.t6, wueVar, null, 2131742381);
        }
        i = 0;
        if (!avdVar.halted) {
        }
        aa6Var.setText(charSequence);
        aa6Var.setVisibility(charSequence == null ? i : 8);
    }

    public final void b(RectF rectF, int i) {
        wbb wbbVar = (wbb) this.f;
        FrameLayout frameLayout = i <= -1 ? wbbVar.b : i >= 1 ? wbbVar.f : wbbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                wbb wbbVar = (wbb) this.f;
                int floor = (int) Math.floor(wbbVar.r);
                RectF rectF = (RectF) this.b;
                b(rectF, floor);
                int ceil = (int) Math.ceil(wbbVar.r);
                RectF rectF2 = (RectF) this.c;
                b(rectF2, ceil);
                float f = wbbVar.r;
                float floor2 = f - ((float) Math.floor(f));
                RectF rectF3 = (RectF) this.d;
                pm.Z1(floor2, rectF, rectF2, rectF3);
                Paint paint = (Paint) this.e;
                paint.setColor(ave.q1(0.15f, en2.f(wbbVar.n, -1, -16777216)));
                canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vbb(wbb wbbVar, Activity activity) {
        super(activity);
        this.f = wbbVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
