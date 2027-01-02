// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class va6 extends FrameLayout {
    public final sa6 a;
    public final vf0 b;
    public final md0 c;
    public final ImageView d;
    public final ta6 e;
    public xa6 f;

    public va6(Context context) {
        super(context);
        bai.a(this);
        sa6 sa6Var = new sa6(this, context);
        this.a = sa6Var;
        sa6Var.setOrientation(0);
        addView(sa6Var, f2i.d(-2, -2.0f, jq7.D1, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(11.0f));
        sa6Var.addView(vf0Var, f2i.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        sa6Var.addView(imageView, f2i.t(18, 18, 19, 0, 0, 3, 0));
        ta6 ta6Var = new ta6(context);
        this.e = ta6Var;
        ta6Var.setLines(1);
        ta6Var.setSingleLine();
        ta6Var.setTextColor(-1);
        ta6Var.setTextSize(1, 14.0f);
        ta6Var.setTypeface(pm.o());
        sa6Var.addView(ta6Var, f2i.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(xa6 xa6Var) {
        this.f = xa6Var;
        long j = xa6Var.b;
        int i = yhf.w0;
        vf0 vf0Var = this.b;
        md0 md0Var = this.c;
        if (j >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(xa6Var.b));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-xa6Var.b));
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
        }
        int i2 = xa6Var.e;
        ImageView imageView = this.d;
        if (i2 > 0) {
            imageView.setImageDrawable(new ze1(getContext(), xa6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(pth.k(yhf.w0, xa6Var.b));
        this.a.invalidate();
    }
}
