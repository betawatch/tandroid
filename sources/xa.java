// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xa extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new xa());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ya yaVar = (ya) view;
        if (accVar.H == null) {
            yaVar.setAsShowMore((fb) accVar.I);
            return;
        }
        int i = accVar.A;
        String charSequence = accVar.m.toString();
        View.OnClickListener onClickListener = accVar.E;
        fb fbVar = (fb) accVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i2 = fbVar.G;
        int i3 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i3);
        int p1 = xrb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(xrb.p1(0.6f, i3), mode));
        imageView2.setBackground(xrb.Z(0, xrb.p1(0.15f, i3), hl.M(4.0f), hl.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(xrb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ya(context);
    }
}
