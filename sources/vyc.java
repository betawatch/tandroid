// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vyc extends FrameLayout {
    public final ysb a;
    public final FrameLayout b;
    public final bc0 c;
    public final ne0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final uyc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public vyc(ysb ysbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new bc0((ysb) null);
        this.a = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, uxe.c(-1.0f, -1));
        int i = ctb.a7;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(i, ysbVar);
        int i2 = ctb.i6;
        rf0 Z = ctb.Z(v0, ctb.v(v02, ctb.v0(i2, ysbVar)), gl.M(32.0f), gl.M(32.0f));
        wtb M = aub.M(i);
        wtb p = aub.p(i, i2);
        frameLayout.setBackground(Z);
        aub.j(frameLayout, Z, M, p, ysbVar);
        f4f.b(this, 0.02f, 1.2f);
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        frameLayout.addView(ne0Var, uxe.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        aub.X(textView, ctb.G6, ysbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, uxe.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        uyc uycVar = new uyc(this, context);
        this.h = uycVar;
        frameLayout.addView(uycVar, uxe.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        aub.s(imageView, ctb.D6, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, uxe.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new bg((Object) this, (Object) ysbVar, (Object) runnable, (Object) runnable2, (byte) 20));
    }

    public final void a(String str, TLRPC.User user) {
        TLRPC.User user2 = this.r;
        boolean z = (user2 == null ? 0L : user2.id) != (user != null ? user.id : 0L);
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        uyc uycVar = this.h;
        ne0 ne0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            bc0 bc0Var = this.c;
            bc0Var.q(user4);
            ne0Var.g(this.r, bc0Var);
            textView.setText(ogc.r(this.r));
            if (TextUtils.isEmpty(str)) {
                uycVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                uycVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            uycVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable K = ctb.K(gl.M(34.0f), -1);
            this.e = K;
            aub.x(ne0Var, K, ctb.Fi, this.a, PorterDuff.Mode.SRC_IN);
        }
        ne0Var.setImageDrawable(new co2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(ve6.M0(2131742741, null));
        uycVar.c(str, z);
        imageView.setVisibility(8);
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float measuredHeight = getMeasuredHeight();
        FrameLayout frameLayout = this.b;
        int round = Math.round((measuredHeight - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int ceil = ((int) Math.ceil(r5.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
