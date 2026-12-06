// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vgb extends qy0 implements ut7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ce9 k1;
    public final ugb l1;
    public final TextView m1;

    public vgb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final mkc mkcVar, final nvb nvbVar) {
        super(1, nvbVar, context, false);
        F();
        qh7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = qh7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new sgb(this, context, nvbVar);
        ce9 ce9Var = new ce9(context, nvbVar);
        this.k1 = ce9Var;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, 0);
        ugb ugbVar = new ugb(this);
        this.l1 = ugbVar;
        ce9Var.setAdapter(ugbVar);
        ce9Var.setLayoutManager(new l96());
        this.b.addView(ce9Var, n0f.e(-1, -1, yt7.D1));
        ce9Var.setOnItemClickListener(new qd9() { // from class: rgb
            @Override // qd9
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                vgb vgbVar = vgb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) vgbVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                mkc mkcVar2 = mkcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    mkcVar2.a(inputPeer2);
                    vgbVar.dismiss();
                    return;
                }
                Context context2 = vgbVar.getContext();
                nvb nvbVar2 = nvbVar;
                wd wdVar = new wd(3, nvbVar2, context2);
                wdVar.t(200L);
                qh7.s1(i).O1().j(ai3.m(inputPeer2), new ds7((Object) wdVar, (Object) mkcVar2, (Object) inputPeer2, (byte) 13), true, nvbVar2);
                vgbVar.dismiss();
            }
        });
        ce9Var.setOnScrollListener(new tgb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        qwb.X(textView, svb.G6, nvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(ul.M(22.0f) + this.s0, ul.M(2.0f), ul.M(22.0f) + this.s0, ul.M(14.0f));
        qwb.h(svb.h5, nvbVar, textView);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(z ? 2131744113 : 2131744114, null));
        this.b.addView(textView, n0f.c(-2.0f, -1));
    }

    @Override // qy0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) ul.q.y) * 0.5f)));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.f3) {
            this.i1 = qh7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.h1).b(this, yt7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.h1).n(this, yt7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ce9 ce9Var = this.k1;
            if (i >= ce9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ce9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(ul.T1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
