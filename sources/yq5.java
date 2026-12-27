// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yq5 extends FrameLayout {
    public final int a;
    public final krd b;
    public ArrayList c;
    public final FrameLayout d;
    public final cee e;
    public final wde f;
    public qhe h;

    public yq5(int i, krd krdVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = krdVar;
        cee ceeVar = new cee(activity, i, 0, false, new j35((Object) this, (byte) 11), new xq5(this), new xq5(this), krdVar);
        this.e = ceeVar;
        ceeVar.setClipToPadding(false);
        wde wdeVar = (wde) ceeVar.getAdapter();
        this.f = wdeVar;
        wdeVar.r = false;
        addView(ceeVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = ord.g6;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, tzg.e(56, 56, 49));
        TextView textView = new TextView(activity);
        qsd.X(textView, i2, krdVar);
        textView.setText(qo6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, tzg.e(e38.n3, -2, 17));
        ceeVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(qhe qheVar) {
        this.h = qheVar;
    }

    public void setOnScrollListener(fp9 fp9Var) {
        this.e.l(fp9Var);
    }
}
