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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vye extends FrameLayout {
    public final bqd a;
    public final FrameLayout b;
    public final je0 c;
    public final vg0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final uye h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public vye(bqd bqdVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new je0((bqd) null);
        this.a = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, hyg.c(-1.0f, -1));
        int i = fqd.U6;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(i, bqdVar);
        int i2 = fqd.c6;
        f3a X = fqd.X(u0, fqd.s(u02, fqd.u0(i2, bqdVar)), an.M(32.0f), an.M(32.0f));
        drd M = hrd.M(i);
        drd p = hrd.p(i, i2);
        frameLayout.setBackground(X);
        hrd.j(frameLayout, X, M, p, bqdVar);
        y4h.b(this, 0.02f, 1.2f);
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        frameLayout.addView(vg0Var, hyg.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        uye uyeVar = new uye(this, context);
        this.h = uyeVar;
        frameLayout.addView(uyeVar, hyg.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        hrd.s(imageView, fqd.x6, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wh((Object) this, (Object) bqdVar, (Object) runnable, (Object) runnable2, (byte) 21));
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
        uye uyeVar = this.h;
        vg0 vg0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            je0 je0Var = this.c;
            je0Var.q(user4);
            vg0Var.g(this.r, je0Var);
            textView.setText(nee.r(this.r));
            if (TextUtils.isEmpty(str)) {
                uyeVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                uyeVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            uyeVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable I = fqd.I(an.M(34.0f), -1);
            this.e = I;
            hrd.x(vg0Var, I, fqd.xi, this.a, PorterDuff.Mode.SRC_IN);
        }
        vg0Var.setImageDrawable(new jr2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(oo6.M0(2131742541, null));
        uyeVar.c(str, z);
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
