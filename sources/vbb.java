// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class vbb extends nx0 implements ap7 {
    public final int l1;
    public ArrayList m1;
    public final TLRPC.InputPeer n1;
    public final l99 o1;
    public final ubb p1;
    public final TextView q1;

    public vbb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final gfc gfcVar, final kqb kqbVar) {
        super(1, kqbVar, context, false);
        J();
        ce7.s1(i).O1().T();
        this.l1 = i;
        this.m1 = ce7.s1(i).O1().T;
        this.n1 = inputPeer;
        this.b = new sbb(this, context, kqbVar);
        l99 l99Var = new l99(context, kqbVar);
        this.o1 = l99Var;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, 0);
        ubb ubbVar = new ubb(this);
        this.p1 = ubbVar;
        l99Var.setAdapter(ubbVar);
        l99Var.setLayoutManager(new a66());
        this.b.addView(l99Var, que.e(-1, -1, ep7.D1));
        l99Var.setOnItemClickListener(new z89() { // from class: rbb
            @Override // z89
            public final void e(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                vbb vbbVar = vbb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) vbbVar.m1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                gfc gfcVar2 = gfcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    gfcVar2.a(inputPeer2);
                    vbbVar.dismiss();
                    return;
                }
                Context context2 = vbbVar.getContext();
                kqb kqbVar2 = kqbVar;
                hd hdVar = new hd(3, kqbVar2, context2);
                hdVar.q(200L);
                ce7.s1(i).O1().j(fg3.m(inputPeer2), new uu7((Object) hdVar, (Object) gfcVar2, (Object) inputPeer2, (byte) 12), true, kqbVar2);
                vbbVar.dismiss();
            }
        });
        l99Var.setOnScrollListener(new tbb(this));
        TextView textView = new TextView(getContext());
        this.q1 = textView;
        nrb.X(textView, pqb.G6, kqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(gl.M(22.0f) + this.u0, gl.M(2.0f), gl.M(22.0f) + this.u0, gl.M(14.0f));
        nrb.h(pqb.h5, kqbVar, textView);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(z ? 2131744163 : 2131744164, null));
        this.b.addView(textView, que.c(-2.0f, -1));
    }

    @Override // nx0
    public final boolean D() {
        return E0() > ((float) ((int) (((float) gl.q.y) * 0.5f)));
    }

    public final float E0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            l99 l99Var = this.o1;
            if (i >= l99Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = l99Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(gl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.e3) {
            this.m1 = ce7.s1(this.l1).O1().T;
            this.p1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.l1).b(this, ep7.e3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.l1).n(this, ep7.e3);
    }
}
