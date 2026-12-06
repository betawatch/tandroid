// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class za extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new za());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ab abVar = (ab) view;
        if (yfcVar.H == null) {
            abVar.setAsShowMore((hb) yfcVar.I);
            return;
        }
        int i = yfcVar.A;
        String charSequence = yfcVar.m.toString();
        View.OnClickListener onClickListener = yfcVar.E;
        hb hbVar = (hb) yfcVar.I;
        ImageView imageView = abVar.a;
        imageView.setVisibility(0);
        int i2 = hbVar.G;
        int i3 = hbVar.I;
        TextView textView = abVar.b;
        textView.setTextColor(i3);
        int r1 = svb.r1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = abVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(svb.r1(0.6f, i3), mode));
        imageView2.setBackground(svb.Z(0, svb.r1(0.15f, i3), ul.M(4.0f), ul.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        abVar.d.setColor(svb.r1(0.1f, hbVar.I));
        abVar.e = z;
        abVar.setWillNotDraw(!z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ab(context);
    }
}
