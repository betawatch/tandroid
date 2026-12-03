// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w99 extends FrameLayout {
    public final cm a;
    public final /* synthetic */ x99 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w99(x99 x99Var, Context context) {
        super(context);
        this.b = x99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, x99Var.getResourceProvider());
        textView.setText(qf6.M0(2131751307, null));
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cm(pl.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        x99 x99Var = this.b;
        i = ((e) x99Var).currentAccount;
        String S = iw6.d0(i).S();
        cm cmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                cmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) x99Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            cmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cm cmVar = this.a;
        cmVar.setBounds((width - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b();
        this.a.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }
}
