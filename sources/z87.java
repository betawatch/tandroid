// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z87 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ a97 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z87(a97 a97Var, Context context) {
        super(context);
        this.c = a97Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = mk9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = mk9.j(context, 1);
                LinearLayout j3 = mk9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(hm.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, dve.l(1.0f, -1, -2));
            }
            addView(j, dve.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = brb.G6;
            a97 a97Var = this.c;
            textView.setTextColor(brb.v0(i2, a97Var.getResourceProvider()));
            this.b[i].setTextColor(brb.v0(brb.z6, a97Var.getResourceProvider()));
        }
    }
}
