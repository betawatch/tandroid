// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wka extends FrameLayout {
    public final LinearLayout a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final RectF e;
    public float f;
    public float h;
    public final RectF n;
    public float r;
    public boolean s;
    public final kr9 w;
    public ValueAnimator x;
    public final /* synthetic */ ela y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wka(ela elaVar, Context context) {
        super(context);
        this.y = elaVar;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = fqd.c6;
        ta3 ta3Var = elaVar.s;
        paint.setColor(fqd.u0(i, ta3Var));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 0;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(oo6.M0(2131754239, null));
        int i2 = fqd.d5;
        hrd.X(textView, i2, ta3Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(oo6.M0(2131751703, null));
        hrd.X(textView2, i2, ta3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        linearLayout.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        linearLayout.addView(textView, hyg.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, hyg.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        ShapeDrawable Z = fqd.Z(an.M(26.0f), fqd.u0(i, ta3Var));
        drd M = hrd.M(i);
        linearLayout2.setBackground(Z);
        hrd.j(linearLayout2, Z, M, null, ta3Var);
        linearLayout2.setOrientation(0);
        kr9 kr9Var = new kr9(getContext());
        this.w = kr9Var;
        kr9Var.r = true;
        kr9Var.a(R.drawable.menu_views_reactions3, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(kr9Var);
        imageView.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        linearLayout2.addView(imageView, hyg.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.arrow_more);
        linearLayout2.addView(imageView2, hyg.o(16, 26));
        addView(linearLayout, hyg.c(-2.0f, -2));
        addView(linearLayout2, hyg.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: tka
            public final /* synthetic */ wka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                wka wkaVar = this.b;
                switch (b3) {
                    case 0:
                        ela elaVar2 = wkaVar.y;
                        ska skaVar = elaVar2.S;
                        if (skaVar.b) {
                            skaVar.b = false;
                            elaVar2.g(true);
                            elaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        ela elaVar3 = wkaVar.y;
                        ska skaVar2 = elaVar3.S;
                        if (!skaVar2.b) {
                            skaVar2.b = true;
                            elaVar3.g(true);
                            elaVar3.e();
                            break;
                        }
                        break;
                    default:
                        ela elaVar4 = wkaVar.y;
                        vka vkaVar = new vka(wkaVar, wkaVar.getContext(), elaVar4.s);
                        elaVar4.f = vkaVar;
                        LinearLayout linearLayout3 = wkaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - an.M(8.0f);
                        vkaVar.a = true;
                        ((o8) vkaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: tka
            public final /* synthetic */ wka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wka wkaVar = this.b;
                switch (b3) {
                    case 0:
                        ela elaVar2 = wkaVar.y;
                        ska skaVar = elaVar2.S;
                        if (skaVar.b) {
                            skaVar.b = false;
                            elaVar2.g(true);
                            elaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        ela elaVar3 = wkaVar.y;
                        ska skaVar2 = elaVar3.S;
                        if (!skaVar2.b) {
                            skaVar2.b = true;
                            elaVar3.g(true);
                            elaVar3.e();
                            break;
                        }
                        break;
                    default:
                        ela elaVar4 = wkaVar.y;
                        vka vkaVar = new vka(wkaVar, wkaVar.getContext(), elaVar4.s);
                        elaVar4.f = vkaVar;
                        LinearLayout linearLayout3 = wkaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - an.M(8.0f);
                        vkaVar.a = true;
                        ((o8) vkaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: tka
            public final /* synthetic */ wka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wka wkaVar = this.b;
                switch (b32) {
                    case 0:
                        ela elaVar2 = wkaVar.y;
                        ska skaVar = elaVar2.S;
                        if (skaVar.b) {
                            skaVar.b = false;
                            elaVar2.g(true);
                            elaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        ela elaVar3 = wkaVar.y;
                        ska skaVar2 = elaVar3.S;
                        if (!skaVar2.b) {
                            skaVar2.b = true;
                            elaVar3.g(true);
                            elaVar3.e();
                            break;
                        }
                        break;
                    default:
                        ela elaVar4 = wkaVar.y;
                        vka vkaVar = new vka(wkaVar, wkaVar.getContext(), elaVar4.s);
                        elaVar4.f = vkaVar;
                        LinearLayout linearLayout3 = wkaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - an.M(8.0f);
                        vkaVar.a = true;
                        ((o8) vkaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.a0) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (z) {
                rect = an.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            } else {
                rect = an.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = an.V1(this.f, f2, f3);
                f = an.V1(this.h, f, this.r);
                an.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
