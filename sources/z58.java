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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z58 extends FrameLayout implements ax7 {
    public static final List x = Arrays.asList(new w58(0, 1, 20, 0), new w58(0, 2, 20, 40), new w58(1, 0, 0, 20), new w58(1, 2, 60, 40), new w58(2, 0, 40, 20), new w58(2, 1, 40, 60));
    public int a;
    public final lc9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final y58 f;
    public x58 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public z58(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: v58
            public final /* synthetic */ z58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                z58 z58Var = this.b;
                switch (b2) {
                    case 0:
                        z58Var.h.a();
                        break;
                    case 1:
                        z58Var.d((z58Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z58Var.h.b();
                        break;
                    case 3:
                        z58Var.h.t();
                        break;
                    default:
                        z58Var.h.D();
                        break;
                }
            }
        });
        addView(view, euh.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        lc9 lc9Var = new lc9(context);
        this.b = lc9Var;
        lc9Var.f(R.raw.photo_text_allign, 24, 24, null);
        ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lc9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        lc9Var.setOnClickListener(new View.OnClickListener(this) { // from class: v58
            public final /* synthetic */ z58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                z58 z58Var = this.b;
                switch (b22) {
                    case 0:
                        z58Var.h.a();
                        break;
                    case 1:
                        z58Var.d((z58Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z58Var.h.b();
                        break;
                    case 3:
                        z58Var.h.t();
                        break;
                    default:
                        z58Var.h.D();
                        break;
                }
            }
        });
        lc9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView(lc9Var, euh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: v58
            public final /* synthetic */ z58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                z58 z58Var = this.b;
                switch (b22) {
                    case 0:
                        z58Var.h.a();
                        break;
                    case 1:
                        z58Var.d((z58Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z58Var.h.b();
                        break;
                    case 3:
                        z58Var.h.t();
                        break;
                    default:
                        z58Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, euh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(yle.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: v58
            public final /* synthetic */ z58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                z58 z58Var = this.b;
                switch (b22) {
                    case 0:
                        z58Var.h.a();
                        break;
                    case 1:
                        z58Var.d((z58Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z58Var.h.b();
                        break;
                    case 3:
                        z58Var.h.t();
                        break;
                    default:
                        z58Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView(imageView2, euh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        y58 y58Var = new y58(context);
        this.f = y58Var;
        y58Var.setCurrent(true);
        final byte b5 = 4;
        y58Var.setOnClickListener(new View.OnClickListener(this) { // from class: v58
            public final /* synthetic */ z58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                z58 z58Var = this.b;
                switch (b22) {
                    case 0:
                        z58Var.h.a();
                        break;
                    case 1:
                        z58Var.d((z58Var.a + 1) % 3, true);
                        break;
                    case 2:
                        z58Var.h.b();
                        break;
                    case 3:
                        z58Var.h.t();
                        break;
                    default:
                        z58Var.h.D();
                        break;
                }
            }
        });
        addView(y58Var, euh.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            nm.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        y58 y58Var = this.f;
        rectF.set(nm.M(8.0f) + y58Var.getLeft(), y58Var.getTop(), nm.M(8.0f) + y58Var.getRight(), y58Var.getBottom());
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
        lc9 lc9Var = this.b;
        if (i2 == i) {
            ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
            w58 w58Var = (w58) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                w58 w58Var2 = (w58) it.next();
                if (this.a == w58Var2.b) {
                    w58Var = w58Var2;
                    break;
                }
            }
            animatedDrawable.I(w58Var.d);
            animatedDrawable.L(w58Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        w58 w58Var3 = (w58) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            w58 w58Var4 = (w58) it2.next();
            if (i2 == w58Var4.a && this.a == w58Var4.b) {
                w58Var3 = w58Var4;
                break;
            }
        }
        ic9 animatedDrawable2 = lc9Var.getAnimatedDrawable();
        animatedDrawable2.I(w58Var3.c);
        animatedDrawable2.L(w58Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != ex7.L5 || (str = this.w) == null) {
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
            nm.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public n02 getEmojiButton() {
        return null;
    }

    public y58 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        y58 y58Var = this.f;
        y58Var.layout(measuredWidth - y58Var.getMeasuredWidth(), (getMeasuredHeight() - y58Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (y58Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            y58 y58Var = this.f;
            if (childAt == y58Var) {
                y58Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(x58 x58Var) {
        this.h = x58Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        y58 y58Var = this.f;
        if (y58Var != null) {
            for (i68 i68Var : i68.a()) {
                if (i68Var.a.equals(str)) {
                    y58Var.setTypeface(i68Var.b());
                    String str2 = i68Var.c;
                    if (str2 == null) {
                        str2 = fj6.N0(i68Var.b);
                    }
                    y58Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(k68 k68Var) {
    }
}
