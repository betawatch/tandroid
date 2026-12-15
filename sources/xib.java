// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class xib extends vy0 implements kv7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ag9 k1;
    public final wib l1;
    public final TextView m1;

    public xib(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final qmc qmcVar, final rxb rxbVar) {
        super(1, rxbVar, context, false);
        G();
        ij7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = ij7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new uib(this, context, rxbVar);
        ag9 ag9Var = new ag9(context, rxbVar);
        this.k1 = ag9Var;
        int i2 = this.s0;
        ag9Var.setPadding(i2, 0, i2, 0);
        wib wibVar = new wib(this);
        this.l1 = wibVar;
        ag9Var.setAdapter(wibVar);
        ag9Var.setLayoutManager(new lb6());
        this.b.addView(ag9Var, x2f.e(-1, -1, ov7.D1));
        ag9Var.setOnItemClickListener(new of9() { // from class: tib
            @Override // of9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                xib xibVar = xib.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) xibVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                qmc qmcVar2 = qmcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    qmcVar2.a(inputPeer2);
                    xibVar.dismiss();
                    return;
                }
                Context context2 = xibVar.getContext();
                rxb rxbVar2 = rxbVar;
                de deVar = new de(3, rxbVar2, context2);
                deVar.r(200L);
                ij7.s1(i).O1().j(ri3.m(inputPeer2), new ut7((Object) deVar, (Object) qmcVar2, (Object) inputPeer2, (byte) 13), true, rxbVar2);
                xibVar.dismiss();
            }
        });
        ag9Var.setOnScrollListener(new vib(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        xyb.X(textView, vxb.A6, rxbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        xyb.h(vxb.b5, rxbVar, textView);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(z ? 2131744074 : 2131744075, null));
        this.b.addView(textView, x2f.c(-2.0f, -1));
    }

    @Override // vy0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) bm.q.y) * 0.5f)));
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.f3) {
            this.i1 = ij7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.h1).b(this, ov7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.h1).n(this, ov7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ag9 ag9Var = this.k1;
            if (i >= ag9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ag9Var.getChildAt(i);
            if (childAt != null && (T = RecyclerView.T(childAt)) != -1 && T > 0) {
                measuredHeight = Math.min(bm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
