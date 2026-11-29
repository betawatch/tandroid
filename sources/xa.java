// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xa extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new xa());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ya yaVar = (ya) view;
        if (ebcVar.H == null) {
            yaVar.setAsShowMore((fb) ebcVar.I);
            return;
        }
        int i = ebcVar.A;
        String charSequence = ebcVar.m.toString();
        View.OnClickListener onClickListener = ebcVar.E;
        fb fbVar = (fb) ebcVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i2 = fbVar.G;
        int i3 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i3);
        int p1 = brb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(brb.p1(0.6f, i3), mode));
        imageView2.setBackground(brb.Z(0, brb.p1(0.15f, i3), hm.L(4.0f), hm.L(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(brb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ya(context);
    }
}
