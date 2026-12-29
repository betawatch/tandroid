// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ya extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ya());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        za zaVar = (za) view;
        if (v6fVar.H == null) {
            zaVar.setAsShowMore((gb) v6fVar.I);
            return;
        }
        int i = v6fVar.A;
        String charSequence = v6fVar.m.toString();
        View.OnClickListener onClickListener = v6fVar.E;
        gb gbVar = (gb) v6fVar.I;
        ImageView imageView = zaVar.a;
        imageView.setVisibility(0);
        int i2 = gbVar.J;
        int i3 = gbVar.L;
        TextView textView = zaVar.b;
        textView.setTextColor(i3);
        int q1 = yle.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = zaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(yle.q1(0.6f, i3), mode));
        imageView2.setBackground(yle.X(0, yle.q1(0.15f, i3), nm.M(4.0f), nm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        zaVar.d.setColor(yle.q1(0.1f, gbVar.L));
        zaVar.e = z;
        zaVar.setWillNotDraw(!z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new za(context);
    }
}
