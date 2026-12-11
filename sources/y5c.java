// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y5c extends LinearLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final hc6 c;
    public final hc6 d;
    public int e;
    public int f;

    public y5c(Context context, ewb ewbVar) {
        super(context);
        this.e = 90;
        this.a = ewbVar;
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.getImageReceiver().N(1);
        lf0Var.getImageReceiver().M(1);
        lf0Var.setOnClickListener(new opa(this, (byte) 27));
        addView(lf0Var, b1f.t(90, 90, 17, 0, 9, 0, 9));
        hc6 hc6Var = new hc6(context, null);
        this.c = hc6Var;
        hc6Var.setTextSize(1, 20.0f);
        hc6Var.setGravity(17);
        hc6Var.setTypeface(am.o());
        hc6Var.setTextAlignment(4);
        addView(hc6Var, b1f.t(-1, -2, 17, 48, 0, 48, 10));
        hc6 hc6Var2 = new hc6(context, null);
        this.d = hc6Var2;
        hc6Var2.setTextSize(1, 14.0f);
        hc6Var2.setGravity(17);
        hc6Var2.setTextAlignment(4);
        addView(hc6Var2, b1f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        hc6 hc6Var = this.c;
        hc6Var.setText(charSequence);
        hc6Var.setVisibility(0);
        hc6 hc6Var2 = this.d;
        hc6Var2.setText(charSequence2);
        hc6Var2.setMaxWidth(xl5.a(charSequence2, hc6Var2.getPaint()));
        hc6Var2.requestLayout();
        updateColors();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Xc));
        hashSet.add(Integer.valueOf(jwb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            z99 z99Var = new z99(i, am.M(90.0f), am.M(90.0f));
            lf0 lf0Var = this.b;
            lf0Var.setImageDrawable(z99Var);
            lf0Var.getImageReceiver().M(2);
        }
    }

    public void setEmojiSize(int i) {
        if (this.e != i) {
            this.e = i;
            updateColors();
        }
    }

    public void setEmojiStatic(int i) {
        if (this.f != i) {
            lf0 lf0Var = this.b;
            lf0Var.c();
            this.f = i;
            lf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        hc6 hc6Var = this.d;
        hc6Var.setText(charSequence);
        hc6Var.setMaxWidth(xl5.a(charSequence, hc6Var.getPaint()));
        hc6Var.requestLayout();
        updateColors();
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        hc6 hc6Var = this.c;
        hc6Var.setTextColor(w0);
        int i2 = jwb.Xc;
        hc6Var.setLinkTextColor(jwb.w0(i2, ewbVar));
        if (hc6Var.getVisibility() != 0) {
            i = jwb.B6;
        }
        int w02 = jwb.w0(i, ewbVar);
        hc6 hc6Var2 = this.d;
        hc6Var2.setTextColor(w02);
        hc6Var2.setLinkTextColor(jwb.w0(i2, ewbVar));
        int i3 = this.e;
        this.b.setLayoutParams(b1f.t(i3, i3, 17, 0, hc6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
