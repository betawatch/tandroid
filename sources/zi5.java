// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zi5 extends FrameLayout {
    public final int a;
    public final hvb b;
    public ArrayList c;
    public final FrameLayout d;
    public final fhc e;
    public final ahc f;
    public fkc h;

    public zi5(int i, hvb hvbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = hvbVar;
        fhc fhcVar = new fhc(activity, i, 0, false, new ix4((Object) this, (byte) 11), new yi5(this), new yi5(this), hvbVar);
        this.e = fhcVar;
        fhcVar.setClipToPadding(false);
        ahc ahcVar = (ahc) fhcVar.getAdapter();
        this.f = ahcVar;
        ahcVar.r = false;
        addView(fhcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = lvb.m6;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, j0f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        jwb.X(textView, i2, hvbVar);
        textView.setText(ag6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, j0f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, j0f.e(rt7.n3, -2, 17));
        fhcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(fkc fkcVar) {
        this.h = fkcVar;
    }

    public void setOnScrollListener(ke9 ke9Var) {
        this.e.j(ke9Var);
    }
}
