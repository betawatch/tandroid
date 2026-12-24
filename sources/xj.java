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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public xj(Context context, h8c h8cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, mgf.o(-2, -2));
        n9c.X(textView, l8c.t6, h8cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
        addView(textView, mgf.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                wj wjVar = (wj) this.d;
                uj ujVar = (uj) this.c;
                this.b = true;
                Point point = cn.q;
                int i3 = point.x <= point.y ? 5 : 3;
                ujVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                ujVar.getLayoutParams().height = cn.M(42.0f) * i3;
                wjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (cn.S1()) {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(cn.M(40.0f), 0, cn.M(40.0f), cn.M(128.0f));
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
    public xj(Activity activity, uj ujVar, wj wjVar) {
        super(activity);
        this.c = ujVar;
        this.d = wjVar;
        this.b = false;
    }
}
