// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y49 extends FrameLayout implements xue {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final vf0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public a69 x;

    public y49(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = pm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, f2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions_filled).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, f2i.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        addView(vf0Var, f2i.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(eve.v0(null, eve.h8, false));
        textView.setTypeface(pm.o());
        addView(textView, f2i.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, aqc aqcVar) {
        int i2 = aqcVar.count;
        this.w = i2;
        this.h.setText(md6.S(null, i2));
        a69 e = a69.e(aqcVar.reaction);
        this.x = e;
        String str = e.f;
        ImageView imageView = this.f;
        vf0 vf0Var = this.e;
        if (str == null) {
            vf0Var.setAnimatedEmojiDrawable(new en(0, i, this.x.g));
            vf0Var.setVisibility(0);
            imageView.setVisibility(8);
            return;
        }
        ArrayList arrayList = ut6.e0(i).h;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            tfb tfbVar = (tfb) obj;
            if (tfbVar.reaction.equals(this.x.f)) {
                vf0Var.n(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", "webp", iuh.e(tfbVar.static_icon, eve.U6, 1.0f, null), tfbVar);
                vf0Var.setVisibility(0);
                imageView.setVisibility(8);
                return;
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.nk));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.a);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (this.r > 0.5d) {
            accessibilityNodeInfo.setSelected(true);
        }
        a69 a69Var = this.x;
        int i = this.w;
        if (a69Var != null) {
            accessibilityNodeInfo.setText(md6.G(i, "AccDescrNumberOfPeopleReactions", a69Var));
        } else {
            accessibilityNodeInfo.setText(md6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(md6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = eve.lk;
        int v0 = eve.v0(null, i, false);
        int p = im2.p(eve.v0(null, i, false), 16);
        int i2 = eve.ok;
        int f2 = im2.f(f, eve.v0(null, eve.nk, false), eve.v0(null, i2, false));
        this.a.setColor(im2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        float f3 = this.d;
        View view = this.n;
        if (f == 1.0f) {
            int i3 = (int) f3;
            int p2 = im2.p(eve.v0(null, i2, false), 76);
            fwe.R(view, eve.h0(i3, i3, i3, i3, 0, p2, p2), null, fwe.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i4 = (int) f3;
            int p3 = im2.p(v0, 76);
            fwe.R(view, eve.h0(i4, i4, i4, i4, 0, p3, p3), null, fwe.g(i, 76), null);
        }
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        TextView textView;
        Drawable drawable;
        Paint paint = this.a;
        if (paint == null || (textView = this.h) == null || (drawable = this.s) == null) {
            return;
        }
        try {
            int v0 = eve.v0(null, eve.lk, false);
            int p = im2.p(v0, 16);
            int f = im2.f(this.r, eve.v0(null, eve.nk, false), eve.v0(null, eve.ok, false));
            paint.setColor(im2.f(this.r, p, v0));
            if (textView.getCurrentTextColor() != f) {
                textView.setTextColor(f);
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
