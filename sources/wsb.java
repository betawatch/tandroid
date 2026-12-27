// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wsb extends d01 implements a38 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final oo9 n1;
    public final vsb o1;
    public final TextView p1;

    public wsb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qhe qheVar, final krd krdVar) {
        super(1, krdVar, context, false);
        D();
        kq7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = kq7.w1(i).S1().T;
        this.m1 = inputPeer;
        this.b = new tsb(this, context, krdVar);
        oo9 oo9Var = new oo9(context, krdVar);
        this.n1 = oo9Var;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, 0);
        vsb vsbVar = new vsb(this);
        this.o1 = vsbVar;
        oo9Var.setAdapter(vsbVar);
        oo9Var.setLayoutManager(new xh6());
        this.b.addView(oo9Var, tzg.e(-1, -1, e38.D1));
        oo9Var.setOnItemClickListener(new co9() { // from class: ssb
            @Override // co9
            public final void e(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                wsb wsbVar = wsb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) wsbVar.l1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                qhe qheVar2 = qheVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    qheVar2.a(inputPeer2);
                    wsbVar.dismiss();
                    return;
                }
                Context context2 = wsbVar.getContext();
                krd krdVar2 = krdVar;
                df dfVar = new df(3, krdVar2, context2);
                dfVar.r(200L);
                kq7.w1(i).S1().j(dm3.m(inputPeer2), new mn7((Object) dfVar, (Object) qheVar2, (Object) inputPeer2, (byte) 17), true, krdVar2);
                wsbVar.dismiss();
            }
        });
        oo9Var.setOnScrollListener(new usb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        qsd.X(textView, ord.A6, krdVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(an.M(22.0f) + this.v0, an.M(2.0f), an.M(22.0f) + this.v0, an.M(14.0f));
        qsd.h(ord.b5, krdVar, textView);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(z ? 2131743967 : 2131743968, null));
        this.b.addView(textView, tzg.c(-2.0f, -1));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.f3) {
            this.l1 = kq7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.k1).b(this, e38.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.k1).n(this, e38.f3);
    }

    @Override // d01
    public final boolean z() {
        return z0() > ((float) ((int) (((float) an.q.y) * 0.5f)));
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            oo9 oo9Var = this.n1;
            if (i >= oo9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = oo9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(an.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
