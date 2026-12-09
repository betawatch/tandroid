// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yc7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ zc7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc7(zc7 zc7Var, Context context) {
        super(context);
        this.c = zc7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = op9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = op9.j(context, 1);
                LinearLayout j3 = op9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(bm.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, k1f.l(1.0f, -1, -2));
            }
            addView(j, k1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = nwb.G6;
            zc7 zc7Var = this.c;
            textView.setTextColor(nwb.w0(i2, zc7Var.getResourceProvider()));
            this.b[i].setTextColor(nwb.w0(nwb.z6, zc7Var.getResourceProvider()));
        }
    }
}
