// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ya extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new ya());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        za zaVar = (za) view;
        if (d3fVar.H == null) {
            zaVar.setAsShowMore((gb) d3fVar.I);
            return;
        }
        int i = d3fVar.A;
        String charSequence = d3fVar.m.toString();
        View.OnClickListener onClickListener = d3fVar.E;
        gb gbVar = (gb) d3fVar.I;
        ImageView imageView = zaVar.a;
        imageView.setVisibility(0);
        int i2 = gbVar.J;
        int i3 = gbVar.L;
        TextView textView = zaVar.b;
        textView.setTextColor(i3);
        int q1 = aje.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = zaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(aje.q1(0.6f, i3), mode));
        imageView2.setBackground(aje.X(0, aje.q1(0.15f, i3), nm.M(4.0f), nm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        zaVar.d.setColor(aje.q1(0.1f, gbVar.L));
        zaVar.e = z;
        zaVar.setWillNotDraw(!z);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new za(context);
    }
}
