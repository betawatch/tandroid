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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class z6b extends FrameLayout {
    public final x6b a;
    public final y6b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final bc0 n;
    public final sbb r;
    public final atb s;
    public t6b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public z6b(Context context, TLRPC.ChatFull chatFull, atb atbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new bc0((atb) null);
        this.r = new sbb(null, false);
        this.x = chatFull;
        this.s = atbVar;
        x6b x6bVar = new x6b(this, context, atbVar);
        this.a = x6bVar;
        setClipChildren(false);
        boolean z = ue6.a0;
        addView(x6bVar, vxe.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = nm9.i(context, 0);
        y6b y6bVar = new y6b(context);
        this.b = y6bVar;
        or7.i(y6bVar);
        y6bVar.setTypeface(gl.o());
        y6bVar.setTextSize(16);
        y6bVar.setMaxLines(1);
        y6bVar.setTextColor(-16777216);
        y6bVar.setGravity(ue6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (ue6.a0) {
            i.addView(textView, vxe.r(-2, -2, 80));
            i.addView(y6bVar, vxe.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(y6bVar, vxe.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, vxe.r(-2, -2, 80));
        }
        linearLayout.addView(i, vxe.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = nm9.i(context, 0);
        if (ue6.a0) {
            i2.addView(textView3, vxe.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, vxe.r(-2, -2, 16));
            i2.addView(textView2, vxe.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, vxe.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, vxe.r(-2, -2, 16));
            i2.addView(textView3, vxe.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, vxe.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ue6.a0;
        addView(linearLayout, vxe.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = etb.j5;
        cub.W(y6bVar, i3, null);
        cub.X(textView, i3, null);
        int i4 = etb.A6;
        cub.X(textView2, i4, null);
        cub.X(textView3, i4, null);
        cub.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        cub.x(textView3, mutate2, i4, null, mode);
        co2 co2Var = new co2(null, mutate, 0, gl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        co2Var.h = intrinsicWidth;
        co2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(co2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(gl.M(2.0f));
        co2 co2Var2 = new co2(null, mutate2, 0, gl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        co2Var2.h = intrinsicWidth2;
        co2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(co2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(gl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = etb.v0(etb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (ue6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public ne0 getImageView() {
        return this.a;
    }

    public t6b getPostInfo() {
        return this.w;
    }

    public sbb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(p6b p6bVar) {
        TLRPC.User user = p6bVar.a;
        bc0 bc0Var = this.n;
        bc0Var.q(user);
        TLRPC.User user2 = p6bVar.a;
        x6b x6bVar = this.a;
        x6bVar.g(user2, bc0Var);
        x6bVar.setRoundRadius(gl.M(46.0f) >> 1);
        this.b.k(p6bVar.a.first_name);
        this.e.setText(p6bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
