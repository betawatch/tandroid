// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class za extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new za());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ab abVar = (ab) view;
        if (ggcVar.H == null) {
            abVar.setAsShowMore((hb) ggcVar.I);
            return;
        }
        int i = ggcVar.A;
        String charSequence = ggcVar.m.toString();
        View.OnClickListener onClickListener = ggcVar.E;
        hb hbVar = (hb) ggcVar.I;
        ImageView imageView = abVar.a;
        imageView.setVisibility(0);
        int i2 = hbVar.G;
        int i3 = hbVar.I;
        TextView textView = abVar.b;
        textView.setTextColor(i3);
        int r1 = jwb.r1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = abVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(jwb.r1(0.6f, i3), mode));
        imageView2.setBackground(jwb.Z(0, jwb.r1(0.15f, i3), am.M(4.0f), am.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        abVar.d.setColor(jwb.r1(0.1f, hbVar.I));
        abVar.e = z;
        abVar.setWillNotDraw(!z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ab(context);
    }
}
