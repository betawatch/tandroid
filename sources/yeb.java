// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class yeb extends ky0 implements as7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final mc9 k1;
    public final xeb l1;
    public final TextView m1;

    public yeb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qic qicVar, final stb stbVar) {
        super(1, stbVar, context, false);
        F();
        zg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = zg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new veb(this, context, stbVar);
        mc9 mc9Var = new mc9(context, stbVar);
        this.k1 = mc9Var;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        xeb xebVar = new xeb(this);
        this.l1 = xebVar;
        mc9Var.setAdapter(xebVar);
        mc9Var.setLayoutManager(new v86());
        this.b.addView(mc9Var, tye.e(-1, -1, es7.D1));
        mc9Var.setOnItemClickListener(new ac9() { // from class: ueb
            @Override // ac9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                yeb yebVar = yeb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) yebVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                qic qicVar2 = qicVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    qicVar2.a(inputPeer2);
                    yebVar.dismiss();
                    return;
                }
                Context context2 = yebVar.getContext();
                stb stbVar2 = stbVar;
                pd pdVar = new pd(3, stbVar2, context2);
                pdVar.q(200L);
                zg7.s1(i).O1().j(uh3.m(inputPeer2), new cr7((Object) pdVar, (Object) qicVar2, (Object) inputPeer2, (byte) 13), true, stbVar2);
                yebVar.dismiss();
            }
        });
        mc9Var.setOnScrollListener(new web(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        vub.X(textView, xtb.G6, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(ol.M(22.0f) + this.s0, ol.M(2.0f), ol.M(22.0f) + this.s0, ol.M(14.0f));
        vub.h(xtb.h5, stbVar, textView);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(z ? 2131744157 : 2131744158, null));
        this.b.addView(textView, tye.c(-2.0f, -1));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.d3) {
            this.i1 = zg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.h1).b(this, es7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.h1).n(this, es7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            mc9 mc9Var = this.k1;
            if (i >= mc9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = mc9Var.getChildAt(i);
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
