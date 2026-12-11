// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zg2 extends FrameLayout implements bwb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ewb d;
    public int e;

    public zg2(Context context, ewb ewbVar) {
        super(context);
        this.d = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = jwb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.x(frameLayout, background, i, ewbVar, mode);
        addView(frameLayout, b1f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(jwb.vf), mode));
        imageView.setPadding(0, am.M(2.0f), 0, 0);
        frameLayout.addView(imageView, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, am.M(1.0f));
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, jwb.i1(ewbVar) ? jwb.Fa : jwb.wf, ewbVar);
        textView.setTypeface(am.o());
        addView(textView, b1f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (jwb.i1(ewbVar)) {
            int i2 = jwb.Ea;
            hxb.B(frameLayout, jwb.b0(0, a(i2)), hxb.M(i2), ewbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        ewb ewbVar = this.d;
        Integer valueOf = ewbVar != null ? Integer.valueOf(ewbVar.j(i)) : null;
        return valueOf != null ? valueOf.intValue() : jwb.x0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            int a = a(jwb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
