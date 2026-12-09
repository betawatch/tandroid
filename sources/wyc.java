// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wyc extends TextView {
    public final inc a;
    public final /* synthetic */ t85 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyc(Context context, t85 t85Var) {
        super(context);
        this.b = t85Var;
        this.a = new inc(this, (byte) 24);
    }

    public final void a() {
        inc incVar = this.a;
        removeCallbacks(incVar);
        int k = this.b.k();
        setText(k > 0 ? kh6.a0(null, null, 2131742524, t85.a(k)) : kh6.M0(2131742523, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(incVar, 1000L);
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
