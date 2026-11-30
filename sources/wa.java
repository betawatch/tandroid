// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wa extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new wa());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        xa xaVar = (xa) view;
        if (tacVar.H == null) {
            xaVar.setAsShowMore((eb) tacVar.I);
            return;
        }
        int i = tacVar.A;
        String charSequence = tacVar.m.toString();
        View.OnClickListener onClickListener = tacVar.E;
        eb ebVar = (eb) tacVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i2 = ebVar.G;
        int i3 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i3);
        int p1 = pqb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(pqb.p1(0.6f, i3), mode));
        imageView2.setBackground(pqb.Z(0, pqb.p1(0.15f, i3), gl.M(4.0f), gl.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(pqb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new xa(context);
    }
}
