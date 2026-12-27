// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wq5 extends FrameLayout {
    public final int a;
    public final bqd b;
    public ArrayList c;
    public final FrameLayout d;
    public final qce e;
    public final kce f;
    public ege h;

    public wq5(int i, bqd bqdVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = bqdVar;
        qce qceVar = new qce(activity, i, 0, false, new i35((Object) this, (byte) 11), new vq5(this), new vq5(this), bqdVar);
        this.e = qceVar;
        qceVar.setClipToPadding(false);
        kce kceVar = (kce) qceVar.getAdapter();
        this.f = kceVar;
        kceVar.r = false;
        addView(qceVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = fqd.g6;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, hyg.e(56, 56, 49));
        TextView textView = new TextView(activity);
        hrd.X(textView, i2, bqdVar);
        textView.setText(oo6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, hyg.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, hyg.e(q28.n3, -2, 17));
        qceVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(ege egeVar) {
        this.h = egeVar;
    }

    public void setOnScrollListener(go9 go9Var) {
        this.e.l(go9Var);
    }
}
