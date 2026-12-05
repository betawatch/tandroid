// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vz7 extends ly0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final b61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public vz7(int i, hvb hvbVar, fkc fkcVar, Context context) {
        super(1, hvbVar, context, true);
        this.a = i;
        tr trVar = kh7.s1(i).n4;
        this.h1 = Math.max(trVar.q.f(), 10000000L);
        long f = trVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = lvb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout i3 = io9.i(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(ag6.M0(2131749469, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(8388627);
        jwb.X(textView, lvb.G6, hvbVar);
        i3.addView(textView, j0f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = uz7.y0(context, hvbVar);
        i3.addView(y0, j0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ag6.M0(2131749475, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pl.o());
        jwb.X(textView2, lvb.L6, hvbVar);
        y0.addView(textView2, j0f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, j0f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, j0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(lvb.v0(lvb.o6, hvbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(lvb.v0(lvb.H6, hvbVar));
        frameLayout.addView(editTextBoldCursor, j0f.d(-1, -1.0f, rt7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        jwb.X(textView3, lvb.y6, hvbVar);
        TextView l = xq8.l(frameLayout, textView3, j0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        i3.addView(l, j0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        b61 i4 = wub.i(24, hvbVar, context, true);
        this.m1 = i4;
        i4.setOnClickListener(new cy5(this, fkcVar, (byte) 15));
        i3.addView(i4, j0f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        gf0 gf0Var = new gf0(context, i, xj.b, hvbVar);
        gf0Var.a();
        x6f.a(gf0Var);
        gf0Var.setOnClickListener(new w10((byte) 11));
        this.c.addView(gf0Var, j0f.d(-2, -2.0f, 49, 0.0f, (pl.m / pl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new am6(this, (byte) 4));
        y0(0L);
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        pl.f3(new ob7(this, (byte) 23), 50L);
    }

    public final void y0(long j) {
        int i;
        xj xjVar = xj.b;
        this.o1 = j;
        boolean z = false;
        this.p1 = 0;
        if (j > this.i1) {
            this.p1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.h1) {
            i |= 1;
            this.p1 = i;
        }
        jwb.X(this.j1, i == 0 ? lvb.G6 : lvb.q7, this.H0);
        double d = (j / 1.0E9d) * kh7.s1(this.a).n4.k.i;
        TextView textView = this.k1;
        bj0.h();
        textView.setText(bj0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.p1;
        int i3 = i2 & 2;
        TextView textView2 = this.l1;
        if (i3 != 0) {
            io9.q(null, null, 2131749474, new Object[]{wj.j(this.i1, xjVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            io9.q(null, null, 2131749473, new Object[]{wj.j(this.h1, xjVar).d()}, textView2);
        } else {
            textView2.setText(ag6.M0((this.q1 || this.t1) ? 2131749479 : 2131749480, null));
        }
        jwb.X(this.l1, this.p1 == 0 ? lvb.y6 : lvb.q7, this.H0);
        this.m1.i(ag6.a0(null, null, this.q1 ? 2131749607 : 2131749476, wj.j(j, xjVar).b()), true, true);
        if (j > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        xq8.s(this.m1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
