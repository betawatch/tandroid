// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xx1 extends yca {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx1(ChatActivityEnterView chatActivityEnterView, final Context context, final ov1 ov1Var, fg7 fg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, atb atbVar) {
        super(context);
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new on((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        f56 f56Var = new f56((byte) 22, context, this);
        this.t = f56Var;
        f56Var.setLayoutParams(vxe.c(-2.0f, -2));
        setContentView(f56Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        cub.x(f56Var, mutate, etb.G8, atbVar, PorterDuff.Mode.MULTIPLY);
        f56Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        f56Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((ov1Var == null ? gl.q.x : ov1Var.m1.getWidth()) * 0.75f);
        sca scaVar = new sca(context, width, gl.M(450.0f));
        this.o = scaVar;
        scaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        cub.X(textView, etb.m5, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131745318, null));
        textView.setTypeface(gl.o(), 1);
        int M = gl.M(18.0f);
        textView.setPadding(M, gl.M(12.0f), M, gl.M(12.0f));
        scaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ub9 ub9Var = new ub9(context, null);
        this.v = ub9Var;
        a86 a86Var = new a86();
        this.w = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setAdapter(new tca(atbVar, arrayList, fg7Var, width, peer));
        ub9Var.j(new uca(this));
        ub9Var.setOnItemClickListener(new ib9(arrayList, context, ov1Var, z, heVar) { // from class: rca
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ ov1 d;
            public final /* synthetic */ he e;

            {
                this.e = heVar;
            }

            @Override // ib9
            public final void c(int i, View view) {
                xx1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        ub9Var.setOverScrollMode(2);
        frameLayout.addView(ub9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(or7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, vxe.c(4.0f, -1));
        scaVar.addView(frameLayout, vxe.c(-2.0f, -1));
        f56Var.addView(scaVar);
    }

    @Override // yca, m8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.z;
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.q) {
            l(new uua[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uua) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
