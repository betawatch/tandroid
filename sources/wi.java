// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wi extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public wi(Context context, cyb cybVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, l3f.o(-2, -2));
        izb.X(textView, gyb.t6, cybVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
        addView(textView, l3f.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                vi viVar = (vi) this.d;
                ti tiVar = (ti) this.c;
                this.b = true;
                Point point = bm.q;
                int i3 = point.x <= point.y ? 5 : 3;
                tiVar.setItemCount(i3);
                viVar.setItemCount(i3);
                tiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                viVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (bm.R1()) {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(bm.M(40.0f), 0, bm.M(40.0f), bm.M(128.0f));
                }
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(Activity activity, ti tiVar, vi viVar) {
        super(activity);
        this.c = tiVar;
        this.d = viVar;
        this.b = false;
    }
}
