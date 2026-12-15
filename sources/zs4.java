// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zs4 extends FrameLayout implements zxb {
    public final cyb a;
    public final ImageView b;
    public final TextView c;
    public int d;
    public boolean e;

    public zs4(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_arrow_back);
        addView(imageView, l3f.d(48, 48.0f, 8388627, 6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ki6.M0(2131751125, null));
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, l3f.d(-2, -2.0f, 8388627, 50.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    public final int a(float f) {
        return hp2.o(gyb.u0(gyb.Fl, this.a), (int) (f * 255.0f));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Fl));
    }

    public void setOnBackClickListener(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // zxb
    public final void updateColors() {
        this.c.setTextColor(a(0.6f));
        int a = a(1.0f);
        if (this.e && a == this.d) {
            return;
        }
        this.e = true;
        this.d = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a(0.6f), PorterDuff.Mode.MULTIPLY);
        ImageView imageView = this.b;
        imageView.setColorFilter(porterDuffColorFilter);
        if (imageView.getBackground() != null) {
            gyb.F1(imageView.getBackground(), a(0.1f), true);
        } else {
            imageView.setBackground(gyb.c0(a(0.1f), 1, -1));
        }
    }
}
