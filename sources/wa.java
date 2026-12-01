// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class wa extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new wa());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        xa xaVar = (xa) view;
        if (fdcVar.H == null) {
            xaVar.setAsShowMore((eb) fdcVar.I);
            return;
        }
        int i = fdcVar.A;
        String charSequence = fdcVar.m.toString();
        View.OnClickListener onClickListener = fdcVar.E;
        eb ebVar = (eb) fdcVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i2 = ebVar.G;
        int i3 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i3);
        int p1 = ctb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(ctb.p1(0.6f, i3), mode));
        imageView2.setBackground(ctb.Z(0, ctb.p1(0.15f, i3), gl.M(4.0f), gl.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(ctb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new xa(context);
    }
}
