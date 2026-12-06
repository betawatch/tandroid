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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z18 extends FrameLayout implements ut7 {
    public static final List x = Arrays.asList(new w18(0, 1, 20, 0), new w18(0, 2, 20, 40), new w18(1, 0, 0, 20), new w18(1, 2, 60, 40), new w18(2, 0, 40, 20), new w18(2, 1, 40, 60));
    public int a;
    public final g99 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final y18 f;
    public x18 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public z18(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: v18
            public final /* synthetic */ z18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                z18 z18Var = this.b;
                switch (b2) {
                    case 0:
                        z18Var.h.a();
                        break;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z18Var.h.b();
                        break;
                    case 3:
                        z18Var.h.t();
                        break;
                    default:
                        z18Var.h.D();
                        break;
                }
            }
        });
        addView(view, n0f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        g99 g99Var = new g99(context);
        this.b = g99Var;
        g99Var.f(R.raw.photo_text_allign, 24, 24, null);
        d99 animatedDrawable = g99Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        g99Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        g99Var.setOnClickListener(new View.OnClickListener(this) { // from class: v18
            public final /* synthetic */ z18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                z18 z18Var = this.b;
                switch (b22) {
                    case 0:
                        z18Var.h.a();
                        break;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z18Var.h.b();
                        break;
                    case 3:
                        z18Var.h.t();
                        break;
                    default:
                        z18Var.h.D();
                        break;
                }
            }
        });
        g99Var.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        addView(g99Var, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: v18
            public final /* synthetic */ z18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                z18 z18Var = this.b;
                switch (b22) {
                    case 0:
                        z18Var.h.a();
                        break;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z18Var.h.b();
                        break;
                    case 3:
                        z18Var.h.t();
                        break;
                    default:
                        z18Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(svb.f0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: v18
            public final /* synthetic */ z18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                z18 z18Var = this.b;
                switch (b22) {
                    case 0:
                        z18Var.h.a();
                        break;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z18Var.h.b();
                        break;
                    case 3:
                        z18Var.h.t();
                        break;
                    default:
                        z18Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        addView(imageView2, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        y18 y18Var = new y18(context);
        this.f = y18Var;
        y18Var.setCurrent(true);
        final byte b5 = 4;
        y18Var.setOnClickListener(new View.OnClickListener(this) { // from class: v18
            public final /* synthetic */ z18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                z18 z18Var = this.b;
                switch (b22) {
                    case 0:
                        z18Var.h.a();
                        break;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z18Var.h.b();
                        break;
                    case 3:
                        z18Var.h.t();
                        break;
                    default:
                        z18Var.h.D();
                        break;
                }
            }
        });
        addView(y18Var, n0f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            ul.N3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        y18 y18Var = this.f;
        rectF.set(ul.M(8.0f) + y18Var.getLeft(), y18Var.getTop(), ul.M(8.0f) + y18Var.getRight(), y18Var.getBottom());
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
        g99 g99Var = this.b;
        if (i2 == i) {
            d99 animatedDrawable = g99Var.getAnimatedDrawable();
            w18 w18Var = (w18) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                w18 w18Var2 = (w18) it.next();
                if (this.a == w18Var2.b) {
                    w18Var = w18Var2;
                    break;
                }
            }
            animatedDrawable.I(w18Var.d);
            animatedDrawable.L(w18Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        w18 w18Var3 = (w18) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            w18 w18Var4 = (w18) it2.next();
            if (i2 == w18Var4.a && this.a == w18Var4.b) {
                w18Var3 = w18Var4;
                break;
            }
        }
        d99 animatedDrawable2 = g99Var.getAnimatedDrawable();
        animatedDrawable2.I(w18Var3.c);
        animatedDrawable2.L(w18Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != yt7.H5 || (str = this.w) == null) {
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
            ul.N3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public o02 getEmojiButton() {
        return null;
    }

    public y18 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.H5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.H5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        y18 y18Var = this.f;
        y18Var.layout(measuredWidth - y18Var.getMeasuredWidth(), (getMeasuredHeight() - y18Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (y18Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            y18 y18Var = this.f;
            if (childAt == y18Var) {
                y18Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(x18 x18Var) {
        this.h = x18Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        y18 y18Var = this.f;
        if (y18Var != null) {
            for (i28 i28Var : i28.a()) {
                if (i28Var.a.equals(str)) {
                    y18Var.setTypeface(i28Var.b());
                    String str2 = i28Var.c;
                    if (str2 == null) {
                        str2 = fg6.N0(i28Var.b);
                    }
                    y18Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(k28 k28Var) {
    }
}
