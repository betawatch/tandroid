// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xrb extends d01 implements m28 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final pn9 n1;
    public final wrb o1;
    public final TextView p1;

    public xrb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final ege egeVar, final bqd bqdVar) {
        super(1, bqdVar, context, false);
        D();
        wp7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = wp7.w1(i).S1().T;
        this.m1 = inputPeer;
        this.b = new urb(this, context, bqdVar);
        pn9 pn9Var = new pn9(context, bqdVar);
        this.n1 = pn9Var;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, 0);
        wrb wrbVar = new wrb(this);
        this.o1 = wrbVar;
        pn9Var.setAdapter(wrbVar);
        pn9Var.setLayoutManager(new vh6());
        this.b.addView(pn9Var, hyg.e(-1, -1, q28.D1));
        pn9Var.setOnItemClickListener(new dn9() { // from class: trb
            @Override // dn9
            public final void e(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                xrb xrbVar = xrb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) xrbVar.l1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                ege egeVar2 = egeVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    egeVar2.a(inputPeer2);
                    xrbVar.dismiss();
                    return;
                }
                Context context2 = xrbVar.getContext();
                bqd bqdVar2 = bqdVar;
                df dfVar = new df(3, bqdVar2, context2);
                dfVar.r(200L);
                wp7.w1(i).S1().j(cm3.m(inputPeer2), new xm7((Object) dfVar, (Object) egeVar2, (Object) inputPeer2, (byte) 17), true, bqdVar2);
                xrbVar.dismiss();
            }
        });
        pn9Var.setOnScrollListener(new vrb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(an.M(22.0f) + this.v0, an.M(2.0f), an.M(22.0f) + this.v0, an.M(14.0f));
        hrd.h(fqd.b5, bqdVar, textView);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(z ? 2131743967 : 2131743968, null));
        this.b.addView(textView, hyg.c(-2.0f, -1));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.f3) {
            this.l1 = wp7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.k1).b(this, q28.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.k1).n(this, q28.f3);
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
            pn9 pn9Var = this.n1;
            if (i >= pn9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = pn9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(an.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
