// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class xa extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new xa());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ya yaVar = (ya) view;
        if (cecVar.H == null) {
            yaVar.setAsShowMore((fb) cecVar.I);
            return;
        }
        int i = cecVar.A;
        String charSequence = cecVar.m.toString();
        View.OnClickListener onClickListener = cecVar.E;
        fb fbVar = (fb) cecVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i2 = fbVar.G;
        int i3 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i3);
        int p1 = xtb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(xtb.p1(0.6f, i3), mode));
        imageView2.setBackground(xtb.Z(0, xtb.p1(0.15f, i3), ol.M(4.0f), ol.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(xtb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ya(context);
    }
}
