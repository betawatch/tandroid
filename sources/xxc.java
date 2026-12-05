// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xxc extends TextView {
    public final nnc a;
    public final /* synthetic */ i75 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xxc(Context context, i75 i75Var) {
        super(context);
        this.b = i75Var;
        this.a = new nnc(this, (byte) 18);
    }

    public final void a() {
        nnc nncVar = this.a;
        removeCallbacks(nncVar);
        int k = this.b.k();
        setText(k > 0 ? ag6.a0(null, null, 2131742532, i75.a(k)) : ag6.M0(2131742531, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(nncVar, 1000L);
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
