// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ze8 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ze8());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        af8 af8Var = (af8) view;
        e5c e5cVar = (e5c) zaeVar.H;
        View.OnClickListener onClickListener = zaeVar.E;
        bqd bqdVar = af8Var.d;
        FrameLayout frameLayout = af8Var.e;
        vg0 vg0Var = af8Var.f;
        af8Var.w = e5cVar.id;
        long j = e5cVar.software_emoji_id;
        if (j != 0) {
            vg0Var.setAnimatedEmojiDrawable(pn.m(af8Var.c, j, null, 3));
            frameLayout.setBackground(null);
            vg0Var.setColorFilter(null);
            af8Var.a = false;
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        } else {
            int M = an.M(4.0f);
            int i = fqd.A6;
            hrd.B(frameLayout, fqd.Z(M, fqd.q1(0.04f, fqd.u0(i, bqdVar))), hrd.K(0.04f, i), bqdVar);
            af8Var.a();
            vg0Var.setImageResource(R.drawable.msg2_permissions);
            vg0Var.setScaleX(0.666f);
            vg0Var.setScaleY(0.666f);
            vg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(e5cVar.name);
        TextView textView = af8Var.h;
        if (isEmpty) {
            textView.setText(oo6.M0(2131747193, null));
        } else {
            textView.setText(e5cVar.name);
        }
        int i2 = e5cVar.last_usage_date;
        TextView textView2 = af8Var.n;
        if (i2 != 0) {
            textView2.setText(oo6.a0(null, null, 2131747199, oo6.x(i2, false)));
        } else {
            textView2.setText(oo6.a0(null, null, 2131747212, oo6.x(e5cVar.date, false)));
        }
        af8Var.r.setOnClickListener(onClickListener);
        af8Var.s = z;
        af8Var.setWillNotDraw(!z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new af8(i, bqdVar, context);
    }
}
