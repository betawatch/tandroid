// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class vbb extends FrameLayout {
    public final tbb a;
    public final ubb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final ogb r;
    public final yxb s;
    public pbb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public vbb(Context context, TLRPC.ChatFull chatFull, yxb yxbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new ad0((yxb) null);
        this.r = new ogb(null, false);
        this.x = chatFull;
        this.s = yxbVar;
        tbb tbbVar = new tbb(this, context, yxbVar);
        this.a = tbbVar;
        setClipChildren(false);
        boolean z = hi6.a0;
        addView(tbbVar, h3f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = ps9.i(context, 0);
        ubb ubbVar = new ubb(context);
        this.b = ubbVar;
        rv7.i(ubbVar);
        ubbVar.setTypeface(bm.o());
        ubbVar.setTextSize(16);
        ubbVar.setMaxLines(1);
        ubbVar.setTextColor(-16777216);
        ubbVar.setGravity(hi6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (hi6.a0) {
            i.addView(textView, h3f.r(-2, -2, 80));
            i.addView(ubbVar, h3f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(ubbVar, h3f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, h3f.r(-2, -2, 80));
        }
        linearLayout.addView(i, h3f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-16777216);
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(-16777216);
        textView3.setGravity(16);
        TextView textView4 = new TextView(context);
        this.f = textView4;
        textView4.setTextSize(1, 13.0f);
        textView4.setTextColor(-16777216);
        textView4.setGravity(16);
        LinearLayout i2 = ps9.i(context, 0);
        if (hi6.a0) {
            i2.addView(textView3, h3f.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, h3f.r(-2, -2, 16));
            i2.addView(textView2, h3f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, h3f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, h3f.r(-2, -2, 16));
            i2.addView(textView3, h3f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, h3f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = hi6.a0;
        addView(linearLayout, h3f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = cyb.d5;
        ezb.W(ubbVar, i3, null);
        ezb.X(textView, i3, null);
        int i4 = cyb.u6;
        ezb.X(textView2, i4, null);
        ezb.X(textView3, i4, null);
        ezb.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        ezb.x(textView3, mutate2, i4, null, mode);
        lp2 lp2Var = new lp2(null, mutate, 0, bm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        lp2Var.h = intrinsicWidth;
        lp2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(lp2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(bm.M(2.0f));
        lp2 lp2Var2 = new lp2(null, mutate2, 0, bm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        lp2Var2.h = intrinsicWidth2;
        lp2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(lp2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(bm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = cyb.u0(cyb.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (hi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public pbb getPostInfo() {
        return this.w;
    }

    public ogb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(lbb lbbVar) {
        TLRPC.User user = lbbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = lbbVar.a;
        tbb tbbVar = this.a;
        tbbVar.g(user2, ad0Var);
        tbbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(lbbVar.a.first_name);
        this.e.setText(lbbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
