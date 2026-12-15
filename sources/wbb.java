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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class wbb extends FrameLayout {
    public final ubb a;
    public final vbb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final pgb r;
    public final ayb s;
    public qbb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public wbb(Context context, TLRPC.ChatFull chatFull, ayb aybVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new ad0((ayb) null);
        this.r = new pgb(null, false);
        this.x = chatFull;
        this.s = aybVar;
        ubb ubbVar = new ubb(this, context, aybVar);
        this.a = ubbVar;
        setClipChildren(false);
        boolean z = ii6.a0;
        addView(ubbVar, j3f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = qs9.i(context, 0);
        vbb vbbVar = new vbb(context);
        this.b = vbbVar;
        sv7.i(vbbVar);
        vbbVar.setTypeface(bm.o());
        vbbVar.setTextSize(16);
        vbbVar.setMaxLines(1);
        vbbVar.setTextColor(-16777216);
        vbbVar.setGravity(ii6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (ii6.a0) {
            i.addView(textView, j3f.r(-2, -2, 80));
            i.addView(vbbVar, j3f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(vbbVar, j3f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, j3f.r(-2, -2, 80));
        }
        linearLayout.addView(i, j3f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = qs9.i(context, 0);
        if (ii6.a0) {
            i2.addView(textView3, j3f.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, j3f.r(-2, -2, 16));
            i2.addView(textView2, j3f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, j3f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, j3f.r(-2, -2, 16));
            i2.addView(textView3, j3f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, j3f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ii6.a0;
        addView(linearLayout, j3f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = eyb.d5;
        gzb.W(vbbVar, i3, null);
        gzb.X(textView, i3, null);
        int i4 = eyb.u6;
        gzb.X(textView2, i4, null);
        gzb.X(textView3, i4, null);
        gzb.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        gzb.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        gzb.x(textView3, mutate2, i4, null, mode);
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
            int u0 = eyb.u0(eyb.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (ii6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public qbb getPostInfo() {
        return this.w;
    }

    public pgb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(mbb mbbVar) {
        TLRPC.User user = mbbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = mbbVar.a;
        ubb ubbVar = this.a;
        ubbVar.g(user2, ad0Var);
        ubbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(mbbVar.a.first_name);
        this.e.setText(mbbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
