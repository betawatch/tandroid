// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class wa extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new wa());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        xa xaVar = (xa) view;
        if (hdcVar.H == null) {
            xaVar.setAsShowMore((eb) hdcVar.I);
            return;
        }
        int i = hdcVar.A;
        String charSequence = hdcVar.m.toString();
        View.OnClickListener onClickListener = hdcVar.E;
        eb ebVar = (eb) hdcVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i2 = ebVar.G;
        int i3 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i3);
        int p1 = etb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(etb.p1(0.6f, i3), mode));
        imageView2.setBackground(etb.Z(0, etb.p1(0.15f, i3), gl.M(4.0f), gl.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(etb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xa(context);
    }
}
