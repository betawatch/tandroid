// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zy7 extends FrameLayout implements fq7 {
    public static final List x = Arrays.asList(new wy7(0, 1, 20, 0), new wy7(0, 2, 20, 40), new wy7(1, 0, 0, 20), new wy7(1, 2, 60, 40), new wy7(2, 0, 40, 20), new wy7(2, 1, 40, 60));
    public int a;
    public final p39 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final yy7 f;
    public xy7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public zy7(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: vy7
            public final /* synthetic */ zy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                zy7 zy7Var = this.b;
                switch (b2) {
                    case 0:
                        zy7Var.h.a();
                        break;
                    case 1:
                        zy7Var.d((zy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        zy7Var.h.b();
                        break;
                    case 3:
                        zy7Var.h.t();
                        break;
                    default:
                        zy7Var.h.D();
                        break;
                }
            }
        });
        addView(view, f2i.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        p39 p39Var = new p39(context);
        this.b = p39Var;
        p39Var.f(R.raw.photo_text_allign, 24, 24, null);
        n39 animatedDrawable = p39Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        p39Var.setOnClickListener(new View.OnClickListener(this) { // from class: vy7
            public final /* synthetic */ zy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                zy7 zy7Var = this.b;
                switch (b22) {
                    case 0:
                        zy7Var.h.a();
                        break;
                    case 1:
                        zy7Var.d((zy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        zy7Var.h.b();
                        break;
                    case 3:
                        zy7Var.h.t();
                        break;
                    default:
                        zy7Var.h.D();
                        break;
                }
            }
        });
        p39Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        addView(p39Var, f2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: vy7
            public final /* synthetic */ zy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                zy7 zy7Var = this.b;
                switch (b22) {
                    case 0:
                        zy7Var.h.a();
                        break;
                    case 1:
                        zy7Var.d((zy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        zy7Var.h.b();
                        break;
                    case 3:
                        zy7Var.h.t();
                        break;
                    default:
                        zy7Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, f2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(eve.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: vy7
            public final /* synthetic */ zy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                zy7 zy7Var = this.b;
                switch (b22) {
                    case 0:
                        zy7Var.h.a();
                        break;
                    case 1:
                        zy7Var.d((zy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        zy7Var.h.b();
                        break;
                    case 3:
                        zy7Var.h.t();
                        break;
                    default:
                        zy7Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        addView(imageView2, f2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        yy7 yy7Var = new yy7(context);
        this.f = yy7Var;
        yy7Var.setCurrent(true);
        final byte b5 = 4;
        yy7Var.setOnClickListener(new View.OnClickListener(this) { // from class: vy7
            public final /* synthetic */ zy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                zy7 zy7Var = this.b;
                switch (b22) {
                    case 0:
                        zy7Var.h.a();
                        break;
                    case 1:
                        zy7Var.d((zy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        zy7Var.h.b();
                        break;
                    case 3:
                        zy7Var.h.t();
                        break;
                    default:
                        zy7Var.h.D();
                        break;
                }
            }
        });
        addView(yy7Var, f2i.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            pm.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        yy7 yy7Var = this.f;
        rectF.set(pm.M(8.0f) + yy7Var.getLeft(), yy7Var.getTop(), pm.M(8.0f) + yy7Var.getRight(), yy7Var.getBottom());
    }

    public final void c(View view) {
        if (view.getVisibility() != 8) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i = this.r + layoutParams.leftMargin;
            this.r = i;
            view.layout(i, (getMeasuredHeight() - layoutParams.height) / 2, this.r + layoutParams.width, (getMeasuredHeight() + layoutParams.height) / 2);
            this.r = layoutParams.width + layoutParams.rightMargin + this.r;
        }
    }

    public final void d(int i, boolean z) {
        int i2 = this.a;
        this.a = i;
        List list = x;
        p39 p39Var = this.b;
        if (i2 == i) {
            n39 animatedDrawable = p39Var.getAnimatedDrawable();
            wy7 wy7Var = (wy7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                wy7 wy7Var2 = (wy7) it.next();
                if (this.a == wy7Var2.b) {
                    wy7Var = wy7Var2;
                    break;
                }
            }
            animatedDrawable.I(wy7Var.d);
            animatedDrawable.L(wy7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        wy7 wy7Var3 = (wy7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            wy7 wy7Var4 = (wy7) it2.next();
            if (i2 == wy7Var4.a && this.a == wy7Var4.b) {
                wy7Var3 = wy7Var4;
                break;
            }
        }
        n39 animatedDrawable2 = p39Var.getAnimatedDrawable();
        animatedDrawable2.I(wy7Var3.c);
        animatedDrawable2.L(wy7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != jq7.L5 || (str = this.w) == null) {
            return;
        }
        setTypeface(str);
        this.w = null;
    }

    public final void e(int i, boolean z) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        int i2 = i != 1 ? i != 2 ? i != 3 ? R.drawable.msg_photo_text_framed : R.drawable.msg_photo_text_regular : R.drawable.msg_photo_text_framed3 : R.drawable.msg_photo_text_framed2;
        ImageView imageView = this.c;
        if (z) {
            pm.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public wy1 getEmojiButton() {
        return null;
    }

    public yy7 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        yy7 yy7Var = this.f;
        yy7Var.layout(measuredWidth - yy7Var.getMeasuredWidth(), (getMeasuredHeight() - yy7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (yy7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            yy7 yy7Var = this.f;
            if (childAt == yy7Var) {
                yy7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            } else {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                paddingLeft -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setAlignment(int i) {
        d(i, false);
    }

    public void setDelegate(xy7 xy7Var) {
        this.h = xy7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        yy7 yy7Var = this.f;
        if (yy7Var != null) {
            for (iz7 iz7Var : iz7.a()) {
                if (iz7Var.a.equals(str)) {
                    yy7Var.setTypeface(iz7Var.b());
                    String str2 = iz7Var.c;
                    if (str2 == null) {
                        str2 = md6.N0(iz7Var.b);
                    }
                    yy7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(kz7 kz7Var) {
    }
}
