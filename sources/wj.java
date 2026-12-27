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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public wj(Context context, krd krdVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, tzg.o(-2, -2));
        qsd.X(textView, ord.t6, krdVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(an.M(40.0f), 0, an.M(40.0f), an.M(128.0f));
        addView(textView, tzg.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                vj vjVar = (vj) this.d;
                tj tjVar = (tj) this.c;
                this.b = true;
                Point point = an.q;
                int i3 = point.x <= point.y ? 5 : 3;
                tjVar.setItemCount(i3);
                vjVar.setItemCount(i3);
                tjVar.getLayoutParams().height = an.M(42.0f) * i3;
                vjVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (an.S1()) {
                    ((TextView) this.c).setPadding(an.M(40.0f), 0, an.M(40.0f), an.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(an.M(40.0f), 0, an.M(40.0f), an.M(128.0f));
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
    public wj(Activity activity, tj tjVar, vj vjVar) {
        super(activity);
        this.c = tjVar;
        this.d = vjVar;
        this.b = false;
    }
}
