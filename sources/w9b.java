// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w9b extends LinearLayout implements bwb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public w9b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = gp9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = gp9.j(context, 1);
                LinearLayout j3 = gp9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(am.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(am.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, b1f.l(1.0f, -1, -2));
            }
            addView(j, b1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(y9b y9bVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(y9bVar.b);
        textViewArr[1].setText(y9bVar.f);
        textViewArr[2].setText(y9bVar.j);
        textViewArr[3].setText(y9bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(y9bVar.c);
        textViewArr2[0].setTag(Integer.valueOf(y9bVar.d ? jwb.x6 : jwb.p7));
        textViewArr2[1].setText(y9bVar.g);
        textViewArr2[1].setTag(Integer.valueOf(y9bVar.h ? jwb.x6 : jwb.p7));
        textViewArr2[2].setText(y9bVar.k);
        textViewArr2[2].setTag(Integer.valueOf(y9bVar.l ? jwb.x6 : jwb.p7));
        textViewArr2[3].setText(y9bVar.o);
        textViewArr2[3].setTag(Integer.valueOf(y9bVar.p ? jwb.x6 : jwb.p7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(y9bVar.a);
        textViewArr3[1].setText(y9bVar.e);
        textViewArr3[2].setText(y9bVar.i);
        textViewArr3[3].setText(y9bVar.m);
        updateColors();
    }

    @Override // bwb
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = jwb.G6;
            textView.setTextColor(jwb.x0(null, i2, false));
            textViewArr2[i].setTextColor(jwb.x0(null, jwb.z6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(jwb.x0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(jwb.x0(null, i2, false));
            }
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
