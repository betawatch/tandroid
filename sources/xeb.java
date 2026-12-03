// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xeb extends ky0 implements zr7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final lc9 k1;
    public final web l1;
    public final TextView m1;

    public xeb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final pic picVar, final rtb rtbVar) {
        super(1, rtbVar, context, false);
        F();
        yg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = yg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ueb(this, context, rtbVar);
        lc9 lc9Var = new lc9(context, rtbVar);
        this.k1 = lc9Var;
        int i2 = this.s0;
        lc9Var.setPadding(i2, 0, i2, 0);
        web webVar = new web(this);
        this.l1 = webVar;
        lc9Var.setAdapter(webVar);
        lc9Var.setLayoutManager(new u86());
        this.b.addView(lc9Var, sye.e(-1, -1, ds7.D1));
        lc9Var.setOnItemClickListener(new zb9() { // from class: teb
            @Override // zb9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                xeb xebVar = xeb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) xebVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                pic picVar2 = picVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    picVar2.a(inputPeer2);
                    xebVar.dismiss();
                    return;
                }
                Context context2 = xebVar.getContext();
                rtb rtbVar2 = rtbVar;
                pd pdVar = new pd(3, rtbVar2, context2);
                pdVar.q(200L);
                yg7.s1(i).O1().j(uh3.m(inputPeer2), new br7((Object) pdVar, (Object) picVar2, (Object) inputPeer2, (byte) 13), true, rtbVar2);
                xebVar.dismiss();
            }
        });
        lc9Var.setOnScrollListener(new veb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        uub.X(textView, wtb.G6, rtbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(ol.M(22.0f) + this.s0, ol.M(2.0f), ol.M(22.0f) + this.s0, ol.M(14.0f));
        uub.h(wtb.h5, rtbVar, textView);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(z ? 2131744157 : 2131744158, null));
        this.b.addView(textView, sye.c(-2.0f, -1));
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.d3) {
            this.i1 = yg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.h1).b(this, ds7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.h1).n(this, ds7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            lc9 lc9Var = this.k1;
            if (i >= lc9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = lc9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(ol.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }

    @Override // ky0
    public final boolean z() {
        return y0() > ((float) ((int) (((float) ol.q.y) * 0.5f)));
    }
}
