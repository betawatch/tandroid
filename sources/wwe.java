// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wwe extends TextView {
    public final mre a;
    public final /* synthetic */ df5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwe(Context context, df5 df5Var) {
        super(context);
        this.b = df5Var;
        this.a = new mre(this, (byte) 10);
    }

    public final void a() {
        mre mreVar = this.a;
        removeCallbacks(mreVar);
        int o = this.b.o();
        setText(o > 0 ? qo6.a0(null, null, 2131742379, df5.c(o)) : qo6.M0(2131742378, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(mreVar, 1000L);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.a);
        super.onDetachedFromWindow();
    }
}
